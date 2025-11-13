package com.shopping.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.shoping.util.JDBCConnection;
import com.shopping.dto.Cart_Details;
public class CartDao 
{
	public static String insert="insert into cart_details(Product_Id, Customer_Id, Product_Quantity) values(?,?,?)";
	public static String select="select * from cart_details";
	public boolean insertCartDetails(Cart_Details cartdetails)
	{
		try {
			Connection connection=JDBCConnection.forMySQLConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(insert);
			preparedStatement.setInt(1, cartdetails.getCustomer_Id());
			preparedStatement.setInt(2, cartdetails.getProduct_Id());
			preparedStatement.setInt(3, cartdetails.getProduct_Quantity());
			int result=preparedStatement.executeUpdate();
			if(result!=0)
			{
				return true;
			}
			else
			{
				return false;
			}
			
			
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}
	public List<Cart_Details> selectAllCartDetails()
	{
		try {
			Connection connection=JDBCConnection.forMySQLConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(select);
			ResultSet resultSet=preparedStatement.executeQuery();
			List<Cart_Details> list=new ArrayList<Cart_Details>();
			if(resultSet.isBeforeFirst())
			{
				while(resultSet.next())
				{
					Cart_Details cartDetails=new Cart_Details();
					cartDetails.setCart_Id(resultSet.getInt("Cart_id"));
					cartDetails.setCustomer_Id(resultSet.getInt("Customer_id"));
					cartDetails.setProduct_Id(resultSet.getInt("Product_id"));
					cartDetails.setProduct_Quantity(resultSet.getInt("Product_Quantity"));
					list.add(cartDetails);
				}
				return list;
			}
			else
			{
				return null;
			}
			} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
	
			}
			return null;
}

}
