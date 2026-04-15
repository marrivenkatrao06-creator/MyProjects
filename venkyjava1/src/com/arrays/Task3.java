package com.arrays;
//duplicated remove
public class Task3 {

	public static void main(String[] args) {
		int[] a = { 1, 2, 2, 3, 4, 4, 5 };
		int[] B = new int[a.length];
		int k = 0;
		//boolean st = false;
		for (int i = 0; i < a.length; i++) {
			boolean st = false;
			for (int j = 0; j < k; j++) {
				if (a[i] == B[j]) {
					st = true;
					break;
					}
			}
			if (!st) {
				B[k] = a[i];
				k++;
			}
}
		for (int i = 0; i < k; i++)
			System.out.println(B[i]);

	}

}
