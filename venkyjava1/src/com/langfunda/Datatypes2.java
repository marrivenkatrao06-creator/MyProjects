package com.langfunda;
//import java.math package in BigInteger,BigDecimal this classes 
import java.math.BigInteger;
import java.math.BigDecimal;
class dog{ //user defined data type
	
}
public class Datatypes2 {
	// normal object data types
	//this all default values is null
	String s1="venkatrao";//string literals object
	String s2=new String("marri");//string object
	//BigInteger bi=10;//Type mismatch: cannot convert from int to BigInteger
	BigInteger bi=new BigInteger("10123456789123456789123456789");
	BigInteger bi1=new BigInteger("10123456789123456789123456789");
	BigDecimal bd=new BigDecimal("10987654321123456789.5123456789987654321");

	// wrapper object data types
	//this all defalut values is null
	Integer i1=10;
	Character c1='v';
	Boolean b=true;
	dog f;

	 void main(String[] args) {
		System.out.println("main method started");
		Datatypes2 t = new Datatypes2();
		t.s1="venky";
		System.out.println("string value:" + t.s1);
		System.out.println("string value:" + t.s2);
		System.out.println("BigInteger:" + t.bi);
		System.out.println("BigInteger:" + t.bi1);
		System.out.println(bi.add(bi1));
		System.out.println("Big Decimal:" + t.bd);
		System.out.println("Integer value:" + t.i1);
		System.out.println("Decimal value:" + t.c1);
		System.out.println("Boolean value:" + t.b);
		System.out.println("dog value:" + t.f);
		System.out.println("main method ende");

	}

}
