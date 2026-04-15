package com.constructortypes;
//main method in send 3 args in that 1st one access parent class and remaing child class acess

class person {
	static String name;

	person(String name){
		System.out.println("one arg person");
		this.name=name;
	}
}
	
	
	
//	person(String name) {
//		System.out.println("person class");
	//	this.name=name;

	//}



public class Task4 extends person {
	double sal;
	int id;
	Task4(double sal,int id){
		super("venky");
		System.out.println("one args employee");
		this.sal=sal;
		this.id=id;
		
		
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		//Task4 t=new Task4();
		//t.show();
		Task4 t1=new Task4(32000,23);
		t1.show();
		System.out.println("main method ended");
		//Task4 t2=new Task4();
	//	t2=t1;
		//t2.show();
		
	}
	void show() {
		System.out.println("name:"+name);
		System.out.println("salary:"+sal);
		System.out.println("id:"+id);
		
	}

}
