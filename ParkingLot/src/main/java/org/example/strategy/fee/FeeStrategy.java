package org.example.strategy.fee;

import org.example.entities.ParkingTicket;

public interface FeeStrategy{
    double calculate(ParkingTicket ticket);
}