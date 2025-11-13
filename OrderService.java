package com.shopping.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import com.shopping.dao.OrderDao;
import com.shopping.dto.Customer_Details;
import com.shopping.dto.Order_Details;



public class OrderService
{
	Scanner sc = new Scanner(System.in);
	OrderDao orderDAO=new OrderDao();
	
	

		
		Customer_Details customerDetails=new Customer_Details();
		public void orderDetails(Customer_Details customerdetails,String address,int pid,int pQuantity)
		{
			Order_Details orderDetails=new Order_Details();
			
			
			orderDetails.setCustomer_Id(customerdetails.getCustomer_Id());

			orderDetails.setProduct_Id(pid);
			orderDetails.setOrder_Date(LocalDate.now());
			orderDetails.setProduct_Quantity(pQuantity);
			
			String Address = customerdetails.getCustomer_Address();
			System.out.println("Select Address to deliver the Product \n 1."+Address +"\n 2.Change Address");
			
			 switch (sc.nextInt()) {
		        case 1:
		        	 orderDetails.setOrder_Address(address);
		            break;
		        case 2:
		            System.out.println("Enter new Address");
		            String newAddress = sc.next();
		            orderDetails.setOrder_Address(newAddress);
		            break;
		        default:
		            System.out.println("Invalid choice, using current address by default.");
		            orderDetails.setOrder_Address(customerDetails.getCustomer_Address());
		            break;
		    }
			 
			 if (orderDetails.getOrder_Address() == null || orderDetails.getOrder_Address().isEmpty()) {
			        System.out.println("Order address is missing. Cannot place order.");
			        return;
			    }

		    if(orderDAO.insertOrderDetails(orderDetails)) {
		        System.out.println("Order placed successfully");
		    }
			else
			{
				System.out.println("Invalid");
			}
			
		}
		public List<Order_Details> allOrderDetails()
		{
			List<Order_Details> allOrderDetails=orderDAO.selectAllOrderDetails();
			return allOrderDetails;
		}


		

	}

	
