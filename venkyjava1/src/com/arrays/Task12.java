package com.arrays;

public class Task12 {

	public static void main(String[] args) {
       int []A= {1,2,3,4,5,6,7};
       int sum=0;
       for(int i=0;i<A.length;i++) {
    	   sum+=A[i];
       }
       System.out.println("sum of"+sum);
       int B=sum;
       int d=B/A.length-1;
      // System.out.println("avg of A"+B/A.length-1);
       System.out.println(d);
       int c=0;
       for(int j=0;j<A.length;j++) {
    	   if(c<A[j]) {
    	      c=A[j];
       }
	}
       System.out.println(c);

}
}
