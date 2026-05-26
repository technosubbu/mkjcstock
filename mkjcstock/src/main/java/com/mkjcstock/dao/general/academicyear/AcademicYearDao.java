package com.mkjcstock.dao.general.academicyear;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;



public class AcademicYearDao {
	private static final long serialVersionUID = 1L;
	final static Logger log = LogManager.getLogger(AcademicYearDao.class);
	//create=======================================
		public AcademicyearBean create(AcademicyearBean bb) 
			{
			Connection c = null;
	        PreparedStatement ps = null;
	        AcademicyearBean createdBean = new AcademicyearBean(); // Name it createdBean for clarity

	        try {
	            c = new DbCon().getconnection(); // Get connection
           
	            String sql = "insert into academicyear(academicyear,description,status) values(?,?,?)";
	            ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); // This is key for retrieving auto-generated IDs

	            ps.setString(1, bb.getAcademicyear());
	            ps.setString(2, bb.getDescription());
	            ps.setString(3, bb.getStatus());
	            int affectedRows = ps.executeUpdate();

	            if (affectedRows == 0) {
	                //throw new SQLException("Creating baseclass failed, no rows affected.");
	                log.error("Creating academic year failed, no rows affected ");
	            }

	            // Retrieve the auto-generated 'claid'
	            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
	                if (generatedKeys.next()) {
	                    createdBean.setAcadid(String.valueOf(generatedKeys.getInt(1))); // Assuming claid is an int and the first generated key
	                } else {
	                    //throw new SQLException("Creating baseclass failed, no ID obtained.");
	                	log.error("Creating academic year failed, no ID obtained.");
	                }
	            }

	            createdBean.setAcademicyear(bb.getAcademicyear()); // Set the name from the input bean

	        } catch (SQLException e) {
	        	
	            //System.err.println("Database error during baseclass creation: " + e.getMessage()); // Use System.err for errors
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
				    
				    new DbCon().closeConnection(c);
				  }
	        }
	        return createdBean;
	    }
		
		public AcademicyearBean get(String academicyear)  { // Renamed parameter for clarity
			AcademicyearBean bbean = null; // Initialize to null, will be populated if found
       
	        try (Connection c = new DbCon().getconnection(); // Get connection
	             PreparedStatement ps = c.prepareStatement("select academicyear from academicyear where academicyear=?")) {
	           

	            ps.setString(1, academicyear); // Set the parameter

	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) { 
	                    bbean = new AcademicyearBean();
	                    
	                    bbean.setAcademicyear(rs.getString("academicyear"));
	                    }
	                }

	        } catch (SQLException e) {
	            log.error("Database error during academic year retrieval for '" + academicyear + "': "+e);
	        }
	        return bbean; 
	    }
		
		//Get all Department List
				public List<AcademicyearBean> getAcademicYearList(AcademicyearBean bb)
				{
					Connection cn=null;
					List<AcademicyearBean> al=new ArrayList<AcademicyearBean>();
					ResultSet rs=null;
					PreparedStatement s=null;
					try {
						cn=new DbCon().getconnection();
						cn.setAutoCommit(false);
						s = cn.prepareStatement("select acadid,academicyear,description,status from academicyear");
					
						rs = s.executeQuery();
						cn.commit();
						while(rs.next())
						{
							bb=new AcademicyearBean();
							bb.setAcadid(rs.getString("acadid"));
							bb.setAcademicyear(rs.getString("academicyear"));
							bb.setDescription(rs.getString("description"));
							bb.setStatus(rs.getString("status"));
							al.add(bb);
						}
					} catch (SQLException e) {
					
						e.printStackTrace();
					
					}
					finally{
						try {
						DbCon dc=new DbCon();
						 dc.closeConnection(cn);
						 cn.close();
						 s.close();
						 rs.close();
						  }
						catch (SQLException e)
						 {
						System.out.println("Error"+e);	 
						 }
						 }
					return al;
				}	
				
				public List<AcademicyearBean> getStatusBasedAcademicYearList(AcademicyearBean bb)
				{
					Connection cn=null;
					List<AcademicyearBean> al=new ArrayList<AcademicyearBean>();
					ResultSet rs=null;
					PreparedStatement s=null;
					try {
						cn=new DbCon().getconnection();
						cn.setAutoCommit(false);
						s = cn.prepareStatement("select acadid,academicyear,description,status from academicyear where status=?");
						s.setString(1, bb.getStatus());
						rs = s.executeQuery();
						cn.commit();
						while(rs.next())
						{
							bb=new AcademicyearBean();
							bb.setAcadid(rs.getString("acadid"));
							bb.setAcademicyear(rs.getString("academicyear"));
							bb.setDescription(rs.getString("description"));
							bb.setStatus(rs.getString("status"));
							al.add(bb);
						}
					} catch (SQLException e) {
					
						e.printStackTrace();
						System.out.println(e+"welcome");
						
					}
					finally{
						try {
						DbCon dc=new DbCon();
						 dc.closeConnection(cn);
						 cn.close();
						 s.close();
						 rs.close();
						  }
						catch (SQLException e)
						 {
						System.out.println("Error"+e);	 
						 }
						 }
					return al;
				}	
				
				public List<AcademicyearBean> getAcademicYearDetail(AcademicyearBean bb) {
					List<AcademicyearBean> list=null;
					AcademicyearBean bbean=null;
					Connection c=null;
					PreparedStatement ps=null;
					ResultSet rs=null;
					try {
						list=new ArrayList<AcademicyearBean>();
						bbean=new AcademicyearBean();
						c=new DbCon().getconnection();
						c.setAutoCommit(false);
						ps=c.prepareStatement("select acadid,academicyear,description, status from academicyear where acadid=?");
						ps.setString(1, bb.getAcadid());
						rs=ps.executeQuery();
						c.commit();
						while(rs.next())
						{
							bbean=new AcademicyearBean();
							bbean.setAcadid(rs.getString("acadid"));
							bbean.setAcademicyear(rs.getString("academicyear"));
							bbean.setDescription(rs.getString("description"));
							bbean.setStatus(rs.getString("status"));
							
							list.add(bbean);
										}
					} catch (SQLException e) {
						
						e.printStackTrace();
						try{
							c.rollback();
						}
						catch(SQLException e1)
						{
							System.out.println(e1.getMessage());
						}
					}
					
					finally{
						
						DbCon dc=new DbCon();
						 dc.closeConnection(c);
						 try {
						 c.close();
						 rs.close();
						 ps.close();
						  }
						catch (SQLException e)
						 {
						System.out.println("Error"+e);	 
						 }
						}
					return list;
				}

				
				
				public boolean updateAcademicYear(AcademicyearBean cb) {
					
					Connection c = null;
					PreparedStatement ps = null;
					boolean updateSuccessfulm = false;
					String academicid = cb.getAcadid();
					AcademicyearBean sbean = null;
					try {
						sbean = new AcademicyearBean();
						c = new DbCon().getconnection();
						ps = c.prepareStatement("update academicyear set academicyear=?,description=?,status=? where acadid=?");
						c.setAutoCommit(false);
						ps.setString(1, cb.getAcademicyear());
						ps.setString(2, cb.getDescription());
						ps.setString(3, cb.getStatus());
						ps.setString(4, academicid);
						int rowsAffected=ps.executeUpdate();
						if (rowsAffected > 0) {
							updateSuccessfulm=true;
							
							c.commit();
							sbean.setAcademicyear(cb.getAcademicyear());
							}
						else {
			                c.rollback(); 
			                updateSuccessfulm=false;
			                 }
					} catch (SQLException e) {
			            log.error("SQL Error during academic year details update for academic id: " + academicid, e);
			            try {
			                if (c != null && !c.isClosed()) {
			                    log.info("Attempting rollback for academic year details: " + academicid);
			                    c.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("Error during rollback for academic year details id: " + academicid, rollbackEx);
			            }
			            // Wrap the SQLException in a custom DAO exception and re-throw it
			            throw new DaoException("Database error occurred while updating academic year details for ID: " + academicid, e);

			       
						}finally {
						            new DbCon().closeConnection(c);
						        
					}
					return updateSuccessfulm;
					}
		
				

				public boolean deleteAcademicYear(AcademicyearBean sb) {
			        boolean deletionSuccessful = false; // Initialize status to false
			        Connection connection = new DbCon().getconnection();
			        String acadid = sb.getAcadid();
			        int rowsAffected = 0;

			        // Basic validation for the ID
			        if (acadid == null || acadid.trim().isEmpty()) {
			            log.warn("DAO: Attempt to delete academic year with null or empty ID. Returning false.");
			            // No exception thrown, just log and return false
			            return false;
			        }

			        // Use try-with-resources for automatic closing of Connection and PreparedStatement
			        try (
			             PreparedStatement ps = connection.prepareStatement("delete from academicyear where acadid=?")) {

			            connection.setAutoCommit(false); // Start transaction

			            ps.setString(1, acadid);
			            rowsAffected = ps.executeUpdate(); // Execute delete

			            if (rowsAffected > 0) {
			                connection.commit(); // Commit transaction if successful
			                log.info("DAO: Successfully deleted academic year with ID: " + acadid);
			                deletionSuccessful = true; // Set flag to true on success
			            } else {
			                connection.rollback(); // Rollback if no rows were affected (ID not found)
			                log.warn("DAO: No academic year found with ID: " + acadid + " for deletion. Rolling back and returning false.");
			                // deletionSuccessful remains false
			            }

			        } catch (SQLException e) {
			            // Log the SQL exception details
			            log.error("DAO: Database error during deletion of academic year with ID: " + acadid + ". Error: " + e.getMessage(), e);
			            try {
			                // Attempt rollback on error
			                if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
			                     connection.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("DAO: Error during rollback after failed deletion of academic year with ID: " + acadid + ". Error: " + rollbackEx.getMessage(), rollbackEx);
			            }
			            // deletionSuccessful remains false
			        } catch (Exception e) {
			            // Catch any other unexpected exceptions
			            log.error("DAO: An unexpected error occurred while deleting academic year with ID: " + acadid + ". Error: " + e.getMessage(), e);
			            // deletionSuccessful remains false
			        }

			        return deletionSuccessful; // Return the final status
			    }
				
				
				public List<AcademicyearBean> getAllAcademicYearlist(AcademicyearBean bb) {
			        List<AcademicyearBean> baseClasses = new ArrayList<>();
			        StringBuilder sqlBuilder = new StringBuilder("select acadid,academicyear,description,status from academicyear");
			        List<String> conditions = new ArrayList<>();
			        List<Object> parameters = new ArrayList<>();

			        if (bb != null) {
			            if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
			                conditions.add("acadid = ?");
			                parameters.add(bb.getAcadid());
			            }
			            if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
			                conditions.add("status = ?"); // Using LIKE for partial matches
			                parameters.add(bb.getStatus()); // Wildcards for LIKE
			            }
			            if (bb.getAcademicyear() != null && !bb.getAcademicyear().isEmpty()) {
			                conditions.add("academicyear = ?"); // Using LIKE for partial matches
			                parameters.add(bb.getAcademicyear()); // Wildcards for LIKE
			            }
			        	}

			        if (!conditions.isEmpty()) {
			            sqlBuilder.append(" where ").append(String.join(" and ", conditions));
			        }

			        try (Connection cn = new DbCon().getconnection();
			             PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {

			            // Set parameters based on the collected list
			            for (int i = 0; i < parameters.size(); i++) {
			                s.setObject(i + 1, parameters.get(i));
			            }
			            try (ResultSet rs = s.executeQuery()) {
			                while (rs.next()) {
			                    AcademicyearBean currentBb = new AcademicyearBean();
			                    currentBb.setAcadid(rs.getString("acadid"));
			                    currentBb.setAcademicyear(rs.getString("academicyear"));
			                    currentBb.setDescription(rs.getString("description"));
			                    currentBb.setStatus(rs.getString("status"));
			                    baseClasses.add(currentBb);
			                }
			            }
			        } catch (SQLException e) {
			            log.error("Error retrieving village and town name with filter: " + e.getMessage());
			        }
			        return baseClasses;
			    }
				
				
				public int getActiveDepartmentCount(AcademicyearBean tb)
				{
					int i = 0;
					String statusname=tb.getStatus();
					Connection cd=null;
					ResultSet rs2=null;
					PreparedStatement ps2=null;
					try {
								 cd=new DbCon().getconnection();
								 ps2=cd.prepareStatement("select count(*) from academicyear where status=?");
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
						DbCon dc=new DbCon();
						 dc.closeConnection(cd);
						 cd.close();
						 ps2.close();
						 rs2.close();
						  }
						catch (SQLException e)
						 {
						System.out.println(e);	 
						 }
						 }
					return i;
				}
}
