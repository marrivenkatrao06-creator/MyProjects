package com.myprojects;
///----------------restaurantdemo(database)---------
//SELECT * FROM batch68.restaurantdemo;
//use batch68;
//create table restaurantDemo
//(orderid int auto_increment primary key,foodType varchar(10),foodItem varchar(15),plates int ,total decimal);

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Restaurants {
	static Connection con;
	
	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			 con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch68","root","root");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
public static void main(String[] args) throws SQLException {
		System.out.println("Welcome To Venky Restaurants");
		method1();
	}


	static void method1() throws SQLException {
		int price=0;
		int sum=0;
		int tt=0;
		String item="";
		int gst=0;
		int total=0;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter A Type Of Food:");
		String catg = s.next();
		switch (catg) {
		case "non-veg" -> {
			System.out.println("Enter only Biryani for description and price:");
			item = s.next();
			
			switch (item) {
			case "chicken" ->{
				System.out.println("chicken-Biryani 1 Plate rate is200 Rs");
				price = 200;
			}
			case "fish" -> {
				System.out.println("Fish-biryani and 1 plate rate is300 Rs");
				price=300;
			}
			case "mutton" ->{
				System.out.println("mutton-biryani and 1 plate rate is450 Rs");
				price=450;
			}
			case "frans" ->{
				System.out.println("frans-biryani and 1 plate rate is400 Rs");
				price=400;
			}
			default -> System.out.println("This " + item + " Is Not fund...");
			}
		}
		case "veg" -> {
			System.out.println("Enter item for description and price:");
			item = s.next();
			switch (item) {
			case "meals" -> {
				System.out.println("meals 1 plate 150Rs");
				price=150;
			}
		    case "paneer" -> {
		    	System.out.println("paneer-rice and 1plate 160Rs");
		    	price=160;
		    }
			case "jeera" ->{
				System.out.println("jeera-rice and 1 plate 40Rs");
				price=40;
			}
			case "lemon" -> {
				System.out.println("lemon-rice and 1 plate 60Rs");
				price=60;
			}
			case "mushroom" -> {
				System.out.println("mushroom-rice and 1plate 300Rs");
				price=300;
			}
			default -> System.out.println("This " + item + " Is Not Found");
			}
}
		default -> System.out.println("Enter category is not Avalibule");
		
		}
		System.out.println("how many plates you want sir:");
		int num = s.nextInt();
		
		 total=num*price;
		gst=num*10;
		 tt=total+gst;
		 sum=tt;
		 
		 sum=sum+tt;
		 System.out.println("GST:"+gst);
		System.out.println("Your Total Food Amount Is(all taxes included):" +tt );
		System.out.println();
		System.out.println("You Want More Food:");
		boolean status = s.nextBoolean();
		if (status) {
			method1();
		}else {
			
			//sum=sum+tt;
			System.out.println("With All Charges The Amount is:"+sum);
			
		}
		
		PreparedStatement s1=con.prepareStatement("insert into restaurantDemo(foodType,foodItem,plates,total) values(?,?,?,?)");
		s1.setString(1, catg);
		s1.setString(2, item);
		s1.setInt(3, num);
		s1.setInt(4,sum);
		int res=s1.executeUpdate();
		s.close();
	}
}
