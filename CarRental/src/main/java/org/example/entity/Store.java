package org.example.entity;

import java.util.ArrayList;
import java.util.List;

public class Store {
    private String storeId;
    private Location location;
    private List<Reservation> reservations= new ArrayList<>();
    private VehicleInventoryManagement vehicleInventoryManagement;

    public Store(String storeId, Location location) {
        this.storeId = storeId;
        this.location = location;
    }

    public List<Vehicle> getVehicles(){
        return vehicleInventoryManagement.getVehicles();
    }
    public void setVehicles(List<Vehicle> vehicles){
        vehicleInventoryManagement= new VehicleInventoryManagement((vehicles));
    }

    public Reservation createReservation(User user, Vehicle vehicle){
        Reservation reservation= new Reservation();
        reservation.createReservation(user,vehicle);
        reservations.add(reservation);
        return reservation;
    }

    public boolean completeReservation(String reservationId){
        this.reservations= reservations.stream().filter(reservation -> reservation.getReservationId()!=reservationId).toList();
        return true;

    }
}
