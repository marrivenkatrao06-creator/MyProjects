package com.langfunda;
//note: by default RHS numbers are integer values
//note: by default RHS decimal numbers are not integers valueS
public class Datatypes1 {
	
	byte b=127;
	//byte b1=128;
	//Type mismatch: cannot convert from int to byte - 128
	byte b2=(byte) 130;//-126
	//type casting:explicit type casting int -byte
	short s=32767;
	//short s1=32768;//Type mismatch: cannot convert from int to short
	short s2=(short)32769;	//type casting:explicit type casting int -short

	int i=2147483647;
	//int i1=2147483648;//The literal 2147483648 of type int is out of range 
	int i3=(int)2147483649L;//cant do type casting(explicit type casting long to int)

	long l=9223372036854775807L;
	long l1=2147483648L;
	//long l2=(long)92233720368547758078L; //not store more than long value
	//float f=5.9; //Type mismatch: cannot convert from double to float
	float f=5.9f;
	float f2=100;//implicit type casting(int to float)
	float f3=123456789123456789f;//1.2345679E17
	float f4=12.123456789f;//12.123457
	double d=45.123456789;
	double d1=45.12345678912D;
	char c='m';
	char c1='5';
	char c2=70;//int TO charA-Z or a-z

	boolean boo;

	  void main() {
       System.out.println("main method started*****");
       Datatypes1 t1=new Datatypes1();
       // byte default is 0 
       System.out.println("byte value:"+t1.b);
       System.out.println("byte value:"+t1.b2);
       //default is 0 
       System.out.println("short value:"+t1.s);
       System.out.println("short value:"+t1.s2);

       //default is 0 
       System.out.println("int value:"+t1.i);
       System.out.println("int value:"+t1.i3);

       //default is 0 
       System.out.println("long value:"+t1.l);
       System.out.println("long value:"+t1.l1);
       //System.out.println("long value:"+t1.l2);

       //default is 0.0
       System.out.println("dobule value:"+t1.d);
       System.out.println("dobule value:"+t1.d1);
       //System.out.println("dobule value:"+t1.d);

       //default is 0.0
       System.out.println("float value:"+t1.f);
       System.out.println("float value:"+t1.f2);
       System.out.println("float value:"+t1.f3);
       System.out.println("float value:"+t1.f4);
       //default is (space)
       System.out.println("char value:"+t1.c);
       System.out.println("char value:"+t1.c1);
       System.out.println("char value:"+t1.c2);
       //default is false
       System.out.println("boolean value:"+t1.boo);
	}

}
