package com.arrays;

public class Arrays5 {
//WAP to find & max number from given array....?
	public static void main(String[] args) {
		int[] num = { 8, 4, 18, 9, 7, 45 };
		int max = num[0];
		int min = num[0];
//		for (int i = 0; i < num.length; i++) {
//			if (num[i] < min) {
//				min = num[i];
//			}
//			else if (num[i] > max) {
//				max = num[i];
//			}
		
			for (int i = 1; i < num.length; i++) {    //HERE down the 1 iteration
			if(num[i]<min) {
			min=num[i];
			}
			if(num[i]>max) {
				max=num[i];
			}
		}
		System.out.println("min:" + min);
		System.out.println("max:" + max);

	}

}
