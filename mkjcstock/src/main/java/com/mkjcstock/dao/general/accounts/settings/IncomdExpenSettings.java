package com.mkjcstock.dao.general.accounts.settings;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.accounts.settings.IncomExpendSettingsBean;
import com.mkjcstock.bean.invoice.InvoiceSerialNoBean;
import com.mkjcstock.dao.connection.basedao.BaseDAO;
import com.mkjcstock.exception.DatabaseConnectionException;

public class IncomdExpenSettings extends BaseDAO {

	private static final Logger log = LogManager.getLogger(IncomdExpenSettings.class);

	public IncomExpendSettingsBean getIncomeExpenseDetl(Connection con, IncomExpendSettingsBean bb) {
		IncomExpendSettingsBean bean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "select inexid from incexpensetngs where type=? and category=?";
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, bb.getType());
			ps.setString(2, bb.getCategory());
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = new IncomExpendSettingsBean();
				bean.setInexid(rs.getString("inexid"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			close(rs);
			close(ps);
		}
		return bean;
	}

	public IncomExpendSettingsBean addIncomeExpenseDetails(Connection con, IncomExpendSettingsBean bb)
			throws SQLException {
		IncomExpendSettingsBean createdBean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "insert into incexpensetngs(type,category,username,description,status,createdat)"
				+ " values(?,?,?,?,?,now())";
		try {
			log.info("IncomdExpenSettings : expense Insert started");
			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, bb.getType());
			ps.setString(2, bb.getCategory());
			ps.setString(3, bb.getUsername());
			ps.setString(4, bb.getDescription());
			ps.setString(5, bb.getStatus());
			int rows = ps.executeUpdate();
			if (rows > 0) {
				createdBean = bb;
				rs = ps.getGeneratedKeys();
				if (rs.next()) {
					createdBean.setInexid(rs.getString(1));
					log.info("Generated inexid : {}", createdBean.getInexid());
					System.out.println("already attached Inexid id is: " + createdBean.getInexid());
				}
			}
		} catch (SQLException e) {
			log.error("Exception in inexid attachment. create()", e);
			throw e;
		} finally {
			close(rs);
			close(ps);
			log.info("IncomdExpenSettings : Insert completed");
		}
		return createdBean;
	}

	public List<IncomExpendSettingsBean> getAllAccountTypeList(Connection con, IncomExpendSettingsBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<IncomExpendSettingsBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
				"select inexid,type,category,description,status,username,createdat from incexpensetngs");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();

		if (bb != null) {
			if (bb.getInexid() != null && !bb.getInexid().isEmpty()) {
				conditions.add("inexid = ?");
				parameters.add(bb.getInexid());
			}
			if (bb.getType() != null && !bb.getType().isEmpty()) {
				conditions.add("type = ?");
				parameters.add(bb.getType());
			}
			if (bb.getCategory() != null && !bb.getCategory().isEmpty()) {
				conditions.add("category= ?");
				parameters.add(bb.getCategory());
			}
			if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
				conditions.add("status = ?");
				parameters.add(bb.getStatus());
			}
		}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions));
		}
		sqlBuilder.append(" GROUP BY type,inexid,category,status ");
		try {
			ps = con.prepareStatement(sqlBuilder.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				IncomExpendSettingsBean currentBb = new IncomExpendSettingsBean();
				currentBb.setInexid(rs.getString("inexid"));
				currentBb.setType(rs.getString("type"));
				currentBb.setCategory(rs.getString("category"));
				currentBb.setDescription(rs.getString("description"));
				currentBb.setStatus(rs.getString("status"));
				currentBb.setUsername(rs.getString("username"));
				currentBb.setCreatedat(rs.getString("createdat"));
				baseClasses.add(currentBb);
			}
		} catch (SQLException e) {
			log.error("Error retrieving Accounts settings: " + e.getMessage());
		} finally {
			close(rs);
			close(ps);
		}
		return baseClasses;
	}

	public boolean updateIncomandExpenseDetails(Connection con, IncomExpendSettingsBean beanValue) {
		PreparedStatement psInvoice = null;
		PreparedStatement psGst = null;
		PreparedStatement psHsn = null;
		String inexid = null;
		try {
			if (beanValue != null) {
				inexid = beanValue.getInexid();
			}
			log.debug("DAO starting comprehensive isolated update sequence for inexid: {}", inexid);
			String updateInvoiceQuery = "UPDATE incexpensetngs SET category = ?, description = ?, status = ? WHERE inexid = ?";
			psInvoice = con.prepareStatement(updateInvoiceQuery);
			psInvoice.setString(1, beanValue.getCategory());
			psInvoice.setString(2, beanValue.getDescription());
			psInvoice.setString(3, beanValue.getStatus());
			psInvoice.setString(4, beanValue.getInexid());
			int invoiceCount = psInvoice.executeUpdate();
			return (invoiceCount > 0);
		} catch (Exception e) {
			log.error("Fatal transaction execution exception encountered inside batch table update loop for inexid: {}",
					inexid, e);
			return false;
		} finally {
			close(psInvoice);
			close(psGst);
			close(psHsn);
		}
	}

	public boolean deleteIncomExpenseDetl(Connection con, IncomExpendSettingsBean sb) {
		boolean deletionSuccessful = false;
		String inexid = sb.getInexid();
		if (inexid == null || inexid.trim().isEmpty()) {
			log.warn(
					"DAO: Attempt to delete Account Income and expense Details with null or empty ID. Returning false.");
			return false;
		}
		try (PreparedStatement ps = con.prepareStatement("DELETE FROM incexpensetngs WHERE inexid = ?")) {
			long parsedId = Long.parseLong(inexid.trim());
			ps.setLong(1, parsedId);
			log.debug("DAO: Executing delete for Account Income and expense Details. ID: {}", inexid);
			int rowsAffected = ps.executeUpdate();
			if (rowsAffected > 0) {
				deletionSuccessful = true;
				log.info("DAO: Successfully deleted Account Income and expense Details. ID: {}, Rows Affected: {}",
						inexid, rowsAffected);
			} else {
				log.warn("DAO: No Account Income and expense Details found for deletion. ID: {}", inexid);
			}
		} catch (NumberFormatException e) {
			log.error("DAO: Invalid Account Income and expense Details ID format. ID: {}", inexid, e);
		} catch (SQLException e) {
			log.error("DAO: Database error while deleting Account Income and expense Details. ID: {}", inexid, e);
			throw new DatabaseConnectionException(
					"Database error occurred while deleting Account Income and expense Details for ID: " + inexid, e);
		} catch (Exception e) {
			log.error("DAO: Unexpected error while deleting Account Income and expense Details. ID: {}", inexid, e);
		}
		return deletionSuccessful;
	}
}