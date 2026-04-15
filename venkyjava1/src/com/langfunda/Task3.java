package com.langfunda;

public class Task3 {

	String na = "venky";
	int in = 500;
	int rate = 1500;

	public static void main(String[] args) {
		System.out.println("main started");
		Task3 t = new Task3();
		t.welcome();
		System.out.println("company name:"+t.na);
		System.out.println("total amount:"+t.totalamount(10));
		System.out.println("main ended");

	}

	String welcome() {
		return na;
	}
	int dailyrate() {
		return rate;
	}
	int insurance() {
		return in;
	}
	int baseamount(int days) {
		int m=dailyrate()*days;
		return m;
	}
	int totalamount(int days) {
		return baseamount(days)+insurance();
		
	}

	
	

}