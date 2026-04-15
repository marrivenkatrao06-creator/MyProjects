package com.arrays;

import java.util.Scanner;

public class Task1 {
	//array print odd,even

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a size of array:");
		int s=sc.nextInt();
		int numbers[]=new int[s];
		System.out.println("enter aa elements");
		int b=sc.nextInt();
		System.out.println("main start");
		byte[] age;
		byte[]ages=new byte[10];
		ages[0]=21;
		ages[1]=22;
		ages[2]=23;
		ages[3]=24;
		ages[4]=25;
		ages[5]=26;
		ages[6]=27;
		ages[7]=28;
		ages[8]=29;
		ages[9]=30;
		int d;
		int f=0;
		for(int i=0;i<ages.length;i++) {
			 d=ages[i]%2;
			if(d==0) {
				//System.out.print(i+"-->");
				System.out.println(ages[i]);
				f=f+ages[i];
				//System.out.println("ffffff"+f);
				
		
			}
			}
		System.out.println("ffffff"+f);
		}
	}


			
			

