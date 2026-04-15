package com.langfunda;
import java.util.Scanner;

public class Typesofmethods2 {
	//no return type + no args
	//with return type +no args
	//with return type +with args
	
	
	

	public static void main(String[] args) {
		System.out.println("main method started");
		// in scanner can use can import scanner class --import java.util.Scanner;
		//to read the elements from the console
		Scanner sc=new Scanner(System.in);
		System.out.println("enter name:");
		String name=sc.next(); //in scanner class some methods are there in that next() is string method. 
		System.out.println("enter age:");
		int age=sc.nextInt();
		System.out.println("enter phone:");
		long phone=sc.nextLong();
		//creating object of a class
		Typesofmethods2 t= new Typesofmethods2();
		//calling method useing referance variable
		t.getname(name);
		t.getage(age);
		t.getphone(phone);
		
		System.out.println("main method started");
		}
	void getname(String n) {
		System.out.println("enter name:"+n);
		
	}
	void getage(int n) {
		System.out.println("enter age:"+n);
	}
	void getphone(long n) {
		System.out.println("enter age:"+n);
	}

}
