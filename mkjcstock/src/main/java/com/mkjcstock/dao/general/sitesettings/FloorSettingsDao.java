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

import com.mkjcstock.bean.general.sitesettings.floor.FloorSettingsBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.exception.DatabaseConnectionException;



public class FloorSettingsDao {
	
	final static Logger log = LogManager.getLogger(FloorSettingsDao.class);

		public FloorSettingsBean create(FloorSettingsBean bb) 
			{
			Connection c = null;
	        PreparedStatement ps = null;
	        FloorSettingsBean createdBean = new FloorSettingsBean();

	        try {
	            c = new DBConnection().getconnection(); // Get connection
           
	            String sql = "insert into floor(bloid,floorname,alias,description,status) values(?,?,?,?,?)";
	            ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); 

	            ps.setString(1, bb.getBloid());
	            ps.setString(2, bb.getFloorname());
	            ps.setString(3, bb.getAlias());
	           // ps.setString(4, bb.getFloorcode());
	            ps.setString(4, bb.getDescription());
	            ps.setString(5, bb.getStatus());
	            int affectedRows = ps.executeUpdate();

	            if (affectedRows == 0) {
	                
	                log.error("Creating Floor name failed, no rows affected ");
	            }
	            
	            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
	                if (generatedKeys.next()) {
	                    createdBean.setBloid(String.valueOf(generatedKeys.getInt(1))); 
	                } else {
	                    
	                	log.error("Creating Floor name failed, no ID obtained.");
	                }
	            }
	            createdBean.setFloorname(bb.getFloorname()); 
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

		public FloorSettingsBean get(String floorname,String bloid)  { 
			FloorSettingsBean bbean = null; 
              try (Connection c = new DBConnection().getconnection(); 
	             PreparedStatement ps = c.prepareStatement("select floorname from floor where floorname=? and bloid=?")) {
	            ps.setString(1, floorname); 
	            ps.setString(2, bloid);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) { 
	                    bbean = new FloorSettingsBean();
	                    bbean.setFloorname(rs.getString("floorname"));
	                    bbean.setBloid(rs.getString("bloid"));
	                    }
	                }
	        } catch (SQLException e) {
	            log.error("Database error during floor name retrieval for '" + floorname + "': "+e);
	        }
	        return bbean; 
	    }
		
		public List<FloorSettingsBean> getAllFloorNamelist(FloorSettingsBean bb) {
			
	        List<FloorSettingsBean> baseClasses = new ArrayList<>();
	        StringBuilder sqlBuilder = new StringBuilder("select b.bloid as bloid,f.floid as floid,"
	        		+ "b.blockname as blockname,f.floorname as floorname,f.floorcode as floorcode,"
	        		+ "f.alias as alias,b.blockcode as blockcode,f.description as description,f.status as status"
	        		+ " from floor as f join block as b on f.bloid=b.bloid");
	        List<String> conditions = new ArrayList<>();
	        List<Object> parameters = new ArrayList<>();

	        if (bb != null) {
	            if (bb.getBloid() != null && !bb.getBloid().isEmpty()) {
	                conditions.add(" f.bloid = ?");
	                parameters.add(bb.getBloid());
	            }
	            if (bb.getFloid() != null && !bb.getFloid().isEmpty()) {
	                conditions.add(" f.floid = ?");
	                parameters.add(bb.getFloid());
	            }
	            if (bb.getFloorname() != null && !bb.getFloorname().isEmpty()) {
	                conditions.add(" floorname = ?");
	                parameters.add(bb.getFloorname());
	            }
	            if (bb.getFloorcode() != null && !bb.getFloorcode().isEmpty()) {
	                conditions.add(" floorcode = ?");
	                parameters.add(bb.getFloorcode());
	            }
	            if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
	                conditions.add("f.status = ?"); 
	                parameters.add(bb.getStatus()); 
	            }
	            if (bb.getAlias() != null && !bb.getAlias().isEmpty()) {
	                conditions.add(" alias = ?"); 
	                parameters.add(bb.getAlias()); 
	            }
	            if (bb.getBlockname() != null && !bb.getBlockname().isEmpty()) {
	                conditions.add(" blockname = ?"); 
	                parameters.add(bb.getBlockname()); 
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
	                	FloorSettingsBean currentBb = new FloorSettingsBean();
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
		
public List<FloorSettingsBean> getFilterBasedFloorNameListDetails(FloorSettingsBean bb) {
			List<FloorSettingsBean> baseClasses = new ArrayList<>();
	        StringBuilder sqlBuilder = new StringBuilder("select b.bloid as bloid,f.floid as floid,"
	        		+ "b.blockname as blockname,f.floorname as floorname,f.floorcode as floorcode,"
	        		+ "f.alias as alias,b.blockcode as blockcode,f.description as description,f.status as status"
	        		+ " from floor as f join block as b on f.bloid=b.bloid");
	        List<String> conditions = new ArrayList<>();
	        List<Object> parameters = new ArrayList<>();

	        if (bb != null) {
	            if (bb.getBloid() != null && !bb.getBloid().isEmpty()) {
	                conditions.add(" b.bloid = ?");
	                parameters.add(bb.getBloid());
	            }
	            if (bb.getFloid() != null && !bb.getFloid().isEmpty()) {
	                conditions.add(" f.floid = ?");
	                parameters.add(bb.getFloid());
	            }
	            if (bb.getFloorname() != null && !bb.getFloorname().isEmpty()) {
	                conditions.add("f.floorname = ?");
	                parameters.add(bb.getFloorname());
	            }
	            if (bb.getFloorcode() != null && !bb.getFloorcode().isEmpty()) {
	                conditions.add(" f.floorcode = ?");
	                parameters.add(bb.getFloorcode());
	            }
	            if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
	                conditions.add("f.status = ?"); 
	                parameters.add(bb.getStatus()); 
	            }
	            if (bb.getAlias() != null && !bb.getAlias().isEmpty()) {
	                conditions.add(" f.alias = ?"); 
	                parameters.add(bb.getAlias()); 
	            }
	            if (bb.getBlockname() != null && !bb.getBlockname().isEmpty()) {
	                conditions.add(" b.blockname = ?"); 
	                parameters.add(bb.getBlockname()); 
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
	                	FloorSettingsBean currentBb = new FloorSettingsBean();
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
				public List<FloorSettingsBean> getFloornameList()
				{
					FloorSettingsBean bb=null;
					Connection cn=null;
					List<FloorSettingsBean> al=new ArrayList<FloorSettingsBean>();
					ResultSet rs=null;
					PreparedStatement s=null;
					try {
						cn=new DBConnection().getconnection();
						cn.setAutoCommit(false);
						s = cn.prepareStatement("select f.bloid,f.floid,b.blockname,f.floorname,f.floorcode,"
								+ "	f.alias,b.blockcode,f.description,f.status from floor as f "
								+ " join block as b where f.bloid=b.bloid");
					
						rs = s.executeQuery();
						cn.commit();
						while(rs.next())
						{
							bb=new FloorSettingsBean();
							bb.setFloid(rs.getString("f.floid"));
							bb.setFloorname(rs.getString("f.floorname"));
							bb.setFloorcode(rs.getString("f.floorcode"));
							bb.setBloid(rs.getString("f.bloid"));
							bb.setBlockname(rs.getString("b.blockname"));
							bb.setAlias(rs.getString("f.alias"));
							bb.setDescription(rs.getString("f.description"));
							bb.setStatus(rs.getString("f.status"));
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
				
				public List<FloorSettingsBean> getStatusBasedFloorList(FloorSettingsBean bb)
				{
					Connection cn=null;
					List<FloorSettingsBean> al=new ArrayList<FloorSettingsBean>();
					ResultSet rs=null;
					PreparedStatement s=null;
					try {
						cn=new DBConnection().getconnection();
						cn.setAutoCommit(false);
						s = cn.prepareStatement("select floid,bloid,floorname,floorcode,alias,description,"
								+ "status from floor where status=?");
						s.setString(1, bb.getStatus());
						rs = s.executeQuery();
						cn.commit();
						while(rs.next())
						{
							bb=new FloorSettingsBean();
							bb.setFloorname(rs.getString("floorname"));
							bb.setFloid(rs.getString("floid"));
							bb.setBloid(rs.getString("bloid"));
							bb.setFloorcode(rs.getString("floorcode"));
							bb.setAlias(rs.getString("alias"));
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
				
				public List<FloorSettingsBean> getFloornameDetail(FloorSettingsBean bb) {
					List<FloorSettingsBean> list=null;
					FloorSettingsBean bbean=null;
					Connection c=null;
					PreparedStatement ps=null;
					ResultSet rs=null;
					try {
						list=new ArrayList<FloorSettingsBean>();
						bbean=new FloorSettingsBean();
						c=new DBConnection().getconnection();
						c.setAutoCommit(false);
						ps=c.prepareStatement("select f.bloid,f.floid,b.blockname,f.floorname,f.floorcode,"
								+ "	f.alias,b.blockcode,f.description,f.status from floor as f "
								+ "	join block as b where f.bloid=b.bloid where bloid=?");
						ps.setString(1, bb.getFloid());
						rs=ps.executeQuery();
						c.commit();
						while(rs.next())
						{
							bbean=new FloorSettingsBean();
							bbean.setBloid(rs.getString("f.bloid"));
							bbean.setFloorname(rs.getString("f.floorname"));
							bbean.setFloorcode(rs.getString("f.floorcode"));
							bbean.setBlockname(rs.getString("b.blockname"));
							bbean.setBlockcode(rs.getString("b.blockcode"));
							bbean.setAlias(rs.getString("f.alias"));
							bbean.setDescription(rs.getString("f.description"));
							bbean.setStatus(rs.getString("f.status"));
							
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
				
				public boolean updateFloorName(FloorSettingsBean cb) {
					
					Connection c = null;
					PreparedStatement ps = null;
					boolean updateSuccessfulm = false;
					String floid = cb.getFloid();
					FloorSettingsBean sbean = null;
					try {
						sbean = new FloorSettingsBean();
						c = new DBConnection().getconnection();
						ps = c.prepareStatement("update floor set floorname=?,bloid=?,description=?,status=? where floid=?");
						c.setAutoCommit(false);
						ps.setString(1, cb.getFloorname());
						ps.setString(2, cb.getBloid());
						ps.setString(3, cb.getDescription());
						ps.setString(4, cb.getStatus());
						ps.setString(5, floid);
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
			            log.error("SQL Error during Floor name details update for Floor id: " + floid, e);
			            try {
			                if (c != null && !c.isClosed()) {
			                    log.info("Attempting rollback for Floor id details: " + floid);
			                    c.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("Error during rollback for Floor details id: " + floid, rollbackEx);
			            }
			            
			            throw new DatabaseConnectionException("Database error occurred while updating Floor details for ID: " + floid, e);

			       
						}finally {
						      new DBConnection().closeConnection(c);
						        
					}
					return updateSuccessfulm;
					}
		
				

				public boolean deleteFloorName(FloorSettingsBean sb) {
			        boolean deletionSuccessful = false; // Initialize status to false
			        Connection connection = new DBConnection().getconnection();
			        String floid = sb.getFloid();
			        int rowsAffected = 0;

			        // Basic validation for the ID
			        if (floid == null || floid.trim().isEmpty()) {
			            log.warn("DAO: Attempt to delete Floor name with null or empty ID. Returning false.");
			            // No exception thrown, just log and return false
			            return false;
			        }

			        // Use try-with-resources for automatic closing of Connection and PreparedStatement
			        try (
			             PreparedStatement ps = connection.prepareStatement("delete from floor where floid=?")) {

			            connection.setAutoCommit(false); // Start transaction

			            ps.setString(1, floid);
			            rowsAffected = ps.executeUpdate(); // Execute delete

			            if (rowsAffected > 0) {
			                connection.commit(); // Commit transaction if successful
			                log.info("DAO: Successfully deleted Floor with ID: " + floid);
			                deletionSuccessful = true; // Set flag to true on success
			            } else {
			                connection.rollback(); // Rollback if no rows were affected (ID not found)
			                log.warn("DAO: No Floor name found with ID: " + floid + " for deletion. Rolling back and returning false.");
			                // deletionSuccessful remains false
			            }

			        } catch (SQLException e) {
			            // Log the SQL exception details
			            log.error("DAO: Database error during deletion of Floor with ID: " + floid + ". Error: " + e.getMessage(), e);
			            try {
			                // Attempt rollback on error
			                if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
			                     connection.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("DAO: Error during rollback after failed deletion of Floor with ID: " + floid + ". Error: " + rollbackEx.getMessage(), rollbackEx);
			            }
			            // deletionSuccessful remains false
			        } catch (Exception e) {
			            // Catch any other unexpected exceptions
			            log.error("DAO: An unexpected error occurred while deleting Floor with ID: " + floid + ". Error: " + e.getMessage(), e);
			            // deletionSuccessful remains false
			        }

			        return deletionSuccessful; // Return the final status
			    }
								
				public int getActiveFloorCount(FloorSettingsBean tb)
				{
					int i = 0;
					String statusname=tb.getStatus();
					Connection cd=null;
					ResultSet rs2=null;
					PreparedStatement ps2=null;
					try {
								 cd=new DBConnection().getconnection();
								 ps2=cd.prepareStatement("select count(*) from floor where status=?");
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
