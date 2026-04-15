package com.arrays;

public class Task7 {
//20,30,40,50,10
	public static void main(String[] args) {
		int [] A= {10,20,30,40,50};
		int temp=A[0];
		for(int i=0;i<A.length-1;i++) {
			A[i]=A[i+1];
			}
		A[A.length-1]=temp;
	for(int x:A) {
	    System.out.println(x);
}
}
}
