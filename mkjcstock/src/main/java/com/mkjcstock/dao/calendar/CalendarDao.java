package com.mkjcstock.dao.calendar;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.calendar.CalendarBean;

import com.mkjcstock.dao.connection.basedao.BaseDAO;
import com.mkjcstock.exception.DatabaseConnectionException;

public class CalendarDao extends BaseDAO {

	private static final Logger log = LogManager.getLogger(CalendarDao.class);

	public List<CalendarBean> getScheduleTypes(Connection con) throws SQLException {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<CalendarBean> list = new ArrayList<>();
		String sql = "SELECT schid, typename, description, status, createdat FROM scheduletype "
				+ "ORDER BY schid DESC";
		try {
			log.info("CalendarDao : Getting schedule types");
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();
			while (rs.next()) {
			CalendarBean bean = new CalendarBean();
				bean.setSchid(rs.getString("schid"));
				bean.setTypename(rs.getString("typename"));
				bean.setDescription(rs.getString("description"));
				bean.setStatus(rs.getString("status"));
				bean.setCreatedat(rs.getString("createdat"));
				list.add(bean);
			}
			log.info("CalendarDao : Schedule types retrieved. count={}", list.size());
		} finally {
			close(rs);
			close(ps);
		}
		return list;
	}
	
	public CalendarBean getScheduleTypeDetls(Connection con, CalendarBean bb) {
	    CalendarBean bean = null;
	    String sql = "select schid from scheduletype where typename = ?";
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, bb.getTypename());
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                bean = new CalendarBean();
	                bean.setSchid(rs.getString("schid"));
	            }
	        }
	    } catch (SQLException e) {
	        log.error("Error checking duplicate Schedule Type: {}", bb.getTypename(), e);
	    }
	    return bean;
	}

	
	public CalendarBean insertScheduleType(Connection con, CalendarBean bb)
			throws SQLException {
		CalendarBean createdBean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "insert into scheduletype(typename,description,status,createdat)"
				+ " values(?,?,?,now())";
		try {
			log.info("Insert Schedule Type : expense Insert started");
			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, bb.getTypename());
			ps.setString(2, bb.getDescription());
			ps.setString(3, bb.getStatus());
			int rows = ps.executeUpdate();
			if (rows > 0) {
				createdBean = bb;
				rs = ps.getGeneratedKeys();
				if (rs.next()) {
					createdBean.setSchid(rs.getString(1));
					log.info("Generated schid : {}", createdBean.getSchid());
				}
			}
		} catch (SQLException e) {
			log.error("Exception in schid attachment. create()", e);
			throw e;
		} finally {
			close(rs);
			close(ps);
			log.info("Insert completed");
		}
		return createdBean;
	}
	
	public CalendarBean insertEvents(Connection con, CalendarBean bb)
			throws SQLException {
		System.out.println("this is dao layer "+bb.getTypename());
		CalendarBean createdBean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "insert into schedule_events(schid,title,place,targetaudi,startdate,enddate,"
				+ "starttime,endtime,description,status,username,createdat)"
				+ " values(?,?,?,?,?,?,?,?,?,?,?,now())";
		try {
			log.info("Insert Event");
			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, bb.getTypename());
			ps.setString(2, bb.getTitle());
			ps.setString(3, bb.getPlace());
			ps.setString(4, bb.getTargetaudi());
			ps.setString(5, bb.getStartdate());
			ps.setString(6, bb.getEnddate());
			ps.setString(7, bb.getStarttime());
			ps.setString(8, bb.getEndtime());
			ps.setString(9, bb.getDescription());
			ps.setString(10, bb.getStatus());
			ps.setString(11, bb.getUsername());
			int rows = ps.executeUpdate();
			if (rows > 0) {
				createdBean = bb;
				rs = ps.getGeneratedKeys();
				if (rs.next()) {
					createdBean.setEventid(rs.getString(1));
					log.info("Generated event id : {}", createdBean.getEventid());
				}
			}
		} catch (SQLException e) {
			log.error("Exception in Event Creation. create()", e);
			throw e;
		} finally {
			close(rs);
			close(ps);
			log.info("Insert completed");
		}
		return createdBean;
	}
	
	public List<CalendarBean> getAlltheScheduleTypeList(Connection con, CalendarBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<CalendarBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
				"select schid, typename, description, status, createdat from scheduletype");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();

		if (bb != null) {
			if (bb.getSchid() != null && !bb.getSchid().isEmpty()) {
				conditions.add("schid = ?");
				parameters.add(bb.getSchid());
			}
			if (bb.getTypename() != null && !bb.getTypename().isEmpty()) {
				conditions.add("typename = ?");
				parameters.add(bb.getTypename());
			}
			if (bb.getDescription() != null && !bb.getDescription().isEmpty()) {
				conditions.add("description= ?");
				parameters.add(bb.getDescription());
			}
			if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
				conditions.add("status = ?");
				parameters.add(bb.getStatus());
			}
		}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions));
		}
		sqlBuilder.append(" GROUP BY typename,status ");
		try {
			ps = con.prepareStatement(sqlBuilder.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				CalendarBean currentBb = new CalendarBean();
				currentBb.setSchid(rs.getString("schid"));
				currentBb.setTypename(rs.getString("typename"));
				currentBb.setDescription(rs.getString("description"));
				currentBb.setStatus(rs.getString("status"));
				currentBb.setCreatedat(rs.getString("createdat"));
				baseClasses.add(currentBb);
			}
		} catch (SQLException e) {
			log.error("Error retrieving Schedule Type: " + e.getMessage());
		} finally {
			close(rs);
			close(ps);
		}
		return baseClasses;
	}

	public boolean updateEventDetails(Connection con, CalendarBean beanValue) {

	    PreparedStatement psInvoice = null;
	  

	    String eventid = null;

	    try {

	        if (beanValue != null) {
	            eventid = beanValue.getEventid();
	        }

	        log.debug(
	            "DAO starting comprehensive isolated update sequence for event_id: {}",
	            eventid
	        );

	        String updateScheduleQuery =
	                "UPDATE schedule_events SET "
	                
	                + "title = ?, "
	                + "place = ?, "
	                + "targetaudi = ?, "
	                + "startdate = ?, "
	                + "enddate = ?, "
	                + "starttime = ?, "
	                + "endtime = ?, "
	                + "description = ?, "
	                + "status = ? "
	                + "WHERE event_id = ?";

	        psInvoice = con.prepareStatement(updateScheduleQuery);
        
	        psInvoice.setString(1, beanValue.getTitle());
	        psInvoice.setString(2, beanValue.getPlace());
	        psInvoice.setString(3, beanValue.getTargetaudi());
	        psInvoice.setString(4, beanValue.getStartdate());
	        psInvoice.setString(5, beanValue.getEnddate());
	        psInvoice.setString(6, beanValue.getStarttime());
	        psInvoice.setString(7, beanValue.getEndtime());
	        psInvoice.setString(8, beanValue.getDescription());
	        psInvoice.setString(9, beanValue.getStatus());
	        psInvoice.setString(10, beanValue.getEventid());

	        int invoiceCount = psInvoice.executeUpdate();
	        return (invoiceCount > 0);
	    } catch (Exception e) {
	        log.error(
	            "Fatal transaction execution exception encountered "
	            + "inside schedule event update loop for event_id: {}",
	            eventid,
	            e
	        );
	        return false;
	    } finally {
	        close(psInvoice);
	        
	    }
	}

	
	public boolean deleteScheduleTypeValue(Connection con, CalendarBean sb) {
		boolean deletionSuccessful = false;
		String schid = sb.getSchid();
		if (schid == null || schid.trim().isEmpty()) {
			log.warn("DAO: Attempt to delete Schedule Type Details with null or empty ID. Returning false.");
			return false;
		}
		try (PreparedStatement ps = con.prepareStatement("delete from scheduletype WHERE schid = ?")) {
			long parsedId = Long.parseLong(schid.trim());
			ps.setLong(1, parsedId);
			log.debug("DAO: Executing delete for Schedule Type Details. ID: {}", schid);
			int rowsAffected = ps.executeUpdate();
			if (rowsAffected > 0) {
				deletionSuccessful = true;
				log.info("DAO: Successfully deleted Schedule Type Details. Rows Affected: {}",
						schid, rowsAffected);
			} else {
				log.warn("DAO: No Schedule Type Details found for deletion. ID: {}", schid);
			}
		} catch (NumberFormatException e) {
			log.error("DAO: Invalid Schedule Type Details ID format. ID: {}", schid, e);
		} catch (SQLException e) {
			log.error("DAO: Database error while deleting Schedule Type Details. ID: {}", schid, e);
			throw new DatabaseConnectionException(
					"Database error occurred while deleting Schedule Type Details for ID: " + schid, e);
		} catch (Exception e) {
			log.error("DAO: Unexpected error while deleting Schedule Type Details. ID: {}", schid, e);
		}
		return deletionSuccessful;
	}
	
	/*
	 * ============================================================ 2. GET COMBINED
	 * SCHEDULE EVENT DETAILS
	 *
	 * schedule_events + scheduletype
	 * ============================================================
	 */
	/*
	 * public List<CalendarBean> getScheduleEventDetails(Connection con,
	 * CalendarBean bean) throws SQLException {
	 * 
	 * PreparedStatement ps = null; ResultSet rs = null;
	 * 
	 * List<CalendarBean> list = new ArrayList<>();
	 * 
	 * StringBuilder sql = new StringBuilder();
	 * 
	 * sql.append("SELECT " + "se.event_id, " + "se.schid, " + "st.typename, " +
	 * "se.title, " + "se.targetaudi, " + "se.startdate, " + "se.enddate, " +
	 * "se.starttime, " + "se.endtime, " + "se.description, " + "se.status, " +
	 * "se.createdat " + "FROM schedule_events se " + "LEFT JOIN scheduletype st " +
	 * "ON st.schid = se.schid ");
	 * 
	 * List<String> conditions = new ArrayList<>(); List<Object> parameters = new
	 * ArrayList<>();
	 * 
	 * if (bean != null) {
	 * 
	 * if (bean.getEventid() != null && !bean.getEventid().trim().isEmpty()) {
	 * 
	 * conditions.add("se.event_id = ?"); parameters.add(bean.getEventid()); }
	 * 
	 * if (bean.getSchid() != null && !bean.getSchid().trim().isEmpty()) {
	 * 
	 * conditions.add("se.schid = ?"); parameters.add(bean.getSchid()); }
	 * 
	 * if (bean.getStatus() != null && !bean.getStatus().trim().isEmpty()) {
	 * 
	 * conditions.add("se.status = ?"); parameters.add(bean.getStatus()); }
	 * 
	 * if (bean.getTargetaudi() != null && !bean.getTargetaudi().trim().isEmpty()) {
	 * 
	 * conditions.add("se.targetaudi = ?"); parameters.add(bean.getTargetaudi()); }
	 * }
	 * 
	 * if (!conditions.isEmpty()) {
	 * 
	 * sql.append(" WHERE "); sql.append(String.join(" AND ", conditions)); }
	 * 
	 * sql.append(" ORDER BY se.startdate ASC, se.starttime ASC");
	 * 
	 * try {
	 * 
	 * log.info("CalendarDao : Getting combined schedule details");
	 * 
	 * ps = con.prepareStatement(sql.toString());
	 * 
	 * for (int i = 0; i < parameters.size(); i++) {
	 * 
	 * ps.setObject(i + 1, parameters.get(i)); }
	 * 
	 * rs = ps.executeQuery();
	 * 
	 * while (rs.next()) {
	 * 
	 * CalendarBean result = new CalendarBean();
	 * 
	 * result.setEventid(rs.getString("event_id"));
	 * 
	 * result.setSchid(rs.getString("schid"));
	 * 
	 * result.setTypename(rs.getString("typename"));
	 * 
	 * result.setTitle(rs.getString("title"));
	 * 
	 * result.setTargetaudi(rs.getString("targetaudi"));
	 * 
	 * result.setStartdate(rs.getString("startdate"));
	 * 
	 * result.setEnddate(rs.getString("enddate"));
	 * 
	 * result.setStarttime(rs.getString("starttime"));
	 * 
	 * result.setEndtime(rs.getString("endtime"));
	 * 
	 * result.setDescription(rs.getString("description"));
	 * 
	 * result.setStatus(rs.getString("status"));
	 * 
	 * result.setCreatedat(rs.getString("createdat"));
	 * 
	 * list.add(result); }
	 * 
	 * log.info("CalendarDao : Combined schedule details retrieved. count={}",
	 * list.size());
	 * 
	 * } finally {
	 * 
	 * close(rs); close(ps); }
	 * 
	 * return list; }
	 */

	/*
	 * ============================================================ 3. GET SINGLE
	 * EVENT ============================================================
	 */
	/*
	 * public CalendarBean getScheduleEventById(Connection con, String eventId)
	 * throws SQLException {
	 * 
	 * PreparedStatement ps = null; ResultSet rs = null;
	 * 
	 * CalendarBean bean = null;
	 * 
	 * String sql = "SELECT " + "se.event_id, " + "se.schid, " + "st.typename, " +
	 * "se.title, " + "se.targetaudi, " + "se.startdate, " + "se.enddate, " +
	 * "se.starttime, " + "se.endtime, " + "se.description, " + "se.status, " +
	 * "se.createdat " + "FROM schedule_events se " + "LEFT JOIN scheduletype st " +
	 * "ON st.schid = se.schid " + "WHERE se.event_id = ?";
	 * 
	 * try {
	 * 
	 * ps = con.prepareStatement(sql);
	 * 
	 * ps.setString(1, eventId);
	 * 
	 * rs = ps.executeQuery();
	 * 
	 * if (rs.next()) {
	 * 
	 * bean = new CalendarBean();
	 * 
	 * bean.setEventid(rs.getString("event_id"));
	 * 
	 * bean.setSchid(rs.getString("schid"));
	 * 
	 * bean.setTypename(rs.getString("typename"));
	 * 
	 * bean.setTitle(rs.getString("title"));
	 * 
	 * bean.setTargetaudi(rs.getString("targetaudi"));
	 * 
	 * bean.setStartdate(rs.getString("startdate"));
	 * 
	 * bean.setEnddate(rs.getString("enddate"));
	 * 
	 * bean.setStarttime(rs.getString("starttime"));
	 * 
	 * bean.setEndtime(rs.getString("endtime"));
	 * 
	 * bean.setDescription(rs.getString("description"));
	 * 
	 * bean.setStatus(rs.getString("status"));
	 * 
	 * bean.setCreatedat(rs.getString("createdat")); }
	 * 
	 * } finally {
	 * 
	 * close(rs); close(ps); }
	 * 
	 * return bean; }
	 */

	/*
	 * ============================================================ 4. INSERT
	 * SCHEDULE TYPE ============================================================
	 */
	public CalendarBean insertScheduleType1(Connection con, CalendarBean bean) throws SQLException {

		PreparedStatement ps = null;
		ResultSet rs = null;

		String sql = "INSERT INTO scheduletype " + "(typename, description, status, createdat) "
				+ "VALUES (?, ?, ?, NOW())";

		try {

			log.info("CalendarDao : Schedule type insert started. typename={}", bean.getTypename());

			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

			ps.setString(1, bean.getTypename());

			ps.setString(2, bean.getDescription());

			ps.setString(3, bean.getStatus());

			int rows = ps.executeUpdate();

			if (rows > 0) {

			    rs = ps.getGeneratedKeys();

			    if (rs.next()) {

			        bean.setSchid(rs.getString(1));

			        log.info(
			            "Schedule type inserted successfully. schid={}",
			            bean.getSchid()
			        );

			        return bean;
			    }

			    throw new SQLException(
			        "Schedule type inserted, but generated ID was not returned."
			    );
			}

			return null;


		} finally {

			close(rs);
			close(ps);
		}
	}

	/*
	 * ============================================================ 5. INSERT
	 * SCHEDULE EVENT ============================================================
	 */
	public CalendarBean insertScheduleEvent(Connection con, CalendarBean bean) throws SQLException {

		PreparedStatement ps = null;
		ResultSet rs = null;

		String sql = "INSERT INTO schedule_events " + "(schid, title, targetaudi, startdate, enddate, "
				+ "starttime, endtime, description, status, createdat) " + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";

		try {

			log.info("CalendarDao : Schedule event insert started. title={}", bean.getTitle());

			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

			ps.setString(1, bean.getSchid());

			ps.setString(2, bean.getTitle());

			ps.setString(3, bean.getTargetaudi());

			ps.setString(4, bean.getStartdate());

			ps.setString(5, bean.getEnddate());

			ps.setString(6, bean.getStarttime());

			ps.setString(7, bean.getEndtime());

			ps.setString(8, bean.getDescription());

			ps.setString(9, bean.getStatus());

			int rows = ps.executeUpdate();

			if (rows > 0) {

				rs = ps.getGeneratedKeys();

				if (rs.next()) {

					bean.setEventid(rs.getString(1));

					log.info("Schedule event inserted successfully. eventId={}", bean.getEventid());
				}

				return bean;
			}

			return null;

		} finally {

			close(rs);
			close(ps);
		}
	}

	/*
	 * ============================================================ 6. UPDATE
	 * SCHEDULE TYPE ============================================================
	 */
	public boolean updateScheduleType(Connection con, CalendarBean bean) throws SQLException {

		PreparedStatement ps = null;

		String sql = "UPDATE scheduletype " + "SET typename = ?, " + "description = ?, " + "status = ? "
				+ "WHERE schid = ?";

		try {

			log.info("CalendarDao : Schedule type update started. schid={}", bean.getSchid());

			ps = con.prepareStatement(sql);

			ps.setString(1, bean.getTypename());

			ps.setString(2, bean.getDescription());

			ps.setString(3, bean.getStatus());

			ps.setString(4, bean.getSchid());

			int rows = ps.executeUpdate();

			log.info("Schedule type update completed. schid={}, rows={}", bean.getSchid(), rows);

			return rows > 0;

		} finally {

			close(ps);
		}
	}

	/*
	 * ============================================================ 7. UPDATE
	 * SCHEDULE EVENT ============================================================
	 */
	public boolean updateScheduleEvent(Connection con, CalendarBean bean) throws SQLException {

		PreparedStatement ps = null;

		String sql = "UPDATE schedule_events " + "SET schid = ?, " + "title = ?, " + "targetaudi = ?, "
				+ "startdate = ?, " + "enddate = ?, " + "starttime = ?, " + "endtime = ?, " + "description = ?, "
				+ "status = ? " + "WHERE event_id = ?";

		try {

			log.info("CalendarDao : Schedule event update started. eventId={}", bean.getEventid());

			ps = con.prepareStatement(sql);

			ps.setString(1, bean.getSchid());

			ps.setString(2, bean.getTitle());

			ps.setString(3, bean.getTargetaudi());

			ps.setString(4, bean.getStartdate());

			ps.setString(5, bean.getEnddate());

			ps.setString(6, bean.getStarttime());

			ps.setString(7, bean.getEndtime());

			ps.setString(8, bean.getDescription());

			ps.setString(9, bean.getStatus());

			ps.setString(10, bean.getEventid());

			int rows = ps.executeUpdate();

			log.info("Schedule event update completed. eventId={}, rows={}", bean.getEventid(), rows);

			return rows > 0;

		} finally {

			close(ps);
		}
	}

	/*
	 * ============================================================ 8. DELETE
	 * SCHEDULE EVENT ============================================================
	 */
	public boolean deleteScheduleEvent(Connection con, String eventId) throws SQLException {

		PreparedStatement ps = null;

		String sql = "DELETE FROM schedule_events " + "WHERE event_id = ?";

		try {

			log.info("CalendarDao : Schedule event delete started. eventId={}", eventId);

			ps = con.prepareStatement(sql);

			ps.setString(1, eventId);

			int rows = ps.executeUpdate();

			log.info("Schedule event delete completed. eventId={}, rows={}", eventId, rows);

			return rows > 0;

		} finally {

			close(ps);
		}
	}

	/*
	 * ============================================================ 9. DELETE
	 * SCHEDULE TYPE
	 *
	 * Because schedule_events has:
	 *
	 * FOREIGN KEY (schid) REFERENCES scheduletype(schid) ON DELETE CASCADE
	 *
	 * deleting the type will automatically delete its events.
	 * ============================================================
	 */
	public boolean deleteScheduleType(Connection con, String schid) throws SQLException {

		PreparedStatement ps = null;

		String sql = "DELETE FROM scheduletype " + "WHERE schid = ?";

		try {

			log.info("CalendarDao : Schedule type delete started. schid={}", schid);

			ps = con.prepareStatement(sql);

			ps.setString(1, schid);

			int rows = ps.executeUpdate();

			log.info("Schedule type delete completed. schid={}, rows={}", schid, rows);

			return rows > 0;

		} finally {

			close(ps);
		}
	}

	/*
	 * ============================================================ 10. CHECK
	 * SCHEDULE TYPE ============================================================
	 */
	public boolean checkScheduleType(
	        Connection con,
	        CalendarBean bean) throws SQLException {

	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    String sql =
	            "SELECT schid "
	            + "FROM scheduletype "
	            + "WHERE typename = ? "
	            + "LIMIT 1";

	    try {

	        ps = con.prepareStatement(sql);

	        ps.setString(
	                1,
	                bean.getTypename());

	        rs = ps.executeQuery();

	        return rs.next();

	    } finally {

	        close(rs);
	        close(ps);
	    }
	}



	/*
	 * ============================================================ 12. CHECK
	 * SCHEDULE EVENT FOR UPDATE
	 *
	 * Same validation as above but excludes current event.
	 * ============================================================
	 */
	
	public boolean checkScheduleEvent(
	        Connection con,
	        CalendarBean bean) throws SQLException {
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    String sql =
	            "SELECT event_id "
	            + "FROM schedule_events "
	            + "WHERE schid = ? "
	            + "AND title = ? "
	            + "AND startdate = ? "
	            + "LIMIT 1";
	    try {
	        ps = con.prepareStatement(sql);
	        ps.setInt(
	                1,
	                Integer.parseInt(bean.getSchid()));
	        ps.setString(
	                2,
	                bean.getTitle());
	        ps.setDate(
	                3,
	                java.sql.Date.valueOf(
	                        bean.getStartdate()));
	        rs = ps.executeQuery();
	        return rs.next();
	    } finally {
	        close(rs);
	        close(ps);
	    }
	}
	 
	public List<CalendarBean> getActiveScheduleEvents(Connection con,CalendarBean beanvalue) throws SQLException {

		PreparedStatement ps = null;
		ResultSet rs = null;
		String username=beanvalue.getUsername();

		List<CalendarBean> list = new ArrayList<>();
		String sql = "SELECT se.event_id,se.schid,st.typename,se.title,se.targetaudi,se.place,se.username, "
				+ "se.startdate,se.enddate,se.starttime,se.endtime,se.description, "
				+ "se.status,se.createdat FROM schedule_events se LEFT JOIN scheduletype st "
				+ "ON st.schid = se.schid WHERE se.status = ? and se.username=? ORDER BY se.startdate DESC, se.starttime ASC";
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, "active");
			ps.setString(2, username);
			rs = ps.executeQuery();
			while (rs.next()) {

				CalendarBean bean = new CalendarBean();

				bean.setEventid(rs.getString("event_id"));

				bean.setSchid(rs.getString("schid"));

				bean.setTypename(rs.getString("typename"));

				bean.setTitle(rs.getString("title"));

				bean.setTargetaudi(rs.getString("targetaudi"));

				bean.setStartdate(rs.getString("startdate"));

				bean.setEnddate(rs.getString("enddate"));

				bean.setStarttime(rs.getString("starttime"));

				bean.setEndtime(rs.getString("endtime"));

				bean.setDescription(rs.getString("description"));

				bean.setStatus(rs.getString("status"));

				bean.setCreatedat(rs.getString("createdat"));
				bean.setPlace(rs.getString("se.place"));
				bean.setUsername(rs.getString("se.username"));

				list.add(bean);
			}

		} finally {

			close(rs);
			close(ps);
		}

		return list;
	}

	/*
	 * ============================================================ 14. GET EVENTS
	 * BY DATE RANGE
	 *
	 * Useful when FullCalendar requests only the visible range.
	 * ============================================================
	 */
	public List<CalendarBean> getScheduleEventsByDateRange(Connection con, String startDate, String endDate)
			throws SQLException {

		PreparedStatement ps = null;
		ResultSet rs = null;

		List<CalendarBean> list = new ArrayList<>();

		String sql = "SELECT " + "se.event_id, " + "se.schid, " + "st.typename, " + "se.title, " + "se.targetaudi, "
				+ "se.startdate, " + "se.enddate, " + "se.starttime, " + "se.endtime, " + "se.description, "
				+ "se.status, " + "se.createdat " + "FROM schedule_events se " + "LEFT JOIN scheduletype st "
				+ "ON st.schid = se.schid " + "WHERE se.status = ? " + "AND se.startdate <= ? " + "AND se.enddate >= ? "
				+ "ORDER BY se.startdate ASC, se.starttime ASC";

		try {

			ps = con.prepareStatement(sql);

			ps.setString(1, "ACTIVE");
			ps.setString(2, endDate);
			ps.setString(3, startDate);

			rs = ps.executeQuery();

			while (rs.next()) {

				CalendarBean bean = new CalendarBean();

				bean.setEventid(rs.getString("event_id"));

				bean.setSchid(rs.getString("schid"));

				bean.setTypename(rs.getString("typename"));

				bean.setTitle(rs.getString("title"));

				bean.setTargetaudi(rs.getString("targetaudi"));

				bean.setStartdate(rs.getString("startdate"));

				bean.setEnddate(rs.getString("enddate"));

				bean.setStarttime(rs.getString("starttime"));

				bean.setEndtime(rs.getString("endtime"));

				bean.setDescription(rs.getString("description"));

				bean.setStatus(rs.getString("status"));

				bean.setCreatedat(rs.getString("createdat"));

				list.add(bean);
			}

		} finally {

			close(rs);
			close(ps);
		}

		return list;
	}

	public List<CalendarBean> getAllEventsDetailsBasedonQuery(Connection con, CalendarBean bean) throws SQLException {
		List<CalendarBean> list = new ArrayList<>();
		PreparedStatement ps = null;
		ResultSet rs = null;
		StringBuilder sql = new StringBuilder();
		sql.append("SELECT ");
		/*
		 * * -------------------------------------------------------- * schedule_events
		 * columns * --------------------------------------------------------
		 */ sql.append("se.event_id, ");
		sql.append("se.schid, ");
		sql.append("se.title,se.place,se.username, ");
		sql.append("se.targetaudi, ");
		sql.append("se.startdate, ");
		sql.append("se.enddate, ");
		sql.append("se.starttime, ");
		sql.append("se.endtime, ");
		sql.append("se.description AS eventdescription, ");
		sql.append("se.status AS eventstatus, ");
		sql.append("se.createdat AS eventcreatedat, ");
		/*
		 * * -------------------------------------------------------- * scheduletype
		 * columns * --------------------------------------------------------
		 */ sql.append("st.schid AS typeschid, ");
		sql.append("st.typename, ");
		sql.append("st.description AS typedescription, ");
		sql.append("st.status AS typestatus, ");
		sql.append("st.createdat AS typecreatedat ");
		/*
		 * * -------------------------------------------------------- * TABLE JOIN *
		 * --------------------------------------------------------
		 */ sql.append("FROM schedule_events se ");
		sql.append("LEFT JOIN scheduletype st " + "ON se.schid = st.schid ");
		/*
		 * * -------------------------------------------------------- * WHERE *
		 * --------------------------------------------------------
		 */ sql.append("WHERE 1 = 1 ");
		/*
		 * * -------------------------------------------------------- * DYNAMIC FILTERS
		 * * --------------------------------------------------------
		 */ if (bean != null && bean.getEventid() != null && !bean.getEventid().trim().isEmpty()) {
			sql.append("AND se.event_id = ? ");
		}
		if (bean != null && bean.getSchid() != null && !bean.getSchid().trim().isEmpty()) {
			sql.append("AND se.schid = ? ");
		}
		if (bean != null && bean.getStatus() != null && !bean.getStatus().trim().isEmpty()) {
			sql.append("AND se.status = ? ");
		}
		if (bean != null && bean.getTargetaudi() != null && !bean.getTargetaudi().trim().isEmpty()) {
			sql.append("AND se.targetaudi = ? ");
		}
		/*
		 * * -------------------------------------------------------- * ORDER *
		 * --------------------------------------------------------
		 */ sql.append("ORDER BY se.startdate ASC, " + "se.starttime ASC, " + "se.event_id ASC");
		try {
			ps = con.prepareStatement(sql.toString());
			int index = 1;
			/*
			 * * ---------------------------------------------------- * SET PARAMETERS *
			 * ----------------------------------------------------
			 */ if (bean != null && bean.getEventid() != null && !bean.getEventid().trim().isEmpty()) {
				ps.setInt(index++, Integer.parseInt(bean.getEventid()));
			}
			if (bean != null && bean.getSchid() != null && !bean.getSchid().trim().isEmpty()) {
				ps.setInt(index++, Integer.parseInt(bean.getSchid()));
			}
			if (bean != null && bean.getStatus() != null && !bean.getStatus().trim().isEmpty()) {
				ps.setString(index++, bean.getStatus());
			}
			if (bean != null && bean.getTargetaudi() != null && !bean.getTargetaudi().trim().isEmpty()) {
				ps.setString(index++, bean.getTargetaudi());
			}
			/*
			 * * ---------------------------------------------------- * EXECUTE *
			 * ----------------------------------------------------
			 */ rs = ps.executeQuery();
			/*
			 * * ---------------------------------------------------- * RESULT MAPPING *
			 * ----------------------------------------------------
			 */ while (rs.next()) {
				CalendarBean result = new CalendarBean();
				/* * schedule_events */ result.setEventid(rs.getString("event_id"));
				result.setSchid(rs.getString("schid"));
				result.setTitle(rs.getString("title"));
				result.setTargetaudi(rs.getString("targetaudi"));
				result.setStartdate(rs.getString("startdate"));
				result.setEnddate(rs.getString("enddate"));
				result.setStarttime(rs.getString("starttime"));
				result.setEndtime(rs.getString("endtime"));
				result.setDescription(rs.getString("eventdescription"));
				result.setStatus(rs.getString("eventstatus"));
				result.setCreatedat(rs.getString("eventcreatedat"));
				/* * scheduletype */ result.setTypename(rs.getString("typename"));
				result.setTypedescription(rs.getString("typedescription"));
				result.setTypestatus(rs.getString("typestatus"));
				result.setTypecreatedat(rs.getString("typecreatedat"));
				result.setPlace(rs.getString("se.place"));
				result.setUsername(rs.getString("se.username"));
				/* * Add to list */ list.add(result);
			}
			log.info("Calendar details fetched successfully. " + "Record count: {}", list.size());
		} catch (SQLException e) {
			log.error("Error fetching combined calendar details.", e);
			throw e;
		} finally {
			close(rs);
			close(ps);
		}
		return list;
	}

	/**
	 * * ============================================================ * GET SINGLE
	 * EVENT BY EVENT ID *
	 * ============================================================
	 */
	public CalendarBean getScheduleEventById(Connection con, String eventId) throws SQLException {
		CalendarBean bean = new CalendarBean();
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "SELECT " + "se.event_id, " + "se.schid, " + "se.title, " + "se.targetaudi, " + "se.startdate, "
				+ "se.enddate, " + "se.starttime, " + "se.endtime, " + "se.description AS eventdescription, "
				+ "se.status AS eventstatus, " + "se.createdat AS eventcreatedat, " + "st.schid AS typeschid, "
				+ "st.typename, " + "st.description AS typedescription, " + "st.status AS typestatus, "
				+ "st.createdat AS typecreatedat " + "FROM schedule_events se " + "LEFT JOIN scheduletype st "
				+ "ON se.schid = st.schid " + "WHERE se.event_id = ?";
		try {
			ps = con.prepareStatement(sql);
			ps.setInt(1, Integer.parseInt(eventId));
			rs = ps.executeQuery();
			if (rs.next()) {
				bean.setEventid(rs.getString("event_id"));
				bean.setSchid(rs.getString("schid"));
				bean.setTitle(rs.getString("title"));
				bean.setTargetaudi(rs.getString("targetaudi"));
				bean.setStartdate(rs.getString("startdate"));
				bean.setEnddate(rs.getString("enddate"));
				bean.setStarttime(rs.getString("starttime"));
				bean.setEndtime(rs.getString("endtime"));
				bean.setDescription(rs.getString("eventdescription"));
				bean.setStatus(rs.getString("eventstatus"));
				bean.setCreatedat(rs.getString("eventcreatedat"));
				bean.setTypename(rs.getString("typename"));
				bean.setTypedescription(rs.getString("typedescription"));
				bean.setTypestatus(rs.getString("typestatus"));
				bean.setTypecreatedat(rs.getString("typecreatedat"));
				return bean;
			}
		} finally {
			close(rs);
			close(ps);
		}
		return null;
	}
	public boolean deleteCalendarEventsValue(Connection con, CalendarBean sb) {
		boolean deletionSuccessful = false;
		String eventid = sb.getEventid();
		if (eventid == null || eventid.trim().isEmpty()) {
			log.warn("DAO: Attempt to delete Events Details with null or empty ID. Returning false.");
			return false;
		}
		try (PreparedStatement ps = con.prepareStatement("delete from schedule_events WHERE event_id = ?")) {
			long parsedId = Long.parseLong(eventid.trim());
			ps.setLong(1, parsedId);
			log.debug("DAO: Executing delete for Events Details. ID: {}", eventid);
			int rowsAffected = ps.executeUpdate();
			if (rowsAffected > 0) {
				deletionSuccessful = true;
				log.info("DAO: Successfully deleted Events Details. Rows Affected: {}",
						eventid, rowsAffected);
			} else {
				log.warn("DAO: No Events Details found for deletion. ID: {}", eventid);
			}
		} catch (NumberFormatException e) {
			log.error("DAO: Invalid Events Details ID format. ID: {}", eventid, e);
		} catch (SQLException e) {
			log.error("DAO: Database error while deleting Events Details. ID: {}", eventid, e);
			throw new DatabaseConnectionException(
					"Database error occurred while deleting Events Details for ID: " + eventid, e);
		} catch (Exception e) {
			log.error("DAO: Unexpected error while deleting Events Details. ID: {}", eventid, e);
		}
		return deletionSuccessful;
	}
}