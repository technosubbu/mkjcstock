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

public class RoomUtilizationDao extends BaseDAO {
	
	final static Logger log = LogManager.getLogger(RoomUtilizationDao.class);
			public RoomSettingsBean insertRoomUtilizationDetails(Connection con, RoomSettingsBean bb)
				throws SQLException {
					RoomSettingsBean createdBean = null;
					PreparedStatement ps = null;
					ResultSet rs = null;
					String sql = "insert into roomutilization(acadid,bloid,floid,rpid,romid,utilzationname,"
							+ "description,status,username,createdat)"
							+ " values(?,?,?,?,?,?,?,?,?,now())";
					try {
						log.info("Insert Room Utilization : Insert started");
						ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
						ps.setString(1, bb.getAcadid());
						ps.setString(2, bb.getBloid());
						ps.setString(3, bb.getFloid());
						ps.setString(4, bb.getRpid());
						ps.setString(5, bb.getRomid());
						ps.setString(6, bb.getRomutili());
						ps.setString(7, bb.getDescription());
						ps.setString(8, bb.getStatus());
						ps.setString(9, bb.getUsername());
						int rows = ps.executeUpdate();
						if (rows > 0) {
							createdBean = bb;
							rs = ps.getGeneratedKeys();
							if (rs.next()) {
								createdBean.setRomutid(rs.getString(1));
								log.info("Generated romutid : {}", createdBean.getRomutid());
							}
						}
					} catch (SQLException e) {
						log.error("Exception in romutid attachment. create()", e);
						throw e;
					} finally {
						close(rs);
						close(ps);
						log.info("Insert completed");
					}
					return createdBean;
				}
			
			public List<RoomSettingsBean> getAllRoomUtilizationonQuery(
			        Connection con, RoomSettingsBean bean) throws SQLException {

			    List<RoomSettingsBean> list = new ArrayList<>();
			    PreparedStatement ps = null;
			    ResultSet rs = null;

			    StringBuilder sql = new StringBuilder();

			    sql.append("SELECT ru.romutid, ");
			    sql.append("ru.acadid, ");
			    sql.append("ru.bloid, ");
			    sql.append("ru.floid, ");
			    sql.append("ru.rpid, ");
			    sql.append("ru.romid, ");
			    sql.append("ru.utilzationname, ");
			    sql.append("ru.description, ");
			    sql.append("ru.status, ");
			    sql.append("ru.username, ");
			    sql.append("ru.createdat ");

			    /*
			     * --------------------------------------------------------
			     * TABLE
			     * --------------------------------------------------------
			     */
			    sql.append("FROM roomutilization ru ");

			    /*
			     * --------------------------------------------------------
			     * WHERE
			     * --------------------------------------------------------
			     */
			    sql.append("WHERE 1 = 1 ");

			    /*
			     * --------------------------------------------------------
			     * DYNAMIC FILTERS
			     * --------------------------------------------------------
			     */

			    if (bean != null && bean.getRomutid() != null
			            && !bean.getRomutid().trim().isEmpty()) {
			        sql.append("AND ru.romutid = ? ");
			    }

			    if (bean != null && bean.getAcadid() != null
			            && !bean.getAcadid().trim().isEmpty()) {
			        sql.append("AND ru.acadid = ? ");
			    }

			    if (bean != null && bean.getBloid() != null
			            && !bean.getBloid().trim().isEmpty()) {
			        sql.append("AND ru.bloid = ? ");
			    }

			    if (bean != null && bean.getFloid() != null
			            && !bean.getFloid().trim().isEmpty()) {
			        sql.append("AND ru.floid = ? ");
			    }

			    if (bean != null && bean.getRpid() != null
			            && !bean.getRpid().trim().isEmpty()) {
			        sql.append("AND ru.rpid = ? ");
			    }

			    if (bean != null && bean.getRomid() != null
			            && !bean.getRomid().trim().isEmpty()) {
			        sql.append("AND ru.romid = ? ");
			    }

			    if (bean != null && bean.getRomutili() != null
			            && !bean.getRomutili().trim().isEmpty()) {
			        sql.append("AND ru.utilzationname = ? ");
			    }

			    if (bean != null && bean.getStatus() != null
			            && !bean.getStatus().trim().isEmpty()) {
			        sql.append("AND ru.status = ? ");
			    }

			    sql.append("ORDER BY ru.romutid ASC ");
			    try {
			        ps = con.prepareStatement(sql.toString());
			       int index = 1;
     		        if (bean != null && bean.getRomutid() != null
			                && !bean.getRomutid().trim().isEmpty()) {
			            ps.setInt(index++, Integer.parseInt(bean.getRomutid()));
			        }

			        if (bean != null && bean.getAcadid() != null
			                && !bean.getAcadid().trim().isEmpty()) {
			            ps.setInt(index++, Integer.parseInt(bean.getAcadid()));
			        }

			        if (bean != null && bean.getBloid() != null
			                && !bean.getBloid().trim().isEmpty()) {
			            ps.setInt(index++, Integer.parseInt(bean.getBloid()));
			        }

			        if (bean != null && bean.getFloid() != null
			                && !bean.getFloid().trim().isEmpty()) {
			            ps.setInt(index++, Integer.parseInt(bean.getFloid()));
			        }

			        if (bean != null && bean.getRpid() != null
			                && !bean.getRpid().trim().isEmpty()) {
			            ps.setInt(index++, Integer.parseInt(bean.getRpid()));
			        }

			        if (bean != null && bean.getRomid() != null
			                && !bean.getRomid().trim().isEmpty()) {
			            ps.setInt(index++, Integer.parseInt(bean.getRomid()));
			        }

			        if (bean != null && bean.getRomutili() != null
			                && !bean.getRomutili().trim().isEmpty()) {
			            ps.setString(index++, bean.getRomutili());
			        }

			        if (bean != null && bean.getStatus() != null
			                && !bean.getStatus().trim().isEmpty()) {
			            ps.setString(index++, bean.getStatus());
			        }

			        rs = ps.executeQuery();

			        while (rs.next()) {

			            RoomSettingsBean result = new RoomSettingsBean();

			            result.setRomutid(rs.getString("romutid"));
			            result.setAcadid(rs.getString("acadid"));
			            result.setBloid(rs.getString("bloid"));
			            result.setFloid(rs.getString("floid"));
			            result.setRpid(rs.getString("rpid"));
			            result.setRomid(rs.getString("romid"));
			            result.setRomutili(rs.getString("utilzationname"));
			            result.setDescription(rs.getString("description"));
			            result.setStatus(rs.getString("status"));
			            result.setUsername(rs.getString("username"));
			            result.setCreatedat(rs.getString("createdat"));

			            /*
			             * Add to list
			             */
			            list.add(result);
			        }

			        log.info("Room utilization details fetched successfully. "
			                + "Record count: {}", list.size());

			    } catch (SQLException e) {

			        log.error("Error fetching room utilization details.", e);
			        throw e;

			    } finally {

			        close(rs);
			        close(ps);
			    }

			    return list;
			}

}