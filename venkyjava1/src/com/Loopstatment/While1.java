package com.Loopstatment;

import java.util.Scanner;

public class While1 {
// WAP to print sum of the given digits...?
//input=123-----output=1+2+3=6	
	  //  input=567------------output=18
	static int sum(int n) {
		int a=0;
		int b=0;
		int sum=0;
		
		while(n!=0) {
			a=n%10;
			b=n/10;
			n=b;
			sum=a+sum;
		}
		return sum;
		
	}
	
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter A number:");
		int num = s.nextInt();
		//int h=sum(num);
		//System.out.println("sum:"+h);
		sum1(num);
		s.close();
		
		}
	static void sum1(int n) {
		int sum=0;
		int r=0;
		int q=0;
		for(int i=n;i!=0;) {
		    r=i%10;
		    q=i/10;
		     i=q;
		   sum=sum+r;
		 
		}
		System.out.println(sum);
		
	}
	

}
//22.59