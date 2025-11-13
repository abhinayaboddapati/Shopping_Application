package com.shopping.service;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import com.shopping.dao.ProductDao;
import com.shopping.dto.*;
public class ProductService
{
	ProductDao productDao=new ProductDao();
	public  void details()
	{
		
		Scanner sc=new Scanner(System.in);
		
		
		ProductService productService=new ProductService();
//		System.out.println("enter the brand");
//		String Product_Brand=sc.next();
//		System.out.println("Product quantity");
//		int Quantity=sc.nextInt(); 
//		String d[]={"First","Second","third","fourth"};
//		for(int i=0;i< Quantity;i++)
//		{
			
//		System.out.println("enter the"+ " "+ d[i]+"  " +"product details");
		
		System.out.println("enter the product name");
		String Product_Name=sc.next();
		System.out.println("enter the product brand");
		String Product_Brand=sc.next();
		System.out.println("enter the product price");
		double Product_Price=sc.nextDouble();
		System.out.println("enter the product manufactur date");
		String Product_M_F_Date=sc.next();
		System.out.println("enter the product expiry  date");
		String Product_Exp_Date=sc.next();
		System.out.println("enter the product quantity");
		int Product_Quantity=sc.nextInt();
		System.out.println("enter the product category");
		String Product_Category=sc.next();
		System.out.println("enter the product discount");
		Double Product_Discount=sc.nextDouble();
		Product_Details productDetails=new Product_Details();
	
		productDetails.setProduct_Name(Product_Name);
		productDetails.setProduct_Brand(Product_Brand);
		productDetails.setProduct_Price(Product_Price);
		productDetails.setProduct_M_F_Date(Date.valueOf(Product_M_F_Date));
		productDetails.setProduct_Exp_Date(Date.valueOf(Product_Exp_Date));
		productDetails.setProduct_Quantity(Product_Quantity);
		productDetails.setProduct_Category(Product_Category);
		productDetails.setProduct_Discount(Product_Discount);
		if(productDao.insertDetailsOfProduct(productDetails))
		{
			System.out.println("data inserted successfully..");
		}
		else
		{
			System.out.println("insertion failure");
		}
		}
//	}
	public  void details1()
	{
		
		Scanner sc=new Scanner(System.in);
		
		ProductDao productDao=new ProductDao();
	
		System.out.println("enter the brand");
		String Product_Brand=sc.next();
		System.out.println("Product quantity");
		int Quantity=sc.nextInt(); 
		String d[]={"First","Second","third","fourth"};
		for(int i=0;i< Quantity;i++)
		{
			
		System.out.println("enter the"+ " "+ d[i]+"  " +"product details");
		
		System.out.println("enter the product name");
		String Product_Name=sc.next();
//		System.out.println("enter the product brand");
//		String Product_Brand=sc.next();
		System.out.println("enter the product price");
		double Product_Price=sc.nextDouble();
		System.out.println("enter the product manufactur date");
		String Product_M_F_Date=sc.next();
		System.out.println("enter the product expiry  date");
		String Product_Exp_Date=sc.next();
		System.out.println("enter the product quantity");
		int Product_Quantity=sc.nextInt();
		System.out.println("enter the product category");
		String Product_Category=sc.next();
		System.out.println("enter the product discount");
		Double Product_Discount=sc.nextDouble();
		Product_Details productDetails=new Product_Details();
	
		productDetails.setProduct_Name(Product_Name);
		productDetails.setProduct_Brand(Product_Brand);
		productDetails.setProduct_Price(Product_Price);
		productDetails.setProduct_M_F_Date(Date.valueOf(Product_M_F_Date));
		productDetails.setProduct_Exp_Date(Date.valueOf(Product_Exp_Date));
		productDetails.setProduct_Quantity(Product_Quantity);
		productDetails.setProduct_Category(Product_Category);
		productDetails.setProduct_Discount(Product_Discount);
		if(productDao.insertDetailsOfProduct(productDetails))
		{
			System.out.println("data inserted successfully..");
		}
		else
		{
			System.out.println("insertion failure");
		}
		}
	}
		public List<Product_Details> allProductDetails()
		{
			 List<Product_Details> allProductDetails= productDao.getAllProductDeatils();
			 return allProductDetails;
					 
		}

}




