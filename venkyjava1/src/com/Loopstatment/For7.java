package com.Loopstatment;

import java.util.Scanner;

public class For7 {
//WAP to print factorial of a given number using for loop?
	//input-5
	//output-5*4*3*2*1=120
	static void fact(int n) {
		int mul=1;
		for(int i=n;i>0;i--) {
			mul=i*mul;
		}System.out.println(mul);
	}
	
	
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter A number:");
		int num=s.nextInt();
        fact(num);
        s.close();
	}

}
