package com.langfunda;

public class Testdemo1 {
	// instance data
	int student_id = 101;
	String student_name = "srinu";
	int _age = 55;
	int $age = 45;
	// var cant use in class level
	static int var = 34;

	static void hhh() {
		System.out.println("hello");
	}

	// var name="venky";
	// instance method
	void hello() {
		System.out.println("welcome java funda");
	}

	public static void main(String[] args) {
		// var it can use in method level.var is avilbule in 18th version to now
		var id = 22;
		// creating an object
		Testdemo1 t1 = new Testdemo1();
		System.out.println(t1.student_id);
		t1.hello();
	
		System.out.println(id);

	}

}
