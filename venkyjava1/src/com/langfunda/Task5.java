package com.langfunda;

import java.util.Scanner;

public class Task5 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Task5 t = new Task5();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int number = sc.nextInt();
		System.out.println("Enter a character:");
		char chhh = sc.next().charAt(0);
		t.number(number);
		t.charrr(chhh);

	}

	void number(int a) {
		char i = (char) a;
		System.out.println("ascci key value:" + i);

	}
	void charrr(char b) {
		int c= b;
		System.out.println("character :"+c);
	}

}
