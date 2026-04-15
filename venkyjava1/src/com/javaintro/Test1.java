package com.javaintro;

public class Test1 {
	int a;
    static String b;
	public static void main(String[] args) {
		System.out.println("hello");
		Test1 t= new Test1();
		t.a=30;
		System.out.println(t.a);
		t.ss();
	}
	void ss() {
		System.out.println("ss");
	}
}