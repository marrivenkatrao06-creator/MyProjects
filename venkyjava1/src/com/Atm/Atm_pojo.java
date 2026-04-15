package com.Atm;

public class Atm_pojo {
	private int Account_number;
	private String name;
    private int pin;
    private double balnce;
    private double frst_amount;
    
	public double getFrst_amount() {
		return frst_amount;
	}
	public void setFrst_amount(double frst_amount) {
		this.frst_amount = frst_amount;
	}
	public int getAccount_number() {
		return Account_number;
	}
	public void setAccount_number(int account_number) {
		Account_number = account_number;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getPin() {
		return pin;
	}
	public void setPin(int pin) {
		this.pin = pin;
	}
	public double getBalnce() {
		return balnce;
	}
	public void setBalnce(double balnce) {
		this.balnce = balnce;
	}
}
