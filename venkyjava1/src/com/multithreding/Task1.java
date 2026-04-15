package com.multithreding;

public class Task1 extends Thread{
	//1. Write a java program to print Numbers from 1 to 30  Using Thread.                                                                                                                    
	//2.Write a java program by using two threads Print messages like hello thread1 and hello thread2.                                                                                   
	//3. Write a java program to print  thread Name which is running currently.
	
	public void run() {
		
		for(int i=0;i<30;i++ ) {
			System.out.println(i);
		}
		System.out.println("hello");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(Thread.currentThread());
		Task1 t=new Task1();
		
		t.start();
		//t.start();
		//t.stop();
	}

}
