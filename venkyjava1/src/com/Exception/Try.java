package com.Exception;

public class Try {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int a = 10 / 0;
			String name = "null";
			int len = name.length();
		} catch (ArithmeticException e) {
			System.out.println("Arithmetic");

		}catch(NullPointerException r) {
			System.out.println("null");
			
		}catch(Exception g) {
			System.out.println("Ec");
		}
	}

}
