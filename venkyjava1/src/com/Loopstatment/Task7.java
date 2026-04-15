package com.Loopstatment;

import java.util.Scanner;

public class Task7 {
	

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		
		boolean stop=false;
		//String a = "10203040";
//		// int b= a.length();
	do{	
		
		System.out.println("Enter a String:");
		String a=sc.next();
//
	for (int i = 0; i < a.length(); i++) {
			char c=a.charAt(i);
			if(c!='0') { 
				
			System.out.println(c);		
	}
	}
	
	System.out.println("it can repeat: 'y' (or) 'n' : ");
	String s=sc.next();
	if(s.equalsIgnoreCase("n")) {
		stop=true;
	}
	
	
	}while(!stop);
			
	}
	
	}
	
	//}while(b=!0);
	//}
	//}



//			
//
//	}
		
	//	System.out.println(a.charAt(2));



