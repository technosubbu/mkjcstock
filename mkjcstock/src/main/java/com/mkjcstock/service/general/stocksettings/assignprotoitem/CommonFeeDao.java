package com.samridhi.dao.general.fees.commonfee;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.samridhi.bean.general.fees.commonfee.CommonFeeBean;

import com.samridhi.dao.connection.DbCon;
import com.samridhi.exception.DaoException;
import com.samridhi.general.common.AmountUtility;

public class CommonFeeDao {

	final static Logger log = Logger.getLogger(CommonFeeDao.class);

	// create=======================================

	public CommonFeeBean create(CommonFeeBean bb) {
		Connection c = null;
		PreparedStatement ps = null;
		CommonFeeBean createdBean = new CommonFeeBean(); // Name it createdBean for clarity

		try {
			c = new DbCon().getconnection(); // Get connection

			String sql = "insert into commonfee(commonfee,description,status) values(?,?,?)";
			ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); // This is key for retrieving auto-generated
																			// IDs
			ps.setString(1, bb.getCommonfee());
			ps.setString(2, bb.getDescription());
			ps.setString(3, bb.getStatus());
			int affectedRows = ps.executeUpdate();

			if (affectedRows == 0) {
				// throw new SQLException("Creating baseclass failed, no rows affected.");
				log.error("Creating Common Fee failed, no rows affected ");
			}

			// Retrieve the auto-generated 'claid'
			try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
				if (generatedKeys.next()) {
					createdBean.setAdfid(String.valueOf(generatedKeys.getInt(1))); // Assuming claid is an int and the
																					// first generated key
				} else {
					// throw new SQLException("Creating baseclass failed, no ID obtained.");
					log.error("Creating Common Fee failed, no ID obtained.");
				}
			}

			createdBean.setCommonfee(bb.getCommonfee()); // Set the name from the input bean

		} catch (SQLException e) {

			// System.err.println("Database error during baseclass creation: " +
			// e.getMessage()); // Use System.err for errors
			log.error("SQL Exception is " + e);

		} finally {

			try {
				if (ps != null) {
					ps.close();
				}
			} catch (SQLException e) {
				log.error("Error closing PreparedStatement: " + e.getMessage());
			}
			if (c != null) {

				new DbCon().closeConnection(c);
			}
		}
		return createdBean;
	}

	public List<CommonFeeBean> getAllCommonFeelist(CommonFeeBean bb) {
		List<CommonFeeBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("select adfid,commonfee,description,status from commonfee");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();

		if (bb != null) {
			if (bb.getAdfid() != null && !bb.getAdfid().isEmpty()) {
				conditions.add("adfid = ?");
				parameters.add(bb.getAdfid());
			}
			if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
				conditions.add("status = ?"); // Using LIKE for partial matches
				parameters.add(bb.getStatus()); // Wildcards for LIKE
			}
			if (bb.getCommonfee() != null && !bb.getCommonfee().isEmpty()) {
				conditions.add("commonfee = ?"); // Using LIKE for partial matches
				parameters.add(bb.getCommonfee()); // Wildcards for LIKE
			}

		}

		if (!conditions.isEmpty()) {
			sqlBuilder.append(" where ").append(String.join(" and ", conditions));
		}

		try (Connection cn = new DbCon().getconnection();
				PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {

			// Set parameters based on the collected list
			for (int i = 0; i < parameters.size(); i++) {
				s.setObject(i + 1, parameters.get(i));
			}
			try (ResultSet rs = s.executeQuery()) {
				while (rs.next()) {
					CommonFeeBean currentBb = new CommonFeeBean();
					currentBb.setAdfid(rs.getString("adfid"));
					currentBb.setCommonfee(rs.getString("commonfee"));
					currentBb.setDescription(rs.getString("description"));
					currentBb.setStatus(rs.getString("status"));
					baseClasses.add(currentBb);
				}
			}
		} catch (SQLException e) {
			log.error("Error retrieving common fee with filter: " + e.getMessage());
		}
		return baseClasses;
	}

	public boolean updateCommonFee(CommonFeeBean cb) {

		Connection c = null;
		PreparedStatement ps = null;
		boolean updateSuccessfulm = false;
		String adfid = cb.getAdfid();
		String cateogry = cb.getCommonfee();
		CommonFeeBean sbean = null;
		try {
			sbean = new CommonFeeBean();
			c = new DbCon().getconnection();
			ps = c.prepareStatement("update commonfee set commonfee=?,description=?,status=? where adfid=?");
			c.setAutoCommit(false);
			ps.setString(1, cb.getCommonfee());
			ps.setString(2, cb.getDescription());
			ps.setString(3, cb.getStatus());
			ps.setString(4, adfid);
			int rowsAffected = ps.executeUpdate();
			if (rowsAffected > 0) {
				updateSuccessfulm = true;

				c.commit();
				sbean.setCommonfee(cb.getCommonfee());
			} else {
				c.rollback();
				updateSuccessfulm = false;
			}
		} catch (SQLException e) {
			log.error("SQL Error during common fee details update for id: " + cateogry, e);
			try {
				if (c != null && !c.isClosed()) {
					log.info("Attempting rollback for common fee details: " + cateogry);
					c.rollback();
				}
			} catch (SQLException rollbackEx) {
				log.error("Error during rollback for common fee details id: " + cateogry, rollbackEx);
			}
			// Wrap the SQLException in a custom DAO exception and re-throw it
			throw new DaoException("Database error occurred while updating common fee details for ID: " + cateogry, e);

		} finally {
			new DbCon().closeConnection(c);

		}
		return updateSuccessfulm;
	}

	public boolean deleteCommonFee(CommonFeeBean sb) {
		boolean deletionSuccessful = false; // Initialize status to false
		Connection connection = new DbCon().getconnection();
		String adfid = sb.getAdfid();
		int rowsAffected = 0;

		// Basic validation for the ID
		if (adfid == null || adfid.trim().isEmpty()) {
			log.warn("DAO: Attempt to delete common fee with null or empty ID. Returning false.");
			// No exception thrown, just log and return false
			return false;
		}

		// Use try-with-resources for automatic closing of Connection and
		// PreparedStatement
		try (PreparedStatement ps = connection.prepareStatement("delete from commonfee where adfid = ?")) {

			connection.setAutoCommit(false); // Start transaction

			ps.setString(1, adfid);
			rowsAffected = ps.executeUpdate(); // Execute delete

			if (rowsAffected > 0) {
				connection.commit(); // Commit transaction if successful
				log.info("DAO: Successfully deleted common fee with ID: " + adfid);
				deletionSuccessful = true; // Set flag to true on success
			} else {
				connection.rollback(); // Rollback if no rows were affected (ID not found)
				log.warn("DAO: No common fee found with ID: " + adfid
						+ " for deletion. Rolling back and returning false.");
				// deletionSuccessful remains false
			}

		} catch (SQLException e) {
			// Log the SQL exception details
			log.error("DAO: Database error during deletion of common fee with ID: " + adfid + ". Error: "
					+ e.getMessage(), e);
			try {
				// Attempt rollback on error
				if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
					connection.rollback();
				}
			} catch (SQLException rollbackEx) {
				log.error("DAO: Error during rollback after failed deletion of common fee with ID: " + adfid
						+ ". Error: " + rollbackEx.getMessage(), rollbackEx);
			}
			// deletionSuccessful remains false
		} catch (Exception e) {
			// Catch any other unexpected exceptions
			log.error("DAO: An unexpected error occurred while deleting common fee with ID: " + adfid + ". Error: "
					+ e.getMessage(), e);
			// deletionSuccessful remains false
		}

		return deletionSuccessful; // Return the final status
	}

	public void insertFeeCategoryAccountType(int feecatid, String adfid) throws SQLException {
		String status = "active";
		Connection con = null;
		PreparedStatement ps = null;

		try {
			con = new DbCon().getconnection();

			String sql = "INSERT INTO acctypefeecatesetup " + "(feecatid,adfid,status) " + "VALUES (?, ?, ?)";

			ps = con.prepareStatement(sql);

			ps.setString(1, String.valueOf(feecatid));
			ps.setString(2, adfid);
			ps.setString(3, status);

			ps.executeUpdate();

		} finally {

			try {
				if (ps != null)
					ps.close();
			} catch (SQLException e) {
				log.error("Error closing PreparedStatement", e);
			}

			if (con != null) {
				new DbCon().closeConnection(con);
			}
		}
	}

	public String getClaidBySetclaid(String setclaid) throws SQLException {

		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			con = new DbCon().getconnection();

			String sql = "SELECT claid FROM classacademic WHERE setclaid = ?";

			ps = con.prepareStatement(sql);
			ps.setString(1, setclaid);

			rs = ps.executeQuery();

			if (rs.next()) {
				return rs.getString("claid");
			}

			return null; // not found

		} finally {

			try {
				if (rs != null)
					rs.close();
			} catch (SQLException e) {
				log.error("Error closing ResultSet", e);
			}

			try {
				if (ps != null)
					ps.close();
			} catch (SQLException e) {
				log.error("Error closing PreparedStatement", e);
			}

			if (con != null) {
				new DbCon().closeConnection(con);
			}
		}
	}

	public void insertCommonFeeSetup(int acadid, int setclaid, String claid, String actyid, String feeamount,
			String username, String status, String adfid) throws SQLException {

		Connection con = null;
		PreparedStatement ps = null;

		try {
			con = new DbCon().getconnection();

			String sql = "INSERT INTO commfeesetup " + "(acadid, setclaid, claid, actyid, amount, "
					+ "createdat, username, status,adfid) "
					+ "VALUES (?, ?, ?, ?, ?, date_format(CURRENT_TIMESTAMP, '%Y-%m-%d %H:%i'), ?, ?,?)";

			ps = con.prepareStatement(sql);

			ps.setString(1, String.valueOf(acadid));
			ps.setString(2, String.valueOf(setclaid));
			ps.setString(3, claid);
			ps.setString(4, actyid);
			ps.setString(5, feeamount);
			ps.setString(6, username);
			ps.setString(7, status);
			ps.setString(8, adfid);
			ps.executeUpdate();

		} finally {

			try {
				if (ps != null)
					ps.close();
			} catch (SQLException e) {
				log.error("Error closing PreparedStatement", e);
			}

			if (con != null) {
				new DbCon().closeConnection(con);
			}
		}
	}

	public CommonFeeBean get(CommonFeeBean bean) throws SQLException {

		String sql = "SELECT comfeesid, acadid, setclaid,actyid,adfid,amount, status " + "FROM commfeesetup "
				+ "WHERE acadid = ? AND setclaid = ? AND actyid = ? and adfid=? " + "LIMIT 1";

		try (Connection con = new DbCon().getconnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, bean.getAcadid());
			ps.setString(2, bean.getSetclaid());
			ps.setString(3, bean.getActyid());
			ps.setString(4, bean.getAdfid());
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					CommonFeeBean result = new CommonFeeBean();
					result.setCommonfee(rs.getString("comfeesid"));
					result.setAcadid(rs.getString("acadid"));
					result.setSetclaid(rs.getString("setclaid"));
					result.setActyid(rs.getString("feecatid"));
					result.setAmount(rs.getString("feeamount"));
					result.setAdfid(rs.getString("adfid"));
					result.setStatus(rs.getString("status"));
					return result;
				}
			}
		}
		return null;
	}

	public List<CommonFeeBean> getCommonFeeSetupDetails(CommonFeeBean bb) {

		List<CommonFeeBean> list = new ArrayList<>();

		StringBuilder sql = new StringBuilder(
				"SELECT cfs.comfeesid, cfs.actyid, at.accounttype,at.code, " + "cfs.acadid, ay.academicyear, "
						+ "cfs.setclaid, cfs.claid, bc.baseclassname, " + "cfs.adfid, cf.commonfee, "
						+ "cfs.amount, cfs.username, cfs.createdat, cfs.status " + "FROM commfeesetup cfs " +

						"JOIN academicyear ay ON ay.acadid = cfs.acadid "
						+ "JOIN classacademic ca ON ca.setclaid = cfs.setclaid "
						+ "JOIN baseclasses bc ON bc.claid = cfs.claid " + "JOIN commonfee cf ON cf.adfid = cfs.adfid "
						+ "JOIN accounttype at ON at.actyid = cfs.actyid ");

		List<Object> parameters = new ArrayList<>();

		if (bb != null) {

			if (bb.getClaid() != null && !bb.getClaid().isEmpty()) {
				sql.append(" AND cfs.claid = ? ");
				parameters.add(bb.getClaid());
			}

			if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
				sql.append(" AND cfs.acadid = ? ");
				parameters.add(bb.getAcadid());
			}

			if (bb.getActyid() != null && !bb.getActyid().isEmpty()) {
				sql.append(" AND cfs.actyid = ? ");
				parameters.add(bb.getActyid());
			}

			if (bb.getAdfid() != null && !bb.getAdfid().isEmpty()) {
				sql.append(" AND cfs.adfid = ? ");
				parameters.add(bb.getAdfid());
			}

			if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
				sql.append(" AND cfs.status = ? ");
				parameters.add(bb.getStatus());
			}
		}

		sql.append(" ORDER BY bc.baseclassname, cf.commonfee ");

		try (Connection cn = new DbCon().getconnection(); PreparedStatement ps = cn.prepareStatement(sql.toString())) {

			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}

			try (ResultSet rs = ps.executeQuery()) {

				while (rs.next()) {

					CommonFeeBean bean = new CommonFeeBean();

					bean.setComfeesid(rs.getString("comfeesid"));
					bean.setActyid(rs.getString("actyid"));
					bean.setAccounttype(rs.getString("accounttype"));
					bean.setAcadid(rs.getString("acadid"));
					bean.setAcademicyear(rs.getString("academicyear"));
					bean.setSetclaid(rs.getString("setclaid"));
					bean.setClaid(rs.getString("claid"));
					bean.setBaseclassname(rs.getString("baseclassname"));
					bean.setAdfid(rs.getString("adfid"));
					bean.setCommonfee(rs.getString("commonfee"));

					bean.setAmount(AmountUtility.formatAmount(rs.getString("amount")));

					bean.setUsername(rs.getString("username"));
					bean.setCreateddatetime(rs.getString("createdat"));
					bean.setStatus(rs.getString("status"));
					bean.setCode(rs.getString("at.code"));
					list.add(bean);
				}
			}

		} catch (SQLException e) {
			log.error("Error fetching common fee setup", e);
		}

		return list;
	}

	public boolean deleteCommonFeeSetup(CommonFeeBean sb) {
		boolean deletionSuccessful = false; // Initialize status to false
		Connection connection = new DbCon().getconnection();
		String comfeeid = sb.getComfeesid();
		int rowsAffected = 0;

		// Basic validation for the ID
		if (comfeeid == null || comfeeid.trim().isEmpty()) {
			log.warn("DAO: Attempt to delete common fee with null or empty ID. Returning false.");
			// No exception thrown, just log and return false
			return false;
		}

		// Use try-with-resources for automatic closing of Connection and
		// PreparedStatement
		try (PreparedStatement ps = connection.prepareStatement("delete from commfeesetup where comfeesid = ?")) {

			connection.setAutoCommit(false); // Start transaction

			ps.setString(1, comfeeid);
			rowsAffected = ps.executeUpdate(); // Execute delete

			if (rowsAffected > 0) {
				connection.commit(); // Commit transaction if successful
				log.info("DAO: Successfully deleted common fee with ID: " + comfeeid);
				deletionSuccessful = true; // Set flag to true on success
			} else {
				connection.rollback(); // Rollback if no rows were affected (ID not found)
				log.warn("DAO: No common fee found with ID: " + comfeeid
						+ " for deletion. Rolling back and returning false.");
				// deletionSuccessful remains false
			}

		} catch (SQLException e) {
			// Log the SQL exception details
			log.error("DAO: Database error during deletion of common fee with ID: " + comfeeid + ". Error: "
					+ e.getMessage(), e);
			try {
				// Attempt rollback on error
				if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
					connection.rollback();
				}
			} catch (SQLException rollbackEx) {
				log.error("DAO: Error during rollback after failed deletion of common fee with ID: " + comfeeid
						+ ". Error: " + rollbackEx.getMessage(), rollbackEx);
			}
			// deletionSuccessful remains false
		} catch (Exception e) {
			// Catch any other unexpected exceptions
			log.error("DAO: An unexpected error occurred while deleting common fee with ID: " + comfeeid + ". Error: "
					+ e.getMessage(), e);
			// deletionSuccessful remains false
		}

		return deletionSuccessful; // Return the final status
	}

	public CommonFeeBean getCommonFeeSummary(int acadid, int claid, long studid, int actyid, String amountType) {

		CommonFeeBean bean = new CommonFeeBean();

		BigDecimal totalFee = BigDecimal.ZERO;
		BigDecimal totalPaid = BigDecimal.ZERO;

		int comfeesid = 0;

		try (Connection con = new DbCon().getconnection()) {

			/*
			 * ============================ 1️ GET TOTAL FEE ============================
			 */
			String sql1 = "SELECT comfeesid, amount " + "FROM commfeesetup "
					+ "WHERE acadid=? AND claid=? AND actyid=?";

			try (PreparedStatement ps = con.prepareStatement(sql1)) {

				ps.setInt(1, acadid);
				ps.setInt(2, claid);
				ps.setInt(3, actyid);

				try (ResultSet rs = ps.executeQuery()) {
					if (rs.next()) {
						comfeesid = rs.getInt("comfeesid");
						totalFee = rs.getBigDecimal("amount");
					}
				}
			}

			/*
			 * ============================ 2️⃣ PAID FROM COMMON COLLECTION
			 * ============================
			 */
			String sql2 = "SELECT IFNULL(SUM(amount),0) paid " + "FROM commonfeecollection "
					+ "WHERE acadid=? AND claid=? AND studid=? AND comfeesid=?";

			try (PreparedStatement ps = con.prepareStatement(sql2)) {

				ps.setInt(1, acadid);
				ps.setInt(2, claid);
				ps.setLong(3, studid);
				ps.setInt(4, comfeesid);

				try (ResultSet rs = ps.executeQuery()) {
					if (rs.next()) {
						totalPaid = totalPaid.add(rs.getBigDecimal("paid"));
					}
				}
			}

			/*
			 * ============================ 3️⃣ PAID FROM BILL GENERATION
			 * ============================
			 */
			String sql3 = "SELECT IFNULL(SUM(amount),0) paid " + "FROM comfeebillgen "
					+ "WHERE acadid=? AND claid=? AND studid=? AND comfeesid=?";

			try (PreparedStatement ps = con.prepareStatement(sql3)) {

				ps.setInt(1, acadid);
				ps.setInt(2, claid);
				ps.setLong(3, studid);
				ps.setInt(4, comfeesid);

				try (ResultSet rs = ps.executeQuery()) {
					if (rs.next()) {
						totalPaid = totalPaid.add(rs.getBigDecimal("paid"));
					}
				}
			}

			/*
			 * ============================ 4️⃣ PAYMENT HISTORY ============================
			 */
			String sql4 = "SELECT IFNULL(SUM(amount),0) paid " + "FROM stufeepayment "
					+ "WHERE acadid=? AND claid=? AND studid=? AND amounttype=?";

			try (PreparedStatement ps = con.prepareStatement(sql4)) {

				ps.setInt(1, acadid);
				ps.setInt(2, claid);
				ps.setLong(3, studid);
				ps.setString(4, amountType);

				try (ResultSet rs = ps.executeQuery()) {
					if (rs.next()) {
						totalPaid = totalPaid.add(rs.getBigDecimal("paid"));
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		/*
		 * ============================ FINAL VALUES ============================
		 */

		bean.setTotalamount(totalFee.toString());
		bean.setTotalpaidamount(totalPaid.toString());
		bean.setBalance(totalFee.subtract(totalPaid).toString());

		return bean;
	}

	public CommonFeeBean createCfAmountfmStu(CommonFeeBean bean) {

		Connection con = null;
		
		String claid = bean.getClaid();
		String comfeeid = bean.getComfeesid();
		String acadid=bean.getAcadid();
		String billno = bean.getBillno();
		try {

			con = new DbCon().getconnection();
			con.setAutoCommit(false);

			long studid = 0;
			long stufeepayid = 0;

			double totalFee = Double.parseDouble(bean.getTotalamount());
			double received = Double.parseDouble(bean.getReceivedamt());

			String status = received >= totalFee ? "complete" : "pending";

			/*
			 * =================================================== 1️ DUPLICATE CHECK
			 * ===================================================
			 */

			String dupSql = "SELECT 1 " + "FROM students s " + "JOIN comfeebillgen cb ON cb.studid = s.studid "
					+ "WHERE s.name=? " + "AND s.dob=? " + "AND s.pcontactno=? " + "AND cb.acadid=? "
					+ "AND cb.claid=? " + "and cb.comfeesid=? " + "AND cb.status!='CANCELLED' " + "LIMIT 1";

			PreparedStatement dupPs = con.prepareStatement(dupSql);

			dupPs.setString(1, bean.getStudentname());
			dupPs.setString(2, bean.getDob());
			dupPs.setString(3, bean.getMobileno());
			dupPs.setString(4, bean.getAcadid());
			dupPs.setString(5, bean.getClaid());
			dupPs.setString(6, bean.getComfeesid());

			ResultSet dupRs = dupPs.executeQuery();

			if (dupRs.next()) {
				bean.setSuccess(false);
				bean.setMessage("This student already paid this fee.");
				return bean;
			}

			/*
			 * =================================================== 2️⃣ INSERT STUDENT
			 * ===================================================
			 */

			String stuSql = "INSERT INTO students(name,dob,fathername,pcontactno,villid,"
					+ "admissiondate,status,stucatid,rollno,gender) "
					+ "VALUES(?,?,?,?,?,?,?,?,?,?)";

			PreparedStatement stuPs = con.prepareStatement(stuSql, Statement.RETURN_GENERATED_KEYS);

			stuPs.setString(1, bean.getStudentname());
			stuPs.setString(2, bean.getDob());
			stuPs.setString(3, bean.getFathername());
			stuPs.setString(4, bean.getMobileno());
			stuPs.setString(5, bean.getVillid());
			stuPs.setString(6, bean.getAdmissiondate());
			stuPs.setString(7, "allotted");
			stuPs.setString(8, bean.getStucatid());
			stuPs.setString(9, bean.getRollno());
			stuPs.setString(10, bean.getGender());
			stuPs.executeUpdate();

			ResultSet stuKey = stuPs.getGeneratedKeys();

			if (stuKey.next()) {
				studid = stuKey.getLong(1);
			}

			

			/*
			 * =================================================== 5️⃣ GENERATE BILL NUMBER
			 * ===================================================
			 */

			int nextNo = 1;

			String billSql = "SELECT COUNT(*)+1 FROM comfeebillgen WHERE billno LIKE ?";

			PreparedStatement billPs = con.prepareStatement(billSql);
			billPs.setString(1, billno + "%");

			ResultSet billRs = billPs.executeQuery();

			if (billRs.next()) {
				nextNo = billRs.getInt(1);
			}

			String finalbillno = billno + nextNo;

			// 5 a get setclaid values

			int setclaid = 0;

			String sql = "SELECT setclaid FROM classacademic WHERE acadid=? AND claid=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, Integer.parseInt(acadid));
			ps.setInt(2, Integer.parseInt(claid));

			ResultSet rs = ps.executeQuery();

			if(rs.next()){
			    setclaid = rs.getInt("setclaid");
			}else{
			    System.out.println("No classacademic record found");
			}

			/*
			 * =================================================== 6️⃣ INSERT STUFEEPAYMENT
			 * ===================================================
			 */

			String paySql = "INSERT INTO stufeepayment(acadid,claid,studid,billdate,amounttype,amount,"
					+ "status,createddate,setclaid,username) "
					+ "VALUES(?,?,?,?,?,?,?,NOW(),?,?)";

			PreparedStatement payPs = con.prepareStatement(paySql, Statement.RETURN_GENERATED_KEYS);

			payPs.setString(1, bean.getAcadid());
			payPs.setString(2, claid);
			payPs.setLong(3, studid);
			payPs.setString(4, bean.getAdmissiondate());
			payPs.setString(5, bean.getComfetype());
			payPs.setString(6, bean.getReceivedamt());
			payPs.setString(7, status);
			payPs.setInt(8, setclaid);
			payPs.setString(9, bean.getUsername());
			payPs.executeUpdate();

			ResultSet payKey = payPs.getGeneratedKeys();

			if (payKey.next()) {
				stufeepayid = payKey.getLong(1);
			}

			/*
			 * =================================================== 7️⃣ INSERT BILL
			 * ===================================================
			 */

			String billInsert = "INSERT INTO comfeebillgen(stufeepayid,billno,acadid,claid,datevalue,"
					+ "studid,amount,status,createat,comfeesid,username) "
					+ "VALUES(?,?,?,?,?,?,?,?,NOW(),?,?)";

			PreparedStatement billIns = con.prepareStatement(billInsert);

			billIns.setLong(1, stufeepayid);
			billIns.setString(2, finalbillno);
			billIns.setString(3, bean.getAcadid());
			billIns.setString(4, claid);
			billIns.setString(5, bean.getAdmissiondate());
			billIns.setLong(6, studid);
			billIns.setString(7, bean.getReceivedamt());
			billIns.setString(8, status);
			billIns.setString(9, comfeeid);
			billIns.setString(10, bean.getUsername());
			billIns.executeUpdate();

			/*
			 * =================================================== 8️⃣ INSERT COMMON
			 * COLLECTION ===================================================
			 */

			String colSql = "INSERT INTO commonfeecollection(acadid,claid,studid,amount,"
					+ "status,createat,comfeesid,username) "
					+ "VALUES(?,?,?,?,?,NOW(),?,?)";

			PreparedStatement colPs = con.prepareStatement(colSql);

			colPs.setString(1, bean.getAcadid());
			colPs.setString(2, claid);
			colPs.setLong(3, studid);
			colPs.setString(4, bean.getReceivedamt());
			colPs.setString(5, status);
			colPs.setString(6, comfeeid);
			colPs.setString(7, bean.getUsername());
			colPs.executeUpdate();

			
			//9. insert admission student details
			String admitschool = "INSERT INTO studentadmission(acadid,setclaid,claid,studid,"
					+ "status) VALUES(?,?,?,?,?)";

			PreparedStatement stuadPS = con.prepareStatement(admitschool);

			stuadPS.setString(1, bean.getAcadid());
			stuadPS.setInt(2, setclaid);
			stuadPS.setString(3, claid);
			stuadPS.setLong(4, studid);
			stuadPS.setString(5, "pending");
			
			stuadPS.executeUpdate();
			
			//10. insert student record into classstudents table
			String classtudentsadmit = "INSERT INTO classstudents(acadid,setclaid,studid,"
					+ "status) VALUES(?,?,?,?)";

			PreparedStatement clastuadPS = con.prepareStatement(classtudentsadmit);

			clastuadPS.setString(1, bean.getAcadid());
			clastuadPS.setInt(2, setclaid);
			clastuadPS.setLong(3, studid);
			clastuadPS.setString(4, "current");
			
			clastuadPS.executeUpdate();
			/*
			 * ================= COMMIT =========================
			 */

			con.commit();

			bean.setSuccess(true);
			bean.setStatus(status);
			bean.setMessage("Fee payment saved successfully");

		} catch (Exception e) {

			try {
				if (con != null)
					con.rollback();
			} catch (Exception ex) {
			}

			e.printStackTrace();

			bean.setSuccess(false);
			bean.setMessage("Database error occurred");
		} finally {

			try {
				if (con != null)
					con.setAutoCommit(true);
			} catch (Exception e) {
			}
		}

		return bean;
	}

	public List<CommonFeeBean> getParticularStudentCommonFeeDetails(CommonFeeBean bb) {

	    List<CommonFeeBean> feeList = new ArrayList<>();

	    StringBuilder sqlBuilder = new StringBuilder(
	    	    "SELECT cs.comfeesid, cs.adfid, cs.amount AS totalamount, " +
	    	    "IFNULL(SUM(cc.amount),0) AS paidamount " +
	    	    "FROM commfeesetup cs " +
	    	    "INNER JOIN studentadmission sa ON sa.claid = cs.claid AND sa.acadid = cs.acadid " +
	    	    "LEFT JOIN commonfeecollection cc ON cs.comfeesid = cc.comfeesid AND cc.studid = sa.studid "
	    	);

	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();

	    if (bb != null) {

	        if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	            conditions.add("cs.acadid = ?");
	            parameters.add(bb.getAcadid());
	        }

	        if (bb.getClaid() != null && !bb.getClaid().isEmpty()) {
	            conditions.add("cs.claid = ?");
	            parameters.add(bb.getClaid());
	        }

	        if (bb.getComfeesid() != null && !bb.getComfeesid().isEmpty()) {
	            conditions.add("cs.comfeesid = ?");
	            parameters.add(bb.getComfeesid());
	        }

	        if (bb.getAdfid() != null && !bb.getAdfid().isEmpty()) {
	            conditions.add("cs.adfid = ?");
	            parameters.add(bb.getAdfid());
	        }

	        if (bb.getStudid() != null && !bb.getStudid().isEmpty()) {
	        	conditions.add("sa.studid = ?");
	            parameters.add(bb.getStudid());
	        }
	        
	        if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
	        	conditions.add("sa.status = ?");
	            parameters.add(bb.getStatus());
	        }
	        
	    }

	    if (!conditions.isEmpty()) {
	        sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions));
	    }

	    sqlBuilder.append(" GROUP BY cs.comfeesid");

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {

	        for (int i = 0; i < parameters.size(); i++) {
	            s.setObject(i + 1, parameters.get(i));
	        }

	        try (ResultSet rs = s.executeQuery()) {

	            while (rs.next()) {

	                CommonFeeBean bean = new CommonFeeBean();

	                bean.setComfeesid(rs.getString("comfeesid"));
	                bean.setAdfid(rs.getString("adfid"));

	                String totalStr = rs.getString("totalamount");
	                String paidStr  = rs.getString("paidamount");

	                double totalAmount = totalStr != null ? Double.parseDouble(totalStr) : 0.0;
	                double paidAmount  = paidStr != null ? Double.parseDouble(paidStr) : 0.0;

	                double balance = totalAmount - paidAmount;

	                String status;

	                if (paidAmount == 0) {
	                    status = "PENDING";
	                }
	                else if (paidAmount < totalAmount) {
	                    status = "PARTIAL";
	                }
	                else {
	                    status = "PAID";
	                }

	                bean.setTotalamount(String.valueOf(totalAmount));
	                bean.setPaidamount(String.valueOf(paidAmount));
	                bean.setBalanceamount(String.valueOf(balance));
	                bean.setOldstatus(status);

	                feeList.add(bean);
	            }
	        }

	    } catch (SQLException e) {
	        log.error("Error retrieving student common fee details: " + e.getMessage(), e);
	    }

	    return feeList;
	}
	
	public CommonFeeBean createPendingCfAmountfmStu(CommonFeeBean bean) {

	    Connection con = null;

	    try {

	        con = new DbCon().getconnection();
	        con.setAutoCommit(false);
	        String getclaid=bean.getClaid();
	        String getsetclid=bean.getSetclaid();
	        long studid = Long.parseLong(bean.getStudid());
	        int comfeesid = Integer.parseInt(bean.getComfeesid());
	        int acadid = Integer.parseInt(bean.getAcadid());
	        
	        double totalFee = Double.parseDouble(bean.getTotalamount());
	        double received = Double.parseDouble(bean.getReceivedamt());

	        int claid = Integer.parseInt(getclaid);
	        int setclaid = Integer.parseInt(getsetclid);

	           

	        /*
	        ===============================================
	        3️ CHECK EXISTING COMMON FEE COLLECTION
	        ===============================================
	        */

	        int cfcid = 0;
	        double oldAmount = 0;
	        String oldStatus = "";

	        String checkSql =
	                "SELECT cfcid,amount,status FROM commonfeecollection " +
	                "WHERE studid=? AND comfeesid=? LIMIT 1";

	        PreparedStatement checkPs = con.prepareStatement(checkSql);
	        checkPs.setLong(1, studid);
	        checkPs.setInt(2, comfeesid);

	        ResultSet checkRs = checkPs.executeQuery();

	        if (checkRs.next()) {

	            cfcid = checkRs.getInt("cfcid");
	            oldAmount = checkRs.getDouble("amount");
	            oldStatus = checkRs.getString("status");

	        }

	        double newTotal = oldAmount + received;

	        String status = (newTotal >= totalFee) ? "complete" : "pending";

	        /*
	        ===============================================
	        4️⃣ UPDATE OR INSERT COMMON FEE COLLECTION
	        ===============================================
	        */

	        if (cfcid > 0 && "pending".equalsIgnoreCase(oldStatus)) {

	            String updateSql =
	                    "UPDATE commonfeecollection SET amount=?,status=? WHERE cfcid=?";

	            PreparedStatement upPs = con.prepareStatement(updateSql);

	            upPs.setDouble(1, newTotal);
	            upPs.setString(2, status);
	            upPs.setInt(3, cfcid);

	            upPs.executeUpdate();

	        } else {

	            String insertSql =
	                    "INSERT INTO commonfeecollection(comfeesid,acadid,claid,studid,amount,username,createat,status) "
	                            + "VALUES(?,?,?,?,?,?,NOW(),?)";

	            PreparedStatement insPs = con.prepareStatement(insertSql);

	            insPs.setInt(1, comfeesid);
	            insPs.setInt(2, acadid);
	            insPs.setInt(3, claid);
	            insPs.setLong(4, studid);
	            insPs.setDouble(5, received);
	            insPs.setString(6, bean.getUsername());
	            insPs.setString(7, status);

	            insPs.executeUpdate();
	        }

	        /*
	        ===============================================
	        5️⃣ INSERT PAYMENT TRANSACTION
	        ===============================================
	        */

	        long stufeepayid = 0;

	        String paySql =
	                "INSERT INTO stufeepayment(acadid,setclaid,claid,studid,billdate,"
	                        + "amounttype,amount,status,createddate,username) "
	                        + "VALUES(?,?,?,?,?,?,?,?,NOW(),?)";

	        PreparedStatement payPs =
	                con.prepareStatement(paySql, Statement.RETURN_GENERATED_KEYS);

	        payPs.setInt(1, acadid);
	        payPs.setInt(2, setclaid);
	        payPs.setInt(3, claid);
	        payPs.setLong(4, studid);
	        payPs.setString(5, bean.getBilldate());
	        payPs.setString(6, bean.getComfetype());
	        payPs.setDouble(7, received);
	        payPs.setString(8, status);
	        payPs.setString(9, bean.getUsername());

	        payPs.executeUpdate();

	        ResultSet payKey = payPs.getGeneratedKeys();

	        if (payKey.next()) {
	            stufeepayid = payKey.getLong(1);
	        }

	        /*
	        ===============================================
	        6️⃣ GENERATE BILL NUMBER
	        ===============================================
	        */

	        String billPrefix = bean.getBillno();
	        int nextNo = 1;

	        String billSql =
	                "SELECT COUNT(*)+1 FROM comfeebillgen WHERE billno LIKE ?";

	        PreparedStatement billPs = con.prepareStatement(billSql);
	        billPs.setString(1, billPrefix + "%");

	        ResultSet billRs = billPs.executeQuery();

	        if (billRs.next()) {
	            nextNo = billRs.getInt(1);
	        }

	        String finalbill = billPrefix + nextNo;

	        /*
	        ===============================================
	        7️⃣ INSERT BILL RECORD
	        ===============================================
	        */

	        String billInsert =
	                "INSERT INTO comfeebillgen(stufeepayid,billno,comfeesid,acadid,"
	                        + "claid,datevalue,studid,amount,username,status,createat) "
	                        + "VALUES(?,?,?,?,?,?,?,?,?,?,NOW())";

	        PreparedStatement billIns = con.prepareStatement(billInsert);

	        billIns.setLong(1, stufeepayid);
	        billIns.setString(2, finalbill);
	        billIns.setInt(3, comfeesid);
	        billIns.setInt(4, acadid);
	        billIns.setInt(5, claid);
	        billIns.setString(6, bean.getBilldate());
	        billIns.setLong(7, studid);
	        billIns.setDouble(8, received);
	        billIns.setString(9, bean.getUsername());
	        billIns.setString(10, status);

	        billIns.executeUpdate();

	        /*
	        ===============================================
	        8️⃣ CHECK IF ALL FEES CLEARED
	        ===============================================
	        */

	        String chkSql =
	                "SELECT cs.comfeesid,cs.amount,IFNULL(SUM(cc.amount),0) paid "
	                        + "FROM commfeesetup cs "
	                        + "LEFT JOIN commonfeecollection cc "
	                        + "ON cs.comfeesid=cc.comfeesid AND cc.studid=? "
	                        + "WHERE cs.acadid=? AND cs.claid=? "
	                        + "GROUP BY cs.comfeesid HAVING paid < cs.amount";

	        PreparedStatement chkPs = con.prepareStatement(chkSql);

	        chkPs.setLong(1, studid);
	        chkPs.setInt(2, acadid);
	        chkPs.setInt(3, claid);

	        ResultSet chkRs = chkPs.executeQuery();

	        if (!chkRs.next()) {

	            String upStu =
	                    "UPDATE studentadmission SET status='complete' "
	                            + "WHERE studid=? AND acadid=? AND claid=?";

	            PreparedStatement stuPs = con.prepareStatement(upStu);

	            stuPs.setLong(1, studid);
	            stuPs.setInt(2, acadid);
	            stuPs.setInt(3, claid);

	            stuPs.executeUpdate();
	        }

	        /*
	        ===============================================
	        COMMIT
	        ===============================================
	        */

	        con.commit();

	        bean.setSuccess(true);
	        bean.setStatus(status);
	        bean.setMessage("Fee payment processed successfully");

	    } catch (Exception e) {

	        try {
	            if (con != null)
	                con.rollback();
	        } catch (Exception ex) {
	        }

	        e.printStackTrace();

	        bean.setSuccess(false);
	        bean.setMessage("Database error occurred");

	    } finally {

	        try {
	            if (con != null)
	                con.setAutoCommit(true);
	        } catch (Exception e) {
	        }
	    }

	    return bean;
	}
	
	public List<CommonFeeBean> getStudentComFeeBillDetails(CommonFeeBean bb) {

	    List<CommonFeeBean> list = new ArrayList<>();

	    StringBuilder sql = new StringBuilder(
	        "SELECT cb.cbgid, cb.billno, cb.studid, cf.commonfee, " +
	        "cb.amount,sa.status, " +
	        "cb.datevalue, sa.claid, sa.acadid " +
	        "FROM comfeebillgen cb " +
	        "INNER JOIN commfeesetup cs ON cb.comfeesid = cs.comfeesid " +
	        "INNER JOIN commonfee cf ON cs.adfid = cf.adfid " +
	        "INNER JOIN studentadmission sa " +
	        "ON sa.studid = cb.studid " +
	        "AND sa.claid = cb.claid " +
	        "AND sa.acadid = cb.acadid "
	    );

	    List<String> conditions = new ArrayList<>();
	    List<Object> params = new ArrayList<>();

	    if (bb != null) {

	        if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	            conditions.add("cb.acadid = ?");
	            params.add(bb.getAcadid());
	        }

	        if (bb.getClaid() != null && !bb.getClaid().isEmpty()) {
	            conditions.add("cb.claid = ?");
	            params.add(bb.getClaid());
	        }

	        if (bb.getStudid() != null && !bb.getStudid().isEmpty()) {
	            conditions.add("cb.studid = ?");
	            params.add(bb.getStudid());
	        }

	        if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
	            conditions.add("cb.status = ?");
	            params.add(bb.getStatus());
	        }

	    }

	    if (!conditions.isEmpty()) {
	        sql.append(" WHERE ").append(String.join(" AND ", conditions));
	    }

	    sql.append(" ORDER BY cb.datevalue DESC");

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement ps = cn.prepareStatement(sql.toString())) {

	        for (int i = 0; i < params.size(); i++) {
	            ps.setObject(i + 1, params.get(i));
	        }

	        try (ResultSet rs = ps.executeQuery()) {

	            while (rs.next()) {

	                CommonFeeBean bean = new CommonFeeBean();

	                bean.setBillno(rs.getString("billno"));
	                bean.setStudid(rs.getString("studid"));

	                bean.setCommonfee(rs.getString("commonfee"));

	             
	                bean.setPaidamount(rs.getString("cb.amount"));
	               

	                bean.setBilldate(rs.getString("datevalue"));
	                bean.setClaid(rs.getString("claid"));
	                bean.setAcadid(rs.getString("acadid"));
	                bean.setStatus(rs.getString("sa.status"));

	                list.add(bean);
	            }
	        }

	    } catch (SQLException e) {
	        log.error("Error retrieving common fee bill details: " + e.getMessage(), e);
	    }

	    return list;
	}
	
	public List<CommonFeeBean> getStudentPaidComFeeBillDetails(CommonFeeBean bb) {

	    List<CommonFeeBean> list = new ArrayList<>();

	    StringBuilder sql = new StringBuilder(
	    	    "SELECT cb.cbgid, cb.billno, cb.studid, cf.commonfee,cs.amount as totalamount, " +
	    	    		"cb.stufeepayid, cb.comfeesid, " +
	    	    "cb.amount as paidamount, cb.status,bc.baseclassname,s.rollno,s.emisno, " +
	    	    "cb.datevalue, cb.claid, cb.acadid, s.name,s.photo,s.pcontactno " +
	    	    "FROM comfeebillgen cb " +
	    	    "INNER JOIN commfeesetup cs ON cb.comfeesid = cs.comfeesid " +
	    	    "INNER JOIN commonfee cf ON cs.adfid = cf.adfid " +
	    	    "INNER JOIN baseclasses bc ON cb.claid = bc.claid " +
	    	    "INNER JOIN students s ON s.studid = cb.studid "
	    	);

	    List<String> conditions = new ArrayList<>();
	    List<Object> params = new ArrayList<>();

	    if (bb != null) {
	    	if (bb.getCbgid() != null && !bb.getCbgid().isEmpty()) {
	            conditions.add("cb.cbgid = ?");
	            params.add(bb.getCbgid());
	        }
	    	
	        if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	            conditions.add("cb.acadid = ?");
	            params.add(bb.getAcadid());
	        }

	        if (bb.getClaid() != null && !bb.getClaid().isEmpty()) {
	            conditions.add("cb.claid = ?");
	            params.add(bb.getClaid());
	        }

	        if (bb.getStudid() != null && !bb.getStudid().isEmpty()) {
	            conditions.add("cb.studid = ?");
	            params.add(bb.getStudid());
	        }

	        if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
	            conditions.add("cb.status = ?");
	            params.add(bb.getStatus());
	        }

	    }

	    if (!conditions.isEmpty()) {
	        sql.append(" WHERE ").append(String.join(" AND ", conditions));
	    }

	    sql.append(" ORDER BY cb.datevalue DESC");

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement ps = cn.prepareStatement(sql.toString())) {

	        for (int i = 0; i < params.size(); i++) {
	            ps.setObject(i + 1, params.get(i));
	        }

	        try (ResultSet rs = ps.executeQuery()) {

	            while (rs.next()) {

	                CommonFeeBean bean = new CommonFeeBean();
	                bean.setCbgid(rs.getString("cbgid"));
	                bean.setBillno(rs.getString("billno"));
	                bean.setStudid(rs.getString("studid"));
	                bean.setCommonfee(rs.getString("commonfee"));
	                bean.setStudentname(rs.getString("name"));
	                bean.setTotalamount(rs.getString("totalamount"));
	                bean.setPaidamount(rs.getString("paidamount"));
	                bean.setStudentphoto(rs.getString("photo"));
	                bean.setBilldate(rs.getString("datevalue"));
	                bean.setClaid(rs.getString("claid"));
	                bean.setBaseclassname(rs.getString("baseclassname"));
	                bean.setAcadid(rs.getString("acadid"));
	                bean.setStatus(rs.getString("status"));
	                bean.setRollno(rs.getString("rollno"));
	                bean.setEmisno(rs.getString("emisno"));
	                bean.setMobileno(rs.getString("pcontactno"));
	                bean.setComfeesid(rs.getString("comfeesid"));
	                bean.setStufeepayid(rs.getString("stufeepayid"));
	                list.add(bean);
	            }
	        }

	    } catch (SQLException e) {
	        log.error("Error retrieving common fee bill details: " + e.getMessage(), e);
	    }

	    return list;
	}

	public CommonFeeBean updateCfAmountfmStu(CommonFeeBean bean) {

		Connection con = null;
		
		String cbgid=bean.getCbgid();
		String comfeeid = bean.getComfeesid();
		String stufeepayid=bean.getStufeepayid();
		String datevalue = bean.getBilldate();
		String acadid="";
		String oldamount="";
		String studid="";
		String claid="";
		String totalamountpaid="";
		String setclaid="";
		String oldbilldate="";
		String amountType="";
		
		try {

			con = new DbCon().getconnection();
			con.setAutoCommit(false);
			
			//1. get stuid
			String selectSql =
					"SELECT studid,amount,acadid,claid FROM comfeebillgen WHERE cbgid=?";
			try (PreparedStatement ps =
					con.prepareStatement(selectSql)) {
				ps.setString(1,cbgid);
				ResultSet checkRs = ps.executeQuery();
			        if (checkRs.next()) {
			        	oldamount = checkRs.getString("amount");
			        	studid = checkRs.getString("studid");
			        	acadid=checkRs.getString("acadid");
			        	claid=checkRs.getString("claid");
			        }
			}
			
			//2. update 
			 String updatesql = "update comfeebillgen set amount=?,datevalue=? where cbgid=?";
		   	 try (PreparedStatement ups=con.prepareStatement(updatesql))
			 {
				 ups.setString(1, bean.getPaidamount());
				 ups.setString(2, bean.getBilldate());
				 ups.setString(3, bean.getCbgid());
				 ups.executeUpdate();
		      } 
			
		   	 //3 calculate the total and update the status and paidamount on commonfeecollection
		   	 		   
		   	    String getTotal =
		   		    "SELECT SUM(amount) AS totalamount FROM comfeebillgen " +
		   		    "WHERE studid=? AND comfeesid=? AND acadid=? AND claid=?";

		   		try (PreparedStatement gtps = con.prepareStatement(getTotal)) {

		   		    gtps.setString(1, studid);
		   		    gtps.setString(2, bean.getComfeesid());
		   		    gtps.setString(3, acadid);
		   		    gtps.setString(4, claid);

		   		    ResultSet checkRs = gtps.executeQuery();

		   		    if (checkRs.next()) {
		   		        totalamountpaid = checkRs.getString("totalamount"); // correct
		   		    }
		   		}
		   	 
			 // 3. update total amount received table 
		   	
		   		
		   		//3a find  status 's status
		   		
		   		double totalFee = Double.parseDouble(bean.getTotalamount());
				double received = Double.parseDouble(totalamountpaid);

				String status = received >= totalFee ? "complete" : "pending";
				
		   	 String updateTotal = "update commonfeecollection set amount=?,status=? where "
		   	 		+ "comfeesid=? and acadid=? and claid=? and studid=?";
		   	 
		   	 try (PreparedStatement uptops=con.prepareStatement(updateTotal))
			 {
		   		uptops.setString(1, totalamountpaid);
		   		uptops.setString(2,	status);
		   		uptops.setString(3, comfeeid);
		   		uptops.setString(4, acadid);
		   		uptops.setString(5, claid);
		   		uptops.setString(6, studid);
		   		uptops.executeUpdate();
		      } 
		   		

		   	 //4. get details of setclaid and old values
		   	String selectStuPaymentSql =
					"SELECT setclaid,billdate,amount,amounttype FROM stufeepayment WHERE stufeepayid=?";
			try (PreparedStatement psStufe =
					con.prepareStatement(selectStuPaymentSql)) {
				psStufe.setString(1,stufeepayid);
				ResultSet checkRs = psStufe.executeQuery();
			        if (checkRs.next()) {
			        	
			        	setclaid = checkRs.getString("setclaid");
			        	oldbilldate=checkRs.getString("billdate");
			        	amountType=checkRs.getString("amounttype");
			        	
			        }
			}
			
		   //5. update 
			 String updateStusql = "update stufeepayment set billdate=?,amount=?,status=? where stufeepayid=?";
		   	 try (PreparedStatement ups=con.prepareStatement(updateStusql))
			 {
				 ups.setString(1, datevalue);
				 ups.setString(2, bean.getPaidamount());
				 ups.setString(3, status);
				 ups.setString(4, stufeepayid);
				 ups.executeUpdate();
		      } 
		   	 
		   	
		   	 
			//6. insert stufeepayment history

		   	String billInsert =
		   			"INSERT INTO stufeepaymenthistory " +
		   			"(stufeepayid,acadid,setclaid,claid,studid,oldamtvalue," +
		   			"newamtvalue,olddatevalue,newdatevalue,amounttype,username,createddatetime) " +
		   			"VALUES(?,?,?,?,?,?,?,?,?,?,?,NOW())";

		   	try (PreparedStatement billIns = con.prepareStatement(billInsert)) {

		   	    billIns.setString(1, stufeepayid);
		   	    billIns.setString(2, acadid);
		   	    billIns.setString(3, setclaid);
		   	    billIns.setString(4, claid);
		   	    billIns.setString(5, studid);
		   	    billIns.setString(6, oldamount);
		   	    billIns.setString(7, bean.getPaidamount());
		   	    billIns.setString(8, oldbilldate);
		   	    billIns.setString(9, datevalue);
		   	    billIns.setString(10, amountType);
		   	    billIns.setString(11, bean.getUsername());

		   	    billIns.executeUpdate();
		   	}

			
		   	/* ===============================================
	        7 CHECK IF ALL FEES CLEARED
	        ===============================================
	        */

	        String chkSql =
	                "SELECT cs.comfeesid,cs.amount,IFNULL(SUM(cc.amount),0) paid "
	                        + "FROM commfeesetup cs "
	                        + "LEFT JOIN commonfeecollection cc "
	                        + "ON cs.comfeesid=cc.comfeesid AND cc.studid=? "
	                        + "WHERE cs.acadid=? AND cs.claid=? "
	                        + "GROUP BY cs.comfeesid HAVING paid < cs.amount";

	        PreparedStatement chkPs = con.prepareStatement(chkSql);

	        chkPs.setString(1, studid);
	        chkPs.setString(2, acadid);
	        chkPs.setString(3, claid);

	        ResultSet chkRs = chkPs.executeQuery();

	        if (!chkRs.next()) {

	            String upStu =
	                    "UPDATE studentadmission SET status='complete' "
	                            + "WHERE studid=? AND acadid=? AND claid=?";

	            PreparedStatement stuPs = con.prepareStatement(upStu);

	            stuPs.setString(1, studid);
	            stuPs.setString(2, acadid);
	            stuPs.setString(3, claid);

	            stuPs.executeUpdate();
	        }
	        else
	        {
	        	String upStu =
	                    "UPDATE studentadmission SET status='pending' "
	                            + "WHERE studid=? AND acadid=? AND claid=?";

	            PreparedStatement stuPs = con.prepareStatement(upStu);

	            stuPs.setString(1, studid);
	            stuPs.setString(2, acadid);
	            stuPs.setString(3, claid);

	            stuPs.executeUpdate();
	        }
		   	

			con.commit();

			bean.setSuccess(true);
			bean.setStatus(status);
			bean.setMessage("Fee payment updated successfully");

		} catch (Exception e) {

			try {
				if (con != null)
					con.rollback();
			} catch (Exception ex) {
			}

			e.printStackTrace();

			bean.setSuccess(false);
			bean.setMessage("Database error occurred");
		} finally {

			try {
				if (con != null)
					con.setAutoCommit(true);
			} catch (Exception e) {
			}
		}

		return bean;
		}
	
	public boolean deleteStuCommonFee(String cbgid) {

	    Connection con = null;
	    boolean success = false;

	    String studid = null;
	    String acadid = null;
	    String claid = null;
	    String comfeesid = null;
	    String stufeepayid = null;

	    double totalamount = 0.0;
	    double totalamountpaid = 0.0;

	    try {
	        con = new DbCon().getconnection();
	        con.setAutoCommit(false);

	        // 1. Get record details
	        String selectSql =
	                "SELECT studid, acadid, claid, comfeesid, stufeepayid " +
	                "FROM comfeebillgen WHERE cbgid=?";

	        try (PreparedStatement ps = con.prepareStatement(selectSql)) {
	            ps.setString(1, cbgid);
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                studid = rs.getString("studid");
	                acadid = rs.getString("acadid");
	                claid = rs.getString("claid");
	                comfeesid = rs.getString("comfeesid");
	                stufeepayid = rs.getString("stufeepayid");
	            } else {
	                throw new RuntimeException("No record found for cbgid: " + cbgid);
	            }
	        }

	        // 2. Get total fee amount (FIXED PARAM)
	        String totalamt =
	                "SELECT amount FROM commfeesetup WHERE comfeesid=?";

	        try (PreparedStatement ps = con.prepareStatement(totalamt)) {
	            ps.setString(1, comfeesid); //  FIXED
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                totalamount = rs.getDouble("amount");
	            }
	        }

	        // 3. Delete from comfeebillgen
	        String delFee = "DELETE FROM comfeebillgen WHERE cbgid=?";
	        try (PreparedStatement ps = con.prepareStatement(delFee)) {
	            ps.setString(1, cbgid);
	            ps.executeUpdate();
	        }

	        // 4. Recalculate total paid (SAFE with COALESCE)
	        String getTotal =
	                "SELECT COALESCE(SUM(amount),0) AS totalamount " +
	                "FROM comfeebillgen " +
	                "WHERE studid=? AND comfeesid=? AND acadid=? AND claid=?";

	        try (PreparedStatement ps = con.prepareStatement(getTotal)) {
	            ps.setString(1, studid);
	            ps.setString(2, comfeesid);
	            ps.setString(3, acadid);
	            ps.setString(4, claid);

	            ResultSet rs = ps.executeQuery();
	            if (rs.next()) {
	                totalamountpaid = rs.getDouble("totalamount"); // no null issue
	            }
	        }

	        // 5. Calculate status
	        String status = totalamountpaid >= totalamount ? "complete" : "pending";

	        // 6. Update commonfeecollection
	        String update =
	                "UPDATE commonfeecollection SET amount=?, status=? " +
	                "WHERE comfeesid=? AND acadid=? AND claid=? AND studid=?";

	        try (PreparedStatement ps = con.prepareStatement(update)) {
	            ps.setDouble(1, totalamountpaid);
	            ps.setString(2, status);
	            ps.setString(3, comfeesid);
	            ps.setString(4, acadid);
	            ps.setString(5, claid);
	            ps.setString(6, studid);
	            ps.executeUpdate();
	        }

			
			  // 7. Delete from stufeepaymenthistory (SAFE CHECK) 
	        if (stufeepayid != null  && !stufeepayid.isEmpty()) 
	        { 
	        	String delHistory =
			  "DELETE FROM stufeepaymenthistory WHERE stufeepayid=?"; 
	        	try
			  (PreparedStatement ps = con.prepareStatement(delHistory)) 
			  { 
	        		ps.setString(1,stufeepayid); 
	        		ps.executeUpdate(); 
	        		}
			  
			 // . Delete from stufeepayment 
	        	String delPayment = "DELETE FROM stufeepayment WHERE stufeepayid=?";
	        	try (PreparedStatement ps =con.prepareStatement(delPayment)) 
	        	{ 
	        		ps.setString(1, stufeepayid);
	        		ps.executeUpdate(); 
	        		} 
	        	}
			 
	        
	       /* ===============================================
	    	        8️ CHECK IF ALL FEES CLEARED
	    	        ===============================================
	    	        */

	    	        String chkSql =
	    	                "SELECT cs.comfeesid,cs.amount,IFNULL(SUM(cc.amount),0) paid "
	    	                        + "FROM commfeesetup cs "
	    	                        + "LEFT JOIN commonfeecollection cc "
	    	                        + "ON cs.comfeesid=cc.comfeesid AND cc.studid=? "
	    	                        + "WHERE cs.acadid=? AND cs.claid=? "
	    	                        + "GROUP BY cs.comfeesid HAVING paid < cs.amount";

	    	        PreparedStatement chkPs = con.prepareStatement(chkSql);

	    	        chkPs.setString(1, studid);
	    	        chkPs.setString(2, acadid);
	    	        chkPs.setString(3, claid);

	    	        ResultSet chkRs = chkPs.executeQuery();

	    	        if (!chkRs.next()) {

	    	            String upStu =
	    	                    "UPDATE studentadmission SET status='complete' "
	    	                            + "WHERE studid=? AND acadid=? AND claid=?";

	    	            PreparedStatement stuPs = con.prepareStatement(upStu);

	    	            stuPs.setString(1, studid);
	    	            stuPs.setString(2, acadid);
	    	            stuPs.setString(3, claid);

	    	            stuPs.executeUpdate();
	    	        }
	    	        else
	    	        {
	    	        	String upStu =
	    	                    "UPDATE studentadmission SET status='pending' "
	    	                            + "WHERE studid=? AND acadid=? AND claid=?";

	    	            PreparedStatement stuPs = con.prepareStatement(upStu);

	    	            stuPs.setString(1, studid);
	    	            stuPs.setString(2, acadid);
	    	            stuPs.setString(3, claid);

	    	            stuPs.executeUpdate();
	    	        }
	        
	        

	        con.commit();
	        success = true;

	    } catch (Exception e) {

	        try {
	            if (con != null) con.rollback();
	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }

	        //  PROPER EXCEPTION (IMPORTANT)
	        throw new RuntimeException("Error in deleteStuCommonFee()", e);

	    } finally {
	        try {
	            if (con != null) con.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    return success;
	}

	public List<CommonFeeBean> getCommonFeeBillDetails(
			CommonFeeBean feBean) {

	    List<CommonFeeBean> list = new ArrayList<>();

	    StringBuilder sql = new StringBuilder();

	    sql.append(
	        "SELECT cbg.cbgid, cbg.billno, cbg.datevalue,a.academicyear, " +
	        "s.studid, s.name, s.photo, s.pcontactno,s.rollno,s.fathername, " +
	        "bc.baseclassname, " +
	        "cf.commonfee, " +
	        "cbg.amount " +
	        "FROM comfeebillgen cbg " +
	        "INNER JOIN students s ON s.studid = cbg.studid " +
	        "INNER JOIN baseclasses bc ON bc.claid = cbg.claid " +
	        "INNER JOIN commfeesetup cs ON cs.comfeesid = cbg.comfeesid " +
	        "INNER JOIN commonfee cf ON cf.adfid = cs.adfid " +
	        "INNER JOIN academicyear a ON a.acadid = cbg.acadid " +
	        "WHERE 1=1 "
	    );

	    List<Object> params = new ArrayList<>();

	    // Optional filters
	    if (feBean.getAcadid() != null && !feBean.getAcadid().isEmpty()) {
	        sql.append(" AND cbg.acadid=? ");
	        params.add(feBean.getAcadid());
	    }

	    if (feBean.getClaid() != null && !feBean.getClaid().isEmpty()) {
	        sql.append(" AND cbg.claid=? ");
	        params.add(feBean.getClaid());
	    }

	    if (feBean.getStudid() != null && !feBean.getStudid().isEmpty()) {
	        sql.append(" AND cbg.studid=? ");
	        params.add(feBean.getStudid());
	    }
	    if (feBean.getCbgid() != null && !feBean.getCbgid().isEmpty()) {
	        sql.append(" AND cbg.cbgid=? ");
	        params.add(feBean.getCbgid());
	    }

	    sql.append(" ORDER BY cbg.cbgid DESC");

	    try (Connection con = new DbCon().getconnection();
	         PreparedStatement ps = con.prepareStatement(sql.toString())) {

	        // 🔹 Set parameters dynamically
	        for (int i = 0; i < params.size(); i++) {
	            ps.setObject(i + 1, params.get(i));
	        }

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            CommonFeeBean bean = new CommonFeeBean();

	            bean.setCbgid(rs.getString("cbgid"));
	            bean.setBillno(rs.getString("billno"));
	            bean.setBilldate(rs.getString("datevalue"));
	            bean.setStudid(rs.getString("studid"));
	            bean.setStudentname(rs.getString("name"));
	            bean.setStudentphoto(rs.getString("photo"));
	            bean.setMobileno(rs.getString("pcontactno"));
	            bean.setRollno(rs.getString("rollno"));
	            bean.setFathername(rs.getString("fathername"));
	            bean.setBaseclassname(rs.getString("baseclassname"));
	            bean.setCommonfee(rs.getString("commonfee"));
	            bean.setAmount(rs.getString("amount"));
	            bean.setAcademicyear(rs.getString("academicyear"));
	            list.add(bean);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return list;
	}

}

