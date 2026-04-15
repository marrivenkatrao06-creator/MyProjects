package com.langfunda;

import java.util.Scanner;
//import java.util.Scanner

public class Assignment1 {

	void main(String[] args) {
		System.out.println("main started");
		Assignment1 x = new Assignment1();

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Fristname:");
		String n1 = sc.nextLine();
		System.out.println("Enter 2-Fristname:");
		String n3 = sc.next();
		System.out.println("Enter Lastname:");
		String n2 = sc.next();
		System.out.println("Enter 2-Lastname:");
		String n4 = sc.next();
		System.out.println("Enter Age:");
		int age1 = sc.nextInt();
		System.out.println("Enter2- Age:");
		int age2 = sc.nextInt();
		System.out.println("Enter Number:");
		long ph = sc.nextLong();
		System.out.println("Enter 2-Number:");
		long ph1 = sc.nextLong();
		System.out.println("Enter Roll:");
		byte roll = sc.nextByte();
		System.out.println("Enter 2-Roll:");
		byte roll1 = sc.nextByte();
		System.out.println("Enter Section:");
		char sec = sc.next().charAt(0);
		// byte roll=sc.nextByte();
		System.out.println("Enter Pin:");
		short pin = sc.nextShort();
		System.out.println("Enter Weight:");
		float weight = sc.nextFloat();
		System.out.println("Enter Height:");
		double height = sc.nextDouble();
		System.out.println("This Data is correct:");
		boolean b1 = sc.nextBoolean();
		System.out.println("This Data is 2-correct:");
		boolean b2 = sc.nextBoolean();

		fristname(n1);
		last(n2);
		full(n1, n2);
		Age(age1);
		phone(ph);
		rollnumber(roll);
		section(sec);
		pincode(pin);
		weight(weight);
		height(height);
		booleann(b1);
		// this is 2 person data
		sec2(n3);
		sec3(n4);
		sec4(n3, n4);
		sec5(age2);
		sec6(ph1);
		sec7(roll1);
		sec8(b2);

		System.out.println("main method ended");
	}

	void fristname(String n1) {
		System.out.println("************ user infoooo");

		System.out.println("Frist Name:" + n1);
	}

	void last(String n2) {
		System.out.println("Last Name:" + n2);
	}

	void full(String n1, String n2) {
		System.out.println("Full Name:" + n1 + (n2));
	}

	void Age(int agee) {
		System.out.println("User Age:" + agee);
	}

	void phone(long phone) {
		System.out.println("User Number:" + phone);
	}

	void rollnumber(byte roll) {
		System.out.println("User Roll:" + roll);
	}

	void pincode(short pin) {
		System.out.println("User Pincode:" + pin);
	}

	void weight(float we) {
		System.out.println("User Weight :" + we);
	}

	void height(double he) {
		System.out.println("user Height:" + he);
	}

	void section(char SE) {
		System.out.println("User Sectiont:" + SE);
	}

	void booleann(boolean b) {
		System.out.println("User data is:" + b);
	}

	void sec2(String m) {
		System.out.println("************ user 2 infoooo:");
		System.out.println("Frist Name:" + m);
	}

	void sec3(String n) {
		System.out.println("Last Name:" + n);
	}

	void sec4(String m, String n) {
		System.out.println("Full Name:" + m + (n));
	}

	void sec5(int agee) {
		System.out.println("User Age:" + agee);
	}

	void sec6(long p2) {
		System.out.println("User Number:" + p2);
	}

	void sec7(byte p2) {
		System.out.println("User Roll:" + p2);
	}

	void sec8(boolean b) {
		boolean g = b;
		Assignment1 x1 = new Assignment1();
		System.out.println("User data is correct:" + b);
		if (g == true) {
			sec3("abvcdd");
		} else {
			System.out.println("invalid");
		}
	}
}
