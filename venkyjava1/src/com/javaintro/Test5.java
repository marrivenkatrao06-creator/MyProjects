package com.javaintro;

public class Test5 {
	static void venky() {
		System.out.println("static method1");
	}
	static {
		System.out.println("static block2");
		}
	void pandu() {
		System.out.println("instance method1");
	}

	public static void main(String[] args) {
		System.out.println("main started");
		venky();
		sai();
		Test5 t=new Test5();
		t.pandu();
		t.koti();
	}
	static {
		System.out.println("static block1");
		}
	{
		System.out.println("instance block1");	
	}
	{
		System.out.println("instance block2");	
	}
	{
		System.out.println("instance block3");	
	}
	static void sai() {
		System.out.println("static method2");
	}
	void koti() {
		System.out.println("instance method2");
	}

}
