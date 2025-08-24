package org.example.enums;

public enum Coins {
    ONE_RUPEE(1),
    TWO_RUPEES(2),
    FIVE_RUPEES(5),
    TEN_RUPEES(10);

    private final int value;
    Coins(int  value) {
        this.value=value;
    }
    public int getValue(){
        return value;
    }
}
