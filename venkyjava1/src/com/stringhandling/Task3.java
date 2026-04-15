package com.stringhandling;

import java.util.Arrays;
import java.util.Scanner;
///Write a program Anagram or not?
    //input=silent
    //output=listen
public class Task3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	    System.out.println("Enter A String:");
	    Scanner s=new Scanner(System.in);
	    String one=s.next();
	    System.out.println("Enter B string:");
	    String two=s.next();
	   char[] frist= one.toCharArray();
	   char[] second= two.toCharArray();
//	    System.out.println(frist);
//	    System.out.println(second);
	   //int []arr=Arrays.sort(frist);//----Type mismatch: cannot convert from void to int[]
	   Arrays.sort(frist);
	   Arrays.sort(second);
	   boolean stu=Arrays.equals(frist, second);
	   if(stu) {
		   System.out.println("You Entered Anagram");
	   }else {
		   System.out.println("You Entered Not Anagram");
	   }
	}

}
