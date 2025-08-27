package com.aditya.csequick1;

public class Csedata {
	private int pin;
	private String name;
	private String branch;
	public int getPin() {
		return pin;
	}
	public Csedata() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Csedata(int pin, String name, String branch) {
		super();
		this.pin = pin;
		this.name = name;
		this.branch = branch;
	}
	@Override
	public String toString() {
		return "Csedata [pin=" + pin + ", name=" + name + ", branch=" + branch + "]";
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
}
