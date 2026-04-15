package com.acessmodifiers02;
import com.accessmodifiers01.Public1;
import com.accessmodifiers01.*;

public class Public3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("main started");
		Public1 t=new Public1();
		System.out.println(t.id);
		//Demo1_private1 tt=new Demo1_private1();----because of it can have a private construcotr
		
//		Default1 tt=new Default1();
//		System.out.println(tt.age);  //it possibule constructor can have a public
	}

	
}
