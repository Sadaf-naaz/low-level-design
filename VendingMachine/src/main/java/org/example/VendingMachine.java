package org.example;

import org.example.entity.Inventory;
import org.example.entity.Item;
import org.example.enums.Coins;
import org.example.state.IdleState;
import org.example.state.VendingMachineState;

public class VendingMachine {
    private static VendingMachine instance;
    private final Inventory inventory=new Inventory();
    private VendingMachineState vendingMachineState;
    private int balance;
    private String selectedItemCode;

    public VendingMachine(){
        this.vendingMachineState=new IdleState(instance);
    }

    public static VendingMachine getInstance() {
        if(instance==null) instance=new VendingMachine();
        return instance;
    }

    public Item addItem(String code, String name, int price, int quantity){
        Item item=new Item(code,name,price);
        inventory.addItem(code,item,quantity);
        return item;
    }

    public void selectItem(String code){
        vendingMachineState.selectItems(code);
    }

    public void insertCoins(Coins coins){
        vendingMachineState.insertCoins(coins);
    }

    public void dispence(){
        vendingMachineState.dispense();
    }

    public void setSelectedItemCode(String selectedItemCode) {
        this.selectedItemCode = selectedItemCode;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public Item getSelectedItem() {
        return inventory.getItem(selectedItemCode);
    }

    public int getBalance() {
        return balance;
    }

    public void setVendingMachineState(VendingMachineState vendingMachineState) {
        this.vendingMachineState = vendingMachineState;
    }

    public void reset(){
        balance=0;
        selectedItemCode=null;
    }
    public void addBalance(int value){
        balance+=value;
    }
    public void dispenseItem(){
        Item item=inventory.getItem(selectedItemCode);
        if(balance>=item.getPrice()){
            inventory.reduceStock(selectedItemCode);
            balance-=item.getPrice();
            System.out.println("Item Dispensed "+item.getName());
            if(balance==0){
                System.out.println("Returning change "+balance);
            }
        }
        reset();
        setVendingMachineState(new IdleState(instance));
    }

    public void refundBalance() {
        balance=0;
    }
}
