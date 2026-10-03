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

import com.mkjcstock.bean.general.academicyear.AcademicYearBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.exception.DatabaseConnectionException;

public class AcademicYearDao {
	
	final static Logger log = LogManager.getLogger(AcademicYearDao.class);

		public AcademicYearBean create(AcademicYearBean bb) 
			{
			Connection c = null;
	        PreparedStatement ps = null;
	        AcademicYearBean createdBean = new AcademicYearBean();

	        try {
	            c = new DBConnection().getconnection(); // Get connection
           
	            String sql = "insert into academicyear(academicyear,description,status) values(?,?,?)";
	            ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); 

	            ps.setString(1, bb.getAcademicyear());
	            ps.setString(2, bb.getDescription());
	            ps.setString(3, bb.getStatus());
	            int affectedRows = ps.executeUpdate();

	            if (affectedRows == 0) {
	                
	                log.error("Creating academic year failed, no rows affected ");
	            }
	            
	            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
	                if (generatedKeys.next()) {
	                    createdBean.setAcadid(String.valueOf(generatedKeys.getInt(1))); 
	                } else {
	                    
	                	log.error("Creating academic year failed, no ID obtained.");
	                }
	            }

	            createdBean.setAcademicyear(bb.getAcademicyear()); 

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

		public AcademicYearBean get(String academicyear)  { 
			AcademicYearBean bbean = null; 
       
	        try (Connection c = new DBConnection().getconnection(); 
	             PreparedStatement ps = c.prepareStatement("select academicyear from academicyear where academicyear=?")) {
	             ps.setString(1, academicyear); 

	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) { 
	                    bbean = new AcademicYearBean();
	                    bbean.setAcademicyear(rs.getString("academicyear"));
	                    }
	                }
	        } catch (SQLException e) {
	            log.error("Database error during academic year retrieval for '" + academicyear + "': "+e);
	        }
	        return bbean; 
	    }
		
		public List<AcademicYearBean> getAllAcademicYearlist(AcademicYearBean bb) {
	        List<AcademicYearBean> baseClasses = new ArrayList<>();
	        StringBuilder sqlBuilder = new StringBuilder("select acadid,academicyear,description,status from academicyear");
	        List<String> conditions = new ArrayList<>();
	        List<Object> parameters = new ArrayList<>();

	        if (bb != null) {
	            if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	                conditions.add("acadid = ?");
	                parameters.add(bb.getAcadid());
	            }
	            if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
	                conditions.add("status = ?"); 
	                parameters.add(bb.getStatus()); 
	            }
	            if (bb.getAcademicyear() != null && !bb.getAcademicyear().isEmpty()) {
	                conditions.add("academicyear = ?"); 
	                parameters.add(bb.getAcademicyear()); 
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
	                	AcademicYearBean currentBb = new AcademicYearBean();
	                    currentBb.setAcadid(rs.getString("acadid"));
	                    currentBb.setAcademicyear(rs.getString("academicyear"));
	                    currentBb.setDescription(rs.getString("description"));
	                    currentBb.setStatus(rs.getString("status"));
	                    baseClasses.add(currentBb);
	                }
	            }
	        } catch (SQLException e) {
	            log.error("Error retrieving academic year with filter: " + e.getMessage());
	        }
	        return baseClasses;
	    }
		
		

		
		//Get all Department List
				public List<AcademicYearBean> getAcademicYearList(AcademicYearBean bb)
				{
					Connection cn=null;
					List<AcademicYearBean> al=new ArrayList<AcademicYearBean>();
					ResultSet rs=null;
					PreparedStatement s=null;
					try {
						cn=new DBConnection().getconnection();
						cn.setAutoCommit(false);
						s = cn.prepareStatement("select acadid,academicyear,description,status from academicyear");
					
						rs = s.executeQuery();
						cn.commit();
						while(rs.next())
						{
							bb=new AcademicYearBean();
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
							DBConnection dc=new DBConnection();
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
				
				public List<AcademicYearBean> getStatusBasedAcademicYearList(AcademicYearBean bb)
				{
					Connection cn=null;
					List<AcademicYearBean> al=new ArrayList<AcademicYearBean>();
					ResultSet rs=null;
					PreparedStatement s=null;
					try {
						cn=new DBConnection().getconnection();
						cn.setAutoCommit(false);
						s = cn.prepareStatement("select acadid,academicyear,description,status from academicyear where status=?");
						s.setString(1, bb.getStatus());
						rs = s.executeQuery();
						cn.commit();
						while(rs.next())
						{
							bb=new AcademicYearBean();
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
							DBConnection dc=new DBConnection();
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
				
				public List<AcademicYearBean> getAcademicYearDetail(AcademicYearBean bb) {
					List<AcademicYearBean> list=null;
					AcademicYearBean bbean=null;
					Connection c=null;
					PreparedStatement ps=null;
					ResultSet rs=null;
					try {
						list=new ArrayList<AcademicYearBean>();
						bbean=new AcademicYearBean();
						c=new DBConnection().getconnection();
						c.setAutoCommit(false);
						ps=c.prepareStatement("select acadid,academicyear,description, status from academicyear where acadid=?");
						ps.setString(1, bb.getAcadid());
						rs=ps.executeQuery();
						c.commit();
						while(rs.next())
						{
							bbean=new AcademicYearBean();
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
						
						DBConnection dc=new DBConnection();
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

				
				
				public boolean updateAcademicYear(AcademicYearBean cb) {
					
					Connection c = null;
					PreparedStatement ps = null;
					boolean updateSuccessfulm = false;
					String academicid = cb.getAcadid();
					AcademicYearBean sbean = null;
					try {
						sbean = new AcademicYearBean();
						c = new DBConnection().getconnection();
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
			            
			            throw new DatabaseConnectionException("Database error occurred while updating academic year details for ID: " + academicid, e);

			       
						}finally {
						            new DBConnection().closeConnection(c);
						        
					}
					return updateSuccessfulm;
					}
		
				

				public boolean deleteAcademicYear(AcademicYearBean sb) {
			        boolean deletionSuccessful = false; // Initialize status to false
			        Connection connection = new DBConnection().getconnection();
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
						
				
				public int getActiveDepartmentCount(AcademicYearBean tb)
				{
					int i = 0;
					String statusname=tb.getStatus();
					Connection cd=null;
					ResultSet rs2=null;
					PreparedStatement ps2=null;
					try {
								 cd=new DBConnection().getconnection();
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
							DBConnection dc=new DBConnection();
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
				
				public List<AcademicYearBean> getLast10TagTracks() {

				    List<AcademicYearBean> tagTracks = new ArrayList<>();

				    String sql =
				            "SELECT TOP 10 " +
				            "t.Id, " +
				            "t.EntityType, " +
				            "t.Uid, " +
				            "t.Code, " +
				            "t.Title, " +
				            "t.EnteredOn, " +
				            "t.ExitedOn, " +
				            "t.MemberPrivilege, " +
				            "m.Id AS MemberId, " +
				            "m.TagId AS MemberTagId, " +
				            "m.Code AS MemberCode, " +
				            "m.Name AS MemberName, " +
				            "m.Email AS MemberEmail, " +
				            "m.Mobile AS MemberMobile, " +
				            "m.Privilege AS MemberPrivilegeName " +
				            "FROM TagTracks t " +
				            "LEFT JOIN Members m ON t.Uid = m.TagId " +
				            "ORDER BY t.EnteredOn DESC";

				    try (Connection cn = new DBConnection().getconnection();
				         PreparedStatement s = cn.prepareStatement(sql);
				         ResultSet rs = s.executeQuery()) {

				        while (rs.next()) {

				            AcademicYearBean bb = new AcademicYearBean();

				            // TagTracks
				            bb.setId(rs.getString("Id"));
				            bb.setEntityType(rs.getInt("EntityType"));
				            bb.setUid(rs.getString("Uid"));
				            bb.setCode(rs.getString("Code"));
				            bb.setTitle(rs.getString("Title"));
				            bb.setEnteredOn(rs.getString("EnteredOn"));
				            bb.setExitedOn(rs.getString("ExitedOn"));
				            bb.setMemberPrivilege(
				                    rs.getString("MemberPrivilege")
				            );

				            // Members
				            bb.setMemberId(rs.getString("MemberId"));
				            bb.setMemberTagId(rs.getString("MemberTagId"));
				            bb.setMemberCode(rs.getString("MemberCode"));
				            bb.setMemberName(rs.getString("MemberName"));
				            bb.setMemberEmail(rs.getString("MemberEmail"));
				            bb.setMemberMobile(rs.getString("MemberMobile"));
				            bb.setMemberPrivilegeName(
				                    rs.getString("MemberPrivilegeName")
				            );

				            // Add to correct list
				            tagTracks.add(bb);
				        }

				    } catch (SQLException e) {
				        log.error("Error retrieving last 10 TagTracks records", e);
				    }

				    return tagTracks;
				}


				public List<AcademicYearBean> getLast10Members() {

				    List<AcademicYearBean> members = new ArrayList<>();

				    String sql =
				        "SELECT TOP 10 " +
				        "Id, TagId, Agency, Code, Password, Name, DateOfBirth, " +
				        "Address, Email, Mobile, Privilege, ScreenMessage, ValidFrom, " +
				        "ValidTo, RegisteredBy, RegisteredOn, LastUpdatedOn, " +
				        "MembershipStatus, SendSms, SendEmail, UsePrint, Block, " +
				        "SystemNotification, Phone " +
				        "FROM Members " +
				        "ORDER BY RegisteredOn DESC";

				    try (Connection cn = new DBConnection().getconnection();
				         PreparedStatement s = cn.prepareStatement(sql);
				         ResultSet rs = s.executeQuery()) {

				        while (rs.next()) {

				        	AcademicYearBean bb = new AcademicYearBean();

				            bb.setId(rs.getString("Id"));
				            bb.setTagId(rs.getString("TagId"));
				            bb.setAgency(rs.getString("Agency"));
				            bb.setCode(rs.getString("Code"));
				            bb.setPassword(rs.getString("Password"));
				            bb.setName(rs.getString("Name"));
				            bb.setDateOfBirth(rs.getString("DateOfBirth"));
				            bb.setAddress(rs.getString("Address"));
				            bb.setEmail(rs.getString("Email"));
				            bb.setMobile(rs.getString("Mobile"));
				            bb.setPrivilege(rs.getString("Privilege"));
				            bb.setScreenMessage(rs.getString("ScreenMessage"));
				            bb.setValidFrom(rs.getString("ValidFrom"));
				            bb.setValidTo(rs.getString("ValidTo"));
				            bb.setRegisteredBy(rs.getString("RegisteredBy"));
				            bb.setRegisteredOn(rs.getString("RegisteredOn"));
				            bb.setLastUpdatedOn(rs.getString("LastUpdatedOn"));
				            bb.setMembershipStatus(rs.getInt("MembershipStatus"));
				            bb.setSendSms(rs.getBoolean("SendSms"));
				            bb.setSendEmail(rs.getBoolean("SendEmail"));
				            bb.setUsePrint(rs.getBoolean("UsePrint"));
				            bb.setBlock(rs.getBoolean("Block"));
				            bb.setSystemNotification(rs.getBoolean("SystemNotification"));
				            bb.setPhone(rs.getString("Phone"));

				            members.add(bb);
				        }

				    } catch (SQLException e) {
				        log.error("Error retrieving last 10 Members records", e);
				    }

				    return members;
				}
				
}
