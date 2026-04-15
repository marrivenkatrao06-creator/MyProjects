package com.logicalStament;

import java.util.Scanner;

public class Switchcase4 {
//WAP to print calulation based on the operator symbol.
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter A number:");
		int a = s.nextInt();
		System.out.println("Enter B value:");
		int b = s.nextInt();
		System.out.println("Enter A Symbol like + - * / %:");
		String sym = s.next();
		//char sym=s.next().charAt();---> work
		switch (sym) {
		case "+" -> System.out.println(a + b);
		case "-" -> System.out.println(a - b);
		case "*" -> System.out.println(a * b);
		case "/" -> System.out.println(a / b);
		case "%" -> System.out.println(a % b);
		default -> System.out.println("Invalid symbol");
		}
		s.close();
	}

}
