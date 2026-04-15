package com.constructortypes;
class persoan {
	int num;
	String sname;
	double sal;
	persoan(){
		System.out.println("no args");
	}
	persoan(int a,String b){
		this.num=a;
		this.sname=b;
	
}


}
public class Constructor13 extends persoan{
	 Constructor13 (){
		 System.out.println(" Constructor13 ");
		 System.out.println(num);
		 
	 }
	

	public static void main(String[] args) {
		System.out.println("main started");
		 Constructor13 b=new Constructor13();
		 persoan b1=new persoan(23,"venky");
	}


}
