package com.constructortypes;

import java.math.BigDecimal;

public class constructor1 {
	int ab;
	String name;

	 constructor1(){
			System.out.println("constructor");
			ab=10;
			name="venky";
			//=20;
			//name="sai";
	 } constructor1(int a,String b){
		 System.out.println("parametrised constructor");
		this.ab=a;
		this.name=b;
		 
	 }
	 
	//BigDecimal f=new BigDecimal("100");
	void main(String[] args) {
		System.out.println("main started");
	
		//constructor1 a= new constructor1();
		new constructor1();
		System.out.println(ab);
		System.out.println(name);
		constructor1 c=	new constructor1(23,"pandu");
		//new constructor2();
		System.out.println(c.ab);
		System.out.println(c.name);
	}

}
