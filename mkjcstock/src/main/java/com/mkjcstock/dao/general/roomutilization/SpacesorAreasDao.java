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

	public RoomSettingsBean insertSpacesorAreasDetails(Connection con, RoomSettingsBean bb) throws SQLException {
		RoomSettingsBean createdBean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "insert into spacesorareas(type,description,status,username,createdat)" + " values(?,?,?,?,now())";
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

	public List<RoomSettingsBean> getAllSpaceorareasonQuery(Connection con, RoomSettingsBean bean) throws SQLException {

		List<RoomSettingsBean> list = new ArrayList<>();

		PreparedStatement ps = null;
		ResultSet rs = null;

		StringBuilder sql = new StringBuilder();

		sql.append("SELECT spaceid, type, description, status, username, createdat " + "FROM spacesorareas "
				+ "WHERE 1=1 ");

		// =====================================================
		// FILTER: SPACE ID
		// =====================================================

		if (bean != null && bean.getSpaceid() != null && !bean.getSpaceid().trim().isEmpty()) {

			sql.append("AND spaceid = ? ");
		}

		// =====================================================
		// FILTER: TYPE
		// =====================================================

		if (bean != null && bean.getType() != null && !bean.getType().trim().isEmpty()) {

			sql.append("AND type = ? ");
		}

		// =====================================================
		// FILTER: STATUS
		// =====================================================

		if (bean != null && bean.getStatus() != null && !bean.getStatus().trim().isEmpty()) {

			sql.append("AND status = ? ");
		}

		// =====================================================
		// ORDER
		// =====================================================

		sql.append("ORDER BY spaceid ASC");

		try {

			ps = con.prepareStatement(sql.toString());

			int index = 1;

			// =================================================
			// SET SPACE ID
			// =================================================

			if (bean != null && bean.getSpaceid() != null && !bean.getSpaceid().trim().isEmpty()) {

				try {

					ps.setInt(index++, Integer.parseInt(bean.getSpaceid().trim()));

				} catch (NumberFormatException e) {

					log.error("Invalid spaceid supplied: {}", bean.getSpaceid(), e);

					throw new SQLException("Invalid spaceid: " + bean.getSpaceid(), e);
				}
			}
			if (bean != null && bean.getType() != null && !bean.getType().trim().isEmpty()) {

				ps.setString(index++, bean.getType().trim());
			}
			if (bean != null && bean.getStatus() != null && !bean.getStatus().trim().isEmpty()) {

				ps.setString(index++, bean.getStatus().trim());
			}
			rs = ps.executeQuery();

			// =================================================
			// MAP RESULT
			// =================================================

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

			if (beanValue == null) {
				log.warn("DAO received null RoomSettingsBean.");
				return false;
			}

			// IMPORTANT:
			// Use getSpaceid(), not getRomutid()
			spaceid = beanValue.getSpaceid();

			log.debug("DAO starting Space/Area update. spaceid: {}", spaceid);

			String updateScheduleQuery = "UPDATE spacesorareas " + "SET type = ?, description = ?, status = ? "
					+ "WHERE spaceid = ?";

			psInvoice = con.prepareStatement(updateScheduleQuery);

			psInvoice.setString(1, beanValue.getType());
			psInvoice.setString(2, beanValue.getDescription());
			psInvoice.setString(3, beanValue.getStatus());
			psInvoice.setString(4, spaceid);

			log.debug("Executing Space/Area update: spaceid={}, type={}, status={}", spaceid, beanValue.getType(),
					beanValue.getStatus());

			int rowsAffected = psInvoice.executeUpdate();

			log.debug("Space/Area update completed. spaceid={}, rowsAffected={}", spaceid, rowsAffected);

			return rowsAffected > 0;

		} catch (Exception e) {

			log.error("Fatal exception while updating Spaces or Areas. spaceid: {}", spaceid, e);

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
				log.info("DAO: Successfully deleted Spaces or Areas Details. Rows Affected: {}", spaceid, rowsAffected);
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

	public RoomSettingsBean insertFloorMapDetails(Connection con, RoomSettingsBean bb) throws SQLException {
		RoomSettingsBean createdBean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "INSERT INTO floorelement " + "(floid, romid, elementtype, elementname, shapetype, "
				+ "posx, posy, width, height, rotation, points, "
				+ "labelx, labely, fillcolor, strokecolor, zindex, status) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		try {
			log.info("Insert Floor Element : Insert started");
			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setInt(1, Integer.parseInt(bb.getFloid()));
			if (bb.getRomid() == null || bb.getRomid().trim().isEmpty() || "0".equals(bb.getRomid().trim())) {

				ps.setNull(2, java.sql.Types.INTEGER);
			} else {
				ps.setInt(2, Integer.parseInt(bb.getRomid()));
			}
			ps.setString(3, bb.getSpaceorarea());

			ps.setString(4, bb.getElementname());

			ps.setString(5, bb.getShapetype());
			ps.setBigDecimal(6, new java.math.BigDecimal(bb.getPosx()));

			ps.setBigDecimal(7, new java.math.BigDecimal(bb.getPosy()));

			ps.setBigDecimal(8, new java.math.BigDecimal(bb.getWidth()));

			ps.setBigDecimal(9, new java.math.BigDecimal(bb.getHeight()));
			ps.setBigDecimal(10, new java.math.BigDecimal(bb.getRotation()));

			if (bb.getPoints() == null || bb.getPoints().trim().isEmpty()) {

				ps.setNull(11, java.sql.Types.LONGVARCHAR);

			} else {

				ps.setString(11, bb.getPoints());
			}

			ps.setBigDecimal(12, new java.math.BigDecimal(bb.getLabelx()));

			ps.setBigDecimal(13, new java.math.BigDecimal(bb.getLabely()));

			if (bb.getFillcolor() == null || bb.getFillcolor().trim().isEmpty()) {

				ps.setNull(14, java.sql.Types.VARCHAR);

			} else {

				ps.setString(14, bb.getFillcolor());
			}

			if (bb.getStrokecolor() == null || bb.getStrokecolor().trim().isEmpty()) {

				ps.setNull(15, java.sql.Types.VARCHAR);

			} else {

				ps.setString(15, bb.getStrokecolor());
			}

			ps.setInt(16, Integer.parseInt(bb.getZindex()));

			ps.setString(17, bb.getStatus());

			int rows = ps.executeUpdate();
			if (rows > 0) {

				createdBean = bb;

				rs = ps.getGeneratedKeys();

				if (rs.next()) {

					createdBean.setFloorelementid(rs.getString(1));

					log.info("Generated elementid : {}", createdBean.getFloorelementid());
				}
			}

		} catch (SQLException e) {

			log.error("Exception in Floor Element attachment. create()", e);

			throw e;

		} finally {

			close(rs);
			close(ps);

			log.info("Insert Floor Element completed");
		}

		return createdBean;
	}

	public List<RoomSettingsBean> getAllFloorElementsonQuery(Connection con, RoomSettingsBean bean)
			throws SQLException {
		List<RoomSettingsBean> list = new ArrayList<>();
		PreparedStatement ps = null;
		ResultSet rs = null;
		StringBuilder sql = new StringBuilder();
		sql.append("SELECT " + "fe.elementid, " + "fe.acadid, " + "fe.bloid, " + "fe.floid, " + "fe.romid, "
				+ "fe.spaceid, " + "fe.elementname, " + "fe.shapetype, " + "fe.posx, " + "fe.posy, " + "fe.width, "
				+ "fe.height, " + "fe.rotation, " + "fe.points, " + "fe.labelx, " + "fe.labely, " + "fe.fillcolor, "
				+ "fe.strokecolor, " + "fe.zindex, " + "fe.status, "
				+ "ay.academicyear, "+ "b.blockname, " + "b.alias AS blockalias, "
				+ "f.floorname, " + "f.alias AS flooralias,r.roomnumber, " + "r.rpid, "
				+ "s.type AS spacetype, " + "s.description AS spacedescription "
				+ "FROM floorelement fe "
				+ "LEFT JOIN academicyear ay " + "ON fe.acadid = ay.acadid "
				+ "LEFT JOIN block b " + "ON fe.bloid = b.bloid "
				+ "INNER JOIN floor f " + "ON fe.floid = f.floid "
				+ "LEFT JOIN room r " + "ON fe.romid = r.romid "
				+ "LEFT JOIN spacesorareas s " + "ON fe.spaceid = s.spaceid "
				+ "WHERE 1=1 ");
		if (bean != null && bean.getFloorelementid() != null && !bean.getFloorelementid().trim().isEmpty()) {
			sql.append("AND fe.elementid = ? ");
		}
		// =====================================================
		// FILTER: ACADEMIC YEAR
		// =====================================================
		if (bean != null && bean.getAcadid() != null && !bean.getAcadid().trim().isEmpty()) {
			sql.append("AND fe.acadid = ? ");
		}
		// =====================================================
		// FILTER: BLOCK
		// =====================================================
		if (bean != null && bean.getBloid() != null && !bean.getBloid().trim().isEmpty()) {
		sql.append("AND fe.bloid = ? ");
		}
		// =====================================================
		// FILTER: FLOOR
		// =====================================================
		if (bean != null && bean.getFloid() != null && !bean.getFloid().trim().isEmpty()) {
			sql.append("AND fe.floid = ? ");
		}
		// =====================================================
		// FILTER: ROOM
		// =====================================================
		if (bean != null && bean.getRomid() != null && !bean.getRomid().trim().isEmpty()) {
			sql.append("AND fe.romid = ? ");
		}
		// =====================================================
		// FILTER: SPACE / AREA
		// =====================================================
		if (bean != null && bean.getSpaceid() != null && !bean.getSpaceid().trim().isEmpty()) {
			sql.append("AND fe.spaceid = ? ");
		}
		// =====================================================
		// FILTER: ELEMENT NAME
		// =====================================================
		if (bean != null && bean.getElementname() != null && !bean.getElementname().trim().isEmpty()) {
			sql.append("AND fe.elementname LIKE ? ");
		}
		// =====================================================
		// FILTER: SHAPE TYPE
		// =====================================================
		if (bean != null && bean.getShapetype() != null && !bean.getShapetype().trim().isEmpty()) {
			sql.append("AND fe.shapetype = ? ");
		}

		// =====================================================
		// FILTER: STATUS
		// =====================================================

		if (bean != null && bean.getStatus() != null && !bean.getStatus().trim().isEmpty()) {

			sql.append("AND fe.status = ? ");
		}

		// =====================================================
		// ORDER
		// =====================================================

		sql.append("ORDER BY fe.zindex ASC, fe.elementid ASC");

		try {

			log.info("Floor Element Dao : Getting floor element details");

			ps = con.prepareStatement(sql.toString());

			int index = 1;

			// =================================================
			// SET ELEMENT ID
			// =================================================

			if (bean != null && bean.getFloorelementid() != null && !bean.getFloorelementid().trim().isEmpty()) {

				try {

					ps.setInt(index++, Integer.parseInt(bean.getFloorelementid().trim()));

				} catch (NumberFormatException e) {

					log.error("Invalid elementid supplied: {}", bean.getFloorelementid(), e);

					throw new SQLException("Invalid elementid: " + bean.getFloorelementid(), e);
				}
			}

			// =================================================
			// SET ACADEMIC YEAR
			// =================================================

			if (bean != null && bean.getAcadid() != null && !bean.getAcadid().trim().isEmpty()) {

				try {

					ps.setInt(index++, Integer.parseInt(bean.getAcadid().trim()));

				} catch (NumberFormatException e) {

					log.error("Invalid acadid supplied: {}", bean.getAcadid(), e);

					throw new SQLException("Invalid acadid: " + bean.getAcadid(), e);
				}
			}

			// =================================================
			// SET BLOCK
			// =================================================

			if (bean != null && bean.getBloid() != null && !bean.getBloid().trim().isEmpty()) {

				try {

					ps.setInt(index++, Integer.parseInt(bean.getBloid().trim()));

				} catch (NumberFormatException e) {

					log.error("Invalid bloid supplied: {}", bean.getBloid(), e);

					throw new SQLException("Invalid bloid: " + bean.getBloid(), e);
				}
			}

			// =================================================
			// SET FLOOR
			// =================================================

			if (bean != null && bean.getFloid() != null && !bean.getFloid().trim().isEmpty()) {

				try {

					ps.setInt(index++, Integer.parseInt(bean.getFloid().trim()));

				} catch (NumberFormatException e) {

					log.error("Invalid floid supplied: {}", bean.getFloid(), e);

					throw new SQLException("Invalid floid: " + bean.getFloid(), e);
				}
			}

			// =================================================
			// SET ROOM
			// =================================================

			if (bean != null && bean.getRomid() != null && !bean.getRomid().trim().isEmpty()) {

				try {

					ps.setInt(index++, Integer.parseInt(bean.getRomid().trim()));

				} catch (NumberFormatException e) {

					log.error("Invalid romid supplied: {}", bean.getRomid(), e);

					throw new SQLException("Invalid romid: " + bean.getRomid(), e);
				}
			}

			// =================================================
			// SET SPACE ID
			// =================================================

			if (bean != null && bean.getSpaceid() != null && !bean.getSpaceid().trim().isEmpty()) {

				try {

					ps.setInt(index++, Integer.parseInt(bean.getSpaceid().trim()));

				} catch (NumberFormatException e) {

					log.error("Invalid spaceid supplied: {}", bean.getSpaceid(), e);

					throw new SQLException("Invalid spaceid: " + bean.getSpaceid(), e);
				}
			}

			// =================================================
			// SET ELEMENT NAME
			// =================================================

			if (bean != null && bean.getElementname() != null && !bean.getElementname().trim().isEmpty()) {

				ps.setString(index++, "%" + bean.getElementname().trim() + "%");
			}

			// =================================================
			// SET SHAPE TYPE
			// =================================================

			if (bean != null && bean.getShapetype() != null && !bean.getShapetype().trim().isEmpty()) {

				ps.setString(index++, bean.getShapetype().trim());
			}

			// =================================================
			// SET STATUS
			// =================================================

			if (bean != null && bean.getStatus() != null && !bean.getStatus().trim().isEmpty()) {

				ps.setString(index++, bean.getStatus().trim());
			}

			rs = ps.executeQuery();

			// =================================================
			// MAP RESULT
			// =================================================

			while (rs.next()) {

				RoomSettingsBean result = new RoomSettingsBean();

				result.setFloorelementid(rs.getString("elementid"));

				result.setAcadid(rs.getString("acadid"));

				result.setBloid(rs.getString("bloid"));

				result.setFloid(rs.getString("floid"));

				result.setRomid(rs.getString("romid"));

				result.setSpaceid(rs.getString("spaceid"));

				result.setElementname(rs.getString("elementname"));

				result.setShapetype(rs.getString("shapetype"));

				result.setPosx(rs.getString("posx"));

				result.setPosy(rs.getString("posy"));

				result.setWidth(rs.getString("width"));

				result.setHeight(rs.getString("height"));

				result.setRotation(rs.getString("rotation"));

				result.setPoints(rs.getString("points"));

				result.setLabelx(rs.getString("labelx"));

				result.setLabely(rs.getString("labely"));

				result.setFillcolor(rs.getString("fillcolor"));

				result.setStrokecolor(rs.getString("strokecolor"));

				result.setZindex(rs.getString("zindex"));

				result.setStatus(rs.getString("status"));

				result.setAcademicyear(rs.getString("academicyear"));

				result.setBlockname(rs.getString("blockname"));

				result.setBlockalias(rs.getString("blockalias"));

				result.setFloorname(rs.getString("floorname"));

				result.setFlooralias(rs.getString("flooralias"));

				result.setRoomnumber(rs.getString("roomnumber"));

				result.setRpid(rs.getString("rpid"));

				result.setSpacetype(rs.getString("spacetype"));

				result.setSpacedescription(rs.getString("spacedescription"));

				list.add(result);
			}

			log.info("Floor Element Dao : Floor elements retrieved. count={}", list.size());

		} catch (SQLException e) {

			log.error("Error fetching Floor Element details.", e);

			throw e;

		} finally {

			close(rs);
			close(ps);
		}

		return list;
	}

}