package com.mkjcstock.dao.general.stocksettings.departmentsettings;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.stocksettings.departments.DepartmentSettingsBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.exception.DatabaseConnectionException;



public class DepartmentSettingsDao {
	
	final static Logger log = LogManager.getLogger(DepartmentSettingsDao.class);

		public DepartmentSettingsBean create(DepartmentSettingsBean bb) 
			{
			Connection c = null;
	        PreparedStatement ps = null;
	        DepartmentSettingsBean createdBean = new DepartmentSettingsBean();

	        try {
	            c = new DBConnection().getconnection(); // Get connection
           
	            String sql = "insert into departmenttype(departmentname,depcode,description,status) values(?,?,?,?)";
	            ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); 

	            ps.setString(1, bb.getDepartmentname());
	            ps.setString(2, bb.getDepcode());
	            ps.setString(3, bb.getDescription());
	            ps.setString(4, bb.getStatus());
	            int affectedRows = ps.executeUpdate();

	            if (affectedRows == 0) {
	                
	                log.error("Creating Department name failed, no rows affected ");
	            }
	            
	            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
	                if (generatedKeys.next()) {
	                    createdBean.setDepid(String.valueOf(generatedKeys.getInt(1))); 
	                } else {
	                    
	                	log.error("Creating Department failed, no ID obtained.");
	                }
	            }

	            createdBean.setDepartmentname(bb.getDepartmentname()); 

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

		public DepartmentSettingsBean get(String departmentname,String depcode)  { 
			DepartmentSettingsBean bbean = null; 
       
	        try (Connection c = new DBConnection().getconnection(); 
	             PreparedStatement ps = c.prepareStatement("select departmentname,depcode from departmenttype where departmentname=?,depcode=?")) {
	            ps.setString(1, departmentname); 
	            ps.setString(2, depcode);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) { 
	                    bbean = new DepartmentSettingsBean();
	                    
	                    bbean.setDepartmentname(rs.getString("departmentname"));
	                    }
	                }

	        } catch (SQLException e) {
	            log.error("Database error during Department name retrieval for '" + departmentname + "': "+e);
	        }
	        return bbean; 
	    }
		
		public DepartmentSettingsBean getCode(String depcode)  { 
			DepartmentSettingsBean bbean = null; 
       
	        try (Connection c = new DBConnection().getconnection(); 
	             PreparedStatement ps = c.prepareStatement("select depcode from departmenttype where depcode=?")) {
	           
	            ps.setString(1, depcode);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) { 
	                    bbean = new DepartmentSettingsBean();
	                    
	                    bbean.setDepcode(rs.getString("depcode"));
	                    }
	                }

	        } catch (SQLException e) {
	            log.error("Database error during Department Code retrieval for '" + depcode + "': "+e);
	        }
	        return bbean; 
	    }
		
		public List<DepartmentSettingsBean> getAllDepartmentNamelist(DepartmentSettingsBean bb) {
	        List<DepartmentSettingsBean> baseClasses = new ArrayList<>();
	        StringBuilder sqlBuilder = new StringBuilder("select depid,departmentname,depcode,"
	        		+ "description,status from departmenttype");
	        List<String> conditions = new ArrayList<>();
	        List<Object> parameters = new ArrayList<>();

	        if (bb != null) {
	            if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	                conditions.add("depid = ?");
	                parameters.add(bb.getDepid());
	            }
	            if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
	                conditions.add("status = ?"); 
	                parameters.add(bb.getStatus()); 
	            }
	            if (bb.getDepcode() != null && !bb.getDepcode().isEmpty()) {
	                conditions.add("depcode = ?"); 
	                parameters.add(bb.getDepcode()); 
	            }
	            if (bb.getDepartmentname() != null && !bb.getDepartmentname().isEmpty()) {
	                conditions.add("departmentname = ?"); 
	                parameters.add(bb.getDepartmentname()); 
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
	                	DepartmentSettingsBean currentBb = new DepartmentSettingsBean();
	                    currentBb.setDepid(rs.getString("depid"));
	                    currentBb.setDepartmentname(rs.getString("departmentname"));
	                    currentBb.setDepcode(rs.getString("depcode"));
	                    currentBb.setDescription(rs.getString("description"));
	                    currentBb.setStatus(rs.getString("status"));
	                    baseClasses.add(currentBb);
	                }
	            }
	        } catch (SQLException e) {
	            log.error("Error retrieving Department Name with filter: " + e.getMessage());
	        }
	        return baseClasses;
	    }
				
		//Get all Department List
				public List<DepartmentSettingsBean> getDepartmentTypeList(DepartmentSettingsBean bb)
				{
					Connection cn=null;
					List<DepartmentSettingsBean> al=new ArrayList<DepartmentSettingsBean>();
					ResultSet rs=null;
					PreparedStatement s=null;
					try {
						cn=new DBConnection().getconnection();
						cn.setAutoCommit(false);
						s = cn.prepareStatement("select depid,depcode,departmentname,description,status from departmenttype");
					
						rs = s.executeQuery();
						cn.commit();
						while(rs.next())
						{
							bb=new DepartmentSettingsBean();
							bb.setDepid(rs.getString("depid"));
							bb.setDepartmentname(rs.getString("departmentname"));
							bb.setDepcode(rs.getString("depcode"));
							bb.setDescription(rs.getString("description"));
							bb.setStatus(rs.getString("status"));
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
				
				public List<DepartmentSettingsBean> getStatusBasedDepartmentList(DepartmentSettingsBean bb)
				{
					Connection cn=null;
					List<DepartmentSettingsBean> al=new ArrayList<DepartmentSettingsBean>();
					ResultSet rs=null;
					PreparedStatement s=null;
					try {
						cn=new DBConnection().getconnection();
						cn.setAutoCommit(false);
						s = cn.prepareStatement("select depid,departmentname,depcode,description,status from "
								+ "departmenttype where status=?");
						s.setString(1, bb.getStatus());
						rs = s.executeQuery();
						cn.commit();
						while(rs.next())
						{
							bb=new DepartmentSettingsBean();
							bb.setDepid(rs.getString("depid"));
							bb.setDepartmentname(rs.getString("departmentname"));
							bb.setDepcode(rs.getString("depcode"));
							bb.setDescription(rs.getString("description"));
							bb.setStatus(rs.getString("status"));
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
				
				public List<DepartmentSettingsBean> getDepartmentNameDetail(DepartmentSettingsBean bb) {
					List<DepartmentSettingsBean> list=null;
					DepartmentSettingsBean bbean=null;
					Connection c=null;
					PreparedStatement ps=null;
					ResultSet rs=null;
					try {
						list=new ArrayList<DepartmentSettingsBean>();
						bbean=new DepartmentSettingsBean();
						c=new DBConnection().getconnection();
						c.setAutoCommit(false);
						ps=c.prepareStatement("select depid,departmentname,depcode,description, status from "
								+ "departmenttype where depid=?");
						ps.setString(1, bb.getDepid());
						rs=ps.executeQuery();
						c.commit();
						while(rs.next())
						{
							bbean=new DepartmentSettingsBean();
							bbean.setDepid(rs.getString("depid"));
							bbean.setDepartmentname(rs.getString("departmentname"));
							bbean.setDepcode(rs.getString("depcode"));
							bbean.setDescription(rs.getString("description"));
							bbean.setStatus(rs.getString("status"));
							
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
				
				public boolean updateDepartmentName(DepartmentSettingsBean cb) {
					
					Connection c = null;
					PreparedStatement ps = null;
					boolean updateSuccessfulm = false;
					String depid = cb.getDepid();
					DepartmentSettingsBean sbean = null;
					try {
						sbean = new DepartmentSettingsBean();
						c = new DBConnection().getconnection();
						ps = c.prepareStatement("update departmenttype set departmentname=?,description=?,status=? where depid=?");
						c.setAutoCommit(false);
						ps.setString(1, cb.getDepartmentname());
						//ps.setString(2, cb.getDepcode());
						ps.setString(2, cb.getDescription());
						ps.setString(3, cb.getStatus());
						ps.setString(4, depid);
						int rowsAffected=ps.executeUpdate();
						if (rowsAffected > 0) {
							updateSuccessfulm=true;
							
							c.commit();
							sbean.setDepartmentname(cb.getDepartmentname());
							}
						else {
			                c.rollback(); 
			                updateSuccessfulm=false;
			                 }
					} catch (SQLException e) {
			            log.error("SQL Error during Department name details update for depid id: " + depid, e);
			            try {
			                if (c != null && !c.isClosed()) {
			                    log.info("Attempting rollback for department id details: " + depid);
			                    c.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("Error during rollback for Department details id: " + depid, rollbackEx);
			            }
        
			            throw new DatabaseConnectionException("Database error occurred while updating Department details for ID: " + depid, e);
		       
						}finally {
						      new DBConnection().closeConnection(c);
						        
					}
					return updateSuccessfulm;
					}
		

				public boolean deleteDepartmentName(DepartmentSettingsBean sb) {
			        boolean deletionSuccessful = false; // Initialize status to false
			        Connection connection = new DBConnection().getconnection();
			        String depid = sb.getDepid();
			        int rowsAffected = 0;

			        // Basic validation for the ID
			        if (depid == null || depid.trim().isEmpty()) {
			            log.warn("DAO: Attempt to delete Department name with null or empty ID. Returning false.");
			            // No exception thrown, just log and return false
			            return false;
			        }

			        // Use try-with-resources for automatic closing of Connection and PreparedStatement
			        try (
			             PreparedStatement ps = connection.prepareStatement("delete from departmenttype where depid=?")) {

			            connection.setAutoCommit(false); // Start transaction

			            ps.setString(1, depid);
			            rowsAffected = ps.executeUpdate(); // Execute delete

			            if (rowsAffected > 0) {
			                connection.commit(); // Commit transaction if successful
			                log.info("DAO: Successfully deleted Department with ID: " + depid);
			                deletionSuccessful = true; // Set flag to true on success
			            } else {
			                connection.rollback(); // Rollback if no rows were affected (ID not found)
			                log.warn("DAO: No Department name found with ID: " + depid + " for deletion. Rolling back and returning false.");
			                // deletionSuccessful remains false
			            }

			        } catch (SQLException e) {
			            // Log the SQL exception details
			            log.error("DAO: Database error during deletion of Department with ID: " + depid + ". Error: " + e.getMessage(), e);
			            try {
			                // Attempt rollback on error
			                if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
			                     connection.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("DAO: Error during rollback after failed deletion of department with ID: " + depid + ". Error: " + rollbackEx.getMessage(), rollbackEx);
			            }
			            // deletionSuccessful remains false
			        } catch (Exception e) {
			            // Catch any other unexpected exceptions
			            log.error("DAO: An unexpected error occurred while deleting Department with ID: " + depid + ". Error: " + e.getMessage(), e);
			            // deletionSuccessful remains false
			        }

			        return deletionSuccessful; // Return the final status
			    }
							
				public int getActiveDepartmentCount(DepartmentSettingsBean tb)
				{
					int i = 0;
					String statusname=tb.getStatus();
					Connection cd=null;
					ResultSet rs2=null;
					PreparedStatement ps2=null;
					try {
								 cd=new DBConnection().getconnection();
								 ps2=cd.prepareStatement("select count(*) from departmenttype where status=?");
									ps2.setString(1, statusname);
									 rs2=ps2.executeQuery();
									while(rs2.next())
									{
										i=Integer.parseInt(rs2.getString(1));
									}
					} catch (SQLException e) {
									e.printStackTrace();
					}
					finally{
						try {
							DBConnection dc=new DBConnection();
						 dc.closeConnection(cd);
						 cd.close();
						 ps2.close();
						 rs2.close();
						  }
						catch (SQLException e)
						 {
							log.error(e.getMessage());
						 }
						 }
					return i;
				}
}
