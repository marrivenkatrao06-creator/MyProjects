package com.oopsTasks;

import java.util.Scanner;

public class Atm1_class1 implements Atm1_interface1{
	Scanner sc=new Scanner(System.in);
	PojoAtm obj=new PojoAtm();
	@Override
	public int deposit() {
		System.out.println("Enter the Balance to Deposit !");
		double balance=sc.nextDouble();
		System.out.println("your current balance is : "+obj.deposit(balance));
		System.out.println("Successfully deposited !");
		
		return 0;
	}

	@Override
	public void withDraw() {
		
	System.out.println("Enter the balance to withDraw");
	double balance1=sc.nextDouble();
	System.out.println("your current balance : "+obj.withdraw123(balance1));
	}

	@Override
	public double checkBalance() {
		
		double x=obj.getbalance();
		return x;
	}

	@Override
	public void pinChange() {
		System.out.println("Enter old the pin 4 digits !!");
		int old=sc.nextInt();
		System.out.println("Enter new pin");
		int newpin=sc.nextInt();
		obj.pinchange1(old, newpin);
		
		
	}

	@Override
	public void CreateAccount() {
		System.out.println("Enter Account NO !!");
		int x=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the name !!");
		String y=sc.nextLine();
		System.out.println("Enter the pin");
		int z=sc.nextInt();
		System.out.println("Enter the Blance !!");
		double a=sc.nextDouble();
		obj.setuser(x,y,z,a);
		System.out.println("Account Created successfully !!");
		
	}

	@Override
	public void displayUser() {
	System.out.println("Account number is : "+obj.getAccountNo());
	System.out.println("Name is : "+obj.getName());
    System.out.println("pin is : "+obj.getPin());
    System.out.println("Balance is : "+obj.getbalance());
	}
	
}
