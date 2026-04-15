package com.logicalStament;

import java.util.Scanner;

public class Nestedswitchcase1 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a Catogiry:");
		String catg = s.next();
		switch (catg) {
		case "fruits" -> {
			System.out.println("Enter item for description and price:");
			String item = s.next();
			switch (item) {
			case "org" -> System.out.println("Orange and 12range rate is120 Rs");
			case "mng" -> System.out.println("Mango and 1Kg rate is200 Rs");
			case "guva" -> System.out.println("Guva and 1Kg rate is60 Rs");
			case "bnn" -> System.out.println("Bannana and 1Kg rate is200 Rs");
            default ->System.out.println("This "+item+" Is Not fund...");


			}

		}
		case "veggies" -> {
			System.out.println("Enter item for description and price:");
			String vegitem = s.next();
			switch(vegitem) {
			case"tmt"->System.out.println("Tomato and Kg 50Rs");
			case"ptt"->System.out.println("potato and Kg 60Rs");
			case"bnd"->System.out.println("Bendi and Kg 40Rs");
			case"onn"->System.out.println("onions and Kg 30Rs");
			case"drm","Drm"->System.out.println("Drumstics and 12peces 50Rs");
			default ->System.out.println("This "+vegitem+" Is Not Found");
			}

		}
		default -> System.out.println("Enter category is not Avalibule");
		}
		s.close();
	}

}
