package com.logicalStament;

import java.util.Scanner;

public class Ifelse1 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);

		System.out.println("Are You Attending the classes...?");
		boolean areyouattendingclassesdaily = s.nextBoolean();
		System.out.println("Are You completing assignments daily...?");
		boolean areyoucompletingassignmentsdaily = s.nextBoolean();
		System.out.println("Are You Attending the weekly exams...?");
		boolean areyouattendingtheweeklyexams = s.nextBoolean();
		System.out.println("Are You Attending the mock interviews...?");
		boolean areyouattendingthemocks = s.nextBoolean();
		s.close();
		if(areyouattendingclassesdaily && areyoucompletingassignmentsdaily && areyouattendingtheweeklyexams && areyouattendingthemocks) {
			System.out.println("You Will Get a Job In 6 Months");
		}
		else {
			System.out.println(" Pray The God Daily");
		}
		//if(areyouattendingclassesdaily == true&& areyoucompletingassignmentsdaily && areyouattendingtheweeklyexams && areyouattendingthemocks) 
	    // This will also possibule not come error
	}
	

}
