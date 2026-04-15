package com.constructortypes;

import java.util.Scanner;

public class Task6 {

	public static void main(String[] args) {
		System.out.println("main start");
		Scanner sc =new Scanner(System.in);
		System.out.println("enter marks:");
		int mark=sc.nextInt();
		switch(mark) {
		case 1:
			if(mark >=90 && mark <=100)
				System.out.println("A");
			break;
		case 2:
			if(mark >=80 && mark <=90)
				System.out.println("B");
			break;
		case 3:
			if(mark >=70 && mark <=80)
				System.out.println("c");
			break;
		case 4:
			if(mark >=50 && mark <=70)
				System.out.println("D");
			break;
		case 5:
			if(mark >=35 && mark <=50)
				System.out.println("E");
			break;
		case 6:
			if(mark >=0 && mark <=34)
				System.out.println("F");
			break;
			default:
				System.out.println("invalid");
			
		}
		}
		

}
