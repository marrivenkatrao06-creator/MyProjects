package com.arrays;

public class Arrays1 {
//WAP to print an array with 10 elements...?
	public static void main(String[] args) {
		System.out.println("Main method Start!!");
		//Declartion
		int [] numbers;
		//Creation
		numbers=new int[10];
		//Initalization
		numbers[0]=10;
		numbers[1]=18;
		numbers[2]=45;
		numbers[3]=1;
		numbers[4]=4;
		//Represent an array
//		for(int i=0;i<numbers.length;i++) {
//			System.out.print(numbers[i]+" ");
//		}
		for(int n:numbers) {
			System.out.print(n+" ");
		}
		

	}

}
