package com.accessmodifiers01;

///---->This is private Acess modifier

//---->Illegal modifier for the interface atm; only public & abstract are permitted
//---->only public ,default strictfp & abstract are permitted
private interface atm {
	void last();

}

public class Demo1_private1 {
	// public class Demo1 implements atm{----->not possibule
	// private class Demo1 {----->error
	// --->only public,default,strictfp & abstract are permitted for class
	
	 
	private int num = 12; //---->private variabule can work
	//defalut data  
	int id=55;
	public int num1=824;
	  String name="venky";
	  private void demo1() {

	}
	  
		default Demo1_private1() {
			System.out.println("private constructor");

		}
	  
	 
	

//	private Demo1_private1() {
//		System.out.println("private constructor");
//
//	}
	/*private */static {
		System.out.println("This is static block");
	}
	{
		System.out.println("this is instance block");
	}

	public static void main(String[] args) {
		System.out.println("Demo1 main method Started!!");
		System.out.println("Demo1 main method Ended");
//            private int age=23;    //---->Illegal modifier for parameter age; only final is permitted
		Demo1_private1 o = new Demo1_private1();
		o.venky();
		//venky v=new venky();
		System.out.println(o.num);// ---->Cannot make a static reference to the non-static field num
	   // System.out.println(o.id);//----id cannot be resolved or is not a field
	    
	}
	
	private void venky() {
		System.out.println("private method");
	}
	
	// --->This is inner class it will be work
/*	venky(){
		System.out.println("venky private constr");
	}  */
	
	///defalut data can access out side off class
	    
	
	
	
	
		private class venky {
	            private int id=34;
	            public static void main(String[] args) {
	              // venky v=new venky();
	            //   System.out.println(v.id);
	               System.out.println("inner class");
	               System.out.println(num);
	            }
	            
		}

}

///NOTE:-we cannot access private data from one class to another class

//---->private variable can work
//---->inner classes can declare private can work
//---->conctructor will private is possibule
//---->private method is possibule it can work


//---->interface can use private key word not possibule
//---->class can declare use private key word not possibule
//---->private block are not possibule 
 
