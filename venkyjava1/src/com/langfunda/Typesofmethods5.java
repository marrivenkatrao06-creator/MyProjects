package com.langfunda;
import java.util.Scanner;
//with return type +with args

//WAP to get the areas of triangle,square,rectangle,circle
//area of triangle=0.5*base*height
//area of square = side *side
//area of rectangle= length*breadth
//area of circle =PI *r*r
public class Typesofmethods5 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner s=new Scanner(System.in);
		System.out.println("enter base:");
		double base=s.nextDouble();
		System.out.println("enter height:");
		double height=s.nextDouble();
		Typesofmethods5 b=new Typesofmethods5();
		b.triangle(base,height);
		double tt=triangle(base,height);
		System.out.println("area of triangle:"+tt);
		
		System.out.println("enter raduis:");
		double radius=s.nextDouble();
		b.circle(radius);
		double cir=circle(radius);
		System.out.println("area of circle:"+cir);
		
		
		 
	}
	 static double triangle(double base,double height) {
		   double tot=0.5*base*height;
		
		return tot;
		
		
	}
	 static double circle(double a) {
	 double cc=Math.PI *a*a;
	 return cc;
	 }

}
