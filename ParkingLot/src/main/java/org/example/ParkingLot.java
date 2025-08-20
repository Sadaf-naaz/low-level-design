package org.example;

import org.example.entities.ParkingFloor;
import org.example.entities.ParkingSpot;
import org.example.entities.ParkingTicket;
import org.example.strategy.fee.FeeStrategy;
import org.example.strategy.fee.VehicleBasedFeeStrategy;
import org.example.strategy.parking.NearestFirstStrategy;
import org.example.strategy.parking.ParkingStrategy;
import org.example.vehicles.Vehicle;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class ParkingLot{
    private static ParkingLot instance;
    private final List<ParkingFloor> floors=new ArrayList<>();
    private final Map<String, ParkingTicket> activeTickets;
    private FeeStrategy feeStrategy;
    private ParkingStrategy parkingStrategy;

    public ParkingLot(){
        this.feeStrategy=new VehicleBasedFeeStrategy();
        this.parkingStrategy=new NearestFirstStrategy();
        this.activeTickets=new ConcurrentHashMap<>();
    }
    public static synchronized ParkingLot getInstance(){
        if(instance==null){
            instance= new ParkingLot();
        }
        return instance;
    }
    public void addFloor(ParkingFloor floor){
        floors.add(floor);
    }
    public void setFeeStrategy (FeeStrategy feeStrategy) {
        this.feeStrategy = feeStrategy;
    }

    public void setParkingStrategy(ParkingStrategy parkingStrategy) {
        this.parkingStrategy = parkingStrategy;
    }

    public Optional<ParkingTicket> parkVehicle(Vehicle vehicle){
        Optional<ParkingSpot> availableSpot= parkingStrategy.findSpot(floors,vehicle);
        if(availableSpot.isPresent()){
            ParkingSpot spot= availableSpot.get();
            spot.parkVehicle(vehicle);
            ParkingTicket ticket= new ParkingTicket(vehicle,spot);
            activeTickets.put(vehicle.getLicenseNumber(), ticket);
            return Optional.of(ticket);
        }
        return Optional.empty();
    }

    public Optional<Double> unparkVehicle(String licenseNumber){
        ParkingTicket ticket=activeTickets.remove(licenseNumber);
        if(ticket==null){
            System.out.println("ticket not found");
            return Optional.empty();
        }
        ticket.setExitTimeStamp();
        ParkingSpot spot=ticket.getSpot();
        spot.unparkVehicle();
        Double parkingFees=feeStrategy.calculate(ticket);
        return Optional.of(parkingFees);
    }
}