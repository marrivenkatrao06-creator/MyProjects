package com.multithreding;


 //math table useing thread 

public class Task3  extends Thread{
	int n;
	
	public Task3(int num) {
	this.n=num;
		
	}
	public void run() {
		for(int i=1;i<=10;i++) {
			System.out.println(n+"*"+i+"="+(n*i));
		}
	}
   

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("main method started");
		Task3 t1=new Task3(2);
		Task3 t2=new Task3(3);
		Task3 t3=new Task3(5);
		t1.start();
		t2.start();
		t3.start();
	}

}
