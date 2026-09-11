package com.mkjcstock.dao.general.stocksettings.genitem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.stocksettings.genericitem.GenericItemSettingsBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.exception.DatabaseConnectionException;

public class GenItemSettingsDao {

	final static Logger log = LogManager.getLogger(GenItemSettingsDao.class);

	public GenericItemSettingsBean createGenericItem(GenericItemSettingsBean bb) {
		Connection c = null;
		PreparedStatement ps = null;
		GenericItemSettingsBean createdBean = new GenericItemSettingsBean();
		try {
			c = new DBConnection().getconnection(); // Get connection
			String sql = "insert into genericitem(genitem,description,status,photo,username,createdat) "
					+ "values(?,?,?,?,?,now())";
			ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, bb.getGenitemname());
			ps.setString(2, bb.getDescription());
			ps.setString(3, bb.getStatus());
			ps.setString(4, bb.getPhoto());
			ps.setString(5, bb.getUsername());
			int affectedRows = ps.executeUpdate();
			if (affectedRows == 0) {

				log.error("Creating Generic Item name failed, no rows affected ");
			}
			try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
				if (generatedKeys.next()) {
					createdBean.setGenitemid(String.valueOf(generatedKeys.getInt(1)));

				} else {
					log.error("Creating Generic Item creation failed, no ID obtained.");
				}
			}
			createdBean.setGenitemname(bb.getGenitemname());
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

	public GenericItemSettingsBean getGenericItem(String genitemname) {
		GenericItemSettingsBean bbean = null;
		try (Connection c = new DBConnection().getconnection();
				PreparedStatement ps = c
						.prepareStatement("select genitem,description,status from genericitem" + " where genitem=? ")) {
			ps.setString(1, genitemname);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					bbean = new GenericItemSettingsBean();
					bbean.setGenitemname(rs.getString("genitem"));
				}
			}
		} catch (SQLException e) {
			log.error("Database error during Generic Name retrieval for '" + genitemname + "': " + e);
		}
		return bbean;
	}

	public List<GenericItemSettingsBean> getAllGenericNamelist(GenericItemSettingsBean bb) {
		List<GenericItemSettingsBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("select genitemid,genitem,description,itemcode,"
				+ "status,photo,username,createdat from genericitem");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
				conditions.add("genitemid = ?");
				parameters.add(bb.getGenitemid());
			}
			if (bb.getGenitemname() != null && !bb.getGenitemname().isEmpty()) {
				conditions.add("genitem = ?");
				parameters.add(bb.getGenitemname());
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
					GenericItemSettingsBean currentBb = new GenericItemSettingsBean();
					currentBb.setGenitemid(rs.getString("genitemid"));
					currentBb.setGenitemname(rs.getString("genitem"));
					currentBb.setGenitemcode(rs.getString("itemcode"));
					currentBb.setDescription(rs.getString("description"));
					currentBb.setStatus(rs.getString("status"));
					currentBb.setPhoto(rs.getString("photo"));
					currentBb.setUsername(rs.getString("username"));
					currentBb.setCreatedat(rs.getString("createdat"));
					baseClasses.add(currentBb);
				}
			}
		} catch (SQLException e) {
			log.error("Error retrieving Generic Item with complete list(filter applied): " + e.getMessage());
		}
		return baseClasses;
	}

	public boolean updateGenericItem(GenericItemSettingsBean cb) {
		
		Connection c = null;
		PreparedStatement ps = null;
		boolean updateSuccessfulm = false;
		String genitemid = cb.getGenitemid();
		GenericItemSettingsBean sbean = null;
		try {
			sbean = new GenericItemSettingsBean();
			c = new DBConnection().getconnection();
			ps = c.prepareStatement("update genericitem set genitem=?,description=?,status=? where genitemid=?");
			c.setAutoCommit(false);
			ps.setString(1, cb.getGenitemname());
			ps.setString(2, cb.getDescription());
			ps.setString(3, cb.getStatus());
			ps.setString(4, genitemid);

			int rowsAffected = ps.executeUpdate();
			if (rowsAffected > 0) {
				updateSuccessfulm = true;

				c.commit();
				sbean.setGenitemid(cb.getGenitemid());
			} else {
				c.rollback();
				updateSuccessfulm = false;
			}
		} catch (SQLException e) {
			log.error("SQL Error during Generic Item details update for Generic Item id: " + genitemid, e);
			try {
				if (c != null && !c.isClosed()) {
					log.info("Attempting rollback for Generic Item id details: " + genitemid);
					c.rollback();
				}
			} catch (SQLException rollbackEx) {
				log.error("Error during rollback for Generic Item details id: " + genitemid, rollbackEx);
			}
			throw new DatabaseConnectionException(
					"Database error occurred while updating Generic Item details for ID: " + genitemid, e);
		} finally {
			new DBConnection().closeConnection(c);
		}
		return updateSuccessfulm;
	}

	public boolean deleteGenericItem(GenericItemSettingsBean sb) {
		boolean deletionSuccessful = false; // Initialize status to false
		Connection connection = new DBConnection().getconnection();
		String genitemid = sb.getGenitemid();
		int rowsAffected = 0;

		// Basic validation for the ID
		if (genitemid == null || genitemid.trim().isEmpty()) {
			log.warn("DAO: Attempt to delete Generic Item with null or empty ID. Returning false.");
			// No exception thrown, just log and return false
			return false;
		}

		// Use try-with-resources for automatic closing of Connection and
		// PreparedStatement
		try (PreparedStatement ps = connection.prepareStatement("delete from genericitem where genitemid=?")) {

			connection.setAutoCommit(false); // Start transaction

			ps.setString(1, genitemid);
			rowsAffected = ps.executeUpdate(); // Execute delete

			if (rowsAffected > 0) {
				connection.commit(); // Commit transaction if successful
				log.info("DAO: Successfully deleted Generic Item with ID: " + genitemid);
				deletionSuccessful = true; // Set flag to true on success
			} else {
				connection.rollback(); // Rollback if no rows were affected (ID not found)
				log.warn("DAO: No Generic Item with ID: " + genitemid + " for deletion."
						+ "Rolling back and returning false.");
				// deletionSuccessful remains false
			}
		} catch (SQLException e) {
			// Log the SQL exception details
			log.error("DAO: Database error during deletion of Generic Item with ID: " + genitemid + ". Error: "
					+ e.getMessage(), e);
			try {
				// Attempt rollback on error
				if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
					connection.rollback();
				}
			} catch (SQLException rollbackEx) {
				log.error("DAO: Error during rollback after failed deletion of Generic Item with ID: " + genitemid
						+ ". Error: " + rollbackEx.getMessage(), rollbackEx);
			}
			// deletionSuccessful remains false
		} catch (Exception e) {
			// Catch any other unexpected exceptions
			log.error("DAO: An unexpected error occurred while deleting Generic Item with ID: " + genitemid + ". Error: "
					+ e.getMessage(), e);
			// deletionSuccessful remains false
		}
		return deletionSuccessful; // Return the final status
	}
	
	public boolean updateGenItemnewPhotoDetail(GenericItemSettingsBean cb) {
		
		Connection c = null;
		PreparedStatement ps = null;
		boolean updateSuccessfulm = false;
		String genitemid = cb.getGenitemid();
		GenericItemSettingsBean sbean = null;
		try {
			sbean = new GenericItemSettingsBean();
			c = new DBConnection().getconnection();
			ps = c.prepareStatement("update genericitem set photo=? where genitemid=?");
			c.setAutoCommit(false);
			ps.setString(1, cb.getPhoto());
			ps.setString(2, genitemid);
			int rowsAffected=ps.executeUpdate();
			if (rowsAffected > 0) {
				updateSuccessfulm=true;
				c.commit();
				sbean.setGenitemid(cb.getGenitemid());
				}
			else {
                c.rollback(); 
                updateSuccessfulm=false;
                 }
		} catch (SQLException e) {
            log.error("SQL Error during Generic Item photo details update : " + genitemid, e);
            try {
                if (c != null && !c.isClosed()) {
                    log.info("Attempting rollback for Generic Item photo id details: " + genitemid);
                    c.rollback();
                }
            } catch (SQLException rollbackEx) {
                log.error("Error during rollback for Generic Item photo details id: " + genitemid, rollbackEx);
            }

            throw new DatabaseConnectionException("Database error occurred while updating Generic Item photo "
            		+ "details for ID: " + genitemid, e);
   
			}finally {
			      new DBConnection().closeConnection(c);
		}
		return updateSuccessfulm;
		}
	
	public List<GenericItemSettingsBean> getEmptyGenericItemlist(GenericItemSettingsBean bb) {

		List<GenericItemSettingsBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("select genitemid,genitem from genericitem where itemcode is null");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();

		if (bb != null) {
			if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
				conditions.add("genitemid = ?");
				parameters.add(bb.getGenitemid());
			}
			if (bb.getGenitemname() != null && !bb.getGenitemname().isEmpty()) {
				conditions.add("genitem = ?");
				parameters.add(bb.getGenitemname());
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
					GenericItemSettingsBean currentBb = new GenericItemSettingsBean();
					currentBb.setGenitemid(rs.getString("genitemid"));
					currentBb.setGenitemname(rs.getString("genitem"));
				baseClasses.add(currentBb);
				}
			}
		} catch (SQLException e) {
			log.error("Error retrieving Generic Item with complete list(filter applied): " + e.getMessage());
		}
		return baseClasses;
	}

	public GenericItemSettingsBean getGenericItemCode(String genitemcode) {
		GenericItemSettingsBean bbean = null;
		try (Connection c = new DBConnection().getconnection();
				PreparedStatement ps = c
						.prepareStatement("select genitemid,genitem from genericitem where itemcode=? ")) {
			ps.setString(1, genitemcode);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					bbean = new GenericItemSettingsBean();
					bbean.setGenitemname(rs.getString("genitem"));
				}
			}
		} catch (SQLException e) {
			log.error("Database error during Generic Name retrieval for '" + genitemcode + "': " + e);
		}
		return bbean;
	}
	
public boolean updateGenericItemCode(GenericItemSettingsBean cb) {
		
		Connection c = null;
		PreparedStatement ps = null;
		boolean updateSuccessfulm = false;
		String genitemid = cb.getGenitemid();
		GenericItemSettingsBean sbean = null;
		try {
			sbean = new GenericItemSettingsBean();
			c = new DBConnection().getconnection();
			ps = c.prepareStatement("update genericitem set itemcode=? where genitemid=?");
			c.setAutoCommit(false);
			ps.setString(1, cb.getGenitemcode());
			ps.setString(2, genitemid);

			int rowsAffected = ps.executeUpdate();
			if (rowsAffected > 0) {
				updateSuccessfulm = true;
				c.commit();
				sbean.setGenitemid(cb.getGenitemid());
			} else {
				c.rollback();
				updateSuccessfulm = false;
			}
		} catch (SQLException e) {
			log.error("SQL Error during update Generic Item code details Item id: " + genitemid, e);
			try {
				if (c != null && !c.isClosed()) {
					log.info("Attempting rollback for updating Generic Item code details: " + genitemid);
					c.rollback();
				}
			} catch (SQLException rollbackEx) {
				log.error("Error during rollback for updating Generic Item code details: " + genitemid, rollbackEx);
			}
			throw new DatabaseConnectionException(
					"Database error occurred while updating Generic Item code details for ID: " + genitemid, e);
		} finally {
			new DBConnection().closeConnection(c);
		}
		return updateSuccessfulm;
	}

public boolean deleteNewGenItmCode(GenericItemSettingsBean cb) {
	Connection c = null;
	PreparedStatement ps = null;
	boolean updateSuccessfulm = false;
	String genitemid = cb.getGenitemid();
	GenericItemSettingsBean sbean = null;
	try {
		sbean = new GenericItemSettingsBean();
		c = new DBConnection().getconnection();
		ps = c.prepareStatement("update genericitem set itemcode = null where genitemid=?");
		c.setAutoCommit(false);
		ps.setString(1, genitemid);
		int rowsAffected = ps.executeUpdate();
		if (rowsAffected > 0) {
			updateSuccessfulm = true;
			c.commit();
			sbean.setGenitemid(cb.getGenitemid());
		} else {
			c.rollback();
			updateSuccessfulm = false;
		}
	} catch (SQLException e) {
		log.error("SQL Error during Delete Generic Item code details Item id: " + genitemid, e);
		try {
			if (c != null && !c.isClosed()) {
				log.info("Attempting rollback for Delete Generic Item code details: " + genitemid);
				c.rollback();
			}
		} catch (SQLException rollbackEx) {
			log.error("Error during rollback for Delete Generic Item code details: " + genitemid, rollbackEx);
		}
		throw new DatabaseConnectionException(
				"Database error occurred while Delete Generic Item code details for ID: " + genitemid, e);
	} finally {
		new DBConnection().closeConnection(c);
	}
	return updateSuccessfulm;
}

public List<GenericItemSettingsBean> getGenericItemSpecificationlist(GenericItemSettingsBean bb) {
	List<GenericItemSettingsBean> baseClasses = new ArrayList<>();
	StringBuilder sqlBuilder = new StringBuilder("SELECT gi.genitemid,gi.genitem,gip.gitpid,gi.itemcode,gip.gitpid,gip.propertyname "
			+ "FROM genericitemproperties gip JOIN genericitem gi ON LOWER(gi.genitem) LIKE "
			+ "CONCAT('%', LOWER(gip.propertyname),'%')");
	List<String> conditions = new ArrayList<>();
	List<Object> parameters = new ArrayList<>();
	if (bb != null) {
		if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
			conditions.add("genitemid = ?");
			parameters.add(bb.getGenitemid());
		}
		if (bb.getGenitemname() != null && !bb.getGenitemname().isEmpty()) {
			conditions.add("genitem = ?");
			parameters.add(bb.getGenitemname());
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
				GenericItemSettingsBean currentBb = new GenericItemSettingsBean();
				currentBb.setGenitemid(rs.getString("genitemid"));
				currentBb.setGitpid(rs.getString("gip.gitpid"));
				currentBb.setGenitemname(rs.getString("gip.propertyname"));
				currentBb.setGenitemcode(rs.getString("gi.itemcode"));
				
				baseClasses.add(currentBb);
			}
		}
	} catch (SQLException e) {
		log.error("Error retrieving Generic Item with complete list(filter applied): " + e.getMessage());
	}
	return baseClasses;
}



}