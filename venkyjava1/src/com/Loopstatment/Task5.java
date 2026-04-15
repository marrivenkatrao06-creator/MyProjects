package com.Loopstatment;

import java.util.Random;
import java.util.Scanner;
// OTP type with for loop
public class Task5 {
	void show() {
		 int c;
		Scanner s=new Scanner(System.in);
	Random r=new Random();
	int n=r.nextInt(10);
    for(int b=1;b<=3;b++) {
    	System.out.println("enter a number:");
    	int m=s.nextInt();
    	if(m==n) {
    		System.out.println("well done");
    		break;
    		 }
    	else if(b<3) {
    		System.out.println("try again:"+(3-b));
    	}
    	else {
    		System.out.println("original number:"+n);
    	}
    	//System.out.println(n);
    
	
	}
	}
	public static void main(String[] args) {
		System.out.println("main start");
		Task5 b= new Task5();
		b.show();
		


	}

}
