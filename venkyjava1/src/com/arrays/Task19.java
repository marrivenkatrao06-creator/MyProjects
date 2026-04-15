package com.arrays;

public class Task19 {

	public static void main(String[] args) {
		int A[] = { 10, 2, 9, 6, 13, 27, 96 };
		int sum=0;
		int max=0;
		int buy_day=0;
		int sale_day=0;
		
		
		for (int i = 0; i < A.length; i++) {
			for (int j = i + 1; j < A.length; j++) {
				if(A[j]>A[i]) {
					 sum=A[j]-A[i];
				}else {
					sum=A[j]-A[i];
				}if(sum>max) {
					max=sum;
					buy_day=i;
					sale_day=j;
					
				}
			}
		}
		System.out.println("maximum profit:"+max);
		System.out.println("buy_day:"+buy_day);
		System.out.println("sale_day:"+sale_day);
	}
				
			}