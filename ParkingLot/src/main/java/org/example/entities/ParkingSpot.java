package org.example.entities;

import org.example.vehicles.Vehicle;
import org.example.vehicles.VehicleSize;

public class ParkingSpot{
    private final String spotId;
    private Boolean isOccupied;
    private Vehicle parkedVehicle;
    private final VehicleSize spotSize;
    public ParkingSpot(String spotId, VehicleSize spotSize){
        this.spotId=spotId;
        this.spotSize=spotSize;
        this.parkedVehicle=null;
        this.isOccupied=false;
    }
    public String getSpotId (){
        return spotId;
    }

    public VehicleSize getSpotSize() {
        return spotSize;
    }
    public Boolean isOccupied(){
        return isOccupied;
    }
    public synchronized Boolean isAvailable(){
        return !isOccupied;
    }
    public synchronized void parkVehicle(Vehicle vehicle){
        this.parkedVehicle=vehicle;
        isOccupied=true;
    }
    public synchronized void unparkVehicle(){
        this.parkedVehicle=null;
        isOccupied=false;
    }

    public Boolean canFitVehicle(Vehicle vehicle) {
        if(isOccupied)return false;
        switch(vehicle.getSize()){
            case SMALL:
                return spotSize==VehicleSize.SMALL;
            case MEDIUM:
                return spotSize==VehicleSize.MEDIUM;
            case LARGE:
                return spotSize==VehicleSize.LARGE;
            default:
                return false;

        }
    }
}