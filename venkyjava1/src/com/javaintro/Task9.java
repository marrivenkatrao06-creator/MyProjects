package com.javaintro;

public class Task9 {
	// 543 rupees how many 1s,10s,100s
	//543/(modulo)10=54(coffiecent)
        static int a=543;
	public static void main(String[] args) {
		System.out.println("543 rupees how many 1s,10s,100s???????");
		int b=a%10;
		System.out.println("1srupee coins:"+b*1);
	     int c=a/10;
	      int e=c%10;
	     System.out.println("10s notes:"+1*e);
	     int f=a/10;
	     int g=f/10;
	     System.out.println("100s notes:"+g);
	     // int d=a/100;
       // System.out.println("100s notes:"+d*1);
        
        
	}

}
