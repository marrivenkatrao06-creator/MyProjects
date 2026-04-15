package com.arrays;

import java.util.Arrays;

public class Task15 {

	public static void main(String[] args) {
            int []A= {1,2,3,4,5};
            int []B= {6,7,8,9,10};
            int d=(A.length+B.length);
            int []e=new int[d];
            for(int i=0;i<A.length;i++) {
            	e[i]=A[i];
            	for(int j=0;j<B.length;j++) {
            		e[A.length+j]=B[j];
        }
            	 System.out.println(" "+Arrays.toString(e));
	}
         
           // System.out.println(" "+Arrays.toString(e));
}
}

