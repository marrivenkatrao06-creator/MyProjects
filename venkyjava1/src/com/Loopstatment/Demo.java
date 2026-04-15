package com.Loopstatment;

public class Demo {

	public static void main(String[] args) {
	System.out.println("main start");
	int a=153;
	int b;
	int c;
	int e=0;
       while(a>=1) {
    	   
    	   b=a%10;
    	   e=b*b*b+e;//3
    	   a=a/10;    //15
    	 
    	   
       }
      // e=b*b*b;
       System.out.println(e);
	}

}
