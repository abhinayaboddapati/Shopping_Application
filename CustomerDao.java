package com.shopping.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.shoping.util.JDBCConnection;
import com.shopping.dto.Customer_Details;
public class CustomerDao
{
	private static  String insert ="insert into customer_details(Customer_Name, Customer_Mailid, Customer_Mobile_Number, Customer_Address, Customer_Gender,Customer_Password) values (?,?,?,?,?,?)";
	private static  String set="select * from customer_details";
	private static String Customer_Login="select *from Customer_Details where (Customer_Mailid=? or Customer_Mobile_Number=?) and Customer_Password =?";
	 public String Admin_Login="select *from Customer_Details where Customer_Mailid=? and Customer_Password =?";
	public boolean insertCustomerDetails(Customer_Details customer)
	{
		try
		{
			Connection connection=JDBCConnection.forMySQLConnection();
			PreparedStatement preparedStatment=connection.prepareStatement(insert);
			preparedStatment.setString(1,customer.getCustomer_Name());
			preparedStatment.setString(2,customer.getCustomer_Mailid());
			preparedStatment.setLong(3,customer.getCustomer_Mobile_Number());
			preparedStatment.setString(4, customer.getCustomer_Address());
			preparedStatment.setString(5,customer.getCustomer_Gender());
			preparedStatment.setString(6,customer.getCustomer_Password());
			int result=preparedStatment.executeUpdate();
			if(result!=0)
			{
				return true;
			}
			else
			{
				return false;
			}
			
		}
		catch(ClassNotFoundException | SQLException e)
		{
			e.printStackTrace();
		}
		return false;
	}
	public List<Customer_Details> selectAllCustomers()
	{
		
			try {
				Connection connection=JDBCConnection.forMySQLConnection();
				PreparedStatement statement=connection.prepareStatement(set);
				ResultSet resultSet=statement.executeQuery();
				List <Customer_Details> listofCustomers=new ArrayList<Customer_Details>();
				while(resultSet.next())
				{
					Customer_Details details=new Customer_Details();
					details.setCustomer_Mailid(resultSet.getString("Customer_Mailid"));
					details.setCustomer_Mailid(resultSet.getString("Customer_Mobile_Number"));
					details.setCustomer_Mailid(resultSet.getString("Customer_Password"));
					listofCustomers.add(details);
					
				}
				return listofCustomers;
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return null;
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return null;
			}
	}
	public boolean selectCustomerDetailsByUsingEmailidorMobileNumberAndPassword(String EmailormobileNumber,String password)
	{
		
			try {
				Connection connection=JDBCConnection.forMySQLConnection();
				PreparedStatement preparedStatement=connection.prepareStatement(Customer_Login);
				preparedStatement.setString(1,EmailormobileNumber );
     			preparedStatement.setString(2,EmailormobileNumber );
				preparedStatement.setString(3,password );
				ResultSet resultSet=preparedStatement.executeQuery();
				if(resultSet.next())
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

		public boolean  selectAdminDetailsByUsingEmailidorMobileNumberAndPassword(String Email,String password)
		{
			
				try {
					Connection connection=JDBCConnection.forMySQLConnection();
					PreparedStatement preparedStatement=connection.prepareStatement(Admin_Login);
					preparedStatement.setString(1,Email );
					preparedStatement.setString(2,password );
					ResultSet resultSet=preparedStatement.executeQuery();
					if(resultSet.next())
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
