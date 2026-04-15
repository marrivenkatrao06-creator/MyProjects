package com.logicalStament;

import java.util.Scanner;

//WAP To print factors or divisors of given number?
public class For4 {
	static void factors(int num) {
		// for(int i=1;i<=num;i++)-->start 1 to number(given number)
		for (int i = num; i != 0; i--) { // -->start num to 1
			if (num % i == 0) {
				System.out.print(i + " ");
			}
		}
	}

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter A number:");
		int number = s.nextInt();
		factors(number);
		s.close();

	}

}
