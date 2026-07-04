package com.mkjcstock.dao.quotation.quoatepreparation;

import java.io.File;
import java.math.BigDecimal;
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
import com.mkjcstock.utility.amount.scitonormal.NumberUtil;
import com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean;

public class QuotationPreparationDao {
	
	final static Logger log = LogManager.getLogger(QuotationPreparationDao.class);

	public List<QuotationPreparationBean> createPreparationBatch(List<QuotationPreparationBean> beanList) throws SQLException {
        Connection c = null;
        PreparedStatement ps = null;
        PreparedStatement ps1 = null;
        ResultSet generatedKeys = null;
        
        List<QuotationPreparationBean> processedBeans = new ArrayList<>();
        
        try {
            c = new DBConnection().getconnection();
            c.setAutoCommit(false); // --- START DATABASE TRANSACTION ---

            // --- 1. INSERT THE MASTER RECORD EXACTLY ONCE ---
            QuotationPreparationBean masterBean = beanList.get(0);

            String sql = "insert into quotepreparation(qureid,acadid,asusdeid,iadpid,depid,"
                       + "genitemid,totalquantity,unitprice,totalamount,description,"
                       + "status,username,createdat) "
                       + "values(?,?,?,?,?,?,?,?,?,?,?,?,now())";
                       
            ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, masterBean.getQureid());
            ps.setString(2, masterBean.getAcadid());
            ps.setString(3, masterBean.getAsusdeid());
            ps.setString(4, masterBean.getIadpid());
            ps.setString(5, masterBean.getDepid());
            ps.setString(6, masterBean.getGenitemid());
            ps.setString(7, masterBean.getTotalquantity());
            ps.setString(8, masterBean.getUnitprice());
            ps.setString(9, masterBean.getTotalamount());
            ps.setString(10, masterBean.getDescription());
            ps.setString(11, masterBean.getStatus());
            ps.setString(12, masterBean.getUsername());

            int affectedRows = ps.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Failed to insert master quotation record, no rows affected.");
            }

            // Extract the unique master auto-increment identity value
            String sharedQupreid = "";
            generatedKeys = ps.getGeneratedKeys();
            if (generatedKeys.next()) {
                sharedQupreid = String.valueOf(generatedKeys.getInt(1));
            } else {
                throw new SQLException("Failed to obtain master auto-increment identity value (qupre).");
            }

            // --- 2. LOOP & BATCH INSERT PROPERTIES TO THE CHILD TABLE ---
            String sql1 = "insert into quoteprepitemprop(qupre,qureid,genitemid,iadpid,prosid,propvalue,gitpid) "
                        + "values(?,?,?,?,?,?,?)";
            ps1 = c.prepareStatement(sql1);

            for (QuotationPreparationBean bb : beanList) {
                ps1.setString(1, sharedQupreid); // Force every property item row to use the single master parent ID
                ps1.setString(2, bb.getQureid());
                ps1.setString(3, bb.getGenitemid());
                ps1.setString(4, bb.getIadpid());
                ps1.setString(5, bb.getProsid());
                ps1.setString(6, bb.getPropvalue());
                ps1.setString(7, bb.getGitpid());

                int affectedRows1 = ps1.executeUpdate();
                if (affectedRows1 == 0) {
                    throw new SQLException("Failed to insert child property item details row.");
                }

                // Construct mapping metadata bean to return to servlet
                QuotationPreparationBean createdBean = new QuotationPreparationBean();
                createdBean.setQupreid(sharedQupreid);
                createdBean.setQureid(bb.getQureid());
                processedBeans.add(createdBean);
                
                ps1.clearParameters(); // Clean up parameters for the next property iteration
            }

            // --- 3. COMMIT ALL DATA AT ONCE ON SUCCESS ---
            c.commit();
            log.info("Transaction successfully committed to Database. 1 Master and " + processedBeans.size() + " Child rows created.");
            return processedBeans;

        } catch (SQLException e) {
            // Roll back the entire transaction if anything fails to ensure data consistency
            if (c != null) {
                try {
                    log.error("Transaction execution caught an error. Initiating system state rollback...");
                    c.rollback();
                } catch (SQLException rollbackEx) {
                    log.error("Critical Failure: System rollback operation failed: " + rollbackEx.getMessage());
                }
            }
            log.error("SQL operational failure inside DAO processing batch layer: " + e.getMessage(), e);
            throw e;
        } finally {
            // Close open resources safely to avoid connection leaks
            if (generatedKeys != null) { try { generatedKeys.close(); } catch (SQLException e) { log.error(e); } }
            if (ps != null) { try { ps.close(); } catch (SQLException e) { log.error(e); } }
            if (ps1 != null) { try { ps1.close(); } catch (SQLException e) { log.error(e); } }
            if (c != null) {
                try {
                    c.setAutoCommit(true); // Reset connection to default state
                    new DBConnection().closeConnection(c);
                } catch (Exception e) {
                    log.error("Failed to release database connection safely: " + e.getMessage());
                }
            }
        }
    }

		public QuotationPreparationBean getQuotationNumber(String depid,String quoteno)  { 
			QuotationPreparationBean bbean = null; 
              try (Connection c = new DBConnection().getconnection(); 
	             PreparedStatement ps = c.prepareStatement("select depid,quotationno from quotationregister"
	             		+ " where depid=? and quotationno=?")) {
	            ps.setString(1, depid);
	            ps.setString(2, quoteno);
	           
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) { 
	                    bbean = new QuotationPreparationBean();
	                    bbean.setQuotationno(rs.getString("quotationno"));
	                    }
	                }
	        } catch (SQLException e) {
	            log.error("Database error during creating quotation number retrieval for '" + quoteno + "': "+e);
	        }
	        return bbean; 
	    }
		
		public QuotationPreparationBean getQuotationNumberDetails(String qureid)  { 
			QuotationPreparationBean bbean = null; 
              try (Connection c = new DBConnection().getconnection(); 
	             PreparedStatement ps = c.prepareStatement("select q.filename,d.depcode from quotationregister as q "
	             		+ "join departmenttype as d on d.depid=q.depid where q.qureid=? ")) {
	            ps.setString(1, qureid);
	                       
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) { 
	                    bbean = new QuotationPreparationBean();
	                    bbean.setFilename(rs.getString("q.filename"));
	                    bbean.setDepcode(rs.getString("d.depcode"));
	                    }
	                }
	        } catch (SQLException e) {
	            log.error("Database error during getting quotation details retrieval for '" + qureid + "': "+e);
	        }
	        return bbean; 
	    }
		
		public List<QuotationPreparationBean> getAllQuotePreparationNumberlist(QuotationPreparationBean bb) {
		    List<QuotationPreparationBean> baseClasses = new ArrayList<>();
		    
		    // Kept the base query clean of the WHERE clause for dynamic building
		    StringBuilder sqlBuilder = new StringBuilder(
		        "SELECT qp.qupre AS quote_prep_id, qp.datevalue AS prep_date, qp.acadid AS acadid, " // Added explicit aliases for safety
		      + "qp.totalquantity AS quantity, qp.unitprice AS unit_price, qp.totalamount AS line_total, "
		      + "qp.username AS prepared_by, qp.description AS prep_description, qp.status AS prep_status, "
		      + "qp.depid AS depid, qp.genitemid AS genitemid, ac.academicyear AS academic_year, d.departmentname AS department_name, "
		      + "gi.genitem AS item_name, gi.photo AS item_photo, "
		      + "GROUP_CONCAT(qpp.propvalue SEPARATOR ', ') AS item_properties " 
		      + "FROM quotepreparation AS qp "
		      + "INNER JOIN academicyear AS ac ON qp.acadid = ac.acadid "
		      + "INNER JOIN departmenttype AS d ON qp.depid = d.depid "
		      + "INNER JOIN assitemsettodept AS a ON qp.iadpid = a.iadpid "
		      + "INNER JOIN genericitem AS gi ON qp.genitemid = gi.genitemid "
		      + "LEFT JOIN quotationregister AS qr ON qp.qureid = qr.qureid "
		      + "LEFT JOIN quoteprepitemprop AS qpp ON qp.qupre = qpp.qupre"
		    );
		    
		    List<String> conditions = new ArrayList<>();
		    List<Object> parameters = new ArrayList<>();

		    // Logical fix: default to showing unassigned quotes unless a specific target is provided
		    boolean hasQureFilter = bb != null && (
		        (bb.getQuotationno() != null && !bb.getQuotationno().isEmpty()) || 
		        (bb.getQureid() != null && !bb.getQureid().isEmpty())
		    );

		    if (!hasQureFilter) {
		        conditions.add("qp.qureid IS NULL");
		    }

		    if (bb != null) {
		        if (bb.getQupreid() != null && !bb.getQupreid().isEmpty()) {
		            conditions.add("qp.qupre = ?");
		            parameters.add(bb.getQupreid());
		        }
		        if (bb.getDatevalue() != null && !bb.getDatevalue().isEmpty()) {
		            conditions.add("qp.datevalue = ?");
		            parameters.add(bb.getDatevalue());
		        }
		        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
		            conditions.add("qp.depid = ?");
		            parameters.add(bb.getDepid());
		        }
		        if (bb.getQuotationno() != null && !bb.getQuotationno().isEmpty()) {
		            conditions.add("qr.quotationno = ?");
		            parameters.add(bb.getQuotationno());
		        }
		        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
		            conditions.add("qr.qureid = ?"); 
		            parameters.add(bb.getQureid()); 
		        }
		    }

		    // Build the WHERE clause gracefully
		    if (!conditions.isEmpty()) {
		        sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions));
		    }

		    // Explicit structural grouping requirements
		    sqlBuilder.append(" GROUP BY qp.qupre, qp.datevalue, qp.acadid, qp.totalquantity, qp.unitprice, "
		                    + "qp.totalamount, qp.username, qp.description, qp.status, qp.depid, qp.genitemid, "
		                    + "ac.academicyear, d.departmentname, gi.genitem, gi.photo");

		    try (Connection cn = new DBConnection().getconnection();
		         PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {

		        for (int i = 0; i < parameters.size(); i++) {
		            s.setObject(i + 1, parameters.get(i));
		        }
		        
		        try (ResultSet rs = s.executeQuery()) {
		            while (rs.next()) {
		                QuotationPreparationBean currentBb = new QuotationPreparationBean();
		                
		                currentBb.setAcadid(rs.getString("acadid"));
		                currentBb.setDepid(rs.getString("depid"));
		                currentBb.setQupreid(rs.getString("quote_prep_id"));
		                currentBb.setGenitemproperty(rs.getString("item_properties"));
		                currentBb.setDepartmenttype(rs.getString("department_name"));
		                currentBb.setGenitemid(rs.getString("genitemid"));
		                currentBb.setGenitemname(rs.getString("item_name"));
		                currentBb.setAcademicyear(rs.getString("academic_year"));
		                currentBb.setDatevalue(rs.getString("prep_date"));
		                currentBb.setDescription(rs.getString("prep_description"));
		                currentBb.setUsername(rs.getString("prepared_by"));
		                currentBb.setStatus(rs.getString("prep_status"));
		                
		                currentBb.setTotalamount(NumberUtil.toRsString(rs.getBigDecimal("line_total")));
		                currentBb.setUnitprice(NumberUtil.toRsString(rs.getBigDecimal("unit_price")));
		                currentBb.setTotalquantity(rs.getString("quantity"));
		                
		                baseClasses.add(currentBb);
		            }
		        }
		    } catch (SQLException e) {
		        log.error("Error retrieving Quotation Preparation list: " + e.getMessage(), e);
		    }
		    return baseClasses;
		}
									
				public boolean updateQuotationDetails(QuotationPreparationBean cb) {
					
					Connection c = null;
					PreparedStatement ps = null;
					boolean updateSuccessfulm = false;
					String qureid = cb.getQureid();
					QuotationPreparationBean sbean = null;
					try {
						sbean = new QuotationPreparationBean();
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
					 * public boolean deleteQuotationRegister(QuotationPreparationBean sb) { boolean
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

				public boolean deleteQuotationRegister(QuotationPreparationBean sb) {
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
				         PreparedStatement ps = connection.prepareStatement("delete from quotationregister where qureid=?")) {

				        connection.setAutoCommit(false); // Start transaction

				        ps.setString(1, qureid);
				        int rowsAffected = ps.executeUpdate(); // Execute delete

				        if (rowsAffected > 0) {
				            connection.commit(); // Commit transaction if successful
				            log.info("DAO: Successfully deleted Quotation Register with ID: " + qureid);
				            deletionSuccessful = true;
				        } else {
				            connection.rollback(); // Rollback if no rows were affected (ID not found)
				            log.warn("DAO: No Quotation Register row found with ID " + qureid + " for deletion. Rolling back.");
				        }

				    } catch (SQLException e) {
				        log.error("DAO: Database error during deletion of Quotation Register with ID: " + qureid + ". Error: " + e.getMessage(), e);
				    } catch (Exception e) {
				        log.error("DAO: An unexpected error occurred while deleting Quotation Register with ID: " + qureid + ". Error: " + e.getMessage(), e);
				    }
				    
				    return deletionSuccessful;
				}
				
				public QuotationPreparationBean getQuoteIncre(QuotationPreparationBean inputBean) {
				    
				    QuotationPreparationBean resultBean = new QuotationPreparationBean();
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

public QuotationPreparationBean updateQuotationAttachment(QuotationPreparationBean bb) 
{
Connection c = null;
PreparedStatement ps = null;
QuotationPreparationBean createdBean = new QuotationPreparationBean();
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

public boolean updateQuotationPreparationItem(QuotationPreparationBean bean) {

    Connection con = null;
    PreparedStatement ps = null;

    boolean status = false;

    String qupre = bean.getQupreid();

    try {

        con = new DBConnection().getconnection();

        con.setAutoCommit(false);

        ps = con.prepareStatement(
                "UPDATE quotepreparation SET totalquantity=?, unitprice=?, totalamount=? WHERE qupre=?");

        ps.setString(1, bean.getTotalquantity());
        ps.setDouble(2, Double.parseDouble(bean.getUnitprice()));
        ps.setDouble(3, Double.parseDouble(bean.getTotalamount()));
        ps.setInt(4, Integer.parseInt(qupre));

        int rowsAffected = ps.executeUpdate();

        if (rowsAffected > 0) {

            con.commit();
            status = true;

            log.info("Quotation Preparation item updated successfully. Item ID: {}", qupre);

        } else {

            con.rollback();
            status = false;

            log.warn("No record found for update. Item ID: {}", qupre);
        }

    } catch (SQLException e) {

        log.error("SQL Error during Quotation Preparation item update. Item ID: " + qupre, e);

        try {

            if (con != null && !con.isClosed()) {

                log.info("Attempting rollback for Item ID: " + qupre);
                con.rollback();
            }

        } catch (SQLException rollbackEx) {

            log.error("Rollback failed for Item ID: " + qupre, rollbackEx);
        }

        throw new DatabaseConnectionException(
                "Database error occurred while updating Quotation Preparation item ID: " + qupre, e);

    } finally {

        try {

            if (ps != null) {
                ps.close();
            }

        } catch (SQLException e) {

            log.error("Error closing PreparedStatement", e);
        }

        new DBConnection().closeConnection(con);
    }

    return status;
}

}