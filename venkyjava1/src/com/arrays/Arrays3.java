package com.arrays;

public class Arrays3 {
// types of errors some MCQ'S && basics of arrays
	public static void main(String[] args) {
	//	int []num= {};
//       System.out.println(num.length);---0
//		System.out.println(num);-->Adress of the array=[I@2b2fa4f7
//		System.out.println(num[0]);//Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 0 out of bounds for length 0
        //int []arr= {12};
        //System.out.println(arr);//Adress of the array=[I@2b2fa4f7
		int [] num1=new int[2];
		num1[0]=12;
		num1[1]=13;
		//num1[2]=14;
		//num1[3]=15;
		//for(int n:num1) {
		//	System.out.println(n);//OUT OFF BOUNS EXCEPTION----->//Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
			                                                     //  at com.arrays.Arrays3.main(Arrays3.java:15)
		//	}
		int abc[]= {13,14};
		System.out.println(abc[0]);
		System.out.println(abc[1]);
		//System.out.println(abc[2]);//Throw the error
		System.out.println("----------------");
		String [] str= {"venky","sai","pandu","kot","komali"};
		for(String s:str) {
			System.out.println(s);
		}
	}

}
