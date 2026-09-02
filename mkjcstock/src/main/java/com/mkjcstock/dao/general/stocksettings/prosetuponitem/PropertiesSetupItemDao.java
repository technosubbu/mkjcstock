package com.mkjcstock.dao.general.stocksettings.prosetuponitem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.stocksettings.assignprotoitem.PropertiesAssigningtoItemBean;

import com.mkjcstock.dao.connection.DBConnection;

public class PropertiesSetupItemDao {

	final static Logger log = LogManager.getLogger(PropertiesSetupItemDao.class);

	public PropertiesAssigningtoItemBean createPropertyAssigntoGenItem(PropertiesAssigningtoItemBean bb) {
		Connection c = null;
		PreparedStatement ps = null;

		PropertiesAssigningtoItemBean createdBean = new PropertiesAssigningtoItemBean();
		try {
			c = new DBConnection().getconnection(); // Get connection
			String sql = "insert into propertysetup(genitemid,gitpid,description,status,username,createdat) "
					+ "values(?,?,?,?,?,now())";
			ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, bb.getGenitemid());
			ps.setString(2, bb.getGitpid());
			ps.setString(3, bb.getDescription());
			ps.setString(4, bb.getStatus());
			ps.setString(5, bb.getUsername());
			int affectedRows = ps.executeUpdate();
			if (affectedRows == 0) {

				log.error("Assigning property to Generic Item is failed, no rows affected ");
			}
			try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
				if (generatedKeys.next()) {
					createdBean.setProsid(String.valueOf(generatedKeys.getInt(1)));
				} else {
					log.error("Assigning property to Generic Item creation was failed, no ID obtained.");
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

	public PropertiesAssigningtoItemBean get(PropertiesAssigningtoItemBean bean) throws SQLException {

		String sql = "select genitemid,gitpid,status,username from propertysetup "
				+ "where genitemid=? and gitpid=? LIMIT 1";

		try (Connection con = new DBConnection().getconnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, bean.getGenitemid());
			ps.setString(2, bean.getGitpid());
			
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					PropertiesAssigningtoItemBean result = new PropertiesAssigningtoItemBean();
					result.setGenitemid(rs.getString("genitemid"));
					result.setGitpid(rs.getString("gitpid"));
					result.setStatus(rs.getString("status"));
					return result;
				}
			}
		}
		return null;
	}

	public void assignPropertytoItem(int gitpid,String genitemid, String username, String status) throws SQLException {

		Connection con = null;
		PreparedStatement ps = null;

		try {
			con = new DBConnection().getconnection();

			String sql = "INSERT INTO propertysetup (genitemid, gitpid, description, status , "
					+ "createdat, username) "
					+ "VALUES (?, ?, ?,?, date_format(CURRENT_TIMESTAMP, '%Y-%m-%d %H:%i'), ?)";
			
			ps = con.prepareStatement(sql);
			
			ps.setString(1, genitemid);
			ps.setString(2, String.valueOf(gitpid));
			ps.setString(3, "description");
			ps.setString(4, status);
			ps.setString(5, username);
			ps.executeUpdate();

			} finally {

			try {
				if (ps != null)
					ps.close();
			} catch (SQLException e) {
				log.error("Error closing PreparedStatement", e);
			}

			if (con != null) {
				new DBConnection().closeConnection(con);
			}
		}
	}
	
	public PropertiesAssigningtoItemBean getAlreadyAssignedProertyandItem(String genitemid, String gitpid) {
		PropertiesAssigningtoItemBean bbean = null;
		try (Connection c = new DBConnection().getconnection();
				PreparedStatement ps = c.prepareStatement("select genitemid,gitpid,status,username from propertysetup"
						+ " where genitemid=? and gitpid=?")) {
			ps.setString(1, genitemid);
			ps.setString(2, gitpid);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					bbean = new PropertiesAssigningtoItemBean();
					bbean.setGenitemid(rs.getString("genitemid"));
					bbean.setGitpid(rs.getString("gitpid"));
				}
			}
		} catch (SQLException e) {
			log.error(
					"Database error during Assigning property to Generic Item retrieval for '" + genitemid + "': " + e);
		}
		return bbean;
	}

	public List<PropertiesAssigningtoItemBean> getAllAssignedProertiestoGenericItems(PropertiesAssigningtoItemBean bb) {

		List<PropertiesAssigningtoItemBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("select g.genitemid,g.genitem as itemname,"
				+ "g.photo as photo,a.description,p.gitpid,p.propertyname as propertyname,"
				+ "a.prosid as prosid,a.gitpid,a.genitemid,a.status,a.username "
				+ " from propertysetup as a join genericitem as g on g.genitemid=a.genitemid "
				+ "join genericitemproperties as p on p.gitpid=a.gitpid ");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();

		if (bb != null) {
			if (bb.getGitpid() != null && !bb.getGitpid().isEmpty()) {
				conditions.add("a.gitpid = ?");
				parameters.add(bb.getGitpid());
			}
			if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
				conditions.add("a.genitemid = ?");
				parameters.add(bb.getGenitemid());
			}

			if (bb.getPropertyname() != null && !bb.getPropertyname().isEmpty()) {
				conditions.add("propertyname = ?");
				parameters.add(bb.getPropertyname());
			}
			if (bb.getGenericitemname() != null && !bb.getGenericitemname().isEmpty()) {
				conditions.add("itemname = ?");
				parameters.add(bb.getGenericitemname());
			}

			if (bb.getProsid() != null && !bb.getProsid().isEmpty()) {
				conditions.add("prosid = ?");
				parameters.add(bb.getProsid());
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
					PropertiesAssigningtoItemBean currentBb = new PropertiesAssigningtoItemBean();
					currentBb.setGitpid(rs.getString("a.gitpid"));
					currentBb.setPropertyname(rs.getString("propertyname"));
					currentBb.setGenericitemname(rs.getString("itemname"));
					currentBb.setGenitemid(rs.getString("a.genitemid"));
					currentBb.setProsid(rs.getString("prosid"));
					currentBb.setStatus(rs.getString("a.status"));
					currentBb.setUsername(rs.getString("a.username"));
					currentBb.setDescription(rs.getString("a.description"));
					baseClasses.add(currentBb);
				}
			}
		} catch (SQLException e) {
			log.error("Error retrieving Assigning property to Generic Item with complete list(filter applied): "
					+ e.getMessage());
		}
		return baseClasses;
	}

	public boolean deleteAssignedPropertyintoItem(PropertiesAssigningtoItemBean sb) {
		boolean deletionSuccessful = false; // Initialize status to false
		Connection connection = new DBConnection().getconnection();
		String prosid = sb.getProsid();
		int rowsAffected = 0;

		// Basic validation for the ID
		if (prosid == null || prosid.trim().isEmpty()) {
			log.warn("DAO: Attempt to delete Assigning property to Generic Item with null or empty ID. "
					+ "Returning false.");
			// No exception thrown, just log and return false
			return false;
		}

		// Use try-with-resources for automatic closing of Connection and
		// PreparedStatement
		try (PreparedStatement ps = connection.prepareStatement("delete from propertysetup where prosid=?")) {

			connection.setAutoCommit(false); // Start transaction

			ps.setString(1, prosid);
			rowsAffected = ps.executeUpdate(); // Execute delete

			if (rowsAffected > 0) {
				connection.commit(); // Commit transaction if successful
				log.info("DAO: Successfully deleted Assigning property to Generic Item with ID: " + prosid);
				deletionSuccessful = true; // Set flag to true on success
			} else {
				connection.rollback(); // Rollback if no rows were affected (ID not found)
				log.warn("DAO: No Assigning property to Generic Item with ID: " + prosid + " for deletion."
						+ "Rolling back and returning false.");
				// deletionSuccessful remains false
			}
		} catch (SQLException e) {
			// Log the SQL exception details
			log.error("DAO: Database error during deletion of Assigning property to Generic Item with ID: " + prosid
					+ ". Error: " + e.getMessage(), e);
			try {
				// Attempt rollback on error
				if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
					connection.rollback();
				}
			} catch (SQLException rollbackEx) {
				log.error(
						"DAO: Error during rollback after failed deletion of Assigning property to Generic Item with ID: "
								+ prosid + ". Error: " + rollbackEx.getMessage(),
						rollbackEx);
			}
			// deletionSuccessful remains false
		} catch (Exception e) {
			// Catch any other unexpected exceptions
			log.error("DAO: An unexpected error occurred while deleting Assigning property to Generic Item with ID: "
					+ prosid + ". Error: " + e.getMessage(), e);
			// deletionSuccessful remains false
		}
		return deletionSuccessful; // Return the final status
	}

	public List<PropertiesAssigningtoItemBean> getAllGenItemProperties(PropertiesAssigningtoItemBean bb) {
		List<PropertiesAssigningtoItemBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("select ps.prosid,gp.gitpid,gp.propertyname,"
				+"gp.status,gp.username from propertysetup as ps "
				+ "inner join assitemsettodept as a on a.genitemid=ps.genitemid "
				+ "inner join genericitemproperties as gp on gp.gitpid=ps.gitpid "
				+ "where propertyname!='photo'");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
				if (bb.getIadpid() != null && !bb.getIadpid().isEmpty()) {
				conditions.add("a.iadpid = ?");
				parameters.add(bb.getIadpid());
				}
			}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" and ").append(String.join(" and ", conditions));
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
					PropertiesAssigningtoItemBean currentBb = new PropertiesAssigningtoItemBean();
					currentBb.setProsid(rs.getString("ps.prosid"));
					currentBb.setGitpid(rs.getString("gp.gitpid"));
					currentBb.setPropertyname(rs.getString("gp.propertyname"));
					currentBb.setStatus(rs.getString("gp.status"));
					currentBb.setUsername(rs.getString("gp.username"));
					baseClasses.add(currentBb);
				}
			}
		} catch (SQLException e) {
			log.error("Error retrieving complete list(filter applied): "
					+ e.getMessage());
		}
		return baseClasses;
	}
	
	public List<PropertiesAssigningtoItemBean> getEmptyGenItemProperties(
	        PropertiesAssigningtoItemBean bb) {

	    List<PropertiesAssigningtoItemBean> baseClasses = new ArrayList<>();

	    StringBuilder sqlBuilder = new StringBuilder(
	        " SELECT ps.genitemid,ps.prosid,ps.gitpid,gip.propertyname,gip.status,gip.username,"
	        + "q.propvalue FROM propertysetup ps INNER JOIN assitemsettodept a ON a.genitemid = ps.genitemid "
	        + "INNER JOIN genericitemproperties gip ON gip.gitpid = ps.gitpid LEFT JOIN quoteprepitemprop q "
	        + " ON q.genitemid = ps.genitemid AND q.gitpid = ps.gitpid WHERE gip.propertyname <> 'photo'"
	        + "  AND (q.gitpid IS NULL OR q.propvalue IS NULL OR TRIM(q.propvalue) = '')");

	    List<Object> parameters = new ArrayList<>();
	    List<String> conditions = new ArrayList<>();
	    if (bb != null) {

	    	if (bb.getIadpid() != null && !bb.getIadpid().isEmpty()) {
				conditions.add("a.iadpid = ?");
				parameters.add(bb.getIadpid());
				}
			/*
			 * if (bb.getIadpid() != null && !bb.getIadpid().isEmpty()) {
			 * sqlBuilder.append(" AND q.iadpid = ?"); parameters.add(bb.getIadpid()); }
			 */
	    	if (!conditions.isEmpty()) {
				sqlBuilder.append(" and ").append(String.join(" and ", conditions));
				// System.out.println("Final SQL: " + sqlBuilder.toString());
				// System.out.println("Parameters: " + parameters);
			}
	    }
	    try (Connection cn = new DBConnection().getconnection();
	         PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {
	        for (int i = 0; i < parameters.size(); i++) {
	            s.setObject(i + 1, parameters.get(i));
	        }
	        try (ResultSet rs = s.executeQuery()) {
	            while (rs.next()) {
	                PropertiesAssigningtoItemBean currentBb =
	                        new PropertiesAssigningtoItemBean();
	                currentBb.setGenitemid(rs.getString("genitemid"));
	                currentBb.setProsid(rs.getString("prosid"));
	                currentBb.setGitpid(rs.getString("gitpid"));
	                currentBb.setPropertyname(rs.getString("propertyname"));
	                currentBb.setPropertyvalue(rs.getString("propvalue"));
	                currentBb.setStatus(rs.getString("status"));
	                currentBb.setUsername(rs.getString("username"));
	                baseClasses.add(currentBb);
	            }
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving empty generic item properties: "
	                + e.getMessage(), e);
	    }

	    return baseClasses;
	}
	
	public List<PropertiesAssigningtoItemBean> getIndiGenItemProperties(PropertiesAssigningtoItemBean bb) {
		
		String genitemid= bb.getGenitemid();
		//System.out.println("thsi is dao Generic item id is "+genitemid);
		List<PropertiesAssigningtoItemBean> baseClasses = new ArrayList<>();
		
		/*StringBuilder sqlBuilder = new StringBuilder("select ps.prosid,gp.gitpid,gp.propertyname,"
				+"gp.status,gp.username from propertysetup as ps "
				//+ "inner join assitemsettodept as a on a.genitemid=ps.genitemid "
				+ "inner join genericitemproperties as gp on gp.gitpid=ps.gitpid "
				+ "where propertyname!='photo'");
		*/
		StringBuilder sqlBuilder = new StringBuilder("select qpp.gitpid,gp.propertyname,qpp.propvalue,qpp.qupripid,qpp.qureid "
				+ "from quoteprepitemprop as qpp" + 
		" inner join genericitem as gi on gi.genitemid=qpp.genitemid "+
		" inner join genericitemproperties as gp on gp.gitpid=qpp.gitpid where gp.propertyname!='photo'");
			
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
								
				if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
					conditions.add("qpp.genitemid = ?");
					parameters.add(bb.getGenitemid());
				}
				
				if (bb.getQupreid() != null && !bb.getQupreid().isEmpty()) {
					conditions.add("qpp.qupre = ?");
					parameters.add(bb.getQupreid());
				}
		}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" and ").append(String.join(" and ", conditions));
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
					PropertiesAssigningtoItemBean currentBb = new PropertiesAssigningtoItemBean();
					//currentBb.setProsid(rs.getString("ps.prosid"));
					currentBb.setGitpid(rs.getString("qpp.gitpid"));
					currentBb.setPropertyname(rs.getString("gp.propertyname"));
					currentBb.setPropertyvalue(rs.getString("qpp.propvalue"));
					currentBb.setQupripid(rs.getString("qpp.qupripid"));
					currentBb.setQureid(rs.getString("qpp.qureid"));
					baseClasses.add(currentBb);
				}
			}
		} catch (SQLException e) {
			log.error("Error retrieving complete list(filter applied): "
					+ e.getMessage());
		}
		return baseClasses;
	}
	
	public List<PropertiesAssigningtoItemBean> getInvioceIndiGenItemProperties(PropertiesAssigningtoItemBean bb) {

	    List<PropertiesAssigningtoItemBean> baseClasses = new ArrayList<>();

	    StringBuilder sqlBuilder = new StringBuilder(
	        "SELECT " +
	        "qpp.gitpid, " +
	        "gp.propertyname, " +
	        "qpp.propvalue AS quotepropvalue, " +
	        "vip.propvalue AS invoicepropvalue, " +
	        "qpp.qupripid, " +
	        "qpp.qureid, " +
	        "vip.invitpropid, " +
	        "vip.invid " +
	        "FROM quoteprepitemprop AS qpp " +
	        "INNER JOIN genericitem AS gi " +
	        "ON gi.genitemid = qpp.genitemid " +
	        "INNER JOIN genericitemproperties AS gp " +
	        "ON gp.gitpid = qpp.gitpid " +
	        "LEFT JOIN vdrinvitemproperties AS vip " +
	        "ON vip.qupripid = qpp.qupripid " +
	        "AND vip.gitpid = qpp.gitpid " +
	        "AND vip.qureid = qpp.qureid " +
	        "WHERE gp.propertyname != 'photo'"
	    );

	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();

	    if (bb != null) {

	        if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	            conditions.add("qpp.genitemid = ?");
	            parameters.add(bb.getGenitemid());
	        }

	        if (bb.getQupreid() != null && !bb.getQupreid().isEmpty()) {
	            conditions.add("qpp.qupre = ?");
	            parameters.add(bb.getQupreid());
	        }
	    }

	    if (!conditions.isEmpty()) {
	        sqlBuilder.append(" AND ")
	                  .append(String.join(" AND ", conditions));
	    }

	    try (
	        Connection cn = new DBConnection().getconnection();
	        PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())
	    ) {

	        for (int i = 0; i < parameters.size(); i++) {
	            s.setObject(i + 1, parameters.get(i));
	        }

	        try (ResultSet rs = s.executeQuery()) {

	            while (rs.next()) {

	                PropertiesAssigningtoItemBean currentBb =
	                    new PropertiesAssigningtoItemBean();

	                currentBb.setGitpid(rs.getString("gitpid"));
	                currentBb.setPropertyname(rs.getString("propertyname"));

	                // Existing quotation property
	                currentBb.setPropertyvalue(
	                    rs.getString("quotepropvalue")
	                );

	                currentBb.setQupripid(
	                    rs.getString("qupripid")
	                );

	                currentBb.setQureid(
	                    rs.getString("qureid")
	                );

	                // New invoice property
	                currentBb.setInvoicepropertyvalue(
	                    rs.getString("invoicepropvalue")
	                );

	                currentBb.setInvitpropid(
	                    rs.getString("invitpropid")
	                );

	                currentBb.setInvid(
	                    rs.getString("invid")
	                );

	                baseClasses.add(currentBb);
	            }
	        }

	    } catch (SQLException e) {
	        log.error(
	            "Error retrieving complete list(filter applied): "
	            + e.getMessage(),
	            e
	        );
	    }

	    return baseClasses;
	}

	
}