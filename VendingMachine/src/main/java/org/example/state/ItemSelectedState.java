package org.example.state;

import org.example.VendingMachine;
import org.example.enums.Coins;

public class ItemSelectedState extends VendingMachineState{
    public ItemSelectedState(VendingMachine vendingMachine){
        super(vendingMachine);
    }

    @Override
    public void selectItems(String code) {
        System.out.println("Item already selected.");
    }

    @Override
    public void insertCoins(Coins coins) {
        vendingMachine.addBalance(coins.getValue());
        int price=vendingMachine.getSelectedItem().getPrice();
        if(vendingMachine.getBalance()>=price){
            System.out.println("Suffiecient amount received");
            vendingMachine.setVendingMachineState(new HasMoneyState(vendingMachine));
        }
    }

    @Override
    public void dispense() {
        System.out.println("Please insert sufficient money.");
    }

    @Override
    public void refund() {
        vendingMachine.reset();
        vendingMachine.setVendingMachineState(new IdleState(vendingMachine));
    }
}
