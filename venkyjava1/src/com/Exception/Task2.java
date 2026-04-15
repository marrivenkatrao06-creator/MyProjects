package com.Exception;

import java.util.Scanner;
//Exception will throw the same time
     //--->1.ArrayIndexOutOfBoundsException
     //--->2.NumberFormatExceptionException
     //--->3.ArrayIndexOutOfBoundsException

public class Task2 {

	public static void main(String[] args) {
		int a[] = { 1, 2, 3, 4, 5 };
		Scanner s = new Scanner(System.in);

//		try {
		//	System.out.println("Enter index position in above array below 4:");
			//int index = s.nextInt();
		//	System.out.println(a[index]);
//		}catch (ArrayIndexOutOfBoundsException e) {
//			System.err.println(e.getMessage());
//		}
			
try {
			System.out.println("Enter a number:");
			String SS = s.next();
			int b = Integer.parseInt(SS);
		}
			catch (NumberFormatException g) {
				System.out.println("in catch");
				g.printStackTrace();
//				System.err.println();
			}finally {
				System.out.println("venky");
			}
			
//			int c = a[index] / b;
//			System.out.println(c);
//		} catch (ArrayIndexOutOfBoundsException e) {
//			System.err.println(e.getMessage());
//		} catch (ArithmeticException f) {
//			System.err.println(f.getMessage());
//		} catch (NumberFormatException g) {
//			System.err.println(g.getMessage());
//		} finally {
//			System.out.println(" ***********");
//		}

	}

}





//try {
//	System.out.println("Enter index position in above array below 4:");
//	int index = s.nextInt();
//	System.out.println(a[index]);
//}catch (ArrayIndexOutOfBoundsException e) {
//	System.err.println(e.getMessage());
//}
