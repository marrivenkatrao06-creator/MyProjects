package com.langfunda;

public class Typesofmethod7 {
	class Student{
	int sid;
	String sname;
	Address address;
}
class Address{
	String street;
	String city;
}

	public static void main(String[] args) {
		System.out.println("main start");
		Typesofmethod7 b=new Typesofmethod7();
		Student s1=b.getstudent();
		System.out.println(s1.sid);
		System.out.println(s1.sname);
		Address a= b.getAddress();
		System.out.println(a.street);
		System.out.println(a.city);
		
	}
	Student getstudent() {
		Student s= new Student();
		s.sid=203;
		s.sname="venky";
		return s;

} 
	Address getAddress(){
	Address a= new Address();
	a.street="kphp";
	a.city="hyd";
	return a;
}

	
}
