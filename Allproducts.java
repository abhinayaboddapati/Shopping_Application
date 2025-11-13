package com.shopping.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.shoping.util.JDBCConnection;

public class Allproducts 
{
	String sal="Select * from a14_e_commerce.product_details where Product_Id=1";
	public  void  details1()
	{
		try {
			Connection connection=JDBCConnection.forMySQLConnection();
			
			Statement statement=connection.createStatement();
			ResultSet resultSet=statement.executeQuery(sal);
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
