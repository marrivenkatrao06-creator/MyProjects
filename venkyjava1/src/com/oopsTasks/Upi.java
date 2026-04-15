package com.oopsTasks;

import java.util.Scanner;

public class Upi implements Payment{

	

	@Override
	public void paybill() {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter A UPI id:");
		long id=s.nextLong();
		System.out.println("Enter Amount:");
		double amount=s.nextDouble();
		System.out.println("your UPI Id"+id   +"amount"+amount);
		System.out.println("Done by upi Payment!!");
		s.close();
	}

}
