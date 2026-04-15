package com.oops_encapsulation;

public class Encapulation2 {
	String mail;
	String id;
	String name;
	String course;
	long ph;
	int age;
	
	 void setMail(String mail) {
			this.mail=mail+"@gmail.com";
		}
		String getMail() {
			return mail;
		}
	
	
	 void setId(String id) {
		this.id="21KH1A05"+id;
	}
	String getId() {
		return id;
	}
	 void setName(String name) {
		this.name=name+"-NIT";
	}
	 String getName() {
			return name;
		} 
	 void setCourse(String course) {
			this.course=course+"-B.Tech";
		}
	 String getCourse() {
			return course;
		} 
	 void setPh(Long ph) {
		// this.ph="+91"+ph;
		 this.ph=ph;
	 }
	 Long getPh() {
		 return ph;
	 }
	 void setAge(int age) {
		 this.age=age;
		 
	 }
	 int getAge() {
		 return age;
	 }
}
