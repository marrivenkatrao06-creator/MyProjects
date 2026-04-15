package com.logicalStament;

public class For1 {
	 static void last() {
		System.out.println("are you married");
	}


	public static void main(String[] args) {
		System.out.println("Looping Statments:");
		
		for (int i = 0;i<100;  i = i + 1) {
			int j=i;
			switch(j) {
			case 1->last();
			case 2->System.out.println("marri");
			default->System.out.println(j);
			}
		}
		
	}
}
//	public static void main(String[] args) {
//		for(int i=-5;i<-4;i++) {
//			System.out.println(i);
//		}
//	}
//}


