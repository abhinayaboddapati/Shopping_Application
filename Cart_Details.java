package com.shopping.dto;

public class Cart_Details
{
	private int Cart_Id;
	private int Product_Id;
	private int Customer_Id;
	private int Product_Quantity;
	public Cart_Details(){}
	public Cart_Details(int cart_Id, int product_Id, int customer_Id, int product_Quantity) {
		super();
		Cart_Id = cart_Id;
		Product_Id = product_Id;
		Customer_Id = customer_Id;
		Product_Quantity = product_Quantity;
	}
	public int getCart_Id() {
		return Cart_Id;
	}
	public void setCart_Id(int cart_Id) {
		Cart_Id = cart_Id;
	}
	public int getProduct_Id() {
		return Product_Id;
	}
	public void setProduct_Id(int product_Id) {
		Product_Id = product_Id;
	}
	public  int getCustomer_Id() {
		return Customer_Id;
	}
	public void setCustomer_Id(int customer_Id) {
		Customer_Id = customer_Id;
	}
	public int getProduct_Quantity() {
		return Product_Quantity;
	}
	public void setProduct_Quantity(int product_Quantity) {
		Product_Quantity = product_Quantity;
	}
	public String toString()
	{
		return "getCart_Id()+\n getProduct_Id()+\n getCustomer_Id()+\n getProduct_Quantity()";
	}
}
