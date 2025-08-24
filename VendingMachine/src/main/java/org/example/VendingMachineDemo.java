package org.example;

import org.example.enums.Coins;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class VendingMachineDemo {
    public static void main(String[] args) {
        VendingMachine vendingMachine=VendingMachine.getInstance();
        vendingMachine.addItem("A1","item1",20,5);
        vendingMachine.addItem("A2","item2",25,3);
        vendingMachine.addItem("A3","item3",10,4);

        vendingMachine.selectItem("A1");

        vendingMachine.insertCoins(Coins.TEN_RUPEES);
        vendingMachine.insertCoins(Coins.TEN_RUPEES);

        vendingMachine.dispence();

    }
}