package com.mkjcstock.dao.checkingconnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.usrmgmt.LoginBean;
import com.mkjcstock.dao.connection.DBConnection;

public class LoginDao {

	final static Logger log = LogManager.getLogger(LoginDao.class);

	public LoginBean logcheck_old(String username, String password, String type) {

		username = username.trim();
		password = password.trim();
		type = type.trim();

		LoginBean bbean = null;

		String sql = "SELECT userid, username, password, type, role FROM user WHERE username=?";

		try (Connection c = new DBConnection().getconnection()) {
			try (PreparedStatement s = c.prepareStatement(sql)) {
				s.setString(1, username);

				try (ResultSet rs = s.executeQuery()) {
					if (rs.next()) {
						String dbPass = rs.getString("password");
						String dbType = rs.getString("type");

						if (dbPass.equals(password) && dbType.equals(type)) {
							bbean = new LoginBean();
							bbean.setUsername(rs.getString("username"));
							bbean.setRole(rs.getString("role"));
							bbean.setType(rs.getString("type"));
							log.info("SUCCESS: Password and Type matched perfectly.");
						} else {
							log.info("FAILURE: Password or Type did not match Java inputs.");
						}
					} else {
						log.info("FAILURE: Username '" + username + "' does not exist in the database at all.");
					}
				}
			}
		} catch (SQLException e) {
			log.error("Database error: " + e.getMessage(), e);
		}
		return bbean;
	}

public LoginBean logcheck(String username, String password, String type) {
		    
		    username = username.trim();
		    password = password.trim();
		    type = type.trim();
		    
		    LoginBean bbean = null;
		    
 
		   /* String sql = "SELECT userid, username, password, type, role FROM user WHERE username=?";*/
		    
		    String sql =" SELECT s.username,s.userid, s.staffname,s.type,d.depcode, d.departmentname,s.password FROM stockuserprofiles s"+
		    		" INNER JOIN assigndepartment a ON s.userid = a.userid INNER JOIN "
		    		+ "departmenttype d ON a.depid = d.depid where s.username=?";
		    
		    try (Connection c = new DBConnection().getconnection()) {
		        try (PreparedStatement s = c.prepareStatement(sql)) {
		            s.setString(1, username);

		            try (ResultSet rs = s.executeQuery()) {
		                if (rs.next()) {
		                    String dbPass = rs.getString("s.password");
		                    String dbType = rs.getString("d.depcode");
		                    String dbRole = rs.getString("s.type");
		                    	                    
		                    if (dbPass.equals(password) && dbRole.equals(type)) {
		                        bbean = new LoginBean();
		                        bbean.setUsername(rs.getString("s.username"));
		                        bbean.setType(rs.getString("d.depcode"));
		                        bbean.setUserid(rs.getString("s.userid"));
		                        log.info("SUCCESS: Password and Type matched perfectly.");
		                        System.out.println("type is "+bbean.getType());
		                    } else {
		                    	log.info("FAILURE: Password or Type did not match Java inputs.");
		                    }
		                } else {
		                	log.info("FAILURE: Username '" + username + "' does not exist in the database at all.");
		                }
		            }
		        }
		    } catch (SQLException e) {
		        log.error("Database error: " + e.getMessage(), e);
		    }
		    return bbean;
		}

}
