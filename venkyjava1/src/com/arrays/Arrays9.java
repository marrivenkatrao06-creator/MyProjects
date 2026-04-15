package com.arrays;

import java.util.Scanner;

public class Arrays9 {
//WAP to print elements using 2D array...?
	//--->2D Array:Whenever we want represent rows and columns we can choose one of the concept called 2D arrays. 
	public static void main(String[] args) {
//		int [][] numbers=new int[2][3];    //frist is rows,second is colums
//		for(int i=0;i<2;i++) {
//			for(int j=0;j<3;j++) {
//				System.out.print(numbers[i][j]+" ");
//			}
//			System.out.println();
//		}
		//0 0 0 
		//0 0 0 
		
		
		

//		int [][]num=new int[2][3];
//		// 0 1 --->0 1 2 -->00 01 02
//		//               -->10 11 12
//		Scanner s=new Scanner(System.in);
//		System.out.println(num.length);
//		System.out.println(num[0].length);
//		System.out.println(num[1].length);
//		System.out.println("Enter 2D Array:");
//		for(int i=0;i<num.length;i++) {
//			for(int j=0;j<num[i].length;j++) {
//				num[i][j]=s.nextInt();
//			}
//		}
//		//System.out.println(num[0][1].length);//length cannot be resolved or is not a field
//		for(int i=0;i<num.length;i++) {
//			for(int j=0;j<num[i].length;j++) {
//				System.out.print(num[i][j]+" ");
//			}
//			System.out.println();
//		}
//		
		
		
		
		//For Each Loop
		int [][]num=new int[2][3];
		for(int[] n1:num) {
			for(int n:n1) {
				System.out.print(n+" ");
			}
			System.out.println();
		}
	}

}
