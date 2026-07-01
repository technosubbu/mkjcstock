package com.vyavast.service.bills.gstbill;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;
import org.apache.log4j.Logger;

import com.vyavast.bean.billing.gstbilling.GstBillingBean;
import com.vyavast.bean.billing.gstbilling.MoveResult.MoveResult;
import com.vyavast.bean.category.CategoryBean;
import com.vyavast.bean.itemdetails.ItemDetailsBean;
import com.vyavast.dao.billing.gstbilling.GstBillDetailsDao;
import com.vyavast.dao.connection.DbCon;
import com.vyavast.dto.customerbill.UpdateRow;
import com.vyavast.exception.DaoException;
import com.vyavast.exception.ServiceException;

public class GstBillDetailsService {
	
	private static final long serialVersionUID = 1L;
	final static Logger log = Logger.getLogger(GstBillDetailsService.class);
	
	GstBillDetailsDao dao;
public GstBillDetailsService(){
	dao=new GstBillDetailsDao();
	
}

public static class BulkResult {
    public boolean success;
    public int updatedCustomer;
    public int updatedDummy;
    public String message;
}

public GstBillingBean getNextBillId()
{
	
	
	return dao.getNextBillId();
}

public GstBillingBean getNextQuotationBillId()
{
	
	
	return dao.getNextQuotationBillId();
}
public GstBillingBean getQuotationBillNoCusNameAddress(String billno)
{
	
	
	return dao.getQuotationCustomerByQuotano(billno);
}

public List<ItemDetailsBean> searchItems(String keyword, String type) {
    return dao.searchItems(keyword, type);
}

public List<GstBillingBean> getAllGstBillItems(GstBillingBean bean)
{
		
	return dao.getAllGstBillItems(bean);
			
}

public List<GstBillingBean> getAllDummyGstBillItems(GstBillingBean bean)
{
		
	return dao.getAllDummyGstBillItems(bean);
			
}
public List<GstBillingBean> getAllQuotationItems(GstBillingBean bean)
{
		
	return dao.getAllQuotationItems(bean);//only already added items only
			
}

public List<GstBillingBean> getAllDummyQuotationItems(GstBillingBean bean) //dummy item and already added items
{
		
	return dao.getAllDummyQuotationItems(bean);
			
}

public List<GstBillingBean> getAllDummyRetailItems(GstBillingBean bean) //dummy item and already added items
{
		
	return dao.getAllDummyRetailItems(bean);
			
}

public List<GstBillingBean> getAllPermanentCashItems(GstBillingBean bean) //dummy item and already added items
{
		
	return dao.getAllPermanentCashItems(bean);
			
}

public List<GstBillingBean> getAllCustomerOrderedItems(GstBillingBean bean) //dummy item and already added items
{
		
	return dao.getAllCustomerOrderedItems(bean);
			
}

public List<GstBillingBean> getAllQuotationBillItems(GstBillingBean bean) //dummy item and already added items
{
		
	return dao.getAllQuotationBillItems(bean);
			
}
public List<GstBillingBean> getPermanentSingleCashItemsByBill(GstBillingBean bean) //dummy item and already added items
{
	
	return dao.getPermanentSingleCashItemsByBill(bean);
			
}


public List<GstBillingBean> getCustomerOrderedItemDetails(GstBillingBean bean) //dummy item and already added items
{
	
	return dao.getCustomerOrderedItemDetails(bean);
			
}
public List<GstBillingBean> getPermanentSingleQuotationItemsByBill(GstBillingBean bean) //dummy item and already added items
{
	
	return dao.getPermanentSingleQuotationItemsByBill(bean);
			
}

public List<GstBillingBean> getPermanentGstBillItems(GstBillingBean bean)
{
		
	return dao.getPermanentGstBillItems(bean);
			
}

public List<GstBillingBean> getPermanentQuotationGSTBillItems(GstBillingBean bean)
{
		
	return dao.getPermanentQuotationGSTBillItems(bean);
			
}

public List<GstBillingBean> getPermanentRetailGSTBillItems(GstBillingBean bean)
{
		
	return dao.getPermanentRetailGSTBillItems(bean);
			
}


public List<GstBillingBean> getAllPermanentRetailGSTBillItems(GstBillingBean bean)
{
		
	return dao.getAllDistinctBillsMerged(bean);
			
}


public List<GstBillingBean> getCustomerAddedItems(GstBillingBean bean)
{
		
	return dao.getCustomerAddedItems(bean);
			
}

public List<GstBillingBean> getSameDayAllPermanentRetailGSTBillItems(GstBillingBean bean)
{
		
	return dao.getSameDayAllPermanentRetailGSTBillItems(bean);
			
}

public List<GstBillingBean> getGstBillItemsDetails(GstBillingBean bean)
{
		
	return dao.getGstBillItemsDetails(bean);
			
}

public List<GstBillingBean> getQuotationBillItemsDetails(GstBillingBean bean)
{
		
	return dao.getQuotationBillItemsDetails(bean);
			
}
public List<GstBillingBean> getCalculatedValues() throws SQLException
{
		
	return dao.getCalculatedValues();
			
}


public List<GstBillingBean> getGroupedPermanentBillsWithCustomer(String billno) throws SQLException
{
	log.debug("Service.getGroupedPermanentBillsWithCustomer called for billno=" + (billno==null?null:billno));
	GstBillingBean bean=new GstBillingBean();
	bean.setBillno(billno);	
	return dao.getGroupedPermanentBillsWithCustomer(bean);
			
}

public List<GstBillingBean> getGroupedPermanentQuotationWithCustomer(String billno) throws SQLException
{
	log.debug("Service.getGroupedPermanentBillsWithCustomer called for billno=" + (billno==null?null:billno));
	GstBillingBean bean=new GstBillingBean();
	bean.setBillno(billno);	
	return dao.getGroupedPermanentQuotationWithCustomer(bean);
			
}

public GstBillingBean getGstValueandTotalValue(String billno) throws SQLException
{
	GstBillingBean bean=new GstBillingBean();
	bean.setBillno(billno);
	return dao.getGstValueandTotalValue(bean);
			
}

public GstBillingBean getQuotationValueandTotalValue(String billno) throws SQLException
{
	GstBillingBean bean=new GstBillingBean();
	bean.setBillno(billno);
	return dao.getQuotationValueandTotalValue(bean);
			
}

public GstBillingBean getRetailValueandTotalValue(String billno) throws SQLException
{
	GstBillingBean bean=new GstBillingBean();
	bean.setBillno(billno);
	return dao.getRetailValueandTotalValue(bean);
			
}

public GstBillingBean getRetailBillonBothTables(String billno) throws SQLException
{
	GstBillingBean bean=new GstBillingBean();
	bean.setBillno(billno);
	return dao.getRetailBillonBothTables(bean);
			
}
public GstBillingBean createItem(GstBillingBean bb) throws SQLException{
    // Use a single try-catch block to handle all potential issues
    try {
        // 1. Validate input
        if (bb == null || bb.getItemid() == null || bb.getItemid().isEmpty() ) {
            // logger.error("Attempted to create base class with null or empty name.");
            log.error("Error: Item is empty."); // Placeholder for logger
            return null; // Indicate failure
        }

        String itemid = bb.getItemid();
       
        
        // 2. Check for existence (business rule)
        // This method now also handles its own exceptions and returns false on error
        if (doesItemExist(itemid)) {
            // logger.warn("Attempted to create duplicate base class: {}", className);
            log.error("Warning: Item --> '" + itemid + "' already exists."); // Placeholder
            return null; // Indicate failure due to duplicate
        }

        // 3. Delegate to DAO for actual creation
        GstBillingBean createdBean = dao.create(bb);
        log.info("Info: Successfully created Item name --> "+createdBean.getItemid()); // Placeholder
        return createdBean;

    }catch (Exception e) { // Catch any exception that might occur (from DAO, or unexpected)
        // Log the error for debugging and monitoring
        // logger.error("An unexpected error occurred while creating base class.", e);
        log.error("Critical Error: An unexpected error occurred while creating Item Name : " + e.getMessage()); // Placeholder
        return null; // Indicate general failure
    }
}

public GstBillingBean copyItem(GstBillingBean bb) throws SQLException {

    if (bb == null) {
        throw new IllegalArgumentException("Billing bean cannot be null");
    }

    if (bb.getBillno() == null || bb.getBillno().trim().isEmpty()) {
        throw new IllegalArgumentException("Old bill number is required");
    }

    try {

        GstBillingBean createdBean = dao.copy(bb);

        if (createdBean != null) {
            log.info("GST Bill copied successfully. New Bill No: " + createdBean.getBillno());
        } else {
            log.warn("DAO returned null while copying GST Bill.");
        }

        return createdBean;

    } catch (Exception e) {

        log.error("Unexpected error while copying GST Bill: " + e.getMessage(), e);
        throw new RuntimeException(e);

    }
}

public GstBillingBean dummyCreateItem(GstBillingBean bb) throws SQLException{
    // Use a single try-catch block to handle all potential issues
    try {
        // 1. Validate input
        if (bb == null || bb.getItemid() == null || bb.getItemid().isEmpty() ) {
            // logger.error("Attempted to create base class with null or empty name.");
            log.error("Error: Item is empty."); // Placeholder for logger
            return null; // Indicate failure
        }

        String itemid = bb.getItemid();
       
        
        // 2. Check for existence (business rule)
        // This method now also handles its own exceptions and returns false on error
        if (doesDummyItemExist(itemid)) {
            // logger.warn("Attempted to create duplicate base class: {}", className);
            log.error("Warning: Item --> '" + itemid + "' already exists."); // Placeholder
            return null; // Indicate failure due to duplicate
        }

        // 3. Delegate to DAO for actual creation
        GstBillingBean createdBean = dao.createDummyGst(bb);
        log.info("Info: Successfully created Item name --> "+createdBean.getItemid()); // Placeholder
        return createdBean;

    }catch (Exception e) { // Catch any exception that might occur (from DAO, or unexpected)
        // Log the error for debugging and monitoring
        // logger.error("An unexpected error occurred while creating base class.", e);
        log.error("Critical Error: An unexpected error occurred while creating Item Name : " + e.getMessage()); // Placeholder
        return null; // Indicate general failure
    }
}

public boolean doesItemExist(String itemid) {
    // Basic validation for the input name for the check
	GstBillingBean b=new GstBillingBean();
	b.setItemid(itemid);
	
	GstBillingBean matchingCategories=null;
	
    try {
       
    	matchingCategories= dao.get(b);
       
    } catch (Exception e) {
       
        log.error("Error: Failed to check Item existence for '" + itemid + "': " + e.getMessage()); // Placeholder
       
        return false; // Cannot confirm existence due to error, so treat as not existing for this check
                      // (or you might throw a runtime exception if this is a critical failure)
    }
    return matchingCategories != null && !matchingCategories.equals("");
}

public boolean doesDummyItemExist(String itemid) {
    // Basic validation for the input name for the check
	GstBillingBean b=new GstBillingBean();
	b.setItemid(itemid);
	
	GstBillingBean matchingCategories=null;
	
    try {
       
    	matchingCategories= dao.getDummy(b);
       
    } catch (Exception e) {
       
        log.error("Error: Failed to check Item existence for '" + itemid + "': " + e.getMessage()); // Placeholder
       
        return false; // Cannot confirm existence due to error, so treat as not existing for this check
                      // (or you might throw a runtime exception if this is a critical failure)
    }
    return matchingCategories != null && !matchingCategories.equals("");
}

public boolean updateItemQuantityAndAmount(String itemId, String quantity, String amount,String rate) {
    // business validations (example)
	
    if (itemId.equals(null)) return false;
    if (quantity.equals(null)|| amount.equals(null) || rate.equals(null)) return false;

    // call DAO
    return dao.updateQtyAndAmount(itemId, quantity, amount,rate);
  }

public boolean updateDummyQtyAndAmount(String itemId, String quantity, String amount,String rate) {
    // business validations (example)
	
    if (itemId.equals(null)) return false;
    if (quantity.equals(null)|| amount.equals(null) || rate.equals(null)) return false;

    // call DAO
    return dao.updateDummyQtyAndAmount(itemId, quantity, amount,rate);
  }
public boolean updateItemQuotationQuantityAndAmount(String source, String itemId, String quantity, String amount, String rate) {
    
    // basic validations (your same style)
    if (source == null || source.isEmpty()) return false;
    if (itemId == null || itemId.isEmpty()) return false;
    if (quantity == null || amount == null || rate == null) return false;

    // pass source to DAO so DAO updates correct table (Q or D)
    return dao.updateQtyQuotationAndAmount(source, itemId, quantity, amount, rate);
}

public boolean updateItemRetailQuantityAndAmount(String source, String itemId, String quantity, String amount, String rate) {
    
    // basic validations (your same style)
    if (source == null || source.isEmpty()) return false;
    if (itemId == null || itemId.isEmpty()) return false;
    if (quantity == null || amount == null || rate == null) return false;

    // pass source to DAO so DAO updates correct table (Q or D)
    return dao.updateQtyRetailAndAmount(source, itemId, quantity, amount, rate);
}

public boolean updateCustomerAddedBill(String itemId,  String quantity) {
    
    // basic validations (your same style)
    if (itemId == null || itemId.isEmpty()) return false;
    if (quantity == null ) return false;

    // pass source to DAO so DAO updates correct table (Q or D)
    return dao.updateCustomerAddedBill(itemId, quantity);
}

public boolean updatePermanentRetailQuantityAndAmount(String source, String itemId, String quantity, String amount, String rate) {
    
    // basic validations (your same style)
    if (source == null || source.isEmpty()) return false;
    if (itemId == null || itemId.isEmpty()) return false;
    if (quantity == null || amount == null || rate == null) return false;

    // pass source to DAO so DAO updates correct table (Q or D)
    return dao.updatePermanentRetailAndAmount(source, itemId, quantity, amount, rate);
}

public boolean updatePermanentQuotationQuantityAndAmount(String source, String itemId, String quantity, String amount, String rate,String cusaddress,String cusname) {
    
    // basic validations (your same style)
    if (source == null || source.isEmpty()) return false;
    if (itemId == null || itemId.isEmpty()) return false;
    if (quantity == null || amount == null || rate == null) return false;

    // pass source to DAO so DAO updates correct table (Q or D)
    return dao.updatePermanentQuotationAndAmount(source, itemId, quantity, amount, rate,cusname,cusaddress);
}


public MoveResult moveAllPending() throws ServiceException {
    try {
        log.info("Service: moving all PENDING GST bills to permanent");
        // DAO method moveByStatus returns MoveResult
        MoveResult result = dao.moveByStatus("PENDING");
        if (result.isSuccess()) {
            log.info("Service: moved " + result.getMovedRows() + " rows. BillNo: " + result.getBillNo());
        } else {
            log.warn("Service: moveAllPending failed: " + result.getMessage());
        }
        return result;
    } catch (DaoException e) {
        log.error("DAO error while moving all pending bills", e);
        throw new ServiceException("Error moving pending bills", e);
    } catch (Exception ex) {
        log.error("Unexpected error in moveAllPending", ex);
        throw new ServiceException("Unexpected error moving pending bills", ex);
    }
}

public MoveResult moveOldCustAllPending(GstBillingBean bean) throws ServiceException {
    try {
        log.info("Service: moving all PENDING GST bills to permanent");
        // DAO method moveByStatus returns MoveResult
        MoveResult result = dao.moveOldCustByStatus(bean);
        if (result.isSuccess()) {
            log.info("Service: moved " + result.getMovedRows() + " rows. BillNo: " + result.getBillNo());
        } else {
            log.warn("Service: moveAllPending failed: " + result.getMessage());
        }
        return result;
    } catch (DaoException e) {
        log.error("DAO error while moving all pending bills", e);
        throw new ServiceException("Error moving pending bills", e);
    } catch (Exception ex) {
        log.error("Unexpected error in moveAllPending", ex);
        throw new ServiceException("Unexpected error moving pending bills", ex);
    }
}

public MoveResult moveDummyAllPending(GstBillingBean bean) throws ServiceException {
    try {
        log.info("Service: moving all PENDING GST bills to permanent");
        // DAO method moveByStatus returns MoveResult
        MoveResult result = dao.moveDummyByStatus(bean);
        if (result.isSuccess()) {
            log.info("Service: moved " + result.getMovedRows() + " rows. BillNo: " + result.getBillNo());
        } else {
            log.warn("Service: moveAllPending failed: " + result.getMessage());
        }
        return result;
    } catch (DaoException e) {
        log.error("DAO error while moving all pending bills", e);
        throw new ServiceException("Error moving pending bills", e);
    } catch (Exception ex) {
        log.error("Unexpected error in moveAllPending", ex);
        throw new ServiceException("Unexpected error moving pending bills", ex);
    }
}

public MoveResult moveAllQuotationPending() throws ServiceException {
    try {
        log.info("Service: moving all PENDING GST bills to permanent");
        // DAO method moveByStatus returns MoveResult
        MoveResult result = dao.moveQuatationByStatus("PENDING");
        if (result.isSuccess()) {
            log.info("Service: moved " + result.getMovedRows() + " rows. BillNo: " + result.getBillNo());
        } else {
            log.warn("Service: moveAllPending failed: " + result.getMessage());
        }
        return result;
    } catch (DaoException e) {
        log.error("DAO error while moving all pending bills", e);
        throw new ServiceException("Error moving pending bills", e);
    } catch (Exception ex) {
        log.error("Unexpected error in moveAllPending", ex);
        throw new ServiceException("Unexpected error moving pending bills", ex);
    }
}

public MoveResult moveAllRetailPending() throws ServiceException {
    try {
        log.info("Service: moving all PENDING GST bills to permanent");
        // DAO method moveByStatus returns MoveResult
        MoveResult result = dao.moveRetailByStatus("PENDING");
        if (result.isSuccess()) {
            log.info("Service: moved " + result.getMovedRows() + " rows. BillNo: " + result.getBillNo());
        } else {
            log.warn("Service: moveAllPending failed: " + result.getMessage());
        }
        return result;
    } catch (DaoException e) {
        log.error("DAO error while moving all pending bills", e);
        throw new ServiceException("Error moving pending bills", e);
    } catch (Exception ex) {
        log.error("Unexpected error in moveAllPending", ex);
        throw new ServiceException("Unexpected error moving pending bills", ex);
    }
}

public MoveResult moveAllCustomerAddedPending() throws ServiceException {
    try {
        log.info("Service: moving all PENDING GST bills to permanent");
        // DAO method moveByStatus returns MoveResult
        MoveResult result = dao.moveCustomerAddedByStatus("PENDING");
        if (result.isSuccess()) {
            log.info("Service: moved " + result.getMovedRows() + " rows. BillNo: " + result.getBillNo());
        } else {
            log.warn("Service: moveAllPending failed: " + result.getMessage());
        }
        return result;
    } catch (DaoException e) {
        log.error("DAO error while moving all pending bills", e);
        throw new ServiceException("Error moving pending bills", e);
    } catch (Exception ex) {
        log.error("Unexpected error in moveAllPending", ex);
        throw new ServiceException("Unexpected error moving pending bills", ex);
    }
}

public boolean updateItemNameDetails(GstBillingBean bb)throws ServiceException {
	
    boolean updateResult = false;
    try {
        updateResult = dao.updateItemNameDetails(bb);

        if (updateResult) {
            log.info("Service layer: Item Name details for updated successfully.");
        } else {
            log.warn("Service layer: Item Name with id '" + bb.getItemid() + "' not found for update.");
            log.error("Customer with ID " + bb.getItemid() + " not found for update.");
            // Handle as needed: maybe return false or log as shown
        }

    } catch (DaoException e) {
        log.error("Service layer: DAO error occurred for Item Name " + bb.getItemid(), e);

        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Item Name: " + bb.getItemid(), sqlEx);
                log.error("A Customer with this unique detail already exists. Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Item Name update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Item Name update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating Item Name: " + bb.getItemid(), ex);
    }

    return updateResult;
}

public boolean deleteItemNameDetails(GstBillingBean bbean)
{
	boolean allDeletionsSuccessful = true; // Assume success initially

    String itemid = bbean.getItemid();
    
    // Handle null or empty input string
    if (itemid == null || itemid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Item Name with null or empty ID string. Returning false.");
        return false;
    }

    // Split the comma-separated string into individual IDs
    String[] idsToDelete = itemid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }
        GstBillingBean currentDeleteBean = new GstBillingBean();
        currentDeleteBean.setItemid(trimmedId); // Set the ID for the current deletion attempt
        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = dao.deleteItemNameDetails(currentDeleteBean);

        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for Item Name ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete Item Name with ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; // If even one deletion fails, the overall operation is not fully successful
        }
    }

    return allDeletionsSuccessful; // Return overall status
}

public boolean deleteDummyItemNameDetails(GstBillingBean bbean)
{
	boolean allDeletionsSuccessful = true; // Assume success initially

    String itemid = bbean.getItemid();
    
    // Handle null or empty input string
    if (itemid == null || itemid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Item Name with null or empty ID string. Returning false.");
        return false;
    }

    // Split the comma-separated string into individual IDs
    String[] idsToDelete = itemid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }
        GstBillingBean currentDeleteBean = new GstBillingBean();
        currentDeleteBean.setItemid(trimmedId); // Set the ID for the current deletion attempt
        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = dao.deleteDummyItemNameDetails(currentDeleteBean);

        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for Item Name ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete Item Name with ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; // If even one deletion fails, the overall operation is not fully successful
        }
    }

    return allDeletionsSuccessful; // Return overall status
}

public boolean deleteQuotationItemNameDetails(GstBillingBean bbean) {
    // null check
    if (bbean == null) {
        log.warn("Service: delete called with null bean.");
        return false;
    }

    // ================================
    // 1) NEW SINGLE DELETE FLOW
    // ================================
    String source = bbean.getSource();     // "Q" or "D"
    String recordId = bbean.getRecordId(); // quotaid

    if (source != null && !source.trim().isEmpty() &&
        recordId != null && !recordId.trim().isEmpty()) {

        log.debug("Service: Single delete. source=" + source + ", recordId=" + recordId);

        // Very simple: call the simple DAO we created
        try {
            return dao.deleteQuotationItem(source.trim(), recordId.trim());
        } catch (Exception e) {
            log.error("Service: Error in single delete: " + e.getMessage(), e);
            return false;
        }
    }

    // ================================
    // 2) LEGACY BULK DELETE FLOW (UNCHANGED)
    // ================================
    boolean allDeletionsSuccessful = true;

    String itemid = bbean.getItemid();

    if (itemid == null || itemid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete with empty itemid in bulk mode.");
        return false;
    }

    String[] idsToDelete = itemid.split(",");

    for (String id : idsToDelete) {
        String trimmedId = id.trim();
        if (trimmedId.isEmpty()) {
            log.warn("Service: Skipping empty ID in comma list.");
            continue;
        }

        GstBillingBean currentDeleteBean = new GstBillingBean();
        currentDeleteBean.setItemid(trimmedId); // old code uses itemid

        try {
            boolean ok = dao.deleteQuotationItemNameDetails(currentDeleteBean);
            if (!ok) {
                allDeletionsSuccessful = false;
                log.warn("Service: DAO failed to delete itemid=" + trimmedId);
            } else {
                log.info("Service: Deleted itemid=" + trimmedId);
            }
        } catch (Exception e) {
            log.error("Service: Exception deleting itemid=" + trimmedId, e);
            allDeletionsSuccessful = false;
        }
    }

    return allDeletionsSuccessful;
}



public boolean deleteRetailItemNameDetails(GstBillingBean bbean) {
    // null check
    if (bbean == null) {
        log.warn("Service: delete called with null bean.");
        return false;
    }

    // ================================
    // 1) NEW SINGLE DELETE FLOW
    // ================================
    String source = bbean.getSource();     // "Q" or "D"
    String recordId = bbean.getRecordId(); // quotaid

    if (source != null && !source.trim().isEmpty() &&
        recordId != null && !recordId.trim().isEmpty()) {

        log.debug("Service: Single delete. source=" + source + ", recordId=" + recordId);

        // Very simple: call the simple DAO we created
        try {
            return dao.deleteRetailItem(source.trim(), recordId.trim());
        } catch (Exception e) {
            log.error("Service: Error in single delete: " + e.getMessage(), e);
            return false;
        }
    }

    // ================================
    // 2) LEGACY BULK DELETE FLOW (UNCHANGED)
    // ================================
    boolean allDeletionsSuccessful = true;

    String itemid = bbean.getItemid();

    if (itemid == null || itemid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete with empty itemid in bulk mode.");
        return false;
    }

    String[] idsToDelete = itemid.split(",");

    for (String id : idsToDelete) {
        String trimmedId = id.trim();
        if (trimmedId.isEmpty()) {
            log.warn("Service: Skipping empty ID in comma list.");
            continue;
        }

        GstBillingBean currentDeleteBean = new GstBillingBean();
        currentDeleteBean.setItemid(trimmedId); // old code uses itemid

        try {
            boolean ok = dao.deleteRetailItemNameDetails(currentDeleteBean);
            if (!ok) {
                allDeletionsSuccessful = false;
                log.warn("Service: DAO failed to delete itemid=" + trimmedId);
            } else {
                log.info("Service: Deleted itemid=" + trimmedId);
            }
        } catch (Exception e) {
            log.error("Service: Exception deleting itemid=" + trimmedId, e);
            allDeletionsSuccessful = false;
        }
    }

    return allDeletionsSuccessful;
}


public boolean deleteCustomerAddedItemNameDetails(GstBillingBean bbean) {
    // null check
    if (bbean == null) {
        log.warn("Service: delete called with null bean.");
        return false;
    }

    // ================================
    // 1) NEW SINGLE DELETE FLOW
    // ================================
    String source = bbean.getSource();     // "Q" or "D"
    String recordId = bbean.getRecordId(); // quotaid

    if (source != null && !source.trim().isEmpty() &&
        recordId != null && !recordId.trim().isEmpty()) {

        log.debug("Service: Single delete. source=" + source + ", recordId=" + recordId);

        // Very simple: call the simple DAO we created
        try {
            return dao.deleteCustomerAddedItemNameDetails(source.trim(), recordId.trim());
        } catch (Exception e) {
            log.error("Service: Error in single delete: " + e.getMessage(), e);
            return false;
        }
    }

    // ================================
    // 2) LEGACY BULK DELETE FLOW (UNCHANGED)
    // ================================
    boolean allDeletionsSuccessful = true;

    String itemid = bbean.getItemid();

    if (itemid == null || itemid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete with empty itemid in bulk mode.");
        return false;
    }

    String[] idsToDelete = itemid.split(",");

    for (String id : idsToDelete) {
        String trimmedId = id.trim();
        if (trimmedId.isEmpty()) {
            log.warn("Service: Skipping empty ID in comma list.");
            continue;
        }

        GstBillingBean currentDeleteBean = new GstBillingBean();
        currentDeleteBean.setItemid(trimmedId); // old code uses itemid

        try {
            boolean ok = dao.deleteRetailItemNameDetails(currentDeleteBean);
            if (!ok) {
                allDeletionsSuccessful = false;
                log.warn("Service: DAO failed to delete itemid=" + trimmedId);
            } else {
                log.info("Service: Deleted itemid=" + trimmedId);
            }
        } catch (Exception e) {
            log.error("Service: Exception deleting itemid=" + trimmedId, e);
            allDeletionsSuccessful = false;
        }
    }

    return allDeletionsSuccessful;
}

public boolean deleteCustomerAddedItems(GstBillingBean bbean) {
    // null check
    if (bbean == null) {
        log.warn("Service: delete called with null bean.");
        return false;
    }

    // ================================
    // 1) NEW SINGLE DELETE FLOW
    // ================================
    //String source = bbean.getSource();     // "Q" or "D"
    String recordId = bbean.getRecordId(); // quotaid

    if (recordId != null && !recordId.trim().isEmpty()) {

        log.debug("Service: Single delete. recordId=" + recordId);

        // Very simple: call the simple DAO we created
        try {
            return dao.deleteCustomerAddedItems(recordId.trim());
        } catch (Exception e) {
            log.error("Service: Error in single delete: " + e.getMessage(), e);
            return false;
        }
    }

    // ================================
    // 2) LEGACY BULK DELETE FLOW (UNCHANGED)
    // ================================
    boolean allDeletionsSuccessful = true;

    String itemid = bbean.getItemid();

    if (itemid == null || itemid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete with empty itemid in bulk mode.");
        return false;
    }

    String[] idsToDelete = itemid.split(",");

    for (String id : idsToDelete) {
        String trimmedId = id.trim();
        if (trimmedId.isEmpty()) {
            log.warn("Service: Skipping empty ID in comma list.");
            continue;
        }

        GstBillingBean currentDeleteBean = new GstBillingBean();
        currentDeleteBean.setItemid(trimmedId); // old code uses itemid

        try {
            boolean ok = dao.deleteRetailItemNameDetails(currentDeleteBean);
            if (!ok) {
                allDeletionsSuccessful = false;
                log.warn("Service: DAO failed to delete itemid=" + trimmedId);
            } else {
                log.info("Service: Deleted itemid=" + trimmedId);
            }
        } catch (Exception e) {
            log.error("Service: Exception deleting itemid=" + trimmedId, e);
            allDeletionsSuccessful = false;
        }
    }

    return allDeletionsSuccessful;
}

public boolean deletePermaQuotationItemNameDetails(GstBillingBean bbean)
{
	boolean allDeletionsSuccessful = true; // Assume success initially

    String itemid = bbean.getBillno();
    
    // Handle null or empty input string
    if (itemid == null || itemid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Item Name with null or empty ID string. Returning false.");
        return false;
    }

    // Split the comma-separated string into individual IDs
    String[] idsToDelete = itemid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }
        GstBillingBean currentDeleteBean = new GstBillingBean();
        currentDeleteBean.setBillno(trimmedId); // Set the ID for the current deletion attempt
        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = dao.deletePermaQuotationItemNameDetails(currentDeleteBean);

        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for Item Name ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete Item Name with ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; // If even one deletion fails, the overall operation is not fully successful
        }
    }

    return allDeletionsSuccessful; // Return overall status
}

public boolean deletePermaRetailItemNameDetails(GstBillingBean bbean)
{
	boolean allDeletionsSuccessful = true; // Assume success initially

    String itemid = bbean.getBillno();
    
    // Handle null or empty input string
    if (itemid == null || itemid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Item Name with null or empty ID string. Returning false.");
        return false;
    }

    // Split the comma-separated string into individual IDs
    String[] idsToDelete = itemid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }
        GstBillingBean currentDeleteBean = new GstBillingBean();
        currentDeleteBean.setBillno(trimmedId); // Set the ID for the current deletion attempt
        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = dao.deletePermaRetailItemNameDetails(currentDeleteBean);

        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for Item Name ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete Item Name with ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; // If even one deletion fails, the overall operation is not fully successful
        }
    }

    return allDeletionsSuccessful; // Return overall status
}

public MoveResult moveBills(List<Integer> billIds) throws ServiceException {
    MoveResult result = null;

    try {
        if (billIds == null || billIds.isEmpty()) {
            log.warn("Service layer: Empty or null bill ID list passed to moveBills()");
            return MoveResult.failure("No Bill IDs provided for move.");
        }

        log.info("Service layer: Moving GST Bill IDs: " + billIds);

        // Call DAO
        result = dao.moveBills(billIds);

        if (result.isSuccess()) {
            log.info("Service layer: Successfully moved " + result.getMovedRows()
                    + " rows. Generated Bill No: " + result.getBillNo());
        } else {
            log.warn("Service layer: Move operation failed. Message: " + result.getMessage());
        }

    } catch (DaoException e) {
        log.error("DAO Exception occurred while moving bills: " + e.getMessage(), e);

        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                log.warn("Constraint violation detected while moving GST bills.", sqlEx);
            } else {
                log.error("SQL error while moving GST bills.", sqlEx);
            }
        }
        throw new ServiceException("Error in Service layer while moving GST bills", e);

    } catch (Exception ex) {
        log.error("Unexpected error in Service layer while moving GST bills.", ex);
        throw new ServiceException("Unexpected error during bill move operation", ex);
    }

    return result;
}

public GstBillingBean createQuotationItem(GstBillingBean bb) throws SQLException{
    // Use a single try-catch block to handle all potential issues
    try {
        // 1. Validate input
        if (bb == null || bb.getItemid() == null || bb.getItemid().isEmpty() ) {
            // logger.error("Attempted to create base class with null or empty name.");
            log.error("Error: Item is empty."); // Placeholder for logger
            return null; // Indicate failure
        }

        String itemid = bb.getItemid();
       
        
        // 2. Check for existence (business rule)
        // This method now also handles its own exceptions and returns false on error
        if (doesQuotationItemExist(itemid)) {
            // logger.warn("Attempted to create duplicate base class: {}", className);
            log.error("Warning: Item --> '" + itemid + "' already exists."); // Placeholder
            return null; // Indicate failure due to duplicate
        }

        // 3. Delegate to DAO for actual creation
        GstBillingBean createdBean = dao.createQuotation(bb);
        log.info("Info: Successfully created Item name --> "+createdBean.getItemid()); // Placeholder
        return createdBean;

    }catch (Exception e) { // Catch any exception that might occur (from DAO, or unexpected)
        // Log the error for debugging and monitoring
        // logger.error("An unexpected error occurred while creating base class.", e);
        log.error("Critical Error: An unexpected error occurred while creating Item Name : " + e.getMessage()); // Placeholder
        return null; // Indicate general failure
    }
}

public GstBillingBean createDummyItemQuotationItem(GstBillingBean bb) throws SQLException{
    // Use a single try-catch block to handle all potential issues
    try {
        // 1. Validate input
        if (bb == null ) {
            // logger.error("Attempted to create base class with null or empty name.");
            log.error("Error: Item name is empty."); // Placeholder for logger
            return null; // Indicate failure
        }


        // 3. Delegate to DAO for actual creation
        GstBillingBean createdBean = dao.createDummyItemQuotation(bb);
        log.info("Info: Successfully created Item name --> "+createdBean.getItemname()); // Placeholder
        return createdBean;

    }catch (Exception e) { // Catch any exception that might occur (from DAO, or unexpected)
        // Log the error for debugging and monitoring
        // logger.error("An unexpected error occurred while creating base class.", e);
        log.error("Critical Error: An unexpected error occurred while creating Item Name : " + e.getMessage()); // Placeholder
        return null; // Indicate general failure
    }
}

public boolean doesQuotationItemExist(String itemid) {
    // Basic validation for the input name for the check
	GstBillingBean b=new GstBillingBean();
	b.setItemid(itemid);
	
	GstBillingBean matchingCategories=null;
	
    try {
       
    	matchingCategories= dao.getQuotation(b);
       
    } catch (Exception e) {
       
        log.error("Error: Failed to check Item existence for '" + itemid + "': " + e.getMessage()); // Placeholder
       
        return false; // Cannot confirm existence due to error, so treat as not existing for this check
                      // (or you might throw a runtime exception if this is a critical failure)
    }
    return matchingCategories != null && !matchingCategories.equals("");
}
public MoveResult moveQuotationBills(List<Integer> billIds) throws ServiceException {
    MoveResult result = null;

    try {
        if (billIds == null || billIds.isEmpty()) {
            log.warn("Service layer: Empty or null bill ID list passed to moveBills()");
            return MoveResult.failure("No Bill IDs provided for move.");
        }

        log.info("Service layer: Moving GST Bill IDs: " + billIds);

        // Call DAO
        result = dao.moveQuotationBills(billIds);

        if (result.isSuccess()) {
            log.info("Service layer: Successfully moved " + result.getMovedRows()
                    + " rows. Generated Bill No: " + result.getBillNo());
        } else {
            log.warn("Service layer: Move operation failed. Message: " + result.getMessage());
        }

    } catch (DaoException e) {
        log.error("DAO Exception occurred while moving bills: " + e.getMessage(), e);

        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                log.warn("Constraint violation detected while moving GST bills.", sqlEx);
            } else {
                log.error("SQL error while moving GST bills.", sqlEx);
            }
        }
        throw new ServiceException("Error in Service layer while moving GST bills", e);

    } catch (Exception ex) {
        log.error("Unexpected error in Service layer while moving GST bills.", ex);
        throw new ServiceException("Unexpected error during bill move operation", ex);
    }

    return result;
}

public GstBillingBean createRetailItem(GstBillingBean bb) throws SQLException{
    // Use a single try-catch block to handle all potential issues
    try {
        // 1. Validate input
        if (bb == null || bb.getItemid() == null || bb.getItemid().isEmpty() ) {
            // logger.error("Attempted to create base class with null or empty name.");
            log.error("Error: Item is empty."); // Placeholder for logger
            return null; // Indicate failure
        }

        String itemid = bb.getItemid();
       
        
        // 2. Check for existence (business rule)
        // This method now also handles its own exceptions and returns false on error
        if (doesRetailItemExist(itemid)) {
            // logger.warn("Attempted to create duplicate base class: {}", className);
            log.error("Warning: Item --> '" + itemid + "' already exists."); // Placeholder
            return null; // Indicate failure due to duplicate
        }

        // 3. Delegate to DAO for actual creation
        GstBillingBean createdBean = dao.createRetail(bb);
        log.info("Info: Successfully created Item name --> "+createdBean.getItemid()); // Placeholder
        return createdBean;

    }catch (Exception e) { // Catch any exception that might occur (from DAO, or unexpected)
        // Log the error for debugging and monitoring
        // logger.error("An unexpected error occurred while creating base class.", e);
        log.error("Critical Error: An unexpected error occurred while creating Item Name : " + e.getMessage()); // Placeholder
        return null; // Indicate general failure
    }
}

public GstBillingBean createCustomerBillItem(GstBillingBean bb) throws SQLException{
    // Use a single try-catch block to handle all potential issues
    try {
        // 1. Validate input
        if (bb == null || bb.getItemid() == null || bb.getItemid().isEmpty() ) {
            // logger.error("Attempted to create base class with null or empty name.");
            log.error("Error: Item is empty."); // Placeholder for logger
            return null; // Indicate failure
        }

        String itemid = bb.getItemid();
       
        
        // 2. Check for existence (business rule)
        // This method now also handles its own exceptions and returns false on error
        if (doesCustomerItemExist(itemid)) {
            // logger.warn("Attempted to create duplicate base class: {}", className);
            log.error("Warning: Item --> '" + itemid + "' already exists."); // Placeholder
            return null; // Indicate failure due to duplicate
        }

        // 3. Delegate to DAO for actual creation
        GstBillingBean createdBean = dao.createCustomerBilling(bb);
        log.info("Info: Successfully created Item name --> "+createdBean.getItemid()); // Placeholder
        return createdBean;

    }catch (Exception e) { // Catch any exception that might occur (from DAO, or unexpected)
        // Log the error for debugging and monitoring
        // logger.error("An unexpected error occurred while creating base class.", e);
        log.error("Critical Error: An unexpected error occurred while creating Item Name : " + e.getMessage()); // Placeholder
        return null; // Indicate general failure
    }
}

public GstBillingBean createCustomerBillItemCustomer(GstBillingBean bb) throws SQLException{
    // Use a single try-catch block to handle all potential issues
    try {
        // 1. Validate input
        if (bb == null || bb.getItemid() == null || bb.getItemid().isEmpty() ) {
            // logger.error("Attempted to create base class with null or empty name.");
            log.error("Error: Item is empty."); // Placeholder for logger
            return null; // Indicate failure
        }

        String itemid = bb.getItemid();
       
        
        // 2. Check for existence (business rule)
        // This method now also handles its own exceptions and returns false on error
        if (doesCustomerItemExist(itemid)) {
            // logger.warn("Attempted to create duplicate base class: {}", className);
            log.error("Warning: Item --> '" + itemid + "' already exists."); // Placeholder
            return null; // Indicate failure due to duplicate
        }

        // 3. Delegate to DAO for actual creation
        GstBillingBean createdBean = dao.createCustomerBillingCustomer(bb);
        log.info("Info: Successfully created Item name --> "+createdBean.getItemid()); // Placeholder
        return createdBean;

    }catch (Exception e) { // Catch any exception that might occur (from DAO, or unexpected)
        // Log the error for debugging and monitoring
        // logger.error("An unexpected error occurred while creating base class.", e);
        log.error("Critical Error: An unexpected error occurred while creating Item Name : " + e.getMessage()); // Placeholder
        return null; // Indicate general failure
    }
}

public GstBillingBean createPermanentRetailItem(GstBillingBean bb) throws SQLException{
    // Use a single try-catch block to handle all potential issues
    try {
        // 1. Validate input
        if (bb == null || bb.getItemid() == null || bb.getItemid().isEmpty() ) {
            // logger.error("Attempted to create base class with null or empty name.");
            log.error("Error: Item is empty."); // Placeholder for logger
            return null; // Indicate failure
        }

        String itemid = bb.getItemid();
        String billno=bb.getBillno();
        
        // 2. Check for existence (business rule)
        // This method now also handles its own exceptions and returns false on error
        if (doesPermanentRetailItemExist(itemid,billno)) {
            // logger.warn("Attempted to create duplicate base class: {}", className);
            log.error("Warning: Item --> '" + itemid + "' already exists."); // Placeholder
            return null; // Indicate failure due to duplicate
        }

        // 3. Delegate to DAO for actual creation
        GstBillingBean createdBean = dao.createPermanentRetail(bb);
        log.info("Info: Successfully created Item name --> "+createdBean.getItemid()); // Placeholder
        return createdBean;

    }catch (Exception e) { // Catch any exception that might occur (from DAO, or unexpected)
        // Log the error for debugging and monitoring
        // logger.error("An unexpected error occurred while creating base class.", e);
        log.error("Critical Error: An unexpected error occurred while creating Item Name : " + e.getMessage()); // Placeholder
        return null; // Indicate general failure
    }
}

public GstBillingBean createCustomerAddedRetailItem(GstBillingBean bb) throws SQLException{
    // Use a single try-catch block to handle all potential issues
    try {
        // 1. Validate input
        if (bb == null || bb.getItemid() == null || bb.getItemid().isEmpty() ) {
            // logger.error("Attempted to create base class with null or empty name.");
            log.error("Error: Item is empty."); // Placeholder for logger
            return null; // Indicate failure
        }

        String itemid = bb.getItemid();
        String billno=bb.getBillno();
        
        // 2. Check for existence (business rule)
        // This method now also handles its own exceptions and returns false on error
        if (doesCustomerItemExist(itemid)) {
            // logger.warn("Attempted to create duplicate base class: {}", className);
            log.error("Warning: Item --> '" + itemid + "' already exists."); // Placeholder
            return null; // Indicate failure due to duplicate
        }

        // 3. Delegate to DAO for actual creation
        GstBillingBean createdBean = dao.createCustomerAddedRetailBillDetails(bb);
        log.info("Info: Successfully created Item name --> "+createdBean.getItemid()); // Placeholder
        return createdBean;

    }catch (Exception e) { // Catch any exception that might occur (from DAO, or unexpected)
        // Log the error for debugging and monitoring
        // logger.error("An unexpected error occurred while creating base class.", e);
        log.error("Critical Error: An unexpected error occurred while creating Item Name : " + e.getMessage()); // Placeholder
        return null; // Indicate general failure
    }
}


public GstBillingBean createPermanentQuotationItem(GstBillingBean bb) throws SQLException{
    // Use a single try-catch block to handle all potential issues
    try {
        // 1. Validate input
        if (bb == null || bb.getItemid() == null || bb.getItemid().isEmpty() ) {
            // logger.error("Attempted to create base class with null or empty name.");
            log.error("Error: Item is empty."); // Placeholder for logger
            return null; // Indicate failure
        }

        String itemid = bb.getItemid();
        String billno=bb.getBillno();
        
        // 2. Check for existence (business rule)
        // This method now also handles its own exceptions and returns false on error
        if (doesPermanentQuotationItemExist(itemid,billno)) {
            // logger.warn("Attempted to create duplicate base class: {}", className);
            log.error("Warning: Item --> '" + itemid + "' already exists."); // Placeholder
            return null; // Indicate failure due to duplicate
        }

        // 3. Delegate to DAO for actual creation
        GstBillingBean createdBean = dao.createPermanentQuotation(bb);
        log.info("Info: Successfully created Item name --> "+createdBean.getItemid()); // Placeholder
        return createdBean;

    }catch (Exception e) { // Catch any exception that might occur (from DAO, or unexpected)
        // Log the error for debugging and monitoring
        // logger.error("An unexpected error occurred while creating base class.", e);
        log.error("Critical Error: An unexpected error occurred while creating Item Name : " + e.getMessage()); // Placeholder
        return null; // Indicate general failure
    }
}



public boolean doesPermanentRetailItemExist(String itemid,String billno) {
    // Basic validation for the input name for the check
	GstBillingBean b=new GstBillingBean();
	b.setItemid(itemid);
	b.setBillno(billno);
	GstBillingBean matchingCategories=null;
	
    try {
       
    	matchingCategories= dao.getPermanentRetail(b);
       
    } catch (Exception e) {
       
        log.error("Error: Failed to check Item existence for '" + itemid + "': " + e.getMessage()); // Placeholder
       
        return false; // Cannot confirm existence due to error, so treat as not existing for this check
                      // (or you might throw a runtime exception if this is a critical failure)
    }
    return matchingCategories != null && !matchingCategories.equals("");
}

public boolean doesPermanentQuotationItemExist(String itemid,String billno) {
    // Basic validation for the input name for the check
	GstBillingBean b=new GstBillingBean();
	b.setItemid(itemid);
	b.setBillno(billno);
	GstBillingBean matchingCategories=null;
	
    try {
       
    	matchingCategories= dao.getPermanentQuotation(b);
       
    } catch (Exception e) {
       
        log.error("Error: Failed to check Item existence for '" + itemid + "': " + e.getMessage()); // Placeholder
       
        return false; // Cannot confirm existence due to error, so treat as not existing for this check
                      // (or you might throw a runtime exception if this is a critical failure)
    }
    return matchingCategories != null && !matchingCategories.equals("");
}

public boolean doesCustomerItemExist(String itemid) {
    // Basic validation for the input name for the check
	GstBillingBean b=new GstBillingBean();
	b.setItemid(itemid);
	
	GstBillingBean matchingCategories=null;
	
    try {
       
    	matchingCategories= dao.getCustomerBillItem(b);
       
    } catch (Exception e) {
       
        log.error("Error: Failed to check Item existence for '" + itemid + "': " + e.getMessage()); // Placeholder
       
        return false; // Cannot confirm existence due to error, so treat as not existing for this check
                      // (or you might throw a runtime exception if this is a critical failure)
    }
    return matchingCategories != null && !matchingCategories.equals("");
}

public boolean doesRetailItemExist(String itemid) {
    // Basic validation for the input name for the check
	GstBillingBean b=new GstBillingBean();
	b.setItemid(itemid);
	
	GstBillingBean matchingCategories=null;
	
    try {
       
    	matchingCategories= dao.getRetail(b);
       
    } catch (Exception e) {
       
        log.error("Error: Failed to check Item existence for '" + itemid + "': " + e.getMessage()); // Placeholder
       
        return false; // Cannot confirm existence due to error, so treat as not existing for this check
                      // (or you might throw a runtime exception if this is a critical failure)
    }
    return matchingCategories != null && !matchingCategories.equals("");
}

public GstBillingBean createDummyItemRetailItem(GstBillingBean bb) throws SQLException{
    // Use a single try-catch block to handle all potential issues
    try {
        // 1. Validate input
        if (bb == null ) {
            // logger.error("Attempted to create base class with null or empty name.");
            log.error("Error: Item name is empty."); // Placeholder for logger
            return null; // Indicate failure
        }


        // 3. Delegate to DAO for actual creation
        GstBillingBean createdBean = dao.createDummyItemRetail(bb);
        log.info("Info: Successfully created Item name --> "+createdBean.getItemname()); // Placeholder
        return createdBean;

    }catch (Exception e) { // Catch any exception that might occur (from DAO, or unexpected)
        // Log the error for debugging and monitoring
        // logger.error("An unexpected error occurred while creating base class.", e);
        log.error("Critical Error: An unexpected error occurred while creating Item Name : " + e.getMessage()); // Placeholder
        return null; // Indicate general failure
    }
}

public GstBillingBean createDummyPermanentRetailItem(GstBillingBean bb) throws SQLException{
    // Use a single try-catch block to handle all potential issues
    try {
        // 1. Validate input
        if (bb == null ) {
            // logger.error("Attempted to create base class with null or empty name.");
            log.error("Error: Item name is empty."); // Placeholder for logger
            return null; // Indicate failure
        }


        // 3. Delegate to DAO for actual creation
        GstBillingBean createdBean = dao.createDummyPermanentRetailItem(bb);
        log.info("Info: Successfully created Item name --> "+createdBean.getItemname()); // Placeholder
        return createdBean;

    }catch (Exception e) { // Catch any exception that might occur (from DAO, or unexpected)
        // Log the error for debugging and monitoring
        // logger.error("An unexpected error occurred while creating base class.", e);
        log.error("Critical Error: An unexpected error occurred while creating Item Name : " + e.getMessage()); // Placeholder
        return null; // Indicate general failure
    }
}

public GstBillingBean createDummyCustomerAddedRetailItem(GstBillingBean bb) throws SQLException{
    // Use a single try-catch block to handle all potential issues
    try {
        // 1. Validate input
        if (bb == null ) {
            // logger.error("Attempted to create base class with null or empty name.");
            log.error("Error: Item name is empty."); // Placeholder for logger
            return null; // Indicate failure
        }


        // 3. Delegate to DAO for actual creation
        GstBillingBean createdBean = dao.createDummyCustomerAddedRetailItem(bb);
        log.info("Info: Successfully created Item name --> "+createdBean.getItemname()); // Placeholder
        return createdBean;

    }catch (Exception e) { // Catch any exception that might occur (from DAO, or unexpected)
        // Log the error for debugging and monitoring
        // logger.error("An unexpected error occurred while creating base class.", e);
        log.error("Critical Error: An unexpected error occurred while creating Item Name : " + e.getMessage()); // Placeholder
        return null; // Indicate general failure
    }
}

public GstBillingBean createDummyPermanentQuotationItem(GstBillingBean bb) throws SQLException{
    // Use a single try-catch block to handle all potential issues
    try {
        // 1. Validate input
        if (bb == null ) {
            // logger.error("Attempted to create base class with null or empty name.");
            log.error("Error: Item name is empty."); // Placeholder for logger
            return null; // Indicate failure
        }


        // 3. Delegate to DAO for actual creation
        GstBillingBean createdBean = dao.createDummyPermanentQuotationItem(bb);
        log.info("Info: Successfully created Item name --> "+createdBean.getItemname()); // Placeholder
        return createdBean;

    }catch (Exception e) { // Catch any exception that might occur (from DAO, or unexpected)
        // Log the error for debugging and monitoring
        // logger.error("An unexpected error occurred while creating base class.", e);
        log.error("Critical Error: An unexpected error occurred while creating Item Name : " + e.getMessage()); // Placeholder
        return null; // Indicate general failure
    }
}

public MoveResult moveRetailBills(List<Integer> billIds) throws ServiceException {
    MoveResult result = null;

    try {
        if (billIds == null || billIds.isEmpty()) {
            log.warn("Service layer: Empty or null bill ID list passed to moveBills()");
            return MoveResult.failure("No Bill IDs provided for move.");
        }

        log.info("Service layer: Moving GST Bill IDs: " + billIds);

        // Call DAO
        result = dao.moveRetailNewBills(billIds);

        if (result.isSuccess()) {
            log.info("Service layer: Successfully moved " + result.getMovedRows()
                    + " rows. Generated Bill No: " + result.getBillNo());
        } else {
            log.warn("Service layer: Move operation failed. Message: " + result.getMessage());
        }

    } catch (DaoException e) {
        log.error("DAO Exception occurred while moving bills: " + e.getMessage(), e);

        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                log.warn("Constraint violation detected while moving GST bills.", sqlEx);
            } else {
                log.error("SQL error while moving GST bills.", sqlEx);
            }
        }
        throw new ServiceException("Error in Service layer while moving GST bills", e);

    } catch (Exception ex) {
        log.error("Unexpected error in Service layer while moving GST bills.", ex);
        throw new ServiceException("Unexpected error during bill move operation", ex);
    }

    return result;
}

public MoveResult moveCustomerAddedRetailBills(List<Integer> billIds) throws ServiceException {
    MoveResult result = null;

    try {
        if (billIds == null || billIds.isEmpty()) {
            log.warn("Service layer: Empty or null bill ID list passed to moveBills()");
            return MoveResult.failure("No Bill IDs provided for move.");
        }

        log.info("Service layer: Moving GST Bill IDs: " + billIds);

        // Call DAO
        result = dao.moveCustomerAddedRetailBills(billIds);

        if (result.isSuccess()) {
            log.info("Service layer: Successfully moved " + result.getMovedRows()
                    + " rows. Generated Bill No: " + result.getBillNo());
        } else {
            log.warn("Service layer: Move operation failed. Message: " + result.getMessage());
        }

    } catch (DaoException e) {
        log.error("DAO Exception occurred while moving bills: " + e.getMessage(), e);

        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                log.warn("Constraint violation detected while moving GST bills.", sqlEx);
            } else {
                log.error("SQL error while moving GST bills.", sqlEx);
            }
        }
        throw new ServiceException("Error in Service layer while moving GST bills", e);

    } catch (Exception ex) {
        log.error("Unexpected error in Service layer while moving GST bills.", ex);
        throw new ServiceException("Unexpected error during bill move operation", ex);
    }

    return result;
}


public GstBillingBean getNextRetailBillId()
{
	
	
	return dao.getNextRetailBillId();
}

public boolean updateRetailBillDate(GstBillingBean bb)throws ServiceException {
	
    boolean updateResult = false;
    try {
        updateResult = dao.updateRetailBillDate(bb);

        if (updateResult) {
            log.info("Service layer: Category details for updated successfully.");
        } else {
            log.warn("Service layer: Category with id '" + bb.getDatevalue() + "' not found for update.");
            log.error("Category with ID " + bb.getDatevalue() + " not found for update.");
            // Handle as needed: maybe return false or log as shown
        }

    } catch (DaoException e) {
        log.error("Service layer: DAO error occurred for Category " + bb.getDatevalue(), e);

        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Category: " + bb.getDatevalue(), sqlEx);
                log.error("A Category with this unique detail already exists. Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Category update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Category update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating category for cat id: " + bb.getDatevalue(), ex);
    }

    return updateResult;
}

public boolean updateQuotationBillDate(GstBillingBean bb)throws ServiceException {
	
    boolean updateResult = false;
    try {
        updateResult = dao.updateQuotationBillDate(bb);

        if (updateResult) {
            log.info("Service layer: Category details for updated successfully.");
        } else {
            log.warn("Service layer: Category with id '" + bb.getDatevalue() + "' not found for update.");
            log.error("Category with ID " + bb.getDatevalue() + " not found for update.");
            // Handle as needed: maybe return false or log as shown
        }

    } catch (DaoException e) {
        log.error("Service layer: DAO error occurred for Category " + bb.getDatevalue(), e);

        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Category: " + bb.getDatevalue(), sqlEx);
                log.error("A Category with this unique detail already exists. Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Category update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Category update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating category for cat id: " + bb.getDatevalue(), ex);
    }

    return updateResult;
}

public List<GstBillingBean> getRetailBillItemsDetails(GstBillingBean bean)
{
		
	return dao.getRetailBillItemsDetails(bean);
			
}

public List<GstBillingBean> getRetailBillandExtraAmountItemsDetails(GstBillingBean bean)
{
		
	return dao.getRetailBillandExtraAmountItemsDetails(bean);
			
}

public boolean deletePermanentRetailItemAndAdjustGrand(String source, String record) {
    if (source == null || source.isEmpty()) return false;
    if (record == null || record.isEmpty()) return false;

    return dao.deletePermanentRetailItemAndAdjustGrand(source, record);
}

public boolean deletePermanentQuotationItemAndAdjustGrand(String source, String record) {
    if (source == null || source.isEmpty()) return false;
    if (record == null || record.isEmpty()) return false;

    return dao.deletePermanentQuotationItemAndAdjustGrand(source, record);
}
public BulkResult performBulkUpdate(List<UpdateRow> customerUpdates, List<UpdateRow> dummyUpdates) {
    BulkResult out = new BulkResult();
    try (Connection conn = new DbCon().getconnection()) {
        try {
            conn.setAutoCommit(false);

            int updatedCustomer = dao.batchUpdateCustomer(conn, customerUpdates);
            int updatedDummy = dao.batchUpdateDummy(conn, dummyUpdates);

            conn.commit();

            out.success = true;
            out.updatedCustomer = updatedCustomer;
            out.updatedDummy = updatedDummy;
            out.message = "OK";
        } catch (SQLException sqle) {
            try { conn.rollback(); } catch (SQLException ex) { /* log rollback error */ }
            out.success = false;
            out.message = "DB error: " + sqle.getMessage();
        }
    } catch (SQLException e) {
        out.success = false;
        out.message = "Connection error: " + e.getMessage();
    }
    return out;
}
}

