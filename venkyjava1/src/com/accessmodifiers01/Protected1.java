package com.accessmodifiers01;

public class Protected1 {
	protected int id=99;
	protected String name="sai";
	
	protected Protected1(){
		System.out.println("Protected constructor");
	}
	
	protected void sai() {
		System.out.println("this protected method sai");
		
	}
	protected interface atm{
		void bal();
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Protected main method");
		Protected1 k=new Protected1();
		System.out.println(k.id);
		k.sai();

	}

}
