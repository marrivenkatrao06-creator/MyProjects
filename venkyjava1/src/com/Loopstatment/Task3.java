package com.Loopstatment;

import java.util.Scanner;

public class Task3 {
	
	public static boolean isPrime(int a) {
		boolean b=true;
		if(a==0 || a==1) {
			return false;
		}
		
		
		for(int i=2;i<a;i++) {
			if(a%i==0) {
				b=false;
			}

		}
		
		return b;
	}

	public static void main(String[] args) {
		//System.out.println("enter a number:");
		// cScanner s=new Scanner(System.in);
//		int a=s.nextInt();
		int num=2;
		int alc=0;
		for (int i = 1; i <=50; i++) {
			if(isPrime(i)) {
				alc++;
				if(alc%2!=0) {
					System.out.println(i);
				}
			}
		}
		
	}

}
