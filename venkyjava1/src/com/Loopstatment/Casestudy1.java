package com.Loopstatment;

import java.util.Scanner;

public class Casestudy1 {
	//int sum=0;

	public static void main(String[] args) {
		System.out.println("main start");
		Scanner sc=new Scanner(System.in);
		int sum=0;
		double avg=0;
		for(int a=1;a<=30;a++) {
			System.out.println("enter "+ a +"day kilowatts:");
			//Scanner sc=new Scanner(System.in);
			int b=sc.nextInt();
			sum=sum+b;
			avg=sum/30;
			}
		System.out.println(sum);
		System.out.println(avg);
		int b=sum;
		if(b >=100 ) {
			System.out.println("A level");
		}else if(b>=75  ) {
		   	 System.out.println("B level");
		}else if(b>=50) {
		   		System.out.println("C level"); 
		   		 }
	         else if(b>=25) {
		   		 System.out.println("D level");
		   	 }
		   	 else{
		   		 System.out.println("F level");
		   	 }
		     }
}

	  
		


	


