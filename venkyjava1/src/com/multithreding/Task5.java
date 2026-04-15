package com.multithreding;

public class Task5 extends Thread {

	public static void main(String[] args) {
		
		for(int i = 1; i<=5; i++) {
			
			System.out.println(i);
			
			if(i == 3) {
				Thread.currentThread().interrupted();
			}
			
			try {
				Task5.sleep(1000);
			}catch(InterruptedException  e) {
				e.printStackTrace();
			}
			
			
		}
		Task5.interrupted();
	}
	
	
}