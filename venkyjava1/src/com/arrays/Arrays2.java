package com.arrays;

public class Arrays2 {
	//int [] number=new int[50000000000000]; //The literal 50000000000000 of type int is out of range------>This A compile time error 
    //int [] num=new int[-10];//this a  Exception in run time error index value start with 0 not for -10----->This is A Run time error
	//int []num=new int[214748647];//--->Exception request array size exceeds vn limit at com.arrays
	public static void main(String[] args) {
		String [] names=new String [5];
		names[0]="venky";
		names[1]="sai";
		names[2]="pandu";
		names[3]="koti";
		names[4]="love";
		char []gender=new char[5];
			gender[0]='m';
			gender[1]='f';
			gender[2]='T';
			gender[3]='m';
			gender[4]='f';
			float[] height=new float[5];
			height[0]='m';//109.0
			height[1]='f';//102.0
			height[2]='T';//84.0
			height[3]='m';//109.0
			height[4]='f';//102.0
			float[] weight=new float[5];
			 weight[0]=100;
			 weight[1]=55;
			 weight[2]=45;
			 weight[3]=60;    //here weight [3] value is 62
			 weight[3]=62;
			 double[] sal=new double[5];
			 sal[0]=10000;
			 sal[1]=55000;
			 sal[2]=45000;
			 sal[3]=60000;   
			 sal[4]=62000;
			
	//	for(int n:names)---->invalid
		for(String n:names) {    //---->valid
			System.out.println(n);
		}
		System.out.println("***********");
		for(int i=0;i<names.length;i++) {
			System.out.println(names[i]);
		}
		System.out.println("___________");
		for(int i=0;i<gender.length;i++) {
			System.out.println(gender[i]);
		}System.out.println("#############");
		for(int i=0;i<height.length;i++) {
			System.out.println(height[i]);
		}System.out.println("--------------------");
		for(int i=0;i<weight.length;i++) {
			System.out.println(weight[i]);
		}System.out.println("&&&&&&&&&&&&&&&&");
		for(int i=0;i<sal.length;i++) {
			System.out.println(sal[i]);
		}System.out.println("++++++++++++++++++++");
		
	}
}


