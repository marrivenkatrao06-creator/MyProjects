package com.langfunda;

import java.util.Scanner;

public class Typesofmethods6 {
	
	
	char sum1() {
		int a=40+30;
		return (char) a;
	}
	char sum() {
		return 10+20;
	}
	int add() {
		return 'A' +'B';
	}
	String getname(String s1,String s2) {
		return s1 +s2;
	}
	
	
	byte addi(byte a,byte b) {
		byte sum = (byte)(a+b);
		return sum;
		
	}
	double sub(int a,int b) {
		float diff= b-a;    //double diff=b-a;
		return diff;
		
	}
	float multi(double d1,double d2) {
		double product=d1*d2;
		return (float) product;
	}

	 public static void main(String[] args) {
		System.out.println("main method start");
		Scanner sc = new Scanner(System.in);
		Typesofmethods6 b= new Typesofmethods6();
		char aa=b.sum1();
		int bb=b.add();
		
		System.out.println(aa);
		System.out.println(bb);
	}

}
