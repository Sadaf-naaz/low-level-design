package org.example.entity;

import org.example.enums.ReservationStatus;
import org.example.enums.ReservationType;

import java.util.Date;
import java.util.UUID;

public class Reservation {
    private String reservationId;
    private User user;
    private Vehicle vehicle;
    private Date bookingDate;
    private Date bookedFrom;
    private Date bookedTill;
    private Location location;
    private ReservationStatus reservationStatus;
    private ReservationType reservationType;

    public String createReservation(User user, Vehicle vehicle){
        this.reservationId= UUID.randomUUID().toString();
        this.user=user;
        this.vehicle=vehicle;
        this.bookingDate=new Date();
        this.reservationStatus=ReservationStatus.SCHEDULED;
        this.reservationType=ReservationType.DAILY;

        return reservationId;
    }

    public String getReservationId() {
        return reservationId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }
}
