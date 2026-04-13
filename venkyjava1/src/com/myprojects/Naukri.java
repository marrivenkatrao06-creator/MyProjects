package com.myprojects;

import java.util.Scanner;

public class Naukri {

	public static void main(String[] args) {
		System.out.println(" Welcome To Naukari...");
		Scanner s = new Scanner(System.in);
		System.out.println("Enter Your FullName:");
		String name = s.nextLine();
		System.out.println("Are Completed B.Tech:");
		boolean qua = s.nextBoolean();
		if (qua) {
			System.out.println("Which Branch: ");
			String branch = s.next();
			if (branch.equalsIgnoreCase("CSE") || branch.equalsIgnoreCase("ECE")) {
				System.out.println("Do You have Any year gap");
				boolean gap=s.nextBoolean();
				if (!gap) {
					
					System.out.println("Year Of passed:");
					int Year = s.nextInt();
					if (Year > 2024 || Year < 2026) {
						System.out.println("Do You Have Any Backlogs:");
						boolean back = s.nextBoolean();
						if (!back) {
							System.out.println("Do you Completed Final Year project");
							boolean pro = s.nextBoolean();
							if (pro) {
								System.out.println("What's Your Percentage in B.Tech:");
								double per = s.nextDouble();
								if (per > 6.0 && per < 7.5) {
									System.out.println("You Are Eligibule For Naukari");

								} else {
									System.out.println("Better to Next Time");
								}

							} else {
								System.out.println("Do Any Project");
							}}else {
							System.out.println("Complete Your Backlogs After you can try");
						}
					} else {
						System.out.println("Year of Passed:");
						int year = s.nextInt();

					}
				}
			} else {
				System.out.println("Complet Higer Eduacation");
			}
		}

	}
}
