package com.logicalStament;

import java.util.Scanner;

public class Switchcase2 {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter Day:");
		int day=s.nextInt();
		switch(day) {
		case 1->System.out.println("Sunday");
		case 2 -> System.out.println("Tuseday");
		case 3 -> System.out.println("Tuseday");
		case 4 -> System.out.println("Wednessday");
		case 5 -> System.out.println("Thursday");
		case 6,60 -> System.out.println("Friday");
		case 7 -> System.out.println("Saturday");
		default -> System.out.println("invalid week");
		}

	}

}
