package com.mkjcstock.dao.general.stocksettings.assignusertodept;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.exception.DatabaseConnectionException;

import com.mkjcstock.bean.general.assigndepartmenttouser.AssignUsertoDeptBean;

public class AssignUsertoDeptDao {
	
	final static Logger log = LogManager.getLogger(AssignUsertoDeptDao.class);

		public AssignUsertoDeptBean create(AssignUsertoDeptBean bb) 
			{
			Connection c = null;
	        PreparedStatement ps = null;
	        AssignUsertoDeptBean createdBean = new AssignUsertoDeptBean();

	        try {
	            c = new DBConnection().getconnection(); // Get connection
           
	            String sql = "insert into assigndepartment(depid,userid,description,status) values(?,?,?,?)";
	            ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); 

	            ps.setString(1, bb.getDepid());
	            ps.setString(2, bb.getUserid());
	            ps.setString(3, bb.getDescription());
	            ps.setString(4, bb.getStatus());
	            int affectedRows = ps.executeUpdate();

	            if (affectedRows == 0) {
	              
	                log.error("Creating assign user into department failed, no rows affected ");
	            }
	            
	            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
	                if (generatedKeys.next()) {
	                    createdBean.setAsusdeid(String.valueOf(generatedKeys.getInt(1))); 
	                } else {
	                    
	                	log.error("Creating Assign Stock User failed, no ID obtained.");
	                }
	            }
	            createdBean.setUserid(bb.getUserid()); 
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

		public AssignUsertoDeptBean get(String userid)  { 
			AssignUsertoDeptBean bbean = null; 
            try (Connection c = new DBConnection().getconnection(); 
	             PreparedStatement ps = c.prepareStatement("select depid,userid from assigndepartment where userid=?")) {
	            //ps.setString(1, depid); 
	            ps.setString(1, userid);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) { 
	                    bbean = new AssignUsertoDeptBean();
	                    
	                    bbean.setDepid(rs.getString("depid"));
	                    bbean.setUserid(rs.getString("userid"));
	                    }
	                }

	        } catch (SQLException e) {
	            log.error("Database error during Assign staff into Department name retrieval for '" + userid + "': "+e);
	        }
	        return bbean; 
	    }
		
		public List<AssignUsertoDeptBean> getAllAssignStockUserintoDepartment(AssignUsertoDeptBean bb) {
	        List<AssignUsertoDeptBean> baseClasses = new ArrayList<>();
	        StringBuilder sqlBuilder = new StringBuilder("select a.asusdeid as asusdeid,a.depid,d.departmentname as departmentname"
	        		+ ",d.depcode,a.description as description,a.status as status,s.staffname as staffname,s.username as username"
	        		+ ",s.photo as photo,s.emailid as emailid,a.userid as userid "
	        		+ "from assigndepartment as a join departmenttype as d on d.depid=a.depid "
	        		+ "join stockuserprofiles as s on s.userid=a.userid");
	        List<String> conditions = new ArrayList<>();
	        List<Object> parameters = new ArrayList<>();

	        if (bb != null) {
	            if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	                conditions.add("a.depid = ?");
	                parameters.add(bb.getDepid());
	            }
	            if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
	                conditions.add("a.status = ?"); 
	                parameters.add(bb.getStatus()); 
	            }
	            if (bb.getDepcode() != null && !bb.getDepcode().isEmpty()) {
	                conditions.add("d.depcode = ?"); 
	                parameters.add(bb.getDepcode()); 
	            }
	            if (bb.getDepartmentname() != null && !bb.getDepartmentname().isEmpty()) {
	                conditions.add("d.departmentname = ?"); 
	                parameters.add(bb.getDepartmentname()); 
	            }
	            if (bb.getAsusdeid()!= null && !bb.getAsusdeid().isEmpty()) {
	                conditions.add("a.asusdeid = ?"); 
	                parameters.add(bb.getAsusdeid()); 
	            }
	            if(bb.getUserid()!=null && !bb.getUserid().isEmpty()) {
	            	conditions.add("s.userid=?");
	            	parameters.add(bb.getUserid());
	            }
	            if(bb.getUsername()!=null && !bb.getUsername().isEmpty()) {
	            	conditions.add("s.username=?");
	            	parameters.add(bb.getUsername());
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
	                	AssignUsertoDeptBean currentBb = new AssignUsertoDeptBean();
	                    currentBb.setDepid(rs.getString("a.depid"));
	                    currentBb.setUserid(rs.getString("a.userid"));
	                    currentBb.setDepartmentname(rs.getString("d.departmentname"));
	                    currentBb.setUsername(rs.getString("username"));
	                    currentBb.setPhoto(rs.getString("photo"));
	                    currentBb.setStaffname(rs.getString("s.staffname"));
	                    currentBb.setDepcode(rs.getString("d.depcode"));
	                    currentBb.setDescription(rs.getString("a.description"));
	                    currentBb.setStatus(rs.getString("a.status"));
	                    currentBb.setAsusdeid(rs.getString("asusdeid"));
	                    baseClasses.add(currentBb);
	                }
	            }
	        } catch (SQLException e) {
	            log.error("Error retrieving Stock user name with filter: " + e.getMessage());
	        }
	        return baseClasses;
	    }
				
			public boolean updateAssignStaffintoDept(AssignUsertoDeptBean cb) {
					Connection c = null;
					PreparedStatement ps = null;
					boolean updateSuccessfulm = false;
					String asusdeid = cb.getAsusdeid();
					AssignUsertoDeptBean sbean = null;
					try {
						sbean = new AssignUsertoDeptBean();
						c = new DBConnection().getconnection();
						ps = c.prepareStatement("update assigndepartment set userid=?,description=?,status=? where asusdeid=?");
						c.setAutoCommit(false);
						ps.setString(1, cb.getUserid());
						ps.setString(2, cb.getDescription());
						ps.setString(3, cb.getStatus());
						ps.setString(4, asusdeid);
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
			            log.error("SQL Error during Assign stock user into department : " + asusdeid, e);
			            try {
			                if (c != null && !c.isClosed()) {
			                    log.info("Attempting rollback for stock User into department details: " + asusdeid);
			                    c.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("Error during rollback for stock User into department details id: " + asusdeid, rollbackEx);
			            }
        
			            throw new DatabaseConnectionException("Database error occurred while "
			            		+ "updating stock user into department details for ID: " + asusdeid, e);
		       
						}finally {
						      new DBConnection().closeConnection(c);
						        
					}
					return updateSuccessfulm;
					}
		
				public boolean deleteAssignStaffintoDept(AssignUsertoDeptBean sb) {
			        boolean deletionSuccessful = false; // Initialize status to false
			        Connection connection = new DBConnection().getconnection();
			        String asusdeid = sb.getAsusdeid();
			        int rowsAffected = 0;

			        // Basic validation for the ID
			        if (asusdeid == null || asusdeid.trim().isEmpty()) {
			            log.warn("DAO: Attempt to delete Assign User into Department name with null or empty ID. "
			            		+ "Returning false.");
			            // No exception thrown, just log and return false
			            return false;
			        }

			        // Use try-with-resources for automatic closing of Connection and PreparedStatement
			        try (
			             PreparedStatement ps = connection.prepareStatement("delete from assigndepartment where asusdeid=?")) {

			            connection.setAutoCommit(false); // Start transaction

			            ps.setString(1, asusdeid);
			            rowsAffected = ps.executeUpdate(); // Execute delete

			            if (rowsAffected > 0) {
			                connection.commit(); // Commit transaction if successful
			                log.info("DAO: Successfully deleted Assigned staff with ID: " + asusdeid);
			                deletionSuccessful = true; // Set flag to true on success
			            } else {
			                connection.rollback(); // Rollback if no rows were affected (ID not found)
			                log.warn("DAO: No Assigned staff found with ID: " + asusdeid + " for deletion. "
			                		+ "Rolling back and returning false.");
			                // deletionSuccessful remains false
			            }

			        } catch (SQLException e) {
			            // Log the SQL exception details
			            log.error("DAO: Database error during deletion of Assigned staff with ID: " + asusdeid + ". "
			            		+ "Error: " + e.getMessage(), e);
			            try {
			                // Attempt rollback on error
			                if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
			                     connection.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("DAO: Error during rollback after failed deletion of Assigned staff"
			                		+ " with ID: " + asusdeid + ". Error: " + rollbackEx.getMessage(), rollbackEx);
			            }
			            // deletionSuccessful remains false
			        } catch (Exception e) {
			            // Catch any other unexpected exceptions
			            log.error("DAO: An unexpected error occurred while deleting Assigned staff "
			            		+ "with ID: " + asusdeid + ". Error: " + e.getMessage(), e);
			            // deletionSuccessful remains false
			        }

			        return deletionSuccessful; // Return the final status
			    }
				
}