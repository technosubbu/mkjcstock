package com.mkjcstock.dao.canteen;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.bean.canteen.ItemBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.dao.connection.basedao.BaseDAO;
import com.mkjcstock.exception.DatabaseConnectionException;

public class CanteenDao extends BaseDAO {
	private static final Logger log = LogManager.getLogger(CanteenDao.class);
	public List<ItemBean> getCanteenItemTypes(Connection con) throws SQLException {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<ItemBean> list = new ArrayList<>();
		String sql = "select itemid, itemname,filename, description, status, createdat from canteenitemtype order by itemname desc";
		try {
			log.info("CanteenDao : Getting schedule types");
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();
			while (rs.next()) {
				ItemBean bean = new ItemBean();
				bean.setItemid(rs.getString("itemid"));
				bean.setItemname(rs.getString("itemname"));
				bean.setDescription(rs.getString("description"));
				bean.setStatus(rs.getString("status"));
				bean.setFilename(rs.getString("filename"));
				bean.setCreatedat(rs.getString("createdat"));
				list.add(bean);
			}
			log.info("CanteenDao : Item types retrieved. count={}", list.size());
		} finally {
			close(rs);
			close(ps);
		}
		return list;
	}
	public ItemBean getCanteenItemTypeDetls(Connection con, ItemBean bb) {
		ItemBean bean = null;
		String sql = "select itemid from canteenitemtype where itemname = ?";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, bb.getItemname());
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					bean = new ItemBean();
					bean.setItemid(rs.getString("itemid"));
				}
			}
		} catch (SQLException e) {
			log.error("Error checking duplicate Item Name type: {}", bb.getItemname(), e);
		}
		return bean;
	}

	// DAO
	public ItemBean getCanteenItemNameBasedonIDDetls(Connection con, ItemBean bean) throws SQLException {
		String sql = "select itemid, itemcode, itemname, filename, description, status, createdat "
				+ "from canteenitemtype where itemid=?";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, bean.getItemid());
			try (ResultSet rs = ps.executeQuery()) {
				if (!rs.next()) {
					return null;
				}
				ItemBean result = new ItemBean();
				result.setItemid(rs.getString("itemid"));
				result.setItemcode(rs.getString("itemcode"));
				result.setItemname(rs.getString("itemname"));
				result.setFilename(rs.getString("filename"));
				result.setDescription(rs.getString("description"));
				result.setStatus(rs.getString("status"));
				result.setCreatedat(rs.getString("createdat"));
				return result;
			}
		}
	}

	public ItemBean insertCanteenItemType(Connection con, ItemBean bean) throws SQLException {
		String sql = "INSERT INTO canteenitemtype (itemname, description, status, createdat) VALUES (?, ?, ?, NOW())";
		try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			log.info("Insert Canteen Item Type started");
			ps.setString(1, bean.getItemname());
			ps.setString(2, bean.getDescription());
			ps.setString(3, bean.getStatus());
			int rows = ps.executeUpdate();
			if (rows <= 0) {
				return null;
			}
			try (ResultSet rs = ps.getGeneratedKeys()) {
				if (rs.next()) {
					bean.setItemid(rs.getString(1));
					log.info("Generated itemid: {}", bean.getItemid());
					return bean;
				}
			}
			throw new SQLException("Insert succeeded but generated item ID was not returned.");
		} finally {
			log.info("Insert Canteen Item Type completed");
		}
	}

	public boolean updateCanteenItemType(Connection con, ItemBean bean) throws SQLException {
		PreparedStatement ps = null;
		String sql = "update canteenitemtype set itemname = ?, description = ?, status = ? where itemid = ?";
		try {
			log.info("CanteenDao : Item type update started Itemid={}", bean.getItemid());
			ps = con.prepareStatement(sql);
			ps.setString(1, bean.getItemname());
			ps.setString(2, bean.getDescription());
			ps.setString(3, bean.getStatus());
			ps.setString(4, bean.getItemid());
			int rows = ps.executeUpdate();
			log.info("Canteen Item type update completed ", bean.getItemid(), rows);
			return rows > 0;
		} finally {
			close(ps);
		}
	}

	public boolean deleteCanteenItemValue(Connection con, ItemBean sb) {
		boolean deletionSuccessful = false;
		String itemid = sb.getItemid();
		if (itemid == null || itemid.trim().isEmpty()) {
			log.warn("DAO: Attempt to delete Canteen Item Type Details with null or empty ID. Returning false.");
			return false;
		}
		try (PreparedStatement ps = con.prepareStatement("delete from canteenitemtype where itemid = ?")) {
			long parsedId = Long.parseLong(itemid.trim());
			ps.setLong(1, parsedId);
			log.debug("DAO: Executing delete for Canteen Item Type Details. ID: {}", itemid);
			int rowsAffected = ps.executeUpdate();
			if (rowsAffected > 0) {
				deletionSuccessful = true;
				log.info("DAO: Successfully deleted Canteen Item Type Details. Rows Affected: {}", itemid,
						rowsAffected);
			} else {
				log.warn("DAO: No Canteen Item Type Details found for deletion. ID: {}", itemid);
			}
		} catch (NumberFormatException e) {
			log.error("DAO: Invalid Canteen Item Type Details ID format. ID: {}", itemid, e);
		} catch (SQLException e) {
			log.error("DAO: Database error while deleting Canteen Item Details. ID: {}", itemid, e);
			throw new DatabaseConnectionException(
					"Database error occurred while deleting Canteen Item Details for ID: " + itemid, e);
		} catch (Exception e) {
			log.error("DAO: Unexpected error while deleting Canteen Item Details. ID: {}", itemid, e);
		}
		return deletionSuccessful;
	}

	public boolean checkItemName(Connection con, ItemBean bean) throws SQLException {
		String sql = "SELECT itemid FROM canteenitemtype where itemname = ? limit 1";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, bean.getItemname());
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next();
			}
		}
	}

	public ItemBean addCanteenInvoiceItemTypeDetails(Connection con, ItemBean bean) throws SQLException {
		String sql = "insert into canteeninvoiceentry(datevalue,vdrid,itemid,unit,totqty,gstrate,purchaseprice,"
				+ "totalamount,saleprice,totalsaleprice,unitgstprice,totgstprice,username,status,createdat,remitem,invoiceno) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW(),?,?)";
		try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			log.info("Insert Canteen Item Type started");
			ps.setString(1, bean.getDatevalue());
			ps.setString(2, bean.getVdrid());
			ps.setString(3, bean.getItemid());
			ps.setString(4, bean.getUnittype());
			ps.setString(5, bean.getStockvalue());
			ps.setString(6, bean.getGstrate());
			ps.setString(7, bean.getPurchasevalue());
			ps.setString(8, bean.getTotalamount());
			ps.setString(9, bean.getSaleprice());
			ps.setString(10, bean.getTotalsaleprice());
			ps.setString(11, bean.getTotgstunitprice());
			ps.setString(12, bean.getTotgstpurchaseprice());
			ps.setString(13, bean.getUsername());
			ps.setString(14, bean.getStatus());
			ps.setString(15, bean.getStockvalue());
			ps.setString(16, bean.getInvoiceno());
			int rows = ps.executeUpdate();
			if (rows <= 0) {
				return null;
			}
			try (ResultSet rs = ps.getGeneratedKeys()) {
				if (rs.next()) {
					bean.setCinid(rs.getString(1));
					log.info("Generated cinid: {}", bean.getCinid());
					return bean;
				}
			}
			throw new SQLException("Insert succeeded but generated item ID was not returned.");
		} finally {
			log.info("Insert Canteen Item Type completed");
		}
	}

	public ItemBean addBillingEntry(Connection con, ItemBean bean) throws SQLException {
		String sql = "insert into billingentry(datevalue,itemid,unit,totqty,"
				+ "saleprice,username,status,createdat) VALUES(?, ?, ?, ?, ?, ?, ?, NOW())";
		try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			log.info("Insert Canteen Item Type started");
			ps.setString(1, bean.getDatevalue());
			ps.setString(2, bean.getItemid());
			ps.setString(3, bean.getUnittype());
			ps.setString(4, bean.getStockvalue());
			ps.setString(5, bean.getSaleprice());
			ps.setString(6, bean.getUsername());
			ps.setString(7, bean.getStatus());
			int rows = ps.executeUpdate();
			if (rows <= 0) {
				return null;
			}
			try (ResultSet rs = ps.getGeneratedKeys()) {
				if (rs.next()) {
					bean.setBillentryid(rs.getString(1));
					log.info("Generated billentryid: {}", bean.getBillentryid());
					return bean;
				}
			}
			throw new SQLException("Insert succeeded but generated Bill entry ID was not returned.");
		} finally {
			log.info("Insert Billing Entry completed");
		}
	}

	/*
	 * public List<ItemBean> getCanteenItemInvoiceDetails(Connection con) throws
	 * SQLException { PreparedStatement ps = null; ResultSet rs = null;
	 * List<ItemBean> list = new ArrayList<>(); String sql =
	 * "select ci.cinid,c.itemid,ci.invoiceno,ci.datevalue, c.itemname,ci.totqty,ci.unit, ci.unitgstprice,ci.totgstprice,"
	 * + "ci.saleprice,ci.totalsaleprice,ci.status from canteeninvoiceentry as ci "
	 * + "inner join canteenitemtype as c on c.itemid=ci.itemid"; try {
	 * log.info("CanteenDao : Getting Canteen Item Invoice"); ps =
	 * con.prepareStatement(sql); rs = ps.executeQuery(); while (rs.next()) {
	 * ItemBean bean = new ItemBean(); bean.setItemid(rs.getString("c.itemid"));
	 * bean.setItemname(rs.getString("c.itemname"));
	 * bean.setDatevalue(rs.getString("ci.datevalue"));
	 * bean.setInvoiceno(rs.getString("ci.invoiceno"));
	 * bean.setUnittype(rs.getString("ci.unit"));
	 * bean.setTotgstunitprice(rs.getString("ci.unitgstprice"));
	 * bean.setTotgstpurchaseprice(rs.getString("ci.totgstprice"));
	 * bean.setSaleprice(rs.getString("ci.saleprice"));
	 * bean.setTotalsaleprice(rs.getString("ci.totalsaleprice"));
	 * bean.setItemquantity(rs.getString("ci.totqty"));
	 * bean.setCinid(rs.getString("ci.cinid"));
	 * bean.setStatus(rs.getString("ci.status")); list.add(bean); }
	 * log.info("CanteenDao : Invoice Canteen Item retrieved. count={}",
	 * list.size()); } finally { close(rs); close(ps); } return list; }
	 */

	public List<ItemBean> getUniqueCanteenItemInvoiceDetails(Connection con, ItemBean bb) {
		System.out.println("get the status value " + bb.getStatus());
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<ItemBean> list = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
				"SELECT ci.cinid, c.itemid, ci.invoiceno, ci.datevalue, c.itemname, "
						+ "ci.totqty, ci.unit, ci.unitgstprice, ci.totgstprice, "
						+ "ci.saleprice, ci.totalsaleprice, ci.status " + "FROM canteeninvoiceentry AS ci "
						+ "INNER JOIN canteenitemtype AS c ON c.itemid = ci.itemid " + "AND ci.cinid = ( "
						+ "SELECT MIN(ci2.cinid) " + "FROM canteeninvoiceentry ci2 "
						+ "WHERE ci2.invoiceno = ci.invoiceno " + ")");

		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getDatevalue() != null && !bb.getDatevalue().trim().isEmpty()) {
				conditions.add("ci.datevalue = ?");
				parameters.add(bb.getDatevalue());
			}
			if (bb.getCinid() != null && !bb.getCinid().trim().isEmpty()) {
				conditions.add("ci.cinid = ?");
				parameters.add(bb.getCinid());
			}
			if (bb.getItemid() != null && !bb.getItemid().trim().isEmpty()) {
				conditions.add("c.itemid = ?");
				parameters.add(bb.getItemid());
			}
			if (bb.getInvoiceno() != null && !bb.getInvoiceno().trim().isEmpty()) {
				conditions.add("ci.invoiceno = ?");
				parameters.add(bb.getInvoiceno());
			}
			if (bb.getItemquantity() != null && !bb.getItemquantity().trim().isEmpty()) {
				conditions.add("ci.totqty >= ?");
				parameters.add(bb.getItemquantity());
			}
			if (bb.getStatus() != null && !bb.getStatus().trim().isEmpty()) {
				conditions.add("ci.status = ?");
				parameters.add(bb.getStatus());
			}
		}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" WHERE ");
			sqlBuilder.append(String.join(" AND ", conditions));
		}
		try {
			log.info("CanteenDao : Getting Canteen Item Invoice");
			ps = con.prepareStatement(sqlBuilder.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				ItemBean bean = new ItemBean();
				bean.setItemid(rs.getString("c.itemid"));
				bean.setItemname(rs.getString("c.itemname"));
				bean.setDatevalue(rs.getString("ci.datevalue"));
				bean.setInvoiceno(rs.getString("ci.invoiceno"));
				bean.setUnittype(rs.getString("ci.unit"));
				bean.setTotgstunitprice(rs.getString("ci.unitgstprice"));
				bean.setTotgstpurchaseprice(rs.getString("ci.totgstprice"));
				bean.setSaleprice(rs.getString("ci.saleprice"));
				bean.setTotalsaleprice(rs.getString("ci.totalsaleprice"));
				bean.setItemquantity(rs.getString("ci.totqty"));
				bean.setCinid(rs.getString("ci.cinid"));
				bean.setStatus(rs.getString("ci.status"));
				list.add(bean);
			}
			log.info("CanteenDao : Invoice Canteen Item retrieved. count={}", list.size());
		} catch (SQLException e) {
			log.error("Error retrieving Canteen Item Invoice details", e);
		} finally {
			close(rs);
			close(ps);
		}
		return list;
	}

	public List<ItemBean> getCanteenItemInvoiceDetails(Connection con, ItemBean bb) {
		System.out.println("get the Item id value " + bb.getItemid());
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<ItemBean> list = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
				"select ci.cinid, c.itemid, ci.invoiceno, ci.datevalue, c.itemname,ci.remitem, ci.purchaseprice,ci.totalamount,"
						+ "ci.totqty, ci.unit, ci.unitgstprice, ci.totgstprice, "
						+ "ci.saleprice, ci.totalsaleprice, ci.status " + "from canteeninvoiceentry as ci "
						+ "inner join canteenitemtype as c on c.itemid=ci.itemid");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getDatevalue() != null && !bb.getDatevalue().trim().isEmpty()) {
				conditions.add("ci.datevalue = ?");
				parameters.add(bb.getDatevalue());
			}
			if (bb.getCinid() != null && !bb.getCinid().trim().isEmpty()) {
				conditions.add("ci.cinid = ?");
				parameters.add(bb.getCinid());
			}
			if (bb.getItemid() != null && !bb.getItemid().trim().isEmpty()) {
				conditions.add("c.itemid = ?");
				parameters.add(bb.getItemid());
			}
			if (bb.getInvoiceno() != null && !bb.getInvoiceno().trim().isEmpty()) {
				conditions.add("ci.invoiceno = ?");
				parameters.add(bb.getInvoiceno());
			}
			if (bb.getItemquantity() != null && !bb.getItemquantity().trim().isEmpty()) {
				conditions.add("ci.totqty >= ?");
				parameters.add(bb.getItemquantity());
			}
			if (bb.getStatus() != null && !bb.getStatus().trim().isEmpty()) {
				conditions.add("ci.status = ?");
				parameters.add(bb.getStatus());
			}
		}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" WHERE ");
			sqlBuilder.append(String.join(" AND ", conditions));
		}
		try {
			log.info("CanteenDao : Getting Canteen Item Invoice");
			ps = con.prepareStatement(sqlBuilder.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				ItemBean bean = new ItemBean();
				bean.setItemid(rs.getString("c.itemid"));
				bean.setItemname(rs.getString("c.itemname"));
				bean.setDatevalue(rs.getString("ci.datevalue"));
				bean.setInvoiceno(rs.getString("ci.invoiceno"));
				bean.setRemitem(rs.getString("ci.remitem"));
				bean.setUnittype(rs.getString("ci.unit"));
				bean.setPurchseprice(rs.getString("ci.purchaseprice"));
				bean.setTotalpurchaseprice(rs.getString("ci.totalamount"));
				bean.setTotgstunitprice(rs.getString("ci.unitgstprice"));
				bean.setTotgstpurchaseprice(rs.getString("ci.totgstprice"));
				bean.setSaleprice(rs.getString("ci.saleprice"));
				bean.setTotalsaleprice(rs.getString("ci.totalsaleprice"));
				bean.setItemquantity(rs.getString("ci.totqty"));
				bean.setCinid(rs.getString("ci.cinid"));
				bean.setStatus(rs.getString("ci.status"));
				list.add(bean);
			}
			log.info("CanteenDao : Invoice Canteen Item retrieved. count={}", list.size());
		} catch (SQLException e) {
			log.error("Error retrieving Canteen Item Invoice details", e);
		} finally {
			close(rs);
			close(ps);
		}
		return list;
	}

	public boolean deleteCanteenInvoiceEntry(Connection con, ItemBean sb) {
		boolean deletionSuccessful = false;
		String cinid = sb.getCinid();
		if (cinid == null || cinid.trim().isEmpty()) {
			log.warn("DAO: Attempt to delete Canteen Item Invoice Details with null or empty ID. Returning false.");
			return false;
		}
		try (PreparedStatement ps = con.prepareStatement("delete from canteeninvoiceentry where cinid = ?")) {
			long parsedId = Long.parseLong(cinid.trim());
			ps.setLong(1, parsedId);
			log.debug("DAO: Executing delete for Canteen Item Invoice Details. ID: {}", cinid);
			int rowsAffected = ps.executeUpdate();
			if (rowsAffected > 0) {
				deletionSuccessful = true;
				log.info("DAO: Successfully deleted Canteen Item Invoice Details. Rows Affected: {}", cinid,
						rowsAffected);
			} else {
				log.warn("DAO: No Canteen Item Invoice Details found for deletion. ID: {}", cinid);
			}
		} catch (NumberFormatException e) {
			log.error("DAO: Invalid Canteen Item Invoice format. ID: {}", cinid, e);
		} catch (SQLException e) {
			log.error("DAO: Database error while deleting Canteen Item Invoice Details. ID: {}", cinid, e);
			throw new DatabaseConnectionException(
					"Database error occurred while deleting Canteen Item Invoice Details for ID: " + cinid, e);
		} catch (Exception e) {
			log.error("DAO: Unexpected error while deleting Canteen Item Invoice Details. ID: {}", cinid, e);
		}
		return deletionSuccessful;
	}

	public List<ItemBean> getCanteenInvoiceDetailsHistory(Connection con) throws SQLException {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<ItemBean> list = new ArrayList<>();
		String sql = "select ci.cinid,c.itemid, c.itemname,ci.totqty,ci.unit, ci.unitgstprice,ci.totgstprice,"
				+ "ci.saleprice,ci.totalsaleprice from canteeninvoiceentry as ci "
				+ "inner join canteenitemtype as c on c.itemid=ci.itemid";
		try {
			log.info("CanteenDao : Getting Canteen Item Invoice");
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();
			while (rs.next()) {
				ItemBean bean = new ItemBean();
				bean.setItemid(rs.getString("c.itemid"));
				bean.setItemname(rs.getString("c.itemname"));
				bean.setUnittype(rs.getString("ci.unit"));
				bean.setTotgstunitprice(rs.getString("ci.unitgstprice"));
				bean.setTotgstpurchaseprice(rs.getString("ci.totgstprice"));
				bean.setSaleprice(rs.getString("ci.saleprice"));
				bean.setTotalsaleprice(rs.getString("ci.totalsaleprice"));
				bean.setItemquantity(rs.getString("ci.totqty"));
				bean.setCinid(rs.getString("ci.cinid"));
				list.add(bean);
			}
			log.info("CanteenDao : Invoice Canteen Item retrieved. count={}", list.size());
		} finally {
			close(rs);
			close(ps);
		}
		return list;
	}

	public List<ItemBean> getDateBasedInvoiceDetails(Connection con, ItemBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<ItemBean> list = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
				"select ci.cinid, ci.datevalue, ci.invoiceno, v.businessname, c.itemid, c.itemname, "
						+ "ci.unit, COALESCE(ci.totqty, 0) AS totqty, "
						+ "COALESCE(ci.remitem, 0) AS remitem, ci.gstrate, "
						+ "ci.purchaseprice, ci.totalamount, ci.unitgstprice, ci.totgstprice, "
						+ "ci.saleprice, ci.totalsaleprice, ci.username, "
						+ "ci.status, ci.createdat from canteeninvoiceentry as ci "
						+ "inner join canteenitemtype as c on c.itemid=ci.itemid "
						+ "inner join vendorprofile as v on v.vdrid=ci.vdrid ");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getDatevalue() != null && !bb.getDatevalue().trim().isEmpty()) {
				conditions.add(" ci.datevalue = ? ");
				parameters.add(bb.getDatevalue());
			}
			if (bb.getCinid() != null && !bb.getCinid().trim().isEmpty()) {
				conditions.add(" ci.cinid = ? ");
				parameters.add(bb.getCinid());
			}
			if (bb.getItemid() != null && !bb.getItemid().trim().isEmpty()) {
				conditions.add(" c.itemid = ? ");
				parameters.add(bb.getItemid());
			}
			if (bb.getItemquantity() != null && !bb.getItemquantity().trim().isEmpty()) {
				conditions.add(" COALESCE(ci.remitem, 0) >= ? ");
				parameters.add(Double.parseDouble(bb.getItemquantity()));
			}

			if (bb.getStatus() != null && !bb.getStatus().trim().isEmpty()) {
				conditions.add(" ci.status = ? ");
				parameters.add(bb.getStatus());
			}
		}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" WHERE ");
			sqlBuilder.append(String.join(" AND ", conditions));
			sqlBuilder.append(" ORDER BY c.itemname ASC ");

		}
		try {
			ps = con.prepareStatement(sqlBuilder.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				ItemBean bean = new ItemBean();
				bean.setDatevalue(rs.getString("ci.datevalue"));
				bean.setInvoiceno(rs.getString("ci.invoiceno"));
				bean.setItemcode(rs.getString("c.itemid"));
				bean.setItemname(rs.getString("c.itemname"));
				bean.setUnittype(rs.getString("ci.unit"));
				bean.setRemitem(rs.getString("remitem"));
				bean.setItemquantity(rs.getString("totqty"));
				bean.setGstrate(rs.getString("ci.gstrate"));
				bean.setPurchasevalue(rs.getString("ci.purchaseprice"));
				bean.setTotalamount(rs.getString("ci.totalamount"));
				bean.setTotgstunitprice(rs.getString("ci.unitgstprice"));
				bean.setTotgstpurchaseprice(rs.getString("ci.totgstprice"));
				bean.setSaleprice(rs.getString("ci.saleprice"));
				bean.setTotalsaleprice(rs.getString("ci.totalsaleprice"));
				bean.setUsername(rs.getString("ci.username"));
				bean.setStatus(rs.getString("ci.status"));
				bean.setCreatedat(rs.getString("ci.createdat"));
				bean.setCinid(rs.getString("ci.cinid"));
				bean.setVendorname(rs.getString("v.businessname"));
				list.add(bean);
			}
		} catch (SQLException e) {
			log.error("Error retrieving Canteen Invoice Item details", e);
		} finally {
			close(rs);
			close(ps);
		}
		return list;
	}

	public List<ItemBean> getTempBillEntryDetails(Connection con, ItemBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<ItemBean> list = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("SELECT ctb.tbeid, ctb.datevalue, ctb.itemid, "
				+ "ctb.totqty, ctb.totalprice, ctb.status, " + "ctb.createdat, c.itemname "
				+ "FROM canteentempbillentry ctb " + "INNER JOIN canteenitemtype c ON c.itemid = ctb.itemid ");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {

			if (bb.getDatevalue() != null && !bb.getDatevalue().trim().isEmpty()) {
				conditions.add("ctb.datevalue = ?");
				parameters.add(bb.getDatevalue());
			}

			if (bb.getItemid() != null && !bb.getItemid().trim().isEmpty()) {
				conditions.add("ctb.itemid = ?");
				parameters.add(bb.getItemid());
			}

			if (bb.getUsername() != null && !bb.getUsername().trim().isEmpty()) {
				conditions.add("ctb.username = ?");
				parameters.add(bb.getUsername());
			}
		}

		if (!conditions.isEmpty()) {
			sqlBuilder.append(" WHERE ");
			sqlBuilder.append(String.join(" AND ", conditions));
		}

		sqlBuilder.append(" ORDER BY ctb.tbeid DESC");

		try {

			ps = con.prepareStatement(sqlBuilder.toString());

			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}

			rs = ps.executeQuery();

			while (rs.next()) {

				ItemBean bean = new ItemBean();

				bean.setTbeid(rs.getString("tbeid"));
				bean.setDatevalue(rs.getString("datevalue"));
				bean.setItemcode(rs.getString("itemid"));
				bean.setItemname(rs.getString("itemname"));
				bean.setItemquantity(rs.getString("totqty"));
				bean.setTotalsaleprice(rs.getString("totalprice"));
				bean.setStatus(rs.getString("status"));
				bean.setCreatedat(rs.getString("createdat"));

				list.add(bean);
			}

		} catch (SQLException e) {
			log.error("Error retrieving Canteen Temporary Bill Item details", e);

		} finally {
			close(rs);
			close(ps);
		}

		return list;

	}

	public boolean checkItemExistsBilling(Connection con, ItemBean bean) throws SQLException {
		String sql = "select itemid from canteentempbillentry where itemid = ? and cinid=? and username=? limit 1";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, bean.getItemid());
			ps.setString(2, bean.getCinid());
			ps.setString(3, bean.getUsername());
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next();
			}
		}
	}

	public ItemBean createInvoiceBillingDetails(Connection con, ItemBean bean) throws SQLException {
		String sql = "insert into canteentempbillentry(datevalue,itemid,totqty,"
				+ "totalprice,status,createdat,username,cinid,invoiceno) values (?,?,?,?,?,now(),?,?,?)";
		try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			log.info("Insert Canteen Item Type started");
			ps.setString(1, bean.getDatevalue());
			ps.setString(2, bean.getItemid());
			ps.setString(3, bean.getItemquantity());
			ps.setString(4, bean.getTotalamount());
			ps.setString(5, bean.getStatus());
			ps.setString(6, bean.getUsername());
			ps.setString(7, bean.getCinid());
			ps.setString(8, bean.getInvoiceno());
			int rows = ps.executeUpdate();
			if (rows <= 0) {
				return null;
			}
			try (ResultSet rs = ps.getGeneratedKeys()) {
				if (rs.next()) {
					bean.setTbeid(rs.getString(1));
					log.info("Generated tbeid: {}", bean.getTbeid());
					return bean;
				}
			}
			throw new SQLException("Insert succeeded but generated item ID was not returned.");
		} finally {
			log.info("Insert Canteen Item Type completed");
		}
	}

	public boolean deleteMkjcCanteenInvoiceEntry(Connection con, ItemBean sb) {
		boolean deletionSuccessful = false;
		String tbeid = sb.getTbeid();
		if (tbeid == null || tbeid.trim().isEmpty()) {
			log.warn("DAO: Attempt to delete Bill Entry Details with null or empty ID. Returning false.");
			return false;
		}
		try (PreparedStatement ps = con.prepareStatement("delete from canteentempbillentry where tbeid = ?")) {
			long parsedId = Long.parseLong(tbeid.trim());
			ps.setLong(1, parsedId);
			log.debug("DAO: Executing delete for Bill Entry Details. ID: {}", tbeid);
			int rowsAffected = ps.executeUpdate();
			if (rowsAffected > 0) {
				deletionSuccessful = true;
				log.info("DAO: Successfully deleted Bill Entry Details. Rows Affected: {}", tbeid, rowsAffected);
			} else {
				log.warn("DAO: No Bill Entry Details found for deletion. ID: {}", tbeid);
			}
		} catch (NumberFormatException e) {
			log.error("DAO: Invalid Bill Entry Details ID format. ID: {}", tbeid, e);
		} catch (SQLException e) {
			log.error("DAO: Database error while deleting Bill Entry Details. ID: {}", tbeid, e);
			throw new DatabaseConnectionException("Database error occurred while deleting Bill Entry for ID: " + tbeid,
					e);
		} catch (Exception e) {
			log.error("DAO: Unexpected error while deleting Bill Entry. ID: {}", tbeid, e);
		}
		return deletionSuccessful;
	}

	public int moveTempBillToPermanent(Connection con, ItemBean beanvalue) throws SQLException {
		String username = beanvalue.getUsername();
		// TreeMap automatically sorts cinid in ascending order.
		Map<Integer, BigDecimal> stockMap = new TreeMap<>();
		int count = 0;
		// =====================================================
		// 1. LOCK CURRENT USER'S TEMPORARY CART RECORDS
		// =====================================================
		String lockCartQuery = "SELECT tbeid FROM canteentempbillentry "
				+ "WHERE username = ? ORDER BY tbeid FOR UPDATE";
		try (PreparedStatement ps = con.prepareStatement(lockCartQuery)) {
			ps.setString(1, username);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					count++;
				}
			}
		}
		if (count == 0) {
			return 0;
		}
		// =====================================================
		// 2. READ TEMPORARY QUANTITIES GROUPED BY CINID
		// =====================================================
		String quantityQuery = "SELECT cinid, SUM(totqty) AS requiredqty FROM canteentempbillentry "
				+ "WHERE username = ? GROUP BY cinid ORDER BY cinid";
		try (PreparedStatement ps = con.prepareStatement(quantityQuery)) {
			ps.setString(1, username);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					int cinid = rs.getInt("cinid");
					if (rs.wasNull()) {
						throw new SQLException("Invalid CIN ID found in temporary cart.");
					}
					BigDecimal requiredQty = rs.getBigDecimal("requiredqty");
					if (requiredQty == null || requiredQty.compareTo(BigDecimal.ZERO) <= 0) {
						throw new SQLException("Invalid quantity for CIN ID: " + cinid);
					}
					stockMap.put(cinid, requiredQty);
				}
			}
		}
		// =====================================================
		// 3. LOCK ALL CORRESPONDING INVOICE STOCK RECORDS
		// =====================================================
		String stockLockQuery = "SELECT CAST(remitem AS DECIMAL(19,2)) AS availableqty FROM canteeninvoiceentry "
				+ "WHERE cinid = ? FOR UPDATE";
		// =====================================================
		// 4. VALIDATE COMPLETE STOCK AVAILABILITY
		// =====================================================
		try (PreparedStatement ps = con.prepareStatement(stockLockQuery)) {
			for (Map.Entry<Integer, BigDecimal> entry : stockMap.entrySet()) {
				int cinid = entry.getKey();
				BigDecimal requiredQty = entry.getValue();
				ps.setInt(1, cinid);
				try (ResultSet rs = ps.executeQuery()) {
					if (!rs.next()) {
						throw new SQLException("Invoice not found. CIN ID: " + cinid);
					}
					BigDecimal availableQty = rs.getBigDecimal("availableqty");
					if (availableQty == null || availableQty.compareTo(requiredQty) < 0) {
						throw new SQLException("Insufficient stock for CIN ID: " + cinid + ". Available: "
								+ availableQty + ", Required: " + requiredQty);
					}
				}
			}
		}
		// =====================================================
		// 5. DEDUCT STOCK INVOICE-WISE
		// =====================================================
		String updateStockQuery = "UPDATE canteeninvoiceentry " + "SET remitem = CAST(remitem AS DECIMAL(19,2)) - ? "
				+ "WHERE cinid = ? " + "AND CAST(remitem AS DECIMAL(19,2)) >= ?";
		try (PreparedStatement ps = con.prepareStatement(updateStockQuery)) {
			for (Map.Entry<Integer, BigDecimal> entry : stockMap.entrySet()) {
				int cinid = entry.getKey();
				BigDecimal requiredQty = entry.getValue();
				ps.setBigDecimal(1, requiredQty);
				ps.setInt(2, cinid);
				ps.setBigDecimal(3, requiredQty);
				int updated = ps.executeUpdate();
				if (updated != 1) {
					throw new SQLException("Stock deduction failed for CIN ID: " + cinid);
				}
			}
		}
		// =====================================================
		// 6. GENERATE BILL NUMBER
		// =====================================================
		// Uses a dedicated sequence row to avoid duplicate
		// bill numbers during simultaneous user transactions.
		String sequenceUpdate = "UPDATE canteenbillsequence " + "SET lastbillno = lastbillno + 1 "
				+ "WHERE sequenceid = 1";
		try (PreparedStatement ps = con.prepareStatement(sequenceUpdate)) {
			int updated = ps.executeUpdate();
			if (updated != 1) {
				throw new SQLException("Bill number generation failed.");
			}
		}
		int billno = 0;
		String sequenceSelect = "SELECT lastbillno FROM canteenbillsequence " + "WHERE sequenceid = 1";
		try (PreparedStatement ps = con.prepareStatement(sequenceSelect); ResultSet rs = ps.executeQuery()) {
			if (rs.next()) {
				billno = rs.getInt("lastbillno");
			} else {
				throw new SQLException("Bill number sequence not found.");
			}
		}
		// =====================================================
		// 7. INSERT TEMPORARY RECORDS INTO PERMANENT TABLE
		// =====================================================

		String insertQuery = "INSERT INTO canteenpermabillentry " + "(billno, cinid, datevalue, itemid, totqty, "
				+ "totalprice, status, username, createdat,invoiceno) " + "SELECT ?, cinid, datevalue, itemid, totqty, "
				+ "totalprice, status, username, createdat,invoiceno " + "FROM canteentempbillentry " + "WHERE username = ?";
		int inserted;
		try (PreparedStatement ps = con.prepareStatement(insertQuery)) {
			ps.setInt(1, billno);
			ps.setString(2, username);
			inserted = ps.executeUpdate();
		}
		if (inserted != count) {
			throw new SQLException("Permanent bill insertion failed.");
		}
		// =====================================================
		// 8. DELETE CURRENT USER'S TEMPORARY CART
		// =====================================================
		String deleteQuery = "DELETE FROM canteentempbillentry " + "WHERE username = ?";
		int deleted;
		try (PreparedStatement ps = con.prepareStatement(deleteQuery)) {
			ps.setString(1, username);
			deleted = ps.executeUpdate();
		}
		if (deleted != count) {
			throw new SQLException("Temporary cart deletion failed.");
		}
		// =====================================================
		// 9. RETURN BILL NUMBER
		// SERVICE LAYER WILL COMMIT THE TRANSACTION
		// =====================================================
		return billno;
	}

	public List<ItemBean> getPermaBillEntryDetails(Connection con, ItemBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<ItemBean> list = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("SELECT billno, datevalue, username, "
				+ "COUNT(itemid) AS itemcount, SUM(totalprice) AS totalprice, MAX(status) AS status, "
				+ "MAX(createdat) AS createdat FROM canteenpermabillentry ");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getDatevalue() != null && !bb.getDatevalue().trim().isEmpty()) {
				conditions.add("datevalue = ?");
				parameters.add(bb.getDatevalue());
			}
			if (bb.getItemid() != null && !bb.getItemid().trim().isEmpty()) {
				conditions.add("itemid = ?");
				parameters.add(bb.getItemid());
			}
			if (bb.getStatus() != null && !bb.getStatus().trim().isEmpty()) {
				conditions.add("status = ?");
				parameters.add(bb.getStatus());
			}
			if (bb.getBillno() != null && !bb.getBillno().trim().isEmpty()) {
				conditions.add("billno = ?");
				parameters.add(bb.getBillno());
			}
			if (bb.getUsername() != null && !bb.getUsername().trim().isEmpty()) {
				conditions.add("username = ?");
				parameters.add(bb.getUsername());
			}
		}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" WHERE ");
			sqlBuilder.append(String.join(" AND ", conditions));
		}
		sqlBuilder.append(" GROUP BY billno, datevalue, username ");
		sqlBuilder.append(" ORDER BY datevalue DESC, billno DESC");
		try {
			ps = con.prepareStatement(sqlBuilder.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				ItemBean bean = new ItemBean();
				bean.setBillno(rs.getString("billno"));
				bean.setDatevalue(rs.getString("datevalue"));
				bean.setItemquantity(rs.getString("itemcount"));
				bean.setTotalsaleprice(rs.getString("totalprice"));
				bean.setStatus(rs.getString("status"));
				bean.setUsername(rs.getString("username"));
				bean.setCreatedat(rs.getString("createdat"));
				list.add(bean);
			}
		} catch (SQLException e) {
			log.error("Error retrieving Canteen Permanent Bill details", e);
		} finally {
			close(rs);
			close(ps);
		}
		return list;
	}
	
	public List<ItemBean> getTodayPermaBillEntryDetails(Connection con, ItemBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<ItemBean> list = new ArrayList<>();
		
		StringBuilder sqlBuilder = new StringBuilder("SELECT billno, datevalue, username, "
				+ "COUNT(itemid) AS itemcount, SUM(totalprice) AS totalprice, MAX(status) AS status, "
				+ "MAX(createdat) AS createdat FROM canteenpermabillentry");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
		    if (bb.getDatevalue() != null && !bb.getDatevalue().trim().isEmpty()) {
		        conditions.add("datevalue = ?");
		        parameters.add(bb.getDatevalue());
		    }
		    if (bb.getItemid() != null && !bb.getItemid().trim().isEmpty()) {
		        conditions.add("itemid = ?");
		        parameters.add(bb.getItemid());
		    }
		    if (bb.getStatus() != null && !bb.getStatus().trim().isEmpty()) {
		        conditions.add("status = ?");
		        parameters.add(bb.getStatus());
		    }
		    if (bb.getBillno() != null && !bb.getBillno().trim().isEmpty()) {
		        conditions.add("billno = ?");
		        parameters.add(bb.getBillno());
		    }
		    if (bb.getUsername() != null && !bb.getUsername().trim().isEmpty()) {
		        conditions.add("username = ?");
		        parameters.add(bb.getUsername());
		    }
		}
		if (!conditions.isEmpty()) {
		    sqlBuilder.append(" WHERE ");
		    sqlBuilder.append(String.join(" AND ", conditions));
		}
		sqlBuilder.append(" GROUP BY billno, datevalue, username ");
		sqlBuilder.append(" ORDER BY datevalue DESC, TO_NUMBER(billno) DESC");
		try {
			ps = con.prepareStatement(sqlBuilder.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				ItemBean bean = new ItemBean();
				bean.setBillno(rs.getString("billno"));
				bean.setDatevalue(rs.getString("datevalue"));
				bean.setItemquantity(rs.getString("itemcount"));
				bean.setTotalsaleprice(rs.getString("totalprice"));
				bean.setStatus(rs.getString("status"));
				bean.setUsername(rs.getString("username"));
				bean.setCreatedat(rs.getString("createdat"));
				list.add(bean);
			}
		} catch (SQLException e) {
			log.error("Error retrieving Canteen Permanent Bill details", e);
		} finally {
			close(rs);
			close(ps);
		}
		return list;
	}

	public List<ItemBean> getPermaBillIndividualItems(Connection con, String billno) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<ItemBean> list = new ArrayList<>();
		String sql = "SELECT p.perid, p.billno, p.datevalue, " + "p.itemid, i.itemname, p.totqty, "
				+ "p.totalprice, p.status, p.createdat " + "FROM canteenpermabillentry p "
				+ "LEFT JOIN canteenitemtype i ON p.itemid = i.itemid " + "WHERE p.billno = ? "
				+ "ORDER BY p.perid ASC";
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, billno);
			rs = ps.executeQuery();
			while (rs.next()) {
				ItemBean bean = new ItemBean();
				bean.setBillno(rs.getString("billno"));
				bean.setDatevalue(rs.getString("datevalue"));
				bean.setItemid(rs.getString("itemid"));
				bean.setItemname(rs.getString("itemname"));
				bean.setItemquantity(rs.getString("totqty"));
				bean.setTotalsaleprice(rs.getString("totalprice"));
				bean.setStatus(rs.getString("status"));
				bean.setCreatedat(rs.getString("createdat"));
				list.add(bean);
			}
		} catch (SQLException e) {
			log.error("Error retrieving individual permanent bill items", e);
		} finally {
			close(rs);
			close(ps);
		}
		return list;
	}

	public boolean deleteMkjcCanBillHistory(Connection con, ItemBean sb) {

		if (con == null || sb == null || sb.getBillno() == null || sb.getBillno().trim().isEmpty()) {

			log.warn("Invalid connection or bill number.");
			return false;
		}

		String billno = sb.getBillno().trim();

		try {

			int parsedId = Integer.parseInt(billno);

			// 1. Check bill records

			String countQuery = "SELECT COUNT(*) FROM canteenpermabillentry WHERE billno = ?";

			int count = 0;

			try (PreparedStatement ps = con.prepareStatement(countQuery)) {

				ps.setInt(1, parsedId);

				try (ResultSet rs = ps.executeQuery()) {

					if (rs.next()) {
						count = rs.getInt(1);
					}
				}
			}

			if (count == 0) {
				log.warn("No bill records found. Bill No: {}", billno);
				return false;
			}

			// 2. Count distinct invoice entries

			String itemCountQuery = "SELECT COUNT(DISTINCT cinid) " + "FROM canteenpermabillentry "
					+ "WHERE billno = ?";

			int distinctItems = 0;

			try (PreparedStatement ps = con.prepareStatement(itemCountQuery)) {

				ps.setInt(1, parsedId);

				try (ResultSet rs = ps.executeQuery()) {

					if (rs.next()) {
						distinctItems = rs.getInt(1);
					}
				}
			}

			// 3. Restore original invoice stock

			String updateQuery = "UPDATE canteeninvoiceentry p " + "JOIN ( " + "    SELECT cinid, SUM(totqty) AS qty "
					+ "    FROM canteenpermabillentry " + "    WHERE billno = ? " + "    GROUP BY cinid "
					+ ") t ON p.cinid = t.cinid " + "SET p.remitem = COALESCE(p.remitem, 0) + t.qty";

			int updated;

			try (PreparedStatement ps = con.prepareStatement(updateQuery)) {

				ps.setInt(1, parsedId);

				updated = ps.executeUpdate();
			}

			// 4. Verify stock restoration

			if (updated != distinctItems) {

				throw new SQLException("Stock restoration failed. Expected invoice entries: " + distinctItems
						+ ", Updated: " + updated);
			}

			// 5. Delete permanent bill records

			String deleteQuery = "DELETE FROM canteenpermabillentry WHERE billno = ?";

			int deleted;

			try (PreparedStatement ps = con.prepareStatement(deleteQuery)) {

				ps.setInt(1, parsedId);

				deleted = ps.executeUpdate();
			}

			if (deleted != count) {

				throw new SQLException("Bill deletion failed. Expected: " + count + ", Deleted: " + deleted);
			}

			log.info("Bill {} deleted successfully. Stock restored.", billno);

			return true;

		} catch (Exception e) {

			log.error("Error deleting canteen bill. Bill No: {}", billno, e);

			return false;
		}
	}

	public boolean deleteCanteenItemNameTypeValue(Connection con, ItemBean sb) {
		boolean deletionSuccessful = false;
		String itemid = sb.getItemid();
		if (itemid == null || itemid.trim().isEmpty()) {
			log.warn("DAO: Attempt to delete Item Details with null or empty ID. Returning false.");
			return false;
		}
		try (PreparedStatement ps = con.prepareStatement("delete from canteenitemtype where itemid = ?")) {
			long parsedId = Long.parseLong(itemid.trim());
			ps.setLong(1, parsedId);
			log.debug("DAO: Executing delete for Item Details. ID: {}", itemid);
			int rowsAffected = ps.executeUpdate();
			if (rowsAffected > 0) {
				deletionSuccessful = true;
				log.info("DAO: Successfully deleted Item Details. Rows Affected: {}", itemid, rowsAffected);
			} else {
				log.warn("DAO: No Item Details found for deletion. ID: {}", itemid);
			}
		} catch (NumberFormatException e) {
			log.error("DAO: Invalid Item Details ID format. ID: {}", itemid, e);
		} catch (SQLException e) {
			log.error("DAO: Database error while deleting Item Details. ID: {}", itemid, e);
			throw new DatabaseConnectionException("Database error occurred while deleting Item for ID: " + itemid, e);
		} catch (Exception e) {
			log.error("DAO: Unexpected error while deleting Item Entry. ID: {}", itemid, e);
		}
		return deletionSuccessful;
	}

	public List<ItemBean> getPermaBillEntryDetailsforAdmin(Connection con, ItemBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<ItemBean> list = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("SELECT billno, datevalue, username, "
				+ "COUNT(itemid) AS itemcount, " + "SUM(totalprice) AS totalprice, " + "MAX(status) AS status, "
				+ "MAX(createdat) AS createdat " + "FROM canteenpermabillentry ");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getDatevalue() != null && !bb.getDatevalue().trim().isEmpty()) {
				conditions.add("datevalue = ?");
				parameters.add(bb.getDatevalue());
			}
			if (bb.getItemid() != null && !bb.getItemid().trim().isEmpty()) {
				conditions.add("itemid = ?");
				parameters.add(bb.getItemid());
			}
			if (bb.getStatus() != null && !bb.getStatus().trim().isEmpty()) {
				conditions.add("status = ?");
				parameters.add(bb.getStatus());
			}
			if (bb.getBillno() != null && !bb.getBillno().trim().isEmpty()) {
				conditions.add("billno = ?");
				parameters.add(bb.getBillno());
			}
		}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" WHERE ");
			sqlBuilder.append(String.join(" AND ", conditions));
		}
		// Include username in GROUP BY
		sqlBuilder.append(" GROUP BY billno, datevalue, username ");
		sqlBuilder.append(" ORDER BY datevalue DESC, billno DESC");
		try {
			ps = con.prepareStatement(sqlBuilder.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				ItemBean bean = new ItemBean();
				bean.setBillno(rs.getString("billno"));
				bean.setDatevalue(rs.getString("datevalue"));
				bean.setItemquantity(rs.getString("itemcount"));
				bean.setTotalsaleprice(rs.getString("totalprice"));
				bean.setStatus(rs.getString("status"));
				bean.setCreatedat(rs.getString("createdat"));
				bean.setUsername(rs.getString("username"));
				list.add(bean);
			}
		} catch (SQLException e) {
			log.error("Error retrieving Canteen Permanent Bill details", e);
		} finally {
			close(rs);
			close(ps);
		}
		return list;
	}

	public InvoiceOpenResult updateInvoiceOpenforOrders(Connection con, ItemBean bean) throws SQLException {
		String selectSql = "SELECT status FROM canteeninvoiceentry WHERE invoiceno = ? FOR UPDATE";
		try (PreparedStatement ps = con.prepareStatement(selectSql)) {
			ps.setString(1, bean.getInvoiceno());
			try (ResultSet rs = ps.executeQuery()) {
				if (!rs.next()) {
					return InvoiceOpenResult.NOT_FOUND;
				}
				String currentStatus = rs.getString("status");
				if ("opened".equalsIgnoreCase(currentStatus)) {
					return InvoiceOpenResult.ALREADY_OPENED;
				}
				if ("closed".equalsIgnoreCase(currentStatus)) {
					return InvoiceOpenResult.CLOSED;
				}
				if (!"active".equalsIgnoreCase(currentStatus)) {
					return InvoiceOpenResult.INVALID_STATUS;
				}
			}
		}
		String updateSql = "UPDATE canteeninvoiceentry SET status = ? WHERE invoiceno = ?";
		try (PreparedStatement ps = con.prepareStatement(updateSql)) {
			ps.setString(1, "opened");
			ps.setString(2, bean.getInvoiceno());
			int rows = ps.executeUpdate();
			return rows > 0 ? InvoiceOpenResult.OPENED : InvoiceOpenResult.NOT_FOUND;
		}
	}

	public InvoiceOpenResult updateOpenInvoiceCloseforOrders(Connection con, ItemBean bean) throws SQLException {

		int cinid = Integer.parseInt(bean.getCinid());

		java.sql.Date selectedDate = java.sql.Date.valueOf(bean.getDatevalue());

		// STEP 1: Lock and validate original invoice

		String selectInvoiceSql = "SELECT status FROM canteeninvoiceentry " + "WHERE cinid = ? FOR UPDATE";

		try (PreparedStatement ps = con.prepareStatement(selectInvoiceSql)) {

			ps.setInt(1, cinid);

			try (ResultSet rs = ps.executeQuery()) {

				if (!rs.next()) {
					return InvoiceOpenResult.NOT_FOUND;
				}

				String invoiceStatus = rs.getString("status");

				if ("closed".equalsIgnoreCase(invoiceStatus)) {
					return InvoiceOpenResult.ALREADY_CLOSED;
				}

				if (!"opened".equalsIgnoreCase(invoiceStatus)) {
					return InvoiceOpenResult.INVALID_STATUS;
				}
			}
		}
		// STEP 2: Check daily invoice opening history
		String dailyCheckSql = "SELECT status FROM cantopendcloseentry " + "WHERE cinid = ? AND datevalue = ? "
				+ "ORDER BY copclid DESC FOR UPDATE";
		boolean openedExists = false;
		boolean closedExists = false;
		try (PreparedStatement ps = con.prepareStatement(dailyCheckSql)) {
			ps.setInt(1, cinid);
			ps.setDate(2, selectedDate);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					String dailyStatus = rs.getString("status");
					if ("opened".equalsIgnoreCase(dailyStatus)) {
						openedExists = true;
					}
					if ("closed".equalsIgnoreCase(dailyStatus)) {
						closedExists = true;
					}
				}
			}
		}
		// Already closed: do not insert another row
		if (closedExists) {
			return InvoiceOpenResult.ALREADY_CLOSED;
		}
		// No opening record: closing not allowed
		if (!openedExists) {
			return InvoiceOpenResult.NOT_OPENED_FOR_DATE;
		}
		// STEP 3: Insert NEW closed history record
		// Existing opened record remains unchanged.
		String insertSql = "INSERT INTO cantopendcloseentry (cinid, datevalue, vdrid, invoiceno, itemid, "
				+ "unit, totqty, remitem, gstrate, purchaseprice,totalamount, unitgstprice, totgstprice, "
				+ "saleprice, totalsaleprice, username, status, createdat) " +

				"SELECT " + "cinid, ?, vdrid, invoiceno, itemid, " + "unit, totqty, remitem, gstrate, purchaseprice, "
				+ "totalamount, unitgstprice, totgstprice, " + "saleprice, totalsaleprice, username, ?, NOW() "
				+ "FROM canteeninvoiceentry " + "WHERE cinid = ?";
		try (PreparedStatement ps = con.prepareStatement(insertSql)) {
			ps.setDate(1, selectedDate);
			ps.setString(2, "closed");
			ps.setInt(3, cinid);
			int insertedRows = ps.executeUpdate();
			if (insertedRows <= 0) {
				throw new SQLException("Unable to insert closed invoice history. cinid: " + cinid);
			}
		}
		// STEP 4: Update original invoice status
		String updateInvoiceSql = "UPDATE canteeninvoiceentry " + "SET status = ? " + "WHERE cinid = ? AND status = ?";
		try (PreparedStatement ps = con.prepareStatement(updateInvoiceSql)) {
			ps.setString(1, "closed");
			ps.setInt(2, cinid);
			ps.setString(3, "opened");
			int rows = ps.executeUpdate();
			if (rows <= 0) {
				throw new SQLException("Original invoice closing failed. cinid: " + cinid);
			}
		}
		return InvoiceOpenResult.CLOSED;
	}

	public List<ItemBean> getInvoiceBasedDetails(Connection con, ItemBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<ItemBean> list = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
				"select ci.cinid,ci.datevalue,ci.invoiceno,v.businessname,c.itemid, c.itemname, "
						+ "ci.unit, ci.totqty,ci.remitem,ci.gstrate,"
						+ "ci.purchaseprice,ci.totalamount,ci.unitgstprice,ci.totgstprice,"
						+ "ci.saleprice,ci.totalsaleprice,ci.username,"
						+ "ci.status,ci.createdat from canteeninvoiceentry as ci "
						+ "inner join canteenitemtype as c on c.itemid=ci.itemid "
						+ "inner join vendorprofile as v on v.vdrid=ci.vdrid");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getDatevalue() != null && !bb.getDatevalue().trim().isEmpty()) {
				conditions.add("ci.datevalue = ?");
				parameters.add(bb.getDatevalue());
			}
			if (bb.getCinid() != null && !bb.getCinid().trim().isEmpty()) {
				conditions.add("ci.cinid = ?");
				parameters.add(bb.getCinid());
			}
			if (bb.getItemid() != null && !bb.getItemid().trim().isEmpty()) {
				conditions.add("c.itemid = ?");
				parameters.add(bb.getItemid());
			}
			if (bb.getItemquantity() != null && !bb.getItemquantity().trim().isEmpty()) {
				conditions.add("ci.totqty >= ?");
				parameters.add(bb.getItemquantity());
			}
			if (bb.getStatus() != null && !bb.getStatus().trim().isEmpty()) {
				conditions.add("ci.status = ?");
				parameters.add(bb.getStatus());
			}
			if (bb.getInvoiceno() != null && !bb.getInvoiceno().trim().isEmpty()) {
				conditions.add("ci.invoiceno = ?");
				parameters.add(bb.getInvoiceno());
			}
			if (bb.getVdrid() != null && !bb.getVdrid().trim().isEmpty()) {
				conditions.add("ci.vdrid = ?");
				parameters.add(bb.getVdrid());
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
				ItemBean bean = new ItemBean();
				bean.setDatevalue(rs.getString("ci.datevalue"));
				bean.setInvoiceno(rs.getString("ci.invoiceno"));
				bean.setItemcode(rs.getString("c.itemid"));
				bean.setItemname(rs.getString("c.itemname"));
				bean.setUnittype(rs.getString("ci.unit"));
				bean.setRemitem(rs.getString("ci.remitem"));
				bean.setItemquantity(rs.getString("ci.totqty"));
				bean.setGstrate(rs.getString("ci.gstrate"));
				bean.setPurchasevalue(rs.getString("ci.purchaseprice"));
				bean.setTotalamount(rs.getString("ci.totalamount"));
				bean.setTotgstunitprice(rs.getString("ci.unitgstprice"));
				bean.setTotgstpurchaseprice(rs.getString("ci.totgstprice"));
				bean.setSaleprice(rs.getString("ci.saleprice"));
				bean.setTotalsaleprice(rs.getString("ci.totalsaleprice"));
				bean.setUsername(rs.getString("ci.username"));
				bean.setStatus(rs.getString("ci.status"));
				bean.setCreatedat(rs.getString("ci.createdat"));
				bean.setCinid(rs.getString("ci.cinid"));
				bean.setVendorname(rs.getString("v.businessname"));
				list.add(bean);
			}
		} catch (SQLException e) {
			log.error("Error retrieving Canteen Invoice Item details", e);
		} finally {
			close(rs);
			close(ps);
		}
		return list;
	}

	public List<ItemBean> getSalesBasedDetails(Connection con, ItemBean bb) {

		PreparedStatement ps = null;
		ResultSet rs = null;

		List<ItemBean> list = new ArrayList<>();

		StringBuilder sqlBuilder = new StringBuilder("SELECT " + "ci.cinid AS cinid, " + "cb.billno AS salesbillno, "
				+ "cb.datevalue AS saledate, " + "cb.totqty AS totsaleqty, " + "cb.totalprice AS saleprice, "
				+ "cb.username AS salesusername, " + "i.itemid AS itemid, " + "i.itemname AS itemname, "
				+ "cb.createdat AS salescreatedat, " + "ci.datevalue AS invdate, " + "ci.invoiceno AS purinvoiceno, "
				+ "ci.totqty AS purchaseqty, " + "ci.remitem AS remitem, " + "v.businessname AS vendorname, "
				+ "ci.gstrate AS gstrate, " + "ci.status AS status, " + "ci.createdat AS createdat " +

				"FROM canteeninvoiceentry AS ci " +

				"INNER JOIN canteenitemtype AS i " + "ON i.itemid = ci.itemid " +

				"INNER JOIN vendorprofile AS v " + "ON v.vdrid = ci.vdrid " +

				"LEFT JOIN canteenpermabillentry AS cb " + "ON cb.cinid = ci.cinid " + "AND cb.itemid = ci.itemid ");

		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();

		if (bb != null) {

			if (bb.getSalesdate() != null && !bb.getSalesdate().trim().isEmpty()) {

				conditions.add("ci.datevalue = ?");
				parameters.add(bb.getSalesdate());
			}

			if (bb.getItemid() != null && !bb.getItemid().trim().isEmpty()) {

				conditions.add("ci.itemid = ?");
				parameters.add(bb.getItemid());
			}

			if (bb.getStatus() != null && !bb.getStatus().trim().isEmpty()) {

				conditions.add("ci.status = ?");
				parameters.add(bb.getStatus());
			}

			if (bb.getPurinvoiceno() != null && !bb.getPurinvoiceno().trim().isEmpty()) {

				conditions.add("ci.invoiceno = ?");
				parameters.add(bb.getPurinvoiceno());
			}

			if (bb.getVdrid() != null && !bb.getVdrid().trim().isEmpty()) {

				conditions.add("ci.vdrid = ?");
				parameters.add(bb.getVdrid());
			}
		}

		if (!conditions.isEmpty()) {
			sqlBuilder.append(" WHERE ");
			sqlBuilder.append(String.join(" AND ", conditions));
		}

		sqlBuilder.append(" ORDER BY ci.cinid DESC");

		try {

			ps = con.prepareStatement(sqlBuilder.toString());

			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}

			rs = ps.executeQuery();

			while (rs.next()) {

				ItemBean bean = new ItemBean();

				bean.setSalesbillno(rs.getString("salesbillno"));
				bean.setSalesdate(rs.getString("saledate"));

				bean.setItemcode(rs.getString("itemid"));
				bean.setItemname(rs.getString("itemname"));

				bean.setTotsaleqty(rs.getString("totsaleqty"));
				bean.setSaleprice(rs.getString("saleprice"));

				bean.setPurinvoiceno(rs.getString("purinvoiceno"));
				bean.setVendorname(rs.getString("vendorname"));

				bean.setUsername(rs.getString("salesusername"));
				bean.setStatus(rs.getString("status"));

				bean.setCreatedat(rs.getString("createdat"));

				// Purchase invoice details
				bean.setRemitem(rs.getString("remitem"));

				list.add(bean);
			}

		} catch (SQLException e) {

			log.error("Error retrieving Canteen Invoice Item details", e);

		} finally {

			close(rs);
			close(ps);
		}

		return list;
	}

	/*
	 * public InvoiceOpenResult updateCinidOpenforOrders(Connection con, ItemBean
	 * bean) throws SQLException { String selectSql =
	 * "select status from canteeninvoiceentry where cinid = ? for update"; try
	 * (PreparedStatement ps = con.prepareStatement(selectSql)) { ps.setString(1,
	 * bean.getCinid()); try (ResultSet rs = ps.executeQuery()) { if (!rs.next()) {
	 * return InvoiceOpenResult.NOT_FOUND; } String currentStatus =
	 * rs.getString("status"); if ("opened".equalsIgnoreCase(currentStatus)) {
	 * return InvoiceOpenResult.ALREADY_OPENED; } if
	 * ("closed".equalsIgnoreCase(currentStatus)) { return InvoiceOpenResult.CLOSED;
	 * } if (!"active".equalsIgnoreCase(currentStatus)) { return
	 * InvoiceOpenResult.INVALID_STATUS; } } } String updateSql =
	 * "update canteeninvoiceentry set status = ? where cinid = ?"; try
	 * (PreparedStatement ps = con.prepareStatement(updateSql)) { ps.setString(1,
	 * "opened"); ps.setString(2, bean.getCinid()); int rows = ps.executeUpdate();
	 * return rows > 0 ? InvoiceOpenResult.OPENED : InvoiceOpenResult.NOT_FOUND; } }
	 */

	public InvoiceOpenResult updateCinidOpenforOrders(Connection con, ItemBean bean) throws SQLException {
		// STEP 1: Lock and validate invoice
		String selectSql = "select status, remitem from canteeninvoiceentry where cinid = ? for update";
		try (PreparedStatement ps = con.prepareStatement(selectSql)) {
			ps.setString(1, bean.getCinid());
			try (ResultSet rs = ps.executeQuery()) {
				if (!rs.next()) {
					return InvoiceOpenResult.NOT_FOUND;
				}
				String currentStatus = rs.getString("status");
				double remitem = rs.getDouble("remitem");
				if ("opened".equalsIgnoreCase(currentStatus)) {
					return InvoiceOpenResult.ALREADY_OPENED;
				}
				if ("closed".equalsIgnoreCase(currentStatus) && remitem == 0) {
					/*
					 * if (remitem == 0) { return InvoiceOpenResult.SOLD_OUT; }
					 */
					return InvoiceOpenResult.SOLD_OUT;
				}
				/*
				 * if (!"active".equalsIgnoreCase(currentStatus)) { return
				 * InvoiceOpenResult.INVALID_STATUS; }
				 */
			}
		}

		// STEP 2: Check duplicate cinid for selected date
		String checkSql = "select count(*) from cantopendcloseentry where cinid = ? and datevalue = ?";
		try (PreparedStatement ps = con.prepareStatement(checkSql)) {
			ps.setInt(1, Integer.parseInt(bean.getCinid()));
			ps.setDate(2, java.sql.Date.valueOf(bean.getDatevalue()));
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next() && rs.getInt(1) > 0) {
					return InvoiceOpenResult.ALREADY_OPENED;
				}
			}
		}
		// STEP 3: Insert selected invoice into daily opening table
		String insertSql = "insert into cantopendcloseentry (cinid, datevalue, vdrid, invoiceno, itemid, "
				+ "unit, totqty, remitem, gstrate, purchaseprice, totalamount, unitgstprice, totgstprice, "
				+ "saleprice, totalsaleprice, username, status, createdat) SELECT "
				+ "cinid, ?, vdrid, invoiceno, itemid, unit, totqty, remitem, gstrate, purchaseprice, "
				+ "totalamount, unitgstprice, totgstprice, saleprice, totalsaleprice, username, ?, now() "
				+ "from canteeninvoiceentry where cinid = ?";
		try (PreparedStatement ps = con.prepareStatement(insertSql)) {
			ps.setDate(1, java.sql.Date.valueOf(bean.getDatevalue()));
			ps.setString(2, "opened");
			ps.setInt(3, Integer.parseInt(bean.getCinid()));
			int insertedRows = ps.executeUpdate();
			if (insertedRows <= 0) {
				throw new SQLException("Invoice details insertion failed for cinid: " + bean.getCinid());
			}
		}
		// STEP 4: Update original invoice status
		String updateSql = "update canteeninvoiceentry set status = ? where cinid = ?";
		try (PreparedStatement ps = con.prepareStatement(updateSql)) {
			ps.setString(1, "opened");
			ps.setInt(2, Integer.parseInt(bean.getCinid()));
			int rows = ps.executeUpdate();
			if (rows <= 0) {
				throw new SQLException("Invoice status update failed.");
			}
		}
		return InvoiceOpenResult.OPENED;
	}

	public List<ItemBean> getDateBasOpendClosed(Connection con, ItemBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<ItemBean> list = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
				"select co.copclid,co.datevalue,v.businessname,co.invoiceno,i.itemname,"
						+ "co.totqty,co.unit,co.remitem,co.status from cantopendcloseentry as co "
						+ "inner join canteeninvoiceentry as ci on ci.cinid=co.cinid "
						+ "inner join canteenitemtype as i on i.itemid=co.itemid "
						+ "inner join vendorprofile as v on v.vdrid=ci.vdrid");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getDatevalue() != null && !bb.getDatevalue().trim().isEmpty()) {
				conditions.add("co.datevalue = ?");
				parameters.add(bb.getDatevalue());
			}
			if (bb.getStatus() != null && !bb.getStatus().trim().isEmpty()) {
				conditions.add("co.status = ?");
				parameters.add(bb.getStatus());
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
				ItemBean bean = new ItemBean();
				bean.setDatevalue(rs.getString("co.datevalue"));
				bean.setItemname(rs.getString("i.itemname"));
				bean.setVendorname(rs.getString("v.businessname"));
				bean.setInvoiceno(rs.getString("co.invoiceno"));
				bean.setTotqty(rs.getString("co.totqty"));
				bean.setUnittype(rs.getString("co.unit"));
				bean.setRemitem(rs.getString("co.remitem"));
				bean.setStatus(rs.getString("co.status"));
				bean.setCopclid(rs.getString("co.copclid"));
				list.add(bean);
			}
		} catch (SQLException e) {
			log.error("Error retrieving Canteen Invoice Item details", e);
		} finally {
			close(rs);
			close(ps);
		}
		return list;
	}

	public List<ItemBean> getCafeUniqueInvoiceDetails(ItemBean bb) {
		List<ItemBean> baseClasses = new ArrayList<>();
		String sql = "SELECT DISTINCT c.invoiceno FROM canteeninvoiceentry c "
				+ "INNER JOIN vendorprofile v ON v.vdrid = c.vdrid " + "WHERE c.vdrid = ? ORDER BY c.invoiceno DESC";
		try (Connection cn = new DBConnection().getconnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
			ps.setString(1, bb.getVdrid());
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					ItemBean currentBb = new ItemBean();
					// currentBb.setVdrid(rs.getString("vdrid"));
					currentBb.setInvoiceno(rs.getString("invoiceno"));
					// currentBb.setVendorname(rs.getString("businessname"));
					baseClasses.add(currentBb);
				}
			}
		} catch (SQLException e) {
			log.error("Error retrieving unique cafe invoice details", e);
		}
		return baseClasses;
	}

	public List<ItemBean> getCafeInvoiceDetails(ItemBean bb) {
		List<ItemBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("SELECT c.cinid, c.datevalue, c.vdrid, c.invoiceno, "
				+ "c.itemid, c.unit, c.totqty, c.remitem, c.gstrate, "
				+ "c.purchaseprice, c.totalamount, c.unitgstprice, " + "c.totgstprice, c.saleprice, c.totalsaleprice, "
				+ "c.username, c.status, c.createdat, " + "v.businessname, ci.itemname "
				+ "FROM canteeninvoiceentry AS c " + "INNER JOIN canteenitemtype AS ci ON ci.itemid = c.itemid "
				+ "INNER JOIN vendorprofile AS v ON v.vdrid = c.vdrid ");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
				conditions.add("c.vdrid = ?");
				parameters.add(bb.getVdrid());
			}
			if (bb.getItemid() != null && !bb.getItemid().isEmpty()) {
				conditions.add("c.itemid = ?");
				parameters.add(bb.getItemid());
			}
			if (bb.getCinid() != null && !bb.getCinid().isEmpty()) {
				conditions.add("c.cinid = ?");
				parameters.add(bb.getCinid());
			}
			if (bb.getInvoiceno() != null && !bb.getInvoiceno().isEmpty()) {
				conditions.add("c.invoiceno = ?");
				parameters.add(bb.getInvoiceno());
			}
		}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions));
		}
		try (Connection cn = new DBConnection().getconnection();
				PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {
			for (int i = 0; i < parameters.size(); i++) {
				s.setObject(i + 1, parameters.get(i));
			}
			try (ResultSet rs = s.executeQuery()) {
				while (rs.next()) {
					ItemBean currentBb = new ItemBean();
					currentBb.setCinid(rs.getString("cinid"));
					currentBb.setDatevalue(rs.getString("datevalue"));
					currentBb.setVendorname(rs.getString("businessname"));
					currentBb.setInvoiceno(rs.getString("invoiceno"));
					currentBb.setUnittype(rs.getString("unit"));
					currentBb.setTotqty(rs.getString("totqty"));
					currentBb.setRemitem(rs.getString("remitem"));
					currentBb.setGstrate(rs.getString("gstrate"));
					currentBb.setPurchasevalue(rs.getString("purchaseprice"));
					currentBb.setTotalamount(rs.getString("totalamount"));
					currentBb.setTotgstunitprice(rs.getString("unitgstprice"));
					currentBb.setTotgstpurchaseprice(rs.getString("totgstprice"));
					currentBb.setSaleprice(rs.getString("saleprice"));
					currentBb.setTotalsaleprice(rs.getString("totalsaleprice"));
					currentBb.setStatus(rs.getString("status"));
					currentBb.setItemid(rs.getString("itemid"));
					currentBb.setItemname(rs.getString("itemname"));
					baseClasses.add(currentBb);
				}
			}
		} catch (SQLException e) {
			log.error("Error retrieving cafe invoice details", e);
		}
		return baseClasses;
	}

	public InvoiceOpenResult updateInvoiceReturnItems(Connection con, ItemBean bean) throws SQLException {
		int cinid = Integer.parseInt(bean.getCinid());
		int vdrid = Integer.parseInt(bean.getVdrid());
		int itemid = Integer.parseInt(bean.getItemid());
		double returnQty = Double.parseDouble(bean.getRetitemqty());
		java.sql.Date selectedDate = java.sql.Date.valueOf(bean.getDatevalue());
		if (returnQty <= 0) {
			throw new IllegalArgumentException("Returning quantity must be greater than zero.");
		}
		if (con == null) {
			throw new SQLException("Database connection is null.");
		}
		try {
			// STEP 1: Lock and retrieve original invoice
			String selectSql = "SELECT remitem, returnitem, vdrid, itemid, " + "username, status "
					+ "FROM canteeninvoiceentry " + "WHERE cinid = ? FOR UPDATE";
			double currentRemItem;
			double currentReturnItem;
			int dbVdrid;
			int dbItemid;
			String username;
			String invoiceStatus;
			try (PreparedStatement ps = con.prepareStatement(selectSql)) {
				ps.setInt(1, cinid);
				try (ResultSet rs = ps.executeQuery()) {
					if (!rs.next()) {
						log.warn("Invoice not found. cinid: {}", cinid);
						return InvoiceOpenResult.NOT_FOUND;
					}
					currentRemItem = rs.getDouble("remitem");
					currentReturnItem = rs.getDouble("returnitem");
					dbVdrid = rs.getInt("vdrid");
					dbItemid = rs.getInt("itemid");
					username = rs.getString("username");
					invoiceStatus = rs.getString("status");
				}
			}
			// STEP 2: Validate vendor and item
			if (dbVdrid != vdrid || dbItemid != itemid) {
				log.warn("Invoice vendor/item mismatch. cinid: {}, vdrid: {}, itemid: {}", cinid, vdrid, itemid);
				return InvoiceOpenResult.ITEM_NOT_CLOSED_FOR_SALES;
			}
			// STEP 3: Validate invoice status
			if (invoiceStatus == null || !"closed".equalsIgnoreCase(invoiceStatus.trim())) {
				log.warn("Invoice is not opened. cinid: {}, status: {}", cinid, invoiceStatus);
				return InvoiceOpenResult.ITEM_NOT_CLOSED_FOR_SALES;
			}
			// STEP 4: Validate remaining quantity
			if (returnQty > currentRemItem) {
				log.warn("Return quantity exceeds remaining quantity. cinid: {}, remaining: {}, return: {}", cinid,
						currentRemItem, returnQty);
				return InvoiceOpenResult.ITEM_NOT_CLOSED_FOR_SALES;
			}
			// STEP 5: Calculate updated quantities
			double updatedRemItem = currentRemItem - returnQty;
			double updatedReturnItem = currentReturnItem + returnQty;
			// STEP 6: Update original invoice
			String updateSql = "UPDATE canteeninvoiceentry " + "SET remitem = ?, returnitem = ? " + "WHERE cinid = ?";
			try (PreparedStatement ps = con.prepareStatement(updateSql)) {
				ps.setDouble(1, updatedRemItem);
				ps.setDouble(2, updatedReturnItem);
				ps.setInt(3, cinid);
				int rows = ps.executeUpdate();
				if (rows != 1) {
					throw new SQLException("Invoice update failed. cinid: " + cinid);
				}
			}
			log.info("Invoice updated. cinid: {}, remaining: {}, returned: {}", cinid, updatedRemItem,
					updatedReturnItem);
			// STEP 7: Insert return details
			String insertSql = "INSERT INTO cantreturnentry " + "(cinid, datevalue, vdrid, itemid, retitem, "
					+ "username, status, createdat) " + "VALUES (?, ?, ?, ?, ?, ?, ?, NOW())";
			try (PreparedStatement ps = con.prepareStatement(insertSql)) {
				ps.setInt(1, cinid);
				ps.setDate(2, selectedDate);
				ps.setInt(3, dbVdrid);
				ps.setInt(4, dbItemid);
				ps.setDouble(5, returnQty);
				ps.setString(6, username);
				ps.setString(7, "returned");
				int rows = ps.executeUpdate();
				if (rows != 1) {
					throw new SQLException("Return entry insertion failed. cinid: " + cinid);
				}
			}
			log.info("Return entry inserted successfully. cinid: {}, quantity: {}", cinid, returnQty);
			// STEP 8: Return success to service
			return InvoiceOpenResult.RETURNED;
		} catch (SQLException e) {
			log.error("SQL ERROR in updateInvoiceReturnItems. cinid: {}", cinid, e);
			throw e;
		} catch (Exception e) {
			log.error("ERROR in updateInvoiceReturnItems. cinid: {}", cinid, e);
			throw new SQLException("Unable to process invoice return.", e);
		}
	}

	public List<ItemBean> getCanteenReturnItemCheck(Connection con, ItemBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<ItemBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("select careid,retitem from cantreturnentry");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null && bb.getCinid() != null && !bb.getCinid().isEmpty()) {
			conditions.add("cinid = ?");
			parameters.add(bb.getCinid());
		}
		if (bb != null && bb.getItemid() != null && !bb.getItemid().isEmpty()) {
			conditions.add("itemid = ?");
			parameters.add(bb.getItemid());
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
				ItemBean currentBb = new ItemBean();
				currentBb.setCareid(rs.getString("careid"));
				currentBb.setRetitemqty(rs.getString("retitem"));
				baseClasses.add(currentBb);
			}
		} catch (SQLException f) {
			log.error("Error retrieving details on getCanteenReturnItemCheck this method and CanteenDao:-f "
					+ f.getMessage());
		} finally {
			if (rs != null)
				try {
					rs.close();
				} catch (SQLException e) {
					log.info("getCanteenReturnItemCheck this method shows error on CanteenDao -e " + e.getMessage());
				}
			if (ps != null)
				try {
					ps.close();
				} catch (SQLException e1) {
					log.info("getCanteenReturnItemCheck this method shows error on CanteenDao -e1 " + e1.getMessage());
				}
		}
		return baseClasses;
	}

	public List<ItemBean> getCanteenReturnItemDetails(Connection con, ItemBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<ItemBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
				"select c.datevalue as datevalue,careid,itemname,businessname,retitem, "
						+ "c.username as username,ci.invoiceno as invoiceno,ci.status from cantreturnentry as c "
						+ "inner join canteeninvoiceentry as ci on ci.cinid=c.cinid "
						+ "inner join canteenitemtype as it on it.itemid=ci.itemid "
						+ "inner join vendorprofile as v on v.vdrid=ci.vdrid ");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null && bb.getCareid() != null && !bb.getCareid().isEmpty()) {
			conditions.add("careid = ?");
			parameters.add(bb.getCareid());
		}
		if (bb != null && bb.getCinid() != null && !bb.getCinid().isEmpty()) {
			conditions.add("cinid = ?");
			parameters.add(bb.getCinid());
		}
		if (bb != null && bb.getItemid() != null && !bb.getItemid().isEmpty()) {
			conditions.add("itemid = ?");
			parameters.add(bb.getItemid());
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
				ItemBean currentBb = new ItemBean();
				currentBb.setCareid(rs.getString("careid"));
				currentBb.setItemname(rs.getString("itemname"));
				currentBb.setDatevalue(rs.getString("datevalue"));
				currentBb.setVendorname(rs.getString("businessname"));
				currentBb.setRetitemqty(rs.getString("retitem"));
				currentBb.setInvoiceno(rs.getString("invoiceno"));
				currentBb.setUsername(rs.getString("username"));
				currentBb.setStatus(rs.getString("ci.status"));
				baseClasses.add(currentBb);
			}
		} catch (SQLException e) {
			log.error("Error retrieving details on getCanteenReturnItemDetails" + " this method and CanteenDao: "
					+ e.getMessage());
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

	public boolean deleteCanteenReturnItemDetails(Connection con, ItemBean sb) {
		String careid = sb.getCareid();
		if (careid == null || careid.trim().isEmpty()) {
			log.warn("DAO: Invalid careid.");
			return false;
		}
		try {
			long parsedCareid = Long.parseLong(careid.trim());
			String cinid;
			String itemid;
			BigDecimal returnQty;
			// STEP 1: Get return entry details
			String selectReturnSQL = "SELECT cinid, itemid, retitem "
					+ "FROM cantreturnentry WHERE careid = ? FOR UPDATE";
			try (PreparedStatement ps = con.prepareStatement(selectReturnSQL)) {
				ps.setLong(1, parsedCareid);
				try (ResultSet rs = ps.executeQuery()) {

					if (!rs.next()) {
						log.warn("DAO: Return record not found. careid: {}", careid);
						return false;
					}

					cinid = rs.getString("cinid");
					itemid = rs.getString("itemid");
					returnQty = rs.getBigDecimal("retitem");
				}
			}
			if (returnQty == null || returnQty.compareTo(BigDecimal.ZERO) <= 0) {
				log.warn("DAO: Invalid return quantity. careid: {}", careid);
				return false;
			}
			// STEP 2: Get invoice item quantities
			BigDecimal invoiceReturnQty;
			BigDecimal invoiceRemainingQty;
			String selectInvoiceSQL = "SELECT returnitem, remitem " + "FROM canteeninvoiceentry "
					+ "WHERE cinid = ? AND itemid = ? FOR UPDATE";
			try (PreparedStatement ps = con.prepareStatement(selectInvoiceSQL)) {
				ps.setString(1, cinid);
				ps.setString(2, itemid);
				try (ResultSet rs = ps.executeQuery()) {
					if (!rs.next()) {
						log.warn("DAO: Invoice item not found. cinid: {}, itemid: {}", cinid, itemid);
						return false;
					}
					invoiceReturnQty = rs.getBigDecimal("returnitem");
					invoiceRemainingQty = rs.getBigDecimal("remitem");
				}
			}
			if (invoiceReturnQty == null || invoiceRemainingQty == null) {
				log.warn("DAO: Invoice quantities cannot be null. cinid: {}, itemid: {}", cinid, itemid);
				return false;
			}
			// STEP 3: Validate return quantity
			if (returnQty.compareTo(invoiceReturnQty) > 0) {
				log.warn(
						"DAO: Return quantity exceeds invoice return quantity. careid: {}, returnQty: {}, invoiceReturnQty: {}",
						careid, returnQty, invoiceReturnQty);
				return false;
			}
			// STEP 4: Calculate updated quantities
			BigDecimal updatedReturnQty = invoiceReturnQty.subtract(returnQty);
			BigDecimal updatedRemainingQty = invoiceRemainingQty.add(returnQty);
			// STEP 5: Update canteeninvoiceentry
			String updateSQL = "UPDATE canteeninvoiceentry " + "SET returnitem = ?, remitem = ? "
					+ "WHERE cinid = ? AND itemid = ?";
			try (PreparedStatement ps = con.prepareStatement(updateSQL)) {
				ps.setBigDecimal(1, updatedReturnQty);
				ps.setBigDecimal(2, updatedRemainingQty);
				ps.setString(3, cinid);
				ps.setString(4, itemid);
				int updatedRows = ps.executeUpdate();
				if (updatedRows != 1) {
					log.warn("DAO: Invoice quantity update failed. cinid: {}, itemid: {}", cinid, itemid);
					return false;
				}
			}
			// STEP 6: Delete from cantreturnentry
			String deleteSQL = "DELETE FROM cantreturnentry WHERE careid = ?";
			try (PreparedStatement ps = con.prepareStatement(deleteSQL)) {
				ps.setLong(1, parsedCareid);
				int deletedRows = ps.executeUpdate();
				if (deletedRows > 0) {
					log.info("DAO: Return item deleted successfully. careid: {}, " + "returnitem: {}, remitem: {}",
							careid, updatedReturnQty, updatedRemainingQty);
					return true;
				}
			}
			log.warn("DAO: Failed to delete return record. careid: {}", careid);
		} catch (NumberFormatException e) {
			log.error("DAO: Invalid careid format: {}", careid, e);
		} catch (SQLException e) {
			log.error("DAO: Database error while deleting return item. careid: {}", careid, e);
			throw new DatabaseConnectionException("Database error while deleting Canteen Return Item.", e);
		}
		return false;
	}

	public int getTodayPermaBillCount(Connection con) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		int count = 0;
		String sql = "SELECT COUNT(DISTINCT billno) AS totalbillcount " + "FROM canteenpermabillentry "
				+ "WHERE datevalue = CURDATE()";
		try {
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();
			if (rs.next()) {
				count = rs.getInt("totalbillcount");
			}
		} catch (SQLException e) {
			log.error("Error retrieving today's permanent bill count", e);
		} finally {
			close(rs);
			close(ps);
		}
		return count;
	}

	public int getTodayTotalPurchaseBillCount(Connection con) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		int count = 0;
		String sql = "SELECT COUNT(DISTINCT invoiceno) AS totalbillcount " + "FROM canteeninvoiceentry "
				+ "WHERE datevalue = CURDATE()";
		try {
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();
			if (rs.next()) {
				count = rs.getInt("totalbillcount");
			}
		} catch (SQLException e) {
			log.error("Error retrieving today's permanent bill count", e);
		} finally {
			close(rs);
			close(ps);
		}
		return count;
	}

	public double getTodayTotalPurchaseAmount(Connection con) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		double totalAmount = 0.0;
		String sql = "SELECT COALESCE(SUM(totgstprice), 0) AS totalpurchase " + "FROM canteeninvoiceentry "
				+ "WHERE datevalue = CURDATE()";
		try {
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();
			if (rs.next()) {
				totalAmount = rs.getDouble("totalpurchase");
			}
		} catch (SQLException e) {
			log.error("Error retrieving today's total purchase amount", e);
		} finally {
			close(rs);
			close(ps);
		}
		return totalAmount;
	}

	public int getTodayTotalPurchaseItemCount(Connection con) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		int count = 0;
		String sql = "SELECT sum(totqty) AS totalcount " + "FROM canteeninvoiceentry " + "WHERE datevalue = CURDATE()";
		try {
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();
			if (rs.next()) {
				count = rs.getInt("totalcount");
			}
		} catch (SQLException e) {
			log.error("Error retrieving today's purchase entry count", e);
		} finally {
			close(rs);
			close(ps);
		}
		return count;
	}

	public double getCurrentMonthTotalPurchaseAmount(Connection con) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		double totalAmount = 0.0;
		String sql = "SELECT COALESCE(SUM(totgstprice), 0) AS totalpurchase " + "FROM canteeninvoiceentry "
				+ "WHERE MONTH(datevalue) = MONTH(CURDATE()) " + "AND YEAR(datevalue) = YEAR(CURDATE())";

		try {
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();

			if (rs.next()) {
				totalAmount = rs.getDouble("totalpurchase");
			}

		} catch (SQLException e) {
			log.error("Error retrieving current month's total purchase amount", e);
		} finally {
			close(rs);
			close(ps);
		}

		return totalAmount;
	}

	public int getTodayTotalItemsOpened(Connection con) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		int count = 0;
		String sql = "SELECT sum(remitem) AS totalcount " + "FROM cantopendcloseentry "
				+ "WHERE datevalue = CURDATE() and status='opened'";
		try {
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();
			if (rs.next()) {
				count = rs.getInt("totalcount");
			}
		} catch (SQLException e) {
			log.error("Error retrieving today's items opened", e);
		} finally {
			close(rs);
			close(ps);
		}
		return count;
	}

	public double getTodayTotalSalesAmount(Connection con) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		double totalAmount = 0.0;
		String sql = "SELECT COALESCE(SUM(totalprice), 0) AS totalsales "
				+ "FROM canteenpermabillentry WHERE datevalue = CURDATE()";
		try {
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();
			if (rs.next()) {
				totalAmount = rs.getDouble("totalsales");
			}
		} catch (SQLException e) {
			log.error("Error retrieving today's total sales amount", e);
		} finally {
			close(rs);
			close(ps);
		}
		return totalAmount;
	}

	public double getTodayTotalSalesItemCount(Connection con) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		double totalAmount = 0.0;
		String sql = "SELECT COALESCE(SUM(totqty), 0) AS totalsales "
				+ "FROM canteenpermabillentry WHERE datevalue = CURDATE()";
		try {
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();
			if (rs.next()) {
				totalAmount = rs.getDouble("totalsales");
			}
		} catch (SQLException e) {
			log.error("Error retrieving today's total sales amount", e);
		} finally {
			close(rs);
			close(ps);
		}
		return totalAmount;
	}

	public double getCurrentMonthTotalSalesAmount(Connection con) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		double totalAmount = 0.0;
		String sql = "SELECT COALESCE(SUM(totalprice), 0) AS totalsales " + "FROM canteenpermabillentry "
				+ "WHERE MONTH(datevalue) = MONTH(CURDATE()) " + "AND YEAR(datevalue) = YEAR(CURDATE())";
		try {
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();

			if (rs.next()) {
				totalAmount = rs.getDouble("totalsales");
			}

		} catch (SQLException e) {
			log.error("Error retrieving current month's total purchase amount", e);
		} finally {
			close(rs);
			close(ps);
		}

		return totalAmount;
	}

	public int getTodayTotalItemsClosed(Connection con) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		int count = 0;
		String sql = "SELECT sum(remitem) AS totalcount FROM cantopendcloseentry "
				+ "WHERE datevalue = CURDATE() and status='closed'";
		try {
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();
			if (rs.next()) {
				count = rs.getInt("totalcount");
			}
		} catch (SQLException e) {
			log.error("Error retrieving today's items closed", e);
		} finally {
			close(rs);
			close(ps);
		}
		return count;
	}

	public List<ItemBean> getTodayOpendClosed(Connection con, ItemBean bb) {
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    List<ItemBean> list = new ArrayList<>();
	    StringBuilder sqlBuilder = new StringBuilder(
	        "SELECT co.copclid, co.datevalue, v.businessname, " +
	        "co.invoiceno, i.itemname, co.itemid, co.totqty, " +
	        "co.unit, co.remitem, co.status, co.saleprice " +
	        "FROM cantopendcloseentry co " +
	        "INNER JOIN canteeninvoiceentry ci ON ci.cinid = co.cinid " +
	        "INNER JOIN canteenitemtype i ON i.itemid = co.itemid " +
	        "INNER JOIN vendorprofile v ON v.vdrid = ci.vdrid " +
	        "WHERE DATE(co.datevalue) = CURDATE() ");
	    List<Object> parameters = new ArrayList<>();
	    if (bb != null && bb.getStatus() != null
	            && !bb.getStatus().trim().isEmpty()) {
	        sqlBuilder.append(" AND co.status = ?");
	        parameters.add(bb.getStatus().trim());
	    }
	    try {
	        ps = con.prepareStatement(sqlBuilder.toString());
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        rs = ps.executeQuery();
	        while (rs.next()) {
	            ItemBean bean = new ItemBean();
	            bean.setDatevalue(rs.getString("datevalue"));
	            bean.setItemname(rs.getString("itemname"));
	            bean.setItemid(rs.getString("itemid"));
	            bean.setVendorname(rs.getString("businessname"));
	            bean.setInvoiceno(rs.getString("invoiceno"));
	            bean.setTotqty(rs.getString("totqty"));
	            bean.setUnittype(rs.getString("unit"));
	            bean.setRemitem(rs.getString("remitem"));
	            bean.setStatus(rs.getString("status"));
	            bean.setCopclid(rs.getString("copclid"));
	            bean.setSaleprice(rs.getString("saleprice"));
	            list.add(bean);
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving Canteen Open Close details", e);
	    } finally {
	        close(rs);
	        close(ps);
	    }
	    return list;
	}

	public List<ItemBean> getTodayVendorWiseSummary(Connection con, ItemBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<ItemBean> list = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
				"select v.vdrid, v.businessname, sum(ci.totgstprice) AS totaltgstprice, "
						+ "count(distinct ci.invoiceno) as totalbills from canteeninvoiceentry ci "
						+ "inner join vendorprofile v on v.vdrid = ci.vdrid ");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getDatevalue() != null && !bb.getDatevalue().trim().isEmpty()) {
				conditions.add("DATE(ci.datevalue) = ?");
				parameters.add(bb.getDatevalue());
			}
			if (bb.getStatus() != null && !bb.getStatus().trim().isEmpty()) {
				conditions.add("ci.status = ?");
				parameters.add(bb.getStatus());
			}
		}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" WHERE ");
			sqlBuilder.append(String.join(" AND ", conditions));
		}
		sqlBuilder.append(" GROUP BY v.vdrid, v.businessname ");
		sqlBuilder.append(" ORDER BY v.businessname");
		try {
			ps = con.prepareStatement(sqlBuilder.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				ItemBean bean = new ItemBean();
				bean.setVendorname(rs.getString("businessname"));
				bean.setVdrid(rs.getString("vdrid"));
				bean.setTotalamount(rs.getString("totaltgstprice"));
				bean.setTotalbills(rs.getString("totalbills"));
				list.add(bean);
			}
		} catch (SQLException e) {
			log.error("Error retrieving vendor-wise GST summary", e);
		} finally {
			close(rs);
			close(ps);
		}
		return list;
	}

	public ItemBean getCafeItemDetails(String itemid) {
		ItemBean bbean = null;
		try (Connection c = new DBConnection().getconnection();
				PreparedStatement ps = c.prepareStatement("select itemid from canteenitemtype where itemid=? ")) {
			ps.setString(1, itemid);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					bbean = new ItemBean();
					bbean.setItemid(rs.getString("itemid"));
				}
			}
		} catch (SQLException e) {
			log.error("Database error during fetching Item Id for '" + itemid + "': " + e);
		}
		return bbean;
	}

	public boolean updateItemPhotoDetail(ItemBean cb) {
		Connection c = null;
		PreparedStatement ps = null;
		boolean updateSuccessfulm = false;
		String itemid = cb.getItemid();
		ItemBean sbean = null;
		try {
			sbean = new ItemBean();
			c = new DBConnection().getconnection();
			ps = c.prepareStatement("update canteenitemtype set filename=? where itemid=?");
			c.setAutoCommit(false);
			ps.setString(1, cb.getPhoto());
			ps.setString(2, itemid);
			int rowsAffected = ps.executeUpdate();
			if (rowsAffected > 0) {
				updateSuccessfulm = true;
				c.commit();
				sbean.setItemid(cb.getItemid());
			} else {
				c.rollback();
				updateSuccessfulm = false;
			}
		} catch (SQLException e) {
			log.error("SQL Error during Item photo details update : " + itemid, e);
			try {
				if (c != null && !c.isClosed()) {
					log.info("Attempting rollback for Item photo id details: " + itemid);
					c.rollback();
				}
			} catch (SQLException rollbackEx) {
				log.error("Error during rollback for Item photo details id: " + itemid, rollbackEx);
			}

			throw new DatabaseConnectionException(
					"Database error occurred while updating Item photo details for ID: " + itemid, e);

		} finally {
			new DBConnection().closeConnection(c);
		}
		return updateSuccessfulm;
	}

	public List<ItemBean> getInvPrftdLossDetails(Connection con, ItemBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<ItemBean> list = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("SELECT c.datevalue, c.vdrid, c.invoiceno, v.businessname, " +
		    "SUM(p.totqty) AS soldqty, SUM(p.totalprice) AS totalsales, SUM(p.totqty * c.unitgstprice) AS totalpurchase, " +
		    "SUM(p.totalprice) - SUM(p.totqty * c.unitgstprice) AS profitloss, " +
		    "CASE WHEN SUM(p.totalprice) > SUM(p.totqty * c.unitgstprice) THEN 'PROFIT' " +
		    "WHEN SUM(p.totalprice) < SUM(p.totqty * c.unitgstprice) THEN 'LOSS' " +
		    "ELSE 'NO PROFIT NO LOSS' END AS result FROM canteeninvoiceentry c " +
		    "INNER JOIN canteenpermabillentry p " +
		    "ON c.cinid = p.cinid AND c.itemid = p.itemid " +
		    "INNER JOIN vendorprofile v ON v.vdrid = c.vdrid ");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
		    if (bb.getDatevalue() != null && !bb.getDatevalue().trim().isEmpty()) {
		        conditions.add("c.datevalue = ?");
		        parameters.add(bb.getDatevalue());
		    }
		    if (bb.getCinid() != null && !bb.getCinid().trim().isEmpty()) {
		        conditions.add("c.cinid = ?");
		        parameters.add(bb.getCinid());
		    }
		    if (bb.getItemid() != null && !bb.getItemid().trim().isEmpty()) {
		        conditions.add("c.itemid = ?");
		        parameters.add(bb.getItemid());
		    }
		    if (bb.getInvoiceno() != null && !bb.getInvoiceno().trim().isEmpty()) {
		        conditions.add("c.invoiceno = ?");
		        parameters.add(bb.getInvoiceno());
		    }

		    if (bb.getVdrid() != null && !bb.getVdrid().trim().isEmpty()) {
		        conditions.add("c.vdrid = ?");
		        parameters.add(bb.getVdrid());
		    }
		}

		if (!conditions.isEmpty()) {
		    sqlBuilder.append(" WHERE ");
		    sqlBuilder.append(String.join(" AND ", conditions));
		}

		sqlBuilder.append(
		    " GROUP BY c.datevalue, c.vdrid, c.invoiceno, v.businessname " +
		    " ORDER BY c.datevalue, c.invoiceno"
		);

		try {

		    ps = con.prepareStatement(sqlBuilder.toString());

		    for (int i = 0; i < parameters.size(); i++) {
		        ps.setObject(i + 1, parameters.get(i));
		    }

		    rs = ps.executeQuery();

		    while (rs.next()) {

		        ItemBean bean = new ItemBean();

		        bean.setDatevalue(rs.getString("datevalue"));
		        bean.setInvoiceno(rs.getString("invoiceno"));
		        bean.setVendorname(rs.getString("businessname"));

		        bean.setTotsaleqty(rs.getString("soldqty"));
		        bean.setTotalsaleprice(rs.getString("totalsales"));
		        bean.setTotalpurprice(rs.getString("totalpurchase"));

		        bean.setAmtdifference(rs.getString("profitloss"));
		        bean.setResult(rs.getString("result"));

		        list.add(bean);
		    }

		} catch (SQLException e) {

		    log.error("Error retrieving Canteen Invoice Profit/Loss details", e);

		} finally {

		    close(rs);
		    close(ps);
		}

		return list;


		}
	
}