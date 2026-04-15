package com.langfunda;

import java.util.Scanner;

public class Try {
	static double z = 500;

	
	
	
	void acname(String b) {
		// System.out.println("Thank you your account is created");
		System.out.println("Type of account:" + b);
	}

//	void bal() {
	// System.out.println("Avalibule Balance:"+z);
	// }
	
	
	
	
	void deposite(double b, double c) {
		double x = z + b;// after dep
		System.out.println("your amount is sucessfully deposite sir");
		System.out.println("after deposite our amount is" + x);
		if (x > c) {
			double y = x - c;
			System.out.println("after withdraw:" + y);
		} else {
			System.out.println("our amount is: " + c + " less sir");
		}
	}

	/*
	 * void venky(double f ){ double d=z-f;
	 * System.out.println("after withdraw our amount is:"+d);
	 * 
	 * }
	 */
	
	
	
	void interst(double a, double b, double c) {

		double f = a * b * c / 100;
		System.out.println("interst amont:" + f);
		double e = f + a;

		System.out.println("interst rate + principle amount:" + e);

	}
	
	
	
	
	void venkyy()
	{
	Scanner a=new Scanner(System.in);
	System.out.println("Enter account type:");
	String account=a.next();
	 System.out.println("Thank you your account is created");
	// System.out.println("Are you deposite:");
	 // String con=a.next();
	// String f=(con); 
	System.out.println("How much you can deposite:");
	double dep=a.nextDouble();
	//System.out.println("after deposite our amount is"deposite.+x);
	System.out.println("How much you can withdraw:");
	double with=a.nextDouble();
	//System.out.println("How much you can withdraw:");
	//double with1=a.nextDouble();
	marri(account,dep,with);
	}
	
	
	
	
	
	void interst() {
		//Scanner sc =new Scanner(System.in);
		Scanner a=new Scanner(System.in);
	System.out.println("*********interst calculate******");
	System.out.println("Amount:");
	double a1=a.nextDouble();
	System.out.println("interst rate:");
	double a2=a.nextDouble();
	System.out.println("Time it can give only months:");
	double a3=a.nextDouble();
	//marri(account,dep,with,a1,a2,a3);
	cal(a1,a2,a3);
	
	}
	
	
	void marri(String account,double dep,double with/*double a1,double a2,double a3*/) {
	acname(account);
	   // b.bal();
	   deposite(dep,with);}
	   // b. withdraw(with);
	 //  b.venky(with1);
	 void  cal(double a1,double a2,double a3){
		 interst (a1,a2,a3);
	  }
	 
	 
	 void frist() {
		 Scanner a=new Scanner(System.in);
		System.out.println("In this we have 2 Bank Policies are avilabule");
		 System.out.println("1.Amount withdraw or deposite");
		 System.out.println("2.Amount interst calculator");
		 System.out.println("Enter any number ;");
		 
		 int b=a.nextInt();
		 if(b==1) {
		     venkyy();
			 }
		 else {
		 interst();}
	 }
	  
		   
	

	public static void main(String[] args) {
	System.out.println("main method started");
	Try b=new Try();
	b.frist();
	
	//b.venkyy();
	//b.interst();
	//b.marri();
	/*void venkyy()
	{
	Scanner a=new Scanner(System.in);
	System.out.println("Enter account type:");
	String account=a.next();
	 System.out.println("Thank you your account is created");
	// System.out.println("Are you deposite:");
	 // String con=a.next();
	// String f=(con); 
	System.out.println("How much you can deposite:");
	double dep=a.nextDouble();
	//System.out.println("after deposite our amount is"deposite.+x);
	System.out.println("How much you can withdraw:");
	double with=a.nextDouble();
	//System.out.println("How much you can withdraw:");
	//double with1=a.nextDouble();
	System.out.println("*********interst calculate******");
	System.out.println("Amount:");
	double a1=a.nextDouble();
	System.out.println("interst rate:");
	double a2=a.nextDouble();
	System.out.println("Time it can give only months:");
	double a3=a.nextDouble();
	}*/
	
	
	

  /*  b.acname(account);
   // b.bal();
   b.deposite(dep,with);
   // b. withdraw(with);
 //  b.venky(with1);
   b.interst(a1,a2,a3);*/
	   
	System.out.println("main method ended");
	}

}
