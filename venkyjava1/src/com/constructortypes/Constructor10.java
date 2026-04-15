package com.constructortypes;

class flower1{
	String flower="rose2";//will not come
}

class flower extends flower1 {
	String flower="rose";
	flower(){
		
	}
	void show() {
		System.out.println(flower);
		//System.out.println(Constructor10.flower);
	System.out.println(super.flower);//rose2

	}
	
}



public class Constructor10 extends flower{
	String flower="jasmine";
	//Constructor10(){
		
		
	//}
	public static void main(String[] args) {
		System.out.println("main start");
		flower b=new flower();
		b.show();
		//Constructor10 b1= new Constructor10();
		//b1.show();
		
		
		System.out.println("main ended");

	}
	//static no use
	//void show() {
	//	System.out.println(this.flower);  //jasmine
	//	System.out.println(super.flower);//rose
	//	System.out.println(((flower1)this).flower);//rose2
	//}
	

}
