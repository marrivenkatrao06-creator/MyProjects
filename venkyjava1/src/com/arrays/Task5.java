package com.arrays;

public class Task5 {
	//find largest number in the array

	public static void main(String[] args) {
		System.out.println("main start");
		int [] A= {1,2,3,4,5};
		int B=A[0];
		int c;
		for(int i=0+1;i<A.length;i++) {
			if(B<A[i]) {
				B=A[i];
				//System.out.println();
				}
			}
		System.out.println(B);
		
		
		
		
		System.out.println("main ended");

	}

}
