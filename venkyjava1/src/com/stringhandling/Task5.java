package com.stringhandling;

public class Task5 {
	//Write a Java program that takes a string where each word contains a number indicating its correct position in the sentence. Rearrange the words based on these numbers and print the correct sentence without the numbers.
	//Example:
		//Input: going2 to3 school4 iam1
		//Output: iam going to school

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name="going2 to3 school4 iam1";
      String [] ss=name.split(" ");
     String []nn=new String[ss.length]; 
   //  System.out.println(ss.length); 4
       for(String a:ss) {
    	   int pos=a.charAt(a.length()-1)-'0';//'o' nii char laga thisukokapothi 2 assci key value vasthadi
    	   //System.out.println(pos);//2 3 4 1
    	   String act=a.substring(0,a.length()-1);
    	   nn[pos-1]=act;
    	   //System.out.println(nn);
    	  // System.out.println(act);//going to school i am
    	   //System.out.println(pos);//2 3 4 1
       }
       for(String sss:nn) {
    	   System.out.print(sss+" ");
       }
	}
	}


