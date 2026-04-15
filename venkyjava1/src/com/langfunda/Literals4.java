package com.langfunda;

public class Literals4 {
	static String s;

	public static void main(String[] args) {
		System.out.println(s);//null
		//int a;
		//System.out.println(a); error
		//String s1;
		//System.out.println(s1);//error
		boolean b1=true;
		boolean b2=false;
		if(b2) {
			System.out.println("venky");
		}
		
		
		
		Literals4 t=null;
		t=new Literals4();
		System.out.println(t);
	}

}
