package com.mkjcstock.dao.roomallocation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.bean.roomallocation.RoomAllocationBean;
import com.mkjcstock.dao.connection.basedao.BaseDAO;

public class RoomAllocationDao extends BaseDAO {
	private static final Logger log = LogManager.getLogger(RoomAllocationDao.class);
	public RoomAllocationBean addRoomAllocationDetails(Connection con, RoomAllocationBean bean) 
			throws SQLException {
		String sql = "insert into itemroomallocation(acadid,depid,qureid,genitemid,invid,romid,"
				+ "allotedqty,datevalue,description,status,username,"
				+ "createdat) values(?,?,?,?,?,?,?,?,?,?,?,now())";
		try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, bean.getAcadid());
			ps.setString(2, bean.getDepid());
			ps.setString(3, bean.getQureid());
			ps.setString(4, bean.getGenitemid());
			ps.setString(5, bean.getInvid());
			ps.setString(6, bean.getRoomid());
			ps.setString(7, bean.getAllotedqty());
			ps.setString(8, bean.getDatevalue());
			ps.setString(9, bean.getDescription());
			ps.setString(10, bean.getStatus());
			ps.setString(11, bean.getUsername());
			if (ps.executeUpdate() == 0) {
				return null;
			}
			try (ResultSet rs = ps.getGeneratedKeys()) {
				if (rs.next()) {
					bean.setGrialid(rs.getString(1));
				}
			}
			return bean;
		} catch (SQLException e) {
			log.error("Error Inserting Room Allocation", e);
			throw e;
		}
	}

	public List<RoomAllocationBean> getInvidDetails(Connection con, RoomAllocationBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<RoomAllocationBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("SELECT ia.invfaid,ia.filename,id.invid FROM invfileattach AS ia "
				+ "INNER JOIN invoicedetails AS id ON id.invfaid = ia.invfaid");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
				conditions.add("id.acadid = ?");
				parameters.add(bb.getAcadid());
			}
			if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
				conditions.add("id.depid = ?");
				parameters.add(bb.getDepid());
			}
			if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
				conditions.add("id.qureid = ?");
				parameters.add(bb.getQureid());
			}
			if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
				conditions.add("id.vdrid = ?");
				parameters.add(bb.getVdrid());
			}
			if (bb.getInvfaid() != null && !bb.getInvfaid().isEmpty()) {
				conditions.add("id.invfaid = ?");
				parameters.add(bb.getInvfaid());
			}
			if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
				conditions.add("id.invid = ?");
				parameters.add(bb.getInvid());
			}
			if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
				conditions.add("id.genitemid = ?");
				parameters.add(bb.getGenitemid());
			}
			if (bb.getInvoiceno() != null && !bb.getInvoiceno().isEmpty()) {
				conditions.add("ia.invoiceno = ?");
				parameters.add(bb.getInvoiceno());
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
				currentBb.setInvid(rs.getString("id.invid"));
				currentBb.setInvfaid(rs.getString("ia.invfaid"));
				currentBb.setFilename(rs.getString("ia.filename"));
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