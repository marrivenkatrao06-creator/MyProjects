package com.Loopstatment;

import java.util.Scanner;

public class For9 {
//WAP to print fibonacci series for a given number...?
	// input-5
	// output-0 1 1 2 3 5 8 13
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter how many numbers you want:");
		int num = s.nextInt();
		int n1 = 0;
		int n2 = 1;
		int n3 = 0;

		//System.out.println(n1 + " " + n2);
//how many times you want to print
     for(int i=1;i<=num-2;i++) {
	     n3=n1+n2;
	    System.out.print(" "+n3);
	       n1=n2;
	        n2=n3;
}
		s.close();
	}

}
