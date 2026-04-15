package com.constructortypes;
  
class A{
	void hello() {
		System.out.println("class A");
	}
}
class B extends A{
	void hello() {
		System.out.println("class B");
	}
}
public class Constructor14 {

	public static void main(String[] args) {
		System.out.println("main start");
		B b=new B();
		b.hello();

		

	}

}
