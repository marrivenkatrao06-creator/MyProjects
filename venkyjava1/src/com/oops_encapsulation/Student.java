package com.oops_encapsulation;

/// it's a driver class from Encapsulation1 is pojo
/// its a Driver class

///Default data can access wiyh in the package

public class Student {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("main method started");
		
		//Accessing the data outside of the classes.
		Encapsulation1 e1=new Encapsulation1();
		System.out.println(e1.sid);
		System.out.println(e1.sname);
		System.out.println(e1.age);
		
		//we cannot Accessing the data outside of the classes that data is private
		   //System.out.println(e1.clg);
		
		
		//before object creation u can assign it can error--after object creation it can work
//		e2.sid=34;
//		e2.sname="venky";
//		e2.age=6;
		
		Encapsulation1 e2=new Encapsulation1();
		System.out.println("_______________");
		System.out.println(e2.sid);
		System.out.println(e2.sname);
		System.out.println(e2.age);
		e2.sid=34;
		e2.sname="venky";
		e2.age=6;
		System.out.println(e2.sid);
		System.out.println(e2.sname);
		System.out.println(e2.age);
		
		System.out.println("***********************");
		
		Encapsulation1 e3=new Encapsulation1();
		e3.setSid(99);
		e3.setSname("sai");
		e3.setAge(20);
//		try {
//		e3.setClg("vsvs");
		System.out.println(e3.getSid());
		System.out.println(e3.getSname());
		System.out.println(e3.getAge());
		
//		System.out.println(e3.getClg());
//		}catch(Exception e) {
//		
//			System.out.println(e.getMessage());
//		}
		

	}

}
