package com.shopping.dto;

import java.sql.Date;
import java.time.LocalDate;

public class Payment_Details
{
	private int Payment_Id;
	private int Customer_Id;
	private int Product_Id;
	private String Paymnet_Type;
	private Double Amount;
	private String Paymnet_Status;
	private String  Payment_Details;
	private LocalDate paymnet_Date;
	public Payment_Details() {}
	
	public Payment_Details(int payment_Id, int customer_Id, int product_Id, String paymnet_Type, String Paymnet_Status, String payment_Details,
			LocalDate paymnet_Date,double Amount) {
		super();
		Payment_Id = payment_Id;
		Customer_Id = customer_Id;
		Product_Id = product_Id;
		Paymnet_Type = paymnet_Type;
		Paymnet_Status= Paymnet_Status;
		Payment_Details = payment_Details;
		this.paymnet_Date = paymnet_Date;
		this.Amount=Amount;
	}

	
	public Double getAmount() {
		return Amount;
	}

	public void setAmount(Double amount) {
		Amount = amount;
	}

	public String getPaymnet_Status() {
		return Paymnet_Status;
	}

	public void setPaymnet_Status(String paymnet_Status) {
		Paymnet_Status = paymnet_Status;
	}

	public int getPayment_Id() {
		return Payment_Id;
	}
	public void setPayment_Id(int payment_Id) {
		Payment_Id = payment_Id;
	}
	public int getCustomer_Id() {
		return Customer_Id;
	}
	public void setCustomer_Id(int customer_Id) {
		Customer_Id = customer_Id;
	}
	public int getProduct_Id() {
		return Product_Id;
	}
	public void setProduct_Id(int product_Id) {
		Product_Id = product_Id;
	}
	public String getPaymnet_Type() {
		return Paymnet_Type;
	}
	public void setPaymnet_Type(String paymnet_Type) {
		Paymnet_Type = paymnet_Type;
	}
	public String getPayment_Details() {
		return Payment_Details;
	}
	public void setPayment_Details(String payment_Details) {
		Payment_Details = payment_Details;
	}
	public LocalDate getPaymnet_Date() {
		return paymnet_Date;
	}

	public void setPaymnet_Date(LocalDate localDate) {
		this.paymnet_Date = localDate;
	}

	@Override
	public String toString() {
		return "Payment_Details [\n Payment_Id=" + Payment_Id + ", \n Customer_Id=" + Customer_Id + ",\n  Product_Id="
				+ Product_Id + ", \n Paymnet_Type=" + Paymnet_Type + ",\n  Amount=" + Amount + ", \n Paymnet_Status="
				+ Paymnet_Status + ", \n Payment_Details=" + Payment_Details + ", \n paymnet_Date=" + paymnet_Date + "]";
	}

	
}
