package com.langfunda;
import java.util.Scanner;

public class Typesofmethods4 {

	public static void main(String[] args) {
		System.out.println("main start");
		Scanner sc =new Scanner(System.in);
		System.out.println("enter age:");
		int age =sc.nextInt();
		System.out.println("enter age:"+age);
		System.out.println("enter country:");
		sc.nextLine(); // this not will use then country name,we can enter it can directly ask city name 
		String country=sc.nextLine();
		System.out.println("enter country:"+country);
		System.out.println("enter city:");
		String city=sc.nextLine();
		System.out.println("enter city:"+city);
	}

}
