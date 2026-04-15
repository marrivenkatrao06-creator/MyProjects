package com.accessmodifiers01;

public class Demo2_private {
	// to check This program will use to access data from demo1 class private data can in this class is possibule or not

	public static void main(String[] args) {
		//this feild demo1.num is not visible 
		///We cannot access from  one place to another place
		System.out.println("main start");
		//private data can't access in out side off the class

		//		Demo1_private obj=new Demo1_private;//The constructor Demo1() is not visible--in demo1 constructor is avalibule that constructor is private thats why obj will not create here ---that const 
//		System.out.println(obj.num); //The field Demo1.num is not visible
//		System.out.println(obj.name);
		

		

	}

}
