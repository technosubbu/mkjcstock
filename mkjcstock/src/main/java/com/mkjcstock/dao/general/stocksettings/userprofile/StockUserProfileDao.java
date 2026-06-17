package com.mkjcstock.dao.general.stocksettings.userprofile;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.userprofilesettings.StockUserProfileBean;
import com.mkjcstock.controller.cryptTool.CryptUtil;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.exception.DatabaseConnectionException;

public class StockUserProfileDao {
	
	final static Logger log = LogManager.getLogger(StockUserProfileDao.class);

	
	
	public StockUserProfileBean createNewUserSignup(StockUserProfileBean bb) 
	{
	Connection c = null;
    PreparedStatement ps = null;
    StockUserProfileBean createdBean = new StockUserProfileBean();

    try {
        c = new DBConnection().getconnection(); // Get connection
   
        String sql = "insert into stockuserprofiles(staffname,emailid,"
        		+ "username,password,type) values(?,?,?,?,?)";
        ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); 

        ps.setString(1, bb.getStaffname());
        ps.setString(2, bb.getEmailid());
        ps.setString(3, bb.getUsername());
        ps.setString(4, bb.getPassword());
        ps.setString(5, bb.getUsertype());
        int affectedRows = ps.executeUpdate();

        if (affectedRows == 0) {
            
            log.error("Creating Stock profile failed, no rows affected ");
        }
        
        try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
            if (generatedKeys.next()) {
                createdBean.setUserid(String.valueOf(generatedKeys.getInt(1))); 
            } else {
        
            	log.error("Creating User profile failed, no ID obtained.");
            }
        }
        createdBean.setStaffname(bb.getStaffname()); 

    } catch (SQLException e) {
    	
        
    	log.error("SQL Exception is "+e);
    	
    } finally {
        
        try {
            if (ps != null) {
                ps.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing PreparedStatement: " + e.getMessage());
        }
        if (c != null) {
		    
		    new DBConnection().closeConnection(c);
		  }
    }
    return createdBean;
}
	
		public StockUserProfileBean create(StockUserProfileBean bb) 
			{
			Connection c = null;
	        PreparedStatement ps = null;
	        StockUserProfileBean createdBean = new StockUserProfileBean();

	        try {
	            c = new DBConnection().getconnection(); // Get connection
           
	            String sql = "insert into stockuserprofiles(staffname,photo,emailid,"
	            		+ "username,password,description,status,type) values(?,?,?,?,?,?,?,?)";
	            ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); 

	            ps.setString(1, bb.getStaffname());
	            ps.setString(2, bb.getPhoto());
	            ps.setString(3, bb.getEmailid());
	            ps.setString(4, bb.getUsername());
	            ps.setString(5, bb.getPassword());
	            ps.setString(6, bb.getDescription());
	            ps.setString(7, bb.getStatus());
	            ps.setString(8, bb.getUsertype());
	            int affectedRows = ps.executeUpdate();

	            if (affectedRows == 0) {
	                
	                log.error("Creating Stock profile failed, no rows affected ");
	            }
	            
	            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
	                if (generatedKeys.next()) {
	                    createdBean.setUserid(String.valueOf(generatedKeys.getInt(1))); 
	                } else {
                
	                	log.error("Creating User profile failed, no ID obtained.");
	                }
	            }
	            createdBean.setStaffname(bb.getStaffname()); 

	        } catch (SQLException e) {
	        	
	            
	        	log.error("SQL Exception is "+e);
	        	
	        } finally {
	            
	            try {
	                if (ps != null) {
	                    ps.close();
	                }
	            } catch (SQLException e) {
	                System.err.println("Error closing PreparedStatement: " + e.getMessage());
	            }
	            if (c != null) {
				    
				    new DBConnection().closeConnection(c);
				  }
	        }
	        return createdBean;
	    }

		public StockUserProfileBean get(String username)  { 
			StockUserProfileBean bbean = null; 
       
	        try (Connection c = new DBConnection().getconnection(); 
	             PreparedStatement ps = c.prepareStatement("select username,emailid,password from stockuserprofiles "
	             		+ "where username=?")) {
	            ps.setString(1, username); 
	           // ps.setString(2, emailid);
	            //ps.setString(3, password);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) { 
	                    bbean = new StockUserProfileBean();
	                    
	                    bbean.setUsername(rs.getString("username"));
	                    }
	                }

	        } catch (SQLException e) {
	            log.error("Database error during Username retrieval for '" + username + "': "+e);
	        }
	        return bbean; 
	    }
		
		public List<StockUserProfileBean> getAllStockUserNamelist(StockUserProfileBean bb) {
	        List<StockUserProfileBean> baseClasses = new ArrayList<>();
	        StringBuilder sqlBuilder = new StringBuilder("select staffname,userid,photo,emailid,"
	        		+ "username,password,type,"
	        		+ "description,status from stockuserprofiles");
	        List<String> conditions = new ArrayList<>();
	        List<Object> parameters = new ArrayList<>();

	        if (bb != null) {
	            if (bb.getUserid() != null && !bb.getUserid().isEmpty()) {
	                conditions.add("userid = ?");
	                parameters.add(bb.getUserid());
	            }
	            if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
	                conditions.add("status = ?"); 
	                parameters.add(bb.getStatus()); 
	            }
	            if (bb.getUsername() != null && !bb.getUsername().isEmpty()) {
	                conditions.add("username = ?"); 
	                parameters.add(bb.getUsername()); 
	            }
	            if (bb.getPassword() != null && !bb.getPassword().isEmpty()) {
	                conditions.add("password = ?"); 
	                parameters.add(bb.getPassword()); 
	            }
	            if (bb.getEmailid() != null && !bb.getEmailid().isEmpty()) {
	                conditions.add("emailid = ?"); 
	                parameters.add(bb.getEmailid()); 
	            }
	        	}

	        if (!conditions.isEmpty()) {
	            sqlBuilder.append(" where ").append(String.join(" and ", conditions));
	        }

	        try (Connection cn = new DBConnection().getconnection();
	             PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {

	            for (int i = 0; i < parameters.size(); i++) {
	                s.setObject(i + 1, parameters.get(i));
	            }
	            try (ResultSet rs = s.executeQuery()) {
	                while (rs.next()) {
	                	StockUserProfileBean currentBb = new StockUserProfileBean();
	                    currentBb.setUserid(rs.getString("userid"));
	                    currentBb.setStaffname(rs.getString("staffname"));
	                    currentBb.setPhoto(rs.getString("photo"));
	                    currentBb.setEmailid(rs.getString("emailid"));
	                    currentBb.setUsername(rs.getString("username"));
	                    currentBb.setPassword(rs.getString("password"));
	                    currentBb.setDescription(rs.getString("description"));
	                    currentBb.setStatus(rs.getString("status"));
	                    currentBb.setUsertype(rs.getString("type"));
	                    baseClasses.add(currentBb);
	                }
	            }
	        } catch (SQLException e) {
	            log.error("Error retrieving User name with filter: " + e.getMessage());
	        }
	        return baseClasses;
	    }
				
		//Get all Department List
				public List<StockUserProfileBean> getStockUserNameList(StockUserProfileBean bb)
				{
					Connection cn=null;
					List<StockUserProfileBean> al=new ArrayList<StockUserProfileBean>();
					ResultSet rs=null;
					PreparedStatement s=null;
					try {
						cn=new DBConnection().getconnection();
						cn.setAutoCommit(false);
						s = cn.prepareStatement("select userid,staffname,photo,emailid,username,"
								+ "password,description,status,type "
								+ "from stockuserprofiles");
					
						rs = s.executeQuery();
						cn.commit();
						while(rs.next())
						{
							bb=new StockUserProfileBean();
							bb.setUserid(rs.getString("userid"));
							bb.setStaffname(rs.getString("staffname"));
							bb.setPhoto(rs.getString("photo"));
							bb.setEmailid(rs.getString("emailid"));
							bb.setUsername(rs.getString("username"));
							bb.setPassword(rs.getString("password"));
							bb.setDescription(rs.getString("description"));
							bb.setStatus(rs.getString("status"));
							bb.setUsertype(rs.getString("usertype"));
							al.add(bb);
						}
					} catch (SQLException e) {
					
						log.error(e.getMessage());
					
					}
					finally{
						try {
							DBConnection dc=new DBConnection();
						 dc.closeConnection(cn);
						 cn.close();
						 s.close();
						 rs.close();
						  }
						catch (SQLException e)
						 {
							log.error(e.getMessage());	 
						 }
						 }
					return al;
				}	
				
					
				public List<StockUserProfileBean> getStockUserNameDetail(StockUserProfileBean bb) {
					List<StockUserProfileBean> list=null;
					StockUserProfileBean bbean=null;
					Connection c=null;
					PreparedStatement ps=null;
					ResultSet rs=null;
					try {
						list=new ArrayList<StockUserProfileBean>();
						bbean=new StockUserProfileBean();
						c=new DBConnection().getconnection();
						c.setAutoCommit(false);
						ps=c.prepareStatement("select userid,staffname,photo,emailid,username,password,"
								+ "description, status,type from "
								+ "stockuserprofiles where userid=?");
						ps.setString(1, bb.getUserid());
						rs=ps.executeQuery();
						c.commit();
						while(rs.next())
						{
							bbean=new StockUserProfileBean();
							bbean.setUserid(rs.getString("depid"));
							bbean.setStaffname(rs.getString("staffname"));
							bbean.setPhoto(rs.getString("photo"));
							bbean.setEmailid(rs.getString("emailid"));
							bbean.setUsername(rs.getString("username"));
							bbean.setPassword(rs.getString("password"));
							bbean.setDescription(rs.getString("description"));
							bbean.setStatus(rs.getString("status"));
							bbean.setUsertype(rs.getString("usertype"));
							list.add(bbean);
										}
					} catch (SQLException e) {
						
						log.error(e.getMessage());
						try{
							c.rollback();
						}
						catch(SQLException e1)
						{
							log.error(e1.getMessage());
						}
					}
					
					finally{
						
						DBConnection dc=new DBConnection();
						 dc.closeConnection(c);
						 try {
						 c.close();
						 rs.close();
						 ps.close();
						  }
						catch (SQLException e)
						 {
							log.error(e.getMessage()); 
						 }
						}
					return list;
				}
				
				public boolean updateStockUsernameDetail(StockUserProfileBean cb) {
					
					Connection c = null;
					PreparedStatement ps = null;
					boolean updateSuccessfulm = false;
					String userid = cb.getUserid();
					StockUserProfileBean sbean = null;
					try {
						sbean = new StockUserProfileBean();
						c = new DBConnection().getconnection();
						ps = c.prepareStatement("update stockuserprofiles set staffname=?,emailid=?,"
								+ "description=?,status=? where userid=?");
						c.setAutoCommit(false);
						ps.setString(1, cb.getStaffname());
						//ps.setString(2, cb.getDepcode());
						ps.setString(2, cb.getEmailid());
						ps.setString(3, cb.getDescription());
						ps.setString(4, cb.getStatus());
						ps.setString(5, userid);
						int rowsAffected=ps.executeUpdate();
						if (rowsAffected > 0) {
							updateSuccessfulm=true;
							
							c.commit();
							sbean.setStaffname(cb.getStaffname());
							}
						else {
			                c.rollback(); 
			                updateSuccessfulm=false;
			                 }
					} catch (SQLException e) {
			            log.error("SQL Error during Staff name details update for user id: " + userid, e);
			            try {
			                if (c != null && !c.isClosed()) {
			                    log.info("Attempting rollback for user id details: " + userid);
			                    c.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("Error during rollback for user details id: " + userid, rollbackEx);
			            }
        
			            throw new DatabaseConnectionException("Database error occurred while updating user details for ID: " + userid, e);
		       
						}finally {
						      new DBConnection().closeConnection(c);
						        
					}
					return updateSuccessfulm;
					}
				
				public boolean updateStockUserPhotoDetail(StockUserProfileBean cb) {
					
					Connection c = null;
					PreparedStatement ps = null;
					boolean updateSuccessfulm = false;
					String userid = cb.getUserid();
					StockUserProfileBean sbean = null;
					try {
						sbean = new StockUserProfileBean();
						c = new DBConnection().getconnection();
						ps = c.prepareStatement("update stockuserprofiles set photo=? where userid=?");
						c.setAutoCommit(false);
						ps.setString(1, cb.getPhoto());
						ps.setString(2, userid);
						int rowsAffected=ps.executeUpdate();
						if (rowsAffected > 0) {
							updateSuccessfulm=true;
							c.commit();
							sbean.setUserid(cb.getUserid());
							}
						else {
			                c.rollback(); 
			                updateSuccessfulm=false;
			                 }
					} catch (SQLException e) {
			            log.error("SQL Error during stock user photo details update for user id: " + userid, e);
			            try {
			                if (c != null && !c.isClosed()) {
			                    log.info("Attempting rollback for user id details: " + userid);
			                    c.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("Error during rollback for stock user details id: " + userid, rollbackEx);
			            }
        
			            throw new DatabaseConnectionException("Database error occurred while updating stock user "
			            		+ "photo details for ID: " + userid, e);
		       
						}finally {
						      new DBConnection().closeConnection(c);
					}
					return updateSuccessfulm;
					}
		
				public boolean deleteStockUsername(StockUserProfileBean sb) {
			        boolean deletionSuccessful = false; // Initialize status to false
			        Connection connection = new DBConnection().getconnection();
			        String userid = sb.getUserid();
			        int rowsAffected = 0;
			        // Basic validation for the ID
			        if (userid == null || userid.trim().isEmpty()) {
			            log.warn("DAO: Attempt to delete stock user name with null or empty ID. Returning false.");
			            // No exception thrown, just log and return false
			            return false;
			        }
			        // Use try-with-resources for automatic closing of Connection and PreparedStatement
			        try (
			             PreparedStatement ps = connection.prepareStatement("delete from stockuserprofiles where userid=?")) {
			            connection.setAutoCommit(false); // Start transaction
			            ps.setString(1, userid);
			            rowsAffected = ps.executeUpdate(); // Execute delete
			            if (rowsAffected > 0) {
			                connection.commit(); // Commit transaction if successful
			                log.info("DAO: Successfully deleted Stock with ID: " + userid);
			                deletionSuccessful = true; // Set flag to true on success
			            } else {
			                connection.rollback(); // Rollback if no rows were affected (ID not found)
			                log.warn("DAO: No Stock user name found with ID: " + userid + " for deletion. "
			                		+ "Rolling back and returning false.");
			                // deletionSuccessful remains false
			            }
			        } catch (SQLException e) {
			            // Log the SQL exception details
			            log.error("DAO: Database error during deletion of stock user name with ID: "
			            		+ userid + ". Error: " + e.getMessage(), e);
			            try {
			                // Attempt rollback on error
			                if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
			                     connection.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("DAO: Error during rollback after failed deletion of stock user with ID: "
			                		+ userid + ". Error: " + rollbackEx.getMessage(), rollbackEx);
			            }
			            // deletionSuccessful remains false
			        } catch (Exception e) {
			            // Catch any other unexpected exceptions
			            log.error("DAO: An unexpected error occurred while deleting stock user name with "
			            		+ "ID: " + userid + ". Error: " + e.getMessage(), e);
			            // deletionSuccessful remains false
			        }

			        return deletionSuccessful; // Return the final status
			    }
		}
