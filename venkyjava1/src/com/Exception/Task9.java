package com.Exception;

import java.util.Scanner;

public class Task9 {
	static Scanner s=new Scanner(System.in);
	void user(String user,int age,String password) throws Venky {
		System.out.println("Enter Username:");
		String name=s.next();
		if(user.equals(name)) {
			System.out.println("Correct UserName");
			System.out.println("Enter age:");
			int age1=s.nextInt();
			if(age1<0 || age!=age1) {
				throw new Venky("Invalid age");
			}else{
				System.out.println("you entereed correct age");
				System.out.println("Enter password:");
				String password1=s.next();
				if(!password1.matches(password)) {
					throw new Venky("Invalid password");
				}else {
					System.out.println("you enetred correct password");
				}
			}
			
		}else {
			throw new Venky("Invalid username");	
		}	
	}

	

	public static void main(String[] args) throws Venky{
		// TODO Auto-generated method stub
		//Scanner s=new Scanner(System.in);
		System.out.println("Create Account");
		Task9 t=new Task9();
		System.out.println("Create Username:");
		String user=s.next();
		System.out.println("Enter Age:");
		int age=s.nextInt();
		System.out.println("Create password");
		String pass=s.next();
		System.out.println("Your Account is created sucessfully");
		t.user(user,age,pass);
		
		
		
		
		
	}
	
	

}
