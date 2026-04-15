package com.Loopstatment;

import java.util.Scanner;
//WAP to print the reverse number of a given number...?
//123---->321
public class While2 {
	static void reverse(int n) {
		//usinf For Loop
		int teamp=n;
		int r=0;
		int sum=0;
		for(int i=n;i!=0;) {
			r=i%10;
			i=i/10;
			sum=sum*10+r;
	}
		System.out.println("Reverse;"+sum);
		//System.out.println("original:"+n);
	}

	public static void main(String[] args) {
		System.out.println("Enter A number:");
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		reverse(n);
//		int r=0;//using while loop
//		int sum=0;
//		while(n!=0) {
//			r=n%10;//123%10--->3,12%10--->2,1%10--->1
//			n=n/10;//123/10--->12,12/10--->1,1/10--->0
//			sum=sum*10+r;//0*10+3;3*10+2;32*10+1--->321
//			}
//		System.out.println("reverse number:"+sum);
//		
//	s.close();
		}
}
