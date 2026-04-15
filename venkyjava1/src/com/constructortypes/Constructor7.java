package com.constructortypes;







class animal{
	int legs;
	String breed;

animal(){
    this(4,"husky");
	System.out.println("animal no args");
}
animal(int legs,String breed){
	this.legs=legs;
	this.breed=breed;
	
}

void show() {
	System.out.println("legs:"+legs);
	System.out.println("bread;"+breed);
	}
}



public class Constructor7  extends animal{
	Constructor7(){
		//super(4,"husky");
		this(45,"pigg");
		System.out.println(" no args for Constructor7");
	}
	Constructor7(int legs,String breed){
		System.out.println("hhhhhhhhhhhh");
		this.legs=legs;
		
		this.breed=breed;
		
	}
	

	public static void main(String[] args) {
		System.out.println("main for Constructor7");
		animal b=new Constructor7();
		b.show();
		
		}
	
}
	



