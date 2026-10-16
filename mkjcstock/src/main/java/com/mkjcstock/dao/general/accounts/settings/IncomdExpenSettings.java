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
import com.mkjcstock.dao.connection.basedao.BaseDAO;
import com.mkjcstock.exception.DatabaseConnectionException;
import com.mkjcstock.utility.nullables.CommonUtils;
import com.mkjcstock.utility.nullables.JdbcUtils;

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

	public IncomExpendSettingsBean getInvoiceExpenseDetails(Connection con, IncomExpendSettingsBean bb) {
		IncomExpendSettingsBean bean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "select invexid from invoiceexpenses where qureid=? and inexid=?";
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, bb.getQureid());
			ps.setString(2, bb.getInexid());
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = new IncomExpendSettingsBean();
				bean.setInvexid(rs.getString("invexid"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			close(rs);
			close(ps);
		}
		return bean;
	}

	public IncomExpendSettingsBean addInvoiceExpenseDetails(Connection con, IncomExpendSettingsBean bb)
			throws SQLException {
		IncomExpendSettingsBean createdBean = new IncomExpendSettingsBean();
		PreparedStatement ps = null;
		PreparedStatement ps1 = null;
		ResultSet rs = null;
		ResultSet rs1 = null;
		String sqlquery = "select invfaid from invfileattach where qureid=?";
		ps1 = con.prepareStatement(sqlquery);
		ps1.setString(1, bb.getQureid());
		rs1 = ps1.executeQuery();
		if (rs1.next()) {
			createdBean.setInvfaid(rs1.getString("invfaid"));
		}
		String sql = "insert into invoiceexpenses(acadid,depid,qureid,invfaid,inexid,"
				+ "expensecategory,vehicletype,gst,filename,unit,quantity,totalamount,weight,"
				+ "username,description,status,createdat)"
				+ " values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now())";
		try {
			log.info("Invoice Expense Settings : expense Insert started");
			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, bb.getAcadid());
			ps.setString(2, bb.getDepid());
			ps.setString(3, bb.getQureid());
			ps.setString(4, createdBean.getInvfaid());
			ps.setString(5, bb.getInexid());
			ps.setString(6, bb.getExpensecategory());
			ps.setString(7, bb.getVehicletype());
			ps.setString(8, bb.getGst());
			ps.setString(9, bb.getFilename());
			ps.setString(10, bb.getUnit());
			ps.setString(11, bb.getQuantity());
			ps.setString(12, bb.getGrandtotalamount());
			ps.setString(13, bb.getWeight());
			ps.setString(14, bb.getUsername());
			ps.setString(15, bb.getDescription());
			ps.setString(16, bb.getStatus());
			
			int rows = ps.executeUpdate();
			if (rows > 0) {
				createdBean = bb;
				rs = ps.getGeneratedKeys();
				if (rs.next()) {
					createdBean.setInvexid(rs.getString(1));
					log.info("Generated invexid : {}", createdBean.getInvexid());
					System.out.println("already attached Invexid id is: " + createdBean.getInvexid());
				}
			}
		} catch (SQLException e) {
			log.error("Exception in invexid attachment. create()", e);
			throw e;
		} finally {
			close(rs);
			close(ps);
			log.info("Income Expense Settings : Insert completed");
		}
		return createdBean;
	}

	public List<IncomExpendSettingsBean> getAllInvoiceExpenseDetailsList(
	        Connection con, IncomExpendSettingsBean bb) {
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    List<IncomExpendSettingsBean> baseClasses = new ArrayList<>();
	    StringBuilder sqlBuilder = new StringBuilder(
	            "SELECT "
	                    + "ie.invexid, "
	                    + "ie.acadid, "
	                    + "ie.depid, "
	                    + "ie.qureid, "
	                    + "ie.invfaid, "
	                    + "ie.inexid, "
	                    + "ie.expensecategory AS category, "
	                    + "ie.totalamount AS expenseamt, "
	                    + "ie.description AS ie_description, "
	                    + "ie.status AS ie_status, "
	                    + "ie.username, "
	                    + "ie.createdat, "
	                    + "ay.academicyear, "
	                    + "ay.description AS ay_description, "
	                    + "ay.status AS ay_status, "
	                    + "dt.departmentname AS department_type "
	                    + "FROM invoiceexpenses ie "
	                    + "LEFT JOIN academicyear ay "
	                    + "ON ie.acadid = ay.acadid "
	                    + "LEFT JOIN departmenttype dt "
	                    + "ON ie.depid = dt.depid "
	                    + "LEFT JOIN incexpensetngs ixs "
	                    + "ON ixs.inexid = ie.inexid "
	    );
	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();
	    if (bb != null) {
	        if (bb.getInexid() != null && !bb.getInexid().isEmpty()) {
	            conditions.add("ie.inexid = ?");
	            parameters.add(bb.getInexid());
	        }
	        if (bb.getType() != null && !bb.getType().isEmpty()) {
	            conditions.add("dt.type = ?");
	            parameters.add(bb.getType());
	        }
	        if (bb.getCategory() != null && !bb.getCategory().isEmpty()) {
	            conditions.add("ie.expensecategory = ?");
	            parameters.add(bb.getCategory());
	        }
	        if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
	            conditions.add("ie.status = ?");
	            parameters.add(bb.getStatus());
	        }
	        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	            conditions.add("ie.qureid = ?");
	            parameters.add(bb.getQureid());
	        }
	    }
	    if (!conditions.isEmpty()) {
	        sqlBuilder.append(" WHERE ")
	                  .append(String.join(" AND ", conditions));
	    }
	    sqlBuilder.append(" ORDER BY ie.createdat DESC");
	    try {
	        ps = con.prepareStatement(sqlBuilder.toString());
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        rs = ps.executeQuery();
	        while (rs.next()) {
	            IncomExpendSettingsBean currentBb =new IncomExpendSettingsBean();
	            currentBb.setInvexid(rs.getString("invexid"));
	            currentBb.setInexid(rs.getString("inexid"));
	            currentBb.setCategory(rs.getString("category"));
	            currentBb.setDescription(rs.getString("ie_description"));
	            currentBb.setStatus(rs.getString("ie_status"));
	            currentBb.setUsername(rs.getString("username"));
	            currentBb.setCreatedat(rs.getString("createdat"));
	            currentBb.setDepartment(rs.getString("department_type"));
	            currentBb.setAcademicyear(rs.getString("academicyear"));
	            currentBb.setExpenseamt(rs.getString("expenseamt"));
	            baseClasses.add(currentBb);
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving Accounts settings with joins: "+ e.getMessage(),e);
	    } finally {
	        close(rs);
	        close(ps);
	    }
	    return baseClasses;
	}


	public boolean updateInvoiceExpense(Connection con, IncomExpendSettingsBean beanValue) {
		PreparedStatement ps = null;
		String propId = null;

		try {
			if (beanValue != null) {
				propId = beanValue.getInvexid();
			}
			log.debug("DAO starting update sequence for single invoice expense: {}", propId);

			// Target query updating only the target text specification column matching the
			// primary key
			String updateQuery = "UPDATE invoiceexpenses SET expensamt = ? " + "WHERE invexid = ?";

			ps = con.prepareStatement(updateQuery);

			ps.setString(1, beanValue.getExpenseamt());
			ps.setString(2, propId);

			log.trace("Executing single row specification prepared statement update for invoice expense {}", propId);
			int count = ps.executeUpdate();

			if (count > 0) {
				log.info("Invoice expense updated successfully. Rows modified: {}", count, propId);
				return true;
			} else {
				log.warn("No item specification row was targeted or found matching criteria for invoice expense {}",
						propId);
				return false;
			}
		} catch (Exception e) {
			log.error("Fatal transaction execution exception encountered while updating item specification.", propId,
					e);
			return false;
		} finally {
			// Keeps consistency with your custom resource release pattern wrapper
			close(ps);
		}
	}

	public boolean deleteInvExpenseDetl(Connection con, IncomExpendSettingsBean sb) {
		boolean deletionSuccessful = false;
		String invexid = sb.getInvexid();
		if (invexid == null || invexid.trim().isEmpty()) {
			log.warn("DAO: Attempt to delete Account Invoice expense Details with null or empty ID. Returning false.");
			return false;
		}
		try (PreparedStatement ps = con.prepareStatement("delete from invoiceexpenses WHERE invexid = ?")) {
			long parsedId = Long.parseLong(invexid.trim());
			ps.setLong(1, parsedId);
			log.debug("DAO: Executing delete for Invoice expense Details. ID: {}", invexid);
			int rowsAffected = ps.executeUpdate();
			if (rowsAffected > 0) {
				deletionSuccessful = true;
				log.info("DAO: Successfully deleted Invoice expense Details. ID: {}, Rows Affected: {}", invexid,
						rowsAffected);
			} else {
				log.warn("DAO: No Invoice expense Details found for deletion. ID: {}", invexid);
			}
		} catch (NumberFormatException e) {
			log.error("DAO: Invalid Invoice expense Details ID format. ID: {}", invexid, e);
		} catch (SQLException e) {
			log.error("DAO: Database error while deleting Invoice expense Details. ID: {}", invexid, e);
			throw new DatabaseConnectionException(
					"Database error occurred while deleting Invoice expense Details for ID: " + invexid, e);
		} catch (Exception e) {
			log.error("DAO: Unexpected error while deleting Invoice expense Details. ID: {}", invexid, e);
		}
		return deletionSuccessful;
	}

	

	public List<IncomExpendSettingsBean> getVdrInvoiceDetails(Connection con, IncomExpendSettingsBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<IncomExpendSettingsBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("SELECT " + "vp.businessname AS businessname, "
				+ "ifa.invfaid AS invfaid, " + "ifa.invoiceno AS mkjcInvoiceNo, " + "ifa.filename AS filename, "
				+ "ifa.username AS username, " + "vi.invdate AS invdate, " + "vi.grandtotamt AS grandtotamt, "
				+ "vi.invno AS invoiceNo, " + "vi.invqty AS invqty " + "FROM invfileattach ifa "
				+ "INNER JOIN vdrinvinfos vi ON vi.qureid = ifa.qureid "
				+ "INNER JOIN vendorprofile vp ON vp.vdrid = ifa.vdrid ");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (CommonUtils.hasValue(bb.getAcadid())) {
				conditions.add("ifa.acadid = ?");
				parameters.add(bb.getAcadid());
			}

			if (CommonUtils.hasValue(bb.getDepid())) {
				conditions.add("ifa.depid = ?");
				parameters.add(bb.getDepid());
			}

			if (CommonUtils.hasValue(bb.getQureid())) {
				conditions.add("ifa.qureid = ?");
				parameters.add(bb.getQureid());
			}

			if (CommonUtils.hasValue(bb.getVdrid())) {
				conditions.add("ifa.vdrid = ?");
				parameters.add(bb.getVdrid());
			}
		}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" where ").append(String.join(" and ", conditions));
		}
		try {
			ps = con.prepareStatement(sqlBuilder.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				IncomExpendSettingsBean currentBb = new IncomExpendSettingsBean();
				currentBb.setFilename(JdbcUtils.getString(rs, "filename"));
				currentBb.setMkjcinvoiceno(JdbcUtils.getString(rs, "mkjcInvoiceNo"));
				currentBb.setInvoiceno(JdbcUtils.getString(rs, "invoiceNo"));
				currentBb.setInvfaid(JdbcUtils.getString(rs, "invfaid"));
				currentBb.setUsername(JdbcUtils.getString(rs, "username"));
				currentBb.setBusinessname(JdbcUtils.getString(rs, "businessname"));
				currentBb.setInvdate(JdbcUtils.getString(rs, "invdate"));
				currentBb.setGrdtotamt(String.valueOf(JdbcUtils.getDouble(rs, "grandtotamt")));
				currentBb.setInvqty(JdbcUtils.getString(rs, "invqty"));
				baseClasses.add(currentBb);
			}
		} catch (SQLException e) {
			log.error("Error retrieving invoice attachment Details: " + e.getMessage());
		} finally {
			close(rs);
			close(ps);
		}
		return baseClasses;
	}
	
	public IncomExpendSettingsBean getGenItemModelImageDetails(
	        Connection con, IncomExpendSettingsBean bb) throws SQLException {

	    IncomExpendSettingsBean bean = null;

	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    String sql =
	            "SELECT " +
	            "    (SELECT MAX(invid) " +
	            "     FROM invoicedetails " +
	            "     WHERE acadid = ? " +
	            "       AND depid = ? " +
	            "       AND qureid = ? " +
	            "       AND genitemid = ?) AS invid, " +

	            "    ps.gitpid, " +
	            "    ps.prosid " +

	            "FROM propertysetup ps " +
	            "INNER JOIN genericitemproperties gip " +
	            "        ON gip.gitpid = ps.gitpid " +
	            "WHERE ps.genitemid = ? " +
	            "  AND LOWER(TRIM(gip.propertyname)) = 'PHOTO' " +
	            "LIMIT 1";

	    try {

	        ps = con.prepareStatement(sql);

	        // invoicedetails
	        ps.setString(1, bb.getAcadid());
	        ps.setString(2, bb.getDepid());
	        ps.setString(3, bb.getQureid());
	        ps.setString(4, bb.getGenitemid());

	        // propertysetup
	        ps.setString(5, bb.getGenitemid());

	        rs = ps.executeQuery();

	        if (rs.next()) {

	            bean = new IncomExpendSettingsBean();

	            bean.setAcadid(bb.getAcadid());
	            bean.setDepid(bb.getDepid());
	            bean.setQureid(bb.getQureid());
	            bean.setGenitemid(bb.getGenitemid());

	            bean.setInvid(rs.getString("invid"));
	            bean.setGitpid(rs.getString("gitpid"));
	            bean.setProsid(rs.getString("prosid"));
	        }
	    } catch (SQLException e) {
	        log.error(
	            "Error getting Generic Item Model Image details. " +
	            "acadid=" + bb.getAcadid() +
	            ", depid=" + bb.getDepid() +
	            ", qureid=" + bb.getQureid() +
	            ", genitemid=" + bb.getGenitemid(),
	            e
	        );
	        throw e;
	    } finally {
	        close(rs);
	        close(ps);
	    }
	    return bean;
	}
	public boolean isGenItemModelImageExists(Connection con,
	        IncomExpendSettingsBean bb) throws SQLException {
	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    String sql =
	            "SELECT 1 " +
	            "FROM genitemmodelimages " +
	            "WHERE acadid = ? " +
	            "  AND depid = ? " +
	            "  AND qureid = ? " +
	            "  AND genitemid = ? " +
	            "LIMIT 1";
	    try {
	        ps = con.prepareStatement(sql);
	        ps.setString(1, bb.getAcadid());
	        ps.setString(2, bb.getDepid());
	        ps.setString(3, bb.getQureid());
	        ps.setString(4, bb.getGenitemid());
	        rs = ps.executeQuery();
	        return rs.next();
	    } finally {
	        close(rs);
	        close(ps);
	    }
	}
		
	public IncomExpendSettingsBean createGenItmMdlImg(Connection con, IncomExpendSettingsBean bb) throws SQLException {
		IncomExpendSettingsBean createdBean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "INSERT INTO genitemmodelimages (acadid, depid, qureid,"
				+ " genitemid, gitpid, prosid, invid,"
				+ " filename, description, status, username, createdat) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";
		try {
			log.info("Income Expense Settings : Generic Item Model Images Insert started");
			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, bb.getAcadid());
			ps.setString(2, bb.getDepid());
			ps.setString(3, bb.getQureid());
			ps.setString(4, bb.getGenitemid());
			if (bb.getGitpid() == null || bb.getGitpid().trim().isEmpty()) {
				ps.setNull(5, java.sql.Types.INTEGER);
			} else {
				ps.setString(5, bb.getGitpid());
			}
			if (bb.getProsid() == null || bb.getProsid().trim().isEmpty()) {
				ps.setNull(6, java.sql.Types.INTEGER);
			} else {
				ps.setString(6, bb.getProsid());
			}
			if (bb.getInvid() == null || bb.getInvid().trim().isEmpty()) {
				ps.setNull(7, java.sql.Types.BIGINT);
			} else {
				ps.setString(7, bb.getInvid());
			}
			ps.setString(8, bb.getFilename());
			ps.setString(9, bb.getDescription());
			ps.setString(10, bb.getStatus());
			ps.setString(11, bb.getUsername());
			int rows = ps.executeUpdate();
			if (rows > 0) {
				createdBean = bb;
				rs = ps.getGeneratedKeys();
				if (rs.next()) {
					createdBean.setItmmdlimgid(rs.getString(1));
					log.info("Generated Itmmdlimgid : {}", createdBean.getItmmdlimgid());
				}
			}
		} catch (SQLException e) {
			log.error("Exception in Generic Item Model Image Attachment.create()", e);
			throw e;
		} finally {
			close(rs);
			close(ps);
			log.info("IncomdExpenSettings : genitemmodelimages insert completed");
		}
		return createdBean;
	}
	
	public boolean deleteGenItmMdlImg(
	        Connection con,
	        String itmmdlimgid) throws SQLException {

	    PreparedStatement ps = null;

	    String sql =
	            "DELETE FROM genitemmodelimages " +
	            "WHERE itmmdlimgid = ?";

	    try {

	        log.info(
	            "IncomExpenSettings : genitemmodelimages delete started. " +
	            "itmmdlimgid={}",
	            itmmdlimgid
	        );

	        ps = con.prepareStatement(sql);

	        ps.setString(1, itmmdlimgid);

	        int rows = ps.executeUpdate();

	        log.info(
	            "genitemmodelimages delete completed. " +
	            "itmmdlimgid={}, rows={}",
	            itmmdlimgid,
	            rows
	        );

	        return rows > 0;

	    } catch (SQLException e) {

	        log.error(
	            "Exception while deleting Generic Item Model Image. " +
	            "itmmdlimgid=" + itmmdlimgid,
	            e
	        );

	        throw e;

	    } finally {

	        close(ps);
	    }
	}
	
	public IncomExpendSettingsBean getGenItemModelImageById(
	        Connection con,
	        String itmmdlimgid) throws SQLException {

	    IncomExpendSettingsBean bean = null;

	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    String sql =
	            "SELECT itmmdlimgid, acadid, depid, qureid, genitemid, " +
	            "gitpid, prosid, invid, filename, description, status, " +
	            "username, createdat " +
	            "FROM genitemmodelimages " +
	            "WHERE itmmdlimgid = ?";
	    try {
	        log.info(
	            "Getting Generic Item Model Image details. " +
	            "itmmdlimgid={}",
	            itmmdlimgid
	        );
	        ps = con.prepareStatement(sql);

	        ps.setString(1, itmmdlimgid);

	        rs = ps.executeQuery();

	        if (rs.next()) {

	            bean = new IncomExpendSettingsBean();

	            bean.setItmmdlimgid(
	                rs.getString("itmmdlimgid")
	            );

	            bean.setAcadid(
	                rs.getString("acadid")
	            );

	            bean.setDepid(
	                rs.getString("depid")
	            );

	            bean.setQureid(
	                rs.getString("qureid")
	            );

	            bean.setGenitemid(
	                rs.getString("genitemid")
	            );

	            bean.setGitpid(
	                rs.getString("gitpid")
	            );

	            bean.setProsid(
	                rs.getString("prosid")
	            );

	            bean.setInvid(
	                rs.getString("invid")
	            );

	            bean.setFilename(
	                rs.getString("filename")
	            );

	            bean.setDescription(
	                rs.getString("description")
	            );

	            bean.setStatus(
	                rs.getString("status")
	            );

	            bean.setUsername(
	                rs.getString("username")
	            );
	        }

	    } catch (SQLException e) {

	        log.error(
	            "Error getting Generic Item Model Image details. " +
	            "itmmdlimgid : " + itmmdlimgid,
	            e
	        );

	        throw e;

	    } finally {

	        close(rs);
	        close(ps);
	    }

	    return bean;
	}
	
	public boolean deleteActionGenItmMdlImg(
	        Connection con,
	        String itmmdlimgid) throws SQLException {

	    PreparedStatement ps = null;

	    String sql =
	            "DELETE FROM genitemmodelimages " +
	            "WHERE itmmdlimgid = ?";

	    try {

	        log.info(
	            "IncomExpenSettings : genitemmodelimages delete started. " +
	            "itmmdlimgid={}",
	            itmmdlimgid
	        );

	        ps = con.prepareStatement(sql);

	        ps.setString(1, itmmdlimgid);

	        int rows = ps.executeUpdate();

	        log.info(
	            "genitemmodelimages delete completed. " +
	            "itmmdlimgid={}, rows={}",
	            itmmdlimgid,
	            rows
	        );

	        return rows > 0;

	    } catch (SQLException e) {

	        log.error(
	            "Exception in deleting Generic Item Model Image. " +
	            "itmmdlimgid : " + itmmdlimgid,
	            e
	        );

	        throw e;

	    } finally {

	        close(ps);
	    }
	}
	
	public List<IncomExpendSettingsBean> getGenItemModelImagesList(Connection con, IncomExpendSettingsBean bb) {
	    	    
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    List<IncomExpendSettingsBean> list = new ArrayList<>();
	    
	    StringBuilder sqlBuilder = new StringBuilder("SELECT gim.itmmdlimgid, gim.qureid, gim.filename, gim.description, "
	            + "gim.status, gim.username, gim.createdat, gi.genitem, gip.propertyname,gim.itemcode, "
	            + "brand_gip.propertyname AS brand_property, brand_vip.propvalue AS brand_value "
	            + "FROM genitemmodelimages gim INNER JOIN genericitem gi ON gi.genitemid = gim.genitemid "
	            + "INNER JOIN genericitemproperties gip ON gip.gitpid = gim.gitpid "
	            + "LEFT JOIN genericitemproperties brand_gip ON brand_gip.propertyname = 'BRAND NAME' "
	            + "LEFT JOIN vdrinvitemproperties brand_vip "
	            + " ON brand_vip.invid = gim.invid AND brand_vip.genitemid = gi.genitemid "
	            + " AND brand_vip.gitpid = brand_gip.gitpid ");
	            
	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();
	    if (bb != null) {
	        if (bb.getAcadid() != null && !bb.getAcadid().trim().isEmpty()) {
	            conditions.add("gim.acadid = ?");
	            parameters.add(bb.getAcadid());
	        }
	        if (bb.getDepid() != null && !bb.getDepid().trim().isEmpty()) {
	            conditions.add("gim.depid = ?");
	            parameters.add(bb.getDepid());
	        }
	        if (bb.getQureid() != null && !bb.getQureid().trim().isEmpty()) {
	            conditions.add("gim.qureid = ?");
	            parameters.add(bb.getQureid());
	        }
	        if (bb.getGenitemid() != null && !bb.getGenitemid().trim().isEmpty()) {
	            conditions.add("gi.genitemid = ?");
	            parameters.add(bb.getGenitemid());
	        }
	        
	    }
	    if (!conditions.isEmpty()) {
	        sqlBuilder.append(" WHERE ");
	        sqlBuilder.append(String.join(" AND ", conditions));
	    }
	    try {
	        ps = con.prepareStatement(sqlBuilder.toString());
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        rs = ps.executeQuery();
	        while (rs.next()) {
	            IncomExpendSettingsBean bean = new IncomExpendSettingsBean();
	                      
	            bean.setItmmdlimgid(rs.getString("itmmdlimgid"));
	            bean.setFilename(rs.getString("filename"));
	            bean.setGenitemname(rs.getString("genitem"));
	            bean.setBrandname(rs.getString("brand_property")); 
	            bean.setBrandvalue(rs.getString("brand_value"));   
	            bean.setItemcode(rs.getString("gim.itemcode"));
	            list.add(bean);
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving vendor price list quote details", e);
	    } finally {
	        close(rs);
	        close(ps);
	    }
	    return list;
	}

	
public List<IncomExpendSettingsBean> getGenItemSpecModelImagesList(Connection con, IncomExpendSettingsBean bb) {
	       
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    List<IncomExpendSettingsBean> list = new ArrayList<>();
	    
	    StringBuilder sqlBuilder = new StringBuilder(
	    	    "SELECT " +
	    	    "    gim.itmpropmdlimgid, " +
	    	    "    vip.qureid, gim.itemcode," +
	    	    "    gim.filename, " +
	    	    "    gim.description, " +
	    	    "    gim.status, " +
	    	    "    gim.username, " +
	    	    "    gim.createdat, " +
	    	    "    gi.genitem, " +
	    	    "    gip.propertyname, " +
	    	    "    vip.propvalue AS property_value, " +
	    	    "    COALESCE(gim.filename, 'Not Available') AS image_filename " +

	    	    "FROM vdrinvitemproperties vip " +

	    	    "INNER JOIN genericitem gi " +
	    	    "    ON gi.genitemid = vip.genitemid " +

	    	    "INNER JOIN genericitemproperties gip " +
	    	    "    ON gip.gitpid = vip.gitpid " +

	    	    "LEFT JOIN genitemspecmodelimages gim " +
	    	    "    ON gim.invitpropid = vip.invitpropid " +
	    	    "    AND gim.invid = vip.invid " +
	    	    "    AND gim.qureid = vip.qureid " +
	    	    "    AND gim.genitemid = vip.genitemid " +
	    	    "    AND gim.gitpid = vip.gitpid "
	    	);
	            
	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();
	    if (bb != null) {
	        if (bb.getAcadid() != null && !bb.getAcadid().trim().isEmpty()) {
	            conditions.add("gim.acadid = ?");
	            parameters.add(bb.getAcadid());
	        }
	        if (bb.getDepid() != null && !bb.getDepid().trim().isEmpty()) {
	            conditions.add("gim.depid = ?");
	            parameters.add(bb.getDepid());
	        }
	        if (bb.getQureid() != null && !bb.getQureid().trim().isEmpty()) {
	            conditions.add("gim.qureid = ?");
	            parameters.add(bb.getQureid());
	        }
	        if (bb.getGenitemid() != null && !bb.getGenitemid().trim().isEmpty()) {
	            conditions.add("vip.genitemid = ?");
	            parameters.add(bb.getGenitemid());
	        }
	        if (bb.getGitpid() != null && !bb.getGitpid().trim().isEmpty()) {
	            conditions.add("vip.gitpid = ?");
	            parameters.add(bb.getGitpid());
	        }
	    }
	    if (!conditions.isEmpty()) {
	        sqlBuilder.append(" WHERE ");
	        sqlBuilder.append(String.join(" AND ", conditions));
	    }
	    try {
	        ps = con.prepareStatement(sqlBuilder.toString());
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        rs = ps.executeQuery();
	        while (rs.next()) {
	            IncomExpendSettingsBean bean = new IncomExpendSettingsBean();
	            bean.setItmpropmdlimgid(rs.getString("itmpropmdlimgid"));
	            bean.setFilename(rs.getString("filename"));
	            bean.setGenitemname(rs.getString("genitem"));
	            bean.setBrandname(rs.getString("gip.propertyname")); 
	            bean.setBrandvalue(rs.getString("property_value"));
	            bean.setItemcode(rs.getString("gim.itemcode"));
	            list.add(bean);
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving vendor price list quote details", e);
	    } finally {
	        close(rs);
	        close(ps);
	    }
	    return list;
	}
	
	public IncomExpendSettingsBean createGenItmSpecMdlImg(Connection con, IncomExpendSettingsBean bb) throws SQLException {
		IncomExpendSettingsBean createdBean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "INSERT INTO genitemspecmodelimages (acadid, depid, qureid, genitemid, gitpid, prosid, invid, "
				+ " qupripid,invitpropid,itspecinvid,filename, description, status, username, createdat) "
				+ "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,NOW())";
		try {
			log.info("Generic item speification model images insert started");
			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, bb.getAcadid());
			ps.setString(2, bb.getDepid());
			ps.setString(3, bb.getQureid());
			ps.setString(4, bb.getGenitemid());
			ps.setString(5, bb.getGitpid());
			ps.setString(6, bb.getProsid());
			ps.setString(7, bb.getInvid());
			ps.setString(8, bb.getQupripid());
			ps.setString(9, bb.getInvitpropid());
			ps.setString(10, bb.getItspecinvid());
			ps.setString(11, bb.getFilename());
			ps.setString(12, bb.getDescription());
			ps.setString(13, bb.getStatus());
			ps.setString(14, bb.getUsername());
			int rows = ps.executeUpdate();
			if (rows > 0) {
				createdBean = bb;
				rs = ps.getGeneratedKeys();
				if (rs.next()) {
					createdBean.setItmpropmdlimgid(rs.getString(1));
					log.info("Generated Itmpropmdlimgid : {}", createdBean.getItmpropmdlimgid());
				}
			}
		} catch (SQLException e) {
			log.error("Exception in Generic Item Specifics Model Image Attachment", e);
			throw e;
		} finally {
			close(rs);
			close(ps);
			log.info("Generic item specific model images insert completed");
		}
		return createdBean;
	}

	public boolean isGenItemSpecModelImageExists(Connection con,
	        IncomExpendSettingsBean bb) throws SQLException {
	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    String sql =
	            "SELECT 1 " +
	            "FROM genitemmodelimages " +
	            "WHERE acadid = ? " +
	            "  AND depid = ? " +
	            "  AND qureid = ? " +
	            "  AND genitemid = ? " +
	            "LIMIT 1";
	    try {
	        ps = con.prepareStatement(sql);
	        ps.setString(1, bb.getAcadid());
	        ps.setString(2, bb.getDepid());
	        ps.setString(3, bb.getQureid());
	        ps.setString(4, bb.getGenitemid());
	        rs = ps.executeQuery();
	        return rs.next();
	    } finally {
	        close(rs);
	        close(ps);
	    }
	}
	
	public boolean isGenItemSpecModelImageCheckalreadyExistsorNot(Connection con,
	        IncomExpendSettingsBean bb) throws SQLException {
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    String sql =
	            "SELECT 1 " +
	            "FROM genitemspecmodelimages " +
	            "WHERE acadid = ? " +
	            "  AND depid = ? " +
	            "  AND qureid = ? " +
	            "  AND genitemid = ? "
	            + "and gitpid=? "
	            + "and invitpropid=? "
	            + "and qupripid=? "
	            + "LIMIT 1";
	    try {
	        ps = con.prepareStatement(sql);
	        ps.setString(1, bb.getAcadid());
	        ps.setString(2, bb.getDepid());
	        ps.setString(3, bb.getQureid());
	        ps.setString(4, bb.getGenitemid());
	        ps.setString(5, bb.getGitpid());
	        ps.setString(6, bb.getInvitpropid());
	        ps.setString(7, bb.getQupripid());
   
	        rs = ps.executeQuery();
	        return rs.next();
	    } finally {
	        close(rs);
	        close(ps);
	    }
	}
	
	public boolean deleteGenItmSpecMdlImg(
	        Connection con,
	        String itmpropmdlimgid) throws SQLException {
	    PreparedStatement ps = null;
	    String sql =
	            "DELETE FROM genitemspecmodelimages " +
	            "WHERE itmpropmdlimgid = ?";
	    try {
	        log.info(
	            "IncomExpenSettings : genitemspecmodelimages delete started. " +
	            "itmpropmdlimgid={}",
	            itmpropmdlimgid
	        );
	        ps = con.prepareStatement(sql);
	        ps.setString(1, itmpropmdlimgid);
	        int rows = ps.executeUpdate();
	        log.info(
	            "genitemspecmodelimages delete completed. " +
	            "itmpropmdlimgid={}, rows={}",
	            itmpropmdlimgid,
	            rows
	        );
	        return rows > 0;
	    } catch (SQLException e) {
	        log.error(
	            "Exception while deleting Generic Item Model Image. " +
	            "itmpropmdlimgid=" + itmpropmdlimgid,
	            e
	        );
	        throw e;
	    } finally {
	        close(ps);
	    }
	}
	
	public String updateDiffItemCode(Connection con, IncomExpendSettingsBean beanValue) {

	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    String propId = null;

	    try {
	        if (beanValue == null) {
	            return "INVALID_REQUEST";
	        }

	        propId = beanValue.getItmmdlimgid();
	        String pageItemCode = beanValue.getItemcode();

	        log.debug("Starting item code validation. itmmdlimgid: {}, pageItemCode: {}",
	                propId, pageItemCode);

	        /*
	         * 1. Get genitemid, filename and existing itemcode
	         *    from genitemmodelimages
	         *
	         * 2. Get itemcode from genericitem
	         */
	        String selectQuery =
	                "SELECT gim.genitemid, " +
	                "       gim.filename, " +
	                "       gim.itemcode AS image_itemcode, " +
	                "       gi.itemcode AS generic_itemcode " +
	                "FROM genitemmodelimages gim " +
	                "LEFT JOIN genericitem gi ON gim.genitemid = gi.genitemid " +
	                "WHERE gim.itmmdlimgid = ?";

	        ps = con.prepareStatement(selectQuery);
	        ps.setString(1, propId);

	        rs = ps.executeQuery();

	        if (!rs.next()) {
	            log.warn("No genitemmodelimages record found for itmmdlimgid: {}", propId);
	            return "RECORD_NOT_FOUND";
	        }

	        int genitemId = rs.getInt("genitemid");
	        String filename = rs.getString("filename");
	        String genericItemCode = rs.getString("generic_itemcode");

	        log.debug(
	                "Validation data - itmmdlimgid: {}, genitemid: {}, filename: {}, genericItemCode: {}",
	                propId, genitemId, filename, genericItemCode
	        );

	        /*
	         * 3. Check genericitem.itemcode
	         */
	        if (genericItemCode == null || genericItemCode.trim().isEmpty()) {

	            log.warn(
	                    "Generic item code is not available. Update rejected. itmmdlimgid: {}, genitemid: {}",
	                    propId, genitemId
	            );

	            return "GENERIC_ITEM_CODE_NOT_AVAILABLE";
	        }

	        /*
	         * 4. Check filename
	         */
	        if (filename == null || filename.trim().isEmpty()) {

	            log.warn(
	                    "Filename is not available. Update rejected. itmmdlimgid: {}, genitemid: {}",
	                    propId, genitemId
	            );

	            return "FILENAME_NOT_AVAILABLE";
	        }

	        /*
	         * 5. Check page item code
	         */
	        if (pageItemCode == null || pageItemCode.trim().isEmpty()) {

	            log.warn(
	                    "Page item code is empty. Update rejected. itmmdlimgid: {}",
	                    propId
	            );

	            return "ITEM_CODE_NOT_AVAILABLE";
	        }

	        /*
	         * 6. Compare first five characters
	         */
	        String genericPrefix = genericItemCode.trim().toUpperCase();
	        String pagePrefix = pageItemCode.trim().toUpperCase();

	        if (genericPrefix.length() < 5 || pagePrefix.length() < 5) {

	            log.warn(
	                    "Item code is shorter than 5 characters. genericItemCode: {}, pageItemCode: {}, itmmdlimgid: {}",
	                    genericItemCode, pageItemCode, propId
	            );

	            return "ITEM_CODE_INVALID";
	        }

	        genericPrefix = genericPrefix.substring(0, 5);
	        pagePrefix = pagePrefix.substring(0, 5);

	        log.debug(
	                "Comparing item code prefixes. Generic: {}, Page: {}",
	                genericPrefix, pagePrefix
	        );

	        if (!genericPrefix.equals(pagePrefix)) {

	            log.warn(
	                    "Item code prefix mismatch. Generic prefix: {}, Page prefix: {}, itmmdlimgid: {}",
	                    genericPrefix, pagePrefix, propId
	            );

	            return "ITEM_CODE_PREFIX_MISMATCH";
	        }

	        /*
	         * 7. Validation passed - perform update
	         */
	        close(rs);
	        rs = null;

	        close(ps);
	        ps = null;

	        String updateQuery =
	                "UPDATE genitemmodelimages " +
	                "SET itemcode = ? " +
	                "WHERE itmmdlimgid = ?";

	        ps = con.prepareStatement(updateQuery);

	        ps.setString(1, pageItemCode.trim());
	        ps.setString(2, propId);

	        int count = ps.executeUpdate();

	        if (count > 0) {

	            log.info(
	                    "Item code updated successfully. itmmdlimgid: {}, rows modified: {}",
	                    propId, count
	            );

	            return "SUCCESS";
	        }

	        log.warn(
	                "No rows updated for itmmdlimgid: {}",
	                propId
	        );

	        return "FAILED_TO_UPDATE";

	    } catch (Exception e) {

	        log.error(
	                "Error while validating/updating item code. itmmdlimgid: {}",
	                propId, e
	        );

	        return "SYSTEM_ERROR";

	    } finally {
	        close(rs);
	        close(ps);
	    }
	}

	public String deleteGenItemModelItemCode(
	        Connection con,
	        IncomExpendSettingsBean beanValue) {

	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    String propId = null;

	    try {

	        if (beanValue == null) {
	            return "INVALID_REQUEST";
	        }

	        propId = beanValue.getItmmdlimgid();

	        if (propId == null || propId.trim().isEmpty()) {
	            return "INVALID_REQUEST";
	        }

	        /*
	         * First check whether the record exists
	         * and whether itemcode is already empty.
	         */
	        String selectQuery =
	                "SELECT itemcode " +
	                "FROM genitemmodelimages " +
	                "WHERE itmmdlimgid = ?";

	        ps = con.prepareStatement(selectQuery);
	        ps.setString(1, propId);

	        rs = ps.executeQuery();

	        if (!rs.next()) {

	            log.warn(
	                    "No genitemmodelimages record found. itmmdlimgid: {}",
	                    propId
	            );

	            return "RECORD_NOT_FOUND";
	        }

	        String itemCode = rs.getString("itemcode");

	        if (itemCode == null || itemCode.trim().isEmpty()) {

	            log.warn(
	                    "Item code is already empty. itmmdlimgid: {}",
	                    propId
	            );

	            return "ITEM_CODE_EMPTY";
	        }

	        close(rs);
	        rs = null;

	        close(ps);
	        ps = null;

	        /*
	         * Clear only itemcode.
	         * The genitemmodelimages record remains.
	         */
	        String deleteQuery =
	                "UPDATE genitemmodelimages " +
	                "SET itemcode = NULL " +
	                "WHERE itmmdlimgid = ?";

	        ps = con.prepareStatement(deleteQuery);

	        ps.setString(1, propId);

	        int count = ps.executeUpdate();

	        if (count > 0) {

	            log.info(
	                    "Item code deleted successfully. itmmdlimgid: {}, rows modified: {}",
	                    propId,
	                    count
	            );

	            return "SUCCESS";
	        }

	        log.warn(
	                "No rows modified while deleting item code. itmmdlimgid: {}",
	                propId
	        );

	        return "FAILED_TO_DELETE";

	    } catch (Exception e) {

	        log.error(
	                "Error while deleting item code. itmmdlimgid: {}",
	                propId,
	                e
	        );

	        return "SYSTEM_ERROR";

	    } finally {

	        close(rs);
	        close(ps);
	    }
	}

	public String updateDiffItemSpecCode(Connection con, IncomExpendSettingsBean beanValue) {

	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    String propId = null;

	    try {
	        if (beanValue == null) {
	            return "INVALID_REQUEST";
	        }

	        propId = beanValue.getItmpropmdlimgid();
	        String pageItemCode = beanValue.getItemcode();

	        log.debug("Starting item code validation. itmmdlimgid: {}, pageItemCode: {}",
	                propId, pageItemCode);

	        /*
	         * 1. Get genitemid, filename and existing itemcode
	         *    from genitemmodelimages
	         *
	         * 2. Get itemcode from genericitem
	         */
	        String selectQuery =
	                "SELECT gim.genitemid,gim.gitpid, " +
	                "       gim.filename, " +
	                "       gim.itemcode AS image_itemcode, " +
	                "       gi.itemcode AS generic_itemcode " +
	                "FROM genitemspecmodelimages gim " +
	                "LEFT JOIN genericitem gi ON gim.genitemid = gi.genitemid " +
	                "WHERE gim.itmpropmdlimgid = ?";

	        ps = con.prepareStatement(selectQuery);
	        ps.setString(1, propId);

	        rs = ps.executeQuery();

	        if (!rs.next()) {
	            log.warn("No genitemmodelimages record found for itmpropmdlimgid: {}", propId);
	            return "RECORD_NOT_FOUND";
	        }

	        int genitemId = rs.getInt("genitemid");
	        String filename = rs.getString("filename");
	        String genericItemCode = rs.getString("generic_itemcode");

	        log.debug(
	                "Validation data - itmpropmdlimgid: {}, genitemid: {}, filename: {}, genericItemCode: {}",
	                propId, genitemId, filename, genericItemCode
	        );

	        /*
	         * 3. Check genericitem.itemcode
	         */
	        if (genericItemCode == null || genericItemCode.trim().isEmpty()) {

	            log.warn(
	                    "Generic item code is not available. Update rejected. itmpropmdlimgid: {}, genitemid: {}",
	                    propId, genitemId
	            );

	            return "GENERIC_ITEM_CODE_NOT_AVAILABLE";
	        }

	        /*
	         * 4. Check filename
	         */
	        if (filename == null || filename.trim().isEmpty()) {

	            log.warn(
	                    "Filename is not available. Update rejected. itmpropmdlimgid: {}, genitemid: {}",
	                    propId, genitemId
	            );

	            return "FILENAME_NOT_AVAILABLE";
	        }

	        /*
	         * 5. Check page item code
	         */
	        if (pageItemCode == null || pageItemCode.trim().isEmpty()) {

	            log.warn(
	                    "Page item code is empty. Update rejected. itmpropmdlimgid: {}",
	                    propId
	            );

	            return "ITEM_CODE_NOT_AVAILABLE";
	        }

	        /*
	         * 6. Compare first five characters
	         */
	        String genericPrefix = genericItemCode.trim().toUpperCase();
	        String pagePrefix = pageItemCode.trim().toUpperCase();

	        if (genericPrefix.length() < 5 || pagePrefix.length() < 5) {

	            log.warn(
	                    "Item code is shorter than 5 characters. genericItemCode: {}, pageItemCode: {}, itmmdlimgid: {}",
	                    genericItemCode, pageItemCode, propId
	            );

	            return "ITEM_CODE_INVALID";
	        }

	        genericPrefix = genericPrefix.substring(0, 5);
	        pagePrefix = pagePrefix.substring(0, 5);

	        log.debug(
	                "Comparing item code prefixes. Generic: {}, Page: {}",
	                genericPrefix, pagePrefix
	        );

	        if (!genericPrefix.equals(pagePrefix)) {

	            log.warn(
	                    "Item code prefix mismatch. Generic prefix: {}, Page prefix: {}, itmmdlimgid: {}",
	                    genericPrefix, pagePrefix, propId
	            );

	            return "ITEM_CODE_PREFIX_MISMATCH";
	        }

	        /*
	         * 7. Validation passed - perform update
	         */
	        close(rs);
	        rs = null;

	        close(ps);
	        ps = null;

	        String updateQuery =
	                "UPDATE genitemspecmodelimages " +
	                "SET itemcode = ? " +
	                "WHERE itmpropmdlimgid = ?";

	        ps = con.prepareStatement(updateQuery);

	        ps.setString(1, pageItemCode.trim());
	        ps.setString(2, propId);

	        int count = ps.executeUpdate();

	        if (count > 0) {

	            log.info(
	                    "Item code updated successfully. itmpropmdlimgid: {}, rows modified: {}",
	                    propId, count
	            );

	            return "SUCCESS";
	        }

	        log.warn(
	                propId
	        );

	        return "FAILED_TO_UPDATE";

	    } catch (Exception e) {

	        log.error(
	                "Error while validating/updating item code. itmpropmdlimgid: {}",
	                propId, e
	        );

	        return "SYSTEM_ERROR";

	    } finally {
	        close(rs);
	        close(ps);
	    }
	}
	
	public String deleteGenItemSpecModelItemCode(
	        Connection con,
	        IncomExpendSettingsBean beanValue) {

	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    String propId = null;

	    try {

	        if (beanValue == null) {
	            return "INVALID_REQUEST";
	        }

	        propId = beanValue.getItmpropmdlimgid();

	        if (propId == null || propId.trim().isEmpty()) {
	            return "INVALID_REQUEST";
	        }

	        /*
	         * First check whether the record exists
	         * and whether itemcode is already empty.
	         */
	        String selectQuery =
	                "SELECT itemcode " +
	                "FROM genitemspecmodelimages " +
	                "WHERE itmpropmdlimgid = ?";

	        ps = con.prepareStatement(selectQuery);
	        ps.setString(1, propId);

	        rs = ps.executeQuery();

	        if (!rs.next()) {

	            log.warn(
	                    "No genitemspecmodelimages record found. itmpropmdlimgid: {}",
	                    propId
	            );

	            return "RECORD_NOT_FOUND";
	        }

	        String itemCode = rs.getString("itemcode");

	        if (itemCode == null || itemCode.trim().isEmpty()) {

	            log.warn(
	                    "Item code is already empty. itmmdlimgid: {}",
	                    propId
	            );

	            return "ITEM_CODE_EMPTY";
	        }

	        close(rs);
	        rs = null;

	        close(ps);
	        ps = null;

	        /*
	         * Clear only itemcode.
	         * The genitemmodelimages record remains.
	         */
	        String deleteQuery =
	                "UPDATE genitemspecmodelimages " +
	                "SET itemcode = NULL " +
	                "WHERE itmpropmdlimgid = ?";

	        ps = con.prepareStatement(deleteQuery);

	        ps.setString(1, propId);

	        int count = ps.executeUpdate();

	        if (count > 0) {

	            log.info(
	                    "Item code deleted successfully. itmpropmdlimgid: {}, rows modified: {}",
	                    propId,
	                    count
	            );

	            return "SUCCESS";
	        }

	        log.warn(
	                "No rows modified while deleting item code. itmpropmdlimgid: {}",
	                propId
	        );

	        return "FAILED_TO_DELETE";

	    } catch (Exception e) {

	        log.error(
	                "Error while deleting item code. itmpropmdlimgid: {}",
	                propId,
	                e
	        );

	        return "SYSTEM_ERROR";

	    } finally {

	        close(rs);
	        close(ps);
	    }
	}
	public List<IncomExpendSettingsBean> getQuoteRoomDetails(Connection con, IncomExpendSettingsBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<IncomExpendSettingsBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("SELECT bl.blockname,fl.floorname,rl.roomnumber,"
				+ "ql.romid,pr.roompurpose from quotationregister ql inner join purposeofroom pr on pr.rpid=ql.rpid "
				+ "inner join room rl ON ql.romid = rl.romid inner join floor fl ON fl.floid = rl.floid "
				+ "inner join block bl on bl.bloid=rl.bloid");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (CommonUtils.hasValue(bb.getQureid())) {
				conditions.add("ql.qureid = ?");
				parameters.add(bb.getQureid());
			}
		}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" where ").append(String.join(" and ", conditions));
		}
		try {
			ps = con.prepareStatement(sqlBuilder.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				IncomExpendSettingsBean currentBb = new IncomExpendSettingsBean();
				currentBb.setBlockname(JdbcUtils.getString(rs, "bl.blockname"));
				currentBb.setFloornumber(JdbcUtils.getString(rs, "fl.floorname"));
				currentBb.setRoomnumber(JdbcUtils.getString(rs, "rl.roomnumber"));
				currentBb.setRomid(JdbcUtils.getString(rs, "ql.romid"));
				currentBb.setPurposeofroom(JdbcUtils.getString(rs, "pr.roompurpose"));
				baseClasses.add(currentBb);
			}
		} catch (SQLException e) {
			log.error("Error retrieving block wise room Details: " + e.getMessage());
		} finally {
			close(rs);
			close(ps);
		}
		return baseClasses;
	}	
}