package com.langfunda;

import java.util.Scanner;

public class Task4 {
	static int balance = 500;
	//deposite

	void main(String[] args) {
		System.out.println("main meethoded stated");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter deposite amount:");
		int a=sc.nextInt();
		System.out.println("enter withdraw amount:");
		int b=sc.nextInt();
		deposite(a);
		withdraw(b);

	}
	void deposite(int m ) {
		int y=m+balance;
		System.out.println("check deposited after balance:"+y);
	}
	void withdraw(int j) {
		int x=balance 
				-j;
		System.out.println("withdraw after:"+x);
	}

}
