package com.langfunda;

public class Literals2 {
//integral literals
	public static void main(String[] args) {
		Integer i1 = 10;// primitive to wrapper
		Integer i2 = Integer.valueOf(10);// internally Integer class using value of method
		int i3 = i1;// wrapper to primitive
		int i4=i2.intValue();//internally from Integer class using int value();
		Integer i5=100;
		Integer i6=100;
		//-128 to 127
		System.out.println(i5 == i6);//true
		Integer i7=200;
		Integer i8=200;
		// more int range thats why this is false
		System.out.println(i7 ==i8);//false because int value is 127&-128 of wrapper cause
	}

}
