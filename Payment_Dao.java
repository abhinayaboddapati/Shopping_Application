package com.shopping.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.shoping.util.JDBCConnection;
import com.shopping.dto.Payment_Details;
import com.shopping.dto.Product_Details;

public class Payment_Dao 
{
	public String insert=" insert into paymnet_details(Customer_Id, Product_Id, Paymnet_Type, Paymnet_Status, Amount, paymnet_Date)values(?,?,?,?,?,?)";

	public boolean insertPaymentDetails(Payment_Details paymentDetails)
	{
		try {
			Connection connection=JDBCConnection.forMySQLConnection();
			PreparedStatement preparedStatment=connection.prepareStatement(insert);
			preparedStatment.setInt(1,paymentDetails.getCustomer_Id());
			preparedStatment.setInt(2,paymentDetails.getProduct_Id());
			preparedStatment.setString(3,paymentDetails.getPaymnet_Type());
			preparedStatment.setString(4,paymentDetails.getPaymnet_Status());
			preparedStatment.setDouble(5, paymentDetails.getAmount());
			preparedStatment.setDate(6, Date.valueOf(paymentDetails.getPaymnet_Date()));
			int result=preparedStatment.executeUpdate();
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
			
			

}
