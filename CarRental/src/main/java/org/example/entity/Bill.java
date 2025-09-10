package org.example.entity;

public class Bill {
    Reservation reservation;
    double billAmount;
    boolean isBillPaid;

    public Bill(Reservation reservation){
        int rate=reservation.getVehicle().getPricePerDay();
        this.billAmount=rate;
        isBillPaid=false;
    }

}
