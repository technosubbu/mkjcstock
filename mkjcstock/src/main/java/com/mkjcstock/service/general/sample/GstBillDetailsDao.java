package com.vyavast.dao.billing.gstbilling;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.log4j.Logger;


import com.vyavast.bean.billing.gstbilling.GstBillingBean;
import com.vyavast.bean.billing.gstbilling.MoveResult.MoveResult;
import com.vyavast.bean.category.CategoryBean;
import com.vyavast.bean.itemdetails.ItemDetailsBean;
import com.vyavast.dao.connection.DbCon;
import com.vyavast.dto.customerbill.UpdateRow;
import com.vyavast.exception.DaoException;
import com.vyavast.general.common.DateUtility;
import com.vyavast.general.common.NullableValueCheck;

public class GstBillDetailsDao {
	private static final int BATCH_SIZE = 500;
	final static Logger log = Logger.getLogger(GstBillDetailsDao.class);
	
	private final GstBillingMover mover = new GstBillingMover();
	
	public GstBillingBean getNextBillId() {
	    GstBillingBean resultBean = new GstBillingBean();

	    String query = "select coalesce(max(billno), 0) as maxid from gstbillingpermanent";

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement ps = cn.prepareStatement(query);
	         ResultSet rs = ps.executeQuery()) {

	        int nextId = 1;
	        if (rs.next()) {
	            nextId = rs.getInt("maxid") + 1;
	        }

	        resultBean.setBillno(String.valueOf(nextId));  // simple and direct

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return resultBean;
	}

	public List<ItemDetailsBean> searchItems(String keyword, String type) {
	    List<ItemDetailsBean> list = new ArrayList<>();
	    String sql;
	    if ("itemname".equalsIgnoreCase(type)) {
	        sql = "SELECT itemid, itemcode, itemname, photo FROM item " +
	              "WHERE itemname LIKE ? OR itemname LIKE CONCAT('% ', ?) LIMIT 10";
	    } else {
	        sql = "SELECT itemid, itemcode, itemname, photo FROM item " +
	              "WHERE CAST(itemid AS CHAR) LIKE ? LIMIT 10";
	    }

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement ps = cn.prepareStatement(sql)) {

	        ps.setString(1, keyword + "%");
	        if ("itemname".equalsIgnoreCase(type)) {
	            ps.setString(2, keyword + "%");
	        }

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	            	ItemDetailsBean bean = new ItemDetailsBean();
	                bean.setItemid(rs.getString("itemid"));
	                bean.setItemcode(rs.getString("itemcode"));
	                bean.setItemname(rs.getString("itemname"));
	                bean.setPhoto(rs.getString("photo")); // add photo field to bean
	                list.add(bean);
	            }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}

	public List<GstBillingBean> getAllGstBillItems(GstBillingBean bb) {
        List<GstBillingBean> baseClasses = new ArrayList<>();
        StringBuilder sqlBuilder = new StringBuilder("select cp.itemid,ct.itemcode,cp.rate,cp.quantity,"
        		+ "ct.itemname ,cp.totalamount from gstbilling as cp "
        		+ "inner join item as ct on ct.itemid=cp.itemid");
        List<String> conditions = new ArrayList<>();
        List<Object> parameters = new ArrayList<>();
       
        if (bb != null) {
            if (bb.getItemid() != null && !bb.getItemid().isEmpty()) {
                conditions.add("cp.itemid = ?");
                parameters.add(bb.getItemid());
            }
           
                 
        	}

        if (!conditions.isEmpty()) {
            sqlBuilder.append(" where ").append(String.join(" and ", conditions));
        }
        sqlBuilder.append(" order by cp.itemid desc");

        try (Connection cn = new DbCon().getconnection();
             PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {

            // Set parameters based on the collected list
            for (int i = 0; i < parameters.size(); i++) {
                s.setObject(i + 1, parameters.get(i));
            }
            try (ResultSet rs = s.executeQuery()) {
                while (rs.next()) {
                    GstBillingBean currentBb = new GstBillingBean();
                    currentBb.setItemid(rs.getString("cp.itemid"));
                    currentBb.setRate(rs.getString("cp.rate"));
                    currentBb.setItemcode(rs.getString("ct.itemcode"));
                    currentBb.setItemname(rs.getString("ct.itemname"));
                   currentBb.setTotalamount(rs.getString("cp.totalamount"));
                   String totalamount=currentBb.getTotalamount();
                    BigDecimal bd = new BigDecimal(totalamount);
                    String totalStr = bd.toPlainString();   //  no rounding, no scale change
                    if (!totalStr.contains(".")) {
                    	totalStr = totalStr + ".0";
                    }
                    currentBb.setTotalamount(totalStr);
                    
                    currentBb.setQuantity(rs.getString("cp.quantity"));
                    baseClasses.add(currentBb);
                }
            }
        } catch (SQLException e) {
            log.error("Error retrieving item name with filter: " + e.getMessage());
        }
        return baseClasses;
    }
		
	public boolean updateQtyAndAmount(String itemId, String quantity, String amount,String ratevalue) {
	    String sql = "UPDATE gstbilling SET quantity = ?, totalamount = ?,rate=? WHERE itemid = ?";
	    // replace "items", "quantity", "totalamount", "itemid" with your actual table/column names
	    try (Connection con = new DbCon().getconnection();// implement Database.getConnection()
	         PreparedStatement ps = con.prepareStatement(sql)) {
	      ps.setString(1, quantity);
	      ps.setString(2, amount);
	      ps.setString(3, ratevalue);
	      ps.setString(4, itemId);
	      
	      int updated = ps.executeUpdate();
	      return updated == 1;
	    } catch (SQLException ex) {
	      ex.printStackTrace(); // log properly in production
	      return false;
	    }
	}
	
	public boolean updateDummyQtyAndAmount(String itemId, String quantity, String amount,String ratevalue) {
	    String sql = "UPDATE dummygstbilling SET quantity = ?, totalamount = ?,rate=? WHERE itemid = ?";
	    // replace "items", "quantity", "totalamount", "itemid" with your actual table/column names
	    try (Connection con = new DbCon().getconnection();// implement Database.getConnection()
	         PreparedStatement ps = con.prepareStatement(sql)) {
	      ps.setString(1, quantity);
	      ps.setString(2, amount);
	      ps.setString(3, ratevalue);
	      ps.setString(4, itemId);
	      
	      int updated = ps.executeUpdate();
	      return updated == 1;
	    } catch (SQLException ex) {
	      ex.printStackTrace(); // log properly in production
	      return false;
	    }
	}
	
	public boolean deleteItemNameDetails(GstBillingBean sb) {
        boolean deletionSuccessful = false; // Initialize status to false
        Connection connection = new DbCon().getconnection();
        String itemid = sb.getItemid();
        int rowsAffected = 0;

        // Basic validation for the ID
        if (itemid == null || itemid.trim().isEmpty()) {
            log.warn("DAO: Attempt to delete Item Name with null or empty ID. Returning false.");
            // No exception thrown, just log and return false
            return false;
        }

        // Use try-with-resources for automatic closing of Connection and PreparedStatement
        try (
             PreparedStatement ps = connection.prepareStatement("delete from gstbilling where itemid=?")) {

            connection.setAutoCommit(false); // Start transaction

            ps.setString(1, itemid);
            rowsAffected = ps.executeUpdate(); // Execute delete

            if (rowsAffected > 0) {
                connection.commit(); // Commit transaction if successful
                log.info("DAO: Successfully deleted Item Name : " + itemid);
                deletionSuccessful = true; // Set flag to true on success
            } else {
                connection.rollback(); // Rollback if no rows were affected (ID not found)
                log.warn("DAO: No Item Name with ID: " + itemid + " for deletion. Rolling back and returning false.");
                // deletionSuccessful remains false
            }

        } catch (SQLException e) {
            // Log the SQL exception details
            log.error("DAO: Database error during deletion of Item Name with ID: " + itemid + ". Error: " + e.getMessage(), e);
            try {
                // Attempt rollback on error
                if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
                     connection.rollback();
                }
            } catch (SQLException rollbackEx) {
                log.error("DAO: Error during rollback after failed deletion of Item Name with ID: " + itemid + ". Error: " + rollbackEx.getMessage(), rollbackEx);
            }
            // deletionSuccessful remains false
        } catch (Exception e) {
            // Catch any other unexpected exceptions
            log.error("DAO: An unexpected error occurred while deleting Item Name with ID: " + itemid + ". Error: " + e.getMessage(), e);
            // deletionSuccessful remains false
        }

        return deletionSuccessful; // Return the final status
    }
	
	public boolean deleteDummyItemNameDetails(GstBillingBean sb) {
        boolean deletionSuccessful = false; // Initialize status to false
        Connection connection = new DbCon().getconnection();
        String itemid = sb.getItemid();
        int rowsAffected = 0;

        // Basic validation for the ID
        if (itemid == null || itemid.trim().isEmpty()) {
            log.warn("DAO: Attempt to delete Item Name with null or empty ID. Returning false.");
            // No exception thrown, just log and return false
            return false;
        }

        // Use try-with-resources for automatic closing of Connection and PreparedStatement
        try (
             PreparedStatement ps = connection.prepareStatement("delete from dummygstbilling where itemid=?")) {

            connection.setAutoCommit(false); // Start transaction

            ps.setString(1, itemid);
            rowsAffected = ps.executeUpdate(); // Execute delete

            if (rowsAffected > 0) {
                connection.commit(); // Commit transaction if successful
                log.info("DAO: Successfully deleted Item Name : " + itemid);
                deletionSuccessful = true; // Set flag to true on success
            } else {
                connection.rollback(); // Rollback if no rows were affected (ID not found)
                log.warn("DAO: No Item Name with ID: " + itemid + " for deletion. Rolling back and returning false.");
                // deletionSuccessful remains false
            }

        } catch (SQLException e) {
            // Log the SQL exception details
            log.error("DAO: Database error during deletion of Item Name with ID: " + itemid + ". Error: " + e.getMessage(), e);
            try {
                // Attempt rollback on error
                if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
                     connection.rollback();
                }
            } catch (SQLException rollbackEx) {
                log.error("DAO: Error during rollback after failed deletion of Item Name with ID: " + itemid + ". Error: " + rollbackEx.getMessage(), rollbackEx);
            }
            // deletionSuccessful remains false
        } catch (Exception e) {
            // Catch any other unexpected exceptions
            log.error("DAO: An unexpected error occurred while deleting Item Name with ID: " + itemid + ". Error: " + e.getMessage(), e);
            // deletionSuccessful remains false
        }

        return deletionSuccessful; // Return the final status
    }
	
	public MoveResult moveBills(List<Integer> billIds) throws DaoException {
        try {
            return mover.moveBills(billIds);
        } catch (SQLException e) {
            throw new DaoException("SQL error during moveBills()", e);
        } catch (Exception e) {
            throw new DaoException("Unexpected error during moveBills()", e);
        }
    }
	public MoveResult moveByStatus(String status) throws DaoException {
	    try {
	        return mover.moveByStatus(status); // implements JDBC INSERT...SELECT WHERE status = ?
	    } catch (SQLException e) {
	        throw new DaoException("SQL error in moveByStatus", e);
	    } catch (Exception e) {
	        throw new DaoException("Unexpected error in moveByStatus", e);
	    }
	}
	
	public MoveResult moveDummyByStatus(GstBillingBean bean) throws DaoException {
	    try {
	        return mover.moveDummyByStatus(bean); // implements JDBC INSERT...SELECT WHERE status = ?
	    } catch (SQLException e) {
	        throw new DaoException("SQL error in moveByStatus", e);
	    } catch (Exception e) {
	        throw new DaoException("Unexpected error in moveByStatus", e);
	    }
	}
	
	public MoveResult moveOldCustByStatus(GstBillingBean bean) throws DaoException {
	    try {
	        return mover.moveOldCustomerByStatus(bean); // implements JDBC INSERT...SELECT WHERE status = ?
	    } catch (SQLException e) {
	        throw new DaoException("SQL error in moveByStatus", e);
	    } catch (Exception e) {
	        throw new DaoException("Unexpected error in moveByStatus", e);
	    }
	}
	
	public MoveResult moveQuatationByStatus(String status) throws DaoException {
	    try {
	        return mover.moveQuotationByStatus(status); // implements JDBC INSERT...SELECT WHERE status = ?
	    } catch (SQLException e) {
	        throw new DaoException("SQL error in moveByStatus", e);
	    } catch (Exception e) {
	        throw new DaoException("Unexpected error in moveByStatus", e);
	    }
	}
	
	public MoveResult moveRetailByStatus(String status) throws DaoException {
	    try {
	        return mover.moveRetailByStatus(status); // implements JDBC INSERT...SELECT WHERE status = ?
	    } catch (SQLException e) {
	        throw new DaoException("SQL error in moveByStatus", e);
	    } catch (Exception e) {
	        throw new DaoException("Unexpected error in moveByStatus", e);
	    }
	}
	
	public MoveResult moveCustomerAddedByStatus(String status) throws DaoException {
	    try {
	        return mover.moveCustomerAddedByStatus(status); // implements JDBC INSERT...SELECT WHERE status = ?
	    } catch (SQLException e) {
	        throw new DaoException("SQL error in moveByStatus", e);
	    } catch (Exception e) {
	        throw new DaoException("Unexpected error in moveByStatus", e);
	    }
	}
	
	public List<GstBillingBean> getAllPermanentGstBillItems(GstBillingBean bb) {
	    List<GstBillingBean> baseClasses = new ArrayList<>();

	    // Aggregated query to return one row per billno
	    StringBuilder sqlBuilder = new StringBuilder(
	        "SELECT cp.billno, " +
	        "       ct.name AS customer_name, " +
	        "       MAX(cp.datevalue) AS datevalue, " +
	        "       MAX(cp.status) AS status, " +
	        "       MAX(cp.cgstrate) AS cgst_rate, " +
	        "       MAX(cp.sgstrate) AS sgst_rate, " +
	        "       SUM(cp.totalamount) AS total_amount, " +
	        "       MAX(cp.grandtotal) AS grand_total, " +
	        "       MAX(cp.finalamount) AS final_amount " +
	        "FROM gstbillingpermanent cp " +
	        "INNER JOIN customerpersonaldetails ct ON ct.custperid = cp.custperid"
	    );

	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();

	    // If the caller passed a filter bean, apply filters (use billNo, not itemid)
	    if (bb != null) {
	        if (bb.getBillno() != null && !bb.getBillno().trim().isEmpty()) {
	            conditions.add("cp.billno = ?");
	            parameters.add(bb.getBillno().trim());
	        }
	        // Example: filter by status if provided
	        if (bb.getStatus() != null && !bb.getStatus().trim().isEmpty()) {
	            conditions.add("cp.status = ?");
	            parameters.add(bb.getStatus().trim());
	        }
	        // Add other filters here if you need (custperid etc.)
	    }

	    if (!conditions.isEmpty()) {
	        sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions));
	    }

	    sqlBuilder.append(" GROUP BY cp.billno, ct.name");
	    sqlBuilder.append(" ORDER BY cp.billno DESC");

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {

	        // set parameters
	        for (int i = 0; i < parameters.size(); i++) {
	            s.setObject(i + 1, parameters.get(i));
	        }

	        try (ResultSet rs = s.executeQuery()) {
	            while (rs.next()) {
	                GstBillingBean currentBb = new GstBillingBean();

	                // map aggregated columns to your bean - change setters if your bean uses different names/types
	                currentBb.setBillno(rs.getString("billno"));
	                currentBb.setCustomername(rs.getString("customer_name")); // ensure GstBillingBean has this field & setter
	                currentBb.setDatevalue(rs.getString("datevalue")); // or rs.getDate(...) formatted as needed
	                currentBb.setStatus(rs.getString("status"));

	                // numeric fields: convert to string if bean expects string, or use appropriate setter
	                double totalAmount = rs.getDouble("total_amount");
	                if (!rs.wasNull()) {
	                    currentBb.setTotalamount(String.format("%.2f", totalAmount));
	                } else {
	                    currentBb.setTotalamount(null);
	                }

	                double grandTotal = rs.getDouble("grand_total");
	                if (!rs.wasNull()) {
	                    currentBb.setGrandtotal(String.format("%.2f", grandTotal)); // add setter in bean if needed
	                } else {
	                    currentBb.setGrandtotal(null);
	                }

	                double finalAmount = rs.getDouble("final_amount");
	                if (!rs.wasNull()) {
	                    currentBb.setFinalamount(String.format("%.2f", finalAmount)); // add setter if needed
	                } else {
	                    currentBb.setFinalamount(null);
	                }

	                double cgstRate = rs.getDouble("cgst_rate");
	                if (!rs.wasNull()) {
	                    currentBb.setCgstrate(String.valueOf(cgstRate)); // or set as double if bean has that
	                } else {
	                    currentBb.setCgstrate(null);
	                }

	                double sgstRate = rs.getDouble("sgst_rate");
	                if (!rs.wasNull()) {
	                    currentBb.setSgstrate(String.valueOf(sgstRate));
	                } else {
	                    currentBb.setSgstrate(null);
	                }

	                baseClasses.add(currentBb);
	            }
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving permanent GST bills: " + e.getMessage(), e);
	    }

	    return baseClasses;
	}

	public List<GstBillingBean> getCalculatedValues() throws SQLException {
	    List<GstBillingBean> baseClasses = new ArrayList<>();

	    // Ensure DB returns 0 when there are no rows (prevents nulls)
	    String sumSql  = "SELECT COALESCE(SUM(totalamount), 0) AS totalAmount FROM gstbilling";
	    String rateSql = "SELECT COALESCE(AVG(cgst), 0) AS avgCgst, COALESCE(AVG(sgst), 0) AS avgSgst FROM gstbilling";

	    try (Connection conn = new DbCon().getconnection();
	         PreparedStatement psSum = conn.prepareStatement(sumSql);
	         PreparedStatement psRate = conn.prepareStatement(rateSql)) {

	        double grandTotal = 0.0;
	        double cgstRate = 0.0;
	        double sgstRate = 0.0;

	        // total amount (COALESCE in SQL ensures non-null -> getDouble returns 0.0 if no rows)
	        try (ResultSet rs = psSum.executeQuery()) {
	            if (rs.next()) {
	                grandTotal = rs.getDouble("totalAmount");
	            }
	        }

	        // aggregated rates (AVG used here; change if you need different aggregation)
	        try (ResultSet rs = psRate.executeQuery()) {
	            if (rs.next()) {
	                cgstRate = rs.getDouble("avgCgst");
	                sgstRate = rs.getDouble("avgSgst");
	            }
	        }

	        // compute tax amounts and final totals (rounded to 2 decimals)
	        double cgstAmount = round(grandTotal * (cgstRate / 100.0), 2);
	        double sgstAmount = round(grandTotal * (sgstRate / 100.0), 2);
	        double gstarate = round(cgstAmount + sgstAmount, 2);
	        double finalAmount = round(grandTotal + gstarate, 2);

	        // rounded up final total if you want ceiling to next integer (as in your original)
	        double roundedUp = Math.ceil(finalAmount);

	        // format strings like "Rs. 123.45"
	        String totalValue = String.format("Rs. %.2f", grandTotal);
	        String cgstRateValue = String.format("Rs. %.2f", cgstAmount);
	        String sgstRateValue = String.format("Rs. %.2f", sgstAmount);
	        String rateOfGstValue = String.format("Rs. %.2f", gstarate);
	        String grandTotalValue = String.format("Rs. %.2f", roundedUp);

	        // Use your NullableValueCheck helper to ensure non-null strings
	        GstBillingBean totals = new GstBillingBean();
	        totals.setTotalamount(NullableValueCheck.getOptionalStringOnly(totalValue, "Rs. 0.00"));
	        totals.setCgst(NullableValueCheck.getOptionalStringOnly(cgstRateValue, "Rs. 0.00"));
	        totals.setSgst(NullableValueCheck.getOptionalStringOnly(sgstRateValue, "Rs. 0.00"));
	        totals.setRateofgst(NullableValueCheck.getOptionalStringOnly(rateOfGstValue, "Rs. 0.00"));
	        totals.setGrandtotal(NullableValueCheck.getOptionalStringOnly(grandTotalValue, "Rs. 0.00"));

	        baseClasses.add(totals);
	    } catch (SQLException e) {
	        // rethrow after (optionally) logging so caller can handle it
	        throw e;
	    }

	    return baseClasses;
	}

	/** Helper: round to `places` decimals using BigDecimal (HALF_UP) */
	private static double round(double value, int places) {
	    if (places < 0) throw new IllegalArgumentException("places must be >= 0");
	    return new java.math.BigDecimal(Double.toString(value))
	            .setScale(places, java.math.RoundingMode.HALF_UP)
	            .doubleValue();
	}

	public List<GstBillingBean> getPermanentGstBillItems(GstBillingBean bb) {
	    List<GstBillingBean> baseClasses = new ArrayList<>();

	    StringBuilder sqlBuilder = new StringBuilder(
	        "SELECT cp.billno AS billno, " +
	        "       cp.datevalue AS datevalue, " +
	        "       cp.finalamount AS finalamount, " +
	        "       ct.shopname AS shopname " +
	        "FROM gstbillingpermanent AS cp " +
	        "INNER JOIN customerpersonaldetails AS ct ON ct.custperid = cp.custperid " +
	        "GROUP BY cp.billno, cp.datevalue, cp.finalamount, ct.shopname " +
	        "ORDER BY cp.billno desc"
	    );

	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();

	    if (bb != null) {
	        // billno in your bean appears to be a String in your usage; handle both numeric and non-numeric
	        if (bb.getBillno() != null && !bb.getBillno().trim().isEmpty()) {
	            conditions.add(" billno = ?");
	            parameters.add(bb.getBillno().trim());
	        }

	        // (optional) Add more filters later, e.g. date range, customer id, status, etc.
	        // if (bb.getDatevalue() != null) { conditions.add("cp.datevalue = ?"); parameters.add(bb.getDatevalue()); }
	    }

	    if (!conditions.isEmpty()) {
	        sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions));
	    }
	    //sqlBuilder.append(" order by billno desc");
	    String sql = sqlBuilder.toString();
	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement s = cn.prepareStatement(sql)) {

	        // bind parameters (try to bind numeric billno as int if possible)
	        for (int i = 0; i < parameters.size(); i++) {
	            Object p = parameters.get(i);
	            if (p instanceof String) {
	                String ps = (String) p;
	                // try to bind as integer if the value is numeric
	                if (ps.matches("\\d+")) {
	                    try {
	                        s.setInt(i + 1, Integer.parseInt(ps));
	                    } catch (NumberFormatException nfe) {
	                        s.setString(i + 1, ps);
	                    }
	                } else {
	                    s.setString(i + 1, ps);
	                }
	            } else {
	                s.setObject(i + 1, p);
	            }
	        }

	        try (ResultSet rs = s.executeQuery()) {
	            while (rs.next()) {
	                GstBillingBean currentBb = new GstBillingBean();
	                // use the aliases we selected
	                currentBb.setBillno(rs.getString("billno"));                // String - adapt type if your bean uses int
	                String datevalueget=rs.getString("datevalue");          // date as string - change to Date if needed
	                
	                //String admissiondate=rs.getString("s.admissiondate");
                	String formattedDateAdmissiondate = DateUtility.formatDateString(
                			datevalueget,
    	                    "yyyy-MM-dd", // Input format from MySQL (as String)
    	                    "dd/MM/yyyy"  // Desired output format
    	            );
                	currentBb.setDatevalue(formattedDateAdmissiondate != null ? formattedDateAdmissiondate : "Not given");
                	
                	
	                // finalamount might be numeric in DB; if your bean expects String keep as below, otherwise use getDouble
	                currentBb.setFinalamount(rs.getString("finalamount"));
	                currentBb.setCustomername(rs.getString("shopname"));        // you used 'customername' earlier � storing shopname here

	                baseClasses.add(currentBb);
	            }
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving permanent gst bill items: {}"+ e.getMessage());
	    }

	    return baseClasses;
	}

	public List<GstBillingBean> getGstBillItemsDetails(GstBillingBean bb) {
	    List<GstBillingBean> baseClasses = new ArrayList<>();

	    // Build the SELECT first (no GROUP/ORDER yet)
	    StringBuilder sqlBuilder = new StringBuilder(
	        "SELECT cp.billno AS billno, " +
	        "       cp.datevalue AS datevalue, " +
	        "       cp.finalamount AS finalamount, " +
	        "       ct.shopname AS shopname," +
	        "ct.address as address,ct.gstno as gstno "+
	        "FROM gstbillingpermanent AS cp " +
	        "INNER JOIN customerpersonaldetails AS ct ON ct.custperid = cp.custperid "
	    );

	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();

	    if (bb != null) {
	        if (bb.getBillno() != null && !bb.getBillno().trim().isEmpty()) {
	            // qualify the column with table alias
	            conditions.add("cp.billno = ?");
	            parameters.add(bb.getBillno().trim());
	        }
	        // add other conditions here if needed
	    }

	    // Append WHERE before GROUP BY / ORDER BY
	    if (!conditions.isEmpty()) {
	        sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions));
	    }

	    // Now append GROUP BY and ORDER BY
	    //sqlBuilder.append(" GROUP BY cp.billno ");
	    sqlBuilder.append(" ORDER BY cp.billno DESC");

	    String sql = sqlBuilder.toString();

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement s = cn.prepareStatement(sql)) {

	        // bind parameters (try to bind numeric billno as int if possible)
	        for (int i = 0; i < parameters.size(); i++) {
	            Object p = parameters.get(i);
	            if (p instanceof String) {
	                String ps = (String) p;
	                if (ps.matches("\\d+")) {
	                    try {
	                        s.setInt(i + 1, Integer.parseInt(ps));
	                    } catch (NumberFormatException nfe) {
	                        s.setString(i + 1, ps);
	                    }
	                } else {
	                    s.setString(i + 1, ps);
	                }
	            } else {
	                s.setObject(i + 1, p);
	            }
	        }

	        try (ResultSet rs = s.executeQuery()) {
	            while (rs.next()) {
	                GstBillingBean currentBb = new GstBillingBean();
	                currentBb.setBillno(rs.getString("billno"));
	                String datevalueget = rs.getString("datevalue");

	                String formattedDateAdmissiondate = DateUtility.formatDateString(
	                        datevalueget,
	                        "yyyy-MM-dd",
	                        "dd/MM/yyyy"
	                );
	                currentBb.setDatevalue(formattedDateAdmissiondate != null ? formattedDateAdmissiondate : "Not given");
	                currentBb.setFinalamount(rs.getString("finalamount"));
	                currentBb.setCustomername(rs.getString("shopname"));
	                currentBb.setCustomergst(rs.getString("gstno"));
	                currentBb.setCustomeraddress(rs.getString("address"));	
	                baseClasses.add(currentBb);
	            }
	        }
	    } catch (SQLException e) {
	        // log the exception properly (don't concatenate like before)
	        log.error("Error retrieving permanent gst bill items: {}"+ e.getMessage()+e);
	    }

	    return baseClasses;
	}

	
	
	
	
	
	
	//create=======================================
			
	public GstBillingBean create(GstBillingBean bb) throws DaoException
	{
	Connection c = null;
    PreparedStatement ps = null;
    //GstBillingBean createdBean = new GstBillingBean(); // Name it createdBean for clarity
String status="PENDING";
    try {
        c = new DbCon().getconnection(); // Get connection
   
        String sql = "insert into gstbilling(itemid,quantity,totalamount,status,rate) values(?,?,?,?,?)";
        ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); // This is key for retrieving auto-generated IDs
        ps.setString(1, bb.getItemid());
       
        ps.setString(2, bb.getQuantity());
        ps.setString(3, bb.getTotalamount());
       
        ps.setString(4, status);
       
        ps.setString(5, bb.getRate());
        int affectedRows = ps.executeUpdate();

        if (affectedRows == 0) {
            //throw new SQLException("Creating baseclass failed, no rows affected.");
            log.error("Creating Item Name failed, no rows affected ");
            return null;
        }
        // Retrieve the auto-generated 'claid'
        try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
            if (generatedKeys.next()) {
                bb.setBillid(String.valueOf(generatedKeys.getInt(1))); // Assuming claid is an int and the first generated key
            } else {
                //throw new SQLException("Creating baseclass failed, no ID obtained.");
            	log.error("Creating Item Name failed, no ID obtained.");
            }
        }
        return bb;
    } catch (SQLException e) {
    	log.error("SQL Exception is "+e);
    	throw new DaoException("Error inserting Item for GST Bill: " + bb.getItemid(), e);
          	
    } finally {
        
        try {
            if (ps != null) {
                ps.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing PreparedStatement: " + e.getMessage());
        }
        if (c != null) {
		    
		    new DbCon().closeConnection(c);
		  }
    }
    
}

	public GstBillingBean createDummyGst(GstBillingBean bb) throws DaoException
	{
	Connection c = null;
    PreparedStatement ps = null;
    //GstBillingBean createdBean = new GstBillingBean(); // Name it createdBean for clarity
String status="PENDING";
    try {
        c = new DbCon().getconnection(); // Get connection
   
        String sql = "insert into dummygstbilling(itemid,quantity,totalamount,status,rate) values(?,?,?,?,?)";
        ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); // This is key for retrieving auto-generated IDs
        ps.setString(1, bb.getItemid());
        ps.setString(2, bb.getQuantity());
        ps.setString(3, bb.getTotalamount());
        ps.setString(4, status);
        ps.setString(5, bb.getRate());
        int affectedRows = ps.executeUpdate();

        if (affectedRows == 0) {
            //throw new SQLException("Creating baseclass failed, no rows affected.");
            log.error("Creating Item Name failed, no rows affected ");
            return null;
        }
        // Retrieve the auto-generated 'claid'
        try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
            if (generatedKeys.next()) {
                bb.setBillid(String.valueOf(generatedKeys.getInt(1))); // Assuming claid is an int and the first generated key
            } else {
                //throw new SQLException("Creating baseclass failed, no ID obtained.");
            	log.error("Creating Item Name failed, no ID obtained.");
            }
        }
        return bb;
    } catch (SQLException e) {
    	log.error("SQL Exception is "+e);
    	throw new DaoException("Error inserting Item for GST Bill: " + bb.getItemid(), e);
          	
    } finally {
        
        try {
            if (ps != null) {
                ps.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing PreparedStatement: " + e.getMessage());
        }
        if (c != null) {
		    
		    new DbCon().closeConnection(c);
		  }
    }
    
}
	
	public GstBillingBean get(GstBillingBean bb)  { // Renamed parameter for clarity
		GstBillingBean bbean = null; // Initialize to null, will be populated if found
   
        try (Connection c = new DbCon().getconnection(); // Get connection
             PreparedStatement ps = c.prepareStatement("select itemid from gstbilling where itemid=?")) {
           

            ps.setString(1, bb.getItemid()); // Set the parameter
             
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) { 
                    bbean = new GstBillingBean();
                    
                    bbean.setItemid(rs.getString("itemid"));
                    }
                }

        } catch (SQLException e) {
            log.error("Database error during Billing retrieval for '" + bb.getItemid() + "': "+e);
        }
        return bbean; 
    }
		
	public GstBillingBean getDummy(GstBillingBean bb)  { // Renamed parameter for clarity
		GstBillingBean bbean = null; // Initialize to null, will be populated if found
   
        try (Connection c = new DbCon().getconnection(); // Get connection
             PreparedStatement ps = c.prepareStatement("select itemid from dummygstbilling where itemid=?")) {
           

            ps.setString(1, bb.getItemid()); // Set the parameter
             
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) { 
                    bbean = new GstBillingBean();
                    
                    bbean.setItemid(rs.getString("itemid"));
                    }
                }

        } catch (SQLException e) {
            log.error("Database error during Billing retrieval for '" + bb.getItemid() + "': "+e);
        }
        return bbean; 
    }
		
	
	public boolean updateItemNameDetails(GstBillingBean cb)throws DaoException  {
		
		boolean updateSuccessfulm = false;
		String updateSql = "update item set itemname=?,description=? where itemid=?";
		
        try (Connection c = new DbCon().getconnection()) {
            c.setAutoCommit(false);
			
         // Update transport area name
            try (PreparedStatement psUpdate = c.prepareStatement(updateSql)) {
               
                psUpdate.setString(1, cb.getItemname());
                psUpdate.setString(2, cb.getDescription());
                psUpdate.setString(3, cb.getItemid());
                int rowsAffected = psUpdate.executeUpdate();
                updateSuccessfulm=true;
                if (rowsAffected == 0) {
                    c.rollback();
                    updateSuccessfulm=false;
                }
                
            }
			/*
			 * // Insert history try (PreparedStatement psHistory =
			 * c.prepareStatement(historyInsertSql)) { psHistory.setString(1, cb.getTaid());
			 * psHistory.setString(2, oldAreaname); psHistory.setString(3,
			 * cb.getAreaname()); psHistory.setString(4, cb.getUsername());
			 * psHistory.setString(5, "updated"); psHistory.executeUpdate(); }
			 */
        
			/*
			 * // 4Fetch updated history List<GstBillingBean> historyList = new ArrayList<>();
			 * try (PreparedStatement psSelectHistory =
			 * c.prepareStatement(historySelectSql)) { updateSuccessfulm=true;
			 * psSelectHistory.setString(1, cb.getTaid()); try (ResultSet rs =
			 * psSelectHistory.executeQuery()) { while (rs.next()) { GstBillingBean h = new
			 * GstBillingBean(); h.setTaid(rs.getString("taid"));
			 * h.setOldareaname(rs.getString("oldareaname"));
			 * h.setAreaname(rs.getString("newareaname"));
			 * h.setCreateddatetime(rs.getString("createddatetime")); historyList.add(h); }
			 * } }
			 */
            c.commit();
            return updateSuccessfulm;

        } catch (SQLException e) {
            throw new DaoException("Error updating Item Name:" + cb.getItemid(), e);
        }
    }
					
	
	
	
	public List<GstBillingBean> getGroupedPermanentBillsWithCustomer(GstBillingBean bb) {
	    List<GstBillingBean> billList = new ArrayList<>();

	    String sql = "SELECT gp.billno AS billno, gp.totalamount AS totalamount, "
	               + "it.itemname AS itemname,gp.rate as rate, gp.quantity AS quantity "
	               + "FROM gstbillingpermanent gp "
	               + "INNER JOIN item it ON gp.itemid = it.itemid "
	               + "WHERE gp.billno = ? "
	               + "ORDER BY gp.billno ASC";

	    try (Connection conn = new DbCon().getconnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setString(1, bb.getBillno().trim());

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                GstBillingBean bean = new GstBillingBean();
	                bean.setBillno(rs.getString("billno"));
	                bean.setTotalamount(rs.getString("totalamount"));
	                bean.setItemname(rs.getString("itemname"));
	                bean.setRate(rs.getString("rate"));
	                bean.setQuantity(rs.getString("quantity"));
	                billList.add(bean);
	            }
	        }
	    } catch (SQLException e) {
	        log.error("Error fetching grouped permanent bills: " + e.getMessage(), e);
	    }
	    return billList;
	}



	public GstBillingBean getGstValueandTotalValue(GstBillingBean bb) {
		 String cgstrate="";
         String sgstrate="";
         double totalvalue=0.0;
	    GstBillingBean billList =new GstBillingBean();

	    String sql =
	        "SELECT billno, datevalue, grandtotal, cgst, sgst, finalamount,cgstrate,sgstrate, " +
	        "       quantity, itemid, custperid, status " +
	        "FROM gstbillingpermanent " +
	        "WHERE billno = ? " +
	        "ORDER BY billno ASC " +
	        "LIMIT 1";

	    try (Connection conn = new DbCon().getconnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setString(1, bb.getBillno());

	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {

	               

	            	billList.setBillno(rs.getString("billno"));

	                // format date
	                

	                billList.setTotalamount(rs.getString("grandtotal"));
	                billList.setCgst(rs.getString("cgst"));
	                billList.setSgst(rs.getString("sgst"));
	                billList.setCgstrate(rs.getString("cgstrate"));
	                
	                billList.setSgstrate(rs.getString("sgstrate"));
	                billList.setFinalamount(rs.getString("finalamount"));
	                billList.setQuantity(rs.getString("quantity"));
	                billList.setItemid(rs.getString("itemid"));
	               
	                billList.setStatus(rs.getString("status"));
	                cgstrate=billList.getCgstrate();
	                sgstrate=billList.getSgstrate();
	                totalvalue=Double.valueOf(cgstrate)+Double.valueOf(sgstrate);
	                billList.setRateofgst(String.valueOf(totalvalue));
	                //billList.add(bean);
	            }
	        }

	    } catch (SQLException e) {
	        log.error("Error fetching single permanent bill row: {}"+ e.getMessage()+ e);
	    }

	    return billList;
	}

		
	public GstBillingBean getNextQuotationBillId() {
	    GstBillingBean resultBean = new GstBillingBean();

	    String sql = 
	        "SELECT " +
	        "COALESCE((SELECT MAX(CAST(quotano AS UNSIGNED)) FROM quotationbillingpermanent), 0) AS main_max, " +
	        "COALESCE((SELECT MAX(CAST(quotano AS UNSIGNED)) FROM dummyquotationbillingpermanent), 0) AS dummy_max";

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement ps = cn.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {

	        int nextId = 1;

	        if (rs.next()) {
	            int mainMax = rs.getInt("main_max");
	            int dummyMax = rs.getInt("dummy_max");

	            int maxValue = Math.max(mainMax, dummyMax);
	            nextId = maxValue == 0 ? 1 : maxValue + 1;
	        }

	        resultBean.setQuotano(String.valueOf(nextId));

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return resultBean;
	}

	
	public GstBillingBean getQuotationCustomerByQuotano(String quotano) {

	    GstBillingBean bean = null;

	    String sql =
	        "SELECT x.quotano, " +
	        "       COALESCE(NULLIF(q.customername,''), NULLIF(d.customername,'')) AS customername, " +
	        "       COALESCE(NULLIF(q.customeraddress,''), NULLIF(d.customeraddress,'')) AS customeraddress " +
	        "FROM (SELECT ? AS quotano) x " +
	        "LEFT JOIN quotationbillingpermanent q ON q.quotano = x.quotano " +
	        "LEFT JOIN dummyquotationbillingpermanent d ON d.quotano = x.quotano " +
	        "WHERE ((q.customername IS NOT NULL AND q.customername <> '') OR (d.customername IS NOT NULL AND d.customername <> '')) " +
	        "  AND ((q.customeraddress IS NOT NULL AND q.customeraddress <> '') OR (d.customeraddress IS NOT NULL AND d.customeraddress <> '')) " +
	        "  AND (q.customername IS NULL OR q.customername = '' OR d.customername IS NULL OR d.customername = '' OR q.customername = d.customername) " +
	        "  AND (q.customeraddress IS NULL OR q.customeraddress = '' OR d.customeraddress IS NULL OR d.customeraddress = '' OR q.customeraddress = d.customeraddress)";

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement ps = cn.prepareStatement(sql)) {

	        ps.setString(1, quotano);

	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                bean = new GstBillingBean();
	                bean.setQuotano(rs.getString("quotano"));
	                bean.setCustomername(rs.getString("customername"));
	                bean.setCustomeraddress(rs.getString("customeraddress"));
	            }
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return bean;
	}


	
	public List<GstBillingBean> getAllQuotationItems(GstBillingBean bb) {
        List<GstBillingBean> baseClasses = new ArrayList<>();
        StringBuilder sqlBuilder = new StringBuilder("select cp.itemid,ct.itemcode,cp.rate,cp.quantity,"
        		+ "ct.itemname ,cp.totalamount from quotationbilling as cp "
        		+ "inner join item as ct on ct.itemid=cp.itemid");
        List<String> conditions = new ArrayList<>();
        List<Object> parameters = new ArrayList<>();
       
        if (bb != null) {
            if (bb.getItemid() != null && !bb.getItemid().isEmpty()) {
                conditions.add("cp.itemid = ?");
                parameters.add(bb.getItemid());
            }
           
                 
        	}

        if (!conditions.isEmpty()) {
            sqlBuilder.append(" where ").append(String.join(" and ", conditions));
        }
        sqlBuilder.append(" order by cp.itemid desc");

        try (Connection cn = new DbCon().getconnection();
             PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {

            // Set parameters based on the collected list
            for (int i = 0; i < parameters.size(); i++) {
                s.setObject(i + 1, parameters.get(i));
            }
            try (ResultSet rs = s.executeQuery()) {
                while (rs.next()) {
                    GstBillingBean currentBb = new GstBillingBean();
                    currentBb.setItemid(rs.getString("cp.itemid"));
                    currentBb.setRate(rs.getString("cp.rate"));
                    currentBb.setItemcode(rs.getString("ct.itemcode"));
                    currentBb.setItemname(rs.getString("ct.itemname"));
                    currentBb.setTotalamount(rs.getString("cp.totalamount"));
                    String totalamount=currentBb.getTotalamount();
                     BigDecimal bd = new BigDecimal(totalamount);
                     String totalStr = bd.toPlainString();   //  no rounding, no scale change
                     if (!totalStr.contains(".")) {
                     	totalStr = totalStr + ".0";
                     }
                     currentBb.setTotalamount(totalStr);
                    currentBb.setQuantity(rs.getString("cp.quantity"));
                    baseClasses.add(currentBb);
                }
            }
        } catch (SQLException e) {
            log.error("Error retrieving item name with filter: " + e.getMessage());
        }
        return baseClasses;
    }
	
	
	
	public GstBillingBean getQuotation(GstBillingBean bb)  { // Renamed parameter for clarity
		GstBillingBean bbean = null; // Initialize to null, will be populated if found
   
        try (Connection c = new DbCon().getconnection(); // Get connection
             PreparedStatement ps = c.prepareStatement("select itemid from quotationbilling where itemid=?")) {
           

            ps.setString(1, bb.getItemid()); // Set the parameter
             
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) { 
                    bbean = new GstBillingBean();
                    
                    bbean.setItemid(rs.getString("itemid"));
                    }
                }

        } catch (SQLException e) {
            log.error("Database error during Billing retrieval for '" + bb.getItemid() + "': "+e);
        }
        return bbean; 
    }
	
	public GstBillingBean createQuotation(GstBillingBean bb) throws DaoException
	{
	Connection c = null;
    PreparedStatement ps = null;
    //GstBillingBean createdBean = new GstBillingBean(); // Name it createdBean for clarity
String status="PENDING";
    try {
        c = new DbCon().getconnection(); // Get connection
   
        String sql = "insert into quotationbilling(itemid,customername,quantity,totalamount,customeraddress,status,datevalue,rate) values(?,?,?,?,?,?,?,?)";
        ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); // This is key for retrieving auto-generated IDs
        ps.setString(1, bb.getItemid());
        ps.setString(2, bb.getCustomername());
        ps.setString(3, bb.getQuantity());
        ps.setString(4, bb.getTotalamount());
        ps.setString(5, bb.getCustomeraddress());
        ps.setString(6, status);
        ps.setString(7, bb.getDatevalue());
        ps.setString(8, bb.getRate());
        int affectedRows = ps.executeUpdate();

        if (affectedRows == 0) {
            //throw new SQLException("Creating baseclass failed, no rows affected.");
            log.error("Creating Item Name failed, no rows affected ");
            return null;
        }
        // Retrieve the auto-generated 'claid'
        try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
            if (generatedKeys.next()) {
                bb.setBillid(String.valueOf(generatedKeys.getInt(1))); // Assuming claid is an int and the first generated key
            } else {
                //throw new SQLException("Creating baseclass failed, no ID obtained.");
            	log.error("Creating Item Name failed, no ID obtained.");
            }
        }
        return bb;
    } catch (SQLException e) {
    	log.error("SQL Exception is "+e);
    	throw new DaoException("Error inserting Item for GST Bill: " + bb.getItemid(), e);
          	
    } finally {
        
        try {
            if (ps != null) {
                ps.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing PreparedStatement: " + e.getMessage());
        }
        if (c != null) {
		    
		    new DbCon().closeConnection(c);
		  }
    }
    
}
	public MoveResult moveQuotationBills(List<Integer> billIds) throws DaoException {
        try {
            return mover.moveQuotationBills(billIds);
        } catch (SQLException e) {
            throw new DaoException("SQL error during moveBills()", e);
        } catch (Exception e) {
            throw new DaoException("Unexpected error during moveBills()", e);
        }
    }
	
	public MoveResult moveRetailBills(List<Integer> billIds) throws DaoException {
        try {
            return mover.moveRetailBills(billIds);
        } catch (SQLException e) {
            throw new DaoException("SQL error during moveBills()", e);
        } catch (Exception e) {
            throw new DaoException("Unexpected error during moveBills()", e);
        }
    }
	
	public MoveResult moveRetailNewBills(List<Integer> billIds) throws DaoException {
        try {
            return mover.moveRetailNewBills(billIds);
        } catch (SQLException e) {
            throw new DaoException("SQL error during moveBills()", e);
        } catch (Exception e) {
            throw new DaoException("Unexpected error during moveBills()", e);
        }
    }
	
	public MoveResult moveCustomerAddedRetailBills(List<Integer> billIds) throws DaoException {
        try {
            return mover.moveCustomerAddedRetailBills(billIds);
        } catch (SQLException e) {
            throw new DaoException("SQL error during moveBills()", e);
        } catch (Exception e) {
            throw new DaoException("Unexpected error during moveBills()", e);
        }
    }
	
	
	public List<GstBillingBean> getPermanentQuotationGSTBillItems(GstBillingBean filterBean) {
	    List<GstBillingBean> items = new ArrayList<>();

	    // per-table aggregated selects (both selects must return identical columns in same order)
	    String qAgg =
	        "SELECT q.quotano AS quotano, " +
	        "       MAX(q.grandtotal) AS grandtotal_q, " +
	        "       NULL AS grandtotal_d, " +
	        "       COUNT(*) AS items_count, " +
	        "       COALESCE(SUM(q.quantity+0), 0) AS total_quantity, " +
	        "       COALESCE(SUM(q.totalamount), 0) AS totalamount_sum, " +
	        "       MAX(q.datevalue) AS datevalue_q, " +
	        "       NULL AS datevalue_d, " +
	        "       MAX(q.customername) AS customername_q, " +      // <-- added
	        "       NULL AS customername_d " +                      // <-- added
	        "FROM quotationbillingpermanent q ";

	    String dqAgg =
	        "SELECT dq.quotano AS quotano, " +
	        "       NULL AS grandtotal_q, " +
	        "       MAX(dq.grandtotal) AS grandtotal_d, " +
	        "       COUNT(*) AS items_count, " +
	        "       COALESCE(SUM(dq.quantity+0), 0) AS total_quantity, " +
	        "       COALESCE(SUM(dq.totalamount), 0) AS totalamount_sum, " +
	        "       NULL AS datevalue_q, " +
	        "       MAX(dq.datevalue) AS datevalue_d, " +
	        "       NULL AS customername_q, " +                     // <-- added
	        "       MAX(dq.customername) AS customername_d " +      // <-- added
	        "FROM dummyquotationbillingpermanent dq ";

	    // optional filtering by quotano(s)
	    List<String> filterClauses = new ArrayList<>();
	    List<Object> params = new ArrayList<>();
	    if (filterBean != null && filterBean.getQuotano() != null && !filterBean.getQuotano().trim().isEmpty()) {
	        String raw = filterBean.getQuotano().trim();
	        String[] tokens = raw.split("\\s*,\\s*");
	        if (tokens.length == 1) {
	            filterClauses.add("quotano = ?");
	            params.add(tokens[0]);
	        } else {
	            String placeholders = String.join(",", Collections.nCopies(tokens.length, "?"));
	            filterClauses.add("quotano IN (" + placeholders + ")");
	            for (String t : tokens) params.add(t);
	        }
	    }

	    String where = filterClauses.isEmpty() ? "" : " WHERE " + filterClauses.get(0);
	    qAgg += where + " GROUP BY q.quotano";
	    dqAgg += where + " GROUP BY dq.quotano";

	    String union = "(" + qAgg + ") UNION ALL (" + dqAgg + ")";

	    String finalSql =
	        "SELECT t.quotano, " +
	        "       MAX(t.grandtotal_q) AS grandtotal_q, " +
	        "       MAX(t.grandtotal_d) AS grandtotal_d, " +
	        "       SUM(t.items_count) AS items_count, " +
	        "       SUM(t.total_quantity) AS total_quantity, " +
	        "       SUM(t.totalamount_sum) AS totalamount_sum, " +
	        "       MAX(t.datevalue_q) AS datevalue_q, " +
	        "       MAX(t.datevalue_d) AS datevalue_d, " +
	        "       MAX(t.customername_q) AS customername_q, " +   // <-- added
	        "       MAX(t.customername_d) AS customername_d " +    // <-- added
	        "FROM (" + union + ") t " +
	        "GROUP BY t.quotano " +
	        "ORDER BY t.quotano ASC";

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement ps = cn.prepareStatement(finalSql)) {

	        for (int i = 0; i < params.size(); i++) {
	            ps.setObject(i + 1, params.get(i));
	        }

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                GstBillingBean bean = new GstBillingBean();

	                String quotNo = rs.getString("quotano");
	                bean.setQuotano(quotNo);

	                Double grandQ = rs.getObject("grandtotal_q") == null ? null : rs.getDouble("grandtotal_q");
	                Double grandD = rs.getObject("grandtotal_d") == null ? null : rs.getDouble("grandtotal_d");

	                java.sql.Date dateQ = rs.getDate("datevalue_q");
	                java.sql.Date dateD = rs.getDate("datevalue_d");

	                // choose final date: prefer Q, else D
	                String finalDate = null;
	                if (dateQ != null) finalDate = dateQ.toString();
	                else if (dateD != null) finalDate = dateD.toString();
	                bean.setDatevalue(finalDate);

	                // choose final grandtotal: prefer Q if present, else D; flag conflicts
	                Double finalGrand;
	                String grandSource;
	                boolean conflict = false;

	                boolean hasQ = grandQ != null;
	                boolean hasD = grandD != null;

	                if (hasQ && hasD) {
	                    if (Math.abs(grandQ - grandD) < 0.0001) {
	                        finalGrand = grandQ;
	                        grandSource = "BOTH";
	                    } else {
	                        finalGrand = grandQ; // prefer Q
	                        grandSource = "Q_PREFERRED";
	                        conflict = true;
	                    }
	                } else if (hasQ) {
	                    finalGrand = grandQ;
	                    grandSource = "Q";
	                } else if (hasD) {
	                    finalGrand = grandD;
	                    grandSource = "D";
	                } else {
	                    finalGrand = 0.0;
	                    grandSource = "NONE";
	                }

	                // formatted grand total string (same style you used)
	                String finalGrandStr = BigDecimal.valueOf(finalGrand)
	                        .stripTrailingZeros()
	                        .toPlainString();
	                if (!finalGrandStr.contains(".")) finalGrandStr = finalGrandStr + ".0";

	                bean.setGrandtotal(finalGrandStr);
	                bean.setGrandtotalQ(grandQ == null ? null : String.valueOf(grandQ));
	                bean.setGrandtotalD(grandD == null ? null : String.valueOf(grandD));
	                bean.setGrandtotalSource(grandSource);
	                bean.setConflictFlag(String.valueOf(conflict));

	                // set numeric/amount field if you want a pure numeric string too
	                bean.setGrandtotal(String.valueOf(finalGrand)); // <-- numeric amount

	                // CUSTOMER NAME selection: prefer Q, else D (mirrors grandtotal)
	                String custQ = rs.getString("customername_q");
	                String custD = rs.getString("customername_d");
	                String finalCustomer = null;
	                if (custQ != null && !custQ.trim().isEmpty()) finalCustomer = custQ;
	                else if (custD != null && !custD.trim().isEmpty()) finalCustomer = custD;
	                else finalCustomer = "";
	                bean.setCustomername(finalCustomer); // <-- set customer name on bean

	                bean.setItemsCount(rs.getString("items_count"));
	                bean.setTotalQuantity(rs.getString("total_quantity"));
	                bean.setTotalamount(formatTotal(String.valueOf(rs.getDouble("totalamount_sum"))));

	                items.add(bean);
	            }
	        }

	    } catch (SQLException e) {
	        log.error("Error in getPermanentQuotationGSTBillItems: " + e.getMessage(), e);
	    }

	    return items;
	}


	
	public List<GstBillingBean> getPermanentRetailGSTBillItems(GstBillingBean bb) {
	    List<GstBillingBean> baseClasses = new ArrayList<>();

	    StringBuilder sqlBuilder = new StringBuilder(
	        "SELECT cp.retailbillno AS billno, " +
	        "       MAX(cp.datevalue) AS datevalue, " +   // FIX: avoids ONLY_FULL_GROUP_BY
	        "       cp.grandtotal AS finalamount " +
	        "FROM retailbillingpermanent AS cp "
	    );

	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();

	    if (bb != null) {
	        if (bb.getBillno() != null && !bb.getBillno().trim().isEmpty()) {
	            conditions.add(" cp.retailbillno = ?");
	            parameters.add(bb.getBillno().trim());
	        }
	    }

	    if (!conditions.isEmpty()) {
	        sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions));
	    }

	    sqlBuilder.append(" GROUP BY cp.retailbillno, cp.grandtotal ");
	    sqlBuilder.append(" ORDER BY cp.retailbillno DESC");

	    String sql = sqlBuilder.toString();

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement s = cn.prepareStatement(sql)) {

	        // bind parameters
	        for (int i = 0; i < parameters.size(); i++) {
	            Object p = parameters.get(i);
	            if (p instanceof String) {
	                String ps = (String) p;
	                if (ps.matches("\\d+")) {
	                    try {
	                        s.setInt(i + 1, Integer.parseInt(ps));
	                    } catch (NumberFormatException nfe) {
	                        s.setString(i + 1, ps);
	                    }
	                } else {
	                    s.setString(i + 1, ps);
	                }
	            } else {
	                s.setObject(i + 1, p);
	            }
	        }

	        try (ResultSet rs = s.executeQuery()) {
	            while (rs.next()) {

	                GstBillingBean currentBb = new GstBillingBean();

	                // billno
	                currentBb.setBillno(rs.getString("billno"));

	                // datevalue  "Not given" if NULL
	                String dateVal = rs.getString("datevalue");
	                if (dateVal == null || dateVal.trim().isEmpty()) {
	                    currentBb.setDatevalue("Not given");
	                } else {
	                    currentBb.setDatevalue(dateVal);
	                }

	                // finalamount formatting
	                String amtStr = rs.getString("finalamount");
	                if (amtStr == null || amtStr.trim().isEmpty()) {
	                    amtStr = "0.0";
	                }

	                try {
	                    BigDecimal bd = new BigDecimal(amtStr);
	                    String totalStr = bd.toPlainString();
	                    if (!totalStr.contains(".")) totalStr = totalStr + ".0";
	                    currentBb.setFinalamount(totalStr);
	                } catch (NumberFormatException nfe) {
	                    currentBb.setFinalamount(amtStr);
	                }

	                baseClasses.add(currentBb);
	            }
	        }

	    } catch (SQLException e) {
	        log.error("Error retrieving permanent gst bill items: {}"+ e.getMessage()+ e);
	    }

	    return baseClasses;
	}

	
	public List<GstBillingBean> getQuotationBillItemsDetails(GstBillingBean bb) {
		
		    List<GstBillingBean> baseClasses = new ArrayList<>();

		    // SELECT for quotationbillingpermanent (Q) - uses quotbillid as record_id
		    String cpSelect =
		        "SELECT cp.quotbillid AS record_id, cp.itemid, ct.itemcode, cp.rate, cp.quantity, ct.itemname, " +
		        "cp.totalkg, cp.totalamount,cp.datevalue,cp.quotano, cp.grandtotal, cp.description, cp.status, cp.customername, cp.customeraddress, 'Q' AS source " +
		        "FROM quotationbillingpermanent cp LEFT JOIN item ct ON ct.itemid = cp.itemid";

		    // SELECT for dummyquotationbillingpermanent (D) - uses quotbillid as record_id
		    String dqSelect =
		        "SELECT dq.quotbillid AS record_id, NULL AS itemid, NULL AS itemcode, dq.rate, dq.quantity, dq.itemname, " +
		        "dq.totalkg, dq.totalamount,dq.datevalue,dq.quotano, dq.grandtotal, dq.description, dq.status, dq.customername, dq.customeraddress, 'D' AS source " +
		        "FROM dummyquotationbillingpermanent dq";

		    List<String> cpConditions = new ArrayList<>();
		    List<Object> cpParams = new ArrayList<>();

		    List<String> dqConditions = new ArrayList<>();
		    List<Object> dqParams = new ArrayList<>();

		    if (bb != null) {
		        // filter by itemid applies only to permanent (cp)
		        if (bb.getItemid() != null && !bb.getItemid().trim().isEmpty()) {
		            cpConditions.add("cp.itemid = ?");
		            cpParams.add(bb.getItemid().trim());
		        }

		        // filter by itemname applies to both
		        if (bb.getItemname() != null && !bb.getItemname().trim().isEmpty()) {
		            cpConditions.add("ct.itemname LIKE ?");
		            cpParams.add("%" + bb.getItemname().trim() + "%");

		            dqConditions.add("dq.itemname LIKE ?");
		            dqParams.add("%" + bb.getItemname().trim() + "%");
		        }

		        // filter by customername for both
		        if (bb.getCustomername() != null && !bb.getCustomername().trim().isEmpty()) {
		            String like = "%" + bb.getCustomername().trim() + "%";
		            cpConditions.add("cp.customername LIKE ?");
		            cpParams.add(like);

		            dqConditions.add("dq.customername LIKE ?");
		            dqParams.add(like);
		        }

		        // filter by quotano (billno) for both
		        if (bb.getBillno() != null && !bb.getBillno().trim().isEmpty()) {
		            cpConditions.add("cp.quotano = ?");
		            cpParams.add(bb.getBillno().trim());

		            dqConditions.add("dq.quotano = ?");
		            dqParams.add(bb.getBillno().trim());
		        }
		    }

		    StringBuilder sqlBuilder = new StringBuilder();
		    sqlBuilder.append("(").append(cpSelect);
		    if (!cpConditions.isEmpty()) {
		        sqlBuilder.append(" WHERE ").append(String.join(" AND ", cpConditions));
		    }
		    sqlBuilder.append(")");

		    sqlBuilder.append(" UNION ALL ");

		    sqlBuilder.append("(").append(dqSelect);
		    if (!dqConditions.isEmpty()) {
		        sqlBuilder.append(" WHERE ").append(String.join(" AND ", dqConditions));
		    }
		    sqlBuilder.append(")");

		    // Keep ordering same-style: record_id desc, and 'Q' rows before 'D' when same id
		    sqlBuilder.append(" ORDER BY record_id DESC, source DESC");

		    // Combine params in same order: cp params then dq params
		    List<Object> allParams = new ArrayList<>();
		    allParams.addAll(cpParams);
		    allParams.addAll(dqParams);

		    try (Connection cn = new DbCon().getconnection();
		         PreparedStatement ps = cn.prepareStatement(sqlBuilder.toString())) {

		        // set parameters
		        for (int i = 0; i < allParams.size(); i++) {
		            ps.setObject(i + 1, allParams.get(i));
		        }

		        try (ResultSet rs = ps.executeQuery()) {
		            while (rs.next()) {
		                GstBillingBean current = new GstBillingBean();

		                current.setRecordId(rs.getString("record_id"));
		                current.setSource(rs.getString("source"));

		                // itemid only for Q rows; will be null for D rows
		                current.setItemid(rs.getString("itemid"));
		                current.setItemcode(rs.getString("itemcode"));
		                current.setRate(rs.getString("rate"));
		                current.setQuantity(rs.getString("quantity"));
		                current.setItemname(rs.getString("itemname"));
		                current.setTotalkg(rs.getString("totalkg"));
		                current.setDatevalue(rs.getString("datevalue"));
		                current.setBillno(rs.getString("quotano"));
		                // grandtotal formatting (preserve .0 if integer)
		                try {
		                    java.math.BigDecimal grandBd = rs.getBigDecimal("grandtotal");
		                    if (grandBd == null) {
		                        current.setGrandtotal("0.0");
		                    } else {
		                        String g = grandBd.stripTrailingZeros().toPlainString();
		                        if (!g.contains(".")) g = g + ".0";
		                        current.setGrandtotal(g);
		                    }
		                } catch (Exception ex) {
		                    String g = rs.getString("grandtotal");
		                    if (g == null || g.trim().isEmpty()) {
		                        current.setGrandtotal("0.0");
		                    } else {
		                        try {
		                            java.math.BigDecimal bd = new java.math.BigDecimal(g.trim());
		                            String t = bd.stripTrailingZeros().toPlainString();
		                            if (!t.contains(".")) t = t + ".0";
		                            current.setGrandtotal(t);
		                        } catch (NumberFormatException nfe) {
		                            if (!g.contains(".")) g = g + ".0";
		                            current.setGrandtotal(g);
		                        }
		                    }
		                }

		                // totalamount formatting
		                String totalamount = rs.getString("totalamount");
		                String totalStr = (totalamount == null || totalamount.trim().isEmpty()) ? "0.0" : totalamount.trim();
		                try {
		                    java.math.BigDecimal bd = new java.math.BigDecimal(totalStr);
		                    totalStr = bd.stripTrailingZeros().toPlainString();
		                    if (!totalStr.contains(".")) totalStr = totalStr + ".0";
		                } catch (NumberFormatException nfe) {
		                    if (!totalStr.contains(".")) totalStr = totalStr + ".0";
		                }
		                current.setTotalamount(totalStr);

		                current.setDescription(rs.getString("description"));
		                current.setStatus(rs.getString("status"));
		                current.setCustomername(rs.getString("customername"));
		                current.setCustomeraddress(rs.getString("customeraddress"));
		                current.setDatevalue(rs.getString("datevalue"));
		                current.setBillno(rs.getString("quotano"));
		                baseClasses.add(current);
		            }
		        }

		    } catch (SQLException e) {
		        log.error("Error in getAllDummyQuotationItems (permanent/dummy permanent): " + e.getMessage(), e);
		    }

		    return baseClasses;
		}

	

	public List<GstBillingBean> getGroupedPermanentQuotationWithCustomer(GstBillingBean bb) {
	    List<GstBillingBean> billList = new ArrayList<>();

	    String sql = "SELECT gp.quotano AS billno, gp.totalamount AS totalamount, "
	               + "it.itemname AS itemname,gp.rate as rate, gp.quantity AS quantity "
	               + "FROM quotationbillingpermanent gp "
	               + "INNER JOIN item it ON gp.itemid = it.itemid "
	               + "WHERE gp.quotano = ? "
	               + "ORDER BY gp.quotano ASC";

	    try (Connection conn = new DbCon().getconnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setString(1, bb.getBillno().trim());

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                GstBillingBean bean = new GstBillingBean();
	                bean.setBillno(rs.getString("billno"));
	                bean.setTotalamount(rs.getString("totalamount"));
	                bean.setItemname(rs.getString("itemname"));
	                bean.setRate(rs.getString("rate"));
	                bean.setQuantity(rs.getString("quantity"));
	                billList.add(bean);
	            }
	        }
	    } catch (SQLException e) {
	        log.error("Error fetching grouped permanent quotation bills: " + e.getMessage(), e);
	    }
	    return billList;
	}

	public GstBillingBean getQuotationValueandTotalValue(GstBillingBean bb) {
		 
	    GstBillingBean billList =new GstBillingBean();

	    String sql =
	        "SELECT quotano , datevalue, totalamount, grandtotal," +
	        "       quantity, itemid, status " +
	        "FROM quotationbillingpermanent " +
	        "WHERE quotano  = ? " +
	        "ORDER BY quotano  ASC " +
	        "LIMIT 1";

	    try (Connection conn = new DbCon().getconnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setString(1, bb.getBillno());

	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {

	               

	            	billList.setBillno(rs.getString("quotano"));

	                           

	                billList.setTotalamount(rs.getString("totalamount"));
	                billList.setFinalamount(rs.getString("grandtotal"));
	               
	                billList.setQuantity(rs.getString("quantity"));
	                billList.setItemid(rs.getString("itemid"));
	               
	                billList.setStatus(rs.getString("status"));
	               
	            }
	        }

	    } catch (SQLException e) {
	        log.error("Error fetching single permanent bill row: {}"+ e.getMessage()+ e);
	    }

	    return billList;
	}
	public boolean deleteQuotationItemNameDetails(GstBillingBean sb) {
        boolean deletionSuccessful = false; // Initialize status to false
        Connection connection = new DbCon().getconnection();
        String itemid = sb.getItemid();
        int rowsAffected = 0;

        // Basic validation for the ID
        if (itemid == null || itemid.trim().isEmpty()) {
            log.warn("DAO: Attempt to delete Item Name with null or empty ID. Returning false.");
            // No exception thrown, just log and return false
            return false;
        }

        // Use try-with-resources for automatic closing of Connection and PreparedStatement
        try (
             PreparedStatement ps = connection.prepareStatement("delete from quotationbilling where itemid=?")) {

            connection.setAutoCommit(false); // Start transaction

            ps.setString(1, itemid);
            rowsAffected = ps.executeUpdate(); // Execute delete

            if (rowsAffected > 0) {
                connection.commit(); // Commit transaction if successful
                log.info("DAO: Successfully deleted Item Name : " + itemid);
                deletionSuccessful = true; // Set flag to true on success
            } else {
                connection.rollback(); // Rollback if no rows were affected (ID not found)
                log.warn("DAO: No Item Name with ID: " + itemid + " for deletion. Rolling back and returning false.");
                // deletionSuccessful remains false
            }

        } catch (SQLException e) {
            // Log the SQL exception details
            log.error("DAO: Database error during deletion of Item Name with ID: " + itemid + ". Error: " + e.getMessage(), e);
            try {
                // Attempt rollback on error
                if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
                     connection.rollback();
                }
            } catch (SQLException rollbackEx) {
                log.error("DAO: Error during rollback after failed deletion of Item Name with ID: " + itemid + ". Error: " + rollbackEx.getMessage(), rollbackEx);
            }
            // deletionSuccessful remains false
        } catch (Exception e) {
            // Catch any other unexpected exceptions
            log.error("DAO: An unexpected error occurred while deleting Item Name with ID: " + itemid + ". Error: " + e.getMessage(), e);
            // deletionSuccessful remains false
        }

        return deletionSuccessful; // Return the final status
    }
	
	public boolean deleteRetailItemNameDetails(GstBillingBean sb) {
        boolean deletionSuccessful = false; // Initialize status to false
        Connection connection = new DbCon().getconnection();
        String itemid = sb.getItemid();
        int rowsAffected = 0;

        // Basic validation for the ID
        if (itemid == null || itemid.trim().isEmpty()) {
            log.warn("DAO: Attempt to delete Item Name with null or empty ID. Returning false.");
            // No exception thrown, just log and return false
            return false;
        }

        // Use try-with-resources for automatic closing of Connection and PreparedStatement
        try (
             PreparedStatement ps = connection.prepareStatement("delete from retailbilling where itemid=?")) {

            connection.setAutoCommit(false); // Start transaction

            ps.setString(1, itemid);
            rowsAffected = ps.executeUpdate(); // Execute delete

            if (rowsAffected > 0) {
                connection.commit(); // Commit transaction if successful
                log.info("DAO: Successfully deleted Item Name : " + itemid);
                deletionSuccessful = true; // Set flag to true on success
            } else {
                connection.rollback(); // Rollback if no rows were affected (ID not found)
                log.warn("DAO: No Item Name with ID: " + itemid + " for deletion. Rolling back and returning false.");
                // deletionSuccessful remains false
            }

        } catch (SQLException e) {
            // Log the SQL exception details
            log.error("DAO: Database error during deletion of Item Name with ID: " + itemid + ". Error: " + e.getMessage(), e);
            try {
                // Attempt rollback on error
                if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
                     connection.rollback();
                }
            } catch (SQLException rollbackEx) {
                log.error("DAO: Error during rollback after failed deletion of Item Name with ID: " + itemid + ". Error: " + rollbackEx.getMessage(), rollbackEx);
            }
            // deletionSuccessful remains false
        } catch (Exception e) {
            // Catch any other unexpected exceptions
            log.error("DAO: An unexpected error occurred while deleting Item Name with ID: " + itemid + ". Error: " + e.getMessage(), e);
            // deletionSuccessful remains false
        }

        return deletionSuccessful; // Return the final status
    }
	
	
	public boolean deleteQuotationItem(String source, String recordId) {

	    if (source == null || recordId == null ||
	        source.trim().isEmpty() || recordId.trim().isEmpty()) {
	        return false;
	    }

	    String sql = null;

	    if (source.equalsIgnoreCase("Q")) {
	        sql = "DELETE FROM quotationbilling WHERE quotaid = ?";
	    } 
	    else if (source.equalsIgnoreCase("D")) {
	        sql = "DELETE FROM dummyquotationbilling WHERE quotaid = ?";
	    } 
	    else {
	        return false;
	    }

	    try (Connection con = new DbCon().getconnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, recordId);

	        int rows = ps.executeUpdate();
	        return rows == 1;

	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}
	
	public boolean deleteRetailItem(String source, String recordId) {

	    if (source == null || recordId == null ||
	        source.trim().isEmpty() || recordId.trim().isEmpty()) {
	        return false;
	    }

	    String sql = null;

	    if (source.equalsIgnoreCase("Q")) {
	        sql = "DELETE FROM retailbilling WHERE retailid = ?";
	    } 
	    else if (source.equalsIgnoreCase("D")) {
	        sql = "DELETE FROM dummyretailbilling WHERE retailid = ?";
	    } 
	    else {
	        return false;
	    }

	    try (Connection con = new DbCon().getconnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, recordId);

	        int rows = ps.executeUpdate();
	        return rows == 1;

	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}
	
	public boolean deleteCustomerAddedItemNameDetails(String source, String recordId) {

	    if (source == null || recordId == null ||
	        source.trim().isEmpty() || recordId.trim().isEmpty()) {
	        return false;
	    }

	    String sql = null;

	    if (source.equalsIgnoreCase("Q")) {
	        sql = "DELETE FROM customerbilling WHERE retailid = ?";
	    } 
	    else if (source.equalsIgnoreCase("D")) {
	        sql = "DELETE FROM dummycustomerbilling WHERE retailid = ?";
	    } 
	    else {
	        return false;
	    }

	    try (Connection con = new DbCon().getconnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, recordId);

	        int rows = ps.executeUpdate();
	        return rows == 1;

	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}

	public boolean deleteCustomerAddedItems(String recordId) {

	    if ( recordId == null || recordId.trim().isEmpty()) {
	        return false;
	    }

	    String sql = null;

	   sql = "DELETE FROM customerbilling WHERE retailid = ?";
	    

	    try (Connection con = new DbCon().getconnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, recordId);

	        int rows = ps.executeUpdate();
	        return rows == 1;

	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}
	
	public boolean deletePermaQuotationItemNameDetails(GstBillingBean sb) {
	    boolean deletionSuccessful = false;
	    Connection connection = new DbCon().getconnection();
	    String quotano = sb.getBillno(); // billno represents quotano
	    int rowsAffectedMain = 0;
	    int rowsAffectedDummy = 0;

	    if (quotano == null || quotano.trim().isEmpty()) {
	        log.warn("DAO: Attempt to delete with null or empty quotano. Returning false.");
	        return false;
	    }

	    try (
	        PreparedStatement psMain = connection.prepareStatement(
	                "DELETE FROM quotationbillingpermanent WHERE quotano=?");
	        PreparedStatement psDummy = connection.prepareStatement(
	                "DELETE FROM dummyquotationbillingpermanent WHERE quotano=?")
	    ) {
	        connection.setAutoCommit(false);

	        // MAIN TABLE DELETE
	        psMain.setString(1, quotano);
	        rowsAffectedMain = psMain.executeUpdate();

	        // DUMMY TABLE DELETE
	        psDummy.setString(1, quotano);
	        rowsAffectedDummy = psDummy.executeUpdate();

	        // SUCCESS only if at least one table deleted something
	        if (rowsAffectedMain > 0 || rowsAffectedDummy > 0) {
	            connection.commit();
	            log.info("DAO: Successfully deleted quotation rows with quotano: " + quotano
	                    + " | main=" + rowsAffectedMain + ", dummy=" + rowsAffectedDummy);
	            deletionSuccessful = true;
	        } else {
	            connection.rollback();
	            log.warn("DAO: No rows found for quotano: " + quotano + " in either table. Rollback.");
	        }

	    } catch (SQLException e) {
	        log.error("DAO: Error deleting quotation rows for quotano: " + quotano + ". Error: " + e.getMessage(), e);
	        try {
	            if (connection != null && !connection.getAutoCommit()) {
	                connection.rollback();
	            }
	        } catch (SQLException rollbackEx) {
	            log.error("DAO: Rollback failed after error deleting quotano: " + quotano + ". Error: " + rollbackEx.getMessage(), rollbackEx);
	        }
	    } catch (Exception e) {
	        log.error("DAO: Unexpected error during deletion for quotano: " + quotano + ". Error: " + e.getMessage(), e);
	    }

	    return deletionSuccessful;
	}

	public boolean deletePermaRetailItemNameDetails(GstBillingBean sb) {
	    boolean deletionSuccessful = false;
	    Connection connection = new DbCon().getconnection();
	    String quotano = sb.getBillno(); // billno represents quotano
	    int rowsAffectedMain = 0;
	    int rowsAffectedDummy = 0;

	    if (quotano == null || quotano.trim().isEmpty()) {
	        log.warn("DAO: Attempt to delete with null or empty quotano. Returning false.");
	        return false;
	    }

	    try (
	        PreparedStatement psMain = connection.prepareStatement(
	                "DELETE FROM retailbillingpermanent WHERE retailbillno=?");
	        PreparedStatement psDummy = connection.prepareStatement(
	                "DELETE FROM dummyretailbillingpermanent WHERE retailbillno=?")
	    ) {
	        connection.setAutoCommit(false);

	        // MAIN TABLE DELETE
	        psMain.setString(1, quotano);
	        rowsAffectedMain = psMain.executeUpdate();

	        // DUMMY TABLE DELETE
	        psDummy.setString(1, quotano);
	        rowsAffectedDummy = psDummy.executeUpdate();

	        // SUCCESS only if at least one table deleted something
	        if (rowsAffectedMain > 0 || rowsAffectedDummy > 0) {
	            connection.commit();
	            log.info("DAO: Successfully deleted quotation rows with retailbillno: " + quotano
	                    + " | main=" + rowsAffectedMain + ", dummy=" + rowsAffectedDummy);
	            deletionSuccessful = true;
	        } else {
	            connection.rollback();
	            log.warn("DAO: No rows found for quotano: " + quotano + " in either table. Rollback.");
	        }

	    } catch (SQLException e) {
	        log.error("DAO: Error deleting quotation rows for quotano: " + quotano + ". Error: " + e.getMessage(), e);
	        try {
	            if (connection != null && !connection.getAutoCommit()) {
	                connection.rollback();
	            }
	        } catch (SQLException rollbackEx) {
	            log.error("DAO: Rollback failed after error deleting quotano: " + quotano + ". Error: " + rollbackEx.getMessage(), rollbackEx);
	        }
	    } catch (Exception e) {
	        log.error("DAO: Unexpected error during deletion for quotano: " + quotano + ". Error: " + e.getMessage(), e);
	    }

	    return deletionSuccessful;
	}

	public boolean updateQtyQuotationAndAmount(String source, String recordId, String quantity, String amount, String ratevalue) {

	    String sql;

	    // choose table based on source
	    if ("Q".equalsIgnoreCase(source)) {
	        // quotationbilling table
	        sql = "UPDATE quotationbilling SET quantity = ?, totalamount = ?, rate = ? WHERE quotaid = ?";
	    } 
	    else if ("D".equalsIgnoreCase(source)) {
	        // dummyquotationbilling table
	        sql = "UPDATE dummyquotationbilling SET quantity = ?, totalamount = ?, rate = ? WHERE quotaid = ?";
	    } 
	    else {
	        // unknown source
	        return false;
	    }

	    try (Connection con = new DbCon().getconnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, quantity);
	        ps.setString(2, amount);
	        ps.setString(3, ratevalue);
	        ps.setString(4, recordId);   // quotaid in both tables

	        int updated = ps.executeUpdate();
	        return updated == 1;

	    } catch (SQLException ex) {
	        ex.printStackTrace();
	        return false;
	    }
	}

	public boolean updateCustomerAddedBill(String id, String quantity) {

	    String sql = "update customerbilling set quantity=? where retailid=?";
	    	try (Connection con = new DbCon().getconnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, quantity);
	        ps.setString(2, id);
	       
	        int updated = ps.executeUpdate();
	        return updated == 1;

	    } catch (SQLException ex) {
	        ex.printStackTrace();
	        return false;
	    }
	}
	
public boolean updateItemNameDetails(ItemDetailsBean cb)throws DaoException  {
		
		boolean updateSuccessfulm = false;
		String updateSql = "update item set itemname=?,description=? where itemid=?";
		
        try (Connection c = new DbCon().getconnection()) {
            c.setAutoCommit(false);
			
         // Update transport area name
            try (PreparedStatement psUpdate = c.prepareStatement(updateSql)) {
               
                psUpdate.setString(1, cb.getItemname());
                psUpdate.setString(2, cb.getDescription());
                psUpdate.setString(3, cb.getItemid());
                int rowsAffected = psUpdate.executeUpdate();
                updateSuccessfulm=true;
                if (rowsAffected == 0) {
                    c.rollback();
                    updateSuccessfulm=false;
                }
                
            }
			
            c.commit();
            return updateSuccessfulm;

        } catch (SQLException e) {
            throw new DaoException("Error updating Item Name:" + cb.getItemid(), e);
        }
    }
	
	
	public boolean updateQtyRetailAndAmount(String source, String recordId, String quantity, String amount, String ratevalue) {

	    String sql;

	    // choose table based on source
	    if ("Q".equalsIgnoreCase(source)) {
	        // quotationbilling table
	        sql = "UPDATE retailbilling SET quantity = ?, totalamount = ?, rate = ? WHERE retailid = ?";
	    } 
	    else if ("D".equalsIgnoreCase(source)) {
	        // dummyquotationbilling table
	        sql = "UPDATE dummyretailbilling SET quantity = ?, totalamount = ?, rate = ? WHERE retailid = ?";
	    } 
	    else {
	        // unknown source
	        return false;
	    }

	    try (Connection con = new DbCon().getconnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, quantity);
	        ps.setString(2, amount);
	        ps.setString(3, ratevalue);
	        ps.setString(4, recordId);   // quotaid in both tables

	        int updated = ps.executeUpdate();
	        return updated == 1;

	    } catch (SQLException ex) {
	        ex.printStackTrace();
	        return false;
	    }
	}
	
	
	public boolean updatePermanentRetailAndAmount(String source, String recordId, String quantity, String amount, String ratevalue) {
	    if (source == null || recordId == null) return false;
	    source = source.trim();
	    recordId = recordId.trim();
	    PreparedStatement psExtraAmtSum = null;
	    final String tblQ = "retailbillingpermanent";
	    final String tblD = "dummyretailbillingpermanent";

	    // Determine source table and other table
	    String srcTable = "Q".equalsIgnoreCase(source) ? tblQ
	                    : "D".equalsIgnoreCase(source) ? tblD
	                    : null;
	    String otherTable = "Q".equalsIgnoreCase(source) ? tblD : tblQ;

	    if (srcTable == null) return false;

	    // SQL statements
	    final String updateRowSql = "UPDATE " + srcTable + " SET quantity = ?, totalamount = ?, rate = ? WHERE retailid = ?";
	    final String findBillSql   = "SELECT retailbillno FROM " + srcTable + " WHERE retailid = ?";
	    final String sumQSql       = "SELECT COALESCE(SUM(totalamount),0) FROM " + tblQ + " WHERE retailbillno = ?";
	    final String sumDSql       = "SELECT COALESCE(SUM(totalamount),0) FROM " + tblD + " WHERE retailbillno = ?";
	    final String existsSql     = "SELECT COUNT(1) FROM %s WHERE retailbillno = ?"; // format with table name
	    final String sumEAmountSql	="SELECT COALESCE(SUM(extraamount),0) FROM extrabillamount WHERE retailbillno = ?";
	    final String updateGrandSql = "UPDATE %s SET grandtotal = ? WHERE retailbillno = ?"; // format with table name

	    Connection con = null;
	    try {
	        con = new DbCon().getconnection();
	        if (con == null) return false;
	        con.setAutoCommit(false);

	        // 1) update the specific row in the source table
	        try (PreparedStatement ps = con.prepareStatement(updateRowSql)) {
	            ps.setString(1, quantity);
	            ps.setString(2, amount);
	            ps.setString(3, ratevalue);
	            ps.setString(4, recordId);
	            int upd = ps.executeUpdate();
	            if (upd != 1) {
	                // row not found or not updated
	                con.rollback();
	                return false;
	            }
	        }

	        // 2) get the retailbillno for that updated row
	        String billno;
	        try (PreparedStatement ps = con.prepareStatement(findBillSql)) {
	            ps.setString(1, recordId);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (!rs.next()) {
	                    con.rollback();
	                    return false;
	                }
	                billno = rs.getString(1);
	            }
	        }

	        if (billno == null || billno.trim().isEmpty()) {
	            con.rollback();
	            return false;
	        }
	        billno = billno.trim();

	        // 3) compute sums from both tables
	        BigDecimal sumQ = BigDecimal.ZERO;
	        BigDecimal sumD = BigDecimal.ZERO;
	        try (PreparedStatement ps = con.prepareStatement(sumQSql)) {
	            ps.setString(1, billno);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    sumQ = rs.getBigDecimal(1);
	                    if (sumQ == null) sumQ = BigDecimal.ZERO;
	                }
	            }
	        }
	        try (PreparedStatement ps = con.prepareStatement(sumDSql)) {
	            ps.setString(1, billno);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    sumD = rs.getBigDecimal(1);
	                    if (sumD == null) sumD = BigDecimal.ZERO;
	                }
	            }
	        }

	        BigDecimal newGrand = sumQ.add(sumD);

	     // 4) Compute sums across Extra Amount table for this retailbillno
	        BigDecimal sumExAmt = BigDecimal.ZERO;
	       
	        // sum from extra amount
	        psExtraAmtSum = con.prepareStatement(sumEAmountSql);
	        psExtraAmtSum.setString(1, billno);
	        try (ResultSet rs = psExtraAmtSum.executeQuery()) {
	            if (rs.next()) {
	            	sumExAmt = rs.getBigDecimal(1);
	                if (sumExAmt == null) sumExAmt = BigDecimal.ZERO;
	            }
	        }
	        psExtraAmtSum.close();
	        psExtraAmtSum = null;

	        

	        BigDecimal newExtraSumAmt= sumExAmt.add(newGrand).setScale(2, RoundingMode.CEILING); 
	        
	        
	        
	        // 5) update grandtotal in both tables if they contain the bill
	        boolean updatedSomething = false;

	        // update Q if exists
	        try (PreparedStatement psExists = con.prepareStatement(String.format(existsSql, tblQ))) {
	            psExists.setString(1, billno);
	            try (ResultSet rs = psExists.executeQuery()) {
	                if (rs.next() && rs.getInt(1) > 0) {
	                    try (PreparedStatement psUpdate = con.prepareStatement(String.format(updateGrandSql, tblQ))) {
	                        psUpdate.setBigDecimal(1, newExtraSumAmt);
	                        psUpdate.setString(2, billno);
	                        int r = psUpdate.executeUpdate();
	                        if (r > 0) updatedSomething = true;
	                    }
	                }
	            }
	        }

	        // update D if exists
	        try (PreparedStatement psExists = con.prepareStatement(String.format(existsSql, tblD))) {
	            psExists.setString(1, billno);
	            try (ResultSet rs = psExists.executeQuery()) {
	                if (rs.next() && rs.getInt(1) > 0) {
	                    try (PreparedStatement psUpdate = con.prepareStatement(String.format(updateGrandSql, tblD))) {
	                        psUpdate.setBigDecimal(1, newExtraSumAmt);
	                        psUpdate.setString(2, billno);
	                        int r = psUpdate.executeUpdate();
	                        if (r > 0) updatedSomething = true;
	                    }
	                }
	            }
	        }

	        if (!updatedSomething) {
	            // no table had the bill? rollback
	            con.rollback();
	            return false;
	        }

	        // 6) commit
	        con.commit();
	        return true;

	    } catch (SQLException e) {
	        try { if (con != null) con.rollback(); } catch (SQLException ignore) {}
	        log.error("Error updating retail/amount and grandtotal (combined sum)", e);
	        return false;
	    } finally {
	        if (con != null) {
	            try { con.setAutoCommit(true); con.close(); } catch (SQLException ignore) {}
	        }
	    }
	}

	
	public boolean updatePermanentQuotationAndAmount(String source, String recordId, String quantity, String amount, 
													String ratevalue,String cusname,String cusaddress) {
	    if (source == null || recordId == null) return false;
	    source = source.trim();
	    recordId = recordId.trim();

	    final String tblQ = "quotationbillingpermanent";
	    final String tblD = "dummyquotationbillingpermanent";

	    // Determine source table and other table
	    String srcTable = "Q".equalsIgnoreCase(source) ? tblQ
	                    : "D".equalsIgnoreCase(source) ? tblD
	                    : null;
	    String otherTable = "Q".equalsIgnoreCase(source) ? tblD : tblQ;

	    if (srcTable == null) return false;

	    // SQL statements
	    
	    final String updateRowSql = "UPDATE " + srcTable + " SET quantity = ?, totalamount = ?, rate = ? WHERE quotbillid = ?";
	    final String findBillSql   = "SELECT quotano FROM " + srcTable + " WHERE quotbillid = ?";
	    final String sumQSql       = "SELECT COALESCE(SUM(totalamount),0) FROM " + tblQ + " WHERE quotano = ?";
	    final String sumDSql       = "SELECT COALESCE(SUM(totalamount),0) FROM " + tblD + " WHERE quotano = ?";
	    final String existsSql     = "SELECT COUNT(1) FROM %s WHERE quotano = ?"; // format with table name
	    final String updateGrandSql = "UPDATE %s SET grandtotal = ? WHERE quotano = ?"; // format with table name
	    //final String updateCustomerNamAddress = "UPDATE " + srcTable + " SET customername = ?, customeraddress = ? WHERE quotano = ?";
	    Connection con = null;
	    try {
	        con = new DbCon().getconnection();
	        if (con == null) return false;
	        con.setAutoCommit(false);

	        // 1) update the specific row in the source table
	        try (PreparedStatement ps = con.prepareStatement(updateRowSql)) {
	            ps.setString(1, quantity);
	            ps.setString(2, amount);
	            ps.setString(3, ratevalue);
	            ps.setString(4, recordId);
	            
	            
	            int upd = ps.executeUpdate();
	            if (upd != 1) {
	                // row not found or not updated
	                con.rollback();
	                return false;
	            }
	        }

	        // 2) get the retailbillno for that updated row
	        String billno;
	        try (PreparedStatement ps = con.prepareStatement(findBillSql)) {
	            ps.setString(1, recordId);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (!rs.next()) {
	                    con.rollback();
	                    return false;
	                }
	                billno = rs.getString(1);
	            }
	        }

	        if (billno == null || billno.trim().isEmpty()) {
	            con.rollback();
	            return false;
	        }
	        billno = billno.trim();

	        // 3) compute sums from both tables
	        BigDecimal sumQ = BigDecimal.ZERO;
	        BigDecimal sumD = BigDecimal.ZERO;
	        try (PreparedStatement ps = con.prepareStatement(sumQSql)) {
	            ps.setString(1, billno);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    sumQ = rs.getBigDecimal(1);
	                    if (sumQ == null) sumQ = BigDecimal.ZERO;
	                }
	            }
	        }
	        try (PreparedStatement ps = con.prepareStatement(sumDSql)) {
	            ps.setString(1, billno);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    sumD = rs.getBigDecimal(1);
	                    if (sumD == null) sumD = BigDecimal.ZERO;
	                }
	            }
	        }

	        BigDecimal newGrand = sumQ.add(sumD);

	        // 4) update grandtotal in both tables if they contain the bill
	        boolean updatedSomething = false;

	        // update Q if exists
	        try (PreparedStatement psExists = con.prepareStatement(String.format(existsSql, tblQ))) {
	            psExists.setString(1, billno);
	            try (ResultSet rs = psExists.executeQuery()) {
	                if (rs.next() && rs.getInt(1) > 0) {
	                    try (PreparedStatement psUpdate = con.prepareStatement(String.format(updateGrandSql, tblQ))) {
	                        psUpdate.setBigDecimal(1, newGrand);
	                        psUpdate.setString(2, billno);
	                        int r = psUpdate.executeUpdate();
	                        if (r > 0) updatedSomething = true;
	                    }
	                }
	            }
	        }

	        // update D if exists
	        try (PreparedStatement psExists = con.prepareStatement(String.format(existsSql, tblD))) {
	            psExists.setString(1, billno);
	            try (ResultSet rs = psExists.executeQuery()) {
	                if (rs.next() && rs.getInt(1) > 0) {
	                    try (PreparedStatement psUpdate = con.prepareStatement(String.format(updateGrandSql, tblD))) {
	                        psUpdate.setBigDecimal(1, newGrand);
	                        psUpdate.setString(2, billno);
	                        int r = psUpdate.executeUpdate();
	                        if (r > 0) updatedSomething = true;
	                    }
	                }
	            }
	        }

			
	        
	        
	        if (!updatedSomething) {
	            // no table had the bill? rollback
	            con.rollback();
	            return false;
	        }
	        
	     // 5) update customer name/address in both tables if they contain the bill
	     // skip if nothing to update
	     if (cusname != null || cusaddress != null) {
	         boolean custUpdatedSomething = false;
	         final String updateCustSqlTemplate = "UPDATE %s SET customername = ?, customeraddress = ? WHERE quotano = ?";

	         // update Q if exists
	         try (PreparedStatement psExists = con.prepareStatement(String.format(existsSql, tblQ))) {
	             psExists.setString(1, billno);
	             try (ResultSet rs = psExists.executeQuery()) {
	                 if (rs.next() && rs.getInt(1) > 0) {
	                     try (PreparedStatement psUpdate = con.prepareStatement(String.format(updateCustSqlTemplate, tblQ))) {
	                         psUpdate.setString(1, cusname);
	                         psUpdate.setString(2, cusaddress);
	                         psUpdate.setString(3, billno);
	                         int r = psUpdate.executeUpdate();
	                         if (r > 0) custUpdatedSomething = true;
	                     }
	                 }
	             }
	         }

	         // update D if exists
	         try (PreparedStatement psExists = con.prepareStatement(String.format(existsSql, tblD))) {
	             psExists.setString(1, billno);
	             try (ResultSet rs = psExists.executeQuery()) {
	                 if (rs.next() && rs.getInt(1) > 0) {
	                     try (PreparedStatement psUpdate = con.prepareStatement(String.format(updateCustSqlTemplate, tblD))) {
	                         psUpdate.setString(1, cusname);
	                         psUpdate.setString(2, cusaddress);
	                         psUpdate.setString(3, billno);
	                         int r = psUpdate.executeUpdate();
	                         if (r > 0) custUpdatedSomething = true;
	                     }
	                 }
	             }
	         }

	         if (!custUpdatedSomething) {
	             // neither table had the quotano (or no rows were updated) � treat as error
	             con.rollback();
	             return false;
	         }
	     }

	        // 6) commit
	        con.commit();
	        return true;

	    } catch (SQLException e) {
	        try { if (con != null) con.rollback(); } catch (SQLException ignore) {}
	        log.error("Error updating quotation/amount and grandtotal (combined sum)", e);
	        return false;
	    } finally {
	        if (con != null) {
	            try { con.setAutoCommit(true); con.close(); } catch (SQLException ignore) {}
	        }
	    }
	}

	
	public GstBillingBean createDummyItemQuotation(GstBillingBean bb) throws DaoException
	{
	Connection c = null;
    PreparedStatement ps = null;
    //GstBillingBean createdBean = new GstBillingBean(); // Name it createdBean for clarity
    String status="PENDING";
    try {
        c = new DbCon().getconnection(); // Get connection
   
        String sql = "insert into dummyquotationbilling(itemname,customername,quantity,totalamount,customeraddress,status,datevalue,rate) values(?,?,?,?,?,?,?,?)";
        ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); // This is key for retrieving auto-generated IDs
        ps.setString(1, bb.getItemname());
        ps.setString(2, bb.getCustomername());
        ps.setString(3, bb.getQuantity());
        ps.setString(4, bb.getTotalamount());
        ps.setString(5, bb.getCustomeraddress());
        ps.setString(6, status);
        ps.setString(7, bb.getDatevalue());
        ps.setString(8, bb.getRate());
        int affectedRows = ps.executeUpdate();

        if (affectedRows == 0) {
            //throw new SQLException("Creating baseclass failed, no rows affected.");
            log.error("Creating Item Name failed, no rows affected ");
            return null;
        }
        // Retrieve the auto-generated 'claid'
        try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
            if (generatedKeys.next()) {
                bb.setBillid(String.valueOf(generatedKeys.getInt(1))); // Assuming claid is an int and the first generated key
            } else {
                //throw new SQLException("Creating baseclass failed, no ID obtained.");
            	log.error("Creating Item Name failed, no ID obtained.");
            }
        }
        return bb;
    } catch (SQLException e) {
    	log.error("SQL Exception is "+e);
    	throw new DaoException("Error inserting Item for GST Bill: " + bb.getItemname(), e);
          	
    } finally {
        
        try {
            if (ps != null) {
                ps.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing PreparedStatement: " + e.getMessage());
        }
        if (c != null) {
		    
		    new DbCon().closeConnection(c);
		  }
    }
    
}

	public List<GstBillingBean> getAllDummyQuotationItems(GstBillingBean bb) {
        List<GstBillingBean> baseClasses = new ArrayList<>();

        // SELECT for quotationbilling (Q) - uses cp.quotaid as record_id
        String cpSelect = "SELECT cp.quotaid AS record_id, cp.itemid, ct.itemcode, cp.rate, cp.quantity, ct.itemname, "
                        + "cp.totalkg, cp.totalamount, cp.grandtotal, cp.description, cp.status, cp.customername, cp.customeraddress, 'Q' AS source "
                        + "FROM quotationbilling cp LEFT JOIN item ct ON ct.itemid = cp.itemid";

        // SELECT for dummyquotationbilling (D) - uses dq.quotaid as record_id
        String dqSelect = "SELECT dq.quotaid AS record_id, NULL AS itemid, NULL AS itemcode, dq.rate, dq.quantity, dq.itemname, "
                        + "dq.totalkg, dq.totalamount, dq.grandtotal, dq.description, dq.status, dq.customername, dq.customeraddress, 'D' AS source "
                        + "FROM dummyquotationbilling dq";

        List<String> cpConditions = new ArrayList<>();
        List<Object> cpParams = new ArrayList<>();

        List<String> dqConditions = new ArrayList<>();
        List<Object> dqParams = new ArrayList<>();

        if (bb != null) {
            // filter by itemid applies only to quotationbilling (cp)
            if (bb.getItemid() != null && !bb.getItemid().trim().isEmpty()) {
                cpConditions.add("cp.itemid = ?");
                cpParams.add(bb.getItemid().trim());
            }

            // filter by itemname apply to both subqueries
            if (bb.getItemname() != null && !bb.getItemname().trim().isEmpty()) {
                cpConditions.add("ct.itemname LIKE ?");
                cpParams.add("%" + bb.getItemname().trim() + "%");

                dqConditions.add("dq.itemname LIKE ?");
                dqParams.add("%" + bb.getItemname().trim() + "%");
            }

            // optional: filter by customername (both)
            if (bb.getCustomername() != null && !bb.getCustomername().trim().isEmpty()) {
                String like = "%" + bb.getCustomername().trim() + "%";
                cpConditions.add("cp.customername LIKE ?");
                cpParams.add(like);
                dqConditions.add("dq.customername LIKE ?");
                dqParams.add(like);
            }
        }

        StringBuilder sqlBuilder = new StringBuilder();
        sqlBuilder.append("(").append(cpSelect);
        if (!cpConditions.isEmpty()) {
            sqlBuilder.append(" WHERE ").append(String.join(" AND ", cpConditions));
        }
        sqlBuilder.append(")");

        sqlBuilder.append(" UNION ALL ");

        sqlBuilder.append("(").append(dqSelect);
        if (!dqConditions.isEmpty()) {
            sqlBuilder.append(" WHERE ").append(String.join(" AND ", dqConditions));
        }
        sqlBuilder.append(")");

        sqlBuilder.append(" ORDER BY record_id DESC, source DESC"); // Q rows (source='Q') will appear before D when same id

        // Combine parameters in the same order
        List<Object> allParams = new ArrayList<>();
        allParams.addAll(cpParams);
        allParams.addAll(dqParams);

        try (Connection cn = new DbCon().getconnection();
             PreparedStatement ps = cn.prepareStatement(sqlBuilder.toString())) {

            // set parameters
            for (int i = 0; i < allParams.size(); i++) {
                ps.setObject(i + 1, allParams.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    GstBillingBean current = new GstBillingBean();

                    current.setRecordId(rs.getString("record_id"));
                    current.setSource(rs.getString("source"));

                    // itemid only for Q rows; will be null for D rows
                    current.setItemid(rs.getString("itemid"));
                    current.setItemcode(rs.getString("itemcode"));
                    current.setRate(rs.getString("rate"));
                    current.setQuantity(rs.getString("quantity"));
                    current.setItemname(rs.getString("itemname"));
                    current.setTotalkg(rs.getString("totalkg"));
                    current.setGrandtotal(rs.getString("grandtotal"));
                    current.setDescription(rs.getString("description"));
                    current.setStatus(rs.getString("status"));
                    current.setCustomername(rs.getString("customername"));
                    current.setCustomeraddress(rs.getString("customeraddress"));

                    // totalamount format like you had: ensure string form, add .0 if integer
                    String totalamount = rs.getString("totalamount");
                    String totalStr = (totalamount == null || totalamount.trim().isEmpty()) ? "0.0" : totalamount.trim();
                    try {
                        BigDecimal bd = new BigDecimal(totalStr);
                        totalStr = bd.toPlainString();
                        if (!totalStr.contains(".")) totalStr = totalStr + ".0";
                    } catch (NumberFormatException nfe) {
                        if (!totalStr.contains(".")) totalStr = totalStr + ".0";
                    }
                    current.setTotalamount(totalStr);

                    baseClasses.add(current);
                }
            }

        } catch (SQLException e) {
            log.error("Error in getAllDummyQuotationItems: " + e.getMessage(), e);
        }

        return baseClasses;
    }

	public GstBillingBean getRetail(GstBillingBean bb)  { // Renamed parameter for clarity
		GstBillingBean bbean = null; // Initialize to null, will be populated if found
   
        try (Connection c = new DbCon().getconnection(); // Get connection
             PreparedStatement ps = c.prepareStatement("select itemid from retailbilling where itemid=?")) {
           

            ps.setString(1, bb.getItemid()); // Set the parameter
             
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) { 
                    bbean = new GstBillingBean();
                    
                    bbean.setItemid(rs.getString("itemid"));
                    }
                }

        } catch (SQLException e) {
            log.error("Database error during Billing retrieval for '" + bb.getItemid() + "': "+e);
        }
        return bbean; 
    }
	
	public GstBillingBean getCustomerBillItem(GstBillingBean bb)  { // Renamed parameter for clarity
		GstBillingBean bbean = null; // Initialize to null, will be populated if found
   
        try (Connection c = new DbCon().getconnection(); // Get connection
             PreparedStatement ps = c.prepareStatement("select itemid from customerbilling where itemid=?")) {
           

            ps.setString(1, bb.getItemid()); // Set the parameter
             
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) { 
                    bbean = new GstBillingBean();
                    
                    bbean.setItemid(rs.getString("itemid"));
                    }
                }

        } catch (SQLException e) {
            log.error("Database error during Billing retrieval for '" + bb.getItemid() + "': "+e);
        }
        return bbean; 
    }
	
	public GstBillingBean getPermanentRetail(GstBillingBean bb)  { // Renamed parameter for clarity
		GstBillingBean bbean = null; // Initialize to null, will be populated if found
   
        try (Connection c = new DbCon().getconnection(); // Get connection
             PreparedStatement ps = c.prepareStatement("select itemid from retailbillingpermanent where itemid=? and retailbillno=?")) {
           

            ps.setString(1, bb.getItemid()); // Set the parameter
            ps.setString(2, bb.getBillno()); // Set the parameter
             
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) { 
                    bbean = new GstBillingBean();
                    
                    bbean.setItemid(rs.getString("itemid"));
                    }
                }

        } catch (SQLException e) {
            log.error("Database error during Billing retrieval for '" + bb.getItemid() + "': "+e);
        }
        return bbean; 
    }
	
	public GstBillingBean getPermanentQuotation(GstBillingBean bb)  { // Renamed parameter for clarity
		GstBillingBean bbean = null; // Initialize to null, will be populated if found
   
        try (Connection c = new DbCon().getconnection(); // Get connection
             PreparedStatement ps = c.prepareStatement("select itemid from quotationbillingpermanent where itemid=? and quotano=?")) {
           

            ps.setString(1, bb.getItemid()); // Set the parameter
            ps.setString(2, bb.getBillno()); // Set the parameter
             
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) { 
                    bbean = new GstBillingBean();
                    
                    bbean.setItemid(rs.getString("itemid"));
                    }
                }

        } catch (SQLException e) {
            log.error("Database error during Billing retrieval for '" + bb.getItemid() + "': "+e);
        }
        return bbean; 
    }
	
	public GstBillingBean createRetail(GstBillingBean bb) throws DaoException
	{
	Connection c = null;
    PreparedStatement ps = null;
    //GstBillingBean createdBean = new GstBillingBean(); // Name it createdBean for clarity
String status="PENDING";
    try {
        c = new DbCon().getconnection(); // Get connection
   
        String sql = "insert into retailbilling(itemid,quantity,totalamount,status,rate) values(?,?,?,?,?)";
        ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); // This is key for retrieving auto-generated IDs
        ps.setString(1, bb.getItemid());
        
        ps.setString(2, bb.getQuantity());
        ps.setString(3, bb.getTotalamount());
        
        ps.setString(4, status);
      
        ps.setString(5, bb.getRate());
        int affectedRows = ps.executeUpdate();

        if (affectedRows == 0) {
            //throw new SQLException("Creating baseclass failed, no rows affected.");
            log.error("Creating Item Name failed, no rows affected ");
            return null;
        }
        // Retrieve the auto-generated 'claid'
        try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
            if (generatedKeys.next()) {
                bb.setBillid(String.valueOf(generatedKeys.getInt(1))); // Assuming claid is an int and the first generated key
            } else {
                //throw new SQLException("Creating baseclass failed, no ID obtained.");
            	log.error("Creating Item Name failed, no ID obtained.");
            }
        }
        return bb;
    } catch (SQLException e) {
    	log.error("SQL Exception is "+e);
    	throw new DaoException("Error inserting Item for GST Bill: " + bb.getItemid(), e);
          	
    } finally {
        
        try {
            if (ps != null) {
                ps.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing PreparedStatement: " + e.getMessage());
        }
        if (c != null) {
		    
		    new DbCon().closeConnection(c);
		  }
    }
    
}
	
	public GstBillingBean createCustomerBilling(GstBillingBean bb) throws DaoException
	{
	Connection c = null;
    PreparedStatement ps = null;
    //GstBillingBean createdBean = new GstBillingBean(); // Name it createdBean for clarity
    String status="admin";
    try {
        c = new DbCon().getconnection(); // Get connection
   
        String sql = "insert into customerbilling(itemid,quantity,status) values(?,?,?)";
        ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); // This is key for retrieving auto-generated IDs
        ps.setString(1, bb.getItemid());
        
        ps.setString(2, bb.getQuantity());
               
        ps.setString(3, status);
              
        int affectedRows = ps.executeUpdate();

        if (affectedRows == 0) {
            //throw new SQLException("Creating baseclass failed, no rows affected.");
            log.error("Creating Item Name failed, no rows affected ");
            return null;
        }
        // Retrieve the auto-generated 'claid'
        try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
            if (generatedKeys.next()) {
                bb.setBillid(String.valueOf(generatedKeys.getInt(1))); // Assuming claid is an int and the first generated key
            } else {
                //throw new SQLException("Creating baseclass failed, no ID obtained.");
            	log.error("Creating Item Name failed, no ID obtained.");
            }
        }
        return bb;
    } catch (SQLException e) {
    	log.error("SQL Exception is "+e);
    	throw new DaoException("Error inserting Item for GST Bill: " + bb.getItemid(), e);
          	
    } finally {
        
        try {
            if (ps != null) {
                ps.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing PreparedStatement: " + e.getMessage());
        }
        if (c != null) {
		    
		    new DbCon().closeConnection(c);
		  }
    }
    
}
	
	public GstBillingBean createCustomerBillingCustomer(GstBillingBean bb) throws DaoException
	{
	Connection c = null;
    PreparedStatement ps = null;
    //GstBillingBean createdBean = new GstBillingBean(); // Name it createdBean for clarity
    String status="PENDING";
    try {
        c = new DbCon().getconnection(); // Get connection
   
        String sql = "insert into customerbilling(itemid,quantity,status,username) values(?,?,?,?)";
        ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); // This is key for retrieving auto-generated IDs
        ps.setString(1, bb.getItemid());
        ps.setString(2, bb.getQuantity());
        ps.setString(3, status);
        ps.setString(4, bb.getUsername());
              
        int affectedRows = ps.executeUpdate();

        if (affectedRows == 0) {
            //throw new SQLException("Creating baseclass failed, no rows affected.");
            log.error("Creating Item Name failed, no rows affected ");
            return null;
        }
        // Retrieve the auto-generated 'claid'
        try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
            if (generatedKeys.next()) {
                bb.setBillid(String.valueOf(generatedKeys.getInt(1))); // Assuming claid is an int and the first generated key
            } else {
                //throw new SQLException("Creating baseclass failed, no ID obtained.");
            	log.error("Creating Item Name failed, no ID obtained.");
            }
        }
        return bb;
    } catch (SQLException e) {
    	log.error("SQL Exception is "+e);
    	throw new DaoException("Error inserting Item for GST Bill: " + bb.getItemid(), e);
          	
    } finally {
        
        try {
            if (ps != null) {
                ps.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing PreparedStatement: " + e.getMessage());
        }
        if (c != null) {
		    
		    new DbCon().closeConnection(c);
		  }
    }
    
}
	
	public GstBillingBean createPermanentRetail(GstBillingBean bb) throws DaoException {
	    Connection c = null;
	    PreparedStatement psInsert = null;
	    PreparedStatement psSum = null;
	    PreparedStatement psExtraAmtSum = null;
	    PreparedStatement psUpdate = null;
	    ResultSet generatedKeys = null;

	    final String insertSql = "INSERT INTO retailbillingpermanent(itemid, quantity, totalamount, status, rate, retailbillno) VALUES (?, ?, ?, ?, ?, ?)";
	    final String sumQSql   = "SELECT COALESCE(SUM(totalamount),0) FROM retailbillingpermanent WHERE retailbillno = ?";
	    final String sumDSql   = "SELECT COALESCE(SUM(totalamount),0) FROM dummyretailbillingpermanent WHERE retailbillno = ?";
	    final String sumEAmountSql="SELECT COALESCE(SUM(extraamount),0) FROM extrabillamount WHERE retailbillno = ?";
	    final String updateQ   = "UPDATE retailbillingpermanent SET grandtotal = ? WHERE retailbillno = ?";
	    final String updateD   = "UPDATE dummyretailbillingpermanent SET grandtotal = ? WHERE retailbillno = ?";
	    
	    try {
	        c = new DbCon().getconnection();
	        if (c == null) throw new DaoException("DB connection is null");

	        c.setAutoCommit(false); // start transaction

	        // 1) Insert new row (use RETURN_GENERATED_KEYS)
	        psInsert = c.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS);
	        psInsert.setString(1, bb.getItemid());
	        psInsert.setString(2, bb.getQuantity());
	        psInsert.setString(3, bb.getTotalamount());
	        psInsert.setString(4, "READY"); // status
	        psInsert.setString(5, bb.getRate());
	        psInsert.setString(6, bb.getBillno());

	        int affectedRows = psInsert.executeUpdate();
	        if (affectedRows == 0) {
	            c.rollback();
	            log.error("Creating retailbillingpermanent item failed, no rows affected.");
	            return null;
	        }

	        // get generated id
	        generatedKeys = psInsert.getGeneratedKeys();
	        if (generatedKeys != null && generatedKeys.next()) {
	            bb.setBillid(String.valueOf(generatedKeys.getInt(1)));
	        } else {
	            // Not fatal � continue but log
	            log.warn("No generated key obtained for retailbillingpermanent insert.");
	        }

	        // 2) Compute sums across both tables for this retailbillno
	        BigDecimal sumQ = BigDecimal.ZERO;
	        BigDecimal sumD = BigDecimal.ZERO;

	        // sum from Q
	        psSum = c.prepareStatement(sumQSql);
	        psSum.setString(1, bb.getBillno());
	        try (ResultSet rs = psSum.executeQuery()) {
	            if (rs.next()) {
	                sumQ = rs.getBigDecimal(1);
	                if (sumQ == null) sumQ = BigDecimal.ZERO;
	            }
	        }
	        psSum.close();
	        psSum = null;

	        // sum from D
	        psSum = c.prepareStatement(sumDSql);
	        psSum.setString(1, bb.getBillno());
	        try (ResultSet rs = psSum.executeQuery()) {
	            if (rs.next()) {
	                sumD = rs.getBigDecimal(1);
	                if (sumD == null) sumD = BigDecimal.ZERO;
	            }
	        }
	        psSum.close();
	        psSum = null;

	        BigDecimal newGrand = sumQ.add(sumD).setScale(2, RoundingMode.CEILING);
	        
	        
	        // 3) Compute sums across Extra Amount table for this retailbillno
	        BigDecimal sumExAmt = BigDecimal.ZERO;
	      
	        // sum from extra amount
	        psExtraAmtSum = c.prepareStatement(sumEAmountSql);
	        psExtraAmtSum.setString(1, bb.getBillno());
	        try (ResultSet rs = psExtraAmtSum.executeQuery()) {
	            if (rs.next()) {
	            	sumExAmt = rs.getBigDecimal(1);
	                if (sumExAmt == null) sumExAmt = BigDecimal.ZERO;
	            }
	        }
	        psExtraAmtSum.close();
	        psExtraAmtSum = null;

	        

	        BigDecimal newExtraSumAmt= sumExAmt.add(newGrand).setScale(2, RoundingMode.CEILING);
	        

	        // 4) Update grandtotal in retailbillingpermanent (if bill exists there)
	        psUpdate = c.prepareStatement(updateQ);
	        psUpdate.setBigDecimal(1, newExtraSumAmt);
	        psUpdate.setString(2, bb.getBillno());
	        psUpdate.executeUpdate();
	        psUpdate.close();
	        psUpdate = null;

	        // 5) Update grandtotal in dummyretailbillingpermanent (if bill exists there)
	        psUpdate = c.prepareStatement(updateD);
	        psUpdate.setBigDecimal(1, newExtraSumAmt);
	        psUpdate.setString(2, bb.getBillno());
	        psUpdate.executeUpdate();
	        psUpdate.close();
	        psUpdate = null;

	        // 6) Commit transaction
	        c.commit();

	        // set grandtotal on bean so caller has it
	        bb.setGrandtotal(newExtraSumAmt.stripTrailingZeros().toPlainString());
	        if (!bb.getGrandtotal().contains(".")) {
	            bb.setGrandtotal(bb.getGrandtotal() + ".0");
	        }

	        return bb;

	    } catch (SQLException e) {
	        // rollback on error
	        try { if (c != null) c.rollback(); } catch (SQLException ignore) {}
	        log.error("SQL Exception in createPermanentRetail: " + e.getMessage(), e);
	        throw new DaoException("Error inserting Item for GST Bill: " + bb.getItemid(), e);
	    } finally {
	        // cleanup
	        try { if (generatedKeys != null) generatedKeys.close(); } catch (SQLException ignore) {}
	        try { if (psInsert != null) psInsert.close(); } catch (SQLException ignore) {}
	        try { if (psSum != null) psSum.close(); } catch (SQLException ignore) {}
	        try { if ( psExtraAmtSum != null) psSum.close(); } catch (SQLException ignore) {}
	        try { if (psUpdate != null) psUpdate.close(); } catch (SQLException ignore) {}
	        if (c != null) {
	            try {
	                c.setAutoCommit(true);
	            } catch (SQLException ignore) {}
	            new DbCon().closeConnection(c);
	        }
	    }
	}

	public GstBillingBean createCustomerAddedRetailBillDetails(GstBillingBean bb) throws DaoException {
	    Connection c = null;
	    PreparedStatement psInsert = null;
	    PreparedStatement psSum = null;
	    PreparedStatement psUpdate = null;
	    ResultSet generatedKeys = null;

	    final String insertSql = "INSERT INTO customerbilling(itemid, quantity, totalamount, status, rate, username) VALUES (?, ?, ?, ?, ?, ?)";
	    //final String sumQSql   = "SELECT COALESCE(SUM(totalamount),0) FROM retailbillingpermanent WHERE retailbillno = ?";
	    //final String sumDSql   = "SELECT COALESCE(SUM(totalamount),0) FROM dummyretailbillingpermanent WHERE retailbillno = ?";
	    //final String updateQ   = "UPDATE retailbillingpermanent SET grandtotal = ? WHERE retailbillno = ?";
	    //final String updateD   = "UPDATE dummyretailbillingpermanent SET grandtotal = ? WHERE retailbillno = ?";

	    try {
	        c = new DbCon().getconnection();
	        if (c == null) throw new DaoException("DB connection is null");

	        c.setAutoCommit(false); // start transaction

	        // 1) Insert new row (use RETURN_GENERATED_KEYS)
	        psInsert = c.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS);
	        psInsert.setString(1, bb.getItemid());
	        psInsert.setString(2, bb.getQuantity());
	        psInsert.setString(3, bb.getTotalamount());
	        psInsert.setString(4, "PENDING"); // status
	        psInsert.setString(5, bb.getRate());
	        psInsert.setString(6, bb.getBillno());

	        int affectedRows = psInsert.executeUpdate();
	        if (affectedRows == 0) {
	            c.rollback();
	            log.error("Creating retailbillingpermanent item failed, no rows affected.");
	            return null;
	        }

	        // get generated id
	        generatedKeys = psInsert.getGeneratedKeys();
	        if (generatedKeys != null && generatedKeys.next()) {
	            bb.setBillid(String.valueOf(generatedKeys.getInt(1)));
	        } else {
	            // Not fatal � continue but log
	            log.warn("No generated key obtained for retailbillingpermanent insert.");
	        }

			/*
			 * // 2) Compute sums across both tables for this retailbillno BigDecimal sumQ =
			 * BigDecimal.ZERO; BigDecimal sumD = BigDecimal.ZERO;
			 * 
			 * // sum from Q //psSum = c.prepareStatement(sumQSql); psSum.setString(1,
			 * bb.getBillno()); try (ResultSet rs = psSum.executeQuery()) { if (rs.next()) {
			 * sumQ = rs.getBigDecimal(1); if (sumQ == null) sumQ = BigDecimal.ZERO; } }
			 * psSum.close(); psSum = null;
			 */

			/*
			 * // sum from D // psSum = c.prepareStatement(sumDSql); psSum.setString(1,
			 * bb.getBillno()); try (ResultSet rs = psSum.executeQuery()) { if (rs.next()) {
			 * sumD = rs.getBigDecimal(1); if (sumD == null) sumD = BigDecimal.ZERO; } }
			 * psSum.close(); psSum = null;
			 * 
			 * BigDecimal newGrand = sumQ.add(sumD).setScale(2, RoundingMode.CEILING);
			 */

			/*
			 * // 3) Update grandtotal in retailbillingpermanent (if bill exists there)
			 * psUpdate = c.prepareStatement(updateQ); psUpdate.setBigDecimal(1, newGrand);
			 * psUpdate.setString(2, bb.getBillno()); psUpdate.executeUpdate();
			 * psUpdate.close(); psUpdate = null;
			 */

			/*
			 * // 4) Update grandtotal in dummyretailbillingpermanent (if bill exists there)
			 * psUpdate = c.prepareStatement(updateD); psUpdate.setBigDecimal(1, newGrand);
			 * psUpdate.setString(2, bb.getBillno()); psUpdate.executeUpdate();
			 * psUpdate.close(); psUpdate = null;
			 */

	        // 5) Commit transaction
	        c.commit();

			/*
			 * // set grandtotal on bean so caller has it
			 * bb.setGrandtotal(newGrand.stripTrailingZeros().toPlainString()); if
			 * (!bb.getGrandtotal().contains(".")) { bb.setGrandtotal(bb.getGrandtotal() +
			 * ".0"); }
			 */

	        return bb;

	    } catch (SQLException e) {
	        // rollback on error
	        try { if (c != null) c.rollback(); } catch (SQLException ignore) {}
	        log.error("SQL Exception in createPermanentRetail: " + e.getMessage(), e);
	        throw new DaoException("Error inserting Item for GST Bill: " + bb.getItemid(), e);
	    } finally {
	        // cleanup
	        try { if (generatedKeys != null) generatedKeys.close(); } catch (SQLException ignore) {}
	        try { if (psInsert != null) psInsert.close(); } catch (SQLException ignore) {}
	        try { if (psSum != null) psSum.close(); } catch (SQLException ignore) {}
	        try { if (psUpdate != null) psUpdate.close(); } catch (SQLException ignore) {}
	        if (c != null) {
	            try {
	                c.setAutoCommit(true);
	            } catch (SQLException ignore) {}
	            new DbCon().closeConnection(c);
	        }
	    }
	}
	
	
	public GstBillingBean createPermanentQuotation(GstBillingBean bb) throws DaoException {
	    Connection c = null;
	    PreparedStatement psInsert = null;
	    PreparedStatement psSum = null;
	    PreparedStatement psUpdate = null;
	    ResultSet generatedKeys = null;

	    final String insertSql = "INSERT INTO quotationbillingpermanent(itemid, quantity, totalamount, status, rate, quotano,customername,customeraddress) VALUES (?, ?, ?, ?, ?, ?,?,?)";
	    final String sumQSql   = "SELECT COALESCE(SUM(totalamount),0) FROM quotationbillingpermanent WHERE quotano = ?";
	    final String sumDSql   = "SELECT COALESCE(SUM(totalamount),0) FROM dummyquotationbillingpermanent WHERE quotano = ?";
	    final String updateQ   = "UPDATE quotationbillingpermanent SET grandtotal = ? WHERE quotano = ?";
	    final String updateD   = "UPDATE dummyquotationbillingpermanent SET grandtotal = ? WHERE quotano = ?";

	    try {
	        c = new DbCon().getconnection();
	        if (c == null) throw new DaoException("DB connection is null");

	        c.setAutoCommit(false); // start transaction

	        // 1) Insert new row (use RETURN_GENERATED_KEYS)
	        psInsert = c.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS);
	        psInsert.setString(1, bb.getItemid());
	        psInsert.setString(2, bb.getQuantity());
	        psInsert.setString(3, bb.getTotalamount());
	        psInsert.setString(4, "READY"); // status
	        psInsert.setString(5, bb.getRate());
	        psInsert.setString(6, bb.getBillno());
	        psInsert.setString(7, bb.getCustomername());
	        psInsert.setString(8, bb.getCustomeraddress());
	        int affectedRows = psInsert.executeUpdate();
	        if (affectedRows == 0) {
	            c.rollback();
	            log.error("Creating quotationbillingpermanent item failed, no rows affected.");
	            return null;
	        }

	        // get generated id
	        generatedKeys = psInsert.getGeneratedKeys();
	        if (generatedKeys != null && generatedKeys.next()) {
	            bb.setBillid(String.valueOf(generatedKeys.getInt(1)));
	        } else {
	            // Not fatal � continue but log
	            log.warn("No generated key obtained for quotationbillingpermanent insert.");
	        }

	        // 2) Compute sums across both tables for this retailbillno
	        BigDecimal sumQ = BigDecimal.ZERO;
	        BigDecimal sumD = BigDecimal.ZERO;

	        // sum from Q
	        psSum = c.prepareStatement(sumQSql);
	        psSum.setString(1, bb.getBillno());
	        try (ResultSet rs = psSum.executeQuery()) {
	            if (rs.next()) {
	                sumQ = rs.getBigDecimal(1);
	                if (sumQ == null) sumQ = BigDecimal.ZERO;
	            }
	        }
	        psSum.close();
	        psSum = null;

	        // sum from D
	        psSum = c.prepareStatement(sumDSql);
	        psSum.setString(1, bb.getBillno());
	        try (ResultSet rs = psSum.executeQuery()) {
	            if (rs.next()) {
	                sumD = rs.getBigDecimal(1);
	                if (sumD == null) sumD = BigDecimal.ZERO;
	            }
	        }
	        psSum.close();
	        psSum = null;

	        BigDecimal newGrand = sumQ.add(sumD).setScale(2, RoundingMode.CEILING);

	        // 3) Update grandtotal in retailbillingpermanent (if bill exists there)
	        psUpdate = c.prepareStatement(updateQ);
	        psUpdate.setBigDecimal(1, newGrand);
	        psUpdate.setString(2, bb.getBillno());
	        psUpdate.executeUpdate();
	        psUpdate.close();
	        psUpdate = null;

	        // 4) Update grandtotal in dummyretailbillingpermanent (if bill exists there)
	        psUpdate = c.prepareStatement(updateD);
	        psUpdate.setBigDecimal(1, newGrand);
	        psUpdate.setString(2, bb.getBillno());
	        psUpdate.executeUpdate();
	        psUpdate.close();
	        psUpdate = null;

	        // 5) Commit transaction
	        c.commit();

	        // set grandtotal on bean so caller has it
	        bb.setGrandtotal(newGrand.stripTrailingZeros().toPlainString());
	        if (!bb.getGrandtotal().contains(".")) {
	            bb.setGrandtotal(bb.getGrandtotal() + ".0");
	        }

	        return bb;

	    } catch (SQLException e) {
	        // rollback on error
	        try { if (c != null) c.rollback(); } catch (SQLException ignore) {}
	        log.error("SQL Exception in createPermanentRetail: " + e.getMessage(), e);
	        throw new DaoException("Error inserting Item for GST Bill: " + bb.getItemid(), e);
	    } finally {
	        // cleanup
	        try { if (generatedKeys != null) generatedKeys.close(); } catch (SQLException ignore) {}
	        try { if (psInsert != null) psInsert.close(); } catch (SQLException ignore) {}
	        try { if (psSum != null) psSum.close(); } catch (SQLException ignore) {}
	        try { if (psUpdate != null) psUpdate.close(); } catch (SQLException ignore) {}
	        if (c != null) {
	            try {
	                c.setAutoCommit(true);
	            } catch (SQLException ignore) {}
	            new DbCon().closeConnection(c);
	        }
	    }
	}
	
	public List<GstBillingBean> getAllDummyRetailItems(GstBillingBean bb) {
        List<GstBillingBean> baseClasses = new ArrayList<>();

        // SELECT for quotationbilling (Q) - uses cp.quotaid as record_id
        String cpSelect = "SELECT cp.retailid AS record_id, cp.itemid, ct.itemcode, cp.rate, cp.quantity, ct.itemname, "
                        + "cp.totalamount, cp.grandtotal,  cp.status, 'Q' AS source "
                        + "FROM retailbilling cp LEFT JOIN item ct ON ct.itemid = cp.itemid";

        // SELECT for dummyquotationbilling (D) - uses dq.quotaid as record_id
        String dqSelect = "SELECT dq.retailid AS record_id, NULL AS itemid, NULL AS itemcode, dq.rate, dq.quantity, dq.itemname, "
                        + "dq.totalamount, dq.grandtotal,  dq.status, 'D' AS source "
                        + "FROM dummyretailbilling dq";

        List<String> cpConditions = new ArrayList<>();
        List<Object> cpParams = new ArrayList<>();

        List<String> dqConditions = new ArrayList<>();
        List<Object> dqParams = new ArrayList<>();

        if (bb != null) {
            // filter by itemid applies only to quotationbilling (cp)
            if (bb.getItemid() != null && !bb.getItemid().trim().isEmpty()) {
                cpConditions.add("cp.itemid = ?");
                cpParams.add(bb.getItemid().trim());
            }

            // filter by itemname apply to both subqueries
            if (bb.getItemname() != null && !bb.getItemname().trim().isEmpty()) {
                cpConditions.add("ct.itemname LIKE ?");
                cpParams.add("%" + bb.getItemname().trim() + "%");

                dqConditions.add("dq.itemname LIKE ?");
                dqParams.add("%" + bb.getItemname().trim() + "%");
            }

           
        }

        StringBuilder sqlBuilder = new StringBuilder();
        sqlBuilder.append("(").append(cpSelect);
        if (!cpConditions.isEmpty()) {
            sqlBuilder.append(" WHERE ").append(String.join(" AND ", cpConditions));
        }
        sqlBuilder.append(")");

        sqlBuilder.append(" UNION ALL ");

        sqlBuilder.append("(").append(dqSelect);
        if (!dqConditions.isEmpty()) {
            sqlBuilder.append(" WHERE ").append(String.join(" AND ", dqConditions));
        }
        sqlBuilder.append(")");

        sqlBuilder.append(" ORDER BY record_id DESC, source DESC"); // Q rows (source='Q') will appear before D when same id

        // Combine parameters in the same order
        List<Object> allParams = new ArrayList<>();
        allParams.addAll(cpParams);
        allParams.addAll(dqParams);

        try (Connection cn = new DbCon().getconnection();
             PreparedStatement ps = cn.prepareStatement(sqlBuilder.toString())) {

            // set parameters
            for (int i = 0; i < allParams.size(); i++) {
                ps.setObject(i + 1, allParams.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    GstBillingBean current = new GstBillingBean();

                    current.setRecordId(rs.getString("record_id"));
                    current.setSource(rs.getString("source"));

                    // itemid only for Q rows; will be null for D rows
                    current.setItemid(rs.getString("itemid"));
                    current.setItemcode(rs.getString("itemcode"));
                    current.setRate(rs.getString("rate"));
                    current.setQuantity(rs.getString("quantity"));
                    current.setItemname(rs.getString("itemname"));
                   
                    current.setGrandtotal(rs.getString("grandtotal"));
                    
                    current.setStatus(rs.getString("status"));
                    

                    // totalamount format like you had: ensure string form, add .0 if integer
                    String totalamount = rs.getString("totalamount");
                    String totalStr = (totalamount == null || totalamount.trim().isEmpty()) ? "0.0" : totalamount.trim();
                    try {
                        BigDecimal bd = new BigDecimal(totalStr);
                        totalStr = bd.toPlainString();
                        if (!totalStr.contains(".")) totalStr = totalStr + ".0";
                    } catch (NumberFormatException nfe) {
                        if (!totalStr.contains(".")) totalStr = totalStr + ".0";
                    }
                    current.setTotalamount(totalStr);

                    baseClasses.add(current);
                }
            }

        } catch (SQLException e) {
            log.error("Error in getAllDummyRetailItems: " + e.getMessage(), e);
        }

        return baseClasses;
    }

	public List<GstBillingBean> getAllPermanentCashItems(GstBillingBean bb) {
	    List<GstBillingBean> result = new ArrayList<>();

	    // Build per-table aggregation selects (grouped by retailbillno)
	    String cpAgg = "SELECT cp.retailbillno AS retailbillno, " +
	                   "       MAX(cp.grandtotal) AS grandtotal_q, " + // grandtotal from Q
	                   "       0 AS grandtotal_d, " +                  // placeholder for union
	                   "       COUNT(*) AS items_count, " +
	                   "       COALESCE(SUM(cp.quantity+0),0) AS total_quantity " +
	                   "FROM retailbillingpermanent cp " +
	                   "LEFT JOIN item ct ON ct.itemid = cp.itemid ";

	    String dqAgg = "SELECT dq.retailbillno AS retailbillno, " +
	                   "       0 AS grandtotal_q, " +                 // placeholder for union
	                   "       MAX(dq.grandtotal) AS grandtotal_d, " +// grandtotal from D
	                   "       COUNT(*) AS items_count, " +
	                   "       COALESCE(SUM(dq.quantity+0),0) AS total_quantity " +
	                   "FROM dummyretailbillingpermanent dq ";

	    List<String> cpConds = new ArrayList<>();
	    List<Object> cpParams = new ArrayList<>();

	    List<String> dqConds = new ArrayList<>();
	    List<Object> dqParams = new ArrayList<>();

	    if (bb != null) {
	        // itemid filter applies only to retailbillingpermanent (Q)
	        if (bb.getItemid() != null && !bb.getItemid().trim().isEmpty()) {
	            cpConds.add("cp.itemid = ?");
	            cpParams.add(bb.getItemid().trim());
	        }

	        // billno filter applies to both
	        if (bb.getBillno() != null && !bb.getBillno().trim().isEmpty()) {
	            cpConds.add("cp.retailbillno = ?");
	            cpParams.add(bb.getBillno().trim());

	            dqConds.add("dq.retailbillno = ?");
	            dqParams.add(bb.getBillno().trim());
	        }

	        // itemname filter applies to both (note cp requires join to ct)
	        if (bb.getItemname() != null && !bb.getItemname().trim().isEmpty()) {
	            cpConds.add("ct.itemname LIKE ?");
	            cpParams.add("%" + bb.getItemname().trim() + "%");

	            dqConds.add("dq.itemname LIKE ?");
	            dqParams.add("%" + bb.getItemname().trim() + "%");
	        }
	    }

	    StringBuilder unionBuilder = new StringBuilder();

	    // cpAgg with WHERE + GROUP BY
	    unionBuilder.append("(").append(cpAgg);
	    if (!cpConds.isEmpty()) {
	        unionBuilder.append(" WHERE ").append(String.join(" AND ", cpConds));
	    }
	    unionBuilder.append(" GROUP BY cp.retailbillno)");
	    unionBuilder.append(" UNION ALL ");
	    // dqAgg with WHERE + GROUP BY
	    unionBuilder.append("(").append(dqAgg);
	    if (!dqConds.isEmpty()) {
	        unionBuilder.append(" WHERE ").append(String.join(" AND ", dqConds));
	    }
	    unionBuilder.append(" GROUP BY dq.retailbillno)");
	    // outer aggregation: combine rows from both subqueries by retailbillno
	    String finalSql = "SELECT t.retailbillno, " +
	                      "       MAX(t.grandtotal_q) AS grandtotal_q, " +
	                      "       MAX(t.grandtotal_d) AS grandtotal_d, " +
	                      "       SUM(t.items_count) AS items_count, " +
	                      "       SUM(t.total_quantity) AS total_quantity " +
	                      "FROM (" + unionBuilder.toString() + ") t " +
	                      "GROUP BY t.retailbillno " +
	                      "ORDER BY t.retailbillno DESC";

	    // Combine params in same order cpParams then dqParams (for union subqueries)
	    List<Object> allParams = new ArrayList<>();
	    allParams.addAll(cpParams);
	    allParams.addAll(dqParams);

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement ps = cn.prepareStatement(finalSql)) {

	        // set parameters (if any)
	        for (int i = 0; i < allParams.size(); i++) {
	            ps.setObject(i + 1, allParams.get(i));
	        }

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                GstBillingBean bean = new GstBillingBean();

	                String billno = rs.getString("retailbillno");
	                bean.setBillno(billno); // ensure GstBillingBean has setBillno

	                // raw per-table grandtotals (0 if not present)
	                double grandQ = rs.getDouble("grandtotal_q");
	                double grandD = rs.getDouble("grandtotal_d");

	                // aggregated counts / quantities
	                int itemsCount = rs.getInt("items_count");
	                double totalQty = rs.getDouble("total_quantity");

	                // conflict detection
	                boolean conflict = false;
	                Double finalGrand = null;
	                String grandSource = "NONE";

	                boolean hasQ = grandQ != 0.0;
	                boolean hasD = grandD != 0.0;

	                if (hasQ && hasD) {
	                    if (Math.abs(grandQ - grandD) < 0.0001) {
	                        // they match
	                        finalGrand = grandQ;
	                        grandSource = "BOTH";
	                    } else {
	                        // mismatch: prefer Q (retailbillingpermanent) deterministically
	                        finalGrand = grandQ;
	                        grandSource = "Q_PREFERRED";
	                        conflict = true;
	                    }
	                } else if (hasQ) {
	                    finalGrand = grandQ;
	                    grandSource = "Q";
	                } else if (hasD) {
	                    finalGrand = grandD;
	                    grandSource = "D";
	                } else {
	                    finalGrand = 0.0;
	                    grandSource = "NONE";
	                }

	                // set fields on bean � add setters on GstBillingBean if not present:
	                // setItemsCount(int), setTotalQuantity(double), setGrandtotal(String),
	                // setGrandtotalQ(String), setGrandtotalD(String), setGrandtotalSource(String),
	                // setConflictFlag(boolean)
	                bean.setItemsCount(String.valueOf(itemsCount));
	                bean.setTotalQuantity(String.valueOf(totalQty));

	                // store computed final grandtotal as string (preserve formatting)
	                BigDecimal bdFinal = BigDecimal.valueOf(finalGrand).stripTrailingZeros();
	                String finalGrandStr = bdFinal.scale() <= 0 ? bdFinal.toPlainString() + ".0" : bdFinal.toPlainString();
	                bean.setGrandtotal(finalGrandStr);

	                // keep both raw grand totals too for audit
	                bean.setGrandtotalQ(grandQ == 0.0 ? null : String.valueOf(grandQ));
	                bean.setGrandtotalD(grandD == 0.0 ? null : String.valueOf(grandD));
	                bean.setGrandtotalSource(grandSource);
	                bean.setConflictFlag(String.valueOf(conflict));

	                // optional: set recordId to billno (or leave blank)
	                bean.setRecordId(billno);

	                result.add(bean);
	            }
	        }

	    } catch (SQLException e) {
	        log.error("Error in getAllPermanentCashItems (aggregated): " + e.getMessage(), e);
	    }

	    return result;
	}
	
	public List<GstBillingBean> getAllCustomerOrderedItems(GstBillingBean bb) {
	    List<GstBillingBean> result = new ArrayList<>();

	    // Per-table aggregated selects grouped by username
	    String qAgg =
	        "SELECT cp.username AS username, " +
	        "       MAX(cp.grandtotal) AS grandtotal_q, " +
	        "       0 AS grandtotal_d, " +
	        "       COUNT(*) AS items_count, " +
	        "       COALESCE(SUM(cp.quantity+0),0) AS total_quantity " +
	        "FROM customerbilling cp ";

	    String dAgg =
	        "SELECT dq.username AS username, " +
	        "       0 AS grandtotal_q, " +
	        "       MAX(dq.grandtotal) AS grandtotal_d, " +
	        "       COUNT(*) AS items_count, " +
	        "       COALESCE(SUM(dq.quantity+0),0) AS total_quantity " +
	        "FROM dummycustomerbilling dq ";

	    List<String> qConds = new ArrayList<>();
	    List<Object> qParams = new ArrayList<>();

	    List<String> dConds = new ArrayList<>();
	    List<Object> dParams = new ArrayList<>();

	    if (bb != null) {
	        // optional filters: username, itemid (only applies to customerbilling), itemname (applies to dummy)
	        if (bb.getUsername() != null && !bb.getUsername().trim().isEmpty()) {
	            qConds.add("cp.username LIKE ?");
	            qParams.add("%" + bb.getUsername().trim() + "%");

	            dConds.add("dq.username LIKE ?");
	            dParams.add("%" + bb.getUsername().trim() + "%");
	        }

	        if (bb.getItemid() != null && !bb.getItemid().trim().isEmpty()) {
	            qConds.add("cp.itemid = ?");
	            qParams.add(bb.getItemid().trim());
	            // dummycustomerbilling has itemname not itemid; skip for dAgg unless you add mapping
	        }

	        if (bb.getItemname() != null && !bb.getItemname().trim().isEmpty()) {
	            // For customerbilling we may need to join item table to filter by name (if available)
	            // If you want itemname filter on customerbilling, join item table:
	            // qAgg should include "LEFT JOIN item it ON it.itemid = cp.itemid"
	            // and below add "it.itemname LIKE ?"
	            // For now assume itemname filter applies only to dummycustomerbilling
	            dConds.add("dq.itemname LIKE ?");
	            dParams.add("%" + bb.getItemname().trim() + "%");
	        }
	    }

	    StringBuilder unionBuilder = new StringBuilder();

	    // Append qAgg with optional WHERE and GROUP BY
	    unionBuilder.append("(").append(qAgg);
	    if (!qConds.isEmpty()) {
	        unionBuilder.append(" WHERE ").append(String.join(" AND ", qConds));
	    }
	    unionBuilder.append(" GROUP BY cp.username)");
	    unionBuilder.append(" UNION ALL ");
	    // Append dAgg with optional WHERE and GROUP BY
	    unionBuilder.append("(").append(dAgg);
	    if (!dConds.isEmpty()) {
	        unionBuilder.append(" WHERE ").append(String.join(" AND ", dConds));
	    }
	    unionBuilder.append(" GROUP BY dq.username)");

	    // Outer aggregate grouped by username
	    String finalSql =
	        "SELECT t.username, " +
	        "       MAX(t.grandtotal_q) AS grandtotal_q, " +
	        "       MAX(t.grandtotal_d) AS grandtotal_d, " +
	        "       SUM(t.items_count) AS items_count, " +
	        "       SUM(t.total_quantity) AS total_quantity " +
	        "FROM (" + unionBuilder.toString() + ") t " +
	        "GROUP BY t.username " +
	        "ORDER BY t.username ASC";

	    // Combine params in order (qParams then dParams)
	    List<Object> allParams = new ArrayList<>();
	    allParams.addAll(qParams);
	    allParams.addAll(dParams);

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement ps = cn.prepareStatement(finalSql)) {

	        for (int i = 0; i < allParams.size(); i++) {
	            ps.setObject(i + 1, allParams.get(i));
	        }

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                GstBillingBean bean = new GstBillingBean();

	                String username = rs.getString("username");
	                bean.setUsername(username);

	                double grandQ = rs.getDouble("grandtotal_q"); // 0 if none
	                double grandD = rs.getDouble("grandtotal_d");

	                int itemsCount = rs.getInt("items_count");
	                double totalQty = rs.getDouble("total_quantity");

	                // Decide final grand total and detect conflicts
	                boolean conflict = false;
	                Double finalGrand = null;
	                String grandSource = "NONE";

	                boolean hasQ = grandQ != 0.0;
	                boolean hasD = grandD != 0.0;

	                if (hasQ && hasD) {
	                    if (Math.abs(grandQ - grandD) < 0.0001) {
	                        finalGrand = grandQ;
	                        grandSource = "BOTH";
	                    } else {
	                        // deterministic preference: prefer customerbilling's value
	                        finalGrand = grandQ;
	                        grandSource = "Q_PREFERRED";
	                        conflict = true;
	                    }
	                } else if (hasQ) {
	                    finalGrand = grandQ;
	                    grandSource = "Q";
	                } else if (hasD) {
	                    finalGrand = grandD;
	                    grandSource = "D";
	                } else {
	                    finalGrand = 0.0;
	                    grandSource = "NONE";
	                }

	                bean.setItemsCount(String.valueOf(itemsCount));
	                bean.setTotalQuantity(String.valueOf(totalQty));

	                // Format grand total nicely
	                BigDecimal bdFinal = BigDecimal.valueOf(finalGrand).stripTrailingZeros();
	                String finalGrandStr = bdFinal.scale() <= 0 ? bdFinal.toPlainString() + ".0" : bdFinal.toPlainString();
	                bean.setGrandtotal(finalGrandStr);

	                bean.setGrandtotalQ(hasQ ? String.valueOf(grandQ) : null);
	                bean.setGrandtotalD(hasD ? String.valueOf(grandD) : null);
	                bean.setGrandtotalSource(grandSource);
	                bean.setConflictFlag(String.valueOf(conflict));

	                result.add(bean);
	            }
	        }

	    } catch (SQLException e) {
	        log.error("Error retrieving customer-wise aggregates: " + e.getMessage(), e);
	    }

	    return result;
	}

	
	public List<GstBillingBean> getAllQuotationBillItems(GstBillingBean bb) {
	    List<GstBillingBean> result = new ArrayList<>();

	    // Build per-table aggregation selects (grouped by retailbillno)
	    String cpAgg = "SELECT cp.quotano AS retailbillno,"
	    				+ "MAX(cp.customername) AS customername, " +
	                   "       MAX(cp.grandtotal) AS grandtotal_q, " + // grandtotal from Q
	                   "       0 AS grandtotal_d, " +                  // placeholder for union
	                   "       COUNT(*) AS items_count, " +
	                   "       COALESCE(SUM(cp.quantity+0),0) AS total_quantity " +
	                   "FROM quotationbillingpermanent cp " +
	                   "LEFT JOIN item ct ON ct.itemid = cp.itemid ";

	    String dqAgg = "SELECT dq.quotano AS retailbillno,  " +
	    		 "MAX(dq.customername) AS customername, " +
	                   "       0 AS grandtotal_q, " +                 // placeholder for union
	                   "       MAX(dq.grandtotal) AS grandtotal_d, " +// grandtotal from D
	                   "       COUNT(*) AS items_count, " +
	                   "       COALESCE(SUM(dq.quantity+0),0) AS total_quantity " +
	                   "FROM dummyquotationbillingpermanent dq ";

	    List<String> cpConds = new ArrayList<>();
	    List<Object> cpParams = new ArrayList<>();

	    List<String> dqConds = new ArrayList<>();
	    List<Object> dqParams = new ArrayList<>();

	    if (bb != null) {
	        // itemid filter applies only to retailbillingpermanent (Q)
	        if (bb.getItemid() != null && !bb.getItemid().trim().isEmpty()) {
	            cpConds.add("cp.itemid = ?");
	            cpParams.add(bb.getItemid().trim());
	        }

	        // billno filter applies to both
	        if (bb.getBillno() != null && !bb.getBillno().trim().isEmpty()) {
	            cpConds.add("cp.quotano = ?");
	            cpParams.add(bb.getBillno().trim());

	            dqConds.add("dq.quotano = ?");
	            dqParams.add(bb.getBillno().trim());
	        }

	        // itemname filter applies to both (note cp requires join to ct)
	        if (bb.getItemname() != null && !bb.getItemname().trim().isEmpty()) {
	            cpConds.add("ct.itemname LIKE ?");
	            cpParams.add("%" + bb.getItemname().trim() + "%");

	            dqConds.add("dq.itemname LIKE ?");
	            dqParams.add("%" + bb.getItemname().trim() + "%");
	        }
	    }

	    StringBuilder unionBuilder = new StringBuilder();

	    // cpAgg with WHERE + GROUP BY
	    unionBuilder.append("(").append(cpAgg);
	    if (!cpConds.isEmpty()) {
	        unionBuilder.append(" WHERE ").append(String.join(" AND ", cpConds));
	    }
	    unionBuilder.append(" GROUP BY cp.quotano)");
	    unionBuilder.append(" UNION ALL ");
	    // dqAgg with WHERE + GROUP BY
	    unionBuilder.append("(").append(dqAgg);
	    if (!dqConds.isEmpty()) {
	        unionBuilder.append(" WHERE ").append(String.join(" AND ", dqConds));
	    }
	    unionBuilder.append(" GROUP BY dq.quotano)");
	    // outer aggregation: combine rows from both subqueries by retailbillno
	    String finalSql = "SELECT t.retailbillno, " +
	    		 "       COALESCE(MAX(CASE WHEN t.grandtotal_q IS NOT NULL THEN t.customername END), " +
	    		 "                MAX(CASE WHEN t.grandtotal_d IS NOT NULL THEN t.customername END)) AS customername, " +
	                      "       MAX(t.grandtotal_q) AS grandtotal_q, " +
	                      "       MAX(t.grandtotal_d) AS grandtotal_d, " +
	                      "       SUM(t.items_count) AS items_count, " +
	                      "       SUM(t.total_quantity) AS total_quantity " +
	                      "FROM (" + unionBuilder.toString() + ") t " +
	                      "GROUP BY t.retailbillno " +
	                      "ORDER BY t.retailbillno DESC";

	    // Combine params in same order cpParams then dqParams (for union subqueries)
	    List<Object> allParams = new ArrayList<>();
	    allParams.addAll(cpParams);
	    allParams.addAll(dqParams);

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement ps = cn.prepareStatement(finalSql)) {

	        // set parameters (if any)
	        for (int i = 0; i < allParams.size(); i++) {
	            ps.setObject(i + 1, allParams.get(i));
	        }

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                GstBillingBean bean = new GstBillingBean();
	                bean.setCustomername(rs.getString("customername"));
	                String billno = rs.getString("retailbillno");
	                bean.setBillno(billno); // ensure GstBillingBean has setBillno

	                // raw per-table grandtotals (0 if not present)
	                double grandQ = rs.getDouble("grandtotal_q");
	                double grandD = rs.getDouble("grandtotal_d");

	                // aggregated counts / quantities
	                int itemsCount = rs.getInt("items_count");
	                double totalQty = rs.getDouble("total_quantity");

	                // conflict detection
	                boolean conflict = false;
	                Double finalGrand = null;
	                String grandSource = "NONE";

	                boolean hasQ = grandQ != 0.0;
	                boolean hasD = grandD != 0.0;

	                if (hasQ && hasD) {
	                    if (Math.abs(grandQ - grandD) < 0.0001) {
	                        // they match
	                        finalGrand = grandQ;
	                        grandSource = "BOTH";
	                    } else {
	                        // mismatch: prefer Q (retailbillingpermanent) deterministically
	                        finalGrand = grandQ;
	                        grandSource = "Q_PREFERRED";
	                        conflict = true;
	                    }
	                } else if (hasQ) {
	                    finalGrand = grandQ;
	                    grandSource = "Q";
	                } else if (hasD) {
	                    finalGrand = grandD;
	                    grandSource = "D";
	                } else {
	                    finalGrand = 0.0;
	                    grandSource = "NONE";
	                }

	                // set fields on bean � add setters on GstBillingBean if not present:
	                // setItemsCount(int), setTotalQuantity(double), setGrandtotal(String),
	                // setGrandtotalQ(String), setGrandtotalD(String), setGrandtotalSource(String),
	                // setConflictFlag(boolean)
	                bean.setItemsCount(String.valueOf(itemsCount));
	                bean.setTotalQuantity(String.valueOf(totalQty));

	                // store computed final grandtotal as string (preserve formatting)
	                BigDecimal bdFinal = BigDecimal.valueOf(finalGrand).stripTrailingZeros();
	                String finalGrandStr = bdFinal.scale() <= 0 ? bdFinal.toPlainString() + ".0" : bdFinal.toPlainString();
	                bean.setGrandtotal(finalGrandStr);

	                // keep both raw grand totals too for audit
	                bean.setGrandtotalQ(grandQ == 0.0 ? null : String.valueOf(grandQ));
	                bean.setGrandtotalD(grandD == 0.0 ? null : String.valueOf(grandD));
	                bean.setGrandtotalSource(grandSource);
	                bean.setConflictFlag(String.valueOf(conflict));
	               
	                // optional: set recordId to billno (or leave blank)
	                bean.setRecordId(billno);

	                result.add(bean);
	            }
	        }

	    } catch (SQLException e) {
	        log.error("Error in getAllQuotationPermanentItems (aggregated): " + e.getMessage(), e);
	    }

	    return result;
	}
	

	public List<GstBillingBean> getPermanentSingleCashItemsByBill(GstBillingBean bb) {
	    List<GstBillingBean> items = new ArrayList<>();

	    // --- MAIN SELECTS ---

	    // retailbillingpermanent (Q)
	    String cpSelect = 
	        "SELECT cp.retailid AS record_id, cp.retailbillno, cp.itemid, ct.itemcode, ct.itemname, " +
	        "cp.rate, cp.quantity, cp.totalamount, cp.grandtotal, cp.status, 'Q' AS source " +
	        "FROM retailbillingpermanent cp " +
	        "LEFT JOIN item ct ON ct.itemid = cp.itemid " +
	        "WHERE cp.retailbillno = ?";

	    // dummyretailbillingpermanent (D)
	    String dqSelect = 
	        "SELECT dq.retailid AS record_id, dq.retailbillno, NULL AS itemid, NULL AS itemcode, dq.itemname, " +
	        "dq.rate, dq.quantity, dq.totalamount, dq.grandtotal, dq.status, 'D' AS source " +
	        "FROM dummyretailbillingpermanent dq " +
	        "WHERE dq.retailbillno = ?";

	    // Final UNION query
	    String finalSql =
	        "(" + cpSelect + ") " +
	        "UNION ALL " +
	        "(" + dqSelect + ") " +
	        "ORDER BY retailbillno ASC, source DESC, record_id ASC";

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement ps = cn.prepareStatement(finalSql)) {

	        // Set parameters for both subqueries (same billno twice)
	        ps.setObject(1, bb.getBillno().trim());
	        ps.setObject(2, bb.getBillno().trim());

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                GstBillingBean bean = new GstBillingBean();

	                bean.setRecordId(rs.getString("record_id"));
	                bean.setSource(rs.getString("source"));

	                bean.setBillno(rs.getString("retailbillno"));
	                bean.setItemid(rs.getString("itemid"));
	                bean.setItemcode(rs.getString("itemcode"));
	                bean.setItemname(rs.getString("itemname"));
	                bean.setRate(rs.getString("rate"));
	                bean.setQuantity(rs.getString("quantity"));
	                bean.setTotalamount(formatTotal(rs.getString("totalamount")));
	                bean.setGrandtotal(rs.getString("grandtotal"));
	                bean.setStatus(rs.getString("status"));

	                items.add(bean);
	            }
	        }

	    } catch (SQLException e) {
	        log.error("Error in getPermanentCashItemsByBill: " + e.getMessage(), e);
	    }

	    return items;
	}
	
	public List<GstBillingBean> getCustomerOrderedItemDetails(GstBillingBean bb) {
	    List<GstBillingBean> items = new ArrayList<>();

	    // --- MAIN SELECTS ---

	    // retailbillingpermanent (Q)
	    String cpSelect = 
	        "SELECT cp.retailid AS record_id, cp.itemid, ct.itemcode, ct.itemname, " +
	        "cp.rate, cp.quantity, cp.totalamount, cp.grandtotal, cp.status, 'Q' AS source " +
	        "FROM customerbilling cp " +
	        "LEFT JOIN item ct ON ct.itemid = cp.itemid " +
	        "WHERE cp.username = ?";

	    // dummyretailbillingpermanent (D)
	    String dqSelect = 
	        "SELECT dq.retailid AS record_id, NULL AS itemid, NULL AS itemcode, dq.itemname, " +
	        "dq.rate, dq.quantity, dq.totalamount, dq.grandtotal, dq.status, 'D' AS source " +
	        "FROM dummycustomerbilling dq " +
	        "WHERE dq.username = ?";

	    // Final UNION query
	    String finalSql =
	        "(" + cpSelect + ") " +
	        "UNION ALL " +
	        "(" + dqSelect + ") " +
	        "ORDER BY source DESC, record_id ASC";

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement ps = cn.prepareStatement(finalSql)) {

	        // Set parameters for both subqueries (same billno twice)
	        ps.setObject(1, bb.getBillno().trim());
	        ps.setObject(2, bb.getBillno().trim());

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                GstBillingBean bean = new GstBillingBean();

	                bean.setRecordId(rs.getString("record_id"));
	                bean.setSource(rs.getString("source"));

	                
	                bean.setItemid(rs.getString("itemid"));
	                bean.setItemcode(rs.getString("itemcode"));
	                bean.setItemname(rs.getString("itemname"));
	                bean.setRate(NullableValueCheck.getOptionalStringOnly(rs.getString("rate"), "0"));
	                bean.setQuantity(rs.getString("quantity"));
	                bean.setTotalamount(NullableValueCheck.getOptionalStringOnly(formatTotal(rs.getString("totalamount")),"0.0"));
	                bean.setGrandtotal(rs.getString("grandtotal"));
	                bean.setStatus(rs.getString("status"));

	                items.add(bean);
	            }
	        }

	    } catch (SQLException e) {
	        log.error("Error in getCustomerOrderedBill: " + e.getMessage(), e);
	    }

	    return items;
	}
	
	
	public List<GstBillingBean> getPermanentSingleQuotationItemsByBill(GstBillingBean bb) {
	    List<GstBillingBean> items = new ArrayList<>();

	    // --- MAIN SELECTS ---

	    // retailbillingpermanent (Q)
	    String cpSelect = 
	        "SELECT cp.quotbillid AS record_id, cp.quotano, cp.itemid, ct.itemcode, ct.itemname, " +
	        "cp.rate, cp.quantity, cp.totalamount, cp.grandtotal, cp.status, 'Q' AS source " +
	        "FROM quotationbillingpermanent cp " +
	        "LEFT JOIN item ct ON ct.itemid = cp.itemid " +
	        "WHERE cp.quotano = ?";

	    // dummyretailbillingpermanent (D)
	    String dqSelect = 
	        "SELECT dq.quotbillid AS record_id, dq.quotano, NULL AS itemid, NULL AS itemcode, dq.itemname, " +
	        "dq.rate, dq.quantity, dq.totalamount, dq.grandtotal, dq.status, 'D' AS source " +
	        "FROM dummyquotationbillingpermanent dq " +
	        "WHERE dq.quotano = ?";

	    // Final UNION query
	    String finalSql =
	        "(" + cpSelect + ") " +
	        "UNION ALL " +
	        "(" + dqSelect + ") " +
	        "ORDER BY quotano ASC, source DESC, record_id ASC";

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement ps = cn.prepareStatement(finalSql)) {

	        // Set parameters for both subqueries (same billno twice)
	        ps.setObject(1, bb.getBillno().trim());
	        ps.setObject(2, bb.getBillno().trim());

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                GstBillingBean bean = new GstBillingBean();

	                bean.setRecordId(rs.getString("record_id"));
	                bean.setSource(rs.getString("source"));

	                bean.setBillno(rs.getString("quotano"));
	                bean.setItemid(rs.getString("itemid"));
	                bean.setItemcode(rs.getString("itemcode"));
	                bean.setItemname(rs.getString("itemname"));
	                bean.setRate(rs.getString("rate"));
	                bean.setQuantity(rs.getString("quantity"));
	                bean.setTotalamount(formatTotal(rs.getString("totalamount")));
	                bean.setGrandtotal(rs.getString("grandtotal"));
	                bean.setStatus(rs.getString("status"));

	                items.add(bean);
	            }
	        }

	    } catch (SQLException e) {
	        log.error("Error in getPermanentCashItemsByBill: " + e.getMessage(), e);
	    }

	    return items;
	}

	
	public List<GstBillingBean> getAllDistinctBillsMerged(GstBillingBean bb) {
	    List<GstBillingBean> items = new ArrayList<>();

	    // per-table aggregated selects (note: both selects must return the same columns in the same order)
	    String cpAgg =
	        "SELECT cp.retailbillno AS retailbillno, " +
	        "       MAX(cp.grandtotal) AS grandtotal_q, " +
	        "       NULL AS grandtotal_d, " +
	        "       COUNT(*) AS items_count, " +
	        "       COALESCE(SUM(cp.quantity+0),0) AS total_quantity, " +
	        "       COALESCE(SUM(cp.totalamount),0) AS totalamount_sum, " +
	        "       MAX(cp.datevalue) AS datevalue_q, " +
	        "       NULL AS datevalue_d " +   // present (NULL) so union columns align
	        "FROM retailbillingpermanent cp ";

	    String dqAgg =
	        "SELECT dq.retailbillno AS retailbillno, " +
	        "       NULL AS grandtotal_q, " +
	        "       MAX(dq.grandtotal) AS grandtotal_d, " +
	        "       COUNT(*) AS items_count, " +
	        "       COALESCE(SUM(dq.quantity+0),0) AS total_quantity, " +
	        "       COALESCE(SUM(dq.totalamount),0) AS totalamount_sum, " +
	        "       NULL AS datevalue_q, " +    // present (NULL) so union columns align
	        "       MAX(dq.datevalue) AS datevalue_d " +
	        "FROM dummyretailbillingpermanent dq ";

	    // optional filtering by billno(s)
	    List<String> filterClauses = new ArrayList<>();
	    List<Object> params = new ArrayList<>();
	    if (bb != null && bb.getBillno() != null && !bb.getBillno().trim().isEmpty()) {
	        String raw = bb.getBillno().trim();
	        String[] tokens = raw.split("\\s*,\\s*");
	        if (tokens.length == 1) {
	            filterClauses.add("retailbillno = ?");
	            params.add(tokens[0]);
	        } else {
	            String placeholders = String.join(",", Collections.nCopies(tokens.length, "?"));
	            filterClauses.add("retailbillno IN (" + placeholders + ")");
	            for (String t : tokens) params.add(t);
	        }
	    }

	    String where = filterClauses.isEmpty() ? "" : " WHERE " + filterClauses.get(0);
	    cpAgg += where + " GROUP BY cp.retailbillno";
	    dqAgg += where + " GROUP BY dq.retailbillno";

	    String union = "(" + cpAgg + ") UNION ALL (" + dqAgg + ")";

	    String finalSql =
	        "SELECT t.retailbillno, " +
	        "       MAX(t.grandtotal_q) AS grandtotal_q, " +
	        "       MAX(t.grandtotal_d) AS grandtotal_d, " +
	        "       SUM(t.items_count) AS items_count, " +
	        "       SUM(t.total_quantity) AS total_quantity, " +
	        "       SUM(t.totalamount_sum) AS totalamount_sum, " +
	        "       MAX(t.datevalue_q) AS datevalue_q, " +
	        "       MAX(t.datevalue_d) AS datevalue_d " +
	        "FROM (" + union + ") t " +
	        "GROUP BY t.retailbillno " +
	        "ORDER BY t.retailbillno ASC";

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement ps = cn.prepareStatement(finalSql)) {

	        for (int i = 0; i < params.size(); i++) {
	            ps.setObject(i + 1, params.get(i));
	        }

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                GstBillingBean bean = new GstBillingBean();

	                String billno = rs.getString("retailbillno");
	                bean.setBillno(billno);

	                // raw grand totals
	                Double grandQ = rs.getObject("grandtotal_q") == null ? null : rs.getDouble("grandtotal_q");
	                Double grandD = rs.getObject("grandtotal_d") == null ? null : rs.getDouble("grandtotal_d");

	                // date values from each side (may be null)
	                java.sql.Date dateQ = rs.getDate("datevalue_q");
	                java.sql.Date dateD = rs.getDate("datevalue_d");

	                // choose final datevalue: prefer Q, else D (changeable)
	                String finalDate = null;
	                if (dateQ != null) finalDate = dateQ.toString();
	                else if (dateD != null) finalDate = dateD.toString();

	                // choose final grandtotal: prefer Q if present, else D
	                Double finalGrand;
	                String grandSource;
	                boolean conflict = false;

	                boolean hasQ = grandQ != null;
	                boolean hasD = grandD != null;

	                if (hasQ && hasD) {
	                    if (Math.abs(grandQ - grandD) < 0.0001) {
	                        finalGrand = grandQ;
	                        grandSource = "BOTH";
	                    } else {
	                        finalGrand = grandQ; // prefer Q
	                        grandSource = "Q_PREFERRED";
	                        conflict = true;
	                    }
	                } else if (hasQ) {
	                    finalGrand = grandQ;
	                    grandSource = "Q";
	                } else if (hasD) {
	                    finalGrand = grandD;
	                    grandSource = "D";
	                } else {
	                    finalGrand = 0.0;
	                    grandSource = "NONE";
	                }

	                // set bean values
	                String finalGrandStr = BigDecimal.valueOf(finalGrand)
	                        .stripTrailingZeros()
	                        .toPlainString();
	                if (!finalGrandStr.contains(".")) finalGrandStr = finalGrandStr + ".0";

	                bean.setGrandtotal(finalGrandStr);
	                bean.setGrandtotalQ(grandQ == null ? null : String.valueOf(grandQ));
	                bean.setGrandtotalD(grandD == null ? null : String.valueOf(grandD));
	                bean.setGrandtotalSource(grandSource);
	                bean.setConflictFlag(String.valueOf(conflict));

	                bean.setItemsCount(rs.getString("items_count"));
	                bean.setTotalQuantity(rs.getString("total_quantity"));
	                bean.setTotalamount(formatTotal(String.valueOf(rs.getDouble("totalamount_sum"))));

	                bean.setDatevalue(finalDate); // ensure setter exists

	                items.add(bean);
	            }
	        }

	    } catch (SQLException e) {
	        log.error("Error in getAllDistinctBillsMergedWithDate: " + e.getMessage(), e);
	    }

	    return items;
	}


	public List<GstBillingBean> getSameDayAllPermanentRetailGSTBillItems(GstBillingBean bb) {
	    List<GstBillingBean> items = new ArrayList<>();

	    String cpAggBase =
	        "SELECT cp.retailbillno AS retailbillno, " +
	        "       MAX(cp.grandtotal) AS grandtotal_q, " +
	        "       NULL AS grandtotal_d, " +
	        "       COUNT(*) AS items_count, " +
	        "       COALESCE(SUM(cp.quantity+0),0) AS total_quantity, " +
	        "       COALESCE(SUM(cp.totalamount),0) AS totalamount_sum, " +
	        "       MAX(cp.datevalue) AS datevalue_q, " +
	        "       NULL AS datevalue_d " +
	        "FROM retailbillingpermanent cp ";

	    String dqAggBase =
	        "SELECT dq.retailbillno AS retailbillno, " +
	        "       NULL AS grandtotal_q, " +
	        "       MAX(dq.grandtotal) AS grandtotal_d, " +
	        "       COUNT(*) AS items_count, " +
	        "       COALESCE(SUM(dq.quantity+0),0) AS total_quantity, " +
	        "       COALESCE(SUM(dq.totalamount),0) AS totalamount_sum, " +
	        "       NULL AS datevalue_q, " +
	        "       MAX(dq.datevalue) AS datevalue_d " +
	        "FROM dummyretailbillingpermanent dq ";

	    // collect billno filter (if any)
	    List<String> filterClauses = new ArrayList<>();
	    List<Object> params = new ArrayList<>();
	    if (bb != null && bb.getBillno() != null && !bb.getBillno().trim().isEmpty()) {
	        String raw = bb.getBillno().trim();
	        String[] tokens = raw.split("\\s*,\\s*");
	        if (tokens.length == 1) {
	            filterClauses.add("retailbillno = ?");
	            params.add(tokens[0]);
	        } else {
	            String placeholders = String.join(",", Collections.nCopies(tokens.length, "?"));
	            filterClauses.add("retailbillno IN (" + placeholders + ")");
	            for (String t : tokens) params.add(t);
	        }
	    }

	    // today's date as java.sql.Date (for binding) and as String for bean display
	    java.sql.Date todaySqlDate = java.sql.Date.valueOf(java.time.LocalDate.now());
	    final String todayDateStr = java.time.LocalDate.now().toString();

	    // Build WHERE for cp and dq � include (datevalue IS NULL OR datevalue = ?)
	    String billFilter = filterClauses.isEmpty() ? "" : filterClauses.get(0);

	    String cpWhere = " WHERE " + (billFilter.isEmpty() ? "" : (billFilter + " AND "))
	            + "(cp.datevalue IS NULL OR cp.datevalue = ?)";
	    String dqWhere = " WHERE " + (billFilter.isEmpty() ? "" : (billFilter + " AND "))
	            + "(dq.datevalue IS NULL OR dq.datevalue = ?)";

	    // Append GROUP BY
	    String cpAgg = cpAggBase + cpWhere + " GROUP BY cp.retailbillno";
	    String dqAgg = dqAggBase + dqWhere + " GROUP BY dq.retailbillno";

	    // final union/aggregate
	    String union = "(" + cpAgg + ") UNION ALL (" + dqAgg + ")";
	    String finalSql =
	        "SELECT t.retailbillno, " +
	        "       MAX(t.grandtotal_q) AS grandtotal_q, " +
	        "       MAX(t.grandtotal_d) AS grandtotal_d, " +
	        "       SUM(t.items_count) AS items_count, " +
	        "       SUM(t.total_quantity) AS total_quantity, " +
	        "       SUM(t.totalamount_sum) AS totalamount_sum, " +
	        "       MAX(t.datevalue_q) AS datevalue_q, " +
	        "       MAX(t.datevalue_d) AS datevalue_d " +
	        "FROM (" + union + ") t " +
	        "GROUP BY t.retailbillno " +
	        "ORDER BY t.retailbillno ASC";

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement ps = cn.prepareStatement(finalSql)) {

	        // Parameter binding order:
	        // 1..n   -> bill placeholders for cp (if any)
	        // n+1    -> cp date param (today)
	        // n+2..  -> bill placeholders for dq (if any) (same values repeated)
	        // last   -> dq date param (today)
	        int paramIndex = 1;

	        // bind bill placeholders for cp (if any)
	        for (Object p : params) {
	            ps.setObject(paramIndex++, p);
	        }
	        // bind cp date (today)
	        ps.setDate(paramIndex++, todaySqlDate);

	        // bind bill placeholders again for dq (if any)
	        for (Object p : params) {
	            ps.setObject(paramIndex++, p);
	        }
	        // bind dq date (today)
	        ps.setDate(paramIndex++, todaySqlDate);

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                GstBillingBean bean = new GstBillingBean();

	                String billno = rs.getString("retailbillno");
	                bean.setBillno(billno);

	                Double grandQ = rs.getObject("grandtotal_q") == null ? null : rs.getDouble("grandtotal_q");
	                Double grandD = rs.getObject("grandtotal_d") == null ? null : rs.getDouble("grandtotal_d");

	                Double finalGrand;
	                String grandSource;
	                boolean conflict = false;

	                boolean hasQ = grandQ != null;
	                boolean hasD = grandD != null;

	                if (hasQ && hasD) {
	                    if (Math.abs(grandQ - grandD) < 0.0001) {
	                        finalGrand = grandQ;
	                        grandSource = "BOTH";
	                    } else {
	                        finalGrand = grandQ; // prefer Q
	                        grandSource = "Q_PREFERRED";
	                        conflict = true;
	                    }
	                } else if (hasQ) {
	                    finalGrand = grandQ;
	                    grandSource = "Q";
	                } else if (hasD) {
	                    finalGrand = grandD;
	                    grandSource = "D";
	                } else {
	                    finalGrand = 0.0;
	                    grandSource = "NONE";
	                }

	                String finalGrandStr = BigDecimal.valueOf(finalGrand)
	                        .stripTrailingZeros()
	                        .toPlainString();
	                if (!finalGrandStr.contains(".")) finalGrandStr = finalGrandStr + ".0";

	                bean.setGrandtotal(finalGrandStr);
	                bean.setGrandtotalQ(grandQ == null ? null : String.valueOf(grandQ));
	                bean.setGrandtotalD(grandD == null ? null : String.valueOf(grandD));
	                bean.setGrandtotalSource(grandSource);
	                bean.setConflictFlag(String.valueOf(conflict));

	                bean.setItemsCount(rs.getString("items_count"));
	                bean.setTotalQuantity(rs.getString("total_quantity"));
	                bean.setTotalamount(formatTotal(String.valueOf(rs.getDouble("totalamount_sum"))));

	                // set datevalue to today (matches SQL filter which allows NULL or today's date)
	                bean.setDatevalue(todayDateStr);

	                items.add(bean);
	            }
	        }

	    } catch (SQLException e) {
	        log.error("Error in getSameDayAllPermanentRetailGSTBillItems: " + e.getMessage(), e);
	    }

	    return items;
	}




	
	// same formatter as earlier
	private String formatTotal(String amt) {
	    if (amt == null || amt.trim().isEmpty()) return "0.0";
	    try {
	        BigDecimal bd = new BigDecimal(amt.trim()).stripTrailingZeros();
	        String o = bd.toPlainString();
	        return o.contains(".") ? o : o + ".0";
	    } catch (Exception e) {
	        return amt + (amt.contains(".") ? "" : ".0");
	    }
	}

	
	
	public GstBillingBean createDummyItemRetail(GstBillingBean bb) throws DaoException
	{
	Connection c = null;
    PreparedStatement ps = null;
    //GstBillingBean createdBean = new GstBillingBean(); // Name it createdBean for clarity
String status="PENDING";
    try {
        c = new DbCon().getconnection(); // Get connection
   
        String sql = "insert into dummyretailbilling(itemname,quantity,totalamount,status,rate) values(?,?,?,?,?)";
        ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); // This is key for retrieving auto-generated IDs
        ps.setString(1, bb.getItemname());
      
        ps.setString(2, bb.getQuantity());
        ps.setString(3, bb.getTotalamount());
       
        ps.setString(4, status);
     
        ps.setString(5, bb.getRate());
        int affectedRows = ps.executeUpdate();

        if (affectedRows == 0) {
            //throw new SQLException("Creating baseclass failed, no rows affected.");
            log.error("Creating Item Name failed, no rows affected ");
            return null;
        }
        // Retrieve the auto-generated 'claid'
        try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
            if (generatedKeys.next()) {
                bb.setBillid(String.valueOf(generatedKeys.getInt(1))); // Assuming claid is an int and the first generated key
            } else {
                //throw new SQLException("Creating baseclass failed, no ID obtained.");
            	log.error("Creating Item Name failed, no ID obtained.");
            }
        }
        return bb;
    } catch (SQLException e) {
    	log.error("SQL Exception is "+e);
    	throw new DaoException("Error inserting Item for GST Bill: " + bb.getItemname(), e);
          	
    } finally {
        
        try {
            if (ps != null) {
                ps.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing PreparedStatement: " + e.getMessage());
        }
        if (c != null) {
		    
		    new DbCon().closeConnection(c);
		  }
    }
    
}
	
	public GstBillingBean createDummyPermanentRetailItem(GstBillingBean bb) throws DaoException {
	    Connection c = null;
	    PreparedStatement psInsert = null;
	    PreparedStatement psSum = null;
	    PreparedStatement psUpdate = null;
	    ResultSet generatedKeys = null;
	    PreparedStatement psExtraAmtSum = null;
	    final String insertSql = "INSERT INTO dummyretailbillingpermanent(itemname, quantity, totalamount, status, rate, retailbillno) VALUES (?, ?, ?, ?, ?, ?)";
	    final String sumQSql   = "SELECT COALESCE(SUM(totalamount),0) FROM retailbillingpermanent WHERE retailbillno = ?";
	    final String sumDSql   = "SELECT COALESCE(SUM(totalamount),0) FROM dummyretailbillingpermanent WHERE retailbillno = ?";
	    final String sumEAmountSql="SELECT COALESCE(SUM(extraamount),0) FROM extrabillamount WHERE retailbillno = ?";
	    
	    final String updateQ   = "UPDATE retailbillingpermanent SET grandtotal = ? WHERE retailbillno = ?";
	    final String updateD   = "UPDATE dummyretailbillingpermanent SET grandtotal = ? WHERE retailbillno = ?";

	    try {
	        c = new DbCon().getconnection();
	        if (c == null) throw new DaoException("DB connection is null");

	        c.setAutoCommit(false); // start transaction

	        // 1) Insert new dummy row
	        psInsert = c.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS);
	        psInsert.setString(1, bb.getItemname());
	        psInsert.setString(2, bb.getQuantity());
	        psInsert.setString(3, bb.getTotalamount());
	        psInsert.setString(4, "READY"); // status
	        psInsert.setString(5, bb.getRate());
	        psInsert.setString(6, bb.getBillno());

	        int affectedRows = psInsert.executeUpdate();
	        if (affectedRows == 0) {
	            c.rollback();
	            log.error("Creating dummyretailbillingpermanent item failed, no rows affected.");
	            return null;
	        }

	        // retrieve generated id
	        generatedKeys = psInsert.getGeneratedKeys();
	        if (generatedKeys != null && generatedKeys.next()) {
	            bb.setBillid(String.valueOf(generatedKeys.getInt(1)));
	        } else {
	            log.warn("No generated key obtained for dummyretailbillingpermanent insert.");
	        }

	        // 2) Compute sums across both tables for this retailbillno
	        BigDecimal sumQ = BigDecimal.ZERO;
	        BigDecimal sumD = BigDecimal.ZERO;

	        // sum from retailbillingpermanent
	        psSum = c.prepareStatement(sumQSql);
	        psSum.setString(1, bb.getBillno());
	        try (ResultSet rs = psSum.executeQuery()) {
	            if (rs.next()) {
	                sumQ = rs.getBigDecimal(1);
	                if (sumQ == null) sumQ = BigDecimal.ZERO;
	            }
	        }
	        psSum.close();
	        psSum = null;

	        // sum from dummyretailbilling
	        psSum = c.prepareStatement(sumDSql);
	        psSum.setString(1, bb.getBillno());
	        try (ResultSet rs = psSum.executeQuery()) {
	            if (rs.next()) {
	                sumD = rs.getBigDecimal(1);
	                if (sumD == null) sumD = BigDecimal.ZERO;
	            }
	        }
	        psSum.close();
	        psSum = null;

	        BigDecimal combined = sumQ.add(sumD);

	        // 3) Round UP to next whole number (1222.01 -> 1223)
	        BigDecimal rounded = combined.setScale(0, RoundingMode.CEILING);
	        
	        
	     // 4) Compute sums across Extra Amount table for this retailbillno
	        BigDecimal sumExAmt = BigDecimal.ZERO;
	       
	        // sum from extra amount
	        psExtraAmtSum = c.prepareStatement(sumEAmountSql);
	        psExtraAmtSum.setString(1, bb.getBillno());
	        try (ResultSet rs = psExtraAmtSum.executeQuery()) {
	            if (rs.next()) {
	            	sumExAmt = rs.getBigDecimal(1);
	                if (sumExAmt == null) sumExAmt = BigDecimal.ZERO;
	            }
	        }
	        psExtraAmtSum.close();
	        psExtraAmtSum = null;

	        

	        BigDecimal newExtraSumAmt= sumExAmt.add(rounded).setScale(2, RoundingMode.CEILING);
	        

	        // 5) Update grandtotal in both tables (will affect 0 rows if bill not present)
	        psUpdate = c.prepareStatement(updateQ);
	        psUpdate.setBigDecimal(1, newExtraSumAmt);
	        psUpdate.setString(2, bb.getBillno());
	        psUpdate.executeUpdate();
	        psUpdate.close();
	        psUpdate = null;

	        psUpdate = c.prepareStatement(updateD);
	        psUpdate.setBigDecimal(1, newExtraSumAmt);
	        psUpdate.setString(2, bb.getBillno());
	        psUpdate.executeUpdate();
	        psUpdate.close();
	        psUpdate = null;

	        // 6) Commit
	        c.commit();

	        // set grandtotal on bean (string form)
	        String grandStr = newExtraSumAmt.stripTrailingZeros().toPlainString();
	        if (!grandStr.contains(".")) grandStr = grandStr + ".0";
	        bb.setGrandtotal(grandStr);

	        return bb;

	    } catch (SQLException e) {
	        try { if (c != null) c.rollback(); } catch (SQLException ignore) {}
	        log.error("SQL Exception in createDummyPermanentRetailItem: " + e.getMessage(), e);
	        throw new DaoException("Error inserting dummy item for GST Bill: " + bb.getItemname(), e);
	    } finally {
	        try { if (generatedKeys != null) generatedKeys.close(); } catch (SQLException ignore) {}
	        try { if (psInsert != null) psInsert.close(); } catch (SQLException ignore) {}
	        try { if (psSum != null) psSum.close(); } catch (SQLException ignore) {}
	        try { if ( psExtraAmtSum != null) psSum.close(); } catch (SQLException ignore) {}
	        try { if (psUpdate != null) psUpdate.close(); } catch (SQLException ignore) {}
	        if (c != null) {
	            try { c.setAutoCommit(true); } catch (SQLException ignore) {}
	            new DbCon().closeConnection(c);
	        }
	    }
	}
	
	public GstBillingBean createDummyCustomerAddedRetailItem(GstBillingBean bb) throws DaoException {
	    Connection c = null;
	    PreparedStatement psInsert = null;
	    PreparedStatement psSum = null;
	    PreparedStatement psUpdate = null;
	    ResultSet generatedKeys = null;

	    final String insertSql = "INSERT INTO dummycustomerbilling(itemname, quantity, totalamount, status, rate, username) VALUES (?, ?, ?, ?, ?, ?)";
	    //final String sumQSql   = "SELECT COALESCE(SUM(totalamount),0) FROM retailbillingpermanent WHERE retailbillno = ?";
	    //final String sumDSql   = "SELECT COALESCE(SUM(totalamount),0) FROM dummyretailbillingpermanent WHERE retailbillno = ?";
	    //final String updateQ   = "UPDATE retailbillingpermanent SET grandtotal = ? WHERE retailbillno = ?";
	   // final String updateD   = "UPDATE dummyretailbillingpermanent SET grandtotal = ? WHERE retailbillno = ?";

	    try {
	        c = new DbCon().getconnection();
	        if (c == null) throw new DaoException("DB connection is null");

	        c.setAutoCommit(false); // start transaction

	        // 1) Insert new dummy row
	        psInsert = c.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS);
	        psInsert.setString(1, bb.getItemname());
	        psInsert.setString(2, bb.getQuantity());
	        psInsert.setString(3, bb.getTotalamount());
	        psInsert.setString(4, "PENDING"); // status
	        psInsert.setString(5, bb.getRate());
	        psInsert.setString(6, bb.getBillno());

	        int affectedRows = psInsert.executeUpdate();
	        if (affectedRows == 0) {
	            c.rollback();
	            log.error("Creating dummyretailbillingpermanent item failed, no rows affected.");
	            return null;
	        }

	        // retrieve generated id
	        generatedKeys = psInsert.getGeneratedKeys();
	        if (generatedKeys != null && generatedKeys.next()) {
	            bb.setBillid(String.valueOf(generatedKeys.getInt(1)));
	        } else {
	            log.warn("No generated key obtained for dummyretailbillingpermanent insert.");
	        }

			/*
			 * // 2) Compute sums across both tables for this retailbillno BigDecimal sumQ =
			 * BigDecimal.ZERO; BigDecimal sumD = BigDecimal.ZERO;
			 * 
			 * // sum from retailbillingpermanent psSum = c.prepareStatement(sumQSql);
			 * psSum.setString(1, bb.getBillno()); try (ResultSet rs = psSum.executeQuery())
			 * { if (rs.next()) { sumQ = rs.getBigDecimal(1); if (sumQ == null) sumQ =
			 * BigDecimal.ZERO; } } psSum.close(); psSum = null;
			 * 
			 * // sum from dummyretailbilling psSum = c.prepareStatement(sumDSql);
			 * psSum.setString(1, bb.getBillno()); try (ResultSet rs = psSum.executeQuery())
			 * { if (rs.next()) { sumD = rs.getBigDecimal(1); if (sumD == null) sumD =
			 * BigDecimal.ZERO; } } psSum.close(); psSum = null;
			 * 
			 * BigDecimal combined = sumQ.add(sumD);
			 * 
			 * // 3) Round UP to next whole number (1222.01 -> 1223) BigDecimal rounded =
			 * combined.setScale(0, RoundingMode.CEILING);
			 * 
			 * // 4) Update grandtotal in both tables (will affect 0 rows if bill not
			 * present) psUpdate = c.prepareStatement(updateQ); psUpdate.setBigDecimal(1,
			 * rounded); psUpdate.setString(2, bb.getBillno()); psUpdate.executeUpdate();
			 * psUpdate.close(); psUpdate = null;
			 * 
			 * psUpdate = c.prepareStatement(updateD); psUpdate.setBigDecimal(1, rounded);
			 * psUpdate.setString(2, bb.getBillno()); psUpdate.executeUpdate();
			 * psUpdate.close(); psUpdate = null;
			 */

	        // 5) Commit
	        c.commit();

	        // set grandtotal on bean (string form)
			/*
			 * String grandStr = rounded.stripTrailingZeros().toPlainString(); if
			 * (!grandStr.contains(".")) grandStr = grandStr + ".0";
			 * bb.setGrandtotal(grandStr);
			 */

	        return bb;

	    } catch (SQLException e) {
	        try { if (c != null) c.rollback(); } catch (SQLException ignore) {}
	        log.error("SQL Exception in createDummyPermanentRetailItem: " + e.getMessage(), e);
	        throw new DaoException("Error inserting dummy item for GST Bill: " + bb.getItemname(), e);
	    } finally {
	        try { if (generatedKeys != null) generatedKeys.close(); } catch (SQLException ignore) {}
	        try { if (psInsert != null) psInsert.close(); } catch (SQLException ignore) {}
	        try { if (psSum != null) psSum.close(); } catch (SQLException ignore) {}
	        try { if (psUpdate != null) psUpdate.close(); } catch (SQLException ignore) {}
	        if (c != null) {
	            try { c.setAutoCommit(true); } catch (SQLException ignore) {}
	            new DbCon().closeConnection(c);
	        }
	    }
	}

	public GstBillingBean createDummyPermanentQuotationItem(GstBillingBean bb) throws DaoException {
	    Connection c = null;
	    PreparedStatement psInsert = null;
	    PreparedStatement psSum = null;
	    PreparedStatement psUpdate = null;
	    ResultSet generatedKeys = null;

	    final String insertSql = "INSERT INTO dummyquotationbillingpermanent(itemname, quantity, totalamount, status, rate, quotano,customername,customeraddress) VALUES (?, ?, ?, ?, ?, ?,?,?)";
	    final String sumQSql   = "SELECT COALESCE(SUM(totalamount),0) FROM quotationbillingpermanent WHERE quotano = ?";
	    final String sumDSql   = "SELECT COALESCE(SUM(totalamount),0) FROM dummyquotationbillingpermanent WHERE quotano = ?";
	    final String updateQ   = "UPDATE quotationbillingpermanent SET grandtotal = ? WHERE quotano = ?";
	    final String updateD   = "UPDATE dummyquotationbillingpermanent SET grandtotal = ? WHERE quotano = ?";

	    try {
	        c = new DbCon().getconnection();
	        if (c == null) throw new DaoException("DB connection is null");

	        c.setAutoCommit(false); // start transaction

	        // 1) Insert new dummy row
	        psInsert = c.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS);
	        psInsert.setString(1, bb.getItemname());
	        psInsert.setString(2, bb.getQuantity());
	        psInsert.setString(3, bb.getTotalamount());
	        psInsert.setString(4, "READY"); // status
	        psInsert.setString(5, bb.getRate());
	        psInsert.setString(6, bb.getBillno());
	        psInsert.setString(7, bb.getCustomername());
	        psInsert.setString(8, bb.getCustomeraddress());

	        int affectedRows = psInsert.executeUpdate();
	        if (affectedRows == 0) {
	            c.rollback();
	            log.error("Creating dummyretailbillingpermanent item failed, no rows affected.");
	            return null;
	        }

	        // retrieve generated id
	        generatedKeys = psInsert.getGeneratedKeys();
	        if (generatedKeys != null && generatedKeys.next()) {
	            bb.setBillid(String.valueOf(generatedKeys.getInt(1)));
	        } else {
	            log.warn("No generated key obtained for dummyretailbillingpermanent insert.");
	        }

	        // 2) Compute sums across both tables for this retailbillno
	        BigDecimal sumQ = BigDecimal.ZERO;
	        BigDecimal sumD = BigDecimal.ZERO;

	        // sum from retailbillingpermanent
	        psSum = c.prepareStatement(sumQSql);
	        psSum.setString(1, bb.getBillno());
	        try (ResultSet rs = psSum.executeQuery()) {
	            if (rs.next()) {
	                sumQ = rs.getBigDecimal(1);
	                if (sumQ == null) sumQ = BigDecimal.ZERO;
	            }
	        }
	        psSum.close();
	        psSum = null;

	        // sum from dummyretailbilling
	        psSum = c.prepareStatement(sumDSql);
	        psSum.setString(1, bb.getBillno());
	        try (ResultSet rs = psSum.executeQuery()) {
	            if (rs.next()) {
	                sumD = rs.getBigDecimal(1);
	                if (sumD == null) sumD = BigDecimal.ZERO;
	            }
	        }
	        psSum.close();
	        psSum = null;

	        BigDecimal combined = sumQ.add(sumD);

	        // 3) Round UP to next whole number (1222.01 -> 1223)
	        BigDecimal rounded = combined.setScale(0, RoundingMode.CEILING);

	        // 4) Update grandtotal in both tables (will affect 0 rows if bill not present)
	        psUpdate = c.prepareStatement(updateQ);
	        psUpdate.setBigDecimal(1, rounded);
	        psUpdate.setString(2, bb.getBillno());
	        psUpdate.executeUpdate();
	        psUpdate.close();
	        psUpdate = null;

	        psUpdate = c.prepareStatement(updateD);
	        psUpdate.setBigDecimal(1, rounded);
	        psUpdate.setString(2, bb.getBillno());
	        psUpdate.executeUpdate();
	        psUpdate.close();
	        psUpdate = null;

	        // 5) Commit
	        c.commit();

	        // set grandtotal on bean (string form)
	        String grandStr = rounded.stripTrailingZeros().toPlainString();
	        if (!grandStr.contains(".")) grandStr = grandStr + ".0";
	        bb.setGrandtotal(grandStr);

	        return bb;

	    } catch (SQLException e) {
	        try { if (c != null) c.rollback(); } catch (SQLException ignore) {}
	        log.error("SQL Exception in createDummyPermanentRetailItem: " + e.getMessage(), e);
	        throw new DaoException("Error inserting dummy item for GST Bill: " + bb.getItemname(), e);
	    } finally {
	        try { if (generatedKeys != null) generatedKeys.close(); } catch (SQLException ignore) {}
	        try { if (psInsert != null) psInsert.close(); } catch (SQLException ignore) {}
	        try { if (psSum != null) psSum.close(); } catch (SQLException ignore) {}
	        try { if (psUpdate != null) psUpdate.close(); } catch (SQLException ignore) {}
	        if (c != null) {
	            try { c.setAutoCommit(true); } catch (SQLException ignore) {}
	            new DbCon().closeConnection(c);
	        }
	    }
	}
	
	public GstBillingBean getNextRetailBillId() {
	    GstBillingBean resultBean = new GstBillingBean();

	    String query = "select coalesce(max(retailbillno), 0) as maxid from retailbillingpermanent";

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement ps = cn.prepareStatement(query);
	         ResultSet rs = ps.executeQuery()) {

	        int nextId = 1;
	        if (rs.next()) {
	            nextId = rs.getInt("maxid") + 1;
	        }

	        resultBean.setQuotano(String.valueOf(nextId));  // simple and direct

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return resultBean;
	}

	public boolean updateRetailBillDate(GstBillingBean cb) throws DaoException {
	    if (cb == null || cb.getBillno() == null || cb.getBillno().trim().isEmpty()) {
	        throw new DaoException("billno must be provided");
	    }
	    String billno = cb.getBillno().trim();
	    String newDate = cb.getDatevalue(); // ensure format is 'yyyy-MM-dd' if using string

	    final String existsQ = "SELECT COUNT(1) FROM retailbillingpermanent WHERE retailbillno = ?";
	    final String existsD = "SELECT COUNT(1) FROM dummyretailbillingpermanent WHERE retailbillno = ?";
	    final String updateQ = "UPDATE retailbillingpermanent SET datevalue = ? WHERE retailbillno = ?";
	    final String updateD = "UPDATE dummyretailbillingpermanent SET datevalue = ? WHERE retailbillno = ?";

	    try (Connection c = new DbCon().getconnection()) {
	        if (c == null) throw new DaoException("DB connection is null");
	        c.setAutoCommit(false);

	        boolean didUpdate = false;

	        // Check existence in Q
	        boolean hasQ = false;
	        try (PreparedStatement ps = c.prepareStatement(existsQ)) {
	            ps.setString(1, billno);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) hasQ = rs.getInt(1) > 0;
	            }
	        }

	        // Check existence in D
	        boolean hasD = false;
	        try (PreparedStatement ps = c.prepareStatement(existsD)) {
	            ps.setString(1, billno);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) hasD = rs.getInt(1) > 0;
	            }
	        }

	        // Update Q if present
	        if (hasQ) {
	            try (PreparedStatement ps = c.prepareStatement(updateQ)) {
	                ps.setString(1, newDate);
	                ps.setString(2, billno);
	                int rows = ps.executeUpdate();
	                if (rows > 0) didUpdate = true;
	            }
	        }

	        // Update D if present
	        if (hasD) {
	            try (PreparedStatement ps = c.prepareStatement(updateD)) {
	                ps.setString(1, newDate);
	                ps.setString(2, billno);
	                int rows = ps.executeUpdate();
	                if (rows > 0) didUpdate = true;
	            }
	        }

	        if (didUpdate) {
	            c.commit();
	            return true;
	        } else {
	            // nothing to update in either table
	            c.rollback();
	            return false;
	        }

	    } catch (SQLException e) {
	        throw new DaoException("Error updating bill date for billno=" + billno, e);
	    }
	}
	
	public boolean updateQuotationBillDate(GstBillingBean cb) throws DaoException {
	    if (cb == null || cb.getBillno() == null || cb.getBillno().trim().isEmpty()) {
	        throw new DaoException("billno must be provided");
	    }
	    String billno = cb.getBillno().trim();
	    String newDate = cb.getDatevalue(); // ensure format is 'yyyy-MM-dd' if using string

	    final String existsQ = "SELECT COUNT(1) FROM quotationbillingpermanent WHERE quotano = ?";
	    final String existsD = "SELECT COUNT(1) FROM dummyquotationbillingpermanent WHERE quotano = ?";
	    final String updateQ = "UPDATE quotationbillingpermanent SET datevalue = ? WHERE quotano = ?";
	    final String updateD = "UPDATE dummyquotationbillingpermanent SET datevalue = ? WHERE quotano = ?";

	    try (Connection c = new DbCon().getconnection()) {
	        if (c == null) throw new DaoException("DB connection is null");
	        c.setAutoCommit(false);

	        boolean didUpdate = false;

	        // Check existence in Q
	        boolean hasQ = false;
	        try (PreparedStatement ps = c.prepareStatement(existsQ)) {
	            ps.setString(1, billno);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) hasQ = rs.getInt(1) > 0;
	            }
	        }

	        // Check existence in D
	        boolean hasD = false;
	        try (PreparedStatement ps = c.prepareStatement(existsD)) {
	            ps.setString(1, billno);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) hasD = rs.getInt(1) > 0;
	            }
	        }

	        // Update Q if present
	        if (hasQ) {
	            try (PreparedStatement ps = c.prepareStatement(updateQ)) {
	                ps.setString(1, newDate);
	                ps.setString(2, billno);
	                int rows = ps.executeUpdate();
	                if (rows > 0) didUpdate = true;
	            }
	        }

	        // Update D if present
	        if (hasD) {
	            try (PreparedStatement ps = c.prepareStatement(updateD)) {
	                ps.setString(1, newDate);
	                ps.setString(2, billno);
	                int rows = ps.executeUpdate();
	                if (rows > 0) didUpdate = true;
	            }
	        }

	        if (didUpdate) {
	            c.commit();
	            return true;
	        } else {
	            // nothing to update in either table
	            c.rollback();
	            return false;
	        }

	    } catch (SQLException e) {
	        throw new DaoException("Error updating bill date for billno=" + billno, e);
	    }
	}


	public List<GstBillingBean> getRetailBillItemsDetails(GstBillingBean bb) {
		
	    List<GstBillingBean> baseClasses = new ArrayList<>();

	    // SELECT for quotationbillingpermanent (Q) - uses quotbillid as record_id
	    String cpSelect =
	        "SELECT cp.retailid AS record_id, cp.itemid, ct.itemcode, cp.rate, cp.quantity, ct.itemname, " +
	        "cp.totalamount,cp.datevalue,cp.retailbillno, cp.grandtotal, cp.status, 'Q' AS source " +
	        "FROM retailbillingpermanent cp LEFT JOIN item ct ON ct.itemid = cp.itemid";

	    // SELECT for dummyquotationbillingpermanent (D) - uses quotbillid as record_id
	    String dqSelect =
	        "SELECT dq.retailid AS record_id, NULL AS itemid, NULL AS itemcode, dq.rate, dq.quantity, dq.itemname, " +
	        " dq.totalamount,dq.datevalue,dq.retailbillno, dq.grandtotal,  dq.status,  'D' AS source " +
	        "FROM dummyretailbillingpermanent dq";

	    List<String> cpConditions = new ArrayList<>();
	    List<Object> cpParams = new ArrayList<>();

	    List<String> dqConditions = new ArrayList<>();
	    List<Object> dqParams = new ArrayList<>();

	    if (bb != null) {
	        // filter by itemid applies only to permanent (cp)
	        if (bb.getItemid() != null && !bb.getItemid().trim().isEmpty()) {
	            cpConditions.add("cp.itemid = ?");
	            cpParams.add(bb.getItemid().trim());
	        }

	        // filter by itemname applies to both
	        if (bb.getItemname() != null && !bb.getItemname().trim().isEmpty()) {
	            cpConditions.add("ct.itemname LIKE ?");
	            cpParams.add("%" + bb.getItemname().trim() + "%");

	            dqConditions.add("dq.itemname LIKE ?");
	            dqParams.add("%" + bb.getItemname().trim() + "%");
	        }

	     

	        // filter by quotano (billno) for both
	        if (bb.getBillno() != null && !bb.getBillno().trim().isEmpty()) {
	            cpConditions.add("cp.retailbillno = ?");
	            cpParams.add(bb.getBillno().trim());

	            dqConditions.add("dq.retailbillno = ?");
	            dqParams.add(bb.getBillno().trim());
	        }
	    }

	    StringBuilder sqlBuilder = new StringBuilder();
	    sqlBuilder.append("(").append(cpSelect);
	    if (!cpConditions.isEmpty()) {
	        sqlBuilder.append(" WHERE ").append(String.join(" AND ", cpConditions));
	    }
	    sqlBuilder.append(")");

	    sqlBuilder.append(" UNION ALL ");

	    sqlBuilder.append("(").append(dqSelect);
	    if (!dqConditions.isEmpty()) {
	        sqlBuilder.append(" WHERE ").append(String.join(" AND ", dqConditions));
	    }
	    sqlBuilder.append(")");

	    // Keep ordering same-style: record_id desc, and 'Q' rows before 'D' when same id
	    sqlBuilder.append(" ORDER BY record_id DESC, source DESC");

	    // Combine params in same order: cp params then dq params
	    List<Object> allParams = new ArrayList<>();
	    allParams.addAll(cpParams);
	    allParams.addAll(dqParams);

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement ps = cn.prepareStatement(sqlBuilder.toString())) {

	        // set parameters
	        for (int i = 0; i < allParams.size(); i++) {
	            ps.setObject(i + 1, allParams.get(i));
	        }

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                GstBillingBean current = new GstBillingBean();

	                current.setRecordId(rs.getString("record_id"));
	                current.setSource(rs.getString("source"));

	                // itemid only for Q rows; will be null for D rows
	                current.setItemid(rs.getString("itemid"));
	                current.setItemcode(rs.getString("itemcode"));
	                current.setRate(rs.getString("rate"));
	                current.setQuantity(rs.getString("quantity"));
	                current.setItemname(rs.getString("itemname"));
	                
	                current.setDatevalue(rs.getString("datevalue"));
	                current.setBillno(rs.getString("retailbillno"));
	                // grandtotal formatting (preserve .0 if integer)
	                try {
	                    java.math.BigDecimal grandBd = rs.getBigDecimal("grandtotal");
	                    if (grandBd == null) {
	                        current.setGrandtotal("0.0");
	                    } else {
	                        String g = grandBd.stripTrailingZeros().toPlainString();
	                        if (!g.contains(".")) g = g + ".0";
	                        current.setGrandtotal(g);
	                    }
	                } catch (Exception ex) {
	                    String g = rs.getString("grandtotal");
	                    if (g == null || g.trim().isEmpty()) {
	                        current.setGrandtotal("0.0");
	                    } else {
	                        try {
	                            java.math.BigDecimal bd = new java.math.BigDecimal(g.trim());
	                            String t = bd.stripTrailingZeros().toPlainString();
	                            if (!t.contains(".")) t = t + ".0";
	                            current.setGrandtotal(t);
	                        } catch (NumberFormatException nfe) {
	                            if (!g.contains(".")) g = g + ".0";
	                            current.setGrandtotal(g);
	                        }
	                    }
	                }

	                // totalamount formatting
	                String totalamount = rs.getString("totalamount");
	                String totalStr = (totalamount == null || totalamount.trim().isEmpty()) ? "0.0" : totalamount.trim();
	                try {
	                    java.math.BigDecimal bd = new java.math.BigDecimal(totalStr);
	                    totalStr = bd.stripTrailingZeros().toPlainString();
	                    if (!totalStr.contains(".")) totalStr = totalStr + ".0";
	                } catch (NumberFormatException nfe) {
	                    if (!totalStr.contains(".")) totalStr = totalStr + ".0";
	                }
	                current.setTotalamount(totalStr);

	              
	                current.setStatus(rs.getString("status"));
	               
	                current.setDatevalue(rs.getString("datevalue"));
	                current.setBillno(rs.getString("retailbillno"));
	                baseClasses.add(current);
	            }
	        }

	    } catch (SQLException e) {
	        log.error("Error in getAllDummyQuotationItems (permanent/dummy permanent): " + e.getMessage(), e);
	    }

	    return baseClasses;
	}
	
	
	public List<GstBillingBean> getRetailBillandExtraAmountItemsDetails(GstBillingBean bean) {
	    Connection c = null;
	    GstBillingBean currentBb = null;
	    PreparedStatement s = null;
	    ResultSet rs = null;
	    List<GstBillingBean> l = new ArrayList<GstBillingBean>();

	    try {
	        // Establish connection
	        c = new DbCon().getconnection();
	        c.setAutoCommit(false);

	        // Combined SQL query with UNION ALL
	        String query = "SELECT cp.retailid, cp.itemid, ct.itemcode, cp.rate, cp.quantity, ct.itemname, cp.totalamount, cp.datevalue, cp.retailbillno, cp.grandtotal, cp.status, 1 AS query_order "
	                     + "FROM retailbillingpermanent cp "
	                     + "LEFT JOIN item ct ON ct.itemid = cp.itemid "
	                     + "WHERE cp.retailbillno = ? "
	                     + "UNION ALL "
	                     + "SELECT dq.retailid, NULL AS itemid, NULL AS itemcode, dq.rate, dq.quantity, dq.itemname, dq.totalamount, dq.datevalue, dq.retailbillno, dq.grandtotal, dq.status, 2 AS query_order "
	                     + "FROM dummyretailbillingpermanent dq "
	                     + "WHERE dq.retailbillno = ? "
	                     + "UNION ALL "
	                     + "SELECT NULL AS retailid, NULL AS itemid, NULL AS itemcode, NULL AS rate, NULL AS quantity, description AS itemname, extraamount AS totalamount, NULL AS datevalue, retailbillno, NULL AS grandtotal, NULL AS status, 3 AS query_order "
	                     + "FROM extrabillamount "
	                     + "WHERE retailbillno = ? "
	                     + "ORDER BY query_order";

	        // Prepare the statement
	        s = c.prepareStatement(query);
	        s.setString(1, bean.getBillno());  // Assuming retail bill number is in the bean
	        s.setString(2, bean.getBillno());
	        s.setString(3, bean.getBillno());

	        // Execute the query
	        rs = s.executeQuery();
	        c.commit();

	        // Process the result set
	        while (rs.next()) {
	            currentBb = new GstBillingBean();

	            // Map the result set to ExtraAmountBean
	            currentBb.setRetailid(rs.getString("retailid"));
	            currentBb.setItemid(rs.getString("itemid"));
	            currentBb.setItemcode(rs.getString("itemcode"));
	            currentBb.setRate(rs.getString("rate"));
	            currentBb.setQuantity(rs.getString("quantity"));
	            currentBb.setItemname(rs.getString("itemname"));
	            currentBb.setTotalamount(rs.getString("totalamount"));
	            currentBb.setDatevalue(rs.getString("datevalue"));
	            currentBb.setBillno(rs.getString("retailbillno"));
	            currentBb.setGrandtotal(rs.getString("grandtotal"));
	            currentBb.setStatus(rs.getString("status"));

	            // Add the bean to the list
	            l.add(currentBb);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	        try {
	            if (c != null) {
	                c.rollback();  // Rollback in case of error
	            }
	        } catch (SQLException e1) {
	            System.out.println(e1.getMessage());
	        }
	    } finally {
	        try {
	            if (c != null) {
	                DbCon dc = new DbCon();
	                dc.closeConnection(c);
	                c.close();
	            }
	            if (s != null) {
	                s.close();
	            }
	            if (rs != null) {
	                rs.close();
	            }
	        } catch (SQLException e) {
	            System.out.println("Error closing resources: " + e.getMessage());
	        }
	    }

	    return l;
	}

	
	
	
	public GstBillingBean getRetailValueandTotalValue(GstBillingBean bb) {
		 
	    GstBillingBean billList =new GstBillingBean();

	    String sql =
	        "SELECT retailbillno , datevalue, totalamount, grandtotal," +
	        "       quantity, itemid, status " +
	        "FROM retailbillingpermanent " +
	        "WHERE retailbillno  = ? " +
	        "ORDER BY retailbillno  ASC " +
	        "LIMIT 1";

	    try (Connection conn = new DbCon().getconnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setString(1, bb.getBillno());

	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {

	               

	            	billList.setBillno(rs.getString("retailbillno"));

	                           

	                billList.setTotalamount(rs.getString("totalamount"));
	                billList.setFinalamount(rs.getString("grandtotal"));
	                
	                billList.setQuantity(rs.getString("quantity"));
	                billList.setItemid(rs.getString("itemid"));
	               
	                billList.setStatus(rs.getString("status"));
	               
	            }
	        }

	    } catch (SQLException e) {
	        log.error("Error fetching single permanent bill row: {}"+ e.getMessage()+ e);
	    }

	    return billList;
	}
	
	public GstBillingBean getRetailBillonBothTables(GstBillingBean bb) {

	    GstBillingBean billList = new GstBillingBean();

	    String sql =
	        "SELECT retailbillno, datevalue, totalamount, grandtotal, " +
	        "       quantity, itemid, status " +
	        "FROM retailbillingpermanent " +
	        "WHERE retailbillno = ? " +
	        "UNION ALL " +
	        "SELECT retailbillno, datevalue, totalamount, grandtotal, " +
	        "       quantity, NULL AS itemid, status " +
	        "FROM dummyretailbillingpermanent " +
	        "WHERE retailbillno = ? " +
	        "LIMIT 1";

	    try (Connection conn = new DbCon().getconnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setString(1, bb.getBillno());
	        ps.setString(2, bb.getBillno());

	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {

	                billList.setBillno(rs.getString("retailbillno"));
	                billList.setTotalamount(rs.getString("totalamount"));
	                billList.setFinalamount(rs.getString("grandtotal"));
	                billList.setQuantity(rs.getString("quantity"));
	                billList.setItemid(rs.getString("itemid")); // may be null
	                billList.setStatus(rs.getString("status"));
	            }
	        }

	    } catch (SQLException e) {
	        log.error("Error fetching bill data", e);
	    }

	    return billList;
	}

	
	public boolean deletePermanentRetailItemAndAdjustGrand(String source, String recordId) {
	    if (source == null || recordId == null) return false;
	    source = source.trim();
	    recordId = recordId.trim();

	    final String tblQ = "retailbillingpermanent";
	    final String tblD = "dummyretailbillingpermanent";

	    String srcTable = "Q".equalsIgnoreCase(source) ? tblQ
	                    : "D".equalsIgnoreCase(source) ? tblD
	                    : null;
	    String otherTable = "Q".equalsIgnoreCase(source) ? tblD : tblQ;

	    if (srcTable == null) return false;

	    // SQL statements
	    final String findBillSql   = "SELECT retailbillno FROM " + srcTable + " WHERE retailid = ?";
	    final String deleteRowSql  = "DELETE FROM " + srcTable + " WHERE retailid = ?";
	    final String sumQSql       = "SELECT COALESCE(SUM(totalamount),0) FROM " + tblQ + " WHERE retailbillno = ?";
	    final String sumDSql       = "SELECT COALESCE(SUM(totalamount),0) FROM " + tblD + " WHERE retailbillno = ?";
	    final String existsSql     = "SELECT COUNT(1) FROM %s WHERE retailbillno = ?";
	    final String updateGrandSql = "UPDATE %s SET grandtotal = ? WHERE retailbillno = ?";

	    Connection con = null;
	    try {
	        con = new DbCon().getconnection();
	        if (con == null) return false;
	        con.setAutoCommit(false);

	        // 1) Find the billno for this row (must exist before delete)
	        String billno;
	        try (PreparedStatement ps = con.prepareStatement(findBillSql)) {
	            ps.setString(1, recordId);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (!rs.next()) {
	                    // no such row to delete
	                    con.rollback();
	                    return false;
	                }
	                billno = rs.getString(1);
	            }
	        }

	        if (billno == null || billno.trim().isEmpty()) {
	            con.rollback();
	            return false;
	        }
	        billno = billno.trim();

	        // 2) Delete the row from source table
	        int deleted = 0;
	        try (PreparedStatement ps = con.prepareStatement(deleteRowSql)) {
	            ps.setString(1, recordId);
	            deleted = ps.executeUpdate();
	        }

	        if (deleted != 1) {
	            // nothing deleted (concurrent change?), rollback
	            con.rollback();
	            return false;
	        }

	        // 3) Compute new grand total across both tables
	        BigDecimal sumQ = BigDecimal.ZERO;
	        BigDecimal sumD = BigDecimal.ZERO;

	        try (PreparedStatement ps = con.prepareStatement(sumQSql)) {
	            ps.setString(1, billno);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    sumQ = rs.getBigDecimal(1);
	                    if (sumQ == null) sumQ = BigDecimal.ZERO;
	                }
	            }
	        }

	        try (PreparedStatement ps = con.prepareStatement(sumDSql)) {
	            ps.setString(1, billno);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    sumD = rs.getBigDecimal(1);
	                    if (sumD == null) sumD = BigDecimal.ZERO;
	                }
	            }
	        }

	        BigDecimal newGrand = sumQ.add(sumD);

	        // 4) Update grandtotal in both tables if the bill exists in them
	        boolean updatedSomething = false;

	        // Update Q if exists
	        try (PreparedStatement psExists = con.prepareStatement(String.format(existsSql, tblQ))) {
	            psExists.setString(1, billno);
	            try (ResultSet rs = psExists.executeQuery()) {
	                if (rs.next() && rs.getInt(1) > 0) {
	                    try (PreparedStatement psUpdate = con.prepareStatement(String.format(updateGrandSql, tblQ))) {
	                        psUpdate.setBigDecimal(1, newGrand);
	                        psUpdate.setString(2, billno);
	                        int r = psUpdate.executeUpdate();
	                        if (r > 0) updatedSomething = true;
	                    }
	                }
	            }
	        }

	        // Update D if exists
	        try (PreparedStatement psExists = con.prepareStatement(String.format(existsSql, tblD))) {
	            psExists.setString(1, billno);
	            try (ResultSet rs = psExists.executeQuery()) {
	                if (rs.next() && rs.getInt(1) > 0) {
	                    try (PreparedStatement psUpdate = con.prepareStatement(String.format(updateGrandSql, tblD))) {
	                        psUpdate.setBigDecimal(1, newGrand);
	                        psUpdate.setString(2, billno);
	                        int r = psUpdate.executeUpdate();
	                        if (r > 0) updatedSomething = true;
	                    }
	                }
	            }
	        }

	        // If no grandtotal update happened but delete succeeded, we still may want to commit:
	        // (this case happens if both tables had no other rows � but at least delete removed the row).
	        // Commit if delete succeeded. But if you prefer to require at least one table update, you can rollback instead.
	        // Here we'll commit if delete succeeded (since delete did its job) and also updated grandtotals where applicable.
	        con.commit();
	        return true;

	    } catch (SQLException e) {
	        try { if (con != null) con.rollback(); } catch (SQLException ignore) {}
	        log.error("Error deleting retail row and adjusting grandtotal", e);
	        return false;
	    } finally {
	        if (con != null) {
	            try { con.setAutoCommit(true); con.close(); } catch (SQLException ignore) {}
	        }
	    }
	}

	public boolean deletePermanentQuotationItemAndAdjustGrand(String source, String recordId) {
	    if (source == null || recordId == null) return false;
	    source = source.trim();
	    recordId = recordId.trim();

	    final String tblQ = "quotationbillingpermanent";
	    final String tblD = "dummyquotationbillingpermanent";

	    String srcTable = "Q".equalsIgnoreCase(source) ? tblQ
	                    : "D".equalsIgnoreCase(source) ? tblD
	                    : null;
	    String otherTable = "Q".equalsIgnoreCase(source) ? tblD : tblQ;

	    if (srcTable == null) return false;

	    // SQL statements
	    final String findBillSql   = "SELECT quotano FROM " + srcTable + " WHERE quotbillid = ?";
	    final String deleteRowSql  = "DELETE FROM " + srcTable + " WHERE quotbillid = ?";
	    final String sumQSql       = "SELECT COALESCE(SUM(totalamount),0) FROM " + tblQ + " WHERE quotano = ?";
	    final String sumDSql       = "SELECT COALESCE(SUM(totalamount),0) FROM " + tblD + " WHERE quotano = ?";
	    final String existsSql     = "SELECT COUNT(1) FROM %s WHERE quotano = ?";
	    final String updateGrandSql = "UPDATE %s SET grandtotal = ? WHERE quotano = ?";

	    Connection con = null;
	    try {
	        con = new DbCon().getconnection();
	        if (con == null) return false;
	        con.setAutoCommit(false);

	        // 1) Find the billno for this row (must exist before delete)
	        String billno;
	        try (PreparedStatement ps = con.prepareStatement(findBillSql)) {
	            ps.setString(1, recordId);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (!rs.next()) {
	                    // no such row to delete
	                    con.rollback();
	                    return false;
	                }
	                billno = rs.getString(1);
	            }
	        }

	        if (billno == null || billno.trim().isEmpty()) {
	            con.rollback();
	            return false;
	        }
	        billno = billno.trim();

	        // 2) Delete the row from source table
	        int deleted = 0;
	        try (PreparedStatement ps = con.prepareStatement(deleteRowSql)) {
	            ps.setString(1, recordId);
	            deleted = ps.executeUpdate();
	        }

	        if (deleted != 1) {
	            // nothing deleted (concurrent change?), rollback
	            con.rollback();
	            return false;
	        }

	        // 3) Compute new grand total across both tables
	        BigDecimal sumQ = BigDecimal.ZERO;
	        BigDecimal sumD = BigDecimal.ZERO;

	        try (PreparedStatement ps = con.prepareStatement(sumQSql)) {
	            ps.setString(1, billno);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    sumQ = rs.getBigDecimal(1);
	                    if (sumQ == null) sumQ = BigDecimal.ZERO;
	                }
	            }
	        }

	        try (PreparedStatement ps = con.prepareStatement(sumDSql)) {
	            ps.setString(1, billno);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    sumD = rs.getBigDecimal(1);
	                    if (sumD == null) sumD = BigDecimal.ZERO;
	                }
	            }
	        }

	        BigDecimal newGrand = sumQ.add(sumD);

	        // 4) Update grandtotal in both tables if the bill exists in them
	        boolean updatedSomething = false;

	        // Update Q if exists
	        try (PreparedStatement psExists = con.prepareStatement(String.format(existsSql, tblQ))) {
	            psExists.setString(1, billno);
	            try (ResultSet rs = psExists.executeQuery()) {
	                if (rs.next() && rs.getInt(1) > 0) {
	                    try (PreparedStatement psUpdate = con.prepareStatement(String.format(updateGrandSql, tblQ))) {
	                        psUpdate.setBigDecimal(1, newGrand);
	                        psUpdate.setString(2, billno);
	                        int r = psUpdate.executeUpdate();
	                        if (r > 0) updatedSomething = true;
	                    }
	                }
	            }
	        }

	        // Update D if exists
	        try (PreparedStatement psExists = con.prepareStatement(String.format(existsSql, tblD))) {
	            psExists.setString(1, billno);
	            try (ResultSet rs = psExists.executeQuery()) {
	                if (rs.next() && rs.getInt(1) > 0) {
	                    try (PreparedStatement psUpdate = con.prepareStatement(String.format(updateGrandSql, tblD))) {
	                        psUpdate.setBigDecimal(1, newGrand);
	                        psUpdate.setString(2, billno);
	                        int r = psUpdate.executeUpdate();
	                        if (r > 0) updatedSomething = true;
	                    }
	                }
	            }
	        }

	        // If no grandtotal update happened but delete succeeded, we still may want to commit:
	        // (this case happens if both tables had no other rows � but at least delete removed the row).
	        // Commit if delete succeeded. But if you prefer to require at least one table update, you can rollback instead.
	        // Here we'll commit if delete succeeded (since delete did its job) and also updated grandtotals where applicable.
	        con.commit();
	        return true;

	    } catch (SQLException e) {
	        try { if (con != null) con.rollback(); } catch (SQLException ignore) {}
	        log.error("Error deleting retail row and adjusting grandtotal", e);
	        return false;
	    } finally {
	        if (con != null) {
	            try { con.setAutoCommit(true); con.close(); } catch (SQLException ignore) {}
	        }
	    }
	}

	public List<GstBillingBean> getCustomerAddedItems(GstBillingBean bb) {
	    List<GstBillingBean> baseClasses = new ArrayList<>();

	    // single query from customerbilling (cp) joined to item (ct)
	    String cpSelect = "SELECT cp.retailid,cp.itemid, ct.itemcode, cp.rate, cp.quantity, ct.itemname, "
	                    + "cp.totalamount, cp.grandtotal, cp.status "
	                    + "FROM customerbilling cp LEFT JOIN item ct ON ct.itemid = cp.itemid";

	    List<String> cpConditions = new ArrayList<>();
	    List<Object> cpParams = new ArrayList<>();

	    if (bb != null) {
	        if (bb.getItemid() != null && !bb.getItemid().trim().isEmpty()) {
	            cpConditions.add("cp.itemid = ?");
	            cpParams.add(bb.getItemid().trim());
	        }

	        if (bb.getItemname() != null && !bb.getItemname().trim().isEmpty()) {
	            cpConditions.add("ct.itemname LIKE ?");
	            cpParams.add("%" + bb.getItemname().trim() + "%");
	        }

	        // add other filters from bb here if required
	    }

	    StringBuilder sqlBuilder = new StringBuilder();
	    sqlBuilder.append(cpSelect);
	    if (!cpConditions.isEmpty()) {
	        sqlBuilder.append(" WHERE ").append(String.join(" AND ", cpConditions));
	    }

	    // keep ordering by record_id (descending). source is constant 'C' so it doesn't affect ordering,
	    // but kept in case you later reintroduce other sources.
	    sqlBuilder.append(" ORDER BY retailid DESC");

	    try (Connection cn = new DbCon().getconnection();
	         PreparedStatement ps = cn.prepareStatement(sqlBuilder.toString())) {

	        for (int i = 0; i < cpParams.size(); i++) {
	            ps.setObject(i + 1, cpParams.get(i));
	        }

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                GstBillingBean current = new GstBillingBean();
	                current.setRetailid(rs.getString("retailid"));
	                current.setItemid(rs.getString("itemid"));
	                current.setItemcode(rs.getString("itemcode"));
	                current.setRate(rs.getString("rate"));
	                current.setQuantity(rs.getString("quantity"));
	                current.setItemname(rs.getString("itemname"));
	                current.setGrandtotal(rs.getString("grandtotal"));
	                current.setStatus(rs.getString("status"));

	                // Normalize totalamount: ensure string form and add .0 if integer-like
	                String totalamount = rs.getString("totalamount");
	                String totalStr = (totalamount == null || totalamount.trim().isEmpty()) ? "0.0" : totalamount.trim();
	                try {
	                    java.math.BigDecimal bd = new java.math.BigDecimal(totalStr);
	                    totalStr = bd.toPlainString();
	                    if (!totalStr.contains(".")) totalStr = totalStr + ".0";
	                } catch (NumberFormatException nfe) {
	                    if (!totalStr.contains(".")) totalStr = totalStr + ".0";
	                }
	                current.setTotalamount(totalStr);

	                baseClasses.add(current);
	            }
	        }

	    } catch (SQLException e) {
	        log.error("Error in getCustomerAddedItems: " + e.getMessage(), e);
	    }

	    return baseClasses;
	}

	public int batchUpdateCustomer(Connection conn, List<UpdateRow> rows) throws SQLException {
        if (rows == null || rows.isEmpty()) return 0;

        String sql = "UPDATE customerbilling SET quantity = ?, rate = ?, totalamount = ? WHERE retailid = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            int batchCount = 0;
            int totalUpdated = 0;
            for (UpdateRow r : rows) {
                if (r == null || r.getRetailid() == null) continue;

                ps.setString(1, r.getQuantity() == null ? "" : r.getQuantity());
                if (r.getRate() == null) ps.setNull(2, Types.DOUBLE); else ps.setDouble(2, r.getRate());
                if (r.getTotalamount() == null) ps.setNull(3, Types.DOUBLE); else ps.setDouble(3, r.getTotalamount());
                ps.setInt(4, r.getRetailid());

                ps.addBatch();
                batchCount++;

                if (batchCount % BATCH_SIZE == 0) {
                    totalUpdated += sumSuccessCounts(ps.executeBatch());
                }
            }
            if (batchCount % BATCH_SIZE != 0) {
                totalUpdated += sumSuccessCounts(ps.executeBatch());
            }
            return totalUpdated;
        }
    }

    /**
     * Batch update dummycustomerbilling table.
     */
    public int batchUpdateDummy(Connection conn, List<UpdateRow> rows) throws SQLException {
        if (rows == null || rows.isEmpty()) return 0;

        String sql = "UPDATE dummycustomerbilling SET quantity = ?, rate = ?, totalamount = ? WHERE retailid = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            int batchCount = 0;
            int totalUpdated = 0;
            for (UpdateRow r : rows) {
                if (r == null || r.getRetailid() == null) continue;

                ps.setString(1, r.getQuantity() == null ? "" : r.getQuantity());
                if (r.getRate() == null) ps.setNull(2, Types.DOUBLE); else ps.setDouble(2, r.getRate());
                if (r.getTotalamount() == null) ps.setNull(3, Types.DOUBLE); else ps.setDouble(3, r.getTotalamount());
                ps.setInt(4, r.getRetailid());

                ps.addBatch();
                batchCount++;

                if (batchCount % BATCH_SIZE == 0) {
                    totalUpdated += sumSuccessCounts(ps.executeBatch());
                }
            }
            if (batchCount % BATCH_SIZE != 0) {
                totalUpdated += sumSuccessCounts(ps.executeBatch());
            }
            return totalUpdated;
        }
    }

    private int sumSuccessCounts(int[] counts) {
        int sum = 0;
        for (int c : counts) {
            if (c == Statement.SUCCESS_NO_INFO) sum += 1;
            else if (c >= 0) sum += c;
        }
        return sum;
    }

    public GstBillingBean copy(GstBillingBean bb) throws DaoException {

        Connection c = null;
        PreparedStatement psCustomer = null;
        PreparedStatement psBill = null;
        PreparedStatement psCopy = null;
        ResultSet rs = null;

        String status = "READY";

        try {

            c = new DbCon().getconnection();
            c.setAutoCommit(false);

            /* ------------------------------------------------
               1. Insert Customer
            ------------------------------------------------ */

            String custSql = "insert into CUSTOMERPERSONALDETAILS "
                    + "(shopname,mobileno,address,gstno,status) values(?,?,?,?,?)";

            psCustomer = c.prepareStatement(custSql, Statement.RETURN_GENERATED_KEYS);

            psCustomer.setString(1, bb.getCustomername());
            psCustomer.setString(2, bb.getMobileno());
            psCustomer.setString(3, bb.getCustomeraddress());
            psCustomer.setString(4, bb.getCustomergst());
            psCustomer.setString(5, status);

            int custRows = psCustomer.executeUpdate();

            if (custRows == 0) {
                log.error("Customer creation failed, no rows affected.");
                return null;
            }

            int custperid = 0;

            rs = psCustomer.getGeneratedKeys();

            if (rs.next()) {
                custperid = rs.getInt(1);
            }

            if (rs != null) {
                rs.close();
            }

            String billSql = "SELECT IFNULL(MAX(CAST(billno AS UNSIGNED)),0)+1 FROM gstbillingpermanent";

            psBill = c.prepareStatement(billSql);

            rs = psBill.executeQuery();

            String newBillNo = "1";

            if (rs.next()) {
                newBillNo = String.valueOf(rs.getInt(1));
            }

            /* ------------------------------------------------
               3. Copy Old Bill Rows
            ------------------------------------------------ */

            String copySql =
                    "INSERT INTO gstbillingpermanent "
                    + "(billno,itemid,datevalue,custperid,totalkg,quantity,rate,totalamount,"
                    + "rateofgst,cgst,sgst,cgstrate,sgstrate,grandtotal,finalamount,description,status) "
                    + "SELECT ?,itemid,?, ?,totalkg,quantity,rate,totalamount,"
                    + "rateofgst,cgst,sgst,cgstrate,sgstrate,grandtotal,finalamount,description,status "
                    + "FROM gstbillingpermanent WHERE billno=?";

            psCopy = c.prepareStatement(copySql);

            psCopy.setString(1, newBillNo);
            psCopy.setString(2, bb.getDatevalue());
            psCopy.setInt(3, custperid);
            psCopy.setString(4, bb.getBillno());

            int rows = psCopy.executeUpdate();

            if (rows == 0) {
                log.error("Bill copy failed, no rows copied.");
                return null;
            }

            c.commit();

            bb.setBillno(newBillNo);
            bb.setCustperid(String.valueOf(custperid));

            return bb;

        } catch (SQLException e) {

            try {
                if (c != null) {
                    c.rollback();
                }
            } catch (SQLException ex) {
                log.error("Rollback failed " + ex);
            }

            log.error("SQL Exception is " + e);

            throw new DaoException("Error copying GST Bill: " + bb.getBillno(), e);

        } finally {

            try {
                if (rs != null) rs.close();
            } catch (SQLException e) {}

            try {
                if (psCustomer != null) psCustomer.close();
            } catch (SQLException e) {}

            try {
                if (psBill != null) psBill.close();
            } catch (SQLException e) {}

            try {
                if (psCopy != null) psCopy.close();
            } catch (SQLException e) {}

            if (c != null) {
                new DbCon().closeConnection(c);
            }
        }
    }

    public List<GstBillingBean> getAllDummyGstBillItems(GstBillingBean bb) {
        List<GstBillingBean> baseClasses = new ArrayList<>();
        StringBuilder sqlBuilder = new StringBuilder("select cp.itemid,ct.itemcode,cp.rate,cp.quantity,"
        		+ "ct.itemname ,cp.totalamount from dummygstbilling as cp "
        		+ "inner join item as ct on ct.itemid=cp.itemid");
        List<String> conditions = new ArrayList<>();
        List<Object> parameters = new ArrayList<>();
       
        if (bb != null) {
            if (bb.getItemid() != null && !bb.getItemid().isEmpty()) {
                conditions.add("cp.itemid = ?");
                parameters.add(bb.getItemid());
            }
           
                 
        	}

        if (!conditions.isEmpty()) {
            sqlBuilder.append(" where ").append(String.join(" and ", conditions));
        }
        sqlBuilder.append(" order by cp.itemid desc");

        try (Connection cn = new DbCon().getconnection();
             PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {

            // Set parameters based on the collected list
            for (int i = 0; i < parameters.size(); i++) {
                s.setObject(i + 1, parameters.get(i));
            }
            try (ResultSet rs = s.executeQuery()) {
                while (rs.next()) {
                    GstBillingBean currentBb = new GstBillingBean();
                    currentBb.setItemid(rs.getString("cp.itemid"));
                    currentBb.setRate(rs.getString("cp.rate"));
                    currentBb.setItemcode(rs.getString("ct.itemcode"));
                    currentBb.setItemname(rs.getString("ct.itemname"));
                   currentBb.setTotalamount(rs.getString("cp.totalamount"));
                   String totalamount=currentBb.getTotalamount();
                    BigDecimal bd = new BigDecimal(totalamount);
                    String totalStr = bd.toPlainString();   //  no rounding, no scale change
                    if (!totalStr.contains(".")) {
                    	totalStr = totalStr + ".0";
                    }
                    currentBb.setTotalamount(totalStr);
                    
                    currentBb.setQuantity(rs.getString("cp.quantity"));
                    baseClasses.add(currentBb);
                }
            }
        } catch (SQLException e) {
            log.error("Error retrieving item name with filter: " + e.getMessage());
        }
        return baseClasses;
    }
    
}
