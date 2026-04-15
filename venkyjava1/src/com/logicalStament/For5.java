package com.logicalStament;

import java.util.Scanner;

public class For5 {
//WAP To Print The number is perfect or not?
	static void perfect(int num) {
		//without return type
		int sum=0;
		for(int i=1;i<num;i++) {
			if(num%i==0) {
				sum+=i;
			}
		}
		if(sum==num) {
			System.out.println("This Number is perfect");
		}else {
			System.out.println("This Number is not A perfect number");
		}
	}
	
	
	
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter A Number:");
		int number =s.nextInt();
		perfect(number);
		s.close();

	}

}
