package com.mkjcstock.dao.grievance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.bean.grievance.GrievanceBean;
import com.mkjcstock.bean.roomshifting.RoomShiftingBean;
import com.mkjcstock.dao.connection.basedao.BaseDAO;

public class GrievanceDao extends BaseDAO {
	private static final Logger log = LogManager.getLogger(GrievanceDao.class);
	public List<GrievanceBean> getGrialidBasedDetails(Connection con, GrievanceBean bb) {
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    List<GrievanceBean> baseClasses = new ArrayList<>();
	    String sql = "select grialid,status from grievance where grialid = ? order by griid desc limit 1";
	    try {
	        ps = con.prepareStatement(sql);
	        ps.setInt(1, Integer.parseInt(bb.getGrialid()));
	        rs = ps.executeQuery();
	        while (rs.next()) {
	            GrievanceBean currentBb = new GrievanceBean();
	            currentBb.setGrialid(rs.getString("grialid"));
	            currentBb.setStatus(rs.getString("status"));
	            baseClasses.add(currentBb);
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving grievance details: " + e.getMessage());
	    } finally {
	        if (rs != null) {
	            try {
	                rs.close();
	            } catch (SQLException ignored) {}
	        }
	        if (ps != null) {
	            try {
	                ps.close();
	            } catch (SQLException ignored) {}
	        }
	    }
	    return baseClasses;
	}
	
	public GrievanceBean addGrievanceDetails(Connection con, GrievanceBean bean)
	        throws SQLException {

	    String selectSql =
	        "SELECT acadid, depid, qureid, genitemid, grialid, " +
	        "invid, romid, allotedqty, datevalue " +
	        "FROM itemroomallocation WHERE grialid = ?";

	    String statusSql =
	        "SELECT status FROM grievance " +
	        "WHERE grialid = ? ORDER BY griid DESC LIMIT 1";

	    String insertSql =
	        "INSERT INTO grievance " +
	        "(acadid, depid, qureid, genitemid, grialid, invid, " +
	        "romid, griqty, datevalue, description, status, username, createdat) " +
	        "VALUES (?, ?, ?, ?, ?, ?, ?, ?,CURDATE(), ?, ?, ?, NOW())";

	    boolean originalAutoCommit = con.getAutoCommit();

	    try {
	        con.setAutoCommit(false);
	        // 1. Get allocation details
	        try (PreparedStatement ps = con.prepareStatement(selectSql)) {
	            ps.setString(1, bean.getGrialid());
	            try (ResultSet rs = ps.executeQuery()) {
	                if (!rs.next()) {
	                    throw new SQLException("Allocation details not found for raise the ticket.");
	                }
	                bean.setAcadid(rs.getString("acadid"));
	                bean.setDepid(rs.getString("depid"));
	                bean.setQureid(rs.getString("qureid"));
	                bean.setGenitemid(rs.getString("genitemid"));
	                bean.setGrialid(rs.getString("grialid"));
	                bean.setInvid(rs.getString("invid"));
	                bean.setRomid(rs.getString("romid"));

	                if (bean.getRepritmcnt() == null ||
	                    bean.getRepritmcnt().trim().isEmpty()) {
	                    throw new SQLException("Repaired item count is required.");
	                }

	                bean.setDatevalue(rs.getString("datevalue"));
	            }
	        }

	        // 2. Check latest grievance status
	        try (PreparedStatement ps = con.prepareStatement(statusSql)) {
	            ps.setString(1, bean.getGrialid());
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    String lastStatus = rs.getString("status");
	                    if (lastStatus == null ||
	                        !lastStatus.equalsIgnoreCase("resolved")) {
	                        throw new SQLException(
	                            "Already ticket raised. Your previous ticket is not resolved.");
	                    }
	                }
	            }
	        }
	        // 3. Insert new grievance
	        try (PreparedStatement ps = con.prepareStatement(
	                insertSql, Statement.RETURN_GENERATED_KEYS)) {

	            ps.setString(1, bean.getAcadid());
	            ps.setString(2, bean.getDepid());
	            ps.setString(3, bean.getQureid());
	            ps.setString(4, bean.getGenitemid());
	            ps.setString(5, bean.getGrialid());
	            ps.setString(6, bean.getInvid());
	            ps.setString(7, bean.getRomid());
	            ps.setString(8, bean.getRepritmcnt());
	            //ps.setString(9, bean.getDatevalue());
	            ps.setString(9, bean.getDescription());
	            ps.setString(10, "logged");
	            ps.setString(11, bean.getUsername());

	            if (ps.executeUpdate() != 1) {
	                throw new SQLException("Grievance insertion failed.");
	            }

	            try (ResultSet rs = ps.getGeneratedKeys()) {
	                if (rs.next()) {
	                    bean.setGriid(rs.getString(1));
	                }
	            }
	        }

	        con.commit();
	        return bean;

	    } catch (SQLException e) {

	        con.rollback();
	        throw e;

	    } finally {

	        con.setAutoCommit(originalAutoCommit);
	    }
	}

	
public List<GrievanceBean> getRaisedTicketDetails(Connection con, GrievanceBean bb) {
	PreparedStatement ps = null;
	ResultSet rs = null;
	List<GrievanceBean> baseClasses = new ArrayList<>();
	StringBuilder sqlBuilder = new StringBuilder("select griid,acadid,depid,qureid,genitemid,grialid,"
			+ "invid,romid,griqty,datevalue,description,status,username,createdat from grievance as g "
			+ "left join academicyear as a on a.acadid=g.acadid "
			+ "left join genericitem as gi on gi.genitemid=g.genitemid "
			+ "left join room as r on r.romid=g.romid "
			+ "left join block as b on b.bloid=r.bloid "
			+ "left join floor as f on f.floid=r.floid "
			+ "left join purposeofroom as pr pr.rpid=r.rpid");
	List<String> conditions = new ArrayList<>();
	List<Object> parameters = new ArrayList<>();
	if (bb != null && bb.getGriid() != null && !bb.getGriid().isEmpty()) {
	    conditions.add("griid = ?");
	    parameters.add(bb.getGriid());
	}
	if (bb.getDatevalue() != null && !bb.getDatevalue().isEmpty()) {
	    conditions.add("datevalue = ?");
	    parameters.add(bb.getDatevalue());
	}
	if (!conditions.isEmpty()) {
	    sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions));
	}
	try {
		ps = con.prepareStatement(sqlBuilder.toString());
		for (int i = 0; i < parameters.size(); i++) {
			ps.setObject(i + 1, parameters.get(i));
		}
		rs = ps.executeQuery();
		while (rs.next()) {
			GrievanceBean currentBb = new GrievanceBean();
			currentBb.setGriid(rs.getString("griid"));
			currentBb.setAcadid(rs.getString("acadid"));
			currentBb.setDepid(rs.getString("depid"));
			currentBb.setQureid(rs.getString("qureid"));
			currentBb.setGenitemid(rs.getString("genitemid"));
			currentBb.setGrialid(rs.getString("grialid"));
			currentBb.setInvid(rs.getString("invid"));
			currentBb.setRomid(rs.getString("romid"));
			currentBb.setGriqty(rs.getString("griqty"));
			currentBb.setDatevalue(rs.getString("datevalue"));
			currentBb.setDescription(rs.getString("description"));
			currentBb.setStatus(rs.getString("status"));
			currentBb.setUsername(rs.getString("username"));
			currentBb.setCreatedat(rs.getString("createdat"));
			baseClasses.add(currentBb);
		}
	} catch (SQLException e) {
		log.error("Error retrieving Room Allocation details: " + e.getMessage());
	} finally {
		if (rs != null)
			try {
				rs.close();
			} catch (SQLException ignored) {
			}
		if (ps != null)
			try {
				ps.close();
			} catch (SQLException ignored) {
			}
	}
	return baseClasses;
}
	
}