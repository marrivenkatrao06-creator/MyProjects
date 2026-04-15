package com.Exception;
//insfficent Exception ,input dismatch exception

import java.security.InvalidKeyException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Task6 {

	public static void main(String[] args) throws InvalidKeyException, Venky {
		// TODO Auto-generated method stub
		int money=500;
		Scanner s=new Scanner(System.in);
		try {
			System.out.println("Enter deposite Amount:");
			int amount=s.nextInt();
			if(amount>2000) {
				throw new Venky("Insxufficient fund");	
			}else {
				System.out.println("sucessfully withdraw:"+ +(2000-amount));
			}
			
		}catch(InputMismatchException e) {
			System.out.println(e.getMessage());
			
		}
		

	}

}
