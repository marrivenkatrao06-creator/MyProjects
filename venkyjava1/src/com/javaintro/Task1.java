package com.javaintro;

public class Task1{
	//static Test6 t7=new Test6(); 
	//not create object excute instance &static, methods&blocks

	  public static void main(String[] args)
			  {
		
	}
	static void sai(){
		//new Task1().pandu();  
		System.out.println("static started");
		
	
		}
	void pandu() {
		sai();
		System.out.println("instance started");
	}
	
	static{
	new Task1().pandu();  
	}
	// this well use 25 version without public static &string[] args
	//{
		//pandu();
	//}
	

}
