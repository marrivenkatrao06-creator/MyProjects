package com.constructortypes;

public class Constructor4 {
	int eid;
	double esal;
	String ename;
	int age;
	//static int a=40,b=30,c=10;
	//static int d,f,e=10;
	 Constructor4(){
		 System.out.println("no arg constructor");
		 eid=100;
		 esal=1000.00;
		 ename="unknow";
		 age=23;
		 
		 
	 }
	 //while creating an object if we want to pass any value to the object instance data then we need parameterized constructor
	 Constructor4(int a,double b,String c,int d){
		 System.out.println("parameterized constructor");
		 this.eid=a;//eid=eid;->0
		 this.esal=b;//esal=esal->0.0
		 this.ename=c;//ename=ename_>null
		 this.age=d;//age->0
		 
	 }
	 Constructor4(int a,String b){
	
		 this.eid=a;
		 this.ename=b;
	 }
	 
	 

	
	public static void main(String[] args) {
		System.out.println("main method started");
		//int d,f,g=30;
		//System.out.println(a);
		//System.out.println(g);
		//System.out.println(f);
		 Constructor4 a=new  Constructor4();
		 Constructor4 a1=new  Constructor4();
		 Constructor4 a2=new  Constructor4(22,25000,"venky,",35);
		 Constructor4 a3=new  Constructor4(55,"sai");
		 
		 
		 a.show();
		 a1.show();
		 a2.show();
		 a3.show();//in this 2 ags passing then print and reming print null AND 0
		 System.out.println("main method ended");

	}
	void show() {
		System.out.println(eid);
		System.out.println(esal);
		System.out.println(ename);
		System.out.println(age);
		System.out.println("*****************");
	}

}
