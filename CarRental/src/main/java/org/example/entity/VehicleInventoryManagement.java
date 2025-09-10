package org.example.entity;

import java.util.ArrayList;
import java.util.List;

public class VehicleInventoryManagement {
    private List<Vehicle> vehicles ;

    public VehicleInventoryManagement(List<Vehicle> vehicles){
        this.vehicles=vehicles;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }


}
