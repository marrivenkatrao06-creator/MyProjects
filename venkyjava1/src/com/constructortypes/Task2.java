package com.constructortypes;
//default constructor
//parametrised constructor

public class Task2 {
	String name;
	int id;
	double sal;
	Task2(){
		name="venky";
		id=22;
		sal=sal;
		}
	Task2(String m,int n,double p){
		this.name=m;
		this.id=n;
		this.sal=p;
		}
void main() {
	Task2 t=new Task2();
    t.dispaly();
    System.out.println("**********");
  
    
	Task2 t1=new Task2("sai",34,450.00);
	
	//t.dispaly();
	t1. dispaly();
	Task2 t2=new Task2();
	System.out.println("*************************");
	t2=t1;
	t2.dispaly();
}

	public static void main(String[] args) {
		System.out.println("main method start");
		Task2 p=new Task2();
		p.main();
		//Task2 t=new Task2();
	     //t.dispaly();
	    // System.out.println("**********");
	   
	     
		//Task2 t1=new Task2("sai",34,450.00);
		
		//t.dispaly();
		//t1. dispaly();
		//Task2 t2=new Task2();
		//System.out.println("*************************");
		//t2=t1;
		//t2.dispaly();
		System.out.println("main method ended");

	}
	void dispaly() {
		System.out.println("name:"+name);
		System.out.println("id:"+id);
		System.out.println("salary:"+sal);
		
	}
	//void dispaly1() {
	//	System.out.println("name:"+name);
	//	System.out.println("id:"+id);
	//	System.out.println("salary:"+sal);
		
	//}

}
