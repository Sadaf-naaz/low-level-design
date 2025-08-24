package org.example.entity;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Inventory {
    private Map<String,Integer> stockMap= new ConcurrentHashMap<>();
    private Map<String,Item> itemsMap= new ConcurrentHashMap<>();

    public void addItem(String code,Item item, int quantity){
        stockMap.put(code,quantity);
        itemsMap.put(code,item);
    }
    public Item getItem(String code){
        return itemsMap.get(code);
    }
    public void reduceStock(String code){
        stockMap.put(code,stockMap.get(code)-1);
    }

    public boolean isAvailable(String code){
        return stockMap.getOrDefault(code,0)>0;
    }


}
