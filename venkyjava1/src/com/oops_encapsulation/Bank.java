package com.oops_encapsulation;

import java.util.Scanner;

public class Bank {
	
	void data() {
		Bankpojo b=new Bankpojo();
	
	System.out.println("........Welcome To Venky Bank.....");
	Scanner s=new Scanner(System.in);
	System.out.println("Enter default amount to add account:");
	Double money=s.nextDouble();
	b.SetMoney(money);
	System.out.println("........Welcome To Venky Bank.....");
	System.out.println("1.withdraw "+"2.deposite");
	System.out.println("Select Any 1 or 2: ");
      int choce=s.nextInt();
      if(choce==1) {
	   System.out.println("Enter withdra amount:");
	   double with=s.nextDouble();
	     b.SetWith(with);
	   System.out.println(b.getWith());
      }
      else {
	  System.out.println("Enter deposite amount:");
	  double dept=s.nextDouble();
	   b.SetDep(dept);
	 System.out.println(b.getDep());
      }

	
}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bank b=new Bank();
		b.data();
		
	}
}
