package com.constructortypes;

public class Constructor3 {
	int sid;
	String sname;
	
	//Constructor3(){
		
		//System.out.println("no arg constructor");
		//}
	Constructor3(){
		sid=111;
		sname="sai";
		System.out.println("no arg constructor");
		}
	
	
	Constructor3(int a,String b){
		this.sid=a;
		this.sname=b;
		System.out.println("parameterized constructor");
		}
	
	public static void main(String[] args) {
		System.out.println("main start");
	//The below obj is created with the help of defsult constructor
	//The below obj is created with the help of no args	
		Constructor3 b=new Constructor3();
		System.out.println(b.sid);
		System.out.println(b.sname);
		
		Constructor3 b1=new Constructor3();
		System.out.println(b1.sid);
		System.out.println(b1.sname);
		
		Constructor3 b2=new Constructor3(18,"virat");
		System.out.println(b2.sid);
		System.out.println(b2.sname);
	}

}
