package com.accessmodifiers01;

public interface Use{
	void last();
}

public class Public1 {
	public int id=45;
	defalut int num=82;
	
	public Public1(){
		System.out.println("this is a public constructor");
	}
//	private Public1() {
//		System.out.println("");
//	}
	
//	defalut Public1() {
//		System.out.println("defalut constructor");
//	}
	
	/*public*/ static {
		System.out.println("static block");
	}
	
	/*public*/ {
		System.out.println("instance block");
	}
	
	

	public static void main(String[] args) {
		System.out.println("main method started for public");
		Public1 b=new Public1();
		System.out.println(b.id);
		b.venky();

	}
	public void venky() {
		System.out.println("this is public method");
	}
	public class sai{
		
	}

}
