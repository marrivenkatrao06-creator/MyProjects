package com.Loopstatment;

import java.util.Scanner;

public class While3 {
	//WAP to find the given number is palindrome or not...? 
	//121---->palindrome
	//567---->not palindrome
	public static void main(String[] args) {
		System.out.println("Enter A number:");
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int r=0;
		int sum=0;
		int temp=n;
		while(n!=0) {
			r=n%10;
			n=n/10;
			sum=sum*10+r;
			}
		if(sum==temp) {
			System.out.println("This Is a Palindrome");
		}else {
			System.out.println("Not A Palindrome");
		}

	s.close();}

}
