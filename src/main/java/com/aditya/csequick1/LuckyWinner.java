package com.aditya.csequick1;


public class LuckyWinner {
    private int pin;
    private String name;
    private String prize;

    // Constructor Injection
    public LuckyWinner(int pin, String name, String prize) {
        this.pin = pin;
        this.name = name;
        this.prize = prize;
    }

    @Override
    public String toString() {
        return "LuckyWinner [PIN=" + pin + ", Name=" + name + ", Prize=" + prize + "]";
    }
}
