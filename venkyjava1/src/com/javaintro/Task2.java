package com.javaintro;

public class Task2 {
	static int count;

	{//how many objects are created in this programm

		//count++;
	//System.out.println(count);

}

	public static void main(String[] args) {
		System.out.println("main method started");
		
		Task2 t= new Task2();
		Task2 t2= new Task2();
		Task2 t3= new Task2();
	}
	{

		count++;
	System.out.println(count);

}

}
