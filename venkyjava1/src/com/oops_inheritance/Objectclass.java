package com.oops_inheritance;

public class Objectclass {
	
//	public String toString() {
//		return "hello";
//		
//	}
	protected void finalize() throws Throwable{
		System.out.println("finalize called");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Objectclass b=new Objectclass();
		System.out.println(b);//2b2fa4f7
		System.out.println(b.toString());//hello
		System.out.println(b.hashCode());
		System.out.println(b.getClass()+"----");
		int a=0x2b2fa4f7;
		System.out.println(a);
		//b=null;
		System.gc();
		Objectclass b1=new Objectclass();
		System.out.println(b.equals(b1)+" ++++++++++");
		Objectclass b2=b1;
        System.out.println(b2.equals(b1)+"******");		
	}

}
