package com.constructortypes;
class movie{
	String name="venky";
	String partner;
	movie(){
		System.out.println("no args for movie");
	}
	movie(String n){
		this.name=n;
		System.out.println(name);
		
		
	}
	movie(String n,String m){
		this.name=n;
		this.partner=m;
		System.out.println("-----------------------");
		System.out.println(name);
		System.out.println(partner);
	}
	
}

// copy constructor
public class Constructor11 extends movie{
	String movie;
	String hero;
	String heroien;
	double budget;
	String villan;
	
	Constructor11(){
	    System.out.println("no args");
	}
	Constructor11(movie a){
		super("pandu","sai");
		this.movie=a.name;
		
		System.out.println("*******************");
		
		System.out.println(movie);
	}
	
	Constructor11(String a,String b){
		this.movie=a;
		this.hero=b;
	}
	Constructor11(Constructor11 b1,String c){
		this.movie=b1.movie;
		this.hero=b1.hero;
		this.heroien=c;
		
	}Constructor11(Constructor11 b3,double e,String r){
		this.movie=b3.movie;
		this.hero=b3.hero;
		this.budget=e;
		this.villan=r;
		
	}
	
	

	public static void main(String[] args) {
		System.out.println("main method start");
		//Constructor11 b=new Constructor11();
		//b.main();
		Constructor11 b1=new Constructor11("real","jagan");
		b1.main1();
		Constructor11 b2=new Constructor11(b1,"bharathi mam");
		b2.main1();
		// in this below dont want superate creat new constructor it will access 2 parameterised constructor
		Constructor11 b3=new Constructor11(b2,"mam");
		b3.main1();
		Constructor11 b4=new Constructor11(b3,20000000,"cbn");
		b4.main1();
		//Constructor11 b5=new Constructor11("cbn");
		//b5.main1();
		movie e=new movie("sai");
		Constructor11 b5=new Constructor11(e);
		System.out.println("____________________________________________________");
		Constructor12 b6=new Constructor12(23);
		
		
		
		
		
		
		System.out.println("main ended");
	}
	void main1() {
		System.out.println("movie:"+movie);
		System.out.println("hero:"+hero);
		System.out.println("heroien:"+heroien);
		System.out.println("budget:"+budget);
		System.out.println("villan:"+villan);
	}

}
