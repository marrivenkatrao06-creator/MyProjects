package com.logicalStament;

import java.util.Scanner;

public class Nestedifelse {

	public static void main(String[] args) {
		System.out.println("Welcome to  Sai Matrimonial");
		Scanner S=new Scanner(System.in);
		System.out.println("What Is Your Name");
		String name=S.nextLine();
		System.out.println("Oky Mr."+name+" Shall We Start The Converstation");
		System.out.println("can you pls enter you assets & salry info");
		double asserts=S.nextDouble();
		System.out.println("salary also....");
		double sal=S.nextDouble();
		if(asserts>=5000000.00 && sal>=2500000.00) {
			System.out.println("Oh okay!");
			System.out.println("Enter Your Age");
			int age=S.nextInt();
			if(age >=21 && age <28) {
				System.out.println("Oh Nice");
				System.out.println("Enter Your Weight And Height");
				double Weight=S.nextDouble();
				System.out.println("Height also");
				double height=S.nextDouble();
				if(Weight>=60 && Weight<=72 && height>=5.5 && height>=6.2) {
					System.out.println("Your Profile Almost Matches To our Requirements!! We have Few more Quations");
				     System.out.println("Do You Have Siblings...?");
				     boolean sib=S.nextBoolean();
				     if(sib) {
				    	 System.out.println("Sorry you Can Leave For The day!");
				     }else {
				    	 System.out.println("We Will Come Back Later..");
				     }
				}
				else {
					System.out.println("Better to Join gym!! or You Are To Short");
				}
				
			}
			else {
				System.out.println("Your Age Is Not Matching With our Profile");
			}
		}
		else {
			System.out.println("Better Luck Next Time");
		}
	}

}
