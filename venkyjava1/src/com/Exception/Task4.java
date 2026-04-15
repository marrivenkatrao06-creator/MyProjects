package com.Exception;

import java.util.Scanner;

public class Task4 {

	public static void main(String[] args) throws Venky {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter Age :");
		int age=s.nextInt();
//		try {      //this can work onlu 18 is not possibule rwming all are possibule
//			int x=age/(age-18);
//			System.out.println("you eligibule");
//		}catch(Exception e) {
//			System.out.println("not eligibule");
//			
//		}
		if(age<18) {
			 throw new Venky("neku vote radu raaa");
		}else {
			System.out.println("neku vote vachindi raaa");
		}
		

	}

}
