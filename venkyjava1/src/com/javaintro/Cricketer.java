package com.javaintro;

public class Cricketer {
//declaration
//instance data
	int jno;
	String name;
	//static data
	static int countryid;
	static String countryname;
	//not print null and 0 also
	static{
	System.out.println("countryid:"+countryid);
	System.out.println("countryname:"+countryname);
	}

	
	public static void main(String[] args) {
		System.out.println("main method start");
		//creating object for instance data
		 int countryid=30;
			 String countryname="last";
		Cricketer msd= new Cricketer();
		msd.jno=50;
		msd.name="dhoni";
		//access static data that is default 0 and null
		
		{
			System.out.println("countryid:"+countryid);
	        System.out.println("countryname:"+countryname);
		}//access instance data
		//Cannot make a static reference to the non-static field jno
		// to  create object to access instance data in static area
		//System.out.println(jno);
		//System.out.println(name);
		//object referance to acess instance data
		System.out.println("msd.jno:"+msd.jno);
		System.out.println("msd.name:"+msd.name);
		countryid=20;
		countryname="kdm";
		System.out.println("countryid:"+countryid);
        System.out.println("countryname:"+countryname);
        Cricketer vit= new Cricketer();
        vit.jno=67;
		vit.name="sai";
		System.out.println("vit.jno:"+vit.jno);
		System.out.println("vit.name:"+vit.name);
		
	
	}


	

}
