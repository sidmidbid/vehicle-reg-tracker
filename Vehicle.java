package com.vehicletracker.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Vehicle model class representing a registered vehicle
 */
public class Vehicle {
    private int vehicleId;
    private int ownerId;
    private String vehicleNumber;
    private VehicleType vehicleType;
    private String make;
    private String model;
    private int yearOfManufacture;
    private String engineNumber;
    private String chassisNumber;
    private FuelType fuelType;
    private String color;
    private LocalDate registrationDate;
    private LocalDate registrationValidity;
    private String insuranceNumber;
    private LocalDate insuranceValidity;
    private String pollutionCertificateNumber;
    private LocalDate pollutionValidity;
    private VehicleStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Owner details (for display purposes)
    private String ownerName;
    private String ownerEmail;
    
    public enum VehicleType {
        CAR("car"), MOTORCYCLE("motorcycle"), TRUCK("truck"), 
        BUS("bus"), AUTO("auto"), OTHER("other");
        
        private final String value;
        
        VehicleType(String value) {
            this.value = value;
        }
        
        public String getValue() {
            return value;
        }
        
        public static VehicleType fromString(String value) {
            for (VehicleType type : VehicleType.values()) {
                if (type.value.equals(value)) {
                    return type;
                }
            }
            return OTHER;
        }
    }
    
    public enum FuelType {
        PETROL("petrol"), DIESEL("diesel"), ELECTRIC("electric"), 
        HYBRID("hybrid"), CNG("cng");
        
        private final String value;
        
        FuelType(String value) {
            this.value = value;
        }
        
        public String getValue() {
            return value;
        }
        
        public static FuelType fromString(String value) {
            for (FuelType type : FuelType.values()) {
                if (type.value.equals(value)) {
                    return type;
                }
            }
            return PETROL;
        }
    }
    
    public enum VehicleStatus {
        ACTIVE("active"), SUSPENDED("suspended"), CANCELLED("cancelled");
        
        private final String value;
        
        VehicleStatus(String value) {
            this.value = value;
        }
        
        public String getValue() {
            return value;
        }
        
        public static VehicleStatus fromString(String value) {
            for (VehicleStatus status : VehicleStatus.values()) {
                if (status.value.equals(value)) {
                    return status;
                }
            }
            return ACTIVE;
        }
    }
    
    // Constructors
    public Vehicle() {}
    
    public Vehicle(int ownerId, String vehicleNumber, VehicleType vehicleType, String make, String model) {
        this.ownerId = ownerId;
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.make = make;
        this.model = model;
        this.status = VehicleStatus.ACTIVE;
    }
    
    // Getters and Setters
    public int getVehicleId() {
        return vehicleId;
    }
    
    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }
    
    public int getOwnerId() {
        return ownerId;
    }
    
    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }
    
    public String getVehicleNumber() {
        return vehicleNumber;
    }
    
    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }
    
    public VehicleType getVehicleType() {
        return vehicleType;
    }
    
    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }
    
    public String getMake() {
        return make;
    }
    
    public void setMake(String make) {
        this.make = make;
    }
    
    public String getModel() {
        return model;
    }
    
    public void setModel(String model) {
        this.model = model;
    }
    
    public int getYearOfManufacture() {
        return yearOfManufacture;
    }
    
    public void setYearOfManufacture(int yearOfManufacture) {
        this.yearOfManufacture = yearOfManufacture;
    }
    
    public String getEngineNumber() {
        return engineNumber;
    }
    
    public void setEngineNumber(String engineNumber) {
        this.engineNumber = engineNumber;
    }
    
    public String getChassisNumber() {
        return chassisNumber;
    }
    
    public void setChassisNumber(String chassisNumber) {
        this.chassisNumber = chassisNumber;
    }
    
    public FuelType getFuelType() {
        return fuelType;
    }
    
    public void setFuelType(FuelType fuelType) {
        this.fuelType = fuelType;
    }
    
    public String getColor() {
        return color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    public LocalDate getRegistrationDate() {
        return registrationDate;
    }
    
    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }
    
    public LocalDate getRegistrationValidity() {
        return registrationValidity;
    }
    
    public void setRegistrationValidity(LocalDate registrationValidity) {
        this.registrationValidity = registrationValidity;
    }
    
    public String getInsuranceNumber() {
        return insuranceNumber;
    }
    
    public void setInsuranceNumber(String insuranceNumber) {
        this.insuranceNumber = insuranceNumber;
    }
    
    public LocalDate getInsuranceValidity() {
        return insuranceValidity;
    }
    
    public void setInsuranceValidity(LocalDate insuranceValidity) {
        this.insuranceValidity = insuranceValidity;
    }
    
    public String getPollutionCertificateNumber() {
        return pollutionCertificateNumber;
    }
    
    public void setPollutionCertificateNumber(String pollutionCertificateNumber) {
        this.pollutionCertificateNumber = pollutionCertificateNumber;
    }
    
    public LocalDate getPollutionValidity() {
        return pollutionValidity;
    }
    
    public void setPollutionValidity(LocalDate pollutionValidity) {
        this.pollutionValidity = pollutionValidity;
    }
    
    public VehicleStatus getStatus() {
        return status;
    }
    
    public void setStatus(VehicleStatus status) {
        this.status = status;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    public String getOwnerName() {
        return ownerName;
    }
    
    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }
    
    public String getOwnerEmail() {
        return ownerEmail;
    }
    
    public void setOwnerEmail(String ownerEmail) {
        this.ownerEmail = ownerEmail;
    }
    
    @Override
    public String toString() {
        return "Vehicle{" +
                "vehicleId=" + vehicleId +
                ", vehicleNumber='" + vehicleNumber + '\'' +
                ", vehicleType=" + vehicleType +
                ", make='" + make + '\'' +
                ", model='" + model + '\'' +
                ", status=" + status +
                '}';
    }
}