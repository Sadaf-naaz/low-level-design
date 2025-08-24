package org.example.state;

import org.example.VendingMachine;
import org.example.enums.Coins;

public class IdleState extends VendingMachineState{
    public IdleState(VendingMachine vendingMachine){
        super(vendingMachine);
    }
    @Override
    public void selectItems(String code) {
        if(!vendingMachine.getInventory().isAvailable(code)){
            System.out.println("Selected item is not available");
            return ;
        }
        vendingMachine.setSelectedItemCode(code);
        vendingMachine.setVendingMachineState(new ItemSelectedState(vendingMachine));
        System.out.println("Item selected "+code);
    }

    @Override
    public void insertCoins(Coins coins) {
        System.out.println("Please select items first");
    }

    @Override
    public void dispense() {
        System.out.println("No items selected");
    }

    @Override
    public void refund() {
        System.out.println("No items selected");
    }
}
