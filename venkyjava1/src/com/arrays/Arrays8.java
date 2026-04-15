package com.arrays;

public class Arrays8 {
//WAP to mix two arrays into a single array...?
	public static void main(String[] args) {
		int []a= {1,2,3,4};
		int []b= {5,6,7,9};
		//int d=a.length+b.length;
		int []c=new int[a.length+b.length];
		for(int i=0;i<a.length;i++) {
			c[i]=a[i];
		//System.out.print(c[i]+" ");--- error(index out off bouns)
		}for(int j=0;j<b.length;j++) {
			c[a.length+j]=b[j];
			//System.out.print(c[j]+" ");---->error (index out off bouns)
		}
		for(int m=0;m<c.length;m++) {
			System.out.print(c[m]+" ");
		}

	}

}
