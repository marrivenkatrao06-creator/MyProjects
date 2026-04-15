package com.arrays;

public class Task11 {

	public static void main(String[] args) {
		//int sum=0;
		//int ele=0;
		int pos=0;
		int max=0;
     int [][]A= {{1,2,3},{10,20,12},{7,8,9}};
     for(int i=0;i<A.length;i++) {
    	 for(int j=0;j<A.length;j++) {
    		 System.out.print(A[i][j]+"  ");
    	 }
    	  System.out.println();
     }
     System.out.println("*******");
     for(int m=0;m<A.length;m++) {
    	 int sum=0;
    	 for(int n=0;n<3;n++) {
    		 sum+=A[m][n];
    	 }
    	 if(sum>max) {
    		 max=sum; 
    		 pos=m;
    	 }
    	 System.out.println(sum);
     }
     for(int i=0;i<3;i++) {
    	 System.out.print(A[pos][i]+" ");
     }
     System.out.println("\nmax"+max);
    
  
     
	

}
}
