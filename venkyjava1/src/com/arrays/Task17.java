package com.arrays;

public class Task17 {
	//rows can convert columns ,columans can convert row

	public static void main(String[] args) {
		int[][] A = { { 1, 2 }, { 3, 4 } };
		int[] B = new int[A.length];
		for (int i = 0; i < A.length; i++) {
			for (int j = 0; j < A.length; j++) {
				System.out.print(A[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println("***********");
		for (int k = 0; k < A.length; k++) {
			for (int l = 0; l < A.length; l++) {
				System.out.print(A[l][k] + " ");
			}
			System.out.println();

		}
	}
}
