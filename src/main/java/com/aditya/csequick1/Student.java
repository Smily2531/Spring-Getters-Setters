package com.aditya.csequick1;

public class Student {
    private int pin;
    private String name;
    private String branch;

    // Default constructor
    public Student() {}

    // Parameterized constructor (optional)
    public Student(int pin, String name, String branch) {
        this.pin = pin;
        this.name = name;
        this.branch = branch;
    }

    // Getters and Setters
    public int getPin() {
        return pin;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    @Override
    public String toString() {
        return "Student [PIN=" + pin + ", Name=" + name + ", Branch=" + branch + "]";
    }
}
