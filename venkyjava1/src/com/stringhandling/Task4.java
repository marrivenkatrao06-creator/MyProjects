package com.stringhandling;

import java.util.Scanner;

public class Task4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
	
		System.out.println("Enter a string:");//aaabbc
		String name=s.next();
		int [] arr=new int[127];
		for(int i=0;i<name.length();i++) {
			arr[name.charAt(i)]=arr[name.charAt(i)]+1;
		}
		
//		int max=0;
//		char maxchar=' ';
		
		for(int j=0;j<arr.length;j++) {
			if(arr[j]!=0) {
				int g=j;
				char m=(char)g;
				System.out.println(m+" "+arr[j]);
			}
//			maxchar=name.charAt(j);
//			max=j;
			}
//		System.out.println("char:"+maxchar);
//		System.out.println("count:"+arr[max]);
		
		
		
		

	}

	
	

}
