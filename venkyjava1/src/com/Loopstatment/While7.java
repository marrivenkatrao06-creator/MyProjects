package com.Loopstatment;

import java.util.Scanner;
//WAP to print the give n numbers sum to count carry...?
public class While7 {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter Frist Number:");
		int a=s.nextInt();
		System.out.println("Enter Second Number:");
         int b=s.nextInt();
         int count=0;
         int carry=0;
         int r=0;
         int r1=0;
         int sum=0;
         
        
         while(a!=0 || b!=0) {
        	 r=a%10;
        	 r1=b%10;
        	 sum=r+r1;
        	 
        	 if(sum>=10) {
        		 count++;
        		 carry=sum/10;
        	 }
        	 a=a/10;
        	 b=b/10;
         }
         System.out.println("carry:"+carry);
         System.out.println("carry's count:"+count);
        
         
         
	s.close();}

}
