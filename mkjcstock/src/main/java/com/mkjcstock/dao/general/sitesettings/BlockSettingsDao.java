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

import com.mkjcstock.bean.general.sitesettings.block.BlockSettingsBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.exception.DatabaseConnectionException;



public class BlockSettingsDao {
	
	final static Logger log = LogManager.getLogger(BlockSettingsDao.class);

		public BlockSettingsBean create(BlockSettingsBean bb) 
			{
			Connection c = null;
	        PreparedStatement ps = null;
	        BlockSettingsBean createdBean = new BlockSettingsBean();

	        try {
	            c = new DBConnection().getconnection(); // Get connection
           
	            String sql = "insert into block(blockname,alias,description,status) values(?,?,?,?)";
	            ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); 

	            ps.setString(1, bb.getBlockname());
	            ps.setString(2, bb.getAlias());
	            ps.setString(3, bb.getDescription());
	            ps.setString(4, bb.getStatus());
	            int affectedRows = ps.executeUpdate();

	            if (affectedRows == 0) {
	                
	                log.error("Creating Block name failed, no rows affected ");
	            }
	            
	            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
	                if (generatedKeys.next()) {
	                    createdBean.setBloid(String.valueOf(generatedKeys.getInt(1))); 
	                } else {
	                    
	                	log.error("Creating Block failed, no ID obtained.");
	                }
	            }

	            createdBean.setBlockname(bb.getBlockname()); 

	        } catch (SQLException e) {
	        	
	            
	        	log.error("SQL Exception is "+e);
	        	
	        } finally {
	            
	            try {
	                if (ps != null) {
	                    ps.close();
	                }
	            } catch (SQLException e) {
	                System.err.println("Error closing PreparedStatement: " + e.getMessage());
	            }
	            if (c != null) {
				    
				    new DBConnection().closeConnection(c);
				  }
	        }
	        return createdBean;
	    }

		public BlockSettingsBean get(String blockname)  { 
			BlockSettingsBean bbean = null; 
       
	        try (Connection c = new DBConnection().getconnection(); 
	             PreparedStatement ps = c.prepareStatement("select blockname from block where blockname=?")) {
	           

	            ps.setString(1, blockname); 

	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) { 
	                    bbean = new BlockSettingsBean();
	                    
	                    bbean.setBlockname(rs.getString("blockname"));
	                    }
	                }

	        } catch (SQLException e) {
	            log.error("Database error during Block name retrieval for '" + blockname + "': "+e);
	        }
	        return bbean; 
	    }
		
		public List<BlockSettingsBean> getAllBockNamelist(BlockSettingsBean bb) {
	        List<BlockSettingsBean> baseClasses = new ArrayList<>();
	        StringBuilder sqlBuilder = new StringBuilder("select bloid,blockname,alias,blockcode,"
	        		+ "description,status from block");
	        List<String> conditions = new ArrayList<>();
	        List<Object> parameters = new ArrayList<>();

	        if (bb != null) {
	            if (bb.getBloid() != null && !bb.getBloid().isEmpty()) {
	                conditions.add("bloid = ?");
	                parameters.add(bb.getBloid());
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
	                conditions.add("block = ?"); 
	                parameters.add(bb.getBlockname()); 
	            }
	        	}

	        if (!conditions.isEmpty()) {
	            sqlBuilder.append(" where ").append(String.join(" and ", conditions));
	        }

	        try (Connection cn = new DBConnection().getconnection();
	             PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {

	            for (int i = 0; i < parameters.size(); i++) {
	                s.setObject(i + 1, parameters.get(i));
	            }
	            try (ResultSet rs = s.executeQuery()) {
	                while (rs.next()) {
	                	BlockSettingsBean currentBb = new BlockSettingsBean();
	                    currentBb.setBloid(rs.getString("bloid"));
	                    currentBb.setBlockname(rs.getString("blockname"));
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
				public List<BlockSettingsBean> getBlocknameList(BlockSettingsBean bb)
				{
					Connection cn=null;
					List<BlockSettingsBean> al=new ArrayList<BlockSettingsBean>();
					ResultSet rs=null;
					PreparedStatement s=null;
					try {
						cn=new DBConnection().getconnection();
						cn.setAutoCommit(false);
						s = cn.prepareStatement("select bloid,alias,blockname,description,status from block");
					
						rs = s.executeQuery();
						cn.commit();
						while(rs.next())
						{
							bb=new BlockSettingsBean();
							bb.setBloid(rs.getString("bloid"));
							bb.setBlockname(rs.getString("blockname"));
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
				
				public List<BlockSettingsBean> getStatusBasedBlockList(BlockSettingsBean bb)
				{
					Connection cn=null;
					List<BlockSettingsBean> al=new ArrayList<BlockSettingsBean>();
					ResultSet rs=null;
					PreparedStatement s=null;
					try {
						cn=new DBConnection().getconnection();
						cn.setAutoCommit(false);
						s = cn.prepareStatement("select bloid,blockname,alias,description,status from block where status=?");
						s.setString(1, bb.getStatus());
						rs = s.executeQuery();
						cn.commit();
						while(rs.next())
						{
							bb=new BlockSettingsBean();
							bb.setBloid(rs.getString("bloid"));
							bb.setBlockname(rs.getString("blockname"));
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
				
				public List<BlockSettingsBean> getBlocknameDetail(BlockSettingsBean bb) {
					List<BlockSettingsBean> list=null;
					BlockSettingsBean bbean=null;
					Connection c=null;
					PreparedStatement ps=null;
					ResultSet rs=null;
					try {
						list=new ArrayList<BlockSettingsBean>();
						bbean=new BlockSettingsBean();
						c=new DBConnection().getconnection();
						c.setAutoCommit(false);
						ps=c.prepareStatement("select bloid,blockname,alias,description, status from block where bloid=?");
						ps.setString(1, bb.getBloid());
						rs=ps.executeQuery();
						c.commit();
						while(rs.next())
						{
							bbean=new BlockSettingsBean();
							bbean.setBloid(rs.getString("bloid"));
							bbean.setBlockname(rs.getString("blockname"));
							bbean.setAlias(rs.getString("alias"));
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
				
				public boolean updateblock(BlockSettingsBean cb) {
					
					Connection c = null;
					PreparedStatement ps = null;
					boolean updateSuccessfulm = false;
					String bloid = cb.getBloid();
					BlockSettingsBean sbean = null;
					try {
						sbean = new BlockSettingsBean();
						c = new DBConnection().getconnection();
						ps = c.prepareStatement("update block set blockname=?,alias=?,description=?,status=? where bloid=?");
						c.setAutoCommit(false);
						ps.setString(1, cb.getBlockname());
						ps.setString(2, cb.getAlias());
						ps.setString(3, cb.getDescription());
						ps.setString(4, cb.getStatus());
						ps.setString(5, bloid);
						int rowsAffected=ps.executeUpdate();
						if (rowsAffected > 0) {
							updateSuccessfulm=true;
							
							c.commit();
							sbean.setBlockname(cb.getBlockname());
							}
						else {
			                c.rollback(); 
			                updateSuccessfulm=false;
			                 }
					} catch (SQLException e) {
			            log.error("SQL Error during Block name details update for Block id: " + bloid, e);
			            try {
			                if (c != null && !c.isClosed()) {
			                    log.info("Attempting rollback for Block id details: " + bloid);
			                    c.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("Error during rollback for Block details id: " + bloid, rollbackEx);
			            }
			            
			            throw new DatabaseConnectionException("Database error occurred while updating Block details for ID: " + bloid, e);

			       
						}finally {
						      new DBConnection().closeConnection(c);
						        
					}
					return updateSuccessfulm;
					}
		
				

				public boolean deleteblock(BlockSettingsBean sb) {
			        boolean deletionSuccessful = false; // Initialize status to false
			        Connection connection = new DBConnection().getconnection();
			        String bloid = sb.getBloid();
			        int rowsAffected = 0;

			        // Basic validation for the ID
			        if (bloid == null || bloid.trim().isEmpty()) {
			            log.warn("DAO: Attempt to delete block name with null or empty ID. Returning false.");
			            // No exception thrown, just log and return false
			            return false;
			        }

			        // Use try-with-resources for automatic closing of Connection and PreparedStatement
			        try (
			             PreparedStatement ps = connection.prepareStatement("delete from block where bloid=?")) {

			            connection.setAutoCommit(false); // Start transaction

			            ps.setString(1, bloid);
			            rowsAffected = ps.executeUpdate(); // Execute delete

			            if (rowsAffected > 0) {
			                connection.commit(); // Commit transaction if successful
			                log.info("DAO: Successfully deleted block with ID: " + bloid);
			                deletionSuccessful = true; // Set flag to true on success
			            } else {
			                connection.rollback(); // Rollback if no rows were affected (ID not found)
			                log.warn("DAO: No block name found with ID: " + bloid + " for deletion. Rolling back and returning false.");
			                // deletionSuccessful remains false
			            }

			        } catch (SQLException e) {
			            // Log the SQL exception details
			            log.error("DAO: Database error during deletion of block with ID: " + bloid + ". Error: " + e.getMessage(), e);
			            try {
			                // Attempt rollback on error
			                if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
			                     connection.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("DAO: Error during rollback after failed deletion of block with ID: " + bloid + ". Error: " + rollbackEx.getMessage(), rollbackEx);
			            }
			            // deletionSuccessful remains false
			        } catch (Exception e) {
			            // Catch any other unexpected exceptions
			            log.error("DAO: An unexpected error occurred while deleting block with ID: " + bloid + ". Error: " + e.getMessage(), e);
			            // deletionSuccessful remains false
			        }

			        return deletionSuccessful; // Return the final status
			    }
								
				
				
				
				public int getActiveBlockCount(BlockSettingsBean tb)
				{
					int i = 0;
					String statusname=tb.getStatus();
					Connection cd=null;
					ResultSet rs2=null;
					PreparedStatement ps2=null;
					try {
								 cd=new DBConnection().getconnection();
								 ps2=cd.prepareStatement("select count(*) from block where status=?");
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
							log.error(e.getMessage());
						 }
						 }
					return i;
				}
}
