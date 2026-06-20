package com.mkjcstock.dao.general.stocksettings.genitemproperties;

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

import com.mkjcstock.bean.general.stocksettings.genericitemproperties.GenericItemPropertiesSettingsBean;

public class GenItemPropertiesSettingsDao {

	final static Logger log = LogManager.getLogger(GenItemPropertiesSettingsDao.class);

	public GenericItemPropertiesSettingsBean createGenericItem(GenericItemPropertiesSettingsBean bb) {
		Connection c = null;
		PreparedStatement ps = null;
		GenericItemPropertiesSettingsBean createdBean = new GenericItemPropertiesSettingsBean();
		try {
			c = new DBConnection().getconnection(); // Get connection
			String sql = "insert into genericitemproperties(propertyname,description,status,username,createdat) "
					+ "values(?,?,?,?,now())";
			ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, bb.getPropertyname());
			ps.setString(2, bb.getDescription());
			ps.setString(3, bb.getStatus());
			ps.setString(4, bb.getUsername());
			int affectedRows = ps.executeUpdate();
			if (affectedRows == 0) {

				log.error("Creating Generic Item Property failed, no rows affected ");
			}
			try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
				if (generatedKeys.next()) {
					createdBean.setGitpid(String.valueOf(generatedKeys.getInt(1)));

				} else {
					log.error("Creating Generic Item property creation failed, no ID obtained.");
				}
			}
			createdBean.setPropertyname(bb.getPropertyname());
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

	public GenericItemPropertiesSettingsBean getGenericItemProperty(String propertyname) {
		GenericItemPropertiesSettingsBean bbean = null;
		try (Connection c = new DBConnection().getconnection();
				PreparedStatement ps = c
						.prepareStatement("select propertyname,description,status from genericitemproperties where propertyname=?")) {
			ps.setString(1, propertyname);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					bbean = new GenericItemPropertiesSettingsBean();
					bbean.setPropertyname(rs.getString("propertyname"));
				}
			}
		} catch (SQLException e) {
			log.error("Database error during Generic Name property retrieval for '" + propertyname + "': " + e);
		}
		return bbean;
	}

	public List<GenericItemPropertiesSettingsBean> getAllGenericNamePropertyList(GenericItemPropertiesSettingsBean bb) {

		List<GenericItemPropertiesSettingsBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("select gitpid,propertyname,description,status,username,createdat from genericitemproperties");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();

		if (bb != null) {
			if (bb.getGitpid() != null && !bb.getGitpid().isEmpty()) {
				conditions.add("gitpid = ?");
				parameters.add(bb.getGitpid());
			}
			if (bb.getPropertyname() != null && !bb.getPropertyname().isEmpty()) {
				conditions.add("propertyname = ?");
				parameters.add(bb.getPropertyname());
			}

			if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
				conditions.add("status = ?");
				parameters.add(bb.getStatus());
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
					GenericItemPropertiesSettingsBean currentBb = new GenericItemPropertiesSettingsBean();
					currentBb.setGitpid(rs.getString("gitpid"));
					currentBb.setPropertyname(rs.getString("propertyname"));
					currentBb.setDescription(rs.getString("description"));
					currentBb.setStatus(rs.getString("status"));
					currentBb.setUsername(rs.getString("username"));
					currentBb.setCreatedat(rs.getString("createdat"));
					baseClasses.add(currentBb);
				}
			}
		} catch (SQLException e) {
			log.error("Error retrieving Generic Item property with complete list(filter applied): " + e.getMessage());
		}
		return baseClasses;
	}

	public boolean updateGenericItemProperty(GenericItemPropertiesSettingsBean cb) {
		
		Connection c = null;
		PreparedStatement ps = null;
		boolean updateSuccessfulm = false;
		String gitpid = cb.getGitpid();
		GenericItemPropertiesSettingsBean sbean = null;
		try {
			sbean = new GenericItemPropertiesSettingsBean();
			c = new DBConnection().getconnection();
			ps = c.prepareStatement("update genericitemproperties set propertyname=?,description=?,status=? where gitpid=?");
			c.setAutoCommit(false);
			ps.setString(1, cb.getPropertyname());
			ps.setString(2, cb.getDescription());
			ps.setString(3, cb.getStatus());
			ps.setString(4, gitpid);

			int rowsAffected = ps.executeUpdate();
			if (rowsAffected > 0) {
				updateSuccessfulm = true;

				c.commit();
				sbean.setGitpid(cb.getGitpid());
			} else {
				c.rollback();
				updateSuccessfulm = false;
			}
		} catch (SQLException e) {
			log.error("SQL Error during Generic Item Property details update for Generic Item Property id: " + gitpid, e);
			try {
				if (c != null && !c.isClosed()) {
					log.info("Attempting rollback for Generic Item property id details: " + gitpid);
					c.rollback();
				}
			} catch (SQLException rollbackEx) {
				log.error("Error during rollback for Generic Item property details id: " + gitpid, rollbackEx);
			}
			throw new DatabaseConnectionException(
					"Database error occurred while updating Generic Item property details for ID: " + gitpid, e);
		} finally {
			new DBConnection().closeConnection(c);
		}
		return updateSuccessfulm;
	}

	public boolean deleteGenericItemProperty(GenericItemPropertiesSettingsBean sb) {
		boolean deletionSuccessful = false; // Initialize status to false
		Connection connection = new DBConnection().getconnection();
		String gitpid = sb.getGitpid();
		int rowsAffected = 0;

		// Basic validation for the ID
		if (gitpid == null || gitpid.trim().isEmpty()) {
			log.warn("DAO: Attempt to delete Generic Item property with null or empty ID. "
					+ "Returning false.");
			// No exception thrown, just log and return false
			return false;
		}

		// Use try-with-resources for automatic closing of Connection and
		// PreparedStatement
		try (PreparedStatement ps = connection.prepareStatement("delete from genericitemproperties where gitpid=?")) {

			connection.setAutoCommit(false); // Start transaction

			ps.setString(1, gitpid);
			rowsAffected = ps.executeUpdate(); // Execute delete

			if (rowsAffected > 0) {
				connection.commit(); // Commit transaction if successful
				log.info("DAO: Successfully deleted Generic Item property with ID: " + gitpid);
				deletionSuccessful = true; // Set flag to true on success
			} else {
				connection.rollback(); // Rollback if no rows were affected (ID not found)
				log.warn("DAO: No Generic Item property with ID: " + gitpid + " for deletion."
						+ "Rolling back and returning false.");
				// deletionSuccessful remains false
			}
		} catch (SQLException e) {
			// Log the SQL exception details
			log.error("DAO: Database error during deletion of Generic Item property with ID: " + gitpid + ". Error: "
					+ e.getMessage(), e);
			try {
				// Attempt rollback on error
				if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
					connection.rollback();
				}
			} catch (SQLException rollbackEx) {
				log.error("DAO: Error during rollback after failed deletion of Generic Item property with ID: " + gitpid
						+ ". Error: " + rollbackEx.getMessage(), rollbackEx);
			}
			// deletionSuccessful remains false
		} catch (Exception e) {
			// Catch any other unexpected exceptions
			log.error("DAO: An unexpected error occurred while deleting Generic Item property with ID: " + gitpid + ". Error: "
					+ e.getMessage(), e);
			// deletionSuccessful remains false
		}
		return deletionSuccessful; // Return the final status
	}
	
}