package com.multithreding;
//sleep method useing wait for 5000 

public class Task4 extends Thread{
	 public void run() {
		 for(int i=0;i<5;i++) {
				System.out.println(i);
				try {
					Thread.sleep(5000);
		            }catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			 }
			}
 }

	public static void main(String[] args){
		// TODO Auto-generated method stub
		Task4 t=new Task4();
		 
		t.start();

	}

}
