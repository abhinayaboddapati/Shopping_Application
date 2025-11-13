package com.shopping.dto;

public class Customer_Details 
{
	private int Customer_Id ;
	private String Customer_Name;
	private String Customer_Mailid;
	private long Customer_Mobile_Number;
	private String Customer_Address;
	private String Customer_Gender;
	private String Customer_Password;
	public Customer_Details() {}
	
	public Customer_Details(int customer_Id, String customer_Name, String customer_Mailid, long customer_Mobile_Number,
			String customer_Address, String customer_Gender,String customer_Password)
	{
		
		Customer_Id = customer_Id;
		Customer_Name = customer_Name;
		Customer_Mailid = customer_Mailid;
		Customer_Mobile_Number = customer_Mobile_Number;
		Customer_Address = customer_Address;
		Customer_Gender = customer_Gender;
		Customer_Password=customer_Password;
	}

	public int getCustomer_Id() {
		return Customer_Id;
	}

	public void setCustomer_Id(int customer_Id) {
		Customer_Id = customer_Id;
	}

	public String getCustomer_Name() {
		return Customer_Name;
	}

	public void setCustomer_Name(String customer_Name) {
		Customer_Name = customer_Name;
	}

	public String getCustomer_Mailid() {
		return Customer_Mailid;
	}

	public void setCustomer_Mailid(String customer_Mailid) {
		Customer_Mailid = customer_Mailid;
	}

	public long getCustomer_Mobile_Number() {
		return Customer_Mobile_Number;
	}

	public void setCustomer_Mobile_Number(long customer_Mobile_Number) {
		Customer_Mobile_Number = customer_Mobile_Number;
	}

	public String getCustomer_Address() {
		return Customer_Address;
	}

	public void setCustomer_Address(String customer_Address) {
		Customer_Address = customer_Address;
	}

	public String getCustomer_Gender() {
		return Customer_Gender;
	}
	public void setCustomer_Gender(String customer_Gender) {
		Customer_Gender = customer_Gender;
	}
	
	public String getCustomer_Password() {
		return Customer_Password;
	}

	public void setCustomer_Password(String customer_Password) {
		Customer_Password = customer_Password;
	}
	
	@Override
	public String toString()
	{
		return " getCustomer_Id() +\n  getCustomer_Name()+  \n getCustomer_Mailid()+\n getCustomer_Mobile_Number()+  \n getCustomer_Address()+ \n getCustomer_Gender()+ \n getCustomer_Password+";
	}
}
