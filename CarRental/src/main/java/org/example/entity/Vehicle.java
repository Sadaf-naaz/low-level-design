package org.example.entity;

import org.example.enums.VehicleType;

public abstract class Vehicle {
    private String vehicleId;
    private String licenseNumber;
    private String modelName;
    private String companyName;
    private String mileage;
    private String kmDriven;
    private int NoOfSeates;
    private int pricePerDay;
    private VehicleType vehicleType;

    public Vehicle(String vehicleId, String licenseNumber, String modelName, String companyName, String mileage, String kmDriven, int noOfSeates, int pricePerDay, VehicleType vehicleType) {
        this.vehicleId = vehicleId;
        this.licenseNumber = licenseNumber;
        this.modelName = modelName;
        this.companyName = companyName;
        this.mileage = mileage;
        this.kmDriven = kmDriven;
        NoOfSeates = noOfSeates;
        this.pricePerDay = pricePerDay;
        this.vehicleType=vehicleType;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getMileage() {
        return mileage;
    }

    public void setMileage(String mileage) {
        this.mileage = mileage;
    }

    public String getKmDriven() {
        return kmDriven;
    }

    public void setKmDriven(String kmDriven) {
        this.kmDriven = kmDriven;
    }

    public int getNoOfSeates() {
        return NoOfSeates;
    }

    public void setNoOfSeates(int noOfSeates) {
        NoOfSeates = noOfSeates;
    }

    public int getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(int pricePerDay) {
        this.pricePerDay = pricePerDay;
    }
}
