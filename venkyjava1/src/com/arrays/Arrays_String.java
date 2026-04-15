package com.arrays;

import java.util.Scanner;

public class Arrays_String {

	public static void main(String[] args) {
		String [][]fruits=new String[2][3];
		Scanner s=new Scanner(System.in);
		System.out.println("Enter A Fruit name:");
				
		for(int i=0;i<fruits.length;i++) {
			for(int j=0;j<fruits[i].length;j++) {
				 fruits[i][j]=s.next();
			}
		}
		
		for(int i=0;i<fruits.length;i++) {
			for(int j=0;j<fruits[i].length;j++) {
                System.out.print("{"+fruits[i][j]+" }");
			}
	       System.out.println();
		}
	s.close();}

}
