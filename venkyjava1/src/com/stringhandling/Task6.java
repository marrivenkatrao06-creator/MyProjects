package com.stringhandling;

public class Task6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("main method started");
		String name="i love java";
		String []name1=name.split(" ");
		System.out.println(name1.length);
		for(int i=name1.length-1;i>=0;i--) {
			System.out.print(name1[i]+" ");
		}
//		 i=name1.length;
//		for(String i:name1) {
//			System.out.println(i);
//		}
	

	}

	

}
