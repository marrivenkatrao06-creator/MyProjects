package com.logicalStament;

import java.util.Scanner;

public class Switchcase3 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter A week name:");
		String week = s.next();
		switch (week) {
		case "monday" -> {
			System.out.println("all mondays lasy day");
			System.out.println("But I love To go Vcube Classes");
		}
		case "tuseday", "wenesday", "thurday" -> System.out.println("rotinue days");
		case "friday" -> System.out.println("weekend mood start");
		case "saturday", "sunday" -> System.out.println("happy weeked & fun day");
		default -> System.out.println("The entered week is not avalibule");
		}
		s.close();
	}

}
