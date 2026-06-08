package com.mkjcstock.dao.general.sitesettings;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.sitesettings.cabin.CabinSettingsBean;

import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.exception.DatabaseConnectionException;

public class CabinSettingsDao {
	
	final static Logger log = LogManager.getLogger(CabinSettingsDao.class);

		public CabinSettingsBean createCabinname(CabinSettingsBean bb) 
			{
			Connection c = null;
	        PreparedStatement ps = null;
	        CabinSettingsBean createdBean = new CabinSettingsBean();
	        try {
	            c = new DBConnection().getconnection(); // Get connection
                String sql = "insert into cabin(bloid,floid,rpid,romid,cabinname,description,status) values(?,?,?,?,?,?,?)";
	            ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); 
	            ps.setString(1, bb.getBloid());
	            ps.setString(2, bb.getFloid());
	            ps.setString(3, bb.getRpid());
	            ps.setString(4, bb.getRomid());
	            ps.setString(5, bb.getCabinname());
	            ps.setString(6, bb.getDescription());
	            ps.setString(7, bb.getStatus());
	            int affectedRows = ps.executeUpdate();
	            if (affectedRows == 0) {
              
	                log.error("Creating cabin failed, no rows affected ");
	            }
	            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
	                if (generatedKeys.next()) {
	                    createdBean.setCabid(String.valueOf(generatedKeys.getInt(1))); 
	                } else {
	                   	log.error("Creating Cabin Number creation failed, no ID obtained.");
	                }
	            }
	            		createdBean.setCabinname(bb.getCabinname()); 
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

		public CabinSettingsBean getCabinname(String cabinname,String bloid,String floid,String rpid,String romid)  {
			
			CabinSettingsBean bbean = null; 
              try (Connection c = new DBConnection().getconnection(); 
	             PreparedStatement ps = c.prepareStatement("select cabinname,bloid,floid,rpid,romid from cabin"
	             		+ " where and cabinname=? and bloid=? and floid=? and rpid=? and romid=?")) {
	            ps.setString(1, cabinname);
	            ps.setString(2, bloid);
	            ps.setString(3, floid);
	            ps.setString(4, rpid);
	            ps.setString(5, romid);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) { 
	                    bbean = new CabinSettingsBean();
	                    bbean.setCabinname(rs.getString("cabinname"));
	                    }
	                }
	        } catch (SQLException e) {
	            log.error("Database error during cabin name retrieval for '" + cabinname + "': "+e);
	        }
	        return bbean; 
	    }
		
		public List<CabinSettingsBean> getAllCabinnamelist(CabinSettingsBean bb) {
			System.out.println("cabid is dao "+bb.getCabid());
	        List<CabinSettingsBean> baseClasses = new ArrayList<>();
	        StringBuilder sqlBuilder = new StringBuilder("select c.cabid as cabid,r.romid as roomid,f.bloid as bloid,r.roomnumber as roomnumber,"
	        		+ "f.floid as floid,rp.roompurpose as purposeofroom,r.status as roomstatus,r.rpid as rpid,"
	        		+ "b.blockname as blockname,f.floorname as floorname,f.floorcode as floorcode,c.cabinname as cabinname,"
	        		+ "f.alias as alias,b.blockcode as blockcode,f.description as description,c.status as status"
	        		+ " from cabin as c join room as r on r.romid=c.romid join purposeofroom as rp on rp.rpid=r.rpid "
	        		+ "join floor as f on r.floid=f.floid join block as b on f.bloid=b.bloid");
	        List<String> conditions = new ArrayList<>();
	        List<Object> parameters = new ArrayList<>();

	        if (bb != null) {
	            if (bb.getBloid() != null && !bb.getBloid().isEmpty()) {
	                conditions.add("bloid = ?");
	                parameters.add(bb.getBloid());
	            }
	            if (bb.getFloid() != null && !bb.getFloid().isEmpty()) {
	                conditions.add("floid = ?");
	                parameters.add(bb.getFloid());
	            }
	            if (bb.getFloorname() != null && !bb.getFloorname().isEmpty()) {
	                conditions.add("floorname = ?");
	                parameters.add(bb.getFloorname());
	            }
	            if (bb.getFloorcode() != null && !bb.getFloorcode().isEmpty()) {
	                conditions.add("floorcode = ?");
	                parameters.add(bb.getFloorcode());
	            }
	            if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
	                conditions.add("status = ?"); 
	                parameters.add(bb.getStatus()); 
	            }
	            if (bb.getAlias() != null && !bb.getAlias().isEmpty()) {
	                conditions.add("alias = ?"); 
	                parameters.add(bb.getAlias()); 
	            }
	            if (bb.getBlockname() != null && !bb.getBlockname().isEmpty()) {
	                conditions.add("blockname = ?"); 
	                parameters.add(bb.getBlockname()); 
	            }
	            if (bb.getRpid() != null && !bb.getRpid().isEmpty()) {
	                conditions.add("rpid = ?");
	                parameters.add(bb.getBloid());
	            }
	            if (bb.getRomid() != null && !bb.getRomid().isEmpty()) {
	                conditions.add("romid = ?");
	                parameters.add(bb.getRomid());
	            }
	            if (bb.getCabid() != null && !bb.getCabid().isEmpty()) {
	                conditions.add("cabid = ?");
	                parameters.add(bb.getCabid());
	            }
	            if (bb.getCabinname() != null && !bb.getCabinname().isEmpty()) {
	                conditions.add("cabinname = ?");
	                parameters.add(bb.getCabinname());
	            }
  
	        	}
	        	if (!conditions.isEmpty()) {
	        		sqlBuilder.append(" where ").append(String.join(" and ", conditions));
	        		System.out.println("Final SQL: " + sqlBuilder.toString());
	        		System.out.println("Parameters: " + parameters);
	        	}

	        try (Connection cn = new DBConnection().getconnection();
	             PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {

	            for (int i = 0; i < parameters.size(); i++) {
	                s.setObject(i + 1, parameters.get(i));
	            }
	            try (ResultSet rs = s.executeQuery()) {
	                while (rs.next()) {
	                	CabinSettingsBean currentBb = new CabinSettingsBean();
	                	currentBb.setCabid(rs.getString("cabid"));
	                	currentBb.setRomid(rs.getString("roomid"));
	                	currentBb.setFloid(rs.getString("floid"));
	                	currentBb.setBloid(rs.getString("bloid"));
	                    currentBb.setBlockname(rs.getString("blockname"));
	                    currentBb.setFloorname(rs.getString("floorname"));
	                    currentBb.setFloorcode(rs.getString("floorcode"));
	                    currentBb.setBlockcode(rs.getString("blockcode"));
	                    currentBb.setRoomnumber(rs.getString("roomnumber"));
	                    currentBb.setRoompurpose(rs.getString("purposeofroom"));
	                    currentBb.setAlias(rs.getString("alias"));
	                    currentBb.setDescription(rs.getString("description"));
	                    currentBb.setStatus(rs.getString("status"));
	                    currentBb.setRpid(rs.getString("rpid"));
	                    currentBb.setCabinname(rs.getString("cabinname"));
	                    baseClasses.add(currentBb);
	                }
	            }
	        } catch (SQLException e) {
	            log.error("Error retrieving cabin name with complete list(filter applied): " + e.getMessage());
	        }
	        return baseClasses;
	    	}
								
		public boolean updateCabinname(CabinSettingsBean cb) {
					
					Connection c = null;
					PreparedStatement ps = null;
					boolean updateSuccessfulm = false;
					String cabid = cb.getCabid();
					CabinSettingsBean sbean = null;
					try {
						sbean = new CabinSettingsBean();
						c = new DBConnection().getconnection();
						ps = c.prepareStatement("update cabin set description=?,status=?,cabinname=? where cabid=?");
						c.setAutoCommit(false);
						
						ps.setString(1, cb.getDescription());
						ps.setString(2, cb.getStatus());
						ps.setString(3, cb.getCabinname());
						ps.setString(4, cabid);
						
						int rowsAffected=ps.executeUpdate();
						if (rowsAffected > 0) {
							updateSuccessfulm=true;
							
							c.commit();
							sbean.setCabid(cb.getCabid());
							}
						else {
			                c.rollback(); 
			                updateSuccessfulm=false;
			                 }
					} catch (SQLException e) {
			            log.error("SQL Error during Cabin name details update for Cabin name id: " + cabid, e);
			            try {
			                if (c != null && !c.isClosed()) {
			                    log.info("Attempting rollback for Cabin Name details: " + cabid);
			                    c.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("Error during rollback for Cabin Name details id: " + cabid, rollbackEx);
			            }
			            throw new DatabaseConnectionException("Database error occurred while updating Cabin name"
			            		+ " details for ID: " + cabid, e);
						}finally {
						      new DBConnection().closeConnection(c);
					    }
					return updateSuccessfulm;
					}
		
				public boolean deleteCabinName(CabinSettingsBean sb) {
			        boolean deletionSuccessful = false; // Initialize status to false
			        Connection connection = new DBConnection().getconnection();
			        String cabid = sb.getCabid();
			        int rowsAffected = 0;

			        // Basic validation for the ID
			        if (cabid == null || cabid.trim().isEmpty()) {
			            log.warn("DAO: Attempt to delete Cabin name with null or empty ID. Returning false.");
			            // No exception thrown, just log and return false
			            return false;
			        }

			        // Use try-with-resources for automatic closing of Connection and PreparedStatement
			        try (
			             PreparedStatement ps = connection.prepareStatement("delete from cabin where cabid=?")) {

			            connection.setAutoCommit(false); // Start transaction

			            ps.setString(1, cabid);
			            rowsAffected = ps.executeUpdate(); // Execute delete

			            if (rowsAffected > 0) {
			                connection.commit(); // Commit transaction if successful
			                log.info("DAO: Successfully deleted Cabin name with ID: " + cabid);
			                deletionSuccessful = true; // Set flag to true on success
			            } else {
			                connection.rollback(); // Rollback if no rows were affected (ID not found)
			                log.warn("DAO: No cabin name with ID: " + cabid + " for deletion. Rolling back and returning false.");
			                // deletionSuccessful remains false
			            }
			        } catch (SQLException e) {
			            // Log the SQL exception details
			            log.error("DAO: Database error during deletion of cabin name with ID: " + cabid + ". Error: " + e.getMessage(), e);
			            try {
			                // Attempt rollback on error
			                if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
			                     connection.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("DAO: Error during rollback after failed deletion of Cabin name with ID: " 
			            + cabid + ". Error: " + rollbackEx.getMessage(), rollbackEx);
			            }
			            // deletionSuccessful remains false
			        } catch (Exception e) {
			            // Catch any other unexpected exceptions
			            log.error("DAO: An unexpected error occurred while deleting Cabin name with ID: " 
			            + cabid + ". Error: " + e.getMessage(), e);
			            // deletionSuccessful remains false
			        }
			        return deletionSuccessful; // Return the final status
			    	}
							
				}