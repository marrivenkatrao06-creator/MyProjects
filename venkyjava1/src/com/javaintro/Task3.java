package com.javaintro;

public class Task3 {
	static int id=55;
	String name;
	 static int bal=800;

	public static void main(String[] args) {
        System.out.println("Bank info");
         Task3 t1=new Task3();
        t1.name="hari";
       // t1.bal=500;
        System.out.println("account number:"+id);
        System.out.println("account name:"+t1.name);
        System.out.println("balnce:"+bal);
        
        
        Task3 t2=new Task3();
        t2.name="Habi";
        //t2.bal=600;
        id++;
       // bal++;
        System.out.println("account number:"+id);
        System.out.println("account name:"+t2.name);
        System.out.println("total:" + (++bal));
        
        
        Task3 t3=new Task3();
        t3.name="sam";
        t3.bal=700;
        id++;
        System.out.println("account number:"+id);
        System.out.println("account name:"+t3.name);
        System.out.println("balnce:"+t3.bal);
        
        
        Task3 t4=new Task3();
        t4.name="naresh";
        t4.bal=890;
        id++;
        System.out.println("account number:"+id);
        System.out.println("account name:"+t4.name);
        System.out.println("balnce:"+t4.bal);
        }
	{
		//id++;
	}

}
