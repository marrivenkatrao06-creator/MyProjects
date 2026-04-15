package com.constructortypes;

class Vehicle {
	String model;
	String brand;

	Vehicle() {
		System.out.println("no args for vehicle");
	}
	Vehicle(String model,String brand) {
		this.model=model;
		this.brand=brand;
	System.out.println("2 args for vehicle");
	}

	public static void main(String[] args) {
		System.out.println("main for vehicle");
	}
}

public class Constructor6 extends Vehicle {

	Constructor6() {
		// super(); // edi rasi rayakapoyena extends rayadam valla parent class no args
		// constructor call avuthadi---->rasina rayakapoyena default gaa super() anni
		// untadi

		System.out.println("no args for constructor");
	}

	Constructor6(String model, String brand) {
		//super(); --->default gaa untadi rasi rayakapoyena
		this.model = model;
		this.brand = brand;
		System.out.println("parametrised 2 args");
	}

	public static void main(String[] args) {
		System.out.println("main start");

		Constructor6 b = new Constructor6();
	     b.show();
	    
		Constructor6 b1 = new Constructor6("sonet", "kia");
		  b1.show();

		System.out.println("main ended");

	}

	void show() {
		System.out.println("--------------------");
		System.out.println("model:" + model);
		System.out.println("brand:" + brand);
	}

}
