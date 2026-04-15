package com.javaintro;

public class Jvmmemoryms {
      int eid;
      String empname;
      static String orgname;
	public static void main(String[] args) {
	    System.out.println("main method start");
	    System.out.println(orgname);
	    Jvmmemoryms e1=new Jvmmemoryms();
	    e1.eid=10;
	    e1.empname="venky";
	    orgname="vcube";
	    System.out.println(orgname);
	    System.out.println(e1.eid);
	    System.out.println(e1.empname);
	    Jvmmemoryms e2=new Jvmmemoryms();
	    e2.eid=20;
	    e2.empname="sai";
	    System.out.println(orgname);
	    System.out.println(e2.eid);
	    System.out.println(e2.empname);
	    Jvmmemoryms.orgname="pandu";
	    Jvmmemoryms e3=new Jvmmemoryms();
	    e3.eid=30;
	    e3.empname="mahi";
	    System.out.println(Jvmmemoryms.orgname);
	    System.out.println(e3.eid);
	    System.out.println(e3.empname);
	    Jvmmemoryms e4=new Jvmmemoryms();
	    e4.eid=30;
	    e4.empname="mahi";
	    e4.orgname="last";
	    System.out.println(e4.orgname);
	    System.out.println(e4.eid);
	    System.out.println(e4.empname);
	}

}
