package com.Atm;

import java.util.Scanner;
//no need to create obj interface 

public class Atm_driver implements Atm_interface {
	static Scanner s = new Scanner(System.in);
	Atm_pojo b = new Atm_pojo();

	public static void main(String[] args) {
		Atm_driver a = new Atm_driver();
		a.create_account();

		System.out.println("1.Dispaly User Details");
		System.out.println("2.Deposite");
		System.out.println("3.Withdraw");
		System.out.println("4.Check Balnce");
		System.out.println("5.pin Change");
		System.out.println("Select The Requirement:");
		int sel = s.nextInt();
		switch (sel) {

		case 1:
			a.disply_user();
			break;
		case 2:
			a.deposite();
			break;
		case 3:
			a.withdraw();
			break;
		case 4:
			a.check_balnce();
			break;
		case 5:
			a.pin_change();

		}
	}

	@Override
	public void create_account() {
		System.out.println("----Welcome To ATM-----");
		System.out.println("Enter Account Number:");
		int acc = s.nextInt();
		b.setAccount_number(acc);
		System.out.println("Enter Name:");
		String name = s.next();
		b.setName(name);
		System.out.println("Set pin:");
		int pin = s.nextInt();
		b.setPin(pin);
		System.out.println("Enter Amount:");
		double am = s.nextDouble();
		b.setFrst_amount(am);
		System.out.println("Succesfully Created Your Account");

	}

	@Override
	public void disply_user() {
		System.out.println("Holder name:" + b.getName());
		System.out.println("Account Number:" + b.getAccount_number());

	}

	@Override
	public void deposite() {
		System.out.println("Enter Deposite Amount:");
		double amo = s.nextDouble();
		double total = b.getFrst_amount() + amo;
		System.out.println("Deposite Successfully Completed");
		System.out.println("After Deposite Balnce is:" + total);
		b.setBalnce(total);

	}

	@Override
	public void withdraw() {
		// TODO Auto-generated method stub
		System.out.println("Enter Withdraw Amount:");
		double withdr = s.nextDouble();
		System.out.println("Enter Your Pin:");
		int pp = s.nextInt();
		if (b.getPin() == pp) {
			if (b.getBalnce() >= withdr) {
				double c = b.getFrst_amount() - withdr;
				System.out.println("Withdraw is Successfully Completed");
				System.out.println("Your Balnce is:" + c);
				b.setBalnce(c);

			}

			else {
				System.out.println("Your Amount is Less");
			}
		} else {
			System.out.println("Invalid Pin!!");
		}

	}

	@Override
	public void check_balnce() {
		// TODO Auto-generated method stub
		System.out.println("Enter Your Pin:");
		int p1 = s.nextInt();
		if (b.getPin() == p1) {
			System.out.println("Your Balnce is:" );
		}

	}

	@Override
	public void pin_change() {
		// TODO Auto-generated method stub
		System.out.println("Enter Your Old pin:");
		int pin = s.nextInt();
		if (pin == b.getPin()) {
			System.out.println("Enter new Pin:");
			int np = s.nextInt();
			System.out.println("Successfully Generated Your Pin");
			b.setPin(np);
		} else {
			System.out.println("Invalid Pin");
		}

	}

}
