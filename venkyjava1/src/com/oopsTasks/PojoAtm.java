package com.oopsTasks;

public class PojoAtm {
	private int accountNo;
	private String Name;
	private int pin;
	private double balance;
	void setuser(int accountNo,String Name,int pin,double balance)
	{
		this.accountNo=accountNo;
		this.Name=Name;
		this.pin=pin;
		this.balance=balance;
	}
	int getAccountNo()
	{
		return accountNo;
	}
	String getName()
	{
		return Name;
	}
	int getPin()
	{
		return pin;
	}
	double getbalance()
	{
		return balance;
	}
    double deposit(double balance1)
    {
    	if(balance>0)
    	{
    	balance=balance+balance1;	
    	}
    	return balance;
    }
    double withdraw123(double balance1)
    {
    	if(balance>balance1)
    	{
    		balance=balance-balance1;
    	}
    	else
    	{
    		System.out.println("your balance is Low !!");
    	}
    	return balance;
    }
    void pinchange1(int oldpin,int newpin)
    {
    	if(oldpin==pin)
    	{
    		pin=newpin;
    		System.out.println("successfully pin changed");
    	}
    	else
    	{
    		System.out.println("current pin and you entered old pin is not matching !!");
    	}
    }
	

	

}
