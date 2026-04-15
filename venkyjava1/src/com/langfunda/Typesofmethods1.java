package com.langfunda;

//1) No return type + no arguments
public class Typesofmethods1 {
	void hello() {
		System.out.println("hello this is venky");
	}

	public static void well() { // this method will not in main call then no output this is used access
								// modifiers thats why
		// after u can call in this method into a main method then output will come
		System.out.println("welcome java");
	}

     //main method calledby the jvm
	public static void main() {
		System.out.println("main mathod started");
		// static method directly call in static area we no need to object
		Typesofmethods1.well();//static methods are by useing class
		//creating object 
		Typesofmethods1 t = new Typesofmethods1();
		//byuseing object referance call instance method
		t.hello();
		
		System.out.println("main mathod ended");
	
	}
	// public static void well() {
	// System.out.println("welcome java");
	// }

}
