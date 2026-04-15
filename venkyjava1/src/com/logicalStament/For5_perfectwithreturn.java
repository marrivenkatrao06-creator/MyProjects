package com.logicalStament;

import java.util.Scanner;

public class For5_perfectwithreturn {
//perfect number to check with return type
	static boolean perfect(int n) {
		boolean stu = false;
		int sum = 0;
		for (int i = 1; i < n; i++) {
			if (n % i == 0) {
				System.out.println(i);
				sum = sum + i;
			}
		}
		System.out.println("sum"+sum);
		if (n == sum) {
			stu = true;
		}

		return stu;
	}

	public static void main(String[] args) {
		System.out.println("Enter A Number:");
		Scanner s = new Scanner(System.in);
		int num = s.nextInt();
		boolean flag = perfect(num);
		if (flag) {
			System.out.println("Give Number Is perfect Number");
		} else {
			System.out.println("Not A Perfect number");
		}
		s.close();
	}

}
