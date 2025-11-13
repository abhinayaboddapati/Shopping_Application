package com.shopping.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.shoping.util.JDBCConnection;
import com.shopping.dto.Product_Details;

public class ProductDao 
{
	public static String insert="insert into Product_Details( Product_Name, Product_Brand, Product_Price, Product_M_F_Date, Product_Exp_Date, Product_Quantity, Product_Category, Product_Discount) values (?,?,?,?,?,?,?,?)";
	String select="Select * from a14_e_commerce.product_details";
	public boolean  insertDetailsOfProduct(Product_Details product)
	{
		try {
			Connection connection=JDBCConnection.forMySQLConnection();
			PreparedStatement preparedStatment=connection.prepareStatement(insert);
			preparedStatment.setString(1,product.getProduct_Name());
			preparedStatment.setString(2,product.getProduct_Brand());
			preparedStatment.setDouble(3,product.getProduct_Price());
			preparedStatment.setDate(4, product.getProduct_M_F_Date());// yyyy-mm-dd.
			preparedStatment.setDate(5,product.getProduct_Exp_Date());
			preparedStatment.setInt(6,product.getProduct_Quantity());
			preparedStatment.setString(7,product.getProduct_Category());
			preparedStatment.setDouble(8,product.getProduct_Discount());
			int res=preparedStatment.executeUpdate();
			if(res>0) {
				return true;
			}else {
				return false;
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}
	public ArrayList<Product_Details>  getAllProductDeatils()
	{
		ArrayList <Product_Details> details=new ArrayList<Product_Details>();
		try {
			Connection connection=JDBCConnection.forMySQLConnection();
			PreparedStatement preparedStatment=connection.prepareStatement(select);
			ResultSet resultSet=preparedStatment.executeQuery();
			if(resultSet.isBeforeFirst())
			{
				while(resultSet.next())
				{
					Product_Details productDetails=new Product_Details();
					productDetails.setProduct_Id(resultSet.getInt("Product_Id"));
					productDetails.setProduct_Name(resultSet.getString("Product_Name"));
					productDetails.setProduct_Brand(resultSet.getString("Product_Brand"));
					productDetails.setProduct_Category(resultSet.getString("Product_Category"));
					productDetails.setProduct_Discount(resultSet.getDouble("Product_Discount"));
					productDetails.setProduct_M_F_Date(resultSet.getDate("Product_M_F_Date"));
					productDetails.setProduct_Exp_Date(resultSet.getDate("Product_Exp_Date"));
					productDetails.setProduct_Price(resultSet.getDouble("Product_price"));
					productDetails.setProduct_Quantity(resultSet.getInt("Product_Quantity"));
					details.add(productDetails);
				}
				return details;
			}
			else
			{
				return null;
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}

	}
}
