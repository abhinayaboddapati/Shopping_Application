package com.shopping.dto;

public class Admin 
{
	private int Admin_Id;
	private String Admin_Emailid;
	private int Admin_Password;
	private String Admin_Role;
	public Admin() {}
	public Admin(int admin_Id, String admin_Emailid, int admin_Password, String admin_Role) {
		super();
		Admin_Id = admin_Id;
		Admin_Emailid = admin_Emailid;
		Admin_Password = admin_Password;
		Admin_Role = admin_Role;
	}
	public int getAdmin_Id() {
		return Admin_Id;
	}
	public void setAdmin_Id(int admin_Id) {
		Admin_Id = admin_Id;
	}
	public String getAdmin_Emailid() {
		return Admin_Emailid;
	}
	public void setAdmin_Emailid(String admin_Emailid) {
		Admin_Emailid = admin_Emailid;
	}
	public int getAdmin_Password() {
		return Admin_Password;
	}
	public void setAdmin_Password(int admin_Password) {
		Admin_Password = admin_Password;
	}
	public String getAdmin_Role() {
		return Admin_Role;
	}
	public void setAdmin_Role(String admin_Role) {
		Admin_Role = admin_Role;
	}
	public String toString()
	{
		return "getAdmin_Id()+ getAdmin_Emailid()+\n getAdmin_Password()+\n getAdmin_Role()";
	}

}
