package com.constructortypes;


class animalparent{
		animalparent(){
			System.out.println("animalparent no args");
		}
	}





	class animal1 extends animalparent{
		int legs;
		String breed;

	animal1(){
	//--->   this(4,"husky");
		System.out.println("animal no args");
	}
	animal1(int legs,String breed){
		this.legs=legs;
		this.breed=breed;
		//System.out.println(breed);
		
	}

	void show() {
		System.out.println("legs:"+legs);
		System.out.println("bread;"+breed);
		}
	}



	public class Constructor8 extends animal1{
		Constructor8(){
			super(4,"husky");
			//this(45,"pigg");
			System.out.println(" no args for Constructor7");
		}
		Constructor8(int legs,String breed){
			System.out.println("hhhhhhhhhhhh");
			this.legs=legs;
			
			this.breed=breed;
			
		}Constructor8(animal b){
			this.legs=b.legs;
			this.breed=b.breed;
			
		}
		

		public static void main(String[] args) {
			System.out.println("main for Constructor8");
			animal1 b=new Constructor8();
			b.show();
			
			}
		
	}
		






