package com.logicalStament;

import java.util.Scanner;

public class Switchcase {
//switch Case Break Default
	//WAP to print cricketer &datails based on jersey no
	//break or return both can work same
	//return rayadam valana last loo unna venky radu console loo 7 esthiii,remaaining adi echina venky vasthadii
	
	public static void main(String[] args) {
		System.out.println(" Swich Case Break");
		Scanner s=new Scanner(System.in);
		System.out.println("Enter A Jersy NO:");
		int jno=s.nextInt();
		switch(jno) {
		case 7:
			System.out.println("MSD Thala For A Reson");
			return;
		case 18:
			System.out.println("King Kohli");
			break;
		case 45:
			System.out.println("HITMAN Rohit Sharma");
			break;
		case 1:
			System.out.println("K L Rahul");
			break;
		case 8:
			System.out.println("Ravindra Jadeja");
			break;
		case 14:
			System.out.println("Abhishek Sharma");
			break;
		case 10:
		case 11:
			System.out.println("Sachin Tendulkar");
			break;
			default:
				System.out.println("Unknown");
		}
		System.out.println("venkyyyy");
s.close();
	}

}
