package com.arrays;
//WAP to print sum off all the marks & avg of all the marks....? 
public class Arrays4 {
 static int []num= {1,2,3,4,5,6,7,};
	public static void main(String[] args) {
		for(int i:num) {
			System.out.print(i+" ");
		}
		int [] marks= {72,41,62,58,65,71};
		int sum=0;
		double avg=0;
		for(int i=0;i<marks.length;i++) {
			sum=marks[i]+sum;
		}
		avg=sum/marks.length;
		System.out.println();
		System.out.println("sum:"+sum);
		System.out.println("avg:"+avg);
	}
}
