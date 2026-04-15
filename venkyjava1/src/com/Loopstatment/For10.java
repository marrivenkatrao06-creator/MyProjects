package com.Loopstatment;

import java.util.Scanner;

public class For10 {
//WAP to print given number is prime or not ...?
	static boolean prime(int n) {
		boolean stu = false;
		if (n == 0 || n == 1) {
			stu= true;
		}
		for (int i = 2; i < n; i++) {
			if (n % i == 0) {
				stu= false;
			}else {
				stu=true;
			}

		}

		return stu;

	}

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter A Number: ");
		int num = s.nextInt();
		boolean stu = prime(num);
		if (stu) {
			System.out.println("This Is  A Prime Number");
		} else {
			System.out.println("This Is A  Not Prime Number");
		}

		s.close();
	}

}
