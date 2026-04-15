package com.Loopstatment;

import java.util.Scanner;

public class For6 {
//WAP to print math table based on given number..?
	static void table(int num) {
		//for(int i=10;i!=0;i--)-->start 10 end 1
		for(int i=1;i<=10;i++) {
			System.out.println(num+" X "+i+" = "+(num*i));
		}
		
	}
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter A Table Number:");
		int number=s.nextInt();
		table(number);
		s.close();
		
		

	}

}
