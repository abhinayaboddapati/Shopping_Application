package com.shopping.dto;

import java.sql.Date;

public class Product_Details 
{
	private int Product_Id;
	private String Product_Name;
	private String Product_Brand;
	private double Product_Price;
	private Date Product_M_F_Date;
	private Date Product_Exp_Date;
	private int Product_Quantity;
	private String Product_Category;
	private double Product_Discount;
	public Product_Details () {}
	public Product_Details(int product_Id, String product_Name, String product_Brand, double product_Price,
			Date product_M_F_Date, Date product_Exp_Date, int product_Quantity, String product_Category,
			double product_Discount) {
		
		Product_Id = product_Id;
		Product_Name = product_Name;
		Product_Brand = product_Brand;
		Product_Price = product_Price;
		Product_M_F_Date = product_M_F_Date;
		Product_Exp_Date = product_Exp_Date;
		Product_Quantity = product_Quantity;
		Product_Category = product_Category;
		Product_Discount = product_Discount;
	}
	public int getProduct_Id() {
		return Product_Id;
	}
	public void setProduct_Id(int product_Id) {
		Product_Id = product_Id;
	}
	public String getProduct_Name() {
		return Product_Name;
	}
	public void setProduct_Name(String product_Name) {
		Product_Name = product_Name;
	}
	public String getProduct_Brand() {
		return Product_Brand;
	}
	public void setProduct_Brand(String product_Brand) {
		Product_Brand = product_Brand;
	}
	public double getProduct_Price() {
		return Product_Price;
	}
	public void setProduct_Price(double product_Price) {
		Product_Price = product_Price;
	}
	public Date getProduct_M_F_Date() {
		return Product_M_F_Date;
	}
	public void setProduct_M_F_Date(Date date) {
		Product_M_F_Date = date;
	}
	public Date getProduct_Exp_Date() {
		return Product_Exp_Date;
	}
	public void setProduct_Exp_Date(Date date) {
		Product_Exp_Date = date;
	}
	public int getProduct_Quantity() {
		return Product_Quantity;
	}
	public void setProduct_Quantity(int product_Quantity) {
		Product_Quantity = product_Quantity;
	}
	public String getProduct_Category() {
		return Product_Category;
	}
	public void setProduct_Category(String product_Category) {
		Product_Category = product_Category;
	}
	public double getProduct_Discount() {
		return Product_Discount;
	}
	public void setProduct_Discount(double product_Discount) {
		Product_Discount = product_Discount;
	}
	public String toString()
	{
		return " getProduct_Id() +\n getProduct_Name() +\n getProduct_Brand() +\n getProduct_Price()+ \n getProduct_M_F_Date()+ \n getProduct_Exp_Date()+\n getProduct_Quantity()+\n getProduct_Category()+ \n getProduct_Discount()";
	
	}
//	public void setProduct_M_F_Date(Date valueOf) {
//		// TODO Auto-generated method stub
//		
//	}
//	
	
}
