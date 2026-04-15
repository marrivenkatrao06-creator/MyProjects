package com.oops_encapsulation;

import java.util.Scanner;

public class Student1 {
	void details() {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter mail:");
	String mail=s.next();
	System.out.println("Enter id:");
	String id=s.next();
	System.out.println("Enter name:");
	String name=s.next();
	System.out.println("Enter course:");
	String Course=s.next();
	System.out.println("Enter Phone:");
	long ph=s.nextLong();
	System.out.println("Enter age:");
	int age=s.nextInt();
	 Exception2 e=new Exception2();
	 e.setMail(mail);
	e.setId(id);
	e.setName(name);
	e.setCourse(Course);
	e.setPh(ph);
	e.setAge(age);
	System.out.println("*************");
	System.out.println(e.getMail());
	System.out.println(e.getId());
	System.out.println(e.getName());
	System.out.println(e.getCourse());
	System.out.println("+91 "+e.getPh());
	System.out.println(e.getAge()+"years old");
	s.close();
	
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("main started");
		Student1 s=new Student1();
		s.details();
		
		
		
		
		
		
		

	}

}
