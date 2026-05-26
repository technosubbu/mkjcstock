package com.mkjcstock.service.usermgmt;

import com.mkjcstock.bean.authentication.authtable.AuthTable;
import com.mkjcstock.bean.usrmgmt.LoginBean;
import com.mkjcstock.dao.authentication.authtable.AuthTableDao;
import com.mkjcstock.dao.checkingconnection.LoginDao;



public class UserMgmt {
	LoginDao ld;
	AuthTableDao atd;
public UserMgmt(){
	atd=new AuthTableDao();
	ld=new LoginDao();
	
}
	
public AuthTable getAuthList()
{
	AuthTable sb=new AuthTable();
	
	AuthTableDao sd= new AuthTableDao();
	
	return sb=sd.getLastAuthId(sb);
	}	



public AuthTable createNewAuthentication(AuthTable bb)
	{
		AuthTable bbean=null;
		
		if(!isDateAvailable(bb.getDatevalue()))
		{
			
			bbean=atd.create(bb);
		String datevalue=bbean.getDatevalue();
		bbean.setDatevalue(datevalue);
			
		}
	return bbean;
	}
	public boolean isDateAvailable(String datevalue)
	{
		
		AuthTable b = null;
		try {
			b = atd.getDateDB(datevalue);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		if(b!=null)
		{
			return true;	
		}
		else
		{
			return false;
		}
		}
	
	
	
	public LoginBean getUserDetail(LoginBean lb) {
	    LoginBean getBean = new LoginBean();    
	    
	    
	    String uname = lb.getUsername() != null ? lb.getUsername().trim() : "";
	    String password = lb.getPassword() != null ? lb.getPassword().trim() : "";
	    String type = lb.getType() != null ? lb.getType().trim() : "";
	    
	   
	    
	    getBean = ld.logcheck(uname, password, type);
	    return getBean;
	}

	
}
