package com.arrays;

public class Task8 {
//WAP to find the pair of elements whose sum is equal to give number
	//output:  2+10=12     10+2=12
	public static void main(String[] args) {
		int [] A= {2,4,6,8,10};
		int b=12;
		int d = 0;
		for(int i=0;i<A.length;i++) {
		for(int j=0+1;j<A.length;j++) {
			d=A[i]+A[j];	
		if(b==d) {
			System.out.print(A[i]+" ");
			System.out.print(A[j]+" ");
			System.out.println("  ");
		}

	}
		}
	}
}

