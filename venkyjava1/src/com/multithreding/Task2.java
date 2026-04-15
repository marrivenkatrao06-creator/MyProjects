package com.multithreding;

public class Task2 implements Runnable{
	//1.Write a Java program using the Runnable interface to create a thread that prints numbers from 1 to 5                                                                 2.Write a Java program using the Runnable interface to create multiple threads and display the name of the thread that is currently executing.                                                                                                                                                                                                                           
	//3.Write a Java program using the Runnable interface to create two threads—one to print even numbers and another to print odd numbers from 1 to 10.     
	
	public void run() {
		for(int i=0;i<65;i++) {
			System.out.println("run:"+i);
		}
		System.out.println(Thread.currentThread());
		
	}

	public static void main(String[] args){
		// TODO Auto-generated method stub
		System.out.println("main method started");
		Task2 t2 =new Task2();
	        Thread t=new Thread(t2);
	        t.start();
	    	System.out.println(Thread.currentThread());    
	}

}
