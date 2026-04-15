package com.Loopstatment;

public class Task4 {

	public static void main(String[] args) {
		System.out.println("main started");
		int a=0;
		int b=1;
		int c=0;
		for(int d=0;d<=20;d++) {
			
			c=a+b;
			//if(c>20) {
			//	break;
		//	}
			if(c<=20) {
			System.out.println(c);}
			a=b;
			b=c;
			
		}
		//System.out.println(c +" ");
		

	}

}
