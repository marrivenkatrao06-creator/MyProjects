package com.langfunda;
// user defined data type in object data type
class emp {
	int eid = 1;
	String ename = "venky";
	char gender = 'm';
	int age = 23;
	long phone = 8247860459l;
	Address address = new Address();//address class loo data can acess in this class thats why we creat in here this object
}

class Address {
	String flatno = "123";
	String plotname = "lig";
	String street = "kphp";
	String city = "hyd";
	String state = "tg";
	long pin = 500072l;

}

public class Datatype4 {

	public static void main(String[] args) {
		emp em1 = new emp();
		System.out.println(em1.eid);
		System.out.println(em1.ename);
		System.out.println(em1.gender);
		System.out.println(em1.age);
		System.out.println(em1.phone);
		System.out.println(em1.address.flatno);
		System.out.println(em1.address.plotname);
		System.out.println(em1.address.street);
		System.out.println(em1.address.city);
		System.out.println(em1.address.state);
		System.out.println(em1.address.pin);
	}

}
