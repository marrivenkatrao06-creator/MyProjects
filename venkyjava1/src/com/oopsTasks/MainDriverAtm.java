package com.oopsTasks;

import java.util.Scanner;

public class MainDriverAtm {

	public static void main(String[] args) {
		System.out.println("WELCOME TO MINI ATM !!");
		Atm1_interface1 obj=new Atm1_class1();
		Scanner sc=new Scanner(System.in);
		boolean z=true;
		while(z) {
			
		System.out.println(" 1.Create Account !!");
		System.out.println("2.display User !!");
        System.out.println("3.deposit !!");
        System.out.println("4.WithDraw !!");
        System.out.println("5.Check Balance !!");
        System.out.println("6.Pin Change !!");
        System.out.println("Select Any Option:");
        int x=sc.nextInt();
        switch(x)
        {
        case 1:
        	obj.CreateAccount();
        	break;
        case 2:
        	obj.displayUser();
        	break;
        case 3:
            obj.deposit();
            break;
        case 4:
        	obj.withDraw();
        	break;
        case 5:
        	System.out.println("Your balance is : "+obj.checkBalance());
        	break;
        case 6:
        	obj.pinChange();
        	break;
        default:
        	System.out.println("your selecet wrong option !!");
        }
        System.out.println("Enter yes for continue no for exit");
        String a=sc.next();
        if(a.charAt(0)=='y' || a.charAt(0)=='Y')
        {
        	z=true;
        }
        else 
        {
        	z=false;
        	System.out.println("Thank you for Exit");
        }
        }


	}

}
