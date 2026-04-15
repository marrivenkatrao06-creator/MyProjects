package com.Loopstatment;

import java.util.Scanner;

public class While4 {
//input=153->1^3+5^3+3^3=153
	//370=3^3+7^3+0^3=370
	//371=3^3+7^3+1^3=371
	//1634=1^4+6^4+3^4+4^4=1634
	static void arm(int n) {
		//using while loop
		int temp=n;
		int sum=0;
		int r=0;
		while(n!=0) {
			r=n%10;//153%10--->3,15%10--->5,1%10--->1
			n=n/10;//153/10-->15,15/10---->1,1/10--->0
			sum=sum+r*r*r;//0+27+125+1=153
			
		}
		if(sum==temp) {
			System.out.println("Aromstrong");
		}else {
			System.out.println("Not Aromstrong");
		}
	}
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter A number");
		int n=s.nextInt();
		arm(n);
		arm1(n);
	s.close();}
	static void arm1(int n) {
		//using for loop
		int temp=n;
		int r=0;
		int sum=0;
		for(int i=n;i!=0;) {
			r=i%10;
			i=i/10;
			sum=sum+r*r*r;
		}
		if(sum==temp) {
			System.out.println("Aromstrong");
		}else {
			System.out.println("Not Aromstrong");
		}
	}

}
