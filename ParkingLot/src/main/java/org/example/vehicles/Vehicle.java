package org.example.vehicles;

public abstract class Vehicle{
    private final String licenseNumber;
    private final VehicleSize size;
    public Vehicle(String licenseNumber, VehicleSize size){
        this.size=size;
        this.licenseNumber=licenseNumber;

    }
    public String getLicenseNumber(){
        return licenseNumber;
    }
    public VehicleSize getSize(){
        return size;
    }

}