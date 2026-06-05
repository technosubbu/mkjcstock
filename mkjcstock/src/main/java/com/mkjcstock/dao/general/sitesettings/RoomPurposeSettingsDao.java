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

public class RoomPurposeSettingsDao {
	
	final static Logger log = LogManager.getLogger(RoomPurposeSettingsDao.class);

		public RoomSettingsBean createRoomPurpose(RoomSettingsBean bb) 
			{
			Connection c = null;
	        PreparedStatement ps = null;
	        RoomSettingsBean createdBean = new RoomSettingsBean();

	        try {
	            c = new DBConnection().getconnection(); // Get connection
           
	            String sql = "insert into purposeofroom(roompurpose,description,status) values(?,?,?)";
	            ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); 

	            ps.setString(1, bb.getRoompurpose());
	            ps.setString(2, bb.getDescription());
	            ps.setString(3, bb.getStatus());
	            int affectedRows = ps.executeUpdate();
	            if (affectedRows == 0) {
              
	                log.error("Creating room purpose name failed, no rows affected ");
	            }
	            
	            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
	                if (generatedKeys.next()) {
	                    createdBean.setRpid(String.valueOf(generatedKeys.getInt(1))); 
	                } else {
	                    
	                	log.error("Creating Room purpose creation failed, no ID obtained.");
	                }
	            }
	            createdBean.setRoompurpose(bb.getRoompurpose()); 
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

		public RoomSettingsBean getRoomPurpose(String roompurpose)  { 
			RoomSettingsBean bbean = null; 
              try (Connection c = new DBConnection().getconnection(); 
	             PreparedStatement ps = c.prepareStatement("select roompurpose from purposeofroom where roompurpose=?")) {
	            ps.setString(1, roompurpose); 
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) { 
	                    bbean = new RoomSettingsBean();
	                    bbean.setRoompurpose(rs.getString("roompurpose"));
	                    
	                    }
	                }
	        } catch (SQLException e) {
	            log.error("Database error during room purpose retrieval for '" + roompurpose + "': "+e);
	        }
	        return bbean; 
	    }
		
		public List<RoomSettingsBean> getAllRoomPurposeNamelist(RoomSettingsBean bb) {
			
	        List<RoomSettingsBean> baseClasses = new ArrayList<>();
	        StringBuilder sqlBuilder = new StringBuilder("select rpid,roompurpose,description,status from purposeofroom");
	        List<String> conditions = new ArrayList<>();
	        List<Object> parameters = new ArrayList<>();

	        if (bb != null) {
	            if (bb.getRpid() != null && !bb.getRpid().isEmpty()) {
	                conditions.add("rpid = ?");
	                parameters.add(bb.getRpid());
	            }
	            
	            if (bb.getRoompurpose()!= null && !bb.getRoompurpose().isEmpty()) {
	                conditions.add("roompurpose = ?");
	                parameters.add(bb.getRoompurpose());
	            }
	           
	            if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
	                conditions.add("status = ?"); 
	                parameters.add(bb.getStatus()); 
	            }
	           
	        	}

	        if (!conditions.isEmpty()) {
	            sqlBuilder.append(" where ").append(String.join(" and ", conditions));
	           // System.out.println("Final SQL: " + sqlBuilder.toString());
	            //System.out.println("Parameters: " + parameters);
	        }

	        try (Connection cn = new DBConnection().getconnection();
	             PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {

	            for (int i = 0; i < parameters.size(); i++) {
	                s.setObject(i + 1, parameters.get(i));
	            }
	            try (ResultSet rs = s.executeQuery()) {
	                while (rs.next()) {
	                	RoomSettingsBean currentBb = new RoomSettingsBean();
	                	currentBb.setRpid(rs.getString("rpid"));
	                	currentBb.setRoompurpose(rs.getString("roompurpose"));
	                    currentBb.setDescription(rs.getString("description"));
	                    currentBb.setStatus(rs.getString("status"));
	                    baseClasses.add(currentBb);
	                }
	            }
	        } catch (SQLException e) {
	            log.error("Error retrieving room purpose with filter: " + e.getMessage());
	        }
	        return baseClasses;
	    }
		
		public List<RoomSettingsBean> getAllRoomNumberlist(RoomSettingsBean bb) {
			
	        List<RoomSettingsBean> baseClasses = new ArrayList<>();
	        StringBuilder sqlBuilder = new StringBuilder("select r.romid as roomid,f.bloid as bloid,r.roomnumber as roomnumber,"
	        		+ "f.floid as floid,rp.roompurpose as purposeofroom,r.status as roomstatus,r.rpid as rpid,"
	        		+ "b.blockname as blockname,f.floorname as floorname,f.floorcode as floorcode,"
	        		+ "f.alias as alias,b.blockcode as blockcode,f.description as description,f.status as status"
	        		+ " from room as r join roompurpose as rp on rp.rpid=r.rpid "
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
	                	currentBb.setFloid(rs.getString("floid"));
	                	currentBb.setBloid(rs.getString("bloid"));
	                    currentBb.setBlockname(rs.getString("blockname"));
	                    currentBb.setFloorname(rs.getString("floorname"));
	                    currentBb.setFloorcode(rs.getString("floorcode"));
	                    currentBb.setBlockcode(rs.getString("blockcode"));
	                    currentBb.setAlias(rs.getString("alias"));
	                    currentBb.setDescription(rs.getString("description"));
	                    currentBb.setStatus(rs.getString("status"));
	                    baseClasses.add(currentBb);
	                }
	            }
	        } catch (SQLException e) {
	            log.error("Error retrieving block name with filter: " + e.getMessage());
	        }
	        return baseClasses;
	    }
		
		
		//Get all Department List
				public List<RoomSettingsBean> getRoompurposeList()
				{
					RoomSettingsBean bb=null;
					Connection cn=null;
					List<RoomSettingsBean> al=new ArrayList<RoomSettingsBean>();
					ResultSet rs=null;
					PreparedStatement s=null;
					try {
						cn=new DBConnection().getconnection();
						cn.setAutoCommit(false);
						s = cn.prepareStatement("select rpid,roompurpose,description,status from purposeofroom");
					
						rs = s.executeQuery();
						cn.commit();
						while(rs.next())
						{
							bb=new RoomSettingsBean();
							bb.setRpid(rs.getString("rpid"));
							bb.setRoompurpose(rs.getString("roompurpose"));
							bb.setDescription(rs.getString("description"));
							bb.setStatus(rs.getString("status"));
							al.add(bb);
						}
					} catch (SQLException e) {
					
						log.error(e.getMessage());
					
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
							log.error(e.getMessage());	 
						 }
						 }
					return al;
				}	
				
				public List<RoomSettingsBean> getStatusBasedRoomPurposeList(RoomSettingsBean bb)
				{
					Connection cn=null;
					List<RoomSettingsBean> al=new ArrayList<RoomSettingsBean>();
					ResultSet rs=null;
					PreparedStatement s=null;
					try {
						cn=new DBConnection().getconnection();
						cn.setAutoCommit(false);
						s = cn.prepareStatement("select rpid,roompurpose,description,status from purposeofroom where status=?");
						s.setString(1, bb.getStatus());
						rs = s.executeQuery();
						cn.commit();
						while(rs.next())
						{
							bb=new RoomSettingsBean();
							bb.setRoompurpose(rs.getString("roompurpose"));
							bb.setRpid(rs.getString("rpid"));
							bb.setDescription(rs.getString("description"));
							bb.setStatus(rs.getString("status"));
							al.add(bb);
						}
					} catch (SQLException e) {
					log.error(e.getMessage());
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
							log.error(e.getMessage()); 
						 }
						 }
					return al;
				}	
				
				public List<RoomSettingsBean> getRoomPurposeDetail(RoomSettingsBean bb) {
					List<RoomSettingsBean> list=null;
					RoomSettingsBean bbean=null;
					Connection c=null;
					PreparedStatement ps=null;
					ResultSet rs=null;
					try {
						list=new ArrayList<RoomSettingsBean>();
						bbean=new RoomSettingsBean();
						c=new DBConnection().getconnection();
						c.setAutoCommit(false);
						ps=c.prepareStatement("select rpid,roompurpose,description,status from purposeofroom where rpid=?");
						ps.setString(1, bb.getRpid());
						rs=ps.executeQuery();
						c.commit();
						while(rs.next())
						{
							bbean=new RoomSettingsBean();
							bbean.setRpid(rs.getString("rpid"));
							bbean.setRoompurpose(rs.getString("roompurpose"));
							bbean.setDescription(rs.getString("description"));
							bbean.setStatus(rs.getString("status"));
							list.add(bbean);
						}
					} catch (SQLException e) {
						
						log.error(e.getMessage());
						try{
							c.rollback();
						}
						catch(SQLException e1)
						{
							log.error(e1.getMessage());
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
							log.error(e.getMessage()); 
						 }
						}
					return list;
				}
				
				public boolean updateRoomPurpose(RoomSettingsBean cb) {
					
					Connection c = null;
					PreparedStatement ps = null;
					boolean updateSuccessfulm = false;
					String rpid = cb.getRpid();
					RoomSettingsBean sbean = null;
					try {
						sbean = new RoomSettingsBean();
						c = new DBConnection().getconnection();
						ps = c.prepareStatement("update purposeofroom set roompurpose=?,rpid=?,description=?,status=? where rpid=?");
						c.setAutoCommit(false);
						ps.setString(1, cb.getRoompurpose());
						ps.setString(2, cb.getRpid());
						ps.setString(3, cb.getDescription());
						ps.setString(4, cb.getStatus());
						ps.setString(5, rpid);
						int rowsAffected=ps.executeUpdate();
						if (rowsAffected > 0) {
							updateSuccessfulm=true;
							
							c.commit();
							sbean.setFloorname(cb.getFloorname());
							}
						else {
			                c.rollback(); 
			                updateSuccessfulm=false;
			                 }
					} catch (SQLException e) {
			            log.error("SQL Error during Room Purpose details update for Room purpose id: " + rpid, e);
			            try {
			                if (c != null && !c.isClosed()) {
			                    log.info("Attempting rollback for Room purpose id details: " + rpid);
			                    c.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("Error during rollback for Room Purpose details id: " + rpid, rollbackEx);
			            }
			            
			            throw new DatabaseConnectionException("Database error occurred while updating Room purpose details for ID: " + rpid, e);

			       
						}finally {
						      new DBConnection().closeConnection(c);
						        
					}
					return updateSuccessfulm;
					}
		
				

				public boolean deleteRoomPurpose(RoomSettingsBean sb) {
			        boolean deletionSuccessful = false; // Initialize status to false
			        Connection connection = new DBConnection().getconnection();
			        String rpid = sb.getRpid();
			        int rowsAffected = 0;

			        // Basic validation for the ID
			        if (rpid == null || rpid.trim().isEmpty()) {
			            log.warn("DAO: Attempt to delete Room Purpose name with null or empty ID. Returning false.");
			            // No exception thrown, just log and return false
			            return false;
			        }

			        // Use try-with-resources for automatic closing of Connection and PreparedStatement
			        try (
			             PreparedStatement ps = connection.prepareStatement("delete from purposeofroom where rpid=?")) {

			            connection.setAutoCommit(false); // Start transaction

			            ps.setString(1, rpid);
			            rowsAffected = ps.executeUpdate(); // Execute delete

			            if (rowsAffected > 0) {
			                connection.commit(); // Commit transaction if successful
			                log.info("DAO: Successfully deleted Room purpose with ID: " + rpid);
			                deletionSuccessful = true; // Set flag to true on success
			            } else {
			                connection.rollback(); // Rollback if no rows were affected (ID not found)
			                log.warn("DAO: No Room purpose with ID: " + rpid + " for deletion. Rolling back and returning false.");
			                // deletionSuccessful remains false
			            }

			        } catch (SQLException e) {
			            // Log the SQL exception details
			            log.error("DAO: Database error during deletion of Room purpose with ID: " + rpid + ". Error: " + e.getMessage(), e);
			            try {
			                // Attempt rollback on error
			                if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
			                     connection.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("DAO: Error during rollback after failed deletion of Room purpose with ID: " + rpid + ". Error: " + rollbackEx.getMessage(), rollbackEx);
			            }
			            // deletionSuccessful remains false
			        } catch (Exception e) {
			            // Catch any other unexpected exceptions
			            log.error("DAO: An unexpected error occurred while deleting Room purpose with ID: " + rpid + ". Error: " + e.getMessage(), e);
			            // deletionSuccessful remains false
			        }

			        return deletionSuccessful; // Return the final status
			    }
								
				public int getActiveRoompurposeCount(RoomSettingsBean tb)
				{
					int i = 0;
					String statusname=tb.getStatus();
					Connection cd=null;
					ResultSet rs2=null;
					PreparedStatement ps2=null;
					try {
								 cd=new DBConnection().getconnection();
								 ps2=cd.prepareStatement("select count(*) from purposeofroom where status=?");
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