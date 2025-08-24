package org.example.state;

import org.example.VendingMachine;
import org.example.enums.Coins;

public class HasMoneyState extends VendingMachineState{
    public HasMoneyState(VendingMachine vendingMachine){
        super(vendingMachine);
    }

    @Override
    public void selectItems(String code) {
        System.out.println("Item already selected.");
    }

    @Override
    public void insertCoins(Coins coins) {
        System.out.println("Already received full amount.");
    }

    @Override
    public void dispense() {
        System.out.println("Dispensing item");
        vendingMachine.setVendingMachineState(new DispensingState(vendingMachine));
        vendingMachine.dispenseItem();
    }

    @Override
    public void refund() {
        vendingMachine.refundBalance();
        vendingMachine.reset();
        vendingMachine.setVendingMachineState(new IdleState(vendingMachine));
    }
}
