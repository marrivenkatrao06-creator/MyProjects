package com.javaintro;

		public class Test6 {
			{
				 System.out.print("instance1 ");
			}

			 void main(String[] args) {
		      System.out.print("main ");
		      Test6 t=new Test6();
		     t. add();
			}
			void add(){
				int a=10;
				int b=10;
				System.out.println(a+b);
				
			}
			{
				 System.out.println("instance2 ");
			}

		

	}


