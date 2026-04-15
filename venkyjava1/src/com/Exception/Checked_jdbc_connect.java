package com.Exception;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Checked_jdbc_connect {
	static Scanner s=new Scanner(System.in);
	
	///update
	static void update() {
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Sucessfully added jar file");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch68","root","root");
		System.out.println("sucessfully get sql ");
		 
		Statement st = con.createStatement();
		//Update query
		String update=("UPDATE student SET sname = 'Venkatrao' WHERE stno = 1;");
		int row=st.executeUpdate(update);
		System.out.println("row affected by the update:"+row);
		System.out.println("fetching data....");
		//this is update query
		
		
		 ResultSet rs = st.executeQuery("select * from student;");
		 
		 while(rs.next()) {
			 System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3));
		 }
		 con.close();
	}catch(Exception e) {
		System.out.println(e.getMessage());
		
	}
		
	}
	
	
	static void insert() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Sucessfully added jar file");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch68","root","root");
			System.out.println("sucessfully get sql ");
			 
			Statement st = con.createStatement();
			//insert query
			System.out.println("Enter insert Query");
			String in=s.nextLine();
			String insert=(in);
			int row=st.executeUpdate(insert);
			System.out.println("row affected by the update:"+row);
			System.out.println("fetching data....");
			//this is update query
			
			
			 ResultSet rs = st.executeQuery("select * from student;");
			 
			 while(rs.next()) {
				 System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3));
			 }
			 con.close();
			
		}catch(Exception i) {
			System.out.println(i.getMessage());
			
		}
	}
	
	
	

	public static void main(String[] args) throws ClassNotFoundException,SQLException{
		System.out.println("main method started");
		//update();      //update
		insert();      //insert
		
		
		
			}

}
