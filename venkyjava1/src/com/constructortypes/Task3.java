package com.constructortypes;
import java.util.Scanner;
// in this package Task2 can writen without Scanner but this Task3 by useing scanner

public class Task3 {
	String name;
	int id;
	double sal;
	Task3(){
		name="venky";
		id=22;
		sal=34000;
		}
	Task3(String name,int id,double sal){
		this.name=name;
		this.id=id+1;
		this.sal=sal;
		}

	public static void main(String[] args) {
		System.out.println("main method start");
			Task3 t=new Task3();
		     t.dispaly();
		     System.out.println("**********");
		     Scanner a=new Scanner(System.in);
		     System.out.println("enter name:");
		     String name=a.next();
		    System.out.println("enter id:");
		   int id=a.nextInt(); 
		     System.out.println("enter salary:");
		     double sal=a.nextDouble(); 
		     
		     
		     Task3 t1=new Task3(name,id,sal);
		     t1.dispaly();
			System.out.println("main method ended");

		}
		void dispaly() {
			System.out.println("name:"+name);
			System.out.println("id:"+id);
			System.out.println("salary:"+sal);
			
		}
		

	}

