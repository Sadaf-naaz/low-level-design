package org.example;

import org.example.entity.*;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        List<User> users= addUser();
        List<Vehicle> vehicles =addVehicles();
        List<Store> stores =addStores(vehicles);

        VehicleRentalSystem rentalSystem = new VehicleRentalSystem(stores,users);
        User user= users.get(0);
        Location location= new Location("haroon nagar","patna","bihar");
        Store store= rentalSystem.getStores(location);
        List<Vehicle> storeVehicles= store.getVehicles() ;
        Reservation reservation= store.createReservation(user,storeVehicles.get(0));
        Bill bill= new Bill(reservation);
        Payment payment= new Payment(bill);
        store.completeReservation(reservation.getReservationId());



    }

    private static List<Store> addStores(List<Vehicle> vehicles) {
        List<Store> stores= new ArrayList<>();
        Store store1= new Store("123",new Location("haroon nagar","patna","bihar"));
        store1.setVehicles(vehicles);
        return stores;
    }

    private static List<Vehicle> addVehicles() {
        List<Vehicle> vehicles= new ArrayList<>();
        Vehicle car1=new Car("car1","123","XUV","HONDA","236","230",6,400);
        Vehicle car2=new Car("car2","124","XUV","HONDA","236","230",6,400);
        vehicles.add(car1);
        vehicles.add(car2);
        return vehicles;
    }

    private static List<User> addUser() {
        List<User> users= new ArrayList<>();
        User user1= new User("1","sadaf","2324324");
        User user2= new User("2","sadaf","2324324");
        users.add(user2);
        users.add(user1);
        return users;

    }
}