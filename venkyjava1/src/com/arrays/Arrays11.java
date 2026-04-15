package com.arrays;

import java.util.Scanner;

public class Arrays11 {
	// WAP to find the prime numbers form given Array...?
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a Size of Array:");
		int size = s.nextInt();
		int[] num = new int[size];
		System.out.println("Enter Array" + size + " Elements:");
		for (int i = 0; i < num.length; i++) {
			num[i] = s.nextInt();// ------->Enter Elements
		}
		System.out.println("prime numbers:");
		for (int i = 0; i < num.length; i++) {
			boolean stu = false;

			if (num[i] == 1 || num[i] == 0) {
				stu = true;
			}
			for (int j = 2; j <= num[i]/2; j++) {
				if (num[i] % j == 0) {
					stu = true;
				    break;
				}
			}
			if (!stu) {
				System.out.println("Prime Number For Given Array:"+ num[i]);
			}

		}

	}

}
