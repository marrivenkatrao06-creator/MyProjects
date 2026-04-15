package com.arrays;

public class Task24 {

	public static void main(String[] args) {
		int arr[]= {92,86,99,18,36,41};//---->{90,90,100,20,40,40}
//		int arr1[]= {90,100,20,40};
		int count=0;
		int coun1=0;
				for(int i=0;i<arr.length;i++) {
					count=arr[i]%10;
					coun1=arr[i]/10;
					if(count>5) {
						arr[i]=(coun1+1)*10;
					}else {
						arr[i]=((coun1)*10);
					}
				}
				for(int i=0;i<arr.length;i++) {
		System.out.println(arr[i]);
				}

	}

}
