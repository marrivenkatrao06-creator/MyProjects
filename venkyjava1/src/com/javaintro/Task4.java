package com.javaintro;

public class Task4 {
	
	static void m1() {
		 Task4 t6=new Task4();
	}

	public static void main(String[] args) {
         System.out.println("main method");
         Task4 t1=new Task4();
         //com.javaintro.Task4@2b2fa4f7

         Task4 t2=new Task4();
         //com.javaintro.Task4@1dbd16a6

         Task4 t3=new Task4();
         //com.javaintro.Task4@7ad041f3

    
         t1=null;
         System.gc();
         Task4 t4=new Task4();
        // t1=t4;
         t2=t3;
         System.gc();
         new Test4();
         System.gc();
         m1();
         System.gc();
//         System.gc();
//         System.out.println(t1);
//         System.out.println(t2);
//         System.out.println(t3);
//         System.out.println(t4);

         
	}
	@Override
	protected void finalize()  {
	
		System.out.println("Garbage collector works............");
	}

}
