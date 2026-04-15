package com.logicalStament;

import java.util.Scanner;

//public class Ifelse2 {
//if elseif ......else
//public static void main(String[] args) {
// dont write this way
//Scanner s = new Scanner(System.in);
//		System.out.println("Enter Your Marks:");
//		double marks = s.nextDouble();
//		if (marks > 100 || marks < 0) {
//			System.out.println(" invalid marks");
//		}else if( marks >=35) {
//			System.out.println("Just Passed");
//		}else if(marks > 60) {
//			System.out.println(" Grade D");
//		}else if(marks > 70) {
//			System.out.println("Grade C");
//		}else if(marks > 80) {
//			System.out.println(" Grade B");
//		}else if(marks >90) {
//			System.out.println("Grade A");
//		}else  {
//			System.out.println("Dont waste your time");
//		}
public class Ifelse2 {
	static void venky() {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter Marks:");
		double marks = s.nextDouble();
		if (marks > 100 || marks < 0) {
			System.out.println(" invalid marks");
		} else if (marks >= 90) {
			System.out.println("Grade A");
		} else if (marks > 80) {
			System.out.println(" Grade B");
		} else if (marks > 70) {
			System.out.println("Grade C");
		} else if (marks > 60) {
			System.out.println(" Grade D");
		} else if (marks > 35) {
			System.out.println("Just Passed");
		} else {
			System.out.println("Dont waste your time");
		}
		System.out.println("Repeate This process(boolean types):");
		boolean b=s.nextBoolean();
		if (b == true) {
			venky();
		} else {
			System.out.println("tq for used");
		}
	}
	

	public static void main(String[] args) {
		venky();
		
	}
}
