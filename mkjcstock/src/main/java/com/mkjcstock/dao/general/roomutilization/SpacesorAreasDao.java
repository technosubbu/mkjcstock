package com.mkjcstock.dao.general.roomutilization;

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
import com.mkjcstock.dao.connection.basedao.BaseDAO;
import com.mkjcstock.exception.DatabaseConnectionException;

public class SpacesorAreasDao extends BaseDAO {
	
	final static Logger log = LogManager.getLogger(SpacesorAreasDao.class);
			public RoomSettingsBean insertSpacesorAreasDetails(Connection con, RoomSettingsBean bb)
				throws SQLException {
					RoomSettingsBean createdBean = null;
					PreparedStatement ps = null;
					ResultSet rs = null;
					String sql = "insert into spacesorareas(type,description,status,username,createdat)"
							+ " values(?,?,?,?,now())";
					try {
						log.info("Insert Room Utilization : Insert started");
						ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
						ps.setString(1, bb.getType());
						ps.setString(2, bb.getDescription());
						ps.setString(3, bb.getStatus());
						ps.setString(4, bb.getUsername());
						int rows = ps.executeUpdate();
						if (rows > 0) {
							createdBean = bb;
							rs = ps.getGeneratedKeys();
							if (rs.next()) {
								createdBean.setSpaceid(rs.getString(1));
								log.info("Generated spaceid : {}", createdBean.getSpaceid());
							}
						}
					} catch (SQLException e) {
						log.error("Exception in Spaceid attachment. create()", e);
						throw e;
					} finally {
						close(rs);
						close(ps);
						log.info("Insert completed");
					}
					return createdBean;
				}
			
			public List<RoomSettingsBean> getAllSpaceorareasonQuery(
			        Connection con, RoomSettingsBean bean) throws SQLException {

			    List<RoomSettingsBean> list = new ArrayList<>();
			    PreparedStatement ps = null;
			    ResultSet rs = null;
			    StringBuilder sql = new StringBuilder();
			    sql.append("select spaceid,type,description,status,username,createdat from spacesorareas where 1=1 ");
			    if (bean != null && bean.getSpaceid() != null
			            && !bean.getSpaceid().trim().isEmpty()) {
			        sql.append("AND spaceid= ? ");
			    }
			    if (bean != null && bean.getType() != null
			            && !bean.getType().trim().isEmpty()) {
			        sql.append("AND type = ? ");
			    }
			    if (bean != null && bean.getStatus() != null
			            && !bean.getStatus().trim().isEmpty()) {
			        sql.append("AND status = ? ");
			    }
			    
			    sql.append("ORDER BY spaceid ASC ");

			    try {
			        ps = con.prepareStatement(sql.toString());
			        int index = 1;
			        
			        if (bean != null && bean.getSpaceid() != null
			                && !bean.getSpaceid().trim().isEmpty()) {
			            ps.setInt(index++, Integer.parseInt(bean.getSpaceid()));
			        }
			       
			        if (bean != null && bean.getType() != null
			                && !bean.getType().trim().isEmpty()) {
			            ps.setString(index++, bean.getType());
			        }
			        if (bean != null && bean.getStatus() != null
			                && !bean.getStatus().trim().isEmpty()) {
			            ps.setString(index++, bean.getStatus());
			        }
			        
			        rs = ps.executeQuery();
			        while (rs.next()) {
			            RoomSettingsBean result = new RoomSettingsBean();
			            result.setSpaceid(rs.getString("spaceid"));
			            result.setType(rs.getString("type"));
			            result.setDescription(rs.getString("description"));
			            result.setStatus(rs.getString("status"));
			            result.setUsername(rs.getString("username"));
			            result.setCreatedat(rs.getString("createdat"));
			            list.add(result);
			        }
			        log.info("Spaces or areas details fetched successfully. Record count: {}", list.size());
			    } catch (SQLException e) {
			        log.error("Error fetching Spaces or areas details.", e);
			        throw e;
			    } finally {
			        close(rs);
			        close(ps);
			    }
			    return list;
			}
			
			public boolean updateSpacesorAreas(Connection con, RoomSettingsBean beanValue) {
			    PreparedStatement psInvoice = null;
			    String spaceid = null;
			    try {
			        if (beanValue != null) {
			        	spaceid = beanValue.getRomutid();
			        }
			        log.debug("DAO starting comprehensive isolated update sequence for spaceid: {}",spaceid);
			        String updateScheduleQuery =
			                "update spacesorareas set type=?,description=?,status=? where spaceid = ?";
			        psInvoice = con.prepareStatement(updateScheduleQuery);
		            psInvoice.setString(1, beanValue.getType());
			        psInvoice.setString(2, beanValue.getDescription());
			        psInvoice.setString(3, beanValue.getStatus());
			        psInvoice.setString(4, spaceid);
			        int invoiceCount = psInvoice.executeUpdate();
			        return (invoiceCount > 0);
			    } catch (Exception e) {
			        log.error("Fatal transaction execution exception encountered "
			            + "inside Spaces or areas update loop for spaceid: {}",
			            spaceid,e);
			        return false;
			    } finally {
			        close(psInvoice);
			    }
			}
			
			public boolean deleteSpacesorAreas(Connection con, RoomSettingsBean sb) {
				boolean deletionSuccessful = false;
				String spaceid = sb.getSpaceid();
				if (spaceid == null || spaceid.trim().isEmpty()) {
					log.warn("DAO: Attempt to delete Spaces or Areas Details with null or empty ID. Returning false.");
					return false;
				}
				try (PreparedStatement ps = con.prepareStatement("delete from spacesorareas where spaceid = ?")) {
					long parsedId = Long.parseLong(spaceid.trim());
					ps.setLong(1, parsedId);
					log.debug("DAO: Executing delete for Spaces or Areas Details. ID: {}", spaceid);
					int rowsAffected = ps.executeUpdate();
					if (rowsAffected > 0) {
						deletionSuccessful = true;
						log.info("DAO: Successfully deleted Spaces or Areas Details. Rows Affected: {}",
								spaceid, rowsAffected);
					} else {
						log.warn("DAO: No Spaces or Areas Details found for deletion. ID: {}", spaceid);
					}
				} catch (NumberFormatException e) {
					log.error("DAO: Invalid Spaces or Areas Details ID format. ID: {}", spaceid, e);
				} catch (SQLException e) {
					log.error("DAO: Database error while deleting Spaces or Areas Details. ID: {}", spaceid, e);
					throw new DatabaseConnectionException(
							"Database error occurred while deleting Spaces or Areas Details for ID: " + spaceid, e);
				} catch (Exception e) {
					log.error("DAO: Unexpected error while deleting Spaces or Areas Details. ID: {}", spaceid, e);
				}
				return deletionSuccessful;
			}
			
}