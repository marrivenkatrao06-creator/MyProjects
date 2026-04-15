package com.arrays;

import com.mysql.cj.protocol.x.SyncFlushDeflaterOutputStream;

public class Selection_sort {

	public static void main(String[] args) {
		System.out.println("main method started !!");
		int []arr= {20,15,23,2,5,8,1};
		int temp=0;
		for(int i=0;i<arr.length;i++) {
			int min=i;
			
			//System.out.println("min "+arr[min]);
			
			for(int j=i+1;j<arr.length;j++) {
				System.out.println("min "+arr[min]);
				System.out.println("j "+arr[j]);
				if(arr[j] < arr[min]) {
					//System.out.println("min"+min);
					//System.out.println(j);
					min=j;
					
				
					//System.out.println("     -->"+arr[j]);
				}
			}
			temp=arr[i];
			
			arr[i]=arr[min];
			arr[min]=temp;
			
		}
		for(int a:arr)
			System.out.print(a+" ");
			
		System.out.println("main method ended!!");

	}

}
// unsorted Arry===20,15,23,2,5,8,1
//1 2 23 15 5 8 20
//1 15 23 2 5 8 20
//1 2 23 15 5 8 20
//1 2 5 15 23 8 20
//1 2 5 8 23 15 20
//1 2 5 8 15 23 20
//1 2 5 8 15 20 23------final
