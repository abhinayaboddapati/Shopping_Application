package com.shopping.main;
import java.util.Scanner;
import com.shopping.dao.AdminService;
import com.shopping.dao.CustomerDao;
import com.shopping.service.CustomerService;
public class Main 
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		String str="*********Welcome to a14_projecct***************";
			for(int i=0;i<=str.length()-1;i++ )
			{
				try {
					Thread.sleep(100);
				System.out.print(str.charAt(i));
					
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			userInput();
			while (true) {
				System.out.println();
				System.out.println("Do you want to continue 😎😎😎🫵🫵🫵 Enter \n1:yes \n2:no");
				String choice=sc.nextLine();
				if (choice.equalsIgnoreCase("yes")) 
				{
					userInput();
				}
				else
				{
					String st="thank you for visiting🙌🙌🙌🙌🙌";
					for(int i=0;i<=st.length()-1;i++)
					{
						try {
							Thread.sleep(100);
							System.out.print(st.charAt(i));
						} catch (InterruptedException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						
					}
					break;
				}
			}
		}
		
		public static void userInput()
		{
			System.out.println();
			System.out.println("enter  \n 1.for addmin login \n 2.for customer Registration \n 3.for customer login");
			Scanner sc=new Scanner(System.in);
			int n=sc.nextInt();			
			switch(n)		
			{
				case 1:
					System.out.println("Admin login");
					AdminService admin=new AdminService ();
					admin.adminLogin();
					break;
				case 2:
					System.out.println("Customer Registration");
					CustomerService cs=new CustomerService();
					cs.customerRegistration();
					break;
				case 3:
				System.out.println("Customer Login");
				CustomerService customer=new CustomerService();
				customer.customerLogin();
				break;
				default:
					System.out.println("invalid request");
			}
			
		}

	}