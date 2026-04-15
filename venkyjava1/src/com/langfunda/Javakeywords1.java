package com.langfunda;
// final is in class in not extends
public final class Javakeywords1 {
	//final is use in method not override
	final void rk() {
 	   int z=67;
 	   System.out.println(z);
    }
     static void sai() {
 	  int x=68;
 	  System.out.println(x);
   }
     //final is use for varibules but not change
       final  int z=50;
      // abstract void method2();
       //abstract method are not implements only declared
       //abstract method can use that cls is confomlly in abstract cls
       //in abstract cls we cant create objects
      // abstract void method2();

       
       
       //Native methods do not specify a body
       //native methods are implements in defferent places by using object
       //native is used in java to communicate with different languages librariess like c,python,c++,etc..
       //
       native void method1(); 
    	   
        
	public static void main(String[] args) {
        boolean a=true;
        int z=40;
        System.out.println(a);
        Javakeywords1 t1=new Javakeywords1();
       t1. hello();
       System.out.println(z);
       t1.rk();
       sai();
       t1.method1();//native throw unsetisfied linkage error
        
	}
            //  int add() {
        //	int sum=10+20;
        	//retun sum;
        //}
        void hello() {
           //System.out.println("hi");
        }
        
	}


