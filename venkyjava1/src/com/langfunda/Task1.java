package com.langfunda;
//a,b 2 values c(sum off a+b is c) is the next method input value and d(c+a values is in d)
public class Task1 {

int m=50;
	public static void main(String[] args) {
        System.out.println("main started");
        Task1 t1= new Task1();
         int a=10;
		 int b=20;
        t1.hello(a,b);
        
	}
	
	
	
	void hello(int a,int b) {

		 int c=a+b;
		 System.out.println(c);

		 hello1(c,30);
		 
			} 
	
	void hello1(int a,int b) {

		 int d=a-b;
		 System.out.println(d);
		 hello2(d,40);
		 
			} 
	void hello2(int a,int b) {

		 int e=a-b;
		 System.out.println(e);
		 
		 
			} 
	 

}
