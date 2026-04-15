package com.arrays;

public class Task9 {

	public static void main(String[] args) {
		//boolean[] row=new boolean[A.length];
		
        System.out.println("main started");
        int [][]A= {{1,1,0},{1,1,1},{0,1,1}};
        boolean[] row=new boolean[A.length];
        boolean[] col=new boolean[A.length];
        for(int i=0;i<A.length;i++) {
           for(int j=0;j<A.length;j++) {	
              System.out.print(A[i][j]+" ");
           }
           System.out.println();
           }
        System.out.println("___________________");
        for(int x=0;x<A.length;x++) {
        	for(int y=0;y<A.length;y++) {
        	if(A[x][y]==0) {
        		row[x]=true;
        		col[y]=true;
        		}
        	}
        }
        		for(int m=0;m<A.length;m++) {
        			for(int n=0;n<A.length;n++) {
        				if(row[m]||col[n]) {
        					A[m][n]=0;
        				}
        			}
        		}
        		System.out.println(A);
	}
}






