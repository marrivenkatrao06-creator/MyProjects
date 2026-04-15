package com.stringhandling;

public class Task1 {
//  Write a Java Program to print unique elements in a Given String?
//			input:- programming
//			output:- p o i n

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name="programming";
		for(int i=0;i<name.length();i++) {
			int count=1;
			for(int j=0;j<name.length();j++) {
				if(name.charAt(i)==name.charAt(j)) {
					count++;
					
				}
				
				}
			if(count==2) {
				System.out.print(name.charAt(i)+" ");
				
			}
//			if(count >2) {
//				System.out.println(name.charAt(i)+" "+ count+" ");
//			}
		}

	}

}
