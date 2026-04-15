package com.patterns;

public class Pattern6 {

//	*******
//	-******
//	--*****
//	---****
//	----***
//	-----**
//	------*

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=0;i<=6;i++) {
			for(int j=0;j<i;j++) {
				System.out.print("-");
				
			}for(int k=6;k>=i;k--) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

}

//------
//*-----
//**----
//***---
//****--
//*****-
//******

//for(int i=0;i<=6;i++) {
//	for(int j=0;j<i;j++) {
//		System.out.print("*");
//		
//	}for(int k=6;k>i;k--) {
//		System.out.print("-");
//	}
//	System.out.println();
//}







//for(int i=0;i<=6;i++) {
//	for(int j=0;j<=i;j++) {
//		System.out.print("* ");
//		
//	}for(int k=6;k>i;k--) {
//		System.out.print("-");
//	}
//	System.out.println();
//}
//}

///---------------Reverse piramid

//* * * * * * * 
//-* * * * * * 
//--* * * * * 
//---* * * * 
//----* * * 
//-----* * 
//------* 

//for(int i=0;i<=6;i++) {
//	for(int j=0;j<i;j++) {
//		System.out.print("-");
//		
//	}for(int k=6;k>=i;k--) {
//		System.out.print("* ");
//	}
//	System.out.println();
//}
//}








