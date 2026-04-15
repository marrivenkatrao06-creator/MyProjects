package com.arrays;

public class Task14 {

	public static void main(String[] args) {
		int A[] = { 13, 2, 8, 4, 5, 1 }; // 13,8,5,1---->leaders
//		int c = 0;
//		for (int i = 0; i < A.length; i++) {
//			boolean s=true;
//			for (int j = i + 1; j < A.length; j++) {
//				if (A[j] > A[i]) {
//					s=false;
//					break;
//				}
//			}
//			if(s) {
//				System.out.println(A[i]);
//			}
//		}


     	
        int maxx=A[A.length-1];
        System.out.println(maxx);
        for(int i=A.length-2;i>=0;i--) {
        	if(A[i]>maxx) {
        		System.out.println(A[i]+" ");
        		maxx=A[i];
        	}
        }
		
	}
}