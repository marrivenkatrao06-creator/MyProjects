package com.arrays;

import java.util.Scanner;

public class Arrays6 {
//WAP to read the elements from a console for an array...?
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter size of array:");
		int size = s.nextInt();
		int[] n = new int[size];

		for (int i = 0; i < size; i++) {
			System.out.println("Enter Array of " + i + " value:");
			int val = s.nextInt();
			n[i] = val;
		}
		for (int j = 0; j < n.length; j++) {
			System.out.print(n[j] + " ");
		}

		s.close();
	}

}
