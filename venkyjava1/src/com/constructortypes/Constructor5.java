package com.constructortypes;


public class Constructor5 {
	int cid;
	String cname;
	int cage;
	long phone;
	Constructor5(){
		System.out.println("no args");
		cid=34;
		cname="unkown";
		cage=00;
		phone=2456890987609876l;
		
	}
	Constructor5(int cid){
		//System.out.println("2222222222222222222");
		//this.cid=cid;-->here not access this line not writen then output will be the o an null.
		//System.out.println("1 args");
		this();//---> this writen then u proviede default values they will come ,donot come 0 and null.
		System.out.println("1 args");  //--> this statment before this() throw the error ** before this no write anything
		this.cid=cid;
	}
	Constructor5(int cid,String cname){
		//System.out.println("2 args");
		this(cid);    //--> edi rasthi 0(zero) and null will not come .default gaa manam echina values vasthayii
		System.out.println("2 args");
		this.cid=cid;   //-->edi rayadam valana cid previous gaa 55 unadi overload ayyi 56 gaa change avutadii
		this.cname=cname;
		
	}
	Constructor5(int cid,String cname,long phone){
		this(cid,cname);
		System.out.println("3 args");
		this.cage=cage;
	}
	

	public static void main(String[] args) {
		System.out.println("main strated");

		Constructor5 a=new Constructor5();
		a.show();
		Constructor5 a1=new Constructor5(55);
		//a1.show();--> not writen output may be the not come
		  a1.show();
		  Constructor5 a2=new Constructor5(56,"sai");
		a2.show();
		  Constructor5 a3=new Constructor5(100,"pandu",2131415161);
		  a3.show();
		
		System.out.println("main ended");

	}
	void show() {
		//System.out.println("________________");
		System.out.println("cid :"+cid);
		System.out.println("cname :"+cname);
		System.out.println("cage :"+cage);
		System.out.println("phone :"+phone);
		System.out.println("________________");
	}

}
