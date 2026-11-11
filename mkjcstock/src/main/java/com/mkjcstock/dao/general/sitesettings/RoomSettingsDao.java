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

import com.mkjcstock.bean.general.sitesettings.room.RoomSettingsBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.exception.DatabaseConnectionException;

public class RoomSettingsDao {
	
	final static Logger log = LogManager.getLogger(RoomSettingsDao.class);

		public RoomSettingsBean createRoomNumber(RoomSettingsBean bb) 
			{
			Connection c = null;
	        PreparedStatement ps = null;
	        RoomSettingsBean createdBean = new RoomSettingsBean();
	        try {
	            c = new DBConnection().getconnection(); // Get connection
                String sql = "insert into room(bloid,floid,rpid,roomnumber,description,status) values(?,?,?,?,?,?)";
	            ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); 
	            ps.setString(1, bb.getBloid());
	            ps.setString(2, bb.getFloid());
	            ps.setString(3, bb.getRpid());
	            ps.setString(4, bb.getRoomnumber());
	            ps.setString(5, bb.getDescription());
	            ps.setString(6, bb.getStatus());
	            int affectedRows = ps.executeUpdate();
	            if (affectedRows == 0) {
              
	                log.error("Creating room number failed, no rows affected ");
	            }
	            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
	                if (generatedKeys.next()) {
	                    createdBean.setRomid(String.valueOf(generatedKeys.getInt(1))); 
	                } else {
	                   	log.error("Creating Room Number creation failed, no ID obtained.");
	                }
	            }
	            		createdBean.setRoomnumber(bb.getRoomnumber()); 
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

		public RoomSettingsBean getRoomNumber(String roomnumber,String bloid,String floid,String rpid)  { 
			RoomSettingsBean bbean = null; 
              try (Connection c = new DBConnection().getconnection(); 
	             PreparedStatement ps = c.prepareStatement("select rpid,roomnumber,bloid,floid from room"
	             		+ " where rpid=? and roomnumber=? and bloid=? and floid=?")) {
	            ps.setString(1, rpid);
	            ps.setString(2, roomnumber);
	            ps.setString(3, bloid);
	            ps.setString(4, floid);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) { 
	                    bbean = new RoomSettingsBean();
	                    bbean.setRoompurpose(rs.getString("roompurpose"));
	                    }
	                }
	        } catch (SQLException e) {
	            log.error("Database error during room number retrieval for '" + roomnumber + "': "+e);
	        }
	        return bbean; 
	    }
		
		public List<RoomSettingsBean> getAllRoomNumberlist(RoomSettingsBean bb) {
			
	        List<RoomSettingsBean> baseClasses = new ArrayList<>();
	      /*  StringBuilder sqlBuilder = new StringBuilder("select r.romid as roomid,r.bloid as bloid,r.roomnumber as roomnumber,"
	        		+ "r.floid as floid,rp.roompurpose as purposeofroom,r.status as roomstatus,r.rpid as rpid,"
	        		+ "b.blockname as blockname,f.floorname as floorname,f.floorcode as floorcode,"
	        		+ "f.alias as alias,b.blockcode as blockcode,f.description as description,r.status as status"
	        		+ " from room as r join purposeofroom as rp on rp.rpid=r.rpid "
	        		+ "join floor as f on r.floid=f.floid join block as b on f.bloid=b.bloid");*/
	        
	        StringBuilder sqlBuilder = new StringBuilder("SELECT r.romid AS roomid, " +
	        			"r.bloid AS bloid,r.roomnumber AS roomnumber,b.blockcode as blockcode, " +
	        			"r.floid AS floid,rp.roompurpose AS purposeofroom, " +
	        			"r.status AS roomstatus,r.rpid AS rpid, " +
	        			"b.blockname AS blockname,f.floorname AS floorname, " +
	        			"f.floorcode AS floorcode, f.alias AS alias, " +
	        			"f.description AS description,r.status AS status " +
	        			"FROM room AS r LEFT JOIN purposeofroom AS rp ON rp.rpid = r.rpid " +
	        			"LEFT JOIN floor AS f ON r.floid = f.floid " +
	        			"LEFT JOIN block AS b ON f.bloid = b.bloid");
	        List<String> conditions = new ArrayList<>();
	        List<Object> parameters = new ArrayList<>();
	        if (bb != null) {
	            if (bb.getBloid() != null && !bb.getBloid().isEmpty()) {
	                conditions.add("r.bloid = ?");
	                parameters.add(bb.getBloid());
	            }
	            if (bb.getFloid() != null && !bb.getFloid().isEmpty()) {
	                conditions.add("r.floid = ?");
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
	        	}
	        	if (!conditions.isEmpty()) {
	        		sqlBuilder.append(" where ").append(String.join(" and ", conditions));
					/*
					 * System.out.println("Final SQL: " + sqlBuilder.toString());
					 * System.out.println("Parameters: " + parameters);
					 */
	        	}
	        try (Connection cn = new DBConnection().getconnection();
	             PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {
	            for (int i = 0; i < parameters.size(); i++) {
	                s.setObject(i + 1, parameters.get(i));
	                }
	            try (ResultSet rs = s.executeQuery()) {
	                while (rs.next()) {
	                	RoomSettingsBean currentBb = new RoomSettingsBean();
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
	                    baseClasses.add(currentBb);
	                }
	            }
	        } catch (SQLException e) {
	            log.error("Error retrieving room number with complete list(filter applied): " + e.getMessage());
	        }
	        return baseClasses;
	    	}
		
		public List<RoomSettingsBean> getRoomNumberPurposelist(RoomSettingsBean bb) {
			List<RoomSettingsBean> baseClasses = new ArrayList<>();
	        StringBuilder sqlBuilder = new StringBuilder("select r.romid as roomid,r.bloid as bloid,r.roomnumber as roomnumber,"
	        		+ "f.floid as floid,rp.roompurpose as purposeofroom,r.status as roomstatus,r.rpid as rpid,"
	        		+ "b.blockname as blockname,f.floorname as floorname,f.floorcode as floorcode,"
	        		+ "f.alias as alias,b.blockcode as blockcode,f.description as description,r.status as status"
	        		+ " from room as r join purposeofroom as rp on rp.rpid=r.rpid "
	        		+ "join floor as f on r.floid=f.floid join block as b on r.bloid=b.bloid");
	        List<String> conditions = new ArrayList<>();
	        List<Object> parameters = new ArrayList<>();

	        if (bb != null) {
	            if (bb.getBloid() != null && !bb.getBloid().isEmpty()) {
	                conditions.add("r.bloid = ?");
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
	                	RoomSettingsBean currentBb = new RoomSettingsBean();
	                	currentBb.setRomid(rs.getString("roomid"));
	                	currentBb.setFloid(rs.getString("floid"));
	                	currentBb.setBloid(rs.getString("r.bloid"));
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
	                    baseClasses.add(currentBb);
	                }
	            }
	        } catch (SQLException e) {
	            log.error("Error retrieving room number with complete list(filter applied): " + e.getMessage());
	        }
	        return baseClasses;
	    	}

public List<RoomSettingsBean> getCabinNameDetailslist(RoomSettingsBean bb) {
	
    List<RoomSettingsBean> baseClasses = new ArrayList<>();
    StringBuilder sqlBuilder = new StringBuilder("select r.romid as roomid,r.bloid as bloid,r.roomnumber as roomnumber,"
    		+ "f.floid as floid,rp.roompurpose as purposeofroom,r.status as roomstatus,r.rpid,"
    		+ "b.blockname as blockname,f.floorname as floorname,f.floorcode as floorcode,"
    		+ "f.alias as alias,b.blockcode as blockcode,f.description as description,r.status as status"
    		+ " from room as r join purposeofroom as rp on rp.rpid=r.rpid "
    		+ "join floor as f on r.floid=f.floid join block as b on r.bloid=b.bloid");
    List<String> conditions = new ArrayList<>();
    List<Object> parameters = new ArrayList<>();

    if (bb != null) {
        if (bb.getBloid() != null && !bb.getBloid().isEmpty()) {
            conditions.add("r.bloid = ?");
            parameters.add(bb.getBloid());
        }
        if (bb.getFloid() != null && !bb.getFloid().isEmpty()) {
            conditions.add("r.floid = ?");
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
            conditions.add("r.status = ?"); 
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
            parameters.add(bb.getRpid());
        }
        if (bb.getRomid() != null && !bb.getRomid().isEmpty()) {
            conditions.add("romid = ?");
            parameters.add(bb.getRomid());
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
            	RoomSettingsBean currentBb = new RoomSettingsBean();
            	currentBb.setRomid(rs.getString("roomid"));
            	currentBb.setFloid(rs.getString("floid"));
            	currentBb.setBloid(rs.getString("r.bloid"));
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
                baseClasses.add(currentBb);
            }
        }
    } catch (SQLException e) {
        log.error("Error retrieving room number with complete list(filter applied): " + e.getMessage());
    }
    return baseClasses;
	}

public List<RoomSettingsBean> getRoomNumberforCabinNameDetailslist(RoomSettingsBean bb) {
	
    List<RoomSettingsBean> baseClasses = new ArrayList<>();
    StringBuilder sqlBuilder = new StringBuilder("select r.romid as roomid,r.bloid as bloid,r.roomnumber as roomnumber,"
    		+ "r.floid as floid,rp.roompurpose as purposeofroom,r.status as roomstatus,r.rpid as rpid,"
    		+ "b.blockname as blockname,f.floorname as floorname,f.floorcode as floorcode,"
    		+ "f.alias as alias,b.blockcode as blockcode,f.description as description,r.status as status"
    		+ " from room as r join purposeofroom as rp on rp.rpid=r.rpid "
    		+ "join floor as f on r.floid=f.floid join block as b on r.bloid=b.bloid");
    List<String> conditions = new ArrayList<>();
    List<Object> parameters = new ArrayList<>();

    if (bb != null) {
        if (bb.getBloid() != null && !bb.getBloid().isEmpty()) {
            conditions.add("r.bloid = ?");
            parameters.add(bb.getBloid());
        }
        if (bb.getFloid() != null && !bb.getFloid().isEmpty()) {
            conditions.add("r.floid = ?");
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
            conditions.add("r.status = ?"); 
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
            conditions.add("r.rpid = ?");
            parameters.add(bb.getRpid());
        }
        if (bb.getRomid() != null && !bb.getRomid().isEmpty()) {
            conditions.add("romid = ?");
            parameters.add(bb.getRomid());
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
            	RoomSettingsBean currentBb = new RoomSettingsBean();
            	currentBb.setRomid(rs.getString("roomid"));
            	currentBb.setFloid(rs.getString("floid"));
            	currentBb.setBloid(rs.getString("r.bloid"));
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
                baseClasses.add(currentBb);
            }
        }
    } catch (SQLException e) {
        log.error("Error retrieving room number with complete list(filter applied): " + e.getMessage());
    }
    return baseClasses;
	}
							
				public boolean updateRoomNumber(RoomSettingsBean cb) {
					System.out.println("getting status is "+cb.getStatus());
					Connection c = null;
					PreparedStatement ps = null;
					boolean updateSuccessfulm = false;
					String romid = cb.getRomid();
					RoomSettingsBean sbean = null;
					try {
						sbean = new RoomSettingsBean();
						c = new DBConnection().getconnection();
						ps = c.prepareStatement("update room set description=?,status=? where romid=?");
						c.setAutoCommit(false);
						
						ps.setString(1, cb.getDescription());
						System.out.println("setting status is "+cb.getStatus());
						ps.setString(2, cb.getStatus());
						ps.setString(3, romid);
						
						int rowsAffected=ps.executeUpdate();
						if (rowsAffected > 0) {
							updateSuccessfulm=true;
							
							c.commit();
							sbean.setRomid(cb.getRomid());
							}
						else {
			                c.rollback(); 
			                updateSuccessfulm=false;
			                 }
					} catch (SQLException e) {
			            log.error("SQL Error during Room number details update for Room number id: " + romid, e);
			            try {
			                if (c != null && !c.isClosed()) {
			                    log.info("Attempting rollback for Room number id details: " + romid);
			                    c.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("Error during rollback for Room number details id: " + romid, rollbackEx);
			            }
			            throw new DatabaseConnectionException("Database error occurred while updating Room number details for ID: " + romid, e);
						}finally {
						      new DBConnection().closeConnection(c);
					    }
					return updateSuccessfulm;
					}
		
				
				
				public boolean deleteRoomNumber(RoomSettingsBean sb) {
			        boolean deletionSuccessful = false; // Initialize status to false
			        Connection connection = new DBConnection().getconnection();
			        String romid = sb.getRomid();
			        int rowsAffected = 0;

			        // Basic validation for the ID
			        if (romid == null || romid.trim().isEmpty()) {
			            log.warn("DAO: Attempt to delete Room number with null or empty ID. Returning false.");
			            // No exception thrown, just log and return false
			            return false;
			        }

			        // Use try-with-resources for automatic closing of Connection and PreparedStatement
			        try (
			             PreparedStatement ps = connection.prepareStatement("delete from room where romid=?")) {

			            connection.setAutoCommit(false); // Start transaction

			            ps.setString(1, romid);
			            rowsAffected = ps.executeUpdate(); // Execute delete

			            if (rowsAffected > 0) {
			                connection.commit(); // Commit transaction if successful
			                log.info("DAO: Successfully deleted Room number with ID: " + romid);
			                deletionSuccessful = true; // Set flag to true on success
			            } else {
			                connection.rollback(); // Rollback if no rows were affected (ID not found)
			                log.warn("DAO: No Room number with ID: " + romid + " for deletion. Rolling back and returning false.");
			                // deletionSuccessful remains false
			            }

			        } catch (SQLException e) {
			            // Log the SQL exception details
			            log.error("DAO: Database error during deletion of Room number with ID: " + romid + ". Error: " + e.getMessage(), e);
			            try {
			                // Attempt rollback on error
			                if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
			                     connection.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("DAO: Error during rollback after failed deletion of Room number with ID: " 
			            + romid + ". Error: " + rollbackEx.getMessage(), rollbackEx);
			            }
			            // deletionSuccessful remains false
			        } catch (Exception e) {
			            // Catch any other unexpected exceptions
			            log.error("DAO: An unexpected error occurred while deleting Room number with ID: " 
			            + romid + ". Error: " + e.getMessage(), e);
			            // deletionSuccessful remains false
			        }
			        return deletionSuccessful; // Return the final status
			    	}
								
				public int getActiveRoomCount(RoomSettingsBean tb)
				{
					int i = 0;
					String statusname=tb.getStatus();
					Connection cd=null;
					ResultSet rs2=null;
					PreparedStatement ps2=null;
					try {
						cd=new DBConnection().getconnection();
						ps2=cd.prepareStatement("select count(*) from room where status=?");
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
							
}