package com.shopping.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.shoping.util.JDBCConnection;
import com.shopping.dto.Order_Details;



	public class OrderDao
	{
		private static final String insert="insert into order_details(Customer_id, Product_id, Product_Quantity, Order_Address, Order_Date) values (?,?,?,?,?)";
		private static final String select="select * from order_details";
		public boolean insertOrderDetails(Order_Details orderDetails)
		{
			try {
				Connection connection=JDBCConnection.forMySQLConnection();
				PreparedStatement preparedStatement=connection.prepareStatement(insert);
				preparedStatement.setInt(1,orderDetails.getCustomer_Id());
				preparedStatement.setInt(2, orderDetails.getProduct_Id());
				preparedStatement.setInt(3, orderDetails.getProduct_Quantity());
				preparedStatement.setString(4, orderDetails.getOrder_Address());
				preparedStatement.setDate(5, Date.valueOf(orderDetails.getOrder_Date()));
				int res=preparedStatement.executeUpdate();
				if(res!=0)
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
		public List<Order_Details> selectAllOrderDetails()
		{
			try {
				Connection connection=JDBCConnection.forMySQLConnection();
				PreparedStatement preparedStatement=connection.prepareStatement(select);
				ResultSet resultSet=preparedStatement.executeQuery();
				List<Order_Details> list=new ArrayList<Order_Details>();
				if(resultSet.isBeforeFirst())
				{
				while(resultSet.next())
				{
					Order_Details orderDetails=new Order_Details();
					orderDetails.setCustomer_Id(resultSet.getInt("Customer_id"));
					orderDetails.setOrder_Address(resultSet.getString("Order_Address"));
					orderDetails.setOrder_Date(resultSet.getDate("Order_Date").toLocalDate());
					orderDetails.setProduct_Id(resultSet.getInt("Product_id"));
					orderDetails.setProduct_Quantity(resultSet.getInt("Product_Quantity"));
					list.add(orderDetails);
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
				return null;
			}
		}

	}


