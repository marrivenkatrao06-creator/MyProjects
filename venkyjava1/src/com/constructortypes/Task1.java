package com.constructortypes;
//find the object count in a class without using blocks

public class Task1 {
	static  int count=0;
	 Task1(){
		 count++;
		 
	 }

	public static void main(String[] args) {
	System.out.println("main started");
	 Task1 t= new  Task1();
	 Task1 t1= new  Task1();
	 Task1 t2= new  Task1();
	 Task1 t4= new  Task1();
	
	 System.out.println("objects count:"+count);
	
	
	System.out.println("main ended");

	}

}
