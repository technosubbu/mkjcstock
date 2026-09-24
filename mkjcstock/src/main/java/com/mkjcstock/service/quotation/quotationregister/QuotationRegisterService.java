package com.mkjcstock.service.quotation.quotationregister;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.quotation.register.QuotationRegisterBean;
import com.mkjcstock.dao.quotation.quotationregister.QuotationRegisterDao;

import com.mkjcstock.exception.DatabaseConnectionException;

public class QuotationRegisterService {
	
	final static Logger log = LogManager.getLogger(QuotationRegisterService.class);
	QuotationRegisterDao bd;

public QuotationRegisterService(){
	bd=new QuotationRegisterDao();
}

public QuotationRegisterBean createNewQuotation(QuotationRegisterBean bb)throws SQLException
{
	try {
        if (bb == null || bb.getQuotationno() == null || bb.getQuotationno().isEmpty()) {
            log.error("Error: Quotation Register cannot be null or empty."); 
            return null;
        }
        String quoteno = bb.getQuotationno();
        String depid=bb.getDepid();
        if (isQuotationAvailable(quoteno,depid)) {
            log.error("Warning: Quotation Number = '" + quoteno + "' already exists.");
            return null; 
        }
        QuotationRegisterBean createdBean = bd.createQuotation(bb);
        log.info("Info: Successfully submitted quotation: " + createdBean.getQureid()); 
        return createdBean;
    	}catch (Exception e) { 
        log.error("Critical Error: An unexpected error occurred while "
        		+ "creating user name: " + e.getMessage()); 
        return null; 
    }
}

public boolean isQuotationAvailable(String quoteno,String depid) {
    
    if (quoteno == null || quoteno.isEmpty() || depid==null || depid.isEmpty()) {
        log.error("Warning: Attempted to check existence with null or "
        		+ "empty Quotation Number."); 
        return false;
    }
    try {
    	QuotationRegisterBean b = bd.getQuotationNumber(quoteno,depid);
        return b != null; 
    } catch (Exception e) {
        log.error("Error: Failed to check Quotation Number "
        		+ "existence for '" + quoteno + " and depid:"+ depid + e.getMessage());       
        return false; 
    }
}

public List<QuotationRegisterBean> getAllQuotationNumberlist(QuotationRegisterBean bbean)
{
	return bd.getAllQuotationNumberlist(bbean);
}

public List<QuotationRegisterBean> getAllQuotationRegisterDetailslist(QuotationRegisterBean bbean)
{
	return bd.getAllQuotationRegisterDetailslist(bbean);
}

public Map<String, Long> getQuotationStatusCounts() {
    return bd.getQuotationStatusCounts();
}

public boolean updateQuotationDetails(QuotationRegisterBean bb) {
    boolean updateResult = false;
    try {
    	updateResult = bd.updateQuotationDetails(bb);
        if (updateResult) {
        	
            log.info("Service layer: Quotation Register details for updated successfully.");
        } else {
            log.warn("Service layer: Quotation Register with id '" + bb.getQureid()+ "' "
            		+ "not found for update.");
            log.error("Stock Quotation Register with ID " + bb.getQureid() + " not found for update.");
        }
    } catch (DatabaseConnectionException e) {
        log.error("Service layer: DAO error occurred for Quotation Register " + bb.getQureid(), e);

        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Quotation Register : " + bb.getQureid(), sqlEx);
                log.error("A Quotation Register member with this unique detail already exists. "
                		+ "Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Quotation Register update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Quotation Register  update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating "
        		+ "Quotation Register for class id: " + bb.getQureid(), ex);
    }
    return updateResult;
}

//Delete Department Details
public boolean deleteQuotationRegister(QuotationRegisterBean bbean)
{
	boolean allDeletionsSuccessful = true; // Assume success initially
    String qureid = bbean.getQureid();
       
    QuotationRegisterBean beanValue=bd.getQuotationNumberDetails(qureid);
    String filename=beanValue.getFilename();
    String depcode=beanValue.getDepcode();
    // Handle null or empty input string
    if (qureid == null || qureid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Quotation Register with null "
        		+ "or empty ID string. Returning false.");
        return false;
    }

    // Split the comma-separated string into individual IDs
    String[] idsToDelete = qureid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }
        QuotationRegisterBean currentDeleteBean = new QuotationRegisterBean();
        currentDeleteBean.setQureid(trimmedId); 
        currentDeleteBean.setFilename(filename);
        currentDeleteBean.setDepcode(depcode);
        // Set the ID for the current deletion attempt
        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = bd.deleteQuotationRegister(currentDeleteBean);
        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for Quotation ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete Quotation with "
            		+ "ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; 
            // If even one deletion fails, the overall operation is not fully successful
        }
    }
    return allDeletionsSuccessful; // Return overall status
}

public boolean deleteQuotationRegisterUser(QuotationRegisterBean bbean)
{
	boolean allDeletionsSuccessful = true; // Assume success initially
    String qureid = bbean.getQureid();
       
    QuotationRegisterBean beanValue=bd.getQuotationNumberDetails(qureid);
    String filename=beanValue.getFilename();
    String depcode=beanValue.getDepcode();
    // Handle null or empty input string
    if (qureid == null || qureid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Quotation Register with null "
        		+ "or empty ID string. Returning false.");
        return false;
    }

    // Split the comma-separated string into individual IDs
    String[] idsToDelete = qureid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }
        QuotationRegisterBean currentDeleteBean = new QuotationRegisterBean();
        currentDeleteBean.setQureid(trimmedId); 
        currentDeleteBean.setFilename(filename);
        currentDeleteBean.setDepcode(depcode);
        // Set the ID for the current deletion attempt
        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = bd.deleteQuotationRegisterUser(currentDeleteBean);
        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for Quotation ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete Quotation with "
            		+ "ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; 
            // If even one deletion fails, the overall operation is not fully successful
        }
    }
    return allDeletionsSuccessful; // Return overall status
}


public QuotationRegisterBean getQuoteIncre(QuotationRegisterBean bbean)
{
	return bd.getQuoteIncre(bbean);
}

public QuotationRegisterBean updateQuotationAttachment(QuotationRegisterBean bb)throws SQLException
{
	String qureid=bb.getQureid();
	QuotationRegisterBean beanValue=bd.getQuotationNumberDetails(qureid);
    
    String depcode=beanValue.getDepcode();
    
	bb.setOldfilename(beanValue.getFilename());
	bb.setDepcode(depcode);
	try {
        if (bb == null || bb.getQureid() == null || bb.getFilename().isEmpty()) {
            log.error("Error: Quotation Register cannot be null or empty."); 
            return null;
        }
        QuotationRegisterBean createdBean = bd.updateQuotationAttachment(bb);
        log.info("Info: Successfully submitted quotation: " + createdBean.getQureid()); 
        return createdBean;

    }catch (Exception e) { 
        log.error("Critical Error: An unexpected error occurred while "
        		+ "creating user name: " + e.getMessage()); 
        return null; 
    }
}

public boolean updateQuoteStatus(QuotationRegisterBean bb) {
    boolean updateResult = false;
    try {
    	updateResult = bd.updateQuotationStatusDetails(bb);
        if (updateResult) {
        	
            log.info("Service layer: Quotation Register details for updated successfully.");
        } else {
            log.warn("Service layer: Quotation Register with id '" + bb.getQureid()+ "' "
            		+ "not found for update.");
            log.error("Stock Quotation Register with ID " + bb.getQureid() + " not found for update.");
        }
    } catch (DatabaseConnectionException e) {
        log.error("Service layer: DAO error occurred for Quotation Register " + bb.getQureid(), e);

        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Quotation Register : " + bb.getQureid(), sqlEx);
                log.error("A Quotation Register member with this unique detail already exists. "
                		+ "Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Quotation Register update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Quotation Register  update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating "
        		+ "Quotation Register for class id: " + bb.getQureid(), ex);
    }
    return updateResult;
}

}