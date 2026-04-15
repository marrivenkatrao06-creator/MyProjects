package com.arrays;

import java.util.Scanner;

public class Task21 {

	public static void main(String[] args) {
//		 int chcoes;
//		 int rr=0;
//		Scanner s=new Scanner(System.in);
//		System.out.println("Enter Amount:");
//		int amount=s.nextInt();
//		if(amount>=5) {
//			chcoes=amount/5; //--->25/5=5
//			//System.out.println("You can come chocklate:"+chcoes);
//			if(chcoes>=3) {
//				
//				int rap=chcoes/3;//1
//				int rap1=chcoes%3;//2
//				
//				chcoes=chcoes+rap;
//				
//				System.out.println("Total chcoes:"+chcoes);
//				System.out.println("Remaing Rappers:"+rap1);
//			}
//		}else {
//			System.out.println("You Less Amount :"+(amount-5)+" money");
//		}
		Scanner s=new Scanner(System.in);
		System.out.println("Enter Amount:");
		int amount=s.nextInt();
		int cost=5;
		int wrapper_count=amount/cost;
		int chocolate_count=wrapper_count;
		System.out.println(wrapper_count);
		while(wrapper_count>=3) {
			int temp=wrapper_count/3;
			chocolate_count=chocolate_count+temp;
			wrapper_count=wrapper_count%3+temp;
		}
		System.out.println("chocolate_count:"+chocolate_count);
		System.out.println("wrapper_count:"+wrapper_count);
}
}

