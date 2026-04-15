package com.arrays;

public class Task4 {

	public static void main(String[] args) {
		int[] a= {23,15,12,78};
//		int[] b=new int[a.length];
		for(int i=0;i<a.length;i++) {
		for(int j=i+1;j<a.length;j++) {
		int c=a[i]%10;
		int d=a[j]%10;
		System.out.println(c+" "+d);
		if(d<c) {
			int temp=a[j];
			a[j]=a[i];
			a[i]=temp;
		}
			
		}
		}
		for(int num: a) {
			System.out.print(num+" ");
		}
	}
}
	

