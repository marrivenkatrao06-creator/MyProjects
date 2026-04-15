package com.Loopstatment;

import java.util.Scanner;

//WAP to print factorial of given number using recursion?
public class For8 {
	static long fact(long n) {
		if (n == 0 || n == 1) {
			return 1;
		}
		return n * fact(n - 1);
}

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter A number:");
		long num = s.nextLong();
		fact(num);
		long last = fact(num);
		System.out.println(last);
		s.close();
	}

}
