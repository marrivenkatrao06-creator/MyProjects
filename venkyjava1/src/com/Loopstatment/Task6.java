package com.Loopstatment;

import java.util.Random;
import java.util.Scanner;

public class Task6 {
	 
	void show() {
	       Scanner s=new Scanner(System.in);
	       Random r=new Random();
	       int n=r.nextInt(15);
	      int c=1;
	     while(c<=3) {
	    	 System.out.println("enter a number:");
	    	 int b=s.nextInt();
	    	 c++;
	    if(n==b) {
	    	System.out.println("well done");
	    
	    }
	    else if(c<3) {
	    	System.out.println("TRY AGAIN"+(3-c));
	    	
	    }
	   
	     }
	}

	
	

	public static void main(String[] args) {
		Task6 b=new Task6();
		b.show();

	}

}
