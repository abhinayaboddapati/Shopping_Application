package com.shopping.service;

import java.time.LocalDate;
import java.util.Scanner;

import com.shopping.dao.Payment_Dao;
import com.shopping.dto.Customer_Details;
import com.shopping.dto.Payment_Details;
import com.shopping.dto.Product_Details;

public class PaymentService
{
	Payment_Details paymentDetails=new Payment_Details();
	CustomerService service=new CustomerService();
	Customer_Details customerDetails=new Customer_Details();
	Payment_Dao payment=new Payment_Dao();
	
			    Scanner sc = new Scanner(System.in);

			    // Now accepts customer and product details for complete context
			    public boolean paymentProcessDetails(Customer_Details customerDetails, Product_Details productDetails, double amount, int quantity) {
			        Payment_Details paymentDetails = new Payment_Details();
			       

			        paymentDetails.setCustomer_Id(customerDetails.getCustomer_Id());
			        paymentDetails.setProduct_Id(productDetails.getProduct_Id());
			        paymentDetails.setPaymnet_Date(LocalDate.now());

			        System.out.println("Enter \n 1.For UPI \n 2.Cash on Delivery \n 3.Debit Card \n 4.Net Banking \n 5.EMI");

			        switch (sc.nextInt()) {
			            case 1:
			                paymentDetails.setPaymnet_Type("UPI");
			                paymentDetails.setPaymnet_Status("Payment success");
			                break;
			            case 2:
			                paymentDetails.setPaymnet_Type("Cash on Delivery");
			                paymentDetails.setPaymnet_Status("Under Processing");
			                break;
			            case 3:
			                paymentDetails.setPaymnet_Type("Debit Card");
			                paymentDetails.setPaymnet_Status("Payment success");
			                break;
			            case 4:
			                paymentDetails.setPaymnet_Type("Net Banking");
			                paymentDetails.setPaymnet_Status("Payment success");
			                break;
			            case 5:
			                paymentDetails.setPaymnet_Type("EMI");
			                paymentDetails.setPaymnet_Status("Under Processing");
			                break;
			            default:
			                System.out.println("Invalid option");
			                return false;
			        }

			        System.out.println("Enter the amount");
			        double pamount = sc.nextDouble();

			        if (pamount == amount) {
			            paymentDetails.setAmount(pamount);
			            if (payment.insertPaymentDetails(paymentDetails)) {
			                System.out.println("Payment recorded successfully.");
			                return true;
			            } else {
			                System.out.println("Failed to record payment.");
			                return false;
			            }
			        } else {
			            System.out.println("Invalid amount. Payment failed.");
			            return false;
			        }
			    }
			
		}
		
	

