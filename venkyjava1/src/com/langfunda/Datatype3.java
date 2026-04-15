package com.langfunda;


public class Datatype3 {
//auto-boxing,auto-unboxing featuers came in 1.5 version
	public static void main(String[] args) {
		//primitive can convert to wrapper object data types
		//int to Integer--->auto-boxing
		Integer i3=256;
		//char to character-->auto-boxing
		Character c1='v';
		//wrapper object data types can convert to primitive
		//Integer is converting to int--->auto-unboxing
		int i4=i3;
		//charcater is converting to char-->auto-unboxing
		char c3=c1;
		String s1="123";
		int i1=Integer.parseInt(s1);
		String s2="7";
		int i2=Integer.parseInt(s2);
		System.out.println(s1+s2);//1237
		System.out.println(i1+i2);//130
		System.out.println(i3);
	}

}
