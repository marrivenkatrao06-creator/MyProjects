package com.langfunda;
import java.util.Scanner;

//with return type +no args
//with return type +with args
public class Typesofmethods3 {
	  static Scanner sc=new Scanner(System.in);

	public static void main(String[] args) {
	
		System.out.println("main method started");
		Typesofmethods3 t=new Typesofmethods3();
		
		double sal=t.sal();
		double bouns=t.bouns();
		
		//System.out.println("total amount"+50000);
		System.out.println("total amount"+(sal + bouns));
		System.out.println("main method ended");

	}
	double sal() {
		//Scanner sc=new Scanner(System.in);
		System.out.println("enter sal:");
		double sal=sc.nextDouble();
		
		
		//double sal=100000.00;
		
		return sal;
		
	}
	double bouns() {
		//Scanner sc=new Scanner(System.in);
		System.out.println("enter bonus:");
		double bouns=sc.nextDouble();
		
		//double bouns=20000.00;
		return bouns;
		
	}

}
