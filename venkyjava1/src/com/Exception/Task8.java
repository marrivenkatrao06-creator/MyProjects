package com.Exception;

import java.util.Scanner;

public class Task8 {
	static String username="Sai";
	static String password="venky@82";
	

	public static void main(String[] args) throws Venky {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("Enter username:");
         String name=s.next();
         if(username.equals(name)) {
        	 System.out.println("Correct username");
        	 System.out.println("Enter Age:");
        	 int age=s.nextInt();
        	
        	 if(age<0) {
        		 throw new Venky("Negative number");
        		 }else {
        			 System.out.println("Correct age");
        			 System.out.println("Enter Password:");
        			 String pin=s.next();
        			 if(password.matches(pin)) {
        				 System.out.println("Correct password");
        			 }else {
        				 throw new Venky("Invalid password");
        			 }
        		 }
         }else {
        	 throw new Venky("invalid username");
        	 
         }
	}

}
