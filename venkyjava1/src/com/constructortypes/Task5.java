package com.constructortypes;

public class Task5 {
	int empid;
	String name;
	double sal;
	static String companyname="tech world";
	Task5(){
		
	}
	Task5(int a){
		this.empid=a;
		
	}
	Task5(Task5 t1,String a){
		this.empid=t1.empid;
		this.name=a;
	
		
	}
	Task5(Task5 t2,double b){
		this.empid=t2.empid;
		this.name=t2.name;
		this.sal=b;
	}
	
	
	
     void display() {
    	 System.out.println("empid:"+empid);
    	 System.out.println("name:"+name);
    	 System.out.println("sal:"+sal);
    	 System.out.println("companyname:"+companyname);

     }
     void main() {
     Task5 t1=new Task5(34);
		t1.display();
		Task5 t2=new Task5(t1,"venky");
		t2.display();
		Task5 t3=new Task5(t2,400000);
		t3.display();
     }
		
	public static void main(String[] args) {
		System.out.println("**********");
		Task5 t=new Task5();
		t.main();
		
		


	}

}
