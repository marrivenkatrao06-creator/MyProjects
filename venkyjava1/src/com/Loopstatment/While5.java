package com.Loopstatment;

import java.util.Scanner;

public class While5 {
	//input=153->1^3+5^3+3^3=153
		//370=3^3+7^3+0^3=370
		//371=3^3+7^3+1^3=371
		//1634=1^4+6^4+3^4+4^4=1634
	static void arm(int n) {
		//Way 2 process
		int temp=n;
		int r=0;
		int sum=0;
		int len=0;
		while(n!=0) {
			r=n/10;
			len++;
		}
		while(n!=0) {
			r=n%10;
			n=n/10;
			sum=(int) (sum+Math.pow(r, len));
		}if(sum==temp) {
			System.out.println("Armstrong");
		}else {
			System.out.println("Not Armstrong");
		}
	}

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter A Number:");
		int n=s.nextInt();//371
		String digit=Integer.toString(n);//number(int) can convert string
		int len=digit.length();//string can store int
		arm(n);
		int temp=n;//double temp=n;
		int r=0;
		int sum=0;//double sum=0;
		while(n!=0) {
			r=n%10;
			n=n/10;
			sum=(int) (sum+Math.pow(r, len));//not need to type casting-->sum=(sum+Math.pow(r, len));
		}
		if(sum==temp) {
			System.out.println("Armstrong Number");
		}else {
			System.out.println("Not Aromstrong");
		}
s.close();
	}

}
