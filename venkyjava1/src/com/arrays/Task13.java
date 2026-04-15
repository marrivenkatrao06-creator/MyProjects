package com.arrays;

public class Task13 {

	public static void main(String[] args) {
		int[] A = { 5, 9, 10, 11, 5, 6, 1 }; // ----->{10,9,5,11,1,5,6}
		// for(int i=0;i<A.length;i++) {
		// if(A[i]==11) {
		// System.out.println(i);
		// }
		// }
		int mid = (A.length - 1) / 2;
		for(int i=0;i<A.length;i++) {
			if(i<mid) {
			for(int j=i+1;j<mid;j++) {
				if(A[i]<A[j]) {
					int temp=A[i];
					A[i]=A[j];
					A[j]=temp;
				}
				
			}
		}else if(i>mid) {
			for(int j=i+1;j<A.length;j++) {
				if(A[i]>A[j]) {
					int temp=A[i];
					A[i]=A[j];
					A[j]=temp;
				}
			}
		}
		}
			for(int m=0;m<A.length;m++) {
			System.out.print(A[m]+" ");
		}
	}
}
		

		

