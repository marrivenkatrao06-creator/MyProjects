package com.langfunda;
//floating literals
//double literals
//char literals
//string literals




//byte-->short-->int-->long-->float-->double:implicit type casting
//char boolean
public class Literals3 {

	void main(String[] args) {
		float f1=100;
		float f2=123;
		float f3=0123;
		float f4=1230;
		float f5=0123.5F;
		//float f6=0123.5;//Type mismatch: cannot convert from double to float
		float f7=(float)123.5;//Type mismatch: cannot convert from double to float
		//we did explicit type casting with float
		float f8=123.5F;
		//float f9=1230.5;//ce
		float f10=0x123;//291.0
		float f11=0xabc;//2748.0
		float f12=123F;
		float f13=0123F;//123.0
		float f14=0x123F;//4671.0
       //float f15=0x123.5F;//Invalid hex literal number
		System.out.println(f1);//100.0
		System.out.println(f2);//123.0
		System.out.println(f3);//83.0
		System.out.println(f4);//1230.0
		System.out.println(f5);//123.5
		//System.out.println(f6);//
		System.out.println(f7);
		System.out.println(f8);
		//System.out.println(f9);
		System.out.println(f10);
		System.out.println(f11);
		System.out.println(f12);
		System.out.println(f13);
		System.out.println(f14);
		//System.out.println(f15);
		System.out.println("double****************");
		double d=123d;
		System.out.println(d);//123.0
		System.out.println("char**************");
		char c1='a';//single character
		char c2=65;//ASCII
		char c3='\u0040';//unicode
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
		System.out.println("int************");
		int i1='m';
		int i2='V';
		System.out.println("thisssss"+i1);
		System.out.println(i2);
		System.out.println("string**************");
		String s1="venky";//string literal
		System.out.println(s1);//venky
		
		//StringBuffer sb="java";//Type mismatch: cannot convert from String to StringBuffer
		//System.out.println(sb);
		String s2="venky";//string literal--->1 object
		String s3="venky"; //string literal--->0 object
		System.out.println(s2==s3);//true==operator always checks the referance of the object
		String s4=new String("marri");//2 objects
		String s5=new String("marri");//1 object
		System.out.println(s4==s5);//false
		System.out.println(s4.equals(s4));//true
		
	}

}
