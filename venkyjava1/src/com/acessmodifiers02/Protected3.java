package com.acessmodifiers02;

import com.accessmodifiers01.Protected1;

public class Protected3 extends Protected1{
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("main method started");
		
		//Protected1 l=new Protected1();----No
	    //	System.out.println(l.id);
		
		Protected3 l=new Protected3();
		System.out.println(l.id);

	}
//	public class  sai extends Protected1{
//	
//		sai s=new sai();
//		System.out.println(s.id);
//		
//	}
		
	

}
