package com.vehicletracker.dao;

import com.vehicletracker.database.DatabaseConnection;
import com.vehicletracker.model.Vehicle;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Vehicle operations
 */
public class VehicleDAO {
    
    /**
     * Create a new vehicle registration
     */
    public boolean createVehicle(Vehicle vehicle) {
        String query = "INSERT INTO vehicles (owner_id, vehicle_number, vehicle_type, make, model, year_of_manufacture, engine_number, chassis_number, fuel_type, color, registration_date, registration_validity, insurance_number, insurance_validity, pollution_certificate_number, pollution_validity, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, vehicle.getOwnerId());
            pstmt.setString(2, vehicle.getVehicleNumber());
            pstmt.setString(3, vehicle.getVehicleType().getValue());
            pstmt.setString(4, vehicle.getMake());
            pstmt.setString(5, vehicle.getModel());
            pstmt.setInt(6, vehicle.getYearOfManufacture());
            pstmt.setString(7, vehicle.getEngineNumber());
            pstmt.setString(8, vehicle.getChassisNumber());
            pstmt.setString(9, vehicle.getFuelType().getValue());
            pstmt.setString(10, vehicle.getColor());
            pstmt.setDate(11, Date.valueOf(vehicle.getRegistrationDate()));
            pstmt.setDate(12, Date.valueOf(vehicle.getRegistrationValidity()));
            pstmt.setString(13, vehicle.getInsuranceNumber());
            pstmt.setDate(14, vehicle.getInsuranceValidity() != null ? Date.valueOf(vehicle.getInsuranceValidity()) : null);
            pstmt.setString(15, vehicle.getPollutionCertificateNumber());
            pstmt.setDate(16, vehicle.getPollutionValidity() != null ? Date.valueOf(vehicle.getPollutionValidity()) : null);
            pstmt.setString(17, vehicle.getStatus().getValue());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                ResultSet generatedKeys = pstmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    vehicle.setVehicleId(generatedKeys.getInt(1));
                }
                return true;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Get vehicle by ID
     */
    public Vehicle getVehicleById(int vehicleId) {
        String query = "SELECT v.*, u.full_name as owner_name, u.email as owner_email FROM vehicles v " +
                       "INNER JOIN users u ON v.owner_id = u.user_id WHERE v.vehicle_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, vehicleId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractVehicleFromResultSet(rs);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Get vehicle by vehicle number
     */
    public Vehicle getVehicleByNumber(String vehicleNumber) {
        String query = "SELECT v.*, u.full_name as owner_name, u.email as owner_email FROM vehicles v " +
                       "INNER JOIN users u ON v.owner_id = u.user_id WHERE v.vehicle_number = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, vehicleNumber);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractVehicleFromResultSet(rs);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Get vehicles by owner ID
     */
    public List<Vehicle> getVehiclesByOwnerId(int ownerId) {
        List<Vehicle> vehicles = new ArrayList<>();
        String query = "SELECT v.*, u.full_name as owner_name, u.email as owner_email FROM vehicles v " +
                       "INNER JOIN users u ON v.owner_id = u.user_id WHERE v.owner_id = ? ORDER BY v.created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, ownerId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                vehicles.add(extractVehicleFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return vehicles;
    }
    
    /**
     * Get all vehicles (for admin/RTO officers)
     */
    public List<Vehicle> getAllVehicles() {
        List<Vehicle> vehicles = new ArrayList<>();
        String query = "SELECT v.*, u.full_name as owner_name, u.email as owner_email FROM vehicles v " +
                       "INNER JOIN users u ON v.owner_id = u.user_id ORDER BY v.created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                vehicles.add(extractVehicleFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return vehicles;
    }
    
    /**
     * Update vehicle information
     */
    public boolean updateVehicle(Vehicle vehicle) {
        String query = "UPDATE vehicles SET vehicle_type = ?, make = ?, model = ?, year_of_manufacture = ?, " +
                       "fuel_type = ?, color = ?, insurance_number = ?, insurance_validity = ?, " +
                       "pollution_certificate_number = ?, pollution_validity = ?, status = ?, " +
                       "updated_at = CURRENT_TIMESTAMP WHERE vehicle_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, vehicle.getVehicleType().getValue());
            pstmt.setString(2, vehicle.getMake());
            pstmt.setString(3, vehicle.getModel());
            pstmt.setInt(4, vehicle.getYearOfManufacture());
            pstmt.setString(5, vehicle.getFuelType().getValue());
            pstmt.setString(6, vehicle.getColor());
            pstmt.setString(7, vehicle.getInsuranceNumber());
            pstmt.setDate(8, vehicle.getInsuranceValidity() != null ? Date.valueOf(vehicle.getInsuranceValidity()) : null);
            pstmt.setString(9, vehicle.getPollutionCertificateNumber());
            pstmt.setDate(10, vehicle.getPollutionValidity() != null ? Date.valueOf(vehicle.getPollutionValidity()) : null);
            pstmt.setString(11, vehicle.getStatus().getValue());
            pstmt.setInt(12, vehicle.getVehicleId());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Search vehicles by various criteria
     */
    public List<Vehicle> searchVehicles(String searchTerm) {
        List<Vehicle> vehicles = new ArrayList<>();
        String query = "SELECT v.*, u.full_name as owner_name, u.email as owner_email FROM vehicles v " +
                       "INNER JOIN users u ON v.owner_id = u.user_id " +
                       "WHERE v.vehicle_number LIKE ? OR v.make LIKE ? OR v.model LIKE ? OR " +
                       "u.full_name LIKE ? OR v.engine_number LIKE ? OR v.chassis_number LIKE ? " +
                       "ORDER BY v.created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            String searchPattern = "%" + searchTerm + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            pstmt.setString(4, searchPattern);
            pstmt.setString(5, searchPattern);
            pstmt.setString(6, searchPattern);
            
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                vehicles.add(extractVehicleFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return vehicles;
    }
    
    /**
     * Check if vehicle number exists
     */
    public boolean vehicleNumberExists(String vehicleNumber) {
        String query = "SELECT COUNT(*) FROM vehicles WHERE vehicle_number = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, vehicleNumber);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Extract Vehicle object from ResultSet
     */
    private Vehicle extractVehicleFromResultSet(ResultSet rs) throws SQLException {
        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleId(rs.getInt("vehicle_id"));
        vehicle.setOwnerId(rs.getInt("owner_id"));
        vehicle.setVehicleNumber(rs.getString("vehicle_number"));
        vehicle.setVehicleType(Vehicle.VehicleType.fromString(rs.getString("vehicle_type")));
        vehicle.setMake(rs.getString("make"));
        vehicle.setModel(rs.getString("model"));
        vehicle.setYearOfManufacture(rs.getInt("year_of_manufacture"));
        vehicle.setEngineNumber(rs.getString("engine_number"));
        vehicle.setChassisNumber(rs.getString("chassis_number"));
        vehicle.setFuelType(Vehicle.FuelType.fromString(rs.getString("fuel_type")));
        vehicle.setColor(rs.getString("color"));
        vehicle.setRegistrationDate(rs.getDate("registration_date").toLocalDate());
        vehicle.setRegistrationValidity(rs.getDate("registration_validity").toLocalDate());
        vehicle.setInsuranceNumber(rs.getString("insurance_number"));
        
        Date insuranceDate = rs.getDate("insurance_validity");
        if (insuranceDate != null) {
            vehicle.setInsuranceValidity(insuranceDate.toLocalDate());
        }
        
        vehicle.setPollutionCertificateNumber(rs.getString("pollution_certificate_number"));
        
        Date pollutionDate = rs.getDate("pollution_validity");
        if (pollutionDate != null) {
            vehicle.setPollutionValidity(pollutionDate.toLocalDate());
        }
        
        vehicle.setStatus(Vehicle.VehicleStatus.fromString(rs.getString("status")));
        vehicle.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        vehicle.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        
        // Owner details
        vehicle.setOwnerName(rs.getString("owner_name"));
        vehicle.setOwnerEmail(rs.getString("owner_email"));
        
        return vehicle;
    }
}