package com.shopping.service;
import java.security.Provider.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Stream;
import com.shopping.dao.CustomerDao;
import com.shopping.dao.ProductDao;
import com.shopping.dto.Cart_Details;
import com.shopping.dto.Customer_Details;
import com.shopping.dto.Order_Details;
import com.shopping.dto.Payment_Details;
import com.shopping.dto.Product_Details;

import exceptions.CustomerInvalidException;
public class CustomerService 
{
	Scanner sc=new Scanner(System.in);
	CustomerDao dao=new CustomerDao();
	List<Customer_Details>listofCustomers =dao.selectAllCustomers();
	Customer_Details customerdetails=new Customer_Details();
	ProductService productService=new ProductService();
	CartService cartService=new CartService();
	Cart_Details cartDetails=new Cart_Details();
	Product_Details productDetails=new Product_Details();
	Order_Details orderdetails=new Order_Details();
	OrderService orderService=new OrderService();
	public void customerRegistration()
	{
		System.out.println("enter the customerName");
		String cname=sc.next();
		System.out.println("enter customer emailid");
		
		while(true)
		{
		  String cemailid=sc.next();
		  long emailid= listofCustomers.stream().filter((customer)->customer.getCustomer_Mailid().equals(cemailid)).count();
		 try
		{
			if(!(cemailid.contains("@gmail.com")))
			{
				throw new CustomerInvalidException("invalid mailid");
				
				
			}
		
			if(emailid >0)
			{
				throw new CustomerInvalidException("email already existed");
			}
			else
			{
				customerdetails.setCustomer_Mailid(cemailid);
				break;
			}
		}
		
		catch(CustomerInvalidException e)
		{
			
			System.out.println(e.getExceptionmsg());
			System.out.println("reenter");	
		}
		
		}
		System.out.println("enter customer mobileNumber");
		long cmobileNumber=sc.nextLong();
		long mobile= listofCustomers.stream().filter((customer)->customer.getCustomer_Mailid().equals(cmobileNumber)).count();
		if(cmobileNumber>=6000000000l && cmobileNumber<=9999999999l)
		{
			
		}
		else
		{
			throw  new  CustomerInvalidException();
		}
		System.out.println("enter the customer address");
		String address=sc.next();
		System.out.println("enter the gender");
		String gender=sc.next();
		System.out.println("enter the password");
		String cpassword=sc.next();
		long password= listofCustomers.stream().filter((customer)->customer.getCustomer_Mailid().equals(cpassword)).count();
//		Customer_Details customerdetails=new Customer_Details();
		customerdetails.setCustomer_Name(cname);
		customerdetails.setCustomer_Mobile_Number(cmobileNumber);
		customerdetails.setCustomer_Address(address);
		customerdetails.setCustomer_Gender(gender);
		customerdetails.setCustomer_Password(cpassword);
		CustomerDao customer =new CustomerDao();
		boolean res=customer.insertCustomerDetails(customerdetails);
		if(res)
		{
			System.out.println("sucessfull");
		}
		else
		{
			System.out.println("not sucessful ");
		}
		
	}
	public void customerLogin()
	{
		System.out.println("enter the emaild or number");
		String EmailormobileNumber=sc.next();
		System.out.println("enter the a valid password");
		String password=sc.next();
		if( customerdetails!=null)
			{
					System.out.println("login sucessfull");

//					if(customerdetails.getCustomer_Gender().equalsIgnoreCase("female"))
//					{
//					System.out.println("hello miss:"+customerdetails.getCustomer_Name());
//					}
//					else
//					{
//						System.out.println("hello miss:"+customerdetails.getCustomer_Name());
//					}
				customerOperations();
				
				Extract();
			}
				
			else
			{
				System.out.println("invalid email or password");
			}
	}
	
		public void customerOperations()
		{
			System.out.println(" enter :\n 1: for all products \n 2:: for cart details\n  3:: for order details");
			System.out.println("enter the choice");
		 int choice=sc.nextInt();
		
			switch (choice)
			{
			case 1:
			{
				System.out.println("all product details");
				List<Product_Details> allProductDetails=productService.allProductDetails();
				for(Product_Details productDeatils:allProductDetails)
				{
					System.out.println("S.No:"+productDeatils.getProduct_Id());
					System.out.println("product Name:"+productDeatils.getProduct_Name());
					System.out.println("product brand:"+productDeatils.getProduct_Brand());
					System.out.println("product price:"+productDeatils.getProduct_Price());
					System.out.println("product category:"+productDeatils.getProduct_Category());
					System.out.println("product MF_Date:"+productDeatils.getProduct_M_F_Date());
					System.out.println("product exp_date:"+productDeatils.getProduct_Exp_Date());
					System.out.println("product Discount:"+productDeatils.getProduct_Discount());
					System.out.println("****-----*****-----*******-----******");
					
					
				}
				
			}
			break;
			case 2:
			{
				System.out.println("All Cart Details");
	            List<Cart_Details> allCartDetails = cartService.allCartDetails();
	            if (allCartDetails != null && !allCartDetails.isEmpty()) {
	                for (Cart_Details cart : allCartDetails) {
	                    System.out.println("Cart ID: " + cart.getCart_Id());
	                    System.out.println("Customer ID: " + cart.getCustomer_Id());
	                    System.out.println("Product ID: " + cart.getProduct_Id());
	                    System.out.println("Product Quantity: " + cart.getProduct_Quantity());
	                    System.out.println("--------------------------------");
	                }
	            } else {
	                System.out.println("No items in the cart.");
	            }
				
}
			break;
			case 3:
			{
				System.out.println("All Order Details");
	        	 List<Order_Details> allOrderDetails =orderService.allOrderDetails();
	             if (allOrderDetails != null && !allOrderDetails.isEmpty()) {
	                 for (Order_Details order : allOrderDetails) {
	                     System.out.println("Order ID: " +order.getOrder_Id() );
	                     System.out.println("Customer ID: " + order.getCustomer_Id());
	                     System.out.println("Product ID: " + order.getProduct_Id());
	                     System.out.println("Product Quantity: " + order.getProduct_Quantity());
	                     System.out.println("Order Address : "+ order.getOrder_Address());
	                     System.out.println("Order Date : "+ order.getOrder_Date());
	                     System.out.println("--------------------------------");
	                 }
	             } else {
	                 System.out.println("No items in the cart.");
	             }
				

			}
				break;

			default:
			{
				System.out.println("Invalid Choice");
				break;
			}

			}
			
			
			
		}
	
		public void Extract()
		{
			System.out.println("Select s.no to add to cart or😎😎 buy 😎😎😎🫵🫵🫵");
			 int id=sc.nextInt();
			 List<Product_Details> allProductDetails=productService.allProductDetails();
			 for(Product_Details productDeatils:allProductDetails)
			 {
				 if(productDeatils.getProduct_Id()==id)
				 {
					    System.out.println("S.No:"+productDeatils.getProduct_Id());
						System.out.println("product Name:"+productDeatils.getProduct_Name());
						System.out.println("product brand:"+productDeatils.getProduct_Brand());
						System.out.println("product price:"+productDeatils.getProduct_Price());
						System.out.println("product category:"+productDeatils.getProduct_Category());
						System.out.println("product MF_Date:"+productDeatils.getProduct_M_F_Date());
						System.out.println("product exp_date:"+productDeatils.getProduct_Exp_Date());
						System.out.println("product Discount:"+productDeatils.getProduct_Discount());
						System.out.println("****-----*****-----*******-----******------*************");
				 }
				
			 }
			 System.out.println("enter \n 1.to add to cart \n 2.to buy");
			 int choice=sc.nextInt();
			switch(choice)
			{
			case 1:
			{
				System.out.println("add cart details");
				System.out.println("enter the qunatity");
				int quantity=sc.nextInt();
				Cart_Details cartDetails=new Cart_Details();
				cartDetails.setCustomer_Id(customerdetails.getCustomer_Id());
				cartDetails.setProduct_Id(productDetails.getProduct_Id());
				cartDetails.setProduct_Quantity(productDetails.getProduct_Quantity());
				cartDetails.setProduct_Quantity(quantity);
				cartService.addCartDetails(cartDetails);
				
				
						
			}
			break;
		
			case 2:
			{
					System.out.println("to buy");
				
					buy(id);
					
					
			}
			break;
			default:
			{
				System.out.println("invalid");
			}
			}
		}
		public void buy(int id)
		{
			System.out.println("enter the quantity");
			int quantity=sc.nextInt();
		
			 List<Product_Details> allProductDetails=productService.allProductDetails();
			 
			 for(Product_Details productDetails:allProductDetails)
			 {
				 if(productDetails.getProduct_Id()==id)
				 {
					    System.out.println("S.No:"+productDetails.getProduct_Id());
						System.out.println("product Name:"+productDetails.getProduct_Name());
						System.out.println("product brand:"+productDetails.getProduct_Brand());
						System.out.println("product price:"+productDetails.getProduct_Price());
						System.out.println("product category:"+productDetails.getProduct_Category());
						System.out.println("product MF_Date:"+productDetails.getProduct_M_F_Date());
						System.out.println("product exp_date:"+productDetails.getProduct_Exp_Date());
						System.out.println("product Discount:"+productDetails.getProduct_Discount());
						double discount=(productDetails.getProduct_Price()* (productDetails.getProduct_Discount()/100))*quantity;
						double total=quantity*productDetails.getProduct_Price();
						double totalAmount=total-discount;
						System.out.println("Total Price: "+total);
						System.out.println("product Discount:"+discount);
						System.out.println("total amount to pay:"+totalAmount);
						System.out.println("after discount the total price is"+discount);
						System.out.println("****-----*****-----*******-----******------*************");
						 PaymentService paymentService = new PaymentService();
						 boolean paymentSuccess = paymentService.paymentProcessDetails(customerdetails, productDetails, totalAmount, quantity);
						 System.out.println("****-----*****-----*******-----******------*************");
						if (paymentSuccess) {
						        OrderService orderService = new OrderService();
						        orderService.orderDetails(customerdetails, customerdetails.getCustomer_Address(), productDetails.getProduct_Id(), quantity);
						        System.out.println("payment added sucessfully");
						    } else {
						        System.out.println("Order not placed due to payment failure.");
						    }
						    break;

						
						
						
						
						
				 }
				
			 }
			
			
			
		}
		
		
	}