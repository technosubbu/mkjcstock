package com.mkjcstock.dao.quotation.quotationregister;

import java.io.File;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.quotation.register.QuotationRegisterBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.exception.DatabaseConnectionException;
import com.mkjcstock.utility.amount.scitonormal.NumberUtil;

public class QuotationRegisterDao {
	final static Logger log = LogManager.getLogger(QuotationRegisterDao.class);
		public QuotationRegisterBean createQuotation(QuotationRegisterBean bb) 
			{
			Connection c = null;
	        PreparedStatement ps = null;
	        QuotationRegisterBean createdBean = new QuotationRegisterBean();
	        try {
	            c = new DBConnection().getconnection(); // Get connection
                String sql = "insert into quotationregister(acadid,depid,romid,rpid,"
                		+ "quotationno,username,description,status,createdat,datevalue,filename,totalamount) "
                		+ "values(?,?,?,?,?,?,?,?,now(),?,?,?)";
	            ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); 
	            ps.setString(1, bb.getAcadid());
	            ps.setString(2, bb.getDepid());
	            ps.setString(3, bb.getRomid());
	            ps.setString(4, bb.getRpid());
	            ps.setString(5, bb.getQuotationno());
	            ps.setString(6, bb.getUsername());
	            ps.setString(7, bb.getDescription());
	            ps.setString(8, bb.getStatus());
	            ps.setString(9, bb.getDatevalue());
	            ps.setString(10, bb.getFilename());
	            ps.setString(11, bb.getTotalamount());
	            int affectedRows = ps.executeUpdate();
	            if (affectedRows == 0) {
	            log.error("Creating Quotation Register failed, no rows affected ");
	            }
	            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
	                if (generatedKeys.next()) {
	                    createdBean.setQureid(String.valueOf(generatedKeys.getInt(1))); 
	                    System.out.println("after in dao "+createdBean.getQureid());
	                } else {
	                   	log.error("Creating Quotation Register creation failed, no ID obtained.");
	                }
	            }
	          	} catch (SQLException e) {
	        		log.error("SQL Exception is "+e);
	        	} finally {
	              try {
	                if (ps != null) {
	                    ps.close();
	                }
	            } catch (SQLException e) {
	            	log.error(e.getMessage());
	            }
	            if (c != null) {
				    new DBConnection().closeConnection(c);
				  }
	        		}
	        return createdBean;
				}

			public QuotationRegisterBean getQuotationNumber(String depid,String quoteno){ 
			QuotationRegisterBean bbean = null; 
              try (Connection c = new DBConnection().getconnection(); 
	             PreparedStatement ps = c.prepareStatement("select depid,quotationno from quotationregister"
	             		+ " where depid=? and quotationno=?")) {
	            ps.setString(1, depid);
	            ps.setString(2, quoteno);
	           
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) { 
	                    bbean = new QuotationRegisterBean();
	                    bbean.setQuotationno(rs.getString("quotationno"));
	                    }
	                }
	        } catch (SQLException e) {
	            log.error("Database error during creating quotation number retrieval for '" + quoteno + "': "+e);
	        }
	        return bbean; 
	    }
		
		public QuotationRegisterBean getQuotationNumberDetails(String qureid)  
				{
				QuotationRegisterBean bbean = null; 
					try (Connection c = new DBConnection().getconnection(); 
							PreparedStatement ps = c.prepareStatement("select q.filename,d.depcode from quotationregister as q "
	             		+ "join departmenttype as d on d.depid=q.depid where q.qureid=? ")) {
	            ps.setString(1, qureid);	                       
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) { 
	                    bbean = new QuotationRegisterBean();
	                    bbean.setFilename(rs.getString("q.filename"));
	                    bbean.setDepcode(rs.getString("d.depcode"));
	                    }
	                }
	        } catch (SQLException e) {
	            log.error("Database error during getting quotation details retrieval for '" + qureid + "': "+e);
	        } return bbean; 
	    }
		
		public List<QuotationRegisterBean> getAllQuotationNumberlist(QuotationRegisterBean bb) {
		    List<QuotationRegisterBean> baseClasses = new ArrayList<>();
	        StringBuilder sqlBuilder = new StringBuilder("select q.qureid,q.acadid,q.depid,q.romid,"
	        		+ "q.rpid,q.quotationno as quoteno,q.totalamount as totamt,q.username,q.description,"
	        		+ "q.status,r.roomnumber as roomnumber,rp.roompurpose as purposeofroom,d.depcode,q.filename,"
	        		+ "q.createdat,q.datevalue,q.filename,d.departmentname as departmentname,a.academicyear as academicyear "
	        		+ " from quotationregister as q join purposeofroom as rp on rp.rpid=q.rpid "
	        		+ "join room as r on r.romid=q.romid join departmenttype as d on d.depid=q.depid "
	        		+ "join academicyear as a on a.acadid=q.acadid");
	        List<String> conditions = new ArrayList<>();
	        List<Object> parameters = new ArrayList<>();
	        if (bb != null) {
	            if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	                conditions.add("q.qureid = ?");
	                parameters.add(bb.getQureid());
	            }
	            if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	                conditions.add("q.acadid = ?");
	                parameters.add(bb.getAcadid());
	            }
	            if (bb.getRomid() != null && !bb.getRomid().isEmpty()) {
	                conditions.add("q.romid = ?");
	                parameters.add(bb.getRomid());
	            }
	            if (bb.getRpid() != null && !bb.getRpid().isEmpty()) {
	                conditions.add("q.rpid = ?");
	                parameters.add(bb.getRpid());
	            }
	            if (bb.getQuotationno() != null && !bb.getQuotationno().isEmpty()) {
	                conditions.add("q.quotationno = ?");
	                parameters.add(bb.getQuotationno());
	            }
	            if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
	                conditions.add("q.status = ?"); 
	                parameters.add(bb.getStatus()); 
	            }
	            if(bb.getAcademystatus()!=null && !bb.getAcademystatus().isEmpty()) {
	            	conditions.add("a.status = ?"); 
		            parameters.add(bb.getAcademystatus()); 
	            }
	            if(bb.getDepid()!=null && !bb.getDepid().isEmpty()) {
           	   	 conditions.add("q.depid = ?"); 
	                parameters.add(bb.getDepid()); 
	            }
	            }

	        	if (!conditions.isEmpty()) {
	        		sqlBuilder.append(" where ").append(String.join(" and ", conditions));
	        		//System.out.println("Final SQL: " + sqlBuilder.toString());
	        		//System.out.println("Parameters: " + parameters);
	        	}
	        try (Connection cn = new DBConnection().getconnection();
	             PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {
	            for (int i = 0; i < parameters.size(); i++) {
	                s.setObject(i + 1, parameters.get(i));
	            }
	            try (ResultSet rs = s.executeQuery()) {
	                while (rs.next()) {
	                	QuotationRegisterBean currentBb = new QuotationRegisterBean();
	                	currentBb.setQureid(rs.getString("qureid"));
	                	currentBb.setAcadid(rs.getString("q.acadid"));
	                	currentBb.setDepid(rs.getString("q.depid"));
	                    currentBb.setRomid(rs.getString("q.romid"));
	                    currentBb.setRpid(rs.getString("q.rpid"));
	                    currentBb.setQuotationno(rs.getString("quoteno"));
	                    currentBb.setRoompurpose(rs.getString("purposeofroom"));
	                    currentBb.setRoomnumber(rs.getString("roomnumber"));
	                    currentBb.setDepartment(rs.getString("departmentname"));
	                    currentBb.setAcademicyear(rs.getString("academicyear"));
	                    currentBb.setDescription(rs.getString("q.description"));
	                    currentBb.setUsername(rs.getString("q.username"));
	                    currentBb.setStatus(rs.getString("q.status"));
	                    currentBb.setDepcode(rs.getString("d.depcode"));
	                    currentBb.setFilename(rs.getString("q.filename"));
	                    BigDecimal amount = rs.getBigDecimal("totamt");
	                    String formatted = NumberUtil.toIndianFormat(amount);
	                    currentBb.setTotalamount(String.valueOf("Rs."+formatted));
	                    currentBb.setDatevalue(rs.getString("q.datevalue"));
	                    currentBb.setFilename(rs.getString("q.filename"));
	                    baseClasses.add(currentBb);
	                }
	            }
	        } catch (SQLException e) {
	            log.error("Error retrieving Creating Quotation Register with complete list(filter applied): " + e.getMessage());
	        }
	        return baseClasses;
	    	}
					
		public List<QuotationRegisterBean> getAllQuotationRegisterDetailslist(QuotationRegisterBean bb) {

		    List<QuotationRegisterBean> baseClasses = new ArrayList<>();

		    StringBuilder sqlBuilder = new StringBuilder(
		        "select q.qureid, q.acadid, q.depid, q.romid, q.rpid, " +
		        "q.quotationno as quoteno, q.totalamount as totamt, q.username, " +
		        "q.description, q.status, r.roomnumber as roomnumber, " +
		        "rp.roompurpose as purposeofroom, d.depcode, q.filename, " +
		        "q.createdat, q.datevalue, d.departmentname as departmentname, " +
		        "a.academicyear as academicyear " +
		        "from quotationregister as q " +
		        "join purposeofroom as rp on rp.rpid = q.rpid " +
		        "join room as r on r.romid = q.romid " +
		        "join departmenttype as d on d.depid = q.depid " +
		        "join academicyear as a on a.acadid = q.acadid " +
		        "where q.status in (?, ?, ?)"
		    );

		    List<String> conditions = new ArrayList<>();
		    List<Object> parameters = new ArrayList<>(
		        Arrays.asList("request", "approved", "rejected")
		    );

		    if (bb != null) {
		        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
		            conditions.add("q.qureid = ?");
		            parameters.add(bb.getQureid());
		        }
		        if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
		            conditions.add("q.acadid = ?");
		            parameters.add(bb.getAcadid());
		        }
		        if (bb.getRomid() != null && !bb.getRomid().isEmpty()) {
		            conditions.add("q.romid = ?");
		            parameters.add(bb.getRomid());
		        }
		        if (bb.getRpid() != null && !bb.getRpid().isEmpty()) {
		            conditions.add("q.rpid = ?");
		            parameters.add(bb.getRpid());
		        }
		        if (bb.getQuotationno() != null && !bb.getQuotationno().isEmpty()) {
		            conditions.add("q.quotationno = ?");
		            parameters.add(bb.getQuotationno());
		        }
		        if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
		            conditions.add("q.status = ?");
		            parameters.add(bb.getStatus());
		        }
		        if (bb.getAcademystatus() != null
		                && !bb.getAcademystatus().isEmpty()) {
		            conditions.add("a.status = ?");
		            parameters.add(bb.getAcademystatus());
		        }
		        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
		            conditions.add("q.depid = ?");
		            parameters.add(bb.getDepid());
		        }
		    }

		    if (!conditions.isEmpty()) {
		        sqlBuilder.append(" and ")
		                  .append(String.join(" and ", conditions));
		    }

		    // Request rows first; approved and rejected rows follow in status order.
		    sqlBuilder.append(
		        " order by case when q.status = 'request' then 0 else 1 end asc, " +
		        "q.status asc"
		    );

		    try (Connection cn = new DBConnection().getconnection();
		         PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {

		        for (int i = 0; i < parameters.size(); i++) {
		            s.setObject(i + 1, parameters.get(i));
		        }

		        try (ResultSet rs = s.executeQuery()) {
		            while (rs.next()) {
		                QuotationRegisterBean currentBb = new QuotationRegisterBean();

		                currentBb.setQureid(rs.getString("qureid"));
		                currentBb.setAcadid(rs.getString("acadid"));
		                currentBb.setDepid(rs.getString("depid"));
		                currentBb.setRomid(rs.getString("romid"));
		                currentBb.setRpid(rs.getString("rpid"));
		                currentBb.setQuotationno(rs.getString("quoteno"));
		                currentBb.setRoompurpose(rs.getString("purposeofroom"));
		                currentBb.setRoomnumber(rs.getString("roomnumber"));
		                currentBb.setDepartment(rs.getString("departmentname"));
		                currentBb.setAcademicyear(rs.getString("academicyear"));
		                currentBb.setDescription(rs.getString("description"));
		                currentBb.setUsername(rs.getString("username"));
		                currentBb.setStatus(rs.getString("status"));
		                currentBb.setDepcode(rs.getString("depcode"));
		                currentBb.setFilename(rs.getString("filename"));

		                BigDecimal amount = rs.getBigDecimal("totamt");
		                String formatted = NumberUtil.toIndianFormat(amount);
		                currentBb.setTotalamount(String.valueOf("Rs." + formatted));

		                currentBb.setDatevalue(rs.getString("datevalue"));
		                baseClasses.add(currentBb);
		            }
		        }
		    } catch (SQLException e) {
		        log.error(
		            "Error retrieving quotation register list with filters applied.",
		            e
		        );
		    }

		    return baseClasses;
		}
		
				public boolean updateQuotationDetails(QuotationRegisterBean cb) {
					
					Connection c = null;
					PreparedStatement ps = null;
					boolean updateSuccessfulm = false;
					String qureid = cb.getQureid();
					QuotationRegisterBean sbean = null;
					try {
						sbean = new QuotationRegisterBean();
						c = new DBConnection().getconnection();
						
						ps = c.prepareStatement("update quotationregister set datevalue=?,totalamount=?,description=? where qureid=?");
						c.setAutoCommit(false);
						ps.setString(1, cb.getDatevalue());
						ps.setString(2, cb.getTotalamount());
						ps.setString(3, cb.getDescription());
						ps.setString(4, qureid);
						
						int rowsAffected=ps.executeUpdate();
						if (rowsAffected > 0) {
							System.out.println("updation complete ");
							updateSuccessfulm=true;
							c.commit();
							sbean.setQureid(cb.getQureid());
							}
						else {
			                c.rollback(); 
			                updateSuccessfulm=false;
			                 }
					} catch (SQLException e) {
			            log.error("SQL Error during Quotation Register details update id: " + qureid, e);
			            try {
			                if (c != null && !c.isClosed()) {
			                    log.info("Attempting rollback for Quotation Register id details: " + qureid);
			                    c.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("Error during rollback for Quotation Register details id: " + qureid, rollbackEx);
			            }
			            throw new DatabaseConnectionException("Database error occurred while updating "
			            		+ "Quotation Register details for ID: " + qureid, e);
						}finally {
						      new DBConnection().closeConnection(c);
					    }
					return updateSuccessfulm;
					}
						
					/*
					 * public boolean deleteQuotationRegister(QuotationRegisterBean sb) { boolean
					 * deletionSuccessful = false; // Initialize status to false Connection
					 * connection = new DBConnection().getconnection(); String qureid =
					 * sb.getQureid(); int rowsAffected = 0;
					 * 
					 * // Basic validation for the ID if (qureid == null || qureid.trim().isEmpty())
					 * { log.
					 * warn("DAO: Attempt to delete Quotation Register with null or empty ID. Returning false."
					 * ); // No exception thrown, just log and return false return false; }
					 * 
					 * // Use try-with-resources for automatic closing of Connection and
					 * PreparedStatement try ( PreparedStatement ps =
					 * connection.prepareStatement("delete from quotationregister where qureid=?"))
					 * {
					 * 
					 * connection.setAutoCommit(false); // Start transaction
					 * 
					 * ps.setString(1, qureid); rowsAffected = ps.executeUpdate(); // Execute delete
					 * 
					 * if (rowsAffected > 0) { connection.commit(); // Commit transaction if
					 * successful log.info("DAO: Successfully deleted Quotation Register with ID: "
					 * + qureid); deletionSuccessful = true; // Set flag to true on success } else {
					 * connection.rollback(); // Rollback if no rows were affected (ID not found)
					 * log.warn("DAO: No Quotation Register with ID: " + qureid + " for deletion. "
					 * + "Rolling back and returning false."); // deletionSuccessful remains false }
					 * 
					 * } catch (SQLException e) { // Log the SQL exception details log.
					 * error("DAO: Database error during deletion of Quotation Register with ID: " +
					 * qureid + ". Error: " + e.getMessage(), e); try { // Attempt rollback on error
					 * if (e.getSQLState() != null && connection != null &&
					 * !connection.getAutoCommit()) { connection.rollback(); } } catch (SQLException
					 * rollbackEx) { log.
					 * error("DAO: Error during rollback after failed deletion of Quotation Register with ID: "
					 * + qureid + ". Error: " + rollbackEx.getMessage(), rollbackEx); } //
					 * deletionSuccessful remains false } catch (Exception e) { // Catch any other
					 * unexpected exceptions log.
					 * error("DAO: An unexpected error occurred while deleting Quotation Register with ID: "
					 * + qureid + ". Error: " + e.getMessage(), e); // deletionSuccessful remains
					 * false } return deletionSuccessful; // Return the final status }
					 */

				public boolean deleteQuotationRegister(QuotationRegisterBean sb) {
				    boolean deletionSuccessful = false;
				    String qureid = sb.getQureid();
				    String depcode=sb.getDepcode();		    
				    String filename = sb.getFilename();
				    
				    // Base storage path matching your configuration
				    final String UPLOAD_DIR = "/opt/stockerp/quotationrequirement/";

				    if (qureid == null || qureid.trim().isEmpty()) {
				        log.warn("DAO: Attempt to delete Quotation Register with null or empty ID. Returning false.");
				        return false;
				    }
				    // Step 1: Handle physical file deletion first while data exists
				    if (filename != null && !filename.trim().isEmpty() && depcode != null && !depcode.trim().isEmpty()) {
				        try {
				            File fileToDelete = new File(UPLOAD_DIR + depcode + File.separator + filename);
				            if (fileToDelete.exists()) {
				                if (fileToDelete.delete()) {
				                    log.info("DAO: Associated file deleted successfully from storage: " + fileToDelete.getAbsolutePath());
				                } else {
				                    log.error("DAO: Failed to delete physical file: " + fileToDelete.getAbsolutePath());
				                }
				            } else {
				                log.warn("DAO: Physical file not found on disk, continuing with database record deletion: " + fileToDelete.getAbsolutePath());
				            }
				        } catch (Exception e) {
				            log.error("DAO: Error trying to delete physical file: " + e.getMessage(), e);
				        }
				    }
				    // Step 2: Perform the database row deletion (Connection is inside try-with-resources to prevent memory leaks)
				    try (Connection connection = new DBConnection().getconnection();
				    		PreparedStatement ps = connection.prepareStatement("delete from quotationregister where qureid=?")) {
				        connection.setAutoCommit(false); // Start transaction
				        ps.setString(1, qureid);
				        int rowsAffected = ps.executeUpdate(); // Execute delete
				        if (rowsAffected > 0) {
				            connection.commit(); // Commit transaction if successful
				            log.info("DAO: Successfully deleted Quotation Register with ID: " + qureid);
				            deletionSuccessful = true;
				        } else {
				            connection.rollback(); 
				            log.warn("DAO: No Quotation Register row found with ID " + qureid + " for deletion. Rolling back.");
				        }
				    } catch (SQLException e) {
				        log.error("DAO: Database error during deletion of Quotation Register with ID: " + qureid + ". Error: " + e.getMessage(), e);
				    } catch (Exception e) {
				        log.error("DAO: An unexpected error occurred while deleting Quotation Register with ID: " + qureid + ". Error: " + e.getMessage(), e);
				    }
				    
				    return deletionSuccessful;
				}
				
				public boolean deleteQuotationRegisterUser(QuotationRegisterBean sb) {
				    boolean deletionSuccessful = false;
				    String qureid = sb.getQureid();
				    String depcode=sb.getDepcode();		    
				    String filename = sb.getFilename();
				    // Base storage path matching your configuration
				    final String UPLOAD_DIR = "/opt/stockerp/quotationrequirement/";

				    if (qureid == null || qureid.trim().isEmpty()) {
				        log.warn("DAO: Attempt to delete Quotation Register with null or empty ID. Returning false.");
				        return false;
				    }
				    // Step 1: Handle physical file deletion first while data exists
				    if (filename != null && !filename.trim().isEmpty() && depcode != null && !depcode.trim().isEmpty()) {
				        try {
				            File fileToDelete = new File(UPLOAD_DIR + depcode + File.separator + filename);
				            if (fileToDelete.exists()) {
				                if (fileToDelete.delete()) {
				                    log.info("DAO: Associated file deleted successfully from storage: " + fileToDelete.getAbsolutePath());
				                } else {
				                    log.error("DAO: Failed to delete physical file: " + fileToDelete.getAbsolutePath());
				                }
				            } else {
				                log.warn("DAO: Physical file not found on disk, continuing with database record deletion: " + fileToDelete.getAbsolutePath());
				            }
				        } catch (Exception e) {
				            log.error("DAO: Error trying to delete physical file: " + e.getMessage(), e);
				            // We continue anyway so database cleanup isn't blocked by OS filesystem anomalies
				        }
				    }
				    // Step 2: Perform the database row deletion (Connection is inside try-with-resources to prevent memory leaks)
				    try (Connection connection = new DBConnection().getconnection();
				    		PreparedStatement ps = connection.prepareStatement("delete from quotationregister where qureid=? and status=?")) {
				        connection.setAutoCommit(false); // Start transaction
				        ps.setString(1, qureid);
				        ps.setString(2, "submitted");
				        int rowsAffected = ps.executeUpdate(); // Execute delete
				        if (rowsAffected > 0) {
				            connection.commit(); // Commit transaction if successful
				            log.info("DAO: Successfully deleted Quotation Register with ID: " + qureid);
				            deletionSuccessful = true;
				        } else {
				            connection.rollback(); 
				            log.warn("DAO: No Quotation Register row found with ID " + qureid + " for deletion. Rolling back.");
				        }
				    } catch (SQLException e) {
				        log.error("DAO: Database error during deletion of Quotation Register with ID: " + qureid + ". Error: " + e.getMessage(), e);
				    } catch (Exception e) {
				        log.error("DAO: An unexpected error occurred while deleting Quotation Register with ID: " + qureid + ". Error: " + e.getMessage(), e);
				    }
				    
				    return deletionSuccessful;
				}
				
				public QuotationRegisterBean getQuoteIncre(QuotationRegisterBean inputBean) {
				    
				    QuotationRegisterBean resultBean = new QuotationRegisterBean();
				    String query = "select depcode, departmentname " +
				                   "from departmenttype " +
				                   "where depid = ?";
				    try (Connection cn = new DBConnection().getconnection();
				         PreparedStatement ps = cn.prepareStatement(query)) {

				        ps.setString(1, inputBean.getDepid());

				        try (ResultSet rs = ps.executeQuery()) {
				            if (rs.next()) {
				                String depCode = rs.getString("depcode");  
				                String depName = rs.getString("departmentname");

				                resultBean.setDepcode(depCode);
				                resultBean.setDepartment(depName);

				                // Added 'Q' to the prefix variable for easier reuse
				                String prefix = depCode + "Q"; 

				                String quoteNoQuery =
				                        "select quotationno " +
				                        "from quotationregister " +
				                        "where quotationno like ? " +
				                        "order by cast(substring(quotationno, length(?) + 1) as unsigned) desc " +
				                        "limit 1";
				                        
				                try (PreparedStatement ps1 = cn.prepareStatement(quoteNoQuery)) {
				                    ps1.setString(1, prefix + "%"); // Matches DEPCODEQ%
				                    ps1.setString(2, prefix);      // Strips DEPCODEQ to sort properly

				                    try (ResultSet rs1 = ps1.executeQuery()) {
				                        if (rs1.next()) {
				                            String lastCode = rs1.getString("quotationno");
				                            // Substring starts after "DEPCODEQ"
				                            String numberPart = lastCode.substring(prefix.length());
				                            int number;
				                            try {
				                                number = Integer.parseInt(numberPart) + 1;
				                            } catch (NumberFormatException e) {
				                                number = 1; 
				                            }
				                            resultBean.setQuotationno(prefix + number);
				                        } else {
				                            resultBean.setQuotationno(prefix + "1");
				                        }
				                    }
				                }
				            }
				        }
				    } catch (SQLException e) {
				        e.printStackTrace();
				    }
				    return resultBean;
				}	

public QuotationRegisterBean updateQuotationAttachment(QuotationRegisterBean bb) 
{
Connection c = null;
PreparedStatement ps = null;
QuotationRegisterBean createdBean = new QuotationRegisterBean();
try {
		String qureid=bb.getQureid();
	 	String depcode=bb.getDepcode();		    
	    String filename = bb.getOldfilename();
	    
	    // Base storage path matching your configuration
	    final String UPLOAD_DIR = "/opt/stockerp/quotationrequirement/";

	    // Step 1: Handle physical file deletion first while data exists
	    if (filename != null && !filename.trim().isEmpty() && depcode != null && !depcode.trim().isEmpty()) {
	        try {
	            File fileToDelete = new File(UPLOAD_DIR + depcode + File.separator + filename);
	            if (fileToDelete.exists()) {
	                if (fileToDelete.delete()) {
	                    log.info("DAO: Associated file deleted successfully from storage: " + fileToDelete.getAbsolutePath());
	                } else {
	                    log.error("DAO: Failed to delete physical file: " + fileToDelete.getAbsolutePath());
	                }
	            } else {
	                log.warn("DAO: Physical file not found on disk, continuing with database record deletion: " + fileToDelete.getAbsolutePath());
	            }
	        } catch (Exception e) {
	            log.error("DAO: Error trying to delete physical file: " + e.getMessage(), e);
	        }
	    }
	
    c = new DBConnection().getconnection(); 
    
    ps = c.prepareStatement("update quotationregister set filename=? where qureid=?");
    
	c.setAutoCommit(false);
	ps.setString(1, bb.getFilename());
	ps.setString(2, bb.getQureid());
       
	int rowsAffected=ps.executeUpdate();
	if (rowsAffected > 0) {
		c.commit();
		createdBean.setQureid(bb.getQureid());
		}
	else {
        c.rollback(); 
         }
   } catch (SQLException e) {
		log.error("SQL Exception is "+e);
	} finally {
    
    try {
        if (ps != null) {
            ps.close();
        }
    } catch (SQLException e) {
    	log.error(e.getMessage());
    }
    if (c != null) {
	    
	    new DBConnection().closeConnection(c);
	  }
		}
return createdBean;
	}

public Map<String, Long> getQuotationStatusCounts() {
    Map<String, Long> counts = new LinkedHashMap<>();
    String sql = """
        SELECT status, COUNT(*) AS status_count
        FROM quotationregister
        WHERE status IN (?, ?, ?, ?)
        GROUP BY status
        """;
    try (Connection cn = new DBConnection().getconnection();
         PreparedStatement ps = cn.prepareStatement(sql)) {
        ps.setString(1, "submitted");
        ps.setString(2, "request");
        ps.setString(3, "rejected");
        ps.setString(4, "approved");
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                counts.put(rs.getString("status"), rs.getLong("status_count"));
            }
        }
    } catch (SQLException e) {
        log.error("Error retrieving quotation status counts: " + e.getMessage(), e);
    }
    return counts;
}

public boolean updateQuotationStatusDetails(QuotationRegisterBean cb) {
    String qureid = cb.getQureid();
    String newStatus = cb.getStatus();

    String currentStatusSql =
            "select status from quotationregister where qureid=? for update";
    String updateSql =
            "update quotationregister set status=? where qureid=?";

    try (Connection c = new DBConnection().getconnection()) {
        c.setAutoCommit(false);

        try (PreparedStatement select = c.prepareStatement(currentStatusSql)) {
            select.setString(1, qureid);

            try (ResultSet rs = select.executeQuery()) {
                if (!rs.next()) {
                    c.rollback();
                    return false; // quotation not found
                }

                String currentStatus = rs.getString("status");
                boolean allowed =
                        ("submitted".equalsIgnoreCase(currentStatus)
                                && "request".equalsIgnoreCase(newStatus))

                        || ("request".equalsIgnoreCase(currentStatus)
                                && ("approved".equalsIgnoreCase(newStatus)
                                    || "rejected".equalsIgnoreCase(newStatus)
                                    || "submitted".equalsIgnoreCase(newStatus)))

                        || (("approved".equalsIgnoreCase(currentStatus)
                                || "rejected".equalsIgnoreCase(currentStatus))
                                && "request".equalsIgnoreCase(newStatus));

                if (!allowed) {
                    c.rollback();
                    return false; // invalid transition
                }
            }
        }

        try (PreparedStatement update = c.prepareStatement(updateSql)) {
            update.setString(1, newStatus);
            update.setString(2, qureid);

            if (update.executeUpdate() == 0) {
                c.rollback();
                return false;
            }
        }

        c.commit();
        return true;
    } catch (SQLException e) {
        log.error("SQL error updating quotation status for ID: " + qureid, e);
        throw new DatabaseConnectionException(
                "Database error occurred while updating quotation status for ID: " + qureid,
                e);
    }
}
}