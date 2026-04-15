package com.javaintro;

public class Test4 {
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize called !");
	}
	
	public static void main(String[] args) {
		System.out.println("maian started");
		Test4 t1=new Test4();
		//com.javaintro.Test4@2b2fa4f7
		Test4 t2=new Test4();
		//com.javaintro.Test4@1dbd16a6
		Test4 t3=new Test4();
		//com.javaintro.Test4@7ad041f3
		Test4 t4=new Test4();
		//com.javaintro.Test4@251a69d7
		t1 =null;
		//Test4 t5=new Test4();
		System.out.println(t1);
		System.out.println(t2);
		System.out.println(t3);
		System.out.println(t4);
		//System.out.println(t5);
	}

}
