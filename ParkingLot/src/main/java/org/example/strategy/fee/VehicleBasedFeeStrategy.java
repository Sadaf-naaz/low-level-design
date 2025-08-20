package org.example.strategy.fee;

import org.example.entities.ParkingTicket;

public class VehicleBasedFeeStrategy implements FeeStrategy{

    @Override
    public double calculate(ParkingTicket ticket){
        double rate = switch (ticket.getVehicle().getSize()) {
            case SMALL -> 20;   // ₹/hour
            case MEDIUM  -> 50;
            case LARGE-> 100;
        };
        long duration = ticket.getExitTimeStamp() - ticket.getEntryTimeStamp();
        long hours = (duration / (1000 * 60 * 60)) + 1;
        return hours*rate;
    }
}