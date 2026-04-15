package com.logicalStament;

import java.util.Scanner;

public class Ifelse_assignment {
	//0-5=kid
	//5-12=child
	//13-19=teen
	//20-35=young
	//36-60=uncle
	//>60=senior citigen
//sir given in class
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter Your Age:");
		int age=s.nextInt();
		if(age<0) {
			System.out.println("Invalid Age");
		}else if(age>60) {
			System.out.println("Senior Citigen");
		}else if(age>36) {
			System.out.println("Uncle");
		}else if(age >20) {
			System.out.println("Young");
		}else if(age>13) {
			System.out.println("Teenezzer");
		}else if(age >5) {
			System.out.println("Child");
		}else if(age >0) {
			System.out.println("kid");
		}

	}

}
