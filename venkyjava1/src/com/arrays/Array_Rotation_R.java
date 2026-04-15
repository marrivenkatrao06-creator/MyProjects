package com.arrays;

import java.util.Scanner;

public class Array_Rotation_R {
//input:1,2,3,4,5,6,7,8,9
// R	: 4 times
//output:5,6,7,8,9,1,2,3,4	
	public static void main(String[] args) {
		int []arr= {1,2,3,4,5,6,7,8,9};
		Scanner s=new Scanner(System.in);
		System.out.println("enter the how many times rotation:");
		int rot=s.nextInt();
		rotationalArray(arr,rot);
		System.out.println("Reverse array");
		
		for(int a:arr) {
			System.out.print(a+" ");
		}

		

	s.close();}
	static void rotationalArray(int b[],int rot) {
		int start=0;
		int end=b.length-1;
		reverse(b,start,end);     //step-1:Reverse the array
		
		reverse(b,start,rot-1);      //step2-reverse the frist half array
		
		reverse(b,rot,end);      //step-3:Reverse the second half array
		
		
	}
	static void reverse(int a[],int start,int end) {
	
		int temp=0;
		
		while(start<end) {
			temp=a[start];
			a[start]=a[end];
			a[end]=temp;
			start++;
			end--;
		}
		
		
		
	}

}
