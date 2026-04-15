package com.Loopstatment;

import java.util.Scanner;

public class While6 {
//WAP to print the given number is converting decimal to binary...?
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter A Number:");
		int n=s.nextInt();//18--->10010
	    int temp=n;
		int r=0;
		String bin="";
        while(n!=0) {
        	r=n%2;//18%2-->0 , 9%2-->1 ,4%2-->0 ,2%2-->0 ,1%2--->1
        	n=n/2;//18/2-->9 ,9/2-->4 , 4/2-->2,2/2-->1,
        	bin=r+bin;//bin=0+"" ,bin=1+"0",bin=0+"10",bin=010+"0" ,bin="10010"
        }
        System.out.println(bin);
        s.close();
	}

}
