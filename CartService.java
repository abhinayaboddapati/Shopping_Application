package com.shopping.service;

import java.util.List;

import com.shopping.dao.CartDao;
import com.shopping.dto.Cart_Details;

public class CartService
{
	CartDao  cartDao=new CartDao();
	public void addCartDetails(Cart_Details cartDetails)
	{
		if(cartDao.insertCartDetails(cartDetails))
		{
			System.out.println("product added to the cart");
		}
		else
		{
			System.out.println(" Server ESrror 505");
		}
		


	}
	public List<Cart_Details> allCartDetails()
	{
		List<Cart_Details> allCartDetails=cartDao.selectAllCartDetails();
		return allCartDetails;
	}

}
