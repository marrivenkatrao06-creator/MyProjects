package com.Loopstatment;

import java.util.Scanner;

public class For10_prime1 {
//WAP to print frist 10 prime numbers...?
	static boolean prime(int n) {
		boolean stu = true;
		if (n == 0 || n == 1) {
			stu=false;
		}
		else {
		for (int i = 2; i < n; i++) {
			if (n % i == 0) {
				stu=false;
				break;
			}
		}
}
return stu;
}

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter A Number: ");
		int num = s.nextInt();
		prime(num);
		prime1(num);
		if(num<=1) {
			System.out.print("There is no prime");
		}
		else {
		for(int i=2;i<num;i++) {
			if(prime(i)) {
				System.out.print(i +" ");
			}
			
		}

		s.close();
	}
	}
	static void prime1(int num) {
		int i=0;
		while(i<num) {
			
			
		}
		
	}
}

	
		




