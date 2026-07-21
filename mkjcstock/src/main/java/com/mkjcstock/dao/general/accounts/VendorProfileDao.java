package com.mkjcstock.dao.general.accounts;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.accounts.vendorprofile.VendorProfileBean;
import com.mkjcstock.bean.pricelist.plcomparison.PLComparisonBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.exception.DatabaseConnectionException;

public class VendorProfileDao {

	final static Logger log = LogManager.getLogger(VendorProfileDao.class);

	public VendorProfileBean createVedorProfile(VendorProfileBean bb) {
		Connection c = null;
		PreparedStatement ps = null;
		VendorProfileBean createdBean = new VendorProfileBean();
		try {
			c = new DBConnection().getconnection(); // Get connection
			String sql = "insert into vendorprofile(businessname,ownername,address,gstno,pancard,"
					+ "contactno,contactperson,contperconta,"
					+ "description,status,builogo,username,createdat,emailid) "
					+ "values(?,?,?,?,?,?,?,?,?,?,?,?,now(),?)";
			ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			
			ps.setString(1, bb.getBusinessname());
			ps.setString(2, bb.getOwnername());
			ps.setString(3, bb.getAddress());
			ps.setString(4, bb.getGstno());
			ps.setString(5, bb.getPancard());
			ps.setString(6, bb.getContactno());
			ps.setString(7, bb.getContactperson());
			ps.setString(8, bb.getContactPersonContactno());
			ps.setString(9, bb.getDescription());
			ps.setString(10,bb.getStatus());
			ps.setString(11, bb.getBuilogo());
			ps.setString(12, bb.getUsername());
			ps.setString(13, bb.getEmailid());
			int affectedRows = ps.executeUpdate();
			if (affectedRows == 0) {
				log.error("Creating vendor profile failed, no rows affected ");
			}
			try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
				if (generatedKeys.next()) {
					createdBean.setVdrid(String.valueOf(generatedKeys.getInt(1)));

				} else {
					log.error("Creating Generic Item creation failed, no ID obtained.");
				}
			}
			createdBean.setBusinessname(bb.getBusinessname());
		} catch (SQLException e) {
			log.error("SQL Exception is " + e);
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

	public VendorProfileBean getBusinessName(String businessname,String panno) {
		VendorProfileBean bbean = null;
		try (Connection c = new DBConnection().getconnection();
				PreparedStatement ps = c
						.prepareStatement("select businessname,pancard from vendorprofile where businessname=? and pancard=? ")) {
			ps.setString(1, businessname);
			ps.setString(2, panno);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					bbean = new VendorProfileBean();
					bbean.setBusinessname(rs.getString("businessname"));
					bbean.setPancard(rs.getString("pancard"));
				}
			}
		} catch (SQLException e) {
			log.error("Database error during Business Name retrieval for '" + businessname + "': " + e);
		}
		return bbean;
	}

	public List<VendorProfileBean> getAllBusinessNamelist(VendorProfileBean bb) {
		List<VendorProfileBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("select vdrid,businessname,ownername,address,"
										+ "gstno,pancard,contactno,contactperson,contperconta,"
										+ "description,status,builogo,username,createdat,emailid from vendorprofile");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getVdrid()!= null && !bb.getVdrid().isEmpty()) {
				conditions.add("vdrid = ?");
				parameters.add(bb.getVdrid());
			}

			if (bb.getBusinessname() != null && !bb.getBusinessname().isEmpty()) {
				conditions.add("businessname = ?");
				parameters.add(bb.getBusinessname());
			}

			if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
				conditions.add("status = ?");
				parameters.add(bb.getStatus());
			}
			if (bb.getGstno() != null && !bb.getGstno().isEmpty()) {
				conditions.add("gstno = ?");
				parameters.add(bb.getGstno());
			}
			if (bb.getPancard() != null && !bb.getPancard().isEmpty()) {
				conditions.add("pancard = ?");
				parameters.add(bb.getPancard());
			}
		}

		if (!conditions.isEmpty()) {
			sqlBuilder.append(" where ").append(String.join(" and ", conditions));
			// System.out.println("Final SQL: " + sqlBuilder.toString());
			// System.out.println("Parameters: " + parameters);
		}

		try (Connection cn = new DBConnection().getconnection();
				PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {

			for (int i = 0; i < parameters.size(); i++) {
				s.setObject(i + 1, parameters.get(i));
			}
			try (ResultSet rs = s.executeQuery()) {
				while (rs.next()) {
					VendorProfileBean currentBb = new VendorProfileBean();
					
					currentBb.setVdrid(rs.getString("vdrid"));
					currentBb.setBusinessname(rs.getString("businessname"));
					currentBb.setOwnername(rs.getString("ownername"));
					currentBb.setAddress(rs.getString("address"));
					currentBb.setGstno(rs.getString("gstno"));
					currentBb.setPancard(rs.getString("pancard"));
					currentBb.setContactno(rs.getString("contactno"));
					currentBb.setContactperson(rs.getString("contactperson"));
					currentBb.setContactPersonContactno(rs.getString("contperconta"));
					currentBb.setDescription(rs.getString("description"));
					currentBb.setStatus(rs.getString("status"));
					currentBb.setBuilogo(rs.getString("builogo"));
					currentBb.setUsername(rs.getString("username"));
					currentBb.setCreatedat(rs.getString("createdat"));
					currentBb.setEmailid(rs.getString("emailid"));
					baseClasses.add(currentBb);
				}
			}
		} catch (SQLException e) {
			log.error("Error retrieving Business Name with complete list(filter applied): " + e.getMessage());
		}
		return baseClasses;
	}

	public boolean updateBusinessName(VendorProfileBean cb) {
		
		Connection c = null;
		PreparedStatement ps = null;
		boolean updateSuccessfulm = false;
		String vdrid = cb.getVdrid();
		VendorProfileBean sbean = null;
		try {
			sbean = new VendorProfileBean();
			c = new DBConnection().getconnection();
			ps = c.prepareStatement("update vendorprofile set businessname=?,ownername=?,address=?,"
					+ "gstno=?,pancard=?,contactno=?,contactperson=?,contperconta=?,"
					+ "description=?,status=?,emailid=? where vdrid=?");
			c.setAutoCommit(false);
			ps.setString(1, cb.getBusinessname());
			ps.setString(2, cb.getOwnername());
			ps.setString(3, cb.getAddress());
			ps.setString(4, cb.getGstno());
			ps.setString(5, cb.getPancard());
			ps.setString(6, cb.getContactno());
			ps.setString(7, cb.getContactperson());
			ps.setString(8, cb.getContactPersonContactno());
			ps.setString(9, cb.getDescription());
			ps.setString(10, cb.getStatus());
			ps.setString(11, cb.getEmailid());
			ps.setString(12, vdrid);

			int rowsAffected = ps.executeUpdate();
			if (rowsAffected > 0) {
				updateSuccessfulm = true;
				c.commit();
				sbean.setVdrid(cb.getVdrid());
			} else {
				c.rollback();
				updateSuccessfulm = false;
			}
		} catch (SQLException e) {
			log.error("SQL Error during Business Name details update for Business Name id: " + vdrid, e);
			try {
				if (c != null && !c.isClosed()) {
					log.info("Attempting rollback for Business Name id details: " + vdrid);
					c.rollback();
				}
			} catch (SQLException rollbackEx) {
				log.error("Error during rollback for Business Name details id: " + vdrid, rollbackEx);
			}
			throw new DatabaseConnectionException(
					"Database error occurred while updating Business Name details for ID: " + vdrid, e);
		} finally {
			new DBConnection().closeConnection(c);
		}
		return updateSuccessfulm;
	}

	public boolean deleteBusinessName(VendorProfileBean sb) {
		boolean deletionSuccessful = false; // Initialize status to false
		Connection connection = new DBConnection().getconnection();
		String vdrid = sb.getVdrid();
		int rowsAffected = 0;

		// Basic validation for the ID
		if (vdrid == null || vdrid.trim().isEmpty()) {
			log.warn("DAO: Attempt to delete Business Profile with null or empty ID. Returning false.");
			// No exception thrown, just log and return false
			return false;
		}

		// Use try-with-resources for automatic closing of Connection and
		// PreparedStatement
		try (PreparedStatement ps = connection.prepareStatement("delete from vendorprofile where vdrid=?")) {
			connection.setAutoCommit(false); // Start transaction
			ps.setString(1, vdrid);
			rowsAffected = ps.executeUpdate(); // Execute delete
			if (rowsAffected > 0) {
				connection.commit(); // Commit transaction if successful
				log.info("DAO: Successfully deleted Business Profile with ID: " + vdrid);
				deletionSuccessful = true; // Set flag to true on success
			} else {
				connection.rollback(); // Rollback if no rows were affected (ID not found)
				log.warn("DAO: No Business Profile with ID: " + vdrid + " for deletion."
						+ "Rolling back and returning false.");
				// deletionSuccessful remains false
			}
		} catch (SQLException e) {
			// Log the SQL exception details
			log.error("DAO: Database error during deletion of "
					+ "Business Profile with ID: " + vdrid + ". Error: "
					+ e.getMessage(), e);
			try {
				// Attempt rollback on error
				if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
					connection.rollback();
				}
			} catch (SQLException rollbackEx) {
				log.error("DAO: Error during rollback after failed deletion of "
						+ "Business Profile with ID: " + vdrid
						+ ". Error: " + rollbackEx.getMessage(), rollbackEx);
			}
			// deletionSuccessful remains false
		} catch (Exception e) {
			// Catch any other unexpected exceptions
			log.error("DAO: An unexpected error occurred while deleting "
					+ "Business Profile with ID: " + vdrid + ". Error: "
					+ e.getMessage(), e);
			// deletionSuccessful remains false
		}
		return deletionSuccessful; // Return the final status
	}
	
	public boolean updBusinessNameLogo(VendorProfileBean cb) {
		Connection c = null;
		PreparedStatement ps = null;
		boolean updateSuccessfulm = false;
		String vdrid = cb.getVdrid();
		VendorProfileBean sbean = null;
		try {
			sbean = new VendorProfileBean();
			c = new DBConnection().getconnection();
			ps = c.prepareStatement("update vendorprofile set builogo=? where vdrid=?");
			c.setAutoCommit(false);
			ps.setString(1, cb.getBuilogo());
			ps.setString(2, vdrid);
			int rowsAffected=ps.executeUpdate();
			if (rowsAffected > 0) {
				updateSuccessfulm=true;
				c.commit();
				sbean.setBuilogo(cb.getBuilogo());
				}
			else {
                c.rollback(); 
                updateSuccessfulm=false;
                 }
		} catch (SQLException e) {
            log.error("SQL Error during Business Profile details update : " + vdrid, e);
            try {
                if (c != null && !c.isClosed()) {
                    log.info("Attempting rollback for Business Profile id details: " + vdrid);
                    c.rollback();
                }
            } catch (SQLException rollbackEx) {
                log.error("Error during rollback for Business Profile details id: " + vdrid, rollbackEx);
            }
            throw new DatabaseConnectionException("Database error occurred while updating Business Profile "
            		+ "details for ID: " + vdrid, e);
   			}finally {
			      new DBConnection().closeConnection(c);
		}
		return updateSuccessfulm;
		}
	
	
}