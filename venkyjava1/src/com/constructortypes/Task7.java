package com.constructortypes;

import java.util.Scanner;

public class Task7 {
	void week() {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int day = sc.nextInt();
		switch (day) {
		case 1 -> System.out.println("manday");
		case 2 -> System.out.println("tuseday");
		case 3 -> System.out.println("wednesday");
		case 4 -> System.out.println("thurday");
		case 5 -> System.out.println("friday");
		case 6 -> System.out.println("saturday");
		case 7 -> System.out.println("sunday");
		case 8 -> System.out.println("invalid");
		}
	}

	public static void main(String[] args) {
		System.out.println("main start");
		Task7 a = new Task7();
		a.week();

		System.out.println("enddddd");

	}

}
