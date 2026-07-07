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


public List<QuotationPreparationBean> getQuotationItemProperties(String qupreid) {
    return bd.getQuotationItemProperties(qupreid);
}

public boolean updateQuotationPreparationItemProp(QuotationPreparationBean bb) {

    boolean updateResult = false;

    try {

        updateResult = bd.updateQuotationPreparationItemProp(bb);

        if (updateResult) {

            log.info("Service layer: Quotation Preparation Item Properties updated successfully.");

        } else {

            log.warn("Service layer: Failed to update Quotation Preparation Item Properties.");

        }

    } catch (DatabaseConnectionException e) {

        log.error("Service layer: DAO error occurred while updating Quotation Preparation Item Properties.", e);

        Throwable cause = e.getCause();

        if (cause instanceof SQLException) {

            SQLException sqlEx = (SQLException) cause;

            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {

                log.warn("Duplicate or integrity constraint violation.", sqlEx);

            } else {

                log.error("SQL error occurred while updating Quotation Preparation Item Properties.", sqlEx);

            }

        } else {

            log.error("Internal application error while updating Quotation Preparation Item Properties.", e);

        }

    } catch (Exception ex) {

        log.error("Unexpected error while updating Quotation Preparation Item Properties.", ex);

    }

    return updateResult;
}
//Delete Quotation Preparation
public boolean deleteQuotationPreparation(QuotationPreparationBean bbean) {

 boolean allDeletionsSuccessful = true;

 String qupreid = bbean.getQupreid();

 // Validate input
 if (qupreid == null || qupreid.trim().isEmpty()) {

     log.warn("Service: Attempt to delete Quotation Preparation with null or empty ID. Returning false.");

     return false;
 }

 // Support single or multiple IDs
 String[] idsToDelete = qupreid.split(",");

 for (String id : idsToDelete) {

     String trimmedId = id.trim();

     if (trimmedId.isEmpty()) {

         log.warn("Service: Encountered an empty ID. Skipping.");
         continue;
     }

     QuotationPreparationBean currentDeleteBean = new QuotationPreparationBean();

     currentDeleteBean.setQupreid(trimmedId);

     boolean currentDeletionStatus = false;

     try {

         currentDeletionStatus = bd.deleteQuotationPreparation(currentDeleteBean);

         if (currentDeletionStatus) {

             log.info("Service: Successfully deleted Quotation Preparation. ID: {}", trimmedId);

         } else {

             log.warn("Service: Failed to delete Quotation Preparation. ID: {}", trimmedId);

             allDeletionsSuccessful = false;
         }

     } catch (DatabaseConnectionException e) {

         log.error("Service: Database error while deleting Quotation Preparation. ID: {}", trimmedId, e);

         allDeletionsSuccessful = false;

     } catch (Exception e) {

         log.error("Service: Unexpected error while deleting Quotation Preparation. ID: {}", trimmedId, e);

         allDeletionsSuccessful = false;
     }
 }

 return allDeletionsSuccessful;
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