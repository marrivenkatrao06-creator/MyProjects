package com.Loopstatment;

import java.util.Scanner;

public class Do_while2 {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		String yn="";
		do {
		System.out.println("Enter A number:");
		int a=s.nextInt();
		System.out.println("Enter B number:");
		int b=s.nextInt();
		System.out.println("Enter A Symbol:");
		String sym=s.next();
		switch(sym) {
		case "+"->System.out.println(a+b);
		case "-"->System.out.println(a-b);
		case "*"->System.out.println(a*b);
		case "/"->System.out.println(a/b);
		case "%"->System.out.println(a%b);
		default->System.out.println("Invalid Symbol");
		}
		System.out.println("Do You Want Continue(y for yes ):");
		yn=s.next();
		}
		while(yn.equalsIgnoreCase("Y"));
		

	s.close();}

}
