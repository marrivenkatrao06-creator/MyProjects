package com.Exception;

import java.lang.Throwable;

// only checked Exception no Exception will not use  by mistake u can use then throw the error
public class Task1 {

	public static void main(String[] args) {

	try {
		System.out.println("hello");
//		int a=10/0;
//		System.out.println(a);
	}catch(IoException e) {
		System.out.println("Exception catch");
	}finally{
		System.out.println("welcome");
		
	}System.out.println("bye");
	System.out.println("bye");
	System.out.println("bye");

	}

}
