package com.logicalStament;

import java.util.Scanner;

public class Switchcase1 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter Size of Tshirt:");
		int size = s.nextInt();
         switch(size) {
         case 34 ->System.out.println("Extra small tshirt");
        	case 36 ->
        	     System.out.println("Small tshirt");
        	case 38 ->System.out.println("Medium tshirt");
        	 case 30->System.out.println("M tshirt");
        	  case 40 -> System.out.println("Xl tshirt");
                case 35 ->System.out.println("S tshirt");
        	      default ->System.out.println("Stock is not Availbule In my shop ");
        		 
         }
      
	}

}
