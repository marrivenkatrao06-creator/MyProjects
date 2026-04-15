package com.oopsTasks;

import java.util.Scanner;

public class Creditcard implements Payment {

	

	@Override
	public void paybill() {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter A Credit id:");
		long id=s.nextLong();
		System.out.println("Enter Amount:");
		double amount=s.nextDouble();
		System.out.println("your UPI Id"+id   +"amount"+amount);
		s.close();
		System.out.println("Done By Credit card");
		
	}

}
