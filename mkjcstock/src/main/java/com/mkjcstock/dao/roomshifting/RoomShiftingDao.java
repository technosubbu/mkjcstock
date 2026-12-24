package com.mkjcstock.dao.roomshifting;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.bean.roomshifting.RoomShiftingBean;
import com.mkjcstock.dao.connection.basedao.BaseDAO;
import com.mkjcstock.utility.date.dateconversion.DateConverter;

public class RoomShiftingDao extends BaseDAO {
	private static final Logger log = LogManager.getLogger(RoomShiftingDao.class);
	public List<RoomShiftingBean> getGrialidBasedDetails(Connection con, RoomShiftingBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<RoomShiftingBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
			    "SELECT grialid, acadid, depid, qureid, genitemid, invid, romid, " +
			    "allotedqty, shiftqty, datevalue, description, status, username, createdat " +
			    "FROM itemroomallocation");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null && bb.getGrialid() != null && !bb.getGrialid().isEmpty()) {
		    conditions.add("grialid = ?");
		    parameters.add(bb.getGrialid());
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
				RoomShiftingBean currentBb = new RoomShiftingBean();
				currentBb.setGrialid(rs.getString("grialid"));
				currentBb.setAcadid(rs.getString("acadid"));
				currentBb.setDepid(rs.getString("depid"));
				currentBb.setQureid(rs.getString("qureid"));
				currentBb.setGenitem(rs.getString("genitemid"));
				currentBb.setInvid(rs.getString("invid"));
				currentBb.setRomid(rs.getString("romid"));
				currentBb.setAllotedqty(rs.getString("allotedqty"));
				currentBb.setShiftcount(rs.getString("shiftqty"));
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
	
	public RoomShiftingBean addRoomShiftingDetails(Connection con, RoomShiftingBean bean) throws SQLException {
	    String updateSql =
	        "UPDATE itemroomallocation " +
	        "SET shiftqty = CAST(COALESCE(NULLIF(shiftqty, ''), '0') AS DECIMAL(12,2)) + ? " +
	        "WHERE grialid = ? AND CAST(allotedqty AS DECIMAL(12,2)) > " +
	        " CAST(COALESCE(NULLIF(shiftqty, ''), '0') AS DECIMAL(12,2)) " +
	        "AND CAST(COALESCE(NULLIF(shiftqty, ''), '0') AS DECIMAL(12,2)) + ? " +
	        " <= CAST(allotedqty AS DECIMAL(12,2))";
	    String insertSql =
	        "INSERT INTO roomshifting " +
	        "(acadid, depid, qureid, genitemid, invid, grialid, " +
	        "fromromid, toromid, datevalue, filename, description, " +
	        "username, status, createdat,shiftqty) " +
	        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW(),?)";
	    BigDecimal requestedQty;
	    try {
	        requestedQty = new BigDecimal(bean.getShiftcount());
	    } catch (NumberFormatException | NullPointerException e) {
	        throw new SQLException("Invalid quantity to shift: " + bean.getShiftcount(), e);
	    }
	    if (requestedQty.signum() <= 0) {
	        throw new SQLException("Quantity to shift must be greater than zero");
	    }
	    boolean originalAutoCommit = con.getAutoCommit();
	    try {
	        con.setAutoCommit(false);
	        try (PreparedStatement updatePs = con.prepareStatement(updateSql)) {
	            updatePs.setBigDecimal(1, requestedQty);
	            updatePs.setString(2, bean.getGrialid());
	            updatePs.setBigDecimal(3, requestedQty);
	            if (updatePs.executeUpdate() != 1) {
	                throw new SQLException(
	                "Allocation not found, already fully shifted, or requested quantity exceeds the remaining allocation. " +
	                    "grialid=" + bean.getGrialid());
	            }
	        }
	        try (PreparedStatement insertPs = con.prepareStatement(
	            insertSql, Statement.RETURN_GENERATED_KEYS)) {
	            insertPs.setString(1, bean.getAcadid());
	            insertPs.setString(2, bean.getDepid());
	            insertPs.setString(3, bean.getQureid());
	            insertPs.setString(4, bean.getGenitem());
	            insertPs.setString(5, bean.getInvid());
	            insertPs.setString(6, bean.getGrialid());
	            insertPs.setString(7, bean.getFromromid());
	            insertPs.setString(8, bean.getToromid());
	            insertPs.setString(9, bean.getDatevalue());
	            insertPs.setString(10, bean.getFilename());
	            insertPs.setString(11, bean.getDescription());
	            insertPs.setString(12, bean.getUsername());
	            insertPs.setString(13, bean.getStatus());
	            insertPs.setString(14, bean.getShiftcount());
	            if (insertPs.executeUpdate() != 1) {
	                throw new SQLException("Room shifting insert failed");
	            }
	            try (ResultSet rs = insertPs.getGeneratedKeys()) {
	                if (rs.next()) {
	                    bean.setRsftid(rs.getString(1));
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
		
	public List<RoomShiftingBean> getRsftidBasedDetails(Connection con, RoomShiftingBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<RoomShiftingBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("select rsftid,acadid,depid,qureid,genitemid,invid,grialid, " +
			    "fromromid,toromid,shiftqty,datevalue,filename,description,username,"+
			    "status,createdat from roomshifting");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null && bb.getRsftid() != null && !bb.getRsftid().isEmpty()) {
		    conditions.add("rsftid = ?");
		    parameters.add(bb.getRsftid());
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
			RoomShiftingBean currentBb = new RoomShiftingBean();
				currentBb.setRsftid(rs.getString("rsftid"));
				currentBb.setAcadid(rs.getString("acadid"));
				currentBb.setDepid(rs.getString("depid"));
				currentBb.setQureid(rs.getString("qureid"));
				currentBb.setGenitem(rs.getString("genitemid"));
				currentBb.setInvid(rs.getString("invid"));
				currentBb.setGrialid(rs.getString("grialid"));
				currentBb.setFromromid(rs.getString("fromromid"));
				currentBb.setToromid(rs.getString("toromid"));
				currentBb.setShiftcount(rs.getString("shiftqty"));
				currentBb.setDatevalue(rs.getString("datevalue"));
				currentBb.setFilename(rs.getString("filename"));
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
	
	public RoomShiftingBean addRoomShiftingAgainDetails(
	        Connection con, RoomShiftingBean request) throws SQLException {

	    final String selectSql =
	        "SELECT rsftid, acadid, depid, qureid, genitemid, invid, grialid, " +
	        "fromromid, toromid, shiftqty, filename, description " +
	        "FROM roomshifting " +
	        "WHERE rsftid = ? AND status = 'current' " +
	        "FOR UPDATE";

	    final String reduceOldSql =
	        "UPDATE roomshifting " +
	        "SET shiftqty = ? " +
	        "WHERE rsftid = ? AND status = 'current'";

	    final String shiftOldSql =
	        "UPDATE roomshifting " +
	        "SET status = 'shifted' " +
	        "WHERE rsftid = ? AND status = 'current'";

	    final String insertSql =
	        "INSERT INTO roomshifting " +
	        "(acadid, depid, qureid, genitemid, invid, grialid, " +
	        "fromromid, toromid, shiftqty, datevalue, filename, description, " +
	        "username, status, createdat) " +
	        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 'current', NOW())";

	    BigDecimal requestedQty;
	    try {
	        requestedQty = new BigDecimal(request.getShiftcount());
	    } catch (NumberFormatException | NullPointerException e) {
	        throw new SQLException("Invalid quantity to shift.", e);
	    }

	    if (requestedQty.signum() <= 0) {
	        throw new SQLException("Quantity to shift must be greater than zero.");
	    }

	    RoomShiftingBean old = new RoomShiftingBean();

	    // Lock and read the source row so concurrent requests cannot shift
	    // the same remaining quantity.
	    try (PreparedStatement ps = con.prepareStatement(selectSql)) {
	        ps.setString(1, request.getRsftid());
	        try (ResultSet rs = ps.executeQuery()) {
	            if (!rs.next()) {
	                throw new SQLException(
	                    "Current room shifting record was not found.");
	            }
	            old.setRsftid(rs.getString("rsftid"));
	            old.setAcadid(rs.getString("acadid"));
	            old.setDepid(rs.getString("depid"));
	            old.setQureid(rs.getString("qureid"));
	            old.setGenitem(rs.getString("genitemid"));
	            old.setInvid(rs.getString("invid"));
	            old.setGrialid(rs.getString("grialid"));
	            old.setFromromid(rs.getString("fromromid"));
	            old.setToromid(rs.getString("toromid"));
	            old.setFilename(rs.getString("filename"));
	            old.setDescription(rs.getString("description"));
	            old.setShiftcount(rs.getString("shiftqty"));
	        }
	    }

	    BigDecimal availableQty;
	    try {
	        availableQty = new BigDecimal(old.getShiftcount());
	    } catch (NumberFormatException | NullPointerException e) {
	        throw new SQLException(
	            "The current record has an invalid shift quantity.", e);
	    }

	    if (availableQty.signum() <= 0 || requestedQty.compareTo(availableQty) > 0) {
	        throw new SQLException(
	            "Quantity to shift exceeds the quantity on the current record.");
	    }

	    boolean fullShift = requestedQty.compareTo(availableQty) == 0;

	    if (fullShift) {
	        try (PreparedStatement ps = con.prepareStatement(shiftOldSql)) {
	            ps.setString(1, old.getRsftid());
	            if (ps.executeUpdate() != 1) {
	                throw new SQLException(
	                    "Could not mark the old room shifting record as shifted.");
	            }
	        }
	    } else {
	        BigDecimal remainingQty = availableQty.subtract(requestedQty);

	        try (PreparedStatement ps = con.prepareStatement(reduceOldSql)) {
	            ps.setBigDecimal(1, remainingQty);
	            ps.setString(2, old.getRsftid());
	            if (ps.executeUpdate() != 1) {
	                throw new SQLException(
	                    "Could not reduce the quantity on the old record.");
	            }
	        }
	    }
	    try (PreparedStatement ps = con.prepareStatement(
	            insertSql, Statement.RETURN_GENERATED_KEYS)) {
	        ps.setString(1, old.getAcadid());
	        ps.setString(2, old.getDepid());
	        ps.setString(3, old.getQureid());
	        ps.setString(4, old.getGenitem());
	        ps.setString(5, old.getInvid());
	        ps.setString(6, old.getGrialid());
	        ps.setString(7, old.getToromid());
	        ps.setString(8, request.getToromid());
	        ps.setBigDecimal(9, requestedQty);
	        ps.setString(10, request.getDatevalue());
	        ps.setString(11, old.getFilename());
	        ps.setString(12, request.getDescription() == null
	                ? old.getDescription()
	                : request.getDescription());
	        ps.setString(13, request.getUsername());

	        if (ps.executeUpdate() != 1) {
	            throw new SQLException("Room shifting insert failed.");
	        }

	        try (ResultSet keys = ps.getGeneratedKeys()) {
	            if (keys.next()) {
	                request.setRsftid(keys.getString(1));
	            }
	        }
	    }
	    request.setShiftcount(requestedQty.toPlainString());
	    request.setStatus("current");
	    return request;
	}
	
	public List<RoomShiftingBean> getArsnidBasedDetails(Connection con, RoomShiftingBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<RoomShiftingBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
			    "select arsnid, acadid, depid, qureid, genitemid, invid, romid, invfaid, invsnid," +
			    "utilisedcount, shiftqty, description, status, username, createdat " +
			    "from allotromsrlnos");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null && bb.getArsnid() != null && !bb.getArsnid().isEmpty()) {
		    conditions.add("arsnid = ?");
		    parameters.add(bb.getArsnid());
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
				RoomShiftingBean currentBb = new RoomShiftingBean();
				currentBb.setArsnid(rs.getString("arsnid"));
				currentBb.setAcadid(rs.getString("acadid"));
				currentBb.setDepid(rs.getString("depid"));
				currentBb.setQureid(rs.getString("qureid"));
				currentBb.setGenitem(rs.getString("genitemid"));
				currentBb.setInvid(rs.getString("invid"));
				currentBb.setRomid(rs.getString("romid"));
				currentBb.setInvsnid(rs.getString("invsnid"));
				currentBb.setInvfaid(rs.getString("invfaid"));
				currentBb.setAllotedqty(rs.getString("utilisedcount"));
				currentBb.setShiftcount(rs.getString("shiftqty"));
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
	
	public RoomShiftingBean addSrlNoRoomShiftingDetails(Connection con, RoomShiftingBean bean) throws SQLException {
	    String updateSql = "UPDATE allotromsrlnos " +
	        "SET shiftqty = CAST(COALESCE(NULLIF(shiftqty, ''), '0') AS DECIMAL(12,2)) + ? " +
	        "WHERE arsnid = ? AND CAST(utilisedcount AS DECIMAL(12,2)) > " +
	        " CAST(COALESCE(NULLIF(shiftqty, ''), '0') AS DECIMAL(12,2)) " +
	        "AND CAST(COALESCE(NULLIF(shiftqty, ''), '0') AS DECIMAL(12,2)) + ? " +
	        " <= CAST(utilisedcount AS DECIMAL(12,2))";
	    String insertSql = "INSERT INTO roomshiftingsrlno " +
	        "(acadid,depid,qureid,invid,arsnid, " +
	        "fromromid,toromid,datevalue,filename,description, " +
	        "username,status,createdat,shiftqty,invsnid) " +
	        "VALUES (?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW(),?,?)";
	    BigDecimal requestedQty;
	    try {
	        requestedQty = new BigDecimal(bean.getShiftcount());
	    } catch (NumberFormatException | NullPointerException e) {
	        throw new SQLException("Invalid quantity to shift: " + bean.getShiftcount(), e);
	    }
	    if (requestedQty.signum() <= 0) {
	        throw new SQLException("Quantity to shift must be greater than zero");
	    }
	    boolean originalAutoCommit = con.getAutoCommit();
	    try {
	        con.setAutoCommit(false);
	        try (PreparedStatement updatePs = con.prepareStatement(updateSql)) {
	            updatePs.setBigDecimal(1, requestedQty);
	            updatePs.setString(2, bean.getArsnid());
	            updatePs.setBigDecimal(3, requestedQty);
	            if (updatePs.executeUpdate() != 1) {
	                throw new SQLException(
	                "Allotted Details not found, already fully shifted, or requested quantity exceeds the remaining Allotted. " +
	                    "arsnid=" + bean.getArsnid());
	            }
	        }
	        try (PreparedStatement insertPs = con.prepareStatement(
	            insertSql, Statement.RETURN_GENERATED_KEYS)) {
	            insertPs.setString(1, bean.getAcadid());
	            insertPs.setString(2, bean.getDepid());
	            insertPs.setString(3, bean.getQureid());
	            insertPs.setString(4, bean.getInvid());
	            insertPs.setString(5, bean.getArsnid());
	            insertPs.setString(6, bean.getFromromid());
	            insertPs.setString(7, bean.getToromid());
	            insertPs.setString(8, bean.getDatevalue());
	            insertPs.setString(9, bean.getFilename());
	            insertPs.setString(10, bean.getDescription());
	            insertPs.setString(11, bean.getUsername());
	            insertPs.setString(12, bean.getStatus());
	            insertPs.setString(13, bean.getShiftcount());
	            insertPs.setString(14, bean.getInvsnid());
	            if (insertPs.executeUpdate() != 1) {
	                throw new SQLException("Room shifting insert failed");
	            }
	            try (ResultSet rs = insertPs.getGeneratedKeys()) {
	                if (rs.next()) {
	                    bean.setRsfsrnoid(rs.getString(1));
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
	
	public List<RoomShiftingBean> getRsfsrnoidBasedDetails(Connection con, RoomShiftingBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<RoomShiftingBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("select rsfsrnoid,acadid,depid,qureid,invid,invsnid,arsnid, " +
			    "fromromid,toromid,shiftqty,datevalue,filename,description,username,"+
			    "status,createdat from roomshiftingsrlno");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null && bb.getRsfsrnoid() != null && !bb.getRsfsrnoid().isEmpty()) {
		    conditions.add("rsfsrnoid = ?");
		    parameters.add(bb.getRsfsrnoid());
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
			RoomShiftingBean currentBb = new RoomShiftingBean();
				currentBb.setRsfsrnoid(rs.getString("rsfsrnoid"));
				currentBb.setAcadid(rs.getString("acadid"));
				currentBb.setDepid(rs.getString("depid"));
				currentBb.setQureid(rs.getString("qureid"));
				currentBb.setInvid(rs.getString("invid"));
				currentBb.setInvsnid(rs.getString("invsnid"));
				currentBb.setArsnid(rs.getString("arsnid"));
				currentBb.setFromromid(rs.getString("fromromid"));
				currentBb.setToromid(rs.getString("toromid"));
				currentBb.setShiftcount(rs.getString("shiftqty"));
				currentBb.setDatevalue(rs.getString("datevalue"));
				currentBb.setFilename(rs.getString("filename"));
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
	
	public RoomShiftingBean addRoomSrlNoShiftingAgainDetails(
	        Connection con, RoomShiftingBean request) throws SQLException {
	    final String selectSql =
	        "SELECT rsfsrnoid, acadid, depid, qureid, invid, invsnid, arsnid, " +
	        "fromromid, toromid, shiftqty, datevalue, filename, description " +
	        "FROM roomshiftingsrlno " +
	        "WHERE rsfsrnoid = ? AND status = 'current' " +
	        "FOR UPDATE";
	    final String reduceOldSql =
	        "UPDATE roomshiftingsrlno " +
	        "SET shiftqty = ? " +
	        "WHERE rsfsrnoid = ? AND status = 'current'";
	    final String shiftOldSql =
	        "UPDATE roomshiftingsrlno " +
	        "SET status = 'shifted' " +
	        "WHERE rsfsrnoid = ? AND status = 'current'";
	    final String insertSql =
	        "INSERT INTO roomshiftingsrlno " +
	        "(acadid, depid, qureid, invid, invsnid, arsnid, " +
	        "fromromid, toromid, shiftqty, datevalue, filename, description, " +
	        "username, status, createdat) " +
	        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 'current', NOW())";
	    BigDecimal requestedQty;
	    try {
	        requestedQty = new BigDecimal(request.getShiftcount());
	    } catch (NumberFormatException | NullPointerException e) {
	        throw new SQLException("Invalid quantity to shift.", e);
	    }
	    if (requestedQty.signum() <= 0) {
	        throw new SQLException("Quantity to shift must be greater than zero.");
	    }
	    RoomShiftingBean old = new RoomShiftingBean();
	    // Lock and read the source row so concurrent requests cannot shift
	    // the same remaining quantity.
	    try (PreparedStatement ps = con.prepareStatement(selectSql)) {
	        ps.setString(1, request.getRsfsrnoid());
	        try (ResultSet rs = ps.executeQuery()) {
	            if (!rs.next()) {
	                throw new SQLException(
	                    "Current room shifting record was not found.");
	            }
	            old.setRsfsrnoid(rs.getString("rsfsrnoid"));
	            old.setAcadid(rs.getString("acadid"));
	            old.setDepid(rs.getString("depid"));
	            old.setQureid(rs.getString("qureid"));
	            //old.setGenitem(rs.getString("genitemid"));
	            old.setInvid(rs.getString("invid"));
	            old.setInvsnid(rs.getString("invsnid"));
	            old.setArsnid(rs.getString("arsnid"));
	            old.setFromromid(rs.getString("fromromid"));
	            old.setToromid(rs.getString("toromid"));
	            old.setFilename(rs.getString("filename"));
	            old.setDescription(rs.getString("description"));
	            old.setShiftcount(rs.getString("shiftqty"));
	        }
	    }
	    BigDecimal availableQty;
	    try {
	        availableQty = new BigDecimal(old.getShiftcount());
	    } catch (NumberFormatException | NullPointerException e) {
	        throw new SQLException(
	            "The current record has an invalid shift quantity.", e);
	    }
	    if (availableQty.signum() <= 0 || requestedQty.compareTo(availableQty) > 0) {
	        throw new SQLException(
	            "Quantity to shift exceeds the quantity on the current record.");
	    }
	    boolean fullShift = requestedQty.compareTo(availableQty) == 0;
	    if (fullShift) {
	        try (PreparedStatement ps = con.prepareStatement(shiftOldSql)) {
	            ps.setString(1, old.getRsfsrnoid());
	            if (ps.executeUpdate() != 1) {
	                throw new SQLException(
	                "Could not mark the old room shifting record as shifted.");
	            }
	        }
	    } else {
	        BigDecimal remainingQty = availableQty.subtract(requestedQty);
	        try (PreparedStatement ps = con.prepareStatement(reduceOldSql)) {
	            ps.setBigDecimal(1, remainingQty);
	            ps.setString(2, old.getRsfsrnoid());
	            if (ps.executeUpdate() != 1) {
	                throw new SQLException(
	                    "Could not reduce the quantity on the old record.");
	            }
	        }
	    }
	    try (PreparedStatement ps = con.prepareStatement(
	            insertSql, Statement.RETURN_GENERATED_KEYS)) {
	        ps.setString(1, old.getAcadid());
	        ps.setString(2, old.getDepid());
	        ps.setString(3, old.getQureid());
	        //ps.setString(4, old.getGenitem());
	        ps.setString(4, old.getInvid());
	        ps.setString(5, old.getInvsnid());
	        ps.setString(6, old.getArsnid());
	        ps.setString(7, old.getToromid());
	        ps.setString(8, request.getToromid());
	        ps.setBigDecimal(9, requestedQty);
	        ps.setString(10, request.getDatevalue());
	        ps.setString(11, old.getFilename());
	        ps.setString(12, request.getDescription() == null
	                ? old.getDescription()
	                : request.getDescription());
	        ps.setString(13, request.getUsername());
	        if (ps.executeUpdate() != 1) {
	            throw new SQLException("Room shifting insert failed.");
	        }
	        try (ResultSet keys = ps.getGeneratedKeys()) {
	            if (keys.next()) {
	                request.setRsfsrnoid(keys.getString(1));
	            }
	        }
	    }
	    request.setShiftcount(requestedQty.toPlainString());
	    request.setStatus("current");
	    return request;
	}
	
	public List<RoomShiftingBean> getAspsrlidBasedDetails(Connection con, RoomShiftingBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<RoomShiftingBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
			    "select aspsrlid, acadid, depid, qureid, genitemid, invid, invfaid, romid, " +
			    "itspecinvid, allotedqty, shiftqty, datevalue, description, status, username, "
			    + "createdat from allotspecromsrlnos");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null && bb.getAspsrlid() != null && !bb.getAspsrlid().isEmpty()) {
		    conditions.add("aspsrlid = ?");
		    parameters.add(bb.getAspsrlid());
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
				RoomShiftingBean currentBb = new RoomShiftingBean();
				currentBb.setAspsrlid(rs.getString("aspsrlid"));
				currentBb.setAcadid(rs.getString("acadid"));
				currentBb.setDepid(rs.getString("depid"));
				currentBb.setQureid(rs.getString("qureid"));
				currentBb.setGenitem(rs.getString("genitemid"));
				currentBb.setInvid(rs.getString("invid"));
				currentBb.setRomid(rs.getString("romid"));
				currentBb.setAllotedqty(rs.getString("allotedqty"));
				currentBb.setShiftcount(rs.getString("shiftqty"));
				currentBb.setItspecinvid(rs.getString("itspecinvid"));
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
	
	public RoomShiftingBean addRoomSpecShiftingDetails(Connection con, RoomShiftingBean bean) throws SQLException {
	    String updateSql =
	        "UPDATE allotspecromsrlnos " +
	        "SET shiftqty = CAST(COALESCE(NULLIF(shiftqty, ''), '0') AS DECIMAL(12,2)) + ? " +
	        "WHERE aspsrlid = ? AND CAST(allotedqty AS DECIMAL(12,2)) > " +
	        " CAST(COALESCE(NULLIF(shiftqty, ''), '0') AS DECIMAL(12,2)) " +
	        "AND CAST(COALESCE(NULLIF(shiftqty, ''), '0') AS DECIMAL(12,2)) + ? " +
	        " <= CAST(allotedqty AS DECIMAL(12,2))";
	    String insertSql =
	        "INSERT INTO specitemroomshifting " +
	        "(acadid, depid, qureid, genitemid, invid, aspsrlid, itspecinvid, " +
	        "fromromid, toromid, datevalue, filename, description, " +
	        "username, status, createdat,shiftqty) " +
	        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW(),?)";
	    BigDecimal requestedQty;
	    try {
	        requestedQty = new BigDecimal(bean.getShiftcount());
	    } catch (NumberFormatException | NullPointerException e) {
	        throw new SQLException("Invalid quantity to shift: " + bean.getShiftcount(), e);
	    }
	    if (requestedQty.signum() <= 0) {
	        throw new SQLException("Quantity to shift must be greater than zero");
	    }
	    boolean originalAutoCommit = con.getAutoCommit();
	    try {
	        con.setAutoCommit(false);
	        try (PreparedStatement updatePs = con.prepareStatement(updateSql)) {
	            updatePs.setBigDecimal(1, requestedQty);
	            updatePs.setString(2, bean.getAspsrlid());
	            updatePs.setBigDecimal(3, requestedQty);
	            if (updatePs.executeUpdate() != 1) {
	                throw new SQLException(
	                "Allocation not found, already fully shifted, or requested quantity exceeds the remaining allocation. " +
	                    "aspsrlid=" + bean.getAspsrlid());
	            }
	        }
	        try (PreparedStatement insertPs = con.prepareStatement(
	            insertSql, Statement.RETURN_GENERATED_KEYS)) {
	            insertPs.setString(1, bean.getAcadid());
	            insertPs.setString(2, bean.getDepid());
	            insertPs.setString(3, bean.getQureid());
	            insertPs.setString(4, bean.getGenitem());
	            insertPs.setString(5, bean.getInvid());
	            insertPs.setString(6, bean.getAspsrlid());
	            insertPs.setString(7, bean.getItspecinvid());
	            insertPs.setString(8, bean.getFromromid());
	            insertPs.setString(9, bean.getToromid());
	            insertPs.setString(10, bean.getDatevalue());
	            insertPs.setString(11, bean.getFilename());
	            insertPs.setString(12, bean.getDescription());
	            insertPs.setString(13, bean.getUsername());
	            insertPs.setString(14, bean.getStatus());
	            insertPs.setString(15, bean.getShiftcount());
	            if (insertPs.executeUpdate() != 1) {
	                throw new SQLException("Room shifting insert failed");
	            }
	            try (ResultSet rs = insertPs.getGeneratedKeys()) {
	                if (rs.next()) {
	                    bean.setAspsrlid(rs.getString(1));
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
	
	public RoomShiftingBean addSpecSrlNoRoomShiftingDetails(Connection con, RoomShiftingBean bean) throws SQLException {
	    String updateSql = "update allotgenitemspecromsrlnos SET shiftqty = "
	    		+ "cast(COALESCE(nullif(shiftqty, ''), '0') AS decimal(12,2)) + ? " +
	        "where agenitmspsrlid = ? and cast(utilisedcount as decimal(12,2)) > " +
	        " CAST(COALESCE(NULLIF(shiftqty, ''), '0') AS decimal(12,2)) " +
	        "AND CAST(COALESCE(NULLIF(shiftqty, ''), '0') AS decimal(12,2)) + ? <= CAST(utilisedcount AS decimal(12,2))";
	    
	    String insertSql = "INSERT INTO specitmsrlromshifting (acadid,depid,qureid,invid,agenitmspsrlid, " +
	        "fromromid,toromid,datevalue,filename,description,username,status,createdat,shiftqty,genitemid) " +
	        "values (?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now(),?,?)";
	    
	    BigDecimal requestedQty;
	    try {
	        requestedQty = new BigDecimal(bean.getShiftcount());
	    } catch (NumberFormatException | NullPointerException e) {
	        throw new SQLException("Invalid quantity to shift: " + bean.getShiftcount(), e);
	    }
	    if (requestedQty.signum() <= 0) {
	        throw new SQLException("Quantity to shift must be greater than zero");
	    }
	    boolean originalAutoCommit = con.getAutoCommit();
	    try {
	        con.setAutoCommit(false);
	        try (PreparedStatement updatePs = con.prepareStatement(updateSql)) {
	            updatePs.setBigDecimal(1, requestedQty);
	            updatePs.setString(2, bean.getAgenitmspsrlid());
	            updatePs.setBigDecimal(3, requestedQty);
	            if (updatePs.executeUpdate() != 1) {
	                throw new SQLException(
	                "Allotted Details not found, already fully shifted, or requested quantity exceeds the remaining Allotted. " +
	                "agenitmspsrlid=" + bean.getAgenitmspsrlid());
	            }
	        }
	        try (PreparedStatement insertPs = con.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
	            insertPs.setString(1, bean.getAcadid());
	            insertPs.setString(2, bean.getDepid());
	            insertPs.setString(3, bean.getQureid());
	            insertPs.setString(4, bean.getInvid());
	            insertPs.setString(5, bean.getAgenitmspsrlid());
	            insertPs.setString(6, bean.getFromromid());
	            insertPs.setString(7, bean.getToromid());
	            insertPs.setString(8, bean.getDatevalue());
	            insertPs.setString(9, bean.getFilename());
	            insertPs.setString(10, bean.getDescription());
	            insertPs.setString(11, bean.getUsername());
	            insertPs.setString(12, bean.getStatus());
	            insertPs.setString(13, bean.getShiftcount());
	            insertPs.setString(14, bean.getGenitem());
	            if (insertPs.executeUpdate() != 1) {
	                throw new SQLException("Room shifting insert failed");
	            }
	            try (ResultSet rs = insertPs.getGeneratedKeys()) {
	                if (rs.next()) {
	                    bean.setSitrsrid(rs.getString(1));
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
	
	public List<RoomShiftingBean> getAgenitmspsrlidBasedDetails(Connection con, RoomShiftingBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<RoomShiftingBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("select agenitmspsrlid, acadid, depid, qureid, genitemid, invid, invfaid, "
			  + "romid, itspecinvid, invpropsnid,utilisedcount, shiftqty, description, "
			  + "status, username, createdat from allotgenitemspecromsrlnos");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null && bb.getAgenitmspsrlid() != null && !bb.getAgenitmspsrlid().isEmpty()) {
		    conditions.add("agenitmspsrlid = ?");
		    parameters.add(bb.getAgenitmspsrlid());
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
				RoomShiftingBean currentBb = new RoomShiftingBean();
				currentBb.setAgenitmspsrlid(rs.getString("agenitmspsrlid"));
				currentBb.setAcadid(rs.getString("acadid"));
				currentBb.setDepid(rs.getString("depid"));
				currentBb.setQureid(rs.getString("qureid"));
				currentBb.setGenitem(rs.getString("genitemid"));
				currentBb.setInvid(rs.getString("invid"));
				currentBb.setInvfaid(rs.getString("invfaid"));
				currentBb.setRomid(rs.getString("romid"));
				currentBb.setItspecinvid(rs.getString("itspecinvid"));
				currentBb.setInvpropsnid(rs.getString("invpropsnid"));
				currentBb.setUtilisedcount(rs.getString("utilisedcount"));
				currentBb.setShiftcount(rs.getString("shiftqty"));
				currentBb.setDescription(rs.getString("description"));
				currentBb.setStatus(rs.getString("status"));
				currentBb.setUsername(rs.getString("username"));
				currentBb.setCreatedat(rs.getString("createdat"));
				baseClasses.add(currentBb);
			}
		} catch (SQLException e) {
			log.error("Error retrieving Room Shifting details: " + e.getMessage());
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
	
	public List<RoomShiftingBean> getSitrsridBasedDetails(Connection con, RoomShiftingBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<RoomShiftingBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("select sitrsrid,acadid,depid,qureid,invid,agenitmspsrlid, " +
			    "fromromid,toromid,shiftqty,datevalue,filename,description,username,genitemid,"+
			    "status,createdat from specitmsrlromshifting");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null && bb.getSitrsrid() != null && !bb.getSitrsrid().isEmpty()) {
		    conditions.add("sitrsrid = ?");
		    parameters.add(bb.getSitrsrid());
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
			RoomShiftingBean currentBb = new RoomShiftingBean();
				currentBb.setSitrsrid(rs.getString("sitrsrid"));
				currentBb.setAcadid(rs.getString("acadid"));
				currentBb.setDepid(rs.getString("depid"));
				currentBb.setQureid(rs.getString("qureid"));
				currentBb.setGenitemid(rs.getString("genitemid"));
				currentBb.setInvid(rs.getString("invid"));
				currentBb.setAgenitmspsrlid(rs.getString("agenitmspsrlid"));
				currentBb.setFromromid(rs.getString("fromromid"));
				currentBb.setToromid(rs.getString("toromid"));
				currentBb.setShiftcount(rs.getString("shiftqty"));
				currentBb.setDatevalue(rs.getString("datevalue"));
				currentBb.setFilename(rs.getString("filename"));
				currentBb.setDescription(rs.getString("description"));
				currentBb.setUsername(rs.getString("username"));
				currentBb.setStatus(rs.getString("status"));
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
	
	public RoomShiftingBean addRoomSrlNoSpecShiftingAgainDetails(
	        Connection con, RoomShiftingBean request) throws SQLException {
	    final String selectSql =
	        "SELECT sitrsrid, acadid, depid, qureid, genitemid,invid, agenitmspsrlid, " +
	        "fromromid, toromid, shiftqty, datevalue, filename, description " +
	        "FROM specitmsrlromshifting " +
	        "WHERE sitrsrid = ? AND status = 'current' " +
	        "FOR UPDATE";
	    final String reduceOldSql =
	        "UPDATE specitmsrlromshifting " +
	        "SET shiftqty = ? " +
	        "WHERE sitrsrid = ? AND status = 'current'";
	    final String shiftOldSql =
	        "UPDATE specitmsrlromshifting " +
	        "SET status = 'shifted' " +
	        "WHERE sitrsrid = ? AND status = 'current'";
	    final String insertSql =
	        "INSERT INTO specitmsrlromshifting " +
	        "(acadid, depid, qureid, invid, genitemid, agenitmspsrlid, " +
	        "fromromid, toromid, shiftqty, datevalue, filename, description, " +
	        "username, status, createdat) " +
	        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 'current', NOW())";
	    BigDecimal requestedQty;
	    try {
	        requestedQty = new BigDecimal(request.getShiftcount());
	    } catch (NumberFormatException | NullPointerException e) {
	        throw new SQLException("Invalid quantity to shift.", e);
	    }
	    if (requestedQty.signum() <= 0) {
	        throw new SQLException("Quantity to shift must be greater than zero.");
	    }
	    RoomShiftingBean old = new RoomShiftingBean();
	    // Lock and read the source row so concurrent requests cannot shift
	    // the same remaining quantity.
	    try (PreparedStatement ps = con.prepareStatement(selectSql)) {
	        ps.setString(1, request.getSitrsrid());
	        try (ResultSet rs = ps.executeQuery()) {
	            if (!rs.next()) {
	                throw new SQLException(
	                    "Current room shifting record was not found.");
	            }
	            old.setSitrsrid(rs.getString("sitrsrid"));
	            old.setAcadid(rs.getString("acadid"));
	            old.setDepid(rs.getString("depid"));
	            old.setQureid(rs.getString("qureid"));
	            old.setGenitemid(rs.getString("genitemid"));
	            old.setInvid(rs.getString("invid"));
	            old.setAgenitmspsrlid(rs.getString("agenitmspsrlid"));
	            old.setFromromid(rs.getString("fromromid"));
	            old.setToromid(rs.getString("toromid"));
	            old.setFilename(rs.getString("filename"));
	            old.setDescription(rs.getString("description"));
	            old.setShiftcount(rs.getString("shiftqty"));
	        }
	    }
	    BigDecimal availableQty;
	    try {
	        availableQty = new BigDecimal(old.getShiftcount());
	    } catch (NumberFormatException | NullPointerException e) {
	        throw new SQLException(
	            "The current record has an invalid shift quantity.", e);
	    }
	    if (availableQty.signum() <= 0 || requestedQty.compareTo(availableQty) > 0) {
	        throw new SQLException(
	            "Quantity to shift exceeds the quantity on the current record.");
	    }
	    boolean fullShift = requestedQty.compareTo(availableQty) == 0;
	    if (fullShift) {
	        try (PreparedStatement ps = con.prepareStatement(shiftOldSql)) {
	            ps.setString(1, old.getSitrsrid());
	            if (ps.executeUpdate() != 1) {
	                throw new SQLException(
	                "Could not mark the old room shifting record as shifted.");
	            }
	        }
	    } else {
	        BigDecimal remainingQty = availableQty.subtract(requestedQty);
	        try (PreparedStatement ps = con.prepareStatement(reduceOldSql)) {
	            ps.setBigDecimal(1, remainingQty);
	            ps.setString(2, old.getSitrsrid());
	            if (ps.executeUpdate() != 1) {
	                throw new SQLException(
	                    "Could not reduce the quantity on the old record.");
	            }
	        }
	    }
	    try (PreparedStatement ps = con.prepareStatement(
	            insertSql, Statement.RETURN_GENERATED_KEYS)) {
	        ps.setString(1, old.getAcadid());
	        ps.setString(2, old.getDepid());
	        ps.setString(3, old.getQureid());
	        //ps.setString(4, old.getGenitem());
	        ps.setString(4, old.getInvid());
	        ps.setString(5, old.getGenitemid());
	        ps.setString(6, old.getAgenitmspsrlid());
	        ps.setString(7, old.getToromid());
	        ps.setString(8, request.getToromid());
	        ps.setBigDecimal(9, requestedQty);
	        ps.setString(10, request.getDatevalue());
	        ps.setString(11, old.getFilename());
	        ps.setString(12, request.getDescription() == null
	                ? old.getDescription()
	                : request.getDescription());
	        ps.setString(13, request.getUsername());
	        if (ps.executeUpdate() != 1) {
	            throw new SQLException("Room shifting insert failed.");
	        }
	        try (ResultSet keys = ps.getGeneratedKeys()) {
	            if (keys.next()) {
	                request.setRsfsrnoid(keys.getString(1));
	            }
	        }
	    }
	    request.setShiftcount(requestedQty.toPlainString());
	    request.setStatus("current");
	    return request;
	}
	
	
	
	public List<RoomAllocationBean> getRoomAllocationDetails(Connection con, RoomAllocationBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<RoomAllocationBean> allocations = new ArrayList<>();
		StringBuilder sql = new StringBuilder("SELECT ira.grialid AS ira_grialid,dt.departmentname,gi.genitem, "
				+ "ip.itemproperties AS itemproperties, ira.acadid AS ira_acadid, ira.depid AS ira_depid, "
				+ "ira.qureid AS ira_qureid, ira.genitemid AS ira_genitemid, ira.invid AS ira_invid, "
				+ "ira.romid AS ira_romid, ira.allotedqty AS ira_allotedqty,ira.datevalue AS ira_datevalue, "
				+ "ira.description AS ira_description, ira.status AS ira_status, "
				+ "ira.username AS ira_username, " + "ira.createdat AS ira_createdat, "
				+ "img.itemcodes AS itemcodes, img.filenames AS filenames, "
				+ "ay.academicyear AS academicyear, " + "dt.departmentname AS departmentname, "
				+ "qr.quotationno AS quotationno, gi.genitem AS genitem, gi.photo AS photo,gi.itemcode, "
				+ "id.vdrid AS vdrid, id.rate AS rate, id.igst AS igst, id.hsnid AS hsnid, "
				+ "id.quantity AS quantity, id.unit AS unit, id.discount AS discount, "
				+ "id.totalamount AS totalamount, id.gstrate AS gstrate, " + "id.gstid AS gstid, "
				+ "vdr.businessname AS businessname, r.roomnumber AS roomnumber, " + "r.status AS roomstatus, "
				+ "r.description AS roomdescription, b.bloid AS bloid, " + "b.blockname AS blockname, "
				+ "b.alias AS blockalias, f.floid AS floid, f.floorname AS floorname, "
				+ "f.alias AS flooralias, rp.rpid AS rpid, " + "rp.roompurpose AS roompurpose,vidt.invdate as vendorinvoicedate, "
				+ "vidt.invno as vendorinvoicenumber,ifa.invoiceno as instinvno,vidt.invdate as vendorinvoicedate FROM itemroomallocation AS ira "
				+ "LEFT JOIN academicyear AS ay ON ay.acadid = ira.acadid "
				+ "LEFT JOIN departmenttype AS dt ON dt.depid = ira.depid "
				+ "LEFT JOIN quotationregister AS qr ON qr.qureid = ira.qureid "
				+ "LEFT JOIN genericitem AS gi ON gi.genitemid = ira.genitemid LEFT JOIN invoicedetails AS id "
				+ "ON id.invid = ira.invid AND id.qureid = ira.qureid AND id.genitemid = ira.genitemid "
				+ "LEFT JOIN (SELECT acadid, depid, qureid, genitemid, invid, "
				+ "           GROUP_CONCAT(DISTINCT itemcode ORDER BY itmmdlimgid "
				+ "               SEPARATOR ', ') AS itemcodes, "
				+ "           GROUP_CONCAT(filename ORDER BY itmmdlimgid "
				+ "               SEPARATOR ', ') AS filenames "
				+ "    FROM genitemmodelimages "
				+ "    GROUP BY acadid, depid, qureid, genitemid, invid) AS img "
				+ "ON img.acadid = ira.acadid AND img.depid = ira.depid "
				+ "AND img.qureid = ira.qureid AND img.genitemid = ira.genitemid "
				+ "AND img.invid = ira.invid "
				+ "LEFT JOIN (SELECT vip.invid, vip.qureid, vip.genitemid, GROUP_CONCAT("
				+ "               CONCAT(gip.propertyname, ': ', vip.propvalue) "
				+ "               ORDER BY vip.gitpid SEPARATOR ', '" + "           ) AS itemproperties "
				+ "    FROM vdrinvitemproperties AS vip " + "    LEFT JOIN genericitemproperties AS gip "
				+ "        ON gip.gitpid = vip.gitpid " + "    GROUP BY vip.invid, vip.qureid, vip.genitemid "
				+ ") AS ip ON ip.invid = ira.invid " + "AND ip.qureid = ira.qureid "
				+ "AND ip.genitemid = ira.genitemid " + "LEFT JOIN vendorprofile AS vdr ON vdr.vdrid = id.vdrid "
				+ "LEFT JOIN room AS r ON r.romid = ira.romid " + "LEFT JOIN block AS b ON b.bloid = r.bloid "
				+ "LEFT JOIN floor AS f ON f.floid = r.floid " + "LEFT JOIN purposeofroom AS rp ON rp.rpid = r.rpid "
				+"LEFT JOIN vdrinvinfos as vidt on vidt.invid=id.invid "
				+ "left join invfileattach as ifa on ifa.qureid=qr.qureid");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
				conditions.add("ira.acadid = ?");
				parameters.add(bb.getAcadid());
			}
			if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
				conditions.add("ira.depid = ?");
				parameters.add(bb.getDepid());
			}
			if (bb.getQureid() != null && !bb.getQureid().isEmpty()){
				conditions.add("ira.qureid = ?");
				parameters.add(bb.getQureid());
			}
			if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
				conditions.add("ira.genitemid = ?");
				parameters.add(bb.getGenitemid());
			}
			if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
				conditions.add("ira.invid = ?");
				parameters.add(bb.getInvid());
			}
			if (bb.getRoomid() != null && !bb.getRoomid().isEmpty()) {
				conditions.add("ira.romid = ?");
				parameters.add(bb.getRoomid());
			}
			if (bb.getGrialid() != null && !bb.getGrialid().isEmpty()) {
				conditions.add("ira.grialid = ?");
				parameters.add(bb.getGrialid());
			}
			if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
				conditions.add("vdrid = ?");
				parameters.add(bb.getVdrid());
			}
			if (bb.getStatus()!= null && !bb.getStatus().isEmpty()) {
				conditions.add("ira.status = ?");
				parameters.add(bb.getStatus());
			}
		}
			if (!conditions.isEmpty()) {
				sql.append(" WHERE ").append(String.join(" AND ", conditions));
			}
		try {
			ps = con.prepareStatement(sql.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				RoomAllocationBean current = new RoomAllocationBean();
				current.setGrialid(rs.getString("ira_grialid"));
				current.setAcadid(rs.getString("ira_acadid"));
				current.setDepid(rs.getString("ira_depid"));
				current.setQureid(rs.getString("ira_qureid"));
				current.setGenitemid(rs.getString("ira_genitemid"));
				current.setInvid(rs.getString("ira_invid"));
				current.setRoomid(rs.getString("ira_romid"));
				current.setDepartmentname(rs.getString("dt.departmentname"));
				current.setAllotedqty(rs.getString("ira_allotedqty"));
				String allocationDate = rs.getString("ira_datevalue");
				if (allocationDate != null) {
					current.setDatevalue(DateConverter.convertDateFormat(allocationDate));
				}
				current.setDescription(rs.getString("ira_description"));
				current.setStatus(rs.getString("ira_status"));
				current.setUsername(rs.getString("ira_username"));
				current.setCreatedat(rs.getString("ira_createdat"));
				current.setAcademicyear(rs.getString("academicyear"));
				current.setDepartmentname(rs.getString("departmentname"));
				current.setQuotationno(rs.getString("quotationno"));
				current.setItemname(rs.getString("genitem"));
				current.setItemphoto(rs.getString("photo"));
				current.setVdrid(rs.getString("vdrid"));
				current.setBusinessname(rs.getString("businessname"));
				current.setInvrate(rs.getString("rate"));
				current.setIgstpercentage(rs.getString("igst"));
				current.setHsnid(rs.getString("hsnid"));
				current.setInvqty(rs.getString("quantity"));
				current.setInvunit(rs.getString("unit"));
				current.setInvdiscount(rs.getString("discount"));
				current.setTotalamount(rs.getString("totalamount"));
				current.setGstrate(rs.getString("gstrate"));
				current.setGstid(rs.getString("gstid"));
				current.setRoomnumber(rs.getString("roomnumber"));
				current.setRoomstatus(rs.getString("roomstatus"));
				current.setRoomdescription(rs.getString("roomdescription"));
				current.setBloid(rs.getString("bloid"));
				current.setBlockname(rs.getString("blockname"));
				current.setBlockalias(rs.getString("blockalias"));
				current.setFloid(rs.getString("floid"));
				current.setFloorname(rs.getString("floorname"));
				current.setFlooralias(rs.getString("flooralias"));
				current.setRpid(rs.getString("rpid"));
				current.setRoompurpose(rs.getString("roompurpose"));
				current.setItemproperties(rs.getString("itemproperties"));
				current.setGenitemmodelcode(rs.getString("itemcodes"));
				current.setFilename(rs.getString("filenames"));
				current.setVendorinvoicenumber(rs.getString("vendorinvoicenumber"));
				current.setInstituteinvoicenumber(rs.getString("instinvno"));
				current.setInvoicedate(rs.getString("vendorinvoicedate"));
				current.setGenericitemname(rs.getString("gi.genitem"));
				current.setQuantity(rs.getString("quantity"));
				current.setUnit(rs.getString("unit"));
				current.setGenitemcode(rs.getString("gi.itemcode"));
				allocations.add(current);
			}
		} catch (SQLException e) {
			log.error("Error retrieving item room allocation details: " + e.getMessage(), e);
		} finally {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException ignored) {
				}
			}
			if (ps != null) {
				try {
					ps.close();
				} catch (SQLException ignored) {
				}
			}
		}
		return allocations;
	}
	
	public String deleteAllottedItem(Connection con, RoomAllocationBean beanValue) {
	    if (beanValue == null
	            || beanValue.getGrialid() == null
	            || beanValue.getGrialid().trim().isEmpty()) {
	        return "INVALID_REQUEST";
	    }
	    String grialid = beanValue.getGrialid().trim();
	    boolean originalAutoCommit = true;
	    try {
	        originalAutoCommit = con.getAutoCommit();
	        con.setAutoCommit(false);
	        String selectSql =
	            "SELECT invid, qureid, genitemid, allotedqty "
	          + "FROM itemroomallocation "
	          + "WHERE grialid = ? FOR UPDATE";
	        long invid;
	        int qureid;
	        int genitemid;
	        BigDecimal allotedqty;
	        try (PreparedStatement selectPs = con.prepareStatement(selectSql)) {
	            selectPs.setString(1, grialid);
	            try (ResultSet rs = selectPs.executeQuery()) {
	                if (!rs.next()) {
	                    con.rollback();
	                    return "FAILED_TO_DELETE";
	                }
	                invid = rs.getLong("invid");
	                qureid = rs.getInt("qureid");
	                genitemid = rs.getInt("genitemid");
	                String qty = rs.getString("allotedqty");
	                if (qty == null || qty.trim().isEmpty()) {
	                    con.rollback();
	                    return "INVALID_ALLOTTED_QTY";
	                }
	                allotedqty = new java.math.BigDecimal(qty.trim());
	            }
	        }
	        String deleteSql ="DELETE FROM itemroomallocation WHERE grialid = ?";
	        try (PreparedStatement deletePs = con.prepareStatement(deleteSql)) {
	            deletePs.setString(1, grialid);
	            if (deletePs.executeUpdate() == 0) {
	                con.rollback();
	                return "FAILED_TO_DELETE";
	            }
	        }
	        String updateSql = "UPDATE invoicedetails "
	          + "SET remqty = COALESCE(remqty, quantity) + ? "
	          + "WHERE invid = ? AND qureid = ? AND genitemid = ?";
	        try (PreparedStatement updatePs = con.prepareStatement(updateSql)) {
	            updatePs.setBigDecimal(1, allotedqty);
	            updatePs.setLong(2, invid);
	            updatePs.setInt(3, qureid);
	            updatePs.setInt(4, genitemid);
	            if (updatePs.executeUpdate() == 0) {
	                con.rollback();
	                return "INVOICE_NOT_FOUND";
	            }
	        }
	        con.commit();
	        log.info("Item allocation deleted and invoice remaining quantity restored. grialid: {}", grialid);
	        return "SUCCESS";
	    } catch (NumberFormatException e) {
	        rollbackQuietly(con);
	        log.error("Invalid allotedqty for allocation grialid: {}", grialid, e);
	        return "INVALID_ALLOTTED_QTY";
	    } catch (Exception e) {
	        rollbackQuietly(con);
	        log.error("Error deleting allocation and restoring invoice quantity. grialid: {}", grialid, e);
	        return "SYSTEM_ERROR";
	    } finally {
	        try {
	            con.setAutoCommit(originalAutoCommit);
	        } catch (SQLException e) {
	            log.error("Could not restore connection auto-commit state", e);
	        }
	    }
	}
	
	public RoomAllocationBean getSerialnoDetailsAlreadyAlloted(Connection con, RoomAllocationBean bean)
			throws SQLException {
		String sql = "select arsnid from allotromsrlnos where invsnid=?";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, bean.getInvsnid());
			try (ResultSet rs = ps.executeQuery()) {
				if (!rs.next()){
					return null;
				}
				RoomAllocationBean found = new RoomAllocationBean();
				found.setArsnid(rs.getString("arsnid"));
				return found;
			}
		}
	}
	
	public RoomAllocationBean allotSerialnoDtltoRoom(Connection con, RoomAllocationBean bean)
			throws SQLException {
		String sql = "insert into allotromsrlnos(acadid,depid,qureid,genitemid,invid,invfaid,invsnid,romid,utilisedcount,"
				+ "username,description,status,createdat) values(?,?,?,?,?,?,?,?,?,?,?,?,now())";
		try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, bean.getAcadid());
			ps.setString(2, bean.getDepid());
			ps.setString(3, bean.getQureid());
			ps.setString(4, bean.getGenitemid());
			ps.setString(5, bean.getInvid());
			ps.setString(6, bean.getInvfaid());
			ps.setString(7, bean.getInvsnid());
			ps.setString(8, bean.getRoomid());
			ps.setString(9, bean.getUtilisedcount());
			ps.setString(10, bean.getUsername());
			ps.setString(11, bean.getDescription());
			ps.setString(12, bean.getStatus());
			if (ps.executeUpdate() == 0) {
				return null; }
			try (ResultSet rs = ps.getGeneratedKeys()) {
				if (rs.next()) {
					bean.setArsnid(rs.getString(1));
					}
				}
				return bean;
		} catch (SQLException e) {
			log.error("Error inserting serial number for room allottment", e);
			throw e;
		}
	}

	public List<RoomAllocationBean> getInvcGenItmSpecDtls(Connection con, RoomAllocationBean bb) {
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    List<RoomAllocationBean> baseClasses = new ArrayList<>();
	    StringBuilder sqlBuilder = new StringBuilder(
	        "SELECT q.qcspseid,q.invfaid,q.invpropsnid,q.dfctprodcnt,q.filename, "

	        // Academic year
	        + "a.academicyear AS academicYearName, "

	        // Department
	        + "d.departmentname AS departmentName, "
	        + "d.depcode AS departmentCode, "

	        // Generic item
	        + "g.genitem AS genericItemName, "
	        + "g.photo AS genericItemPhoto, "
	        + "g.itemcode AS genericItemCode, "

	        // Quotation
	        + "qr.filename AS quotationFilename, "
	        + "qr.quotationno AS quotationNumber, "
	        + "qr.datevalue AS quotationDate, "
	        + "qr.totalamount AS quotationTotalAmount, "

	        // Invoice attachment
	        + "ifa.invoiceno AS invoiceNumber, "
	        + "ifa.filename AS invoiceFilename, "
	        + "ifa.vdrid AS invoiceVendorId, "

	        // Invoice details
	        + "id.gstid, id.igst AS invoiceIgst, "
	        + "id.rate AS invoiceRate, "
	        + "id.hsnid, id.quantity AS invoiceQuantity, "
	        + "id.remqty AS invoiceRemainingQuantity, "
	        + "id.unit AS invoiceUnit, "
	        + "id.discount AS invoiceDiscount, "
	        + "id.totalamount AS invoiceTotalAmount, "
	        + "id.gstrate AS invoiceGstRate, "

	        // Specification serial number
	        + "iss.serialno AS specificationSerialNo, "
	        + "iss.gitpid AS serialPropertyId, "
	        + "iss.qupripid AS serialQuotationPropertyId, "
	        + "iss.invitpropid AS serialInvoicePropertyId, "

	        // Invoice specification details
	        + "isd.itspecinvid, "
	        + "isd.gitpid AS specGitpid, "
	        + "isd.qupripid AS specQupripid, "
	        + "isd.invitpropid AS specInvitpropid, "
	        + "isd.vdrid AS specVendorId, "
	        + "isd.igst AS specIgst, "
	        + "isd.rate AS specRate, "
	        + "isd.quantity AS specQuantity, "
	        + "isd.unit AS specUnit, "
	        + "isd.discount AS specDiscount, "
	        + "isd.totalamount AS specTotalAmount, "
	        + "isd.gstrate AS specGstRate, "
	        + "isd.username AS specUsername, "
	        + "isd.description AS specDescription, "
	        + "isd.status AS specStatus, "
	        + "isd.createdat AS specCreatedAt, "

	        // Generic item property
	        + "gp.propertyname AS propertyName, "

	        // Invoice item property values
	        + "vip.propvalue AS invoicePropertyValue, "

	        // Quotation property values
	        + "qpp.propvalue AS quotationPropertyValue "

	        + "FROM qualitycheckspecserino q "

	        + "LEFT JOIN academicyear a "
	        + "ON q.acadid = a.acadid "

	        + "LEFT JOIN departmenttype d "
	        + "ON q.depid = d.depid "

	        + "LEFT JOIN genericitem g "
	        + "ON q.genitemid = g.genitemid "

	        + "LEFT JOIN quotationregister qr "
	        + "ON q.qureid = qr.qureid "

	        + "LEFT JOIN invfileattach ifa "
	        + "ON q.invfaid = ifa.invfaid "

	        + "LEFT JOIN invoicedetails id "
	        + "ON q.invid = id.invid "

	        + "LEFT JOIN invitemspecserialnos iss "
	        + "ON q.invpropsnid = iss.invpropsnid "

	        + "LEFT JOIN itemspecinvoicedetails isd "
	        + "ON q.acadid = isd.acadid "
	        + "AND q.depid = isd.depid "
	        + "AND q.qureid = isd.qureid "
	        + "AND q.genitemid = isd.genitemid "
	        + "AND q.invid = isd.invid "
	        + "AND q.invfaid = isd.invfaid "
	        + "AND iss.invitpropid = isd.invitpropid "
	        + "LEFT JOIN genericitemproperties gp "
	        + "ON iss.gitpid = gp.gitpid "
	        + "LEFT JOIN vdrinvitemproperties vip "
	        + "ON iss.invitpropid = vip.invitpropid "
	        + "LEFT JOIN quoteprepitemprop qpp "
	        + "ON iss.qupripid = qpp.qupripid "
	    );
	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();
	    if (bb != null) {
	        if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	            conditions.add("q.acadid = ?");
	            parameters.add(bb.getAcadid());
	        }
	        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	            conditions.add("q.depid = ?");
	            parameters.add(bb.getDepid());
	        }
	        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	            conditions.add("q.qureid = ?");
	            parameters.add(bb.getQureid());
	        }
	        if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	            conditions.add("q.invid = ?");
	            parameters.add(bb.getInvid());
	        }
	        if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	            conditions.add("q.genitemid = ?");
	            parameters.add(bb.getGenitemid());
	        }
	        if (bb.getInvfaid() != null && !bb.getInvfaid().isEmpty()) {
	            conditions.add("q.invfaid = ?");
	            parameters.add(bb.getInvfaid());
	        }
	        if (bb.getInvpropsnid() != null && !bb.getInvpropsnid().isEmpty()) {
	            conditions.add("q.invpropsnid = ?");
	            parameters.add(bb.getInvpropsnid());
	        }
	    }
	    if (!conditions.isEmpty()) {
	        sqlBuilder.append(" WHERE ")
	                  .append(String.join(" AND ", conditions));
	    }

	    try {
	        ps = con.prepareStatement(sqlBuilder.toString());

	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }

	        rs = ps.executeQuery();

	        while (rs.next()) {
	        	RoomAllocationBean currentBb = new RoomAllocationBean();

	            // Main table: qualitycheckspecserino
	            currentBb.setQcspseid(rs.getString("qcspseid"));
	           // currentBb.setAcadid(rs.getString("acadid"));
	           //  currentBb.setDepid(rs.getString("depid"));
	          //  currentBb.setQureid(rs.getString("qureid"));
	           // currentBb.setGenitemid(rs.getString("genitemid"));
	            //currentBb.setInvid(rs.getString("invid"));
	           // currentBb.setInvfaid(rs.getString("invfaid"));
	            currentBb.setInvpropsnid(rs.getString("invpropsnid"));
	            currentBb.setDfctprodcnt(rs.getString("dfctprodcnt"));
	            currentBb.setFilename(rs.getString("filename"));
	            //currentBb.setDescription(rs.getString("description"));
	          //  currentBb.setStatus(rs.getString("status"));
	           // currentBb.setUsername(rs.getString("username"));
	          //  currentBb.setCreatedat(rs.getString("createdat"));

	            // Academic year and department
	            currentBb.setAcademicyear(rs.getString("academicYearName"));
	            currentBb.setDepartmentname(rs.getString("departmentName"));
	            currentBb.setDepcode(rs.getString("departmentCode"));

	            // Generic item
	            currentBb.setGenericitemname(rs.getString("genericItemName"));
	            currentBb.setItemphoto(rs.getString("genericItemPhoto"));
	            //currentBb.setGenericItemCode(rs.getString("genericItemCode"));

	            // Quotation
	           // currentBb.setQuotationFilename(rs.getString("quotationFilename"));
	            //currentBb.setQuotationNumber(rs.getString("quotationNumber"));
	          //  currentBb.setQuotationDate(rs.getString("quotationDate"));
	           // currentBb.setQuotationTotalAmount(rs.getString("quotationTotalAmount"));

	            // Invoice attachment
	          //  currentBb.setInvoiceNumber(rs.getString("invoiceNumber"));
	           // currentBb.setInvoiceFilename(rs.getString("invoiceFilename"));
	         //   currentBb.setInvoiceVendorId(rs.getString("invoiceVendorId"));

	            // Invoice details
	            currentBb.setGstid(rs.getString("gstid"));
	            currentBb.setIgst(rs.getString("invoiceIgst"));
	            currentBb.setRate(rs.getString("invoiceRate"));
	            currentBb.setHsnid(rs.getString("hsnid"));
	            currentBb.setInvqty(rs.getString("invoiceQuantity"));
	            currentBb.setRemqty(rs.getString("invoiceRemainingQuantity"));
	            currentBb.setInvunit(rs.getString("invoiceUnit"));
	            currentBb.setInvdiscount(rs.getString("invoiceDiscount"));
	            currentBb.setTotalamount(rs.getString("invoiceTotalAmount"));
	            currentBb.setGstrate(rs.getString("invoiceGstRate"));

	            // Specification serial number
	            currentBb.setSerialno(rs.getString("specificationSerialNo"));

	            // Invoice specification details
	            currentBb.setItspecinvid(rs.getString("itspecinvid"));
	            currentBb.setGitpid(rs.getString("specGitpid"));
	            currentBb.setQupripid(rs.getString("specQupripid"));
	            currentBb.setInvitpropid(rs.getString("specInvitpropid"));
	            currentBb.setSpecVendorId(rs.getString("specVendorId"));
	            currentBb.setSpecIgst(rs.getString("specIgst"));
	            currentBb.setSpecRate(rs.getString("specRate"));
	            currentBb.setSpecQuantity(rs.getString("specQuantity"));
	            currentBb.setSpecUnit(rs.getString("specUnit"));
	            currentBb.setSpecDiscount(rs.getString("specDiscount"));
	            currentBb.setSpecTotalAmount(rs.getString("specTotalAmount"));
	            currentBb.setSpecGstRate(rs.getString("specGstRate"));
	            currentBb.setSpecUsername(rs.getString("specUsername"));
	            currentBb.setSpecDescription(rs.getString("specDescription"));
	            currentBb.setSpecStatus(rs.getString("specStatus"));
	            currentBb.setSpecCreatedAt(rs.getString("specCreatedAt"));

	            // Property details
	            currentBb.setPropertyName(rs.getString("propertyName"));
	            currentBb.setInvoicePropertyValue(rs.getString("invoicePropertyValue"));
	            currentBb.setQuotationPropertyValue(rs.getString("quotationPropertyValue"));

	            baseClasses.add(currentBb);
	        }

	    } catch (SQLException e) {
	        log.error("Error retrieving quality check specification details: "
	                + e.getMessage(), e);
	    } finally {
	        if (rs != null) {
	            try {
	                rs.close();
	            } catch (SQLException ignored) {
	            }
	        }

	        if (ps != null) {
	            try {
	                ps.close();
	            } catch (SQLException ignored) {
	            }
	        }
	    }

	    return baseClasses;
	}
		
	public List<RoomAllocationBean> getInvcGenItmSpecCountDtls(
	        Connection con, RoomAllocationBean bb) {
	    List<RoomAllocationBean> baseClasses = new ArrayList<>();
	    String defectCount = "0";
	    String utilisedCount = "0";
	    List<String> defectConditions = new ArrayList<>();
	    List<Object> defectParameters = new ArrayList<>();
	    List<String> allocationConditions = new ArrayList<>();
	    List<Object> allocationParameters = new ArrayList<>();
	    if (bb != null) {
	        if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	            defectConditions.add("q.acadid = ?");
	            defectParameters.add(bb.getAcadid());
	            allocationConditions.add("a.acadid = ?");
	            allocationParameters.add(bb.getAcadid());
	        }
	        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	            defectConditions.add("q.depid = ?");
	            defectParameters.add(bb.getDepid());
	            allocationConditions.add("a.depid = ?");
	            allocationParameters.add(bb.getDepid());
	        }
	        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	            defectConditions.add("q.qureid = ?");
	            defectParameters.add(bb.getQureid());
	            allocationConditions.add("a.qureid = ?");
	            allocationParameters.add(bb.getQureid());
	        }
	        if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	            defectConditions.add("q.invid = ?");
	            defectParameters.add(bb.getInvid());
	            allocationConditions.add("a.invid = ?");
	            allocationParameters.add(bb.getInvid());
	        }
	        if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	            defectConditions.add("q.genitemid = ?");
	            defectParameters.add(bb.getGenitemid());
	            allocationConditions.add("a.genitemid = ?");
	            allocationParameters.add(bb.getGenitemid());
	        }
	        if (bb.getInvfaid() != null && !bb.getInvfaid().isEmpty()) {
	            defectConditions.add("q.invfaid = ?");
	            defectParameters.add(bb.getInvfaid());
	            allocationConditions.add("a.invfaid = ?");
	            allocationParameters.add(bb.getInvfaid());
	        }
	        if (bb.getInvitpropid() != null && !bb.getInvitpropid().isEmpty()) {
	            defectConditions.add("iss.invitpropid = ?");
	            defectParameters.add(bb.getInvitpropid());
	        }
	    }
	    String defectSql =
	            "SELECT COALESCE(COUNT(DISTINCT q.qcspseid), 0) AS dfctprodcnt " +
	            "FROM qualitycheckspecserino q " +
	            "INNER JOIN invitemspecserialnos iss " +
	            "ON iss.invpropsnid = q.invpropsnid " +
	            (defectConditions.isEmpty()
	                    ? ""
	                    : "WHERE " + String.join(" AND ", defectConditions));
	    List<String> utilisedConditions = new ArrayList<>(allocationConditions);
	    utilisedConditions.add("a.allotedqty IS NOT NULL");
	    utilisedConditions.add("a.allotedqty <> ''");
	    boolean filterByInvitpropid =
	            bb != null
	            && bb.getInvitpropid() != null
	            && !bb.getInvitpropid().isEmpty();
	    String utilisedSql =
	            "SELECT COALESCE(SUM(a.allotedqty), 0) AS utilisedcount " +
	            "FROM allotspecromsrlnos a " +
	            "JOIN itemspecinvoicedetails d " +
	            "  ON d.itspecinvid = a.itspecinvid " +
	            "WHERE " + String.join(" AND ", utilisedConditions) +
	            " AND EXISTS (SELECT 1 " +
	            "  FROM invitemspecserialnos iss " +
	            "  WHERE iss.invid = d.invid " +
	            "    AND iss.qureid = d.qureid " +
	            "    AND iss.gitpid = d.gitpid " +
	            "    AND iss.qupripid = d.qupripid " +
	            "    AND iss.invitpropid = d.invitpropid " +
	            (filterByInvitpropid ? " AND iss.invitpropid = ? " : "") +
	            ")";
	    try {
	        try (PreparedStatement defectPs = con.prepareStatement(defectSql)) {
	            for (int i = 0; i < defectParameters.size(); i++) {
	                defectPs.setObject(i + 1, defectParameters.get(i));
	            }
	            try (ResultSet rs = defectPs.executeQuery()) {
	                if (rs.next()) {
	                    defectCount = rs.getString("dfctprodcnt");
	                }
	            }
	        }
	        try (PreparedStatement utilisedPs = con.prepareStatement(utilisedSql)) {
	            int parameterIndex = 1;
	            for (Object parameter : allocationParameters) {
	                utilisedPs.setObject(parameterIndex++, parameter);
	            }
	            if (filterByInvitpropid) {
	                utilisedPs.setObject(parameterIndex, bb.getInvitpropid());
	            }
	            try (ResultSet rs = utilisedPs.executeQuery()) {
	                if (rs.next()) {
	                    utilisedCount = Long.toString(rs.getLong("utilisedcount"));
	                    }
	            }
	        }
	        RoomAllocationBean result = new RoomAllocationBean();
	        result.setDefprodcount(defectCount);
	        result.setUtilisedcount(utilisedCount);
	        baseClasses.add(result);
	    } catch (SQLException e) {
	        log.error("Error retrieving inventory specification counts", e);
	    }
	    return baseClasses;
	}

	public RoomAllocationBean addSpecificationRoomAllocationDetails(Connection con, RoomAllocationBean bean) throws SQLException {
		String updateSql = "UPDATE itemspecinvoicedetails SET remqty = COALESCE(remqty, quantity) - ? "
				+ "WHERE itspecinvid = ? AND COALESCE(remqty, quantity) >= ?";
		String insertSql = "INSERT INTO allotspecromsrlnos (acadid, depid, qureid, genitemid, invid, invfaid, "
				+ "romid, itspecinvid, allotedqty, datevalue, description, status, username, createdat) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";
		try {
			BigDecimal qty = new BigDecimal(bean.getAllotedqty());
			if (qty.signum() <= 0) {
				throw new SQLException("Allocated quantity must be greater than zero");
			}
			try (PreparedStatement updatePs = con.prepareStatement(updateSql)) {
				updatePs.setBigDecimal(1, qty);
				updatePs.setString(2, bean.getItspecinvid());
				updatePs.setBigDecimal(3, qty);
				if (updatePs.executeUpdate() != 1) {
					throw new SQLException(
							"Invoice detail not found or remaining quantity is insufficient. invid=" + bean.getItspecinvid());
				}
			}
			try (PreparedStatement insertPs = con.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
				insertPs.setString(1, bean.getAcadid());
				insertPs.setString(2, bean.getDepid());
				insertPs.setString(3, bean.getQureid());
				insertPs.setString(4, bean.getGenitemid());
				insertPs.setString(5, bean.getInvid());
				insertPs.setString(6, bean.getInvfaid());
				insertPs.setString(7, bean.getRoomid());
				insertPs.setString(8, bean.getItspecinvid());
				insertPs.setBigDecimal(9, qty);
				insertPs.setString(10, bean.getDatevalue());
				insertPs.setString(11, bean.getDescription());
				insertPs.setString(12, bean.getStatus());
				insertPs.setString(13, bean.getUsername());
				if (insertPs.executeUpdate() != 1) {
					throw new SQLException("Room allocation insert failed");
				}
				try (ResultSet rs = insertPs.getGeneratedKeys()) {
					if (rs.next()) {
						bean.setGrialid(rs.getString(1));
					}
				}
			}
			return bean;
		} catch (SQLException e) {
			log.error("Error inserting room allocation or updating invoice details remqty", e);
			throw e;
		} catch (NumberFormatException e) {
			throw new SQLException("Invalid allocated quantity: " + bean.getAllotedqty(), e);
		}
	}
	
	public List<RoomAllocationBean> getItemSpecInvoiceIdDetails(Connection con, RoomAllocationBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<RoomAllocationBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("select itspecinvid from itemspecinvoicedetails");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
				conditions.add("acadid = ?");
				parameters.add(bb.getAcadid());
			}
			if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
				conditions.add("depid = ?");
				parameters.add(bb.getDepid());
			}
			if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
				conditions.add("qureid = ?");
				parameters.add(bb.getQureid());
			}
			if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
				conditions.add("genitemid = ?");
				parameters.add(bb.getGenitemid());
			}
			if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
				conditions.add("invid = ?");
				parameters.add(bb.getInvid());
			}
			if (bb.getInvpropid() != null && !bb.getInvpropid().isEmpty()) {
				conditions.add("invitpropid= ?");
				parameters.add(bb.getInvpropid());
			}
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
				RoomAllocationBean currentBb = new RoomAllocationBean();
				currentBb.setItspecinvid(rs.getString("itspecinvid"));
				System.out.println("The selected itspecinvid is: "+currentBb.getItspecinvid());
				baseClasses.add(currentBb);
			}
		} catch (SQLException e) {
			log.error("Error retrieving Generic Item Specification Room Allocation details: " + e.getMessage());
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
		
	public int getSpecSerialAllocationLimit(Connection con, RoomAllocationBean bean)
	        throws SQLException {
	    String sql = "SELECT allotedqty FROM allotspecromsrlnos "+
	        "WHERE acadid = ? AND depid = ? AND qureid = ? AND genitemid = ? " +
	          " AND invid = ? AND romid = ? AND itspecinvid = ? FOR UPDATE";
	    int limit = 0;
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, bean.getAcadid());
	        ps.setString(2, bean.getDepid());
	        ps.setString(3, bean.getQureid());
	        ps.setString(4, bean.getGenitemid());
	        ps.setString(5, bean.getInvid());
	        ps.setString(6, bean.getRoomid());
	        ps.setString(7, bean.getItspecinvid());
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                String quantity = rs.getString("allotedqty");
	                if (quantity != null && !quantity.isBlank()) {
	                    limit += Integer.parseInt(quantity.trim());
	                }
	            }
	        }
	    }
	    return limit;
	}

	public int countSpecSerialsAllotted(Connection con, RoomAllocationBean bean)
	       throws SQLException {
	    String sql = "SELECT COUNT(*) FROM allotgenitemspecromsrlnos" +
	        " WHERE acadid = ? AND depid = ? AND qureid = ? AND genitemid = ? "+
	          " AND invid = ? AND romid = ? AND itspecinvid = ?";
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, bean.getAcadid());
	        ps.setString(2, bean.getDepid());
	        ps.setString(3, bean.getQureid());
	        ps.setString(4, bean.getGenitemid());
	        ps.setString(5, bean.getInvid());
	        ps.setString(6, bean.getRoomid());
	        ps.setString(7, bean.getItspecinvid());
	        try (ResultSet rs = ps.executeQuery()) {
	            return rs.next() ? rs.getInt(1) : 0;
	        }
	    }
	}
	
	public RoomAllocationBean getSpecSerialnoDetailsAlreadyAlloted(Connection con, RoomAllocationBean bean)
			throws SQLException {
		String sql = "select agenitmspsrlid from allotgenitemspecromsrlnos where invpropsnid=?";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, bean.getInvpropsnid());
			try (ResultSet rs = ps.executeQuery()) {
				if (!rs.next()){
					return null;
				}
				RoomAllocationBean found = new RoomAllocationBean();
				found.setAgenitmspsrlid(rs.getString("agenitmspsrlid"));
				return found;
			}
		}
	}
	
	public RoomAllocationBean allotSpecSerialnoDtltoRoom(Connection con, RoomAllocationBean bean)
			throws SQLException {
		String sql = "insert into allotgenitemspecromsrlnos(acadid,depid,qureid,genitemid,invid,invfaid,"
				+ "romid,itspecinvid,invpropsnid,utilisedcount,"
				+ "username,description,status,createdat) values(?,?,?,?,?,?,?,?,?,?,?,?,?,now())";
		try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, bean.getAcadid());
			ps.setString(2, bean.getDepid());
			ps.setString(3, bean.getQureid());
			ps.setString(4, bean.getGenitemid());
			ps.setString(5, bean.getInvid());
			ps.setString(6, bean.getInvfaid());
			ps.setString(7, bean.getRoomid());
			ps.setString(8, bean.getItspecinvid());
			ps.setString(9, bean.getInvpropsnid());
			ps.setString(10, bean.getUtilisedcount());
			ps.setString(11, bean.getUsername());
			ps.setString(12, bean.getDescription());
			ps.setString(13, bean.getStatus());
			if (ps.executeUpdate() == 0) {
				return null; }
			try (ResultSet rs = ps.getGeneratedKeys()) {
				if (rs.next()) {
					bean.setAgenitmspsrlid(rs.getString(1));
					}
				}
				return bean;
			} catch (SQLException e) {
			log.error("Error inserting serial number for room allottment", e);
			throw e;
		}
	}
	
	public int getSerialAllocationLimit(Connection con, RoomAllocationBean bean)
	        throws SQLException {
	    String sql = "SELECT allotedqty FROM itemroomallocation "+
	        "where acadid = ? AND depid = ? AND qureid = ? "+
	          " AND genitemid = ? AND invid = ? AND romid = ? FOR UPDATE";
	    int limit = 0;
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, bean.getAcadid());
	        ps.setString(2, bean.getDepid());
	        ps.setString(3, bean.getQureid());
	        ps.setString(4, bean.getGenitemid());
	        ps.setString(5, bean.getInvid());
	        ps.setString(6, bean.getRoomid());
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                String qty = rs.getString("allotedqty");
	                if (qty != null && !qty.isBlank()) {
	                    limit += Integer.parseInt(qty.trim());
	                }
	            }
	        }
	    }
	    return limit;
	}
	
	public List<RoomAllocationBean> getSpecItmImgdCodeDtls(Connection con,RoomAllocationBean bb) {
	    List<RoomAllocationBean> items = new ArrayList<>();
	    StringBuilder sql = new StringBuilder("SELECT gi.genitemid AS genitemid, gi.genitem AS genitem, " +
	        "gi.photo AS photo, gi.itemcode AS genericitemcode, " +
	        "gi.description AS genericdescription, gi.status AS genericstatus, " +
	        "gi.username AS genericusername, gi.createdat AS genericcreatedat, " +
	        "img.itmpropmdlimgid AS itmpropmdlimgid, img.genitemid AS imagegenitemid, " +
	        "img.filename AS filename, img.itemcode AS imageitemcode, " +
	        "img.description AS imagedescription, img.status AS imagestatus, " +
	        "img.username AS imageusername, img.createdat AS imagecreatedat " +
	        "FROM genitemspecmodelimages img " +
	        "LEFT JOIN genericitem gi ON img.genitemid = gi.genitemid");
	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();
	    if (bb != null) {
	         if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
		        conditions.add("img.acadid = ?");
		        parameters.add(bb.getAcadid());
		        }
	    	 if (bb.getDepid()!= null && !bb.getDepid().isEmpty()) {
		        conditions.add("img.depid = ?");
		        parameters.add(bb.getDepid());
		        }
	    	 if (bb.getQureid()!= null && !bb.getQureid().isEmpty()) {
		        conditions.add("img.qureid = ?");
		        parameters.add(bb.getQureid());
		        }
	    	 if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	            conditions.add("gi.genitemid = ?");
	            parameters.add(bb.getGenitemid());
	    	 	}
	    	 if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
		        conditions.add("img.invid= ?");
		        parameters.add(bb.getInvid());
		    	}
	    	 if (bb.getItspecinvid() != null && !bb.getItspecinvid().isEmpty()) {
		        conditions.add("img.itspecinvid= ?");
		        parameters.add(bb.getItspecinvid());
		    	}
	    	}
	    if (!conditions.isEmpty()) {
	        sql.append(" WHERE ").append(String.join(" AND ", conditions));
	    }
	    try (
	         PreparedStatement ps = con.prepareStatement(sql.toString())) {
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                RoomAllocationBean item = new RoomAllocationBean();
	                item.setItemphoto(rs.getString("photo"));
	                item.setItmmodelphoto(rs.getString("filename"));
	                item.setItemcode(rs.getString("genericitemcode"));
	                items.add(item);
	            }
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving assembled item (specification) generic item and image details: " + e.getMessage(), e);
	    }
	    return items;
	}

	public List<RoomAllocationBean> getSpecItemRoomAllocationDetails(
	        Connection con, RoomAllocationBean bb) {
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    List<RoomAllocationBean> allocations = new ArrayList<>();
	    StringBuilder sql = new StringBuilder(
	            "SELECT ira.aspsrlid AS aspsrlid, "
	            + "qr.filename AS quotationfilename, "
	            + "qr.datevalue AS quotationdate, "
	            + "qr.totalamount AS quotationtotalamount, "
	            + "ifa.invoiceno AS mkjcinvoicenumber, "
	            + "vidt.invdate AS vendorinvoicedate, "
	            + "vidt.invno AS vendorinvoiceno, "
	            + "ifa.filename AS invoiceattachmentfilename, "
	            + "ira.acadid AS ira_acadid, "
	            + "ira.depid AS ira_depid, "
	            + "ira.qureid AS ira_qureid, "
	            + "ira.genitemid AS ira_genitemid, "
	            + "ira.invid AS ira_invid, "
	            + "ira.romid AS ira_romid, "
	            + "ira.itspecinvid AS ira_itspecinvid, "
	            + "ira.invfaid AS ira_invfaid, "
	            + "ira.allotedqty AS ira_allotedqty, "
	            + "ira.datevalue AS ira_datevalue, "
	            + "ira.description AS ira_description, "
	            + "ira.status AS ira_status, "
	            + "ira.username AS ira_username, "
	            + "ira.createdat AS ira_createdat, "
	            + "CONCAT(gip.propertyname, ': ', vip.propvalue) AS itemproperties, "
	            + "img.itemcodes AS itemcodes, "
	            + "img.filenames AS filenames, "
	            + "ay.academicyear AS academicyear, "
	            + "dt.departmentname AS departmentname, "
	            + "qr.quotationno AS quotationno, "
	            + "gi.genitem AS genitem,"
	            + "gi.photo AS photo,gi.itemcode as genitemcode, "
	            + "isi.vdrid AS vdrid, "
	            + "isi.rate AS rate, "
	            + "isi.igst AS igst, "
	            + "id.hsnid AS hsnid, "
	            + "isi.quantity AS quantity, "
	            + "isi.unit AS unit, "
	            + "isi.discount AS discount, "
	            + "isi.totalamount AS totalamount, "
	            + "isi.gstrate AS gstrate, "
	            + "id.gstid AS gstid, "
	            + "vdr.businessname AS businessname, "
	            + "r.roomnumber AS roomnumber, "
	            + "r.status AS roomstatus, "
	            + "r.description AS roomdescription, "
	            + "b.bloid AS bloid, "
	            + "b.blockname AS blockname, "
	            + "b.alias AS blockalias, "
	            + "f.floid AS floid, "
	            + "f.floorname AS floorname, "
	            + "f.alias AS flooralias, "
	            + "rp.rpid AS rpid, "
	            + "rp.roompurpose AS roompurpose "
	            + "FROM allotspecromsrlnos AS ira "
	            + "LEFT JOIN academicyear AS ay "
	            + "ON ay.acadid = ira.acadid "
	            + "LEFT JOIN departmenttype AS dt "
	            + "ON dt.depid = ira.depid "
	            + "LEFT JOIN quotationregister AS qr "
	            + "ON qr.qureid = ira.qureid "
	            + "LEFT JOIN invfileattach AS ifa "
	            + "ON ifa.invfaid = ira.invfaid "
	            + "LEFT JOIN genericitem AS gi "
	            + "ON gi.genitemid = ira.genitemid "
	            + "LEFT JOIN invoicedetails AS id "
	            + "ON id.invid = ira.invid "
	            + "AND id.qureid = ira.qureid "
	            + "AND id.genitemid = ira.genitemid "
	            + "LEFT JOIN vdrinvinfos AS vidt "
	            + "ON vidt.invid = ira.invid "
	            + "LEFT JOIN itemspecinvoicedetails AS isi "
	            + "ON isi.itspecinvid = ira.itspecinvid "
	            + "LEFT JOIN vdrinvitemproperties AS vip "
	            + "ON vip.invitpropid = isi.invitpropid "
	            + "LEFT JOIN genericitemproperties AS gip "
	            + "ON gip.gitpid = isi.gitpid "
	            + "LEFT JOIN ("
	            + "    SELECT itspecinvid, "
	            + "           GROUP_CONCAT(DISTINCT itemcode "
	            + "               ORDER BY itmpropmdlimgid SEPARATOR ', ') AS itemcodes, "
	            + "           GROUP_CONCAT(filename "
	            + "               ORDER BY itmpropmdlimgid SEPARATOR ', ') AS filenames "
	            + "    FROM genitemspecmodelimages "
	            + "    GROUP BY itspecinvid"
	            + ") AS img "
	            + "ON img.itspecinvid = ira.itspecinvid "
	            + "LEFT JOIN vendorprofile AS vdr "
	            + "ON vdr.vdrid = isi.vdrid "
	            + "LEFT JOIN room AS r "
	            + "ON r.romid = ira.romid "
	            + "LEFT JOIN block AS b "
	            + "ON b.bloid = r.bloid "
	            + "LEFT JOIN floor AS f "
	            + "ON f.floid = r.floid "
	            + "LEFT JOIN purposeofroom AS rp "
	            + "ON rp.rpid = r.rpid "
	    );
	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();
	    if (bb != null) {
	        if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	            conditions.add("ira.acadid = ?");
	            parameters.add(bb.getAcadid());
	        }
	        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	            conditions.add("ira.depid = ?");
	            parameters.add(bb.getDepid());
	        }
	        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	            conditions.add("ira.qureid = ?");
	            parameters.add(bb.getQureid());
	        }
	        if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	            conditions.add("ira.genitemid = ?");
	            parameters.add(bb.getGenitemid());
	        }
	        if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	            conditions.add("ira.invid = ?");
	            parameters.add(bb.getInvid());
	        }
	        if (bb.getRoomid() != null && !bb.getRoomid().isEmpty()) {
	            conditions.add("ira.romid = ?");
	            parameters.add(bb.getRoomid());
	        }
	        // The existing bean property grialid is used for the table's aspsrlid.
	        if (bb.getGrialid() != null && !bb.getGrialid().isEmpty()) {
	            conditions.add("ira.aspsrlid = ?");
	            parameters.add(bb.getGrialid());
	        }
	    }
	    if (!conditions.isEmpty()) {
	        sql.append(" WHERE ").append(String.join(" AND ", conditions));
	    }
	    try {
	        ps = con.prepareStatement(sql.toString());
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        rs = ps.executeQuery();
	        while (rs.next()) {
	            RoomAllocationBean current = new RoomAllocationBean();
	            // Maps allotspecromsrlnos.aspsrlid to the existing bean property grialid.
	            current.setAspsrlid(rs.getString("aspsrlid"));
	            current.setAcadid(rs.getString("ira_acadid"));
	            current.setDepid(rs.getString("ira_depid"));
	            current.setQureid(rs.getString("ira_qureid"));
	            current.setGenitemid(rs.getString("ira_genitemid"));
	            current.setGenericitemname(rs.getString("genitem"));
	            current.setGenitemcode(rs.getString("genitemcode"));
	            current.setInvid(rs.getString("ira_invid"));
	            current.setRoomid(rs.getString("ira_romid"));
	            current.setAllotedqty(rs.getString("ira_allotedqty"));
	            current.setQuotationfilename(rs.getString("quotationfilename"));
	            current.setQuotationdate(rs.getString("quotationdate"));
	            //current.setQuotationtotalamount(rs.getString("quotationtotalamount"));
	            current.setInstituteinvoicenumber(rs.getString("mkjcinvoicenumber"));
	            //current.setInvoiceattachmentfilename(rs.getString("invoiceattachmentfilename"));
	            current.setInvoicedate(rs.getString("vendorinvoicedate"));
	            current.setVendorinvoicenumber(rs.getString("vendorinvoiceno"));
	            String allocationDate = rs.getString("ira_datevalue");
	            if (allocationDate != null) {
	                current.setDatevalue(DateConverter.convertDateFormat(allocationDate));
	            }
	            current.setDescription(rs.getString("ira_description"));
	            current.setStatus(rs.getString("ira_status"));
	            current.setUsername(rs.getString("ira_username"));
	            current.setCreatedat(rs.getString("ira_createdat"));
	            current.setAcademicyear(rs.getString("academicyear"));
	            current.setDepartmentname(rs.getString("departmentname"));
	            current.setQuotationno(rs.getString("quotationno"));
	            current.setItemname(rs.getString("genitem"));
	            current.setItemphoto(rs.getString("photo"));
	            current.setVdrid(rs.getString("vdrid"));
	            current.setBusinessname(rs.getString("businessname"));
	            current.setInvrate(rs.getString("rate"));
	            current.setIgstpercentage(rs.getString("igst"));
	            current.setHsnid(rs.getString("hsnid"));
	            current.setInvqty(rs.getString("quantity"));
	            current.setInvunit(rs.getString("unit"));
	            current.setInvdiscount(rs.getString("discount"));
	            current.setTotalamount(rs.getString("totalamount"));
	            current.setGstrate(rs.getString("gstrate"));
	            current.setGstid(rs.getString("gstid"));
	            current.setRoomnumber(rs.getString("roomnumber"));
	            current.setRoomstatus(rs.getString("roomstatus"));
	            current.setRoomdescription(rs.getString("roomdescription"));
	            current.setBloid(rs.getString("bloid"));
	            current.setBlockname(rs.getString("blockname"));
	            current.setBlockalias(rs.getString("blockalias"));
	            current.setFloid(rs.getString("floid"));
	            current.setFloorname(rs.getString("floorname"));
	            current.setQuantity(rs.getString("quantity"));
	            current.setUnit(rs.getString("unit"));
	            current.setFlooralias(rs.getString("flooralias"));
	            current.setRpid(rs.getString("rpid"));
	            current.setRoompurpose(rs.getString("roompurpose"));
	            current.setItemproperties(rs.getString("itemproperties"));
	            current.setItemcode(rs.getString("itemcodes"));
	            current.setGenitemmodelcode(rs.getString("itemcodes"));
	            current.setSpecfilename(rs.getString("filenames"));
	            allocations.add(current);
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving spec item room allocation details: "+ e.getMessage(),e);
	    } finally {
	        if (rs != null) {
	            try {
	                rs.close();
	            } catch (SQLException ignored1) {
	            	log.info("ignored error 1"+ignored1);
	            }
	        }
	        if (ps != null) {
	            try {
	                ps.close();
	            } catch (SQLException ignored2) {
	            	log.info("ignored error 2"+ignored2);
	            }
	        }
	    }
	    return allocations;
	}
	
	public int countSerialsAllottedToRoom(Connection con, RoomAllocationBean bean)
	        throws SQLException {
	    String sql = "SELECT count(*) from allotromsrlnos where acadid = ? and depid = ? and qureid = ? "+
	          " and genitemid = ? and invid = ? and romid = ?";
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, bean.getAcadid());
	        ps.setString(2, bean.getDepid());
	        ps.setString(3, bean.getQureid());
	        ps.setString(4, bean.getGenitemid());
	        ps.setString(5, bean.getInvid());
	        ps.setString(6, bean.getRoomid());
	        try (ResultSet rs = ps.executeQuery()) {
	            return rs.next() ? rs.getInt(1) : 0;
	        	}
	    	}
		}
	
	public String deleteSpecAllottedItem(Connection con, RoomAllocationBean beanValue) {
	    if (beanValue == null
	            || beanValue.getAspsrlid() == null
	            || beanValue.getAspsrlid().trim().isEmpty()) {
	        return "INVALID_REQUEST";
	    }
	    String aspsrlid = beanValue.getAspsrlid().trim();
	    boolean originalAutoCommit = true;
	    try {
	        originalAutoCommit = con.getAutoCommit();
	        con.setAutoCommit(false);
	        String selectSql =
	            "SELECT invid, qureid, genitemid,itspecinvid, allotedqty "
	          + "FROM allotspecromsrlnos "
	          + "WHERE aspsrlid = ? FOR UPDATE";
	        int qureid;
	        int genitemid;
	        String itspecinvid;
	        BigDecimal allotedqty;
	        try (PreparedStatement selectPs = con.prepareStatement(selectSql)) {
	            selectPs.setString(1, aspsrlid);
	            try (ResultSet rs = selectPs.executeQuery()) {
	                if (!rs.next()) {
	                    con.rollback();
	                    return "FAILED_TO_DELETE";
	                }
	               // invid = rs.getLong("invid");
	                qureid = rs.getInt("qureid");
	                genitemid = rs.getInt("genitemid");
	                itspecinvid=rs.getString("itspecinvid");
	                String qty = rs.getString("allotedqty");
	                if (qty == null || qty.trim().isEmpty()) {
	                    con.rollback();
	                    return "INVALID_ALLOTTED_QTY";
	                }
	                allotedqty = new BigDecimal(qty.trim());
	            }
	        }
	        String deleteSql ="DELETE FROM allotspecromsrlnos WHERE aspsrlid = ?";
	        try (PreparedStatement deletePs = con.prepareStatement(deleteSql)) {
	            deletePs.setString(1, aspsrlid);
	            if (deletePs.executeUpdate() == 0) {
	                con.rollback();
	                return "FAILED_TO_DELETE";
	            }
	        }
	        String updateSql = "UPDATE itemspecinvoicedetails "
	          + "SET remqty = COALESCE(remqty, quantity) + ? "
	          + "WHERE itspecinvid = ? AND qureid = ? AND genitemid = ?";
	        try (PreparedStatement updatePs = con.prepareStatement(updateSql)) {
	            updatePs.setBigDecimal(1, allotedqty);
	            updatePs.setString(2, itspecinvid);
	            updatePs.setInt(3, qureid);
	            updatePs.setInt(4, genitemid);
	            if (updatePs.executeUpdate() == 0) {
	                con.rollback();
	                return "INVOICE_NOT_FOUND";
	            }
	        }
	        con.commit();
	        log.info("Item allocation (Custom Build Generic Item) deleted and invoice remaining "
	        		+ "quantity restored. aspsrlid: {}", aspsrlid);
	        return "SUCCESS";
	    } catch (NumberFormatException e) {
	        rollbackQuietly(con);
	        log.error("Invalid allotedqty for allocation aspsrlid: {}", aspsrlid, e);
	        return "INVALID_ALLOTTED_QTY";
	    } catch (Exception e) {
	        rollbackQuietly(con);
	        log.error("Error deleting allocation (Custom Build Generic Item) and restoring "
	        		+ "invoice quantity. aspsrlid: {}", aspsrlid, e);
	        return "SYSTEM_ERROR";
	    } finally {
	        try {
	            con.setAutoCommit(originalAutoCommit);
	        } catch (SQLException e) {
	            log.error("Could not restore connection auto-commit state", e);
	        }
	    }
	}
	
	public List<RoomAllocationBean> getRoomAllocationwithSerialNoDetails(Connection con, RoomAllocationBean bb) {
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    List<RoomAllocationBean> allocations = new ArrayList<>();

	    StringBuilder sql = new StringBuilder(
	    	    "SELECT ars.arsnid AS arsnid, " +
	    	    "vdr.businessname AS vendorname, " +
	    	    "vidt.invdate AS vendorinvoicedate, " +
	    	    "vidt.invno AS vendorinvoiceno, " +
	    	    "ifa.invoiceno AS mkjcinvoicenumber, "+
	    	    
	    	    "gi.genitem AS genericitemname, gi.itemcode AS genitemcode, " +
	    	    "ip.itemproperties AS itemproperties, img.itemcodes AS modelitemcodes, " +
	    	    "img.filenames AS modelitemfilenames, "+
	    	    "ars.acadid AS ira_acadid, ars.depid AS ira_depid, " +
	    	    "ars.qureid AS ira_qureid, ars.genitemid AS ira_genitemid, " +
	    	    "ars.invid AS ira_invid, ars.romid AS ira_romid, " +
	    	    "ars.utilisedcount AS utilisedcount, " +
	    	    "isn.invsnid AS invsnid, isn.serialno AS serialno, " +
	    	    "isn.username AS serial_username, isn.description AS serial_description, " +
	    	    "isn.status AS serial_status, isn.createdat AS serial_createdat, " +
	    	    "ay.academicyear AS academicyear, dt.departmentname AS departmentname, " +
	    	    "qr.quotationno AS quotationno, gi.genitem AS genitem, gi.photo AS photo, " +
	    	    "id.vdrid AS vdrid, id.rate AS rate, id.quantity AS quantity, id.unit AS unit, " +
	    	    "r.roomnumber AS roomnumber, r.status AS roomstatus, " +
	    	    "r.description AS roomdescription, b.bloid AS bloid, b.blockname AS blockname, " +
	    	    "b.alias AS blockalias, f.floid AS floid, f.floorname AS floorname, " +
	    	    "f.alias AS flooralias, rp.rpid AS rpid, rp.roompurpose AS roompurpose " +
	    	    "FROM allotromsrlnos AS ars " +
	    	    "LEFT JOIN invoicedetails AS id ON id.invid = ars.invid " +
	    	    "AND id.qureid = ars.qureid AND id.genitemid = ars.genitemid " +
	    	    "LEFT JOIN vendorprofile AS vdr ON vdr.vdrid = id.vdrid " +
	    	    "LEFT JOIN vdrinvinfos AS vidt ON vidt.invid = ars.invid " +
	    	    "LEFT JOIN invfileattach AS ifa ON ifa.invfaid = ars.invfaid " +
	    	    "LEFT JOIN (" +
	    	    "    SELECT acadid, depid, qureid, genitemid, invid, " +
	    	    "           GROUP_CONCAT(DISTINCT itemcode ORDER BY itmmdlimgid SEPARATOR ', ') AS itemcodes, " +
	    	    "           GROUP_CONCAT(filename ORDER BY itmmdlimgid SEPARATOR ', ') AS filenames " +
	    	    "    FROM genitemmodelimages " +
	    	    "    GROUP BY acadid, depid, qureid, genitemid, invid" +
	    	    ") AS img ON img.acadid = ars.acadid AND img.depid = ars.depid " +
	    	    "AND img.qureid = ars.qureid AND img.genitemid = ars.genitemid " +
	    	    "AND img.invid = ars.invid " +
	    	    "LEFT JOIN (" +
	    	    "    SELECT vip.invid, vip.qureid, vip.genitemid, " +
	    	    "           GROUP_CONCAT(CONCAT(gip.propertyname, ': ', vip.propvalue) " +
	    	    "           ORDER BY vip.gitpid SEPARATOR ', ') AS itemproperties " +
	    	    "    FROM vdrinvitemproperties AS vip " +
	    	    "    LEFT JOIN genericitemproperties AS gip ON gip.gitpid = vip.gitpid " +
	    	    "    GROUP BY vip.invid, vip.qureid, vip.genitemid" +
	    	    ") AS ip ON ip.invid = ars.invid AND ip.qureid = ars.qureid " +
	    	    "AND ip.genitemid = ars.genitemid "+
	    	    "LEFT JOIN invitemserialnos AS isn ON isn.invsnid = ars.invsnid " +
	    	    "LEFT JOIN academicyear AS ay ON ay.acadid = ars.acadid " +
	    	    "LEFT JOIN departmenttype AS dt ON dt.depid = ars.depid " +
	    	    "LEFT JOIN quotationregister AS qr ON qr.qureid = ars.qureid " +
	    	    "LEFT JOIN genericitem AS gi ON gi.genitemid = ars.genitemid " +
	    	    //"LEFT JOIN invoicedetails AS id ON id.invid = ars.invid " +
	    	    //"AND id.qureid = ars.qureid AND id.genitemid = ars.genitemid " +
	    	    "LEFT JOIN room AS r ON r.romid = ars.romid " +
	    	    "LEFT JOIN block AS b ON b.bloid = r.bloid " +
	    	    "LEFT JOIN floor AS f ON f.floid = r.floid " +
	    	    "LEFT JOIN purposeofroom AS rp ON rp.rpid = r.rpid "
	    	);

	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();

	    if (bb != null) {
	        if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	            conditions.add("ars.acadid = ?");
	            parameters.add(bb.getAcadid());
	        }
	        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	            conditions.add("ars.depid = ?");
	            parameters.add(bb.getDepid());
	        }
	        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	            conditions.add("ars.qureid = ?");
	            parameters.add(bb.getQureid());
	        }
	        if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	            conditions.add("ars.genitemid = ?");
	            parameters.add(bb.getGenitemid());
	        }
	        if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	            conditions.add("ars.invid = ?");
	            parameters.add(bb.getInvid());
	        }
	        if (bb.getRoomid() != null && !bb.getRoomid().isEmpty()) {
	            conditions.add("ars.romid = ?");
	            parameters.add(bb.getRoomid());
	        }
	        if (bb.getArsnid() != null && !bb.getArsnid().isEmpty()) {
	            conditions.add("ars.arsnid = ?");
	            parameters.add(bb.getArsnid());
	        }
	        if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
	        	conditions.add("vdr.vdrid = ?");
	            parameters.add(bb.getVdrid());
	        }
	    }
	    if (!conditions.isEmpty()) {
	        sql.append(" WHERE ").append(String.join(" AND ", conditions));
	    }

	    try {
	        ps = con.prepareStatement(sql.toString());
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        rs = ps.executeQuery();
	        while (rs.next()) {
	        	RoomAllocationBean current = new RoomAllocationBean();

	        	current.setGrialid(rs.getString("arsnid")); // Use a dedicated arsnid setter if the bean has one
	        	current.setAcadid(rs.getString("ira_acadid"));
	        	current.setDepid(rs.getString("ira_depid"));
	        	current.setQureid(rs.getString("ira_qureid"));
	        	current.setGenitemid(rs.getString("ira_genitemid"));
	        	current.setInvid(rs.getString("ira_invid"));
	        	current.setRoomid(rs.getString("ira_romid"));

	        	current.setAcademicyear(rs.getString("academicyear"));
	        	current.setDepartmentname(rs.getString("departmentname"));
	        	current.setQuotationno(rs.getString("quotationno"));
	        	current.setItemname(rs.getString("genitem"));
	        	current.setItemphoto(rs.getString("photo"));

	        	current.setVdrid(rs.getString("vdrid"));
	        	current.setInvrate(rs.getString("rate"));
	        	current.setInvqty(rs.getString("quantity"));
	        	current.setInvunit(rs.getString("unit"));

	        	current.setRoomnumber(rs.getString("roomnumber"));
	        	current.setRoomstatus(rs.getString("roomstatus"));
	        	current.setRoomdescription(rs.getString("roomdescription"));
	        	current.setBloid(rs.getString("bloid"));
	        	current.setBlockname(rs.getString("blockname"));
	        	current.setBlockalias(rs.getString("blockalias"));
	        	current.setFloid(rs.getString("floid"));
	        	current.setFloorname(rs.getString("floorname"));
	        	current.setFlooralias(rs.getString("flooralias"));
	        	current.setRpid(rs.getString("rpid"));
	        	current.setRoompurpose(rs.getString("roompurpose"));
	        	current.setGenericitemname(rs.getString("genitem"));
	        	// New allocation and serial details
	        	current.setInvsnid(rs.getString("invsnid")); // Add this setter/field if missing
	        	current.setSerialno(rs.getString("serialno")); // Add this setter/field if missing
	        	current.setUtilisedcount(rs.getString("utilisedcount")); // Add this setter/field if missing
	        	current.setUsername(rs.getString("serial_username")); // If needed
	        	current.setDescription(rs.getString("serial_description")); // If needed
	        	current.setStatus(rs.getString("serial_status")); // If needed
	        	current.setCreatedat(rs.getString("serial_createdat")); // If needed
	        	//
	        	current.setGenericitemname(rs.getString("genericitemname"));
	        	current.setGenitemcode(rs.getString("genitemcode"));
	        	current.setItemproperties(rs.getString("itemproperties"));
	        	current.setGenitemmodelcode(rs.getString("modelitemcodes"));
	        	current.setFilename(rs.getString("modelitemfilenames"));
	        	current.setBusinessname(rs.getString("vendorname"));
	        	current.setInvoicedate(rs.getString("vendorinvoicedate"));
	        	current.setVendorinvoicenumber(rs.getString("vendorinvoiceno"));
	        	current.setInstituteinvoicenumber(rs.getString("mkjcinvoicenumber"));
	        	allocations.add(current);
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving item room allocation details: " + e.getMessage(), e);
	    } finally {
	        if (rs != null) {
	            try {
	                rs.close();
	            } catch (SQLException ignored) {
	            }
	        }
	        if (ps != null) {
	            try {
	                ps.close();
	            } catch (SQLException ignored) {
	            }
	        }
	    }

	    return allocations;
	}
	
	public List<RoomAllocationBean> getSpecItemSrlNoRoomAllocationDetails(
	        Connection con, RoomAllocationBean bb) {
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    List<RoomAllocationBean> allocations = new ArrayList<>();
	    StringBuilder sql = new StringBuilder(
	            "SELECT ira.agenitmspsrlid AS agenitmspsrlid,"
	            + "ira.utilisedcount AS utilisedcount,"
	            + "iss.invpropsnid AS invpropsnid,"
	            + "iss.serialno AS serialno,"
	            + "iss.username AS serial_username, "
	            + "iss.description AS serial_description,"
	            + "iss.status AS serial_status,"
	            + "iss.createdat AS serial_createdat,"
	            + "qr.filename AS quotationfilename, "
	            + "qr.datevalue AS quotationdate, "
	            + "qr.totalamount AS quotationtotalamount, "
	            + "ifa.invoiceno AS mkjcinvoicenumber, "
	            + "vidt.invdate AS vendorinvoicedate, "
	            + "vidt.invno AS vendorinvoiceno, "
	            + "ifa.filename AS invoiceattachmentfilename, "
	            + "ira.acadid AS ira_acadid, "
	            + "ira.depid AS ira_depid, "
	            + "ira.qureid AS ira_qureid, "
	            + "ira.genitemid AS ira_genitemid, "
	            + "ira.invid AS ira_invid, "
	            + "ira.romid AS ira_romid, "
	            + "ira.itspecinvid AS ira_itspecinvid, "
	            + "ira.invfaid AS ira_invfaid, "
	            + "ira.description AS ira_description, "
	            + "ira.status AS ira_status, "
	            + "ira.username AS ira_username, "
	            + "ira.createdat AS ira_createdat, "
	            + "CONCAT(gip.propertyname, ': ', vip.propvalue) AS itemproperties, "
	            + "img.itemcodes AS itemcodes, "
	            + "img.filenames AS filenames, "
	            + "ay.academicyear AS academicyear, "
	            + "dt.departmentname AS departmentname, "
	            + "qr.quotationno AS quotationno, "
	            + "gi.genitem AS genitem,"
	            + "gi.photo AS photo,gi.itemcode as genitemcode, "
	            + "isi.vdrid AS vdrid, "
	            + "isi.rate AS rate, "
	            + "isi.igst AS igst, "
	            + "id.hsnid AS hsnid, "
	            + "isi.quantity AS quantity, "
	            + "isi.unit AS unit, "
	            + "isi.discount AS discount, "
	            + "isi.totalamount AS totalamount, "
	            + "isi.gstrate AS gstrate, "
	            + "id.gstid AS gstid, "
	            + "vdr.businessname AS businessname, "
	            + "r.roomnumber AS roomnumber, "
	            + "r.status AS roomstatus, "
	            + "r.description AS roomdescription, "
	            + "b.bloid AS bloid, "
	            + "b.blockname AS blockname, "
	            + "b.alias AS blockalias, "
	            + "f.floid AS floid, "
	            + "f.floorname AS floorname, "
	            + "f.alias AS flooralias, "
	            + "rp.rpid AS rpid, "
	            + "rp.roompurpose AS roompurpose "
	            + "FROM allotgenitemspecromsrlnos AS ira "
	            + "LEFT JOIN academicyear AS ay "
	            + "ON ay.acadid = ira.acadid "
	            + "LEFT JOIN departmenttype AS dt "
	            + "ON dt.depid = ira.depid "
	            + "LEFT JOIN quotationregister AS qr "
	            + "ON qr.qureid = ira.qureid "
	            + "LEFT JOIN invfileattach AS ifa "
	            + "ON ifa.invfaid = ira.invfaid "
	            + "LEFT JOIN genericitem AS gi "
	            + "ON gi.genitemid = ira.genitemid "
	            + "LEFT JOIN invoicedetails AS id "
	            + "ON id.invid = ira.invid "
	            + "AND id.qureid = ira.qureid "
	            + "AND id.genitemid = ira.genitemid "
	            + "LEFT JOIN vdrinvinfos AS vidt "
	            + "ON vidt.invid = ira.invid "
	            + "LEFT JOIN itemspecinvoicedetails AS isi "
	            + "ON isi.itspecinvid = ira.itspecinvid "
	            + "LEFT JOIN invitemspecserialnos AS iss "
	            + "ON iss.invpropsnid = ira.invpropsnid "
	            + "LEFT JOIN vdrinvitemproperties AS vip "
	            + "ON vip.invitpropid = isi.invitpropid "
	            + "LEFT JOIN genericitemproperties AS gip "
	            + "ON gip.gitpid = isi.gitpid "
	            + "LEFT JOIN ("
	            + "    SELECT itspecinvid, "
	            + "           GROUP_CONCAT(DISTINCT itemcode "
	            + "               ORDER BY itmpropmdlimgid SEPARATOR ', ') AS itemcodes, "
	            + "           GROUP_CONCAT(filename "
	            + "               ORDER BY itmpropmdlimgid SEPARATOR ', ') AS filenames "
	            + "    FROM genitemspecmodelimages "
	            + "    GROUP BY itspecinvid"
	            + ") AS img "
	            + "ON img.itspecinvid = ira.itspecinvid "
	            + "LEFT JOIN vendorprofile AS vdr "
	            + "ON vdr.vdrid = isi.vdrid "
	            + "LEFT JOIN room AS r "
	            + "ON r.romid = ira.romid "
	            + "LEFT JOIN block AS b "
	            + "ON b.bloid = r.bloid "
	            + "LEFT JOIN floor AS f "
	            + "ON f.floid = r.floid "
	            + "LEFT JOIN purposeofroom AS rp "
	            + "ON rp.rpid = r.rpid "
	    );
	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();
	    if (bb != null) {
	        if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	            conditions.add("ira.acadid = ?");
	            parameters.add(bb.getAcadid());
	        }
	        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	            conditions.add("ira.depid = ?");
	            parameters.add(bb.getDepid());
	        }
	        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	            conditions.add("ira.qureid = ?");
	            parameters.add(bb.getQureid());
	        }
	        if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	            conditions.add("ira.genitemid = ?");
	            parameters.add(bb.getGenitemid());
	        }
	        if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	            conditions.add("ira.invid = ?");
	            parameters.add(bb.getInvid());
	        }
	        if (bb.getRoomid() != null && !bb.getRoomid().isEmpty()) {
	            conditions.add("ira.romid = ?");
	            parameters.add(bb.getRoomid());
	        }
	        // The existing bean property grialid is used for the table's aspsrlid.
	        if (bb.getGrialid() != null && !bb.getGrialid().isEmpty()) {
	            conditions.add("ira.aspsrlid = ?");
	            parameters.add(bb.getGrialid());
	        }
	    }
	    if (!conditions.isEmpty()) {
	        sql.append(" WHERE ").append(String.join(" AND ", conditions));
	    }
	    try {
	        ps = con.prepareStatement(sql.toString());
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        rs = ps.executeQuery();
	        while (rs.next()) {
	            RoomAllocationBean current = new RoomAllocationBean();
	            // Maps allotspecromsrlnos.aspsrlid to the existing bean property grialid.
	            //current.setAspsrlid(rs.getString("aspsrlid"));
	            current.setAcadid(rs.getString("ira_acadid"));
	            current.setDepid(rs.getString("ira_depid"));
	            current.setQureid(rs.getString("ira_qureid"));
	            current.setGenitemid(rs.getString("ira_genitemid"));
	            current.setGenericitemname(rs.getString("genitem"));
	            current.setGenitemcode(rs.getString("genitemcode"));
	            current.setInvid(rs.getString("ira_invid"));
	            current.setRoomid(rs.getString("ira_romid"));
	            //current.setAllotedqty(rs.getString("ira_allotedqty"));
	            current.setQuotationfilename(rs.getString("quotationfilename"));
	            current.setQuotationdate(rs.getString("quotationdate"));
	            //current.setQuotationtotalamount(rs.getString("quotationtotalamount"));
	            current.setInstituteinvoicenumber(rs.getString("mkjcinvoicenumber"));
	            //current.setInvoiceattachmentfilename(rs.getString("invoiceattachmentfilename"));
	            current.setInvoicedate(rs.getString("vendorinvoicedate"));
	            current.setVendorinvoicenumber(rs.getString("vendorinvoiceno"));
	            current.setDescription(rs.getString("ira_description"));
	            current.setStatus(rs.getString("ira_status"));
	            current.setUsername(rs.getString("ira_username"));
	            current.setCreatedat(rs.getString("ira_createdat"));
	            current.setAcademicyear(rs.getString("academicyear"));
	            current.setDepartmentname(rs.getString("departmentname"));
	            current.setQuotationno(rs.getString("quotationno"));
	            current.setItemname(rs.getString("genitem"));
	            current.setItemphoto(rs.getString("photo"));
	            current.setVdrid(rs.getString("vdrid"));
	            current.setBusinessname(rs.getString("businessname"));
	            current.setInvrate(rs.getString("rate"));
	            current.setIgstpercentage(rs.getString("igst"));
	            current.setHsnid(rs.getString("hsnid"));
	            current.setInvqty(rs.getString("quantity"));
	            current.setInvunit(rs.getString("unit"));
	            current.setInvdiscount(rs.getString("discount"));
	            current.setTotalamount(rs.getString("totalamount"));
	            current.setGstrate(rs.getString("gstrate"));
	            current.setGstid(rs.getString("gstid"));
	            current.setRoomnumber(rs.getString("roomnumber"));
	            current.setRoomstatus(rs.getString("roomstatus"));
	            current.setRoomdescription(rs.getString("roomdescription"));
	            current.setBloid(rs.getString("bloid"));
	            current.setBlockname(rs.getString("blockname"));
	            current.setBlockalias(rs.getString("blockalias"));
	            current.setFloid(rs.getString("floid"));
	            current.setFloorname(rs.getString("floorname"));
	            current.setQuantity(rs.getString("quantity"));
	            current.setUnit(rs.getString("unit"));
	            current.setFlooralias(rs.getString("flooralias"));
	            current.setRpid(rs.getString("rpid"));
	            current.setRoompurpose(rs.getString("roompurpose"));
	            current.setItemproperties(rs.getString("itemproperties"));
	            current.setItemcode(rs.getString("itemcodes"));
	            current.setGenitemmodelcode(rs.getString("itemcodes"));
	            current.setSpecfilename(rs.getString("filenames"));
	            current.setAgenitmspsrlid(rs.getString("agenitmspsrlid"));
	            current.setUtilisedcount(rs.getString("utilisedcount"));
	            current.setInvpropsnid(rs.getString("invpropsnid"));
	            current.setSerialno(rs.getString("serialno"));
	            current.setUsername(rs.getString("serial_username"));
	            current.setStatus(rs.getString("serial_status"));
	            current.setCreatedat(rs.getString("serial_createdat"));
	            allocations.add(current);
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving Custom Generic item room allocation details: "+ e.getMessage(),e);
	    } finally {
	        if (rs != null) {
	            try {
	                rs.close();
	            } catch (SQLException ignored1) {
	            	log.info("ignored error 1"+ignored1);
	            }
	        }
	        if (ps != null) {
	            try {
	                ps.close();
	            } catch (SQLException ignored2) {
	            	log.info("ignored error 2"+ignored2);
	            }
	        }
	    }
	    return allocations;
	}
	
	
	
	private void rollbackQuietly(Connection con) {
	    try {
	        con.rollback();
	    } catch (SQLException e) {
	        log.error("Rollback failed", e);
	    }
	}

	
	
}