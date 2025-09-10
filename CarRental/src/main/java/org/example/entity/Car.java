package org.example.entity;

import org.example.enums.VehicleType;

public class Car extends  Vehicle{
    public Car(String vehicleId, String licenseNumber, String modelName, String companyName, String mileage, String kmDriven, int noOfSeates, int pricePerDay) {
        super(vehicleId, licenseNumber, modelName, companyName, mileage, kmDriven, noOfSeates, pricePerDay, VehicleType.CAR);
    }
}
