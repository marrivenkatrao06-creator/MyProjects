package com.logicalStament;

import java.util.Scanner;

public class Nestedswitchcase {

	public static void main(String[] args) {
		System.out.println("main Started");
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = s.nextInt();
		Nestedswitchcase b = new Nestedswitchcase();
		System.out.println(b.getday(n));
		s.close();
	}

	String getday(int day) {
		return switch (day) {
		case 1 -> "monday";
		case 2 -> "tuseday";
		case 3 -> "wednesday";
		case 5 -> "friday";
		case 4 -> "thursday";
		case 6,8 -> "saturday";
		case 7 -> "sunday";
		default -> "nuknown";
		};

	}

}
