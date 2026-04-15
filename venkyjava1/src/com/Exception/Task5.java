package com.Exception;

import java.util.Scanner;

public class Task5 {
	static String check(int a) throws Venky{
		if(a<18) {
			 throw new Venky("neku vote radu raaa"); 
			// return throw;
		}else {
			System.out.println("you eligibule");
		}
		return null;
	
		
	}

	public static void main(String[] args) throws Venky {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("Enter your age:");
		int age=s.nextInt();
		check(age);
			}
		  
		

	}


