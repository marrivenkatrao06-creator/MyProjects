package com.logicalStament;

import java.util.Scanner;

public class Ifelse {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter age:");
		int a=s.nextInt();
		if(a>18) {
			System.out.println("Congartes You are eligbule for Vote");
			System.out.println("enter you adhar number:");
		}
		else {
			System.out.println("You are not eligbule");
			System.out.println("You can wait for :"+(18-a)+"years");
		}
		s.close();
	}

}
