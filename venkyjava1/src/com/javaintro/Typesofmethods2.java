package com.javaintro;

public class Typesofmethods2 {
	void add() {
		int a=20;
		int b=10;
		int c=a+b;
		 System.out.println("add"+c);
	}
	void sub() {
		int a=20;
		int b=10;
		int c=a-b;
		 System.out.println("sub"+c);
	}
	void mul() {
		int a=10;
		int b=20;
		int c=a*b;
		 System.out.println("mul"+c);
		}
	void div()
	{
		int a=100;
		int b=10;
		int c=a/b;//division chisthi cofficient vasthadi
		 System.out.println("div"+c);
		}
	void modulus() {
		int a=100;
		int b=10;
		int c=a%b;//modulo chisthi remider will come
		 System.out.println("modulus"+c);
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Typesofmethods2 t=new  Typesofmethods2();
		/* t.add();
		 t.sub();
		 t.mul();
		 t.div();
		 t.modulus();
		 
		 System.out.println("main method ended");
		// System.out.println(c);*/
		t.ff(2,7);
		
		 
	}
	int ff(int a,int b) {
		System.out.println("thisssss:"+a +b);
	int c=a+b;
		return 0;
	}

}
