package com.mkjcstock.service.usermgmt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.mkjcstock.bean.authentication.authtable.AuthTable;
import com.mkjcstock.bean.usrmgmt.LoginBean;
import com.mkjcstock.dao.authentication.authtable.AuthTableDao;
import com.mkjcstock.dao.checkingconnection.LoginDao;
import com.mkjcstock.dao.connection.DBConnection;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class UserMgmt {
	LoginDao ld;
	AuthTableDao atd;
public UserMgmt(){
	atd=new AuthTableDao();
	ld=new LoginDao();
	
}
final static Logger log = LogManager.getLogger(LoginDao.class);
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
	
	
	
	public String getDepartmentCode(String userId) {
	    System.out.println("userid is "+userId);
	    log.info("User id is "+userId );
		 String depcode="";
	    
	    String sql = "SELECT d.depcode as depcode " +
                "FROM stockuserprofiles s " +
                "JOIN assigndepartment a ON s.userid = a.userid " +
                "JOIN departmenttype d ON a.depid = d.depid " +
                "WHERE s.userid = ?";
	    
	    try (Connection c = new DBConnection().getconnection()) {
	        try (PreparedStatement s = c.prepareStatement(sql)) {
	            s.setString(1, userId);

	            try (ResultSet rs = s.executeQuery()) {
	                if (rs.next()) {
	                    depcode = rs.getString("depcode");
	                    
	                    System.out.println("Depcode is is "+depcode);
	                    log.info("depcode is  "+depcode );
	                } else {
	                	log.info("FAILURE: Department '" + depcode + "' does not exist.");
	                	System.out.println("Depcode is else "+depcode);
	                }
	            }
	        }
	    } catch (SQLException e) {
	        log.error("Database error: " + e.getMessage(), e);
	    }
	    return depcode;
	}

	
}
