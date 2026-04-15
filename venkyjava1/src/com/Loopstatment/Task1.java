package com.Loopstatment;

import java.util.Scanner;

public class Task1 {

	public static void main(String[] args) {
		System.out.println("main start");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int a = sc.nextInt();
		// System.out.println("enter number:");
		// int b=sc.nextInt();
		int count = 1;
		for (int i = 1; i <= a; i++) {
			//count++;
			count=count*i;
			

		}
		System.out.println(count);
	}

}
