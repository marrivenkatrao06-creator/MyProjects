package com.Exception;

import java.util.Scanner;

public class Task7 {

	public static void main(String[] args) throws Venky {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("Enter age:");
		int age=s.nextInt();
		
			if(18<age) {
				System.out.println("eligibule for vote");
			}else {
				throw new Venky("not eligibule for vote");
				
			}
	}

	}


