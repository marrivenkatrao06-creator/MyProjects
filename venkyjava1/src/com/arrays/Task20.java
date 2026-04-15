package com.arrays;

public class Task20 {
// ----% means reminder ;/ means cofficient
	public static void main(String[] args) {
		int[] A = { 1, 12, 133, 15, 2 };

		int result = 0;
		for (int i = 0; i < A.length; i++) {
			int count = 0;
			int e=A[i];
			while (A[i] > 0) {
				result = A[i] % 10;
				A[i] = A[i] / 10;
				count++;
			}
				String s = "";
				String s1 = s + e + count;
				System.out.println(s1);

			}

		
	}
}