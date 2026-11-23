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
	
	public boolean deleteCanteenItemNameTypeValue(Connection con, ItemBean sb) {
		boolean deletionSuccessful = false;
		String itemid = sb.getItemid();
		if (itemid == null || itemid.trim().isEmpty()) {
			log.warn("DAO: Attempt to delete Schedule Type Details with null or empty ID. Returning false.");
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
			log.error("DAO: Database error while deleting Canteen Item Type Details. ID: {}", itemid, e);
			throw new DatabaseConnectionException(
					"Database error occurred while deleting Canteen Item Type Details for ID: " + itemid, e);
		} catch (Exception e) {
			log.error("DAO: Unexpected error while deleting Canteen Item Type Details. ID: {}", itemid, e);
		}
		return deletionSuccessful;
	}
	
	public boolean deleteCanteenItemValue(Connection con, ItemBean sb) {
		boolean deletionSuccessful = false;
		String itemid = sb.getItemid();
		if (itemid == null || itemid.trim().isEmpty()) {
			log.warn("DAO: Attempt to delete Schedule Type Details with null or empty ID. Returning false.");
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
	
	public boolean checkItemName(
	        Connection con,
	        ItemBean bean) throws SQLException {
	    String sql =
	        "SELECT itemid FROM canteenitemtype WHERE itemname = ? LIMIT 1";
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, bean.getItemname());
	        try (ResultSet rs = ps.executeQuery()) {
	            return rs.next();
	        }
	    }
	}
}