package com.arrays;

import java.util.Arrays;

public class Task22 {

	public static void main(String[] args) {
		
		int[] A = { 1, 2, 3, 4 };
		int[] b =new int[A.length];
		for (int i = 0; i < A.length; i++) {
			int sum = 1;
			for (int j = 0; j < A.length; j++) {
				if (i != j) {
					
						sum *= A[j];
					}
				}
				b[i]=sum;
			}
		System.out.println(Arrays.toString(b));
		}
	}

