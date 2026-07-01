package com.mkjcstock.dao.general.stocksettings.assgenittodept;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.stocksettings.assignitemtodepartment.AssignGenItemtoDeptBean;
import com.mkjcstock.dao.connection.DBConnection;


public class AssignGenItetoDeptDao {

	final static Logger log = LogManager.getLogger(AssignGenItetoDeptDao.class);

	public AssignGenItemtoDeptBean createAssigntoGenItemtoDept(AssignGenItemtoDeptBean bb) {
		Connection c = null;
		PreparedStatement ps = null;

		AssignGenItemtoDeptBean createdBean = new AssignGenItemtoDeptBean();
		try {
			c = new DBConnection().getconnection(); // Get connection
			String sql = "insert into assitemsettodept(iadpid,genitemid,depid,description,status,username,createdat) "
					+ "values(?,?,?,?,?,now())";
			ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, bb.getGenitemid());
			ps.setString(2, bb.getDepid());
			ps.setString(3, bb.getDescription());
			ps.setString(4, bb.getStatus());
			ps.setString(5, bb.getUsername());
			int affectedRows = ps.executeUpdate();
			if (affectedRows == 0) {

				log.error("Assigning Generic Item to Department failed, no rows affected ");
			}
			try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
				if (generatedKeys.next()) {
					createdBean.setIadpid(String.valueOf(generatedKeys.getInt(1)));
				} else {
					log.error("Assigning Generic Item to Department creation was failed, no ID obtained.");
				}
			}
			createdBean.setGenitemid(bb.getGenitemid());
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

	public AssignGenItemtoDeptBean get(AssignGenItemtoDeptBean bean) throws SQLException {

		String sql = "select genitemid,depid,status,username from assitemsettodept "
				+ "where genitemid=? and depid=? LIMIT 1";

		try (Connection con = new DBConnection().getconnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, bean.getGenitemid());
			ps.setString(2, bean.getDepid());
			
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					AssignGenItemtoDeptBean result = new AssignGenItemtoDeptBean();
					result.setGenitemid(rs.getString("genitemid"));
					result.setDepid(rs.getString("depid"));
					result.setStatus(rs.getString("status"));
					return result;
				}
			}
		}
		return null;
	}

	public void assignItemtoDept(int genitemid,String depid, String username, String status) throws SQLException {

		Connection con = null;
		PreparedStatement ps = null;

		try {
			con = new DBConnection().getconnection();

			String sql = "INSERT INTO assitemsettodept (genitemid, depid, description, status , "
					+ "createdat, username) "
					+ "VALUES (?, ?, ?,?, date_format(CURRENT_TIMESTAMP, '%Y-%m-%d %H:%i'), ?)";
			
			ps = con.prepareStatement(sql);
			
			ps.setString(1, String.valueOf(genitemid));
			ps.setString(2, depid);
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
	
	public AssignGenItemtoDeptBean getAlreadyAssignedItemtoDept(String genitemid, String depid) {
		AssignGenItemtoDeptBean bbean = null;
		try (Connection c = new DBConnection().getconnection();
				PreparedStatement ps = c.prepareStatement("select genitemid,depid,status,username from "
						+ "assitemsettodept where genitemid=? and depid=?")) {
			ps.setString(1, genitemid);
			ps.setString(2, depid);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					bbean = new AssignGenItemtoDeptBean();
					bbean.setGenitemid(rs.getString("genitemid"));
					bbean.setDepid(rs.getString("depid"));
				}
			}
		} catch (SQLException e) {
			log.error(
					"Database error during Assigning Generic Item to Department "
					+ "retrieval for '" + genitemid + "': " + e);
		}
		return bbean;
	}

	public List<AssignGenItemtoDeptBean> getAllAssItemtoDept(AssignGenItemtoDeptBean bb) {

		List<AssignGenItemtoDeptBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("select g.genitemid,g.genitem as itemname,g.photo as photo,"
				+ "d.depid as depid,d.departmentname as departmentname,a.iadpid as iadpid, a.genitemid,a.depid,"
				+ "a.username,a.status,a.description "
				+ " from assitemsettodept as a join genericitem as g on g.genitemid=a.genitemid "
				+ "join departmenttype as d on d.depid=a.depid ");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();

		if (bb != null) {
			if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
				conditions.add("d.depid = ?");
				parameters.add(bb.getDepid());
			}
			if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
				conditions.add("a.genitemid = ?");
				parameters.add(bb.getGenitemid());
			}

			if (bb.getDeptname() != null && !bb.getDeptname().isEmpty()) {
				conditions.add("departmentname = ?");
				parameters.add(bb.getDeptname());
			}
			if (bb.getGenitemname() != null && !bb.getGenitemname().isEmpty()) {
				conditions.add("itemname = ?");
				parameters.add(bb.getGenitemname());
			}

			if (bb.getIadpid() != null && !bb.getIadpid().isEmpty()) {
				conditions.add("iadpid = ?");
				parameters.add(bb.getIadpid());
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
					AssignGenItemtoDeptBean currentBb = new AssignGenItemtoDeptBean();
					currentBb.setGenitemid(rs.getString("a.genitemid"));
					currentBb.setDepid(rs.getString("a.depid"));
					currentBb.setDeptname(rs.getString("departmentname"));
					currentBb.setGenitemname(rs.getString("itemname"));
					currentBb.setIadpid(rs.getString("iadpid"));
					currentBb.setUsername(rs.getString("a.username"));
					currentBb.setStatus(rs.getString("a.status"));
					currentBb.setDescription(rs.getString("a.description"));
					baseClasses.add(currentBb);
				}
			}
		} catch (SQLException e) {
			log.error("Error retrieving Assigning Generic Item to Department with "
					+ "complete list(filter applied): "
					+ e.getMessage());
		}
		return baseClasses;
	}

	public boolean deleteAssignedItemintoDept(AssignGenItemtoDeptBean sb) {
		boolean deletionSuccessful = false; // Initialize status to false
		Connection connection = new DBConnection().getconnection();
		String iadpid = sb.getIadpid();
		int rowsAffected = 0;

		// Basic validation for the ID
		if (iadpid == null || iadpid.trim().isEmpty()) {
			log.warn("DAO: Attempt to delete Assigning Generic Item to "
					+ "Department with null or empty ID. Returning false.");
			// No exception thrown, just log and return false
			return false;
		}

		// Use try-with-resources for automatic closing of Connection and
		// PreparedStatement
		try (PreparedStatement ps = connection.prepareStatement("delete from assitemsettodept where iadpid=?")) {

			connection.setAutoCommit(false); // Start transaction

			ps.setString(1, iadpid);
			rowsAffected = ps.executeUpdate(); // Execute delete

			if (rowsAffected > 0) {
				connection.commit(); // Commit transaction if successful
				log.info("DAO: Successfully deleted Assigning Generic Item to Department with ID: " + iadpid);
				deletionSuccessful = true; // Set flag to true on success
			} else {
				connection.rollback(); // Rollback if no rows were affected (ID not found)
				log.warn("DAO: No Assigning Generic Item to Department with ID: " + iadpid + " for deletion."
						+ "Rolling back and returning false.");
				// deletionSuccessful remains false
			}
		} catch (SQLException e) {
			// Log the SQL exception details
			log.error("DAO: Database error during deletion of Assigning Generic Item to Department with ID: " + iadpid
					+ ". Error: " + e.getMessage(), e);
			try {
				// Attempt rollback on error
				if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
					connection.rollback();
				}
			} catch (SQLException rollbackEx) {
				log.error(
						"DAO: Error during rollback after failed deletion of Assigning Generic Item to Department with ID: "
								+ iadpid + ". Error: " + rollbackEx.getMessage(),
						rollbackEx);
			}
			// deletionSuccessful remains false
		} catch (Exception e) {
			// Catch any other unexpected exceptions
			log.error("DAO: An unexpected error occurred while deleting Assigning Generic Item to Department with ID: "
					+ iadpid + ". Error: " + e.getMessage(), e);
			// deletionSuccessful remains false
		}
		return deletionSuccessful; // Return the final status
	}
	
public List<AssignGenItemtoDeptBean> searchGenItems(String itemname,String depid) {
		
	    List<AssignGenItemtoDeptBean> list = new ArrayList<>();
	    
	    String sql;
	   
	    sql ="select a.iadpid,g.genitemid,g.genitem,g.photo,d.departmentname,d.depcode from assitemsettodept as a "
	    		+ "join genericitem as g on g.genitemid=a.genitemid join departmenttype as d on d.depid=a.depid "
	    		+ "where a.depid=? and g.genitem like ? or g.genitem like CONCAT('% ', ?) LIMIT 5";
	    
		/*
		 * sql = "select genitemid, genitem, photo from genericitem " +
		 * "where genitem LIKE ? OR genitem LIKE CONCAT('% ', ?) LIMIT 5";
		 */
	   
	    try (Connection cn = new DBConnection().getconnection();
	         PreparedStatement ps = cn.prepareStatement(sql)) {
	    	
	    	ps.setString(1,depid);
	        ps.setString(2, itemname + "%");
	        ps.setString(3, itemname + "%");
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	            	AssignGenItemtoDeptBean bean = new AssignGenItemtoDeptBean();
	                bean.setGenitemid(rs.getString("g.genitemid"));
	                bean.setDepcode(rs.getString("d.depcode"));
	                bean.setGenitemname(rs.getString("g.genitem"));
	                bean.setPhoto(rs.getString("g.photo")); 
	                bean.setIadpid(rs.getString("a.iadpid"));
	                list.add(bean);
	            }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}
}