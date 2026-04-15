package com.arrays;

public class Task18 {
	

	public static void main(String[] args) {
	int A[][]= {{1,2,3},{4,5,6},{7,8,9}};
	int b=A.length;
	for(int i=0;i<A.length;i++) {
		for(int j=0;j<A.length;j++) {
			System.out.print(A[i][j]+" ");
		}
		System.out.println();
	}
	System.out.println("************");
	for(int k=0;k<A.length;k++) {
		for(int l=b-1;l>=0;l--) {
			System.out.print(A[l][k]+" ");
		}
		System.out.println();
	}

	}

}
