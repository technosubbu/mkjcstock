package com.mkjcstock.service.quotation.quoteprep;

import java.sql.SQLException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean;
import com.mkjcstock.dao.quotation.quoatepreparation.QuotationPreparationDao;
import com.mkjcstock.exception.DatabaseConnectionException;

public class QuotationPreparationService {
	
	final static Logger log = LogManager.getLogger(QuotationPreparationService.class);
	QuotationPreparationDao bd;

public QuotationPreparationService(){
	bd=new QuotationPreparationDao();
}

public List<QuotationPreparationBean> createNewPreparationBatch(List<QuotationPreparationBean> beanList) throws SQLException {
    if (beanList == null || beanList.isEmpty()) {
        log.error("Error: Quotation Preparation list cannot be null or empty."); 
        return null;
    }
    // Pure passthrough to the DAO layer
    QuotationPreparationDao bd = new QuotationPreparationDao(); 
    return bd.createPreparationBatch(beanList);
}

public List<QuotationPreparationBean> getAllQuotePreparationNumberlist(QuotationPreparationBean bbean)
{
	return bd.getAllQuotePreparationNumberlist(bbean);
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

public boolean updateQuotationPreparationItem(QuotationPreparationBean bb) {

    boolean updateResult = false;

    try {

        updateResult = bd.updateQuotationPreparationItem(bb);

        if (updateResult) {

            log.info("Service layer: Quotation Preparation item updated successfully.");

        } else {

            log.warn("Service layer: Quotation Preparation item with ID '" + bb.getQupreid()
                    + "' not found for update.");

            log.error("Quotation Preparation item with ID " + bb.getQupreid()
                    + " not found for update.");
        }

    } catch (DatabaseConnectionException e) {

        log.error("Service layer: DAO error occurred while updating Quotation Preparation item ID: "
                + bb.getQupreid(), e);

        Throwable cause = e.getCause();

        if (cause instanceof SQLException) {

            SQLException sqlEx = (SQLException) cause;

            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {

                log.warn("Integrity constraint violation while updating Quotation Preparation item ID: "
                        + bb.getQupreid(), sqlEx);

            } else {

                log.error("A SQL error occurred during Quotation Preparation item update.", sqlEx);
            }

        } else {

            log.error("An internal application error occurred during Quotation Preparation item update.", e);
        }

    } catch (Exception ex) {

        log.error("Unexpected error in service while updating Quotation Preparation item ID: "
                + bb.getQupreid(), ex);
    }

    return updateResult;
}

}