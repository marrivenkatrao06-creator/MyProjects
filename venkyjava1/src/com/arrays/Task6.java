package com.arrays;

public class Task6 {
	//30,40,50,10,20 ---->two rotation

	public static void main(String[] args) {
		int [] A= {10,20,30,40,50};
		
		
	
		int iterations=2;
		for(int j=0;j<iterations;j++) {
			int temp=A[0];
			for(int i=0;i<A.length-1;i++) {
				A[i]=A[i+1];
			}
			A[A.length-1]=temp;
		}
		
		for(int x:A) {
			System.out.print(x+" ");
			
		}
		
		

	}

}
