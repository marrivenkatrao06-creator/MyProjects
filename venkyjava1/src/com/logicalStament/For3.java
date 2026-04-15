package com.logicalStament;

import java.util.Arrays;
import java.util.Scanner;

public class For3 {
//WAP to print factors or divisors of a given numbers...?
	// ex:input-6
	// ex:output-1,2,3,6

	// ex:input-9
	// ex:output-1,3,6

	// ex:input-12
	// ex:output-1,2,3,4,6,12

	// ex:input-24
	// ex:output-1,2,3,4,6,8,12
	// perfect number means sum of factors is = the give number
	// 1+2+4+7+14=28
	// 1+2+3=6

	static void factors(int num) {
		// This method To get factors in given number
		
		for (int i = 1; i <= num ; i++) {
			if (num % i == 0) {
				System.out.println(i);
				
			}
		}
}
		
static void perfect(int num) {
		//This method to check give number and factors of that number is same then that number is a perfect number
		int sum = 0;
		for (int i = 1; i <= num / 2; i++) {
			if (num % i == 0) {
				System.out.println(i + " ");
				sum += i;
			}
		}
		System.out.println(num);
		System.out.println("sum of factors(with out given number)" + sum);
		if (sum == num) {
			System.out.println("this is A perfest number");
		} else {
			System.out.println("Not a perfect number ");
		}

	}

	public static void main(String[] args) {
		System.out.println("main method start");
		System.out.println("Enter A number:");
		Scanner s = new Scanner(System.in);
		int number = s.nextInt();
		factors(number);
		perfect(number);
		s.close();
		System.out.println("Main method ended");
	}
}
