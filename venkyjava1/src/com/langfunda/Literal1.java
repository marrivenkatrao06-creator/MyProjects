package com.langfunda;

public class Literal1 {
//intrgral literals -->octal,hexa,decimal,binary
	public static void main(String[] args) {
		// int a;//the local varible a may not have been initialized
		int a = 100;
		int a2=789;
		int a3=643;
		//octal literals:starts with 0 and base 8(0to7)
		int a4=0567;
		//5*8^2+6*8^1+7*8^0=320+48+7=375
		int a5=05674;
		//the literal 0349 of type int is out of range
		//int a6=0349;
		//hexa starts with 0x or 0X base is 16(0 to 9&a-f/A-F)
		int a6=0x234;
		int a7=0xabc123;
		int a8=0b1100;//binary literal 1,0...it write small b OR capital B 
		//8 4 2 1-->12
		//1 1 0 0
		int a9=45;//decimal literals
		
		System.out.println(a);
		System.out.println(a2);
		System.out.println(a3);
		System.out.println(a4);
		System.out.println(a8);//12

	}

}
