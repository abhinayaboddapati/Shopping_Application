package com.shopping.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.shoping.util.JDBCConnection;
import com.shopping.dto.Product_Details;
import com.shopping.service.ProductService;

public class AdminService 
{
	public static String insert="insert into Product_Details( Product_Name, Product_Brand, Product_Price, Product_M_F_Date, Product_Exp_Date, Product_Quantity, Product_Category, Product_Discount) values (?,?,?,?,?,?,?,?)";
	public void adminLogin()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the emaild or number");
		String Email=sc.next();
		System.out.println("enter the a valid password");
		String password=sc.next();
		CustomerDao  dao=new CustomerDao();
			if(dao.selectAdminDetailsByUsingEmailidorMobileNumberAndPassword(Email,password))
			{
				System.out.println("login sucessfull");
				System.out.println(" 1 ::to strore the product details");
				System.out.println("2  :: to store the minimum details");
				int value=sc.nextInt();
				switch(value)
				{
				
				case 1:
				{
					ProductService product=new ProductService();
					product.details();
				}
				case 2:
				{
					ProductService product=new ProductService();
					product.details1();
				}
				
				break;
				default:
				{
					System.out.println("not inserted");
				}
				}
			}
			else
			{
				System.out.println("invalid email or password");	
			}
			}
			
			
			
	}



