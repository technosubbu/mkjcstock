package com.mkjcstock.dao.canteen;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.bean.canteen.ItemBean;
import com.mkjcstock.dao.connection.basedao.BaseDAO;
import com.mkjcstock.exception.DatabaseConnectionException;

public class CanteenDao extends BaseDAO {

	private static final Logger log = LogManager.getLogger(CanteenDao.class);

	public List<ItemBean> getCanteenItemTypes(Connection con) throws SQLException {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<ItemBean> list = new ArrayList<>();
		String sql = "select itemid, itemname, description, status, createdat from canteenitemtype order by itemid desc";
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
	public ItemBean getCanteenItemNameBasedonIDDetls(Connection con, ItemBean bean)
	        throws SQLException {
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
	
	public ItemBean insertCanteenItemType(
	        Connection con,
	        ItemBean bean) throws SQLException {
	    String sql = "INSERT INTO canteenitemtype (itemname, description, status, createdat) VALUES (?, ?, ?, NOW())";
	    try (PreparedStatement ps = con.prepareStatement(
	            sql, Statement.RETURN_GENERATED_KEYS)) {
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
	                log.info("Generated itemid: {}",
	                    bean.getItemid()
	                );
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
		}
		finally {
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
				log.info("DAO: Successfully deleted Canteen Item Type Details. Rows Affected: {}",
						itemid, rowsAffected);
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
	
	public boolean checkItemName(Connection con,ItemBean bean) throws SQLException {
	    String sql = "SELECT itemid FROM canteenitemtype where itemname = ? limit 1";
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, bean.getItemname());
	        try (ResultSet rs = ps.executeQuery()) {
	            return rs.next();
	        }
	    }
	}
	
	public ItemBean addCanteenInvoiceItemTypeDetails(Connection con,ItemBean bean)throws SQLException {
	    String sql = "insert into canteeninvoiceentry(datevalue,vdrid,itemid,unit,totqty,gstrate,purchaseprice,"
	    		+ "totalamount,saleprice,totalsaleprice,unitgstprice,totgstprice,username,status,createdat,remitem,invoiceno) "
	    		+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW(),?,?)";
	    try (PreparedStatement ps = con.prepareStatement(
	        sql, Statement.RETURN_GENERATED_KEYS)) {
	        log.info("Insert Canteen Item Type started");
	        ps.setString(1, bean.getDatevalue());
	        ps.setString(2, bean.getVdrid());
	        ps.setString(3,	bean.getItemid());
	        ps.setString(4, bean.getUnittype());
	        ps.setString(5, bean.getStockvalue());
	        ps.setString(6, bean.getGstrate());
	        ps.setString(7, bean.getPurchasevalue());
	        ps.setString(8, bean.getTotalamount());
	        ps.setString(9, bean.getSaleprice());
	        ps.setString(10, bean.getTotalsaleprice());
	        ps.setString(11,bean.getTotgstunitprice());
	        ps.setString(12,bean.getTotgstpurchaseprice());
	        ps.setString(13,bean.getUsername());
	        ps.setString(14,bean.getStatus());
	        ps.setString(15,bean.getStockvalue());
	        ps.setString(16,bean.getInvoiceno());
	        int rows = ps.executeUpdate();
	        if (rows <= 0) {
	            return null;
	        }   try (ResultSet rs = ps.getGeneratedKeys()) {
	            if (rs.next()){
	                bean.setCinid(rs.getString(1));
	                log.info("Generated cinid: {}",bean.getCinid());
	                return bean;
	            }
	        }
	        throw new SQLException("Insert succeeded but generated item ID was not returned.");
	    	} finally {
	        log.info("Insert Canteen Item Type completed");
	    }
	}
	
	public ItemBean addBillingEntry(Connection con,ItemBean bean)throws SQLException {
	    String sql = "insert into billingentry(datevalue,itemid,unit,totqty,"
	    		+ "saleprice,username,status,createdat) VALUES(?, ?, ?, ?, ?, ?, ?, NOW())";
	    try (PreparedStatement ps = con.prepareStatement(
	        sql, Statement.RETURN_GENERATED_KEYS)) {
	        log.info("Insert Canteen Item Type started");
	        ps.setString(1, bean.getDatevalue());
	        ps.setString(2,	bean.getItemid());
	        ps.setString(3, bean.getUnittype());
	        ps.setString(4, bean.getStockvalue());
	        ps.setString(5, bean.getSaleprice());
	        ps.setString(6,	bean.getUsername());
	        ps.setString(7,	bean.getStatus());
	        int rows = ps.executeUpdate();
	        if (rows <= 0) {
	            return null;
	        }   try (ResultSet rs = ps.getGeneratedKeys()) {
	            if (rs.next()){
	                bean.setBillentryid(rs.getString(1));
	                log.info("Generated billentryid: {}",bean.getBillentryid());
	                return bean;
	            }
	        }
	        throw new SQLException("Insert succeeded but generated Bill entry ID was not returned.");
	    	} finally {
	        log.info("Insert Billing Entry completed");
	    }
	}
	
	public List<ItemBean> getCanteenItemInvoiceDetails(Connection con) throws SQLException {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<ItemBean> list = new ArrayList<>();
		String sql = "select ci.cinid,c.itemid,ci.invoiceno,ci.datevalue, c.itemname,ci.totqty,ci.unit, ci.unitgstprice,ci.totgstprice,"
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
				bean.setDatevalue(rs.getString("ci.datevalue"));
				bean.setInvoiceno(rs.getString("ci.invoiceno"));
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
				log.info("DAO: Successfully deleted Canteen Item Invoice Details. Rows Affected: {}",
						cinid, rowsAffected);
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
				"select ci.cinid,ci.datevalue,ci.invoiceno,c.itemid, c.itemname, ci.unit, ci.totqty,ci.remitem,ci.gstrate,"
				+ "ci.purchaseprice,ci.totalamount,ci.unitgstprice,ci.totgstprice,ci.saleprice,ci.totalsaleprice,ci.username,"
				+ "ci.status,ci.createdat from canteeninvoiceentry as ci "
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
			if (bb.getItemquantity() != null && !bb.getItemquantity().trim().isEmpty()) {
				conditions.add("ci.totqty >= ?");
				parameters.add(bb.getItemquantity());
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
	    StringBuilder sqlBuilder = new StringBuilder(
	        "SELECT ctb.tbeid, ctb.datevalue, ctb.itemid, " +
	        "ctb.totqty, ctb.totalprice, ctb.status, " +
	        "ctb.createdat, c.itemname " +
	        "FROM canteentempbillentry ctb " +
	        "INNER JOIN canteenitemtype c ON c.itemid = ctb.itemid "
	    );
	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();
	    if (bb != null) {
	        if (bb.getDatevalue() != null &&
	                !bb.getDatevalue().trim().isEmpty()) {
	            conditions.add("ctb.datevalue = ?");
	            parameters.add(bb.getDatevalue());
	        }
	        if (bb.getItemid() != null &&
	                !bb.getItemid().trim().isEmpty()) {
	            conditions.add("ctb.itemid = ?");
	            parameters.add(bb.getItemid());
	        }
	        if (bb.getUsername() != null &&
            !bb.getUsername().trim().isEmpty()) {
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
	            bean.setItemquantity(rs.getString("ctb.totqty"));
	            bean.setTotalsaleprice(rs.getString("ctb.totalprice"));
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

	public boolean checkItemExistsBilling(Connection con,ItemBean bean) throws SQLException {
	    String sql = "select itemid from canteentempbillentry where itemid = ? "
	    		+ "and username=? limit 1";
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, bean.getItemid());
	        ps.setString(2, bean.getUsername());
	        try (ResultSet rs = ps.executeQuery()) {
	            return rs.next();
	        }
	    }
	}
	
	public ItemBean createInvoiceBillingDetails(Connection con,ItemBean bean) throws SQLException {
	    String sql = "insert into canteentempbillentry(datevalue,itemid,totqty,"
	    		+ "totalprice,status,createdat,username) values (?,?,?,?,?,now(),?)";
	    try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
	        log.info("Insert Canteen Item Type started");
	        ps.setString(1, bean.getDatevalue());
	        ps.setString(2, bean.getItemid());
	        ps.setString(3, bean.getItemquantity());
	        ps.setString(4, bean.getTotalamount());
	        ps.setString(5, bean.getStatus());
	        ps.setString(6, bean.getUsername());
	        int rows = ps.executeUpdate();
	        if (rows <= 0) {
	            return null;
	        }
	        try (ResultSet rs = ps.getGeneratedKeys()) {
	            if (rs.next()) {
	                bean.setTbeid(rs.getString(1));
	                log.info("Generated tbeid: {}",
	                    bean.getTbeid()
	                );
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
				log.info("DAO: Successfully deleted Bill Entry Details. Rows Affected: {}",
						tbeid, rowsAffected);
			} else {
				log.warn("DAO: No Bill Entry Details found for deletion. ID: {}", tbeid);
			}
		} catch (NumberFormatException e) {
			log.error("DAO: Invalid Bill Entry Details ID format. ID: {}", tbeid, e);
		} catch (SQLException e) {
			log.error("DAO: Database error while deleting Bill Entry Details. ID: {}", tbeid, e);
			throw new DatabaseConnectionException(
					"Database error occurred while deleting Bill Entry for ID: " + tbeid, e);
		} catch (Exception e) {
			log.error("DAO: Unexpected error while deleting Bill Entry. ID: {}", tbeid, e);
		}
		return deletionSuccessful;
	}
	
	public int moveTempBillToPermanent(Connection con, ItemBean beanvalue)
	        throws SQLException {

	    String username = beanvalue.getUsername();

	    boolean oldAutoCommit = con.getAutoCommit();

	    try {
	        con.setAutoCommit(false);

	        // 1. Check temporary records
	        int count = 0;

	        String countQuery =
	            "SELECT COUNT(*) FROM canteentempbillentry WHERE username = ?";

	        try (PreparedStatement ps = con.prepareStatement(countQuery)) {

	            ps.setString(1, username);

	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    count = rs.getInt(1);
	                }
	            }
	        }

	        if (count == 0) {
	            con.rollback();
	            return 0;
	        }

	        // 2. Generate next bill number
	        int billno = 1;

	        String billQuery =
	            "SELECT COALESCE(MAX(billno),0)+1 AS billno " +
	            "FROM canteenpermabillentry FOR UPDATE";

	        try (PreparedStatement ps = con.prepareStatement(billQuery);
	             ResultSet rs = ps.executeQuery()) {

	            if (rs.next()) {
	                billno = rs.getInt("billno");
	            }
	        }

	        // 3. Reduce remitem based on itemid
	        String updateQuery =
	            "UPDATE canteeninvoiceentry p " +
	            "JOIN ( " +
	            "   SELECT itemid, SUM(totalprice / totqty) AS qty " +
	            "   FROM canteentempbillentry " +
	            "   WHERE username = ? " +
	            "   AND totqty > 0 " +
	            "   GROUP BY itemid " +
	            ") t ON p.itemid = t.itemid " +
	            "SET p.remitem = CAST(p.remitem AS DECIMAL(10,2)) - t.qty " +
	            "WHERE CAST(p.remitem AS DECIMAL(10,2)) >= t.qty";

	        int updated;

	        try (PreparedStatement ps = con.prepareStatement(updateQuery)) {

	            ps.setString(1, username);

	            updated = ps.executeUpdate();
	        }

	        // 4. Check matching invoice items
	        String itemCountQuery =
	            "SELECT COUNT(DISTINCT itemid) " +
	            "FROM canteentempbillentry WHERE username = ?";

	        int distinctItems = 0;

	        try (PreparedStatement ps = con.prepareStatement(itemCountQuery)) {

	            ps.setString(1, username);

	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    distinctItems = rs.getInt(1);
	                }
	            }
	        }

	        if (updated != distinctItems) {
	            throw new SQLException(
	                "Insufficient stock or matching invoice item not found."
	            );
	        }

	        // 5. Insert temporary records into permanent table
	        String insertQuery =
	            "INSERT INTO canteenpermabillentry " +
	            "(billno,datevalue,itemid,totqty,totalprice,status,username,createdat) " +
	            "SELECT ?,datevalue,itemid,totqty,totalprice,status,username,createdat " +
	            "FROM canteentempbillentry WHERE username = ?";

	        int inserted;

	        try (PreparedStatement ps = con.prepareStatement(insertQuery)) {

	            ps.setInt(1, billno);
	            ps.setString(2, username);

	            inserted = ps.executeUpdate();
	        }

	        if (inserted != count) {
	            throw new SQLException("Permanent bill insertion failed.");
	        }

	        // 6. Delete temporary records for this username
	        String deleteQuery =
	            "DELETE FROM canteentempbillentry WHERE username = ?";

	        int deleted;

	        try (PreparedStatement ps = con.prepareStatement(deleteQuery)) {

	            ps.setString(1, username);

	            deleted = ps.executeUpdate();
	        }

	        if (deleted != count) {
	            throw new SQLException("Temporary bill deletion failed.");
	        }

	        // 7. Commit transaction
	        con.commit();

	        return billno;

	    } catch (Exception e) {

	        con.rollback();

	        e.printStackTrace();

	        if (e instanceof SQLException) {
	            throw (SQLException) e;
	        }

	        throw new SQLException(e);

	    } finally {

	        con.setAutoCommit(oldAutoCommit);
	    }
	}
		 
	 public List<ItemBean> getPermaBillEntryDetails(Connection con, ItemBean bb) {
		    PreparedStatement ps = null;
		    ResultSet rs = null;
		    List<ItemBean> list = new ArrayList<>();
		    StringBuilder sqlBuilder = new StringBuilder(
			        "SELECT billno, datevalue, username, " +
			        "COUNT(itemid) AS itemcount, " +
			        "SUM(totalprice) AS totalprice, " +
			        "MAX(status) AS status, " +
			        "MAX(createdat) AS createdat " +
			        "FROM canteenpermabillentry "
			    );
		    List<String> conditions = new ArrayList<>();
		    List<Object> parameters = new ArrayList<>();
		    if (bb != null) {
		        if (bb.getDatevalue() != null &&
		            !bb.getDatevalue().trim().isEmpty()) {
		            conditions.add("datevalue = ?");
		            parameters.add(bb.getDatevalue());
		        }
		        if (bb.getItemid() != null &&
		            !bb.getItemid().trim().isEmpty()) {
		            conditions.add("itemid = ?");
		            parameters.add(bb.getItemid());
		        }
		        if (bb.getStatus() != null &&
			            !bb.getStatus().trim().isEmpty()) {
			            conditions.add("status = ?");
			            parameters.add(bb.getStatus());
			        }
		        if (bb.getBillno() != null &&
			            !bb.getBillno().trim().isEmpty()) {
			            conditions.add("billno = ?");
			            parameters.add(bb.getBillno());
			        }
		        if (bb.getUsername() != null &&
			            !bb.getUsername().trim().isEmpty()) {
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
	 public List<ItemBean> getPermaBillIndividualItems(
		        Connection con, String billno) {

		    PreparedStatement ps = null;
		    ResultSet rs = null;

		    List<ItemBean> list = new ArrayList<>();

		    String sql =
		        "SELECT p.perid, p.billno, p.datevalue, " +
		        "p.itemid, i.itemname, p.totqty, " +
		        "p.totalprice, p.status, p.createdat " +
		        "FROM canteenpermabillentry p " +
		        "LEFT JOIN canteenitemtype i ON p.itemid = i.itemid " +
		        "WHERE p.billno = ? " +
		        "ORDER BY p.perid ASC";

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
		    if (sb == null || sb.getBillno() == null ||
		            sb.getBillno().trim().isEmpty()) {
		        log.warn("Invalid bill number for deletion.");
		        return false;
		    }
		    String billno = sb.getBillno();
		    boolean oldAutoCommit = true;
		    try {
		        int parsedId = Integer.parseInt(billno.trim());
		        oldAutoCommit = con.getAutoCommit();
		        con.setAutoCommit(false);
		        // 1. Check bill records
		        String countQuery =
		            "SELECT COUNT(*) FROM canteenpermabillentry WHERE billno = ?";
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
		            con.rollback();
		            return false;
		        }
		        // 2. Restore remaining quantity in invoice table
		        String updateQuery =
		            "UPDATE canteeninvoiceentry p " +
		            "JOIN ( " +
		            "   SELECT itemid, SUM(totalprice / totqty) AS qty " +
		            "   FROM canteenpermabillentry " +
		            "   WHERE billno = ? " +
		            "   AND totqty > 0 " +
		            "   GROUP BY itemid " +
		            ") t ON p.itemid = t.itemid " +
		            "SET p.remitem = " +
		            "CAST(COALESCE(NULLIF(p.remitem, ''), '0') AS DECIMAL(10,2)) + t.qty";
		        int updated;
		        try (PreparedStatement ps = con.prepareStatement(updateQuery)) {
		            ps.setInt(1, parsedId);
		            updated = ps.executeUpdate();
		        }

		        // 3. Verify all invoice items were updated
		        String itemCountQuery =
		            "SELECT COUNT(DISTINCT itemid) " +
		            "FROM canteenpermabillentry " +
		            "WHERE billno = ? AND totqty > 0";

		        int distinctItems = 0;

		        try (PreparedStatement ps = con.prepareStatement(itemCountQuery)) {

		            ps.setInt(1, parsedId);

		            try (ResultSet rs = ps.executeQuery()) {
		                if (rs.next()) {
		                    distinctItems = rs.getInt(1);
		                }
		            }
		        }
		        if (updated != distinctItems) {
		            throw new SQLException(
		                "Stock restoration failed. Invoice item not found."
		            );
		        }
		        // 4. Delete permanent bill records
		        String deleteQuery =
		            "DELETE FROM canteenpermabillentry WHERE billno = ?";
		        int deleted;
		        try (PreparedStatement ps = con.prepareStatement(deleteQuery)) {

		            ps.setInt(1, parsedId);

		            deleted = ps.executeUpdate();
		        }

		        if (deleted != count) {
		            throw new SQLException("Permanent bill deletion failed.");
		        }

		        // 5. Commit
		        con.commit();

		        log.info(
		            "Bill {} deleted successfully. Stock quantity restored.",
		            billno
		        );

		        return true;

		    } catch (Exception e) {

		        try {
		            con.rollback();
		        } catch (SQLException ex) {
		            log.error("Rollback failed for bill {}", billno, ex);
		        }

		        log.error(
		            "Error deleting permanent bill and restoring stock. Bill: {}",
		            billno, e
		        );

		        return false;

		    } finally {

		        try {
		            con.setAutoCommit(oldAutoCommit);
		        } catch (SQLException e) {
		            log.error("Error restoring AutoCommit.", e);
		        }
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
					log.info("DAO: Successfully deleted Item Details. Rows Affected: {}",
							itemid, rowsAffected);
				} else {
					log.warn("DAO: No Item Details found for deletion. ID: {}", itemid);
				}
			} catch (NumberFormatException e) {
				log.error("DAO: Invalid Item Details ID format. ID: {}", itemid, e);
			} catch (SQLException e) {
				log.error("DAO: Database error while deleting Item Details. ID: {}", itemid, e);
				throw new DatabaseConnectionException(
				"Database error occurred while deleting Item for ID: " + itemid, e);
			} catch (Exception e) {
				log.error("DAO: Unexpected error while deleting Item Entry. ID: {}", itemid, e);
			}
			return deletionSuccessful;
		}
	 
	 public List<ItemBean> getPermaBillEntryDetailsforAdmin(Connection con, ItemBean bb) {
		    PreparedStatement ps = null;
		    ResultSet rs = null;
		    List<ItemBean> list = new ArrayList<>();
		    StringBuilder sqlBuilder = new StringBuilder(
		        "SELECT billno, datevalue, username, " +
		        "COUNT(itemid) AS itemcount, " +
		        "SUM(totalprice) AS totalprice, " +
		        "MAX(status) AS status, " +
		        "MAX(createdat) AS createdat " +
		        "FROM canteenpermabillentry "
		    );
		    List<String> conditions = new ArrayList<>();
		    List<Object> parameters = new ArrayList<>();

		    if (bb != null) {

		        if (bb.getDatevalue() != null &&
		            !bb.getDatevalue().trim().isEmpty()) {

		            conditions.add("datevalue = ?");
		            parameters.add(bb.getDatevalue());
		        }

		        if (bb.getItemid() != null &&
		            !bb.getItemid().trim().isEmpty()) {

		            conditions.add("itemid = ?");
		            parameters.add(bb.getItemid());
		        }

		        if (bb.getStatus() != null &&
		            !bb.getStatus().trim().isEmpty()) {

		            conditions.add("status = ?");
		            parameters.add(bb.getStatus());
		        }

		        if (bb.getBillno() != null &&
		            !bb.getBillno().trim().isEmpty()) {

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

	 
	}