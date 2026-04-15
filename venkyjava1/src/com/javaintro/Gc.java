package com.javaintro;

public class Gc {
	static void m1() {
		Gc g1=new Gc();
	}

	public static void main(String[] args) {
		Gc g1=new Gc();
		//null object
		g1=null;
		Gc g2=new Gc();
		Gc g3=new Gc();
		//annoynouss
		g2=g3;
		//object not creat
		new Gc();
		//method inside finilise
		m1();
		//System.gc();
		Runtime.getRuntime().gc();
	}
@Override
protected void finalize() throws Throwable {
System.out.println("Gc Work");
	super.finalize();
}
}
