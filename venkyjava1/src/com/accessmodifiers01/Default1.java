package com.accessmodifiers01;

/// Defalut access modifier 
///
//   /*defalut*/ interface atm{    // no write any access modifier it is defalut but u can write defalut can throw error
//	   void my();
//	   void ex();
//	   
//   }
/*default*/ public class Default1 { // --if the class is not given any access modifier it can have defalut
          //if can write defalut it can show complie time error
	
	/*default*/ int id=35;     //---dont write defalut .defaflut u can write it is a error
	
	public int age=67;
	/*defalut*/ /*public */Default1(){    //defalut constrctor will not work
		System.out.println("default constructor");
		}
//	private Default1(){ ------>not possibule private constructor
//		System.out.println("private constructor");
//	}
	
	
	/*defalut */static {
		System.out.println("defalut static block");
	}
	/*defalut*/{
		System.out.println("defalut instance block");
	}
	
	public static void main(String[] args) {
		System.out.println("default access modifier");
		Default1 a=new Default1();
		a.last();
	

	}
      /*default*/ void last() {
		System.out.println("this is defalut method");
	}
	
	/*defalut*/ class venky{    //--innner class
		

		}
		
	}


