package com.javaintro;

public class Typesofvaribules1 {
    //instance data
	//(int is primitive) + this instance data
	  
	int stdid=10;
	
	//(string object data type) + this data in instance level
	 
	String stuname="venky";
	
	//static data
	//object + static
	static String clgname="nit";
	//primitive + static
	static int clgid=22;

	public static void main(String[] args) {
		System.out.println("main method started");
		Typesofvaribules1 t= new Typesofvaribules1();
	//1-static data can access directly in static classs
		System.out.println(clgname);
		System.out.println(clgid);
	//instasnce data can acess in different class by useing object referance
	// we cant acces instance by useing classname
		System.out.println(t.stdid);
		System.out.println(t.stuname);
	//2-static data can acessin deffernt class by useing class name
		System.out.println(Typesofvaribules1.clgname);
		System.out.println(Typesofvaribules1.clgid);
	//3-static data can acess by useing object it can give only warings but it can work
		System.out.println(t.clgname);
		System.out.println(t.clgid);
	// whyy stpe3 is giveing waring that is 
		Typesofvaribules1 t1=null;
		//System.out.println(t1.stdid); // it thorw the  null point exception(null dot anything is npe)
		System.out.println("main method ended");
		
		
		
		System.out.println("main method ___start________ local variabule********");
		
		//int a;
				//System.out.println(a); error-jvm will not provide any default values in local varibules
				//String s1;
				//System.out.println(s1);//error-jvm will not provide any default values in local varibules
		int roll=34;//local varibule+primitive
		String clgname="venky";//local+object
		System.out.println(roll);//34
		//clgname declared in class level and also method level in below can take resent data
		System.out.println(clgname);//venky
		//local varibule is var
		var id=34;
		var name="sai";
		System.out.println(id);//34
		System.out.println(name);//sai
		
	}

}
