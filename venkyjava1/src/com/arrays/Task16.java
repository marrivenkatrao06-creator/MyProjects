package com.arrays;

public class Task16 {

	public static void main(String[] args) {
		int[][] A = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
		for(int i=0;i<A.length;i++) {
			for(int j=0;j<A.length;j++) {
			System.out.print(" "+A[i][j]);
		}
		System.out.println();
		
	}
		System.out.println("**********************");
	for(int m=0;m<A.length;m++)	{
		for(int n=0;n<A.length;n++) {
			if(m==0 || m==1 ) {
				int temp=A[m][1];
				A[m][3]=A[m][1];
				}
			else {
				A[m][n]=A[m][n]*2;
			}
		}
	}
	for(int p=0;p<A.length;p++) {
		for(int q=0;q<A.length;q++) {
			System.out.print(" "+A[p][q]);
		}
		System.out.println();
	}
		

}
}
