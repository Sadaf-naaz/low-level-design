package org.example.state;

import org.example.VendingMachine;
import org.example.enums.Coins;

public abstract class VendingMachineState {
    public VendingMachine vendingMachine;
    public VendingMachineState(VendingMachine vendingMachine){
        this.vendingMachine=vendingMachine;
    }
    public abstract void selectItems(String code);
    public abstract void insertCoins(Coins coins);
    public abstract void dispense();
    public abstract void refund();
}
