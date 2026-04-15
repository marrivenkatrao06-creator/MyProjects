package com.arrays;

public class Task10 {
	//1 1 1 1  
	//2 2 2 2  
	//3 3 3 3  
	//4 4 4 4 

	public static void main(String[] args) {
		System.out.println("main start");
		for (int i = 1; i <= 4; i++) {
			for(int j=0;j<4;j++) {
			System.out.print(i+" ");
	}
			System.out.println(" ");
			
}
		System.out.println("_________________________");
		for(int k=0;k<=5;k++) {
			for(int m=1;m<=k;k++) {
				System.out.println("*");
				
			}
			System.out.println();
		}
		
	}

}



