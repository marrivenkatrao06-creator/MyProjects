package com.oops_encapsulation;

///DTO:data transfer object
///POJO:plain old java object
///Data model

public class Encapsulation1 {
	int sid;
	String sname;
	int age;
	private String clg;
	
	 void setSid(int sid) {
		 this.sid=sid;
		}
	 int getSid() {
		 return sid;
	 }
	 void setSname(String sname) {
		 this.sname=sname;
		}
	 String getSname() {
		 return sname;
	 }
	 void setAge(int age) {
		 this.age=age;
		}
	 int getAge() {
		 return age;
	 }
//	 void setClg(String sname) {
//		 this.Clg=sname;
//		}
//	 String getClg() {
//		 return Clg;
//	 }

}
