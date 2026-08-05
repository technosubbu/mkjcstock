package com.mkjcstock.service.general.accounts.settings;

import java.sql.Connection;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.accounts.settings.IncomExpendSettingsBean;
import com.mkjcstock.bean.invoice.InvoiceSerialNoBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;
import com.mkjcstock.dao.general.accounts.settings.IncomdExpenSettings;
import com.mkjcstock.exception.DatabaseConnectionException;

public class IncExpenSettngsService {
	final static Logger log = LogManager.getLogger(IncExpenSettngsService.class);
	IncomdExpenSettings oDao;
	private DBConnection db = new DBConnection();
public IncExpenSettngsService(){
	oDao=new IncomdExpenSettings();
}
public IncomExpendSettingsBean addInvandExpenseDetails(IncomExpendSettingsBean bb) throws Exception {
    Connection con = null;
    try {
        log.info("IncExpenSettngsService : Income and Expense Details Maintained has been started");
        if (bb == null) {
            throw new IllegalArgumentException("Income and Expense details is empty.");
        }
        con = db.getconnection();
        TransactionManager.begin(con);
        // Check whether inexid already exists
        IncomExpendSettingsBean existingBean = oDao.getIncomeExpenseDetl(con, bb);
        if (existingBean != null) {
            log.info("Income and Expense already exists. Income and Expense  ID : {}", existingBean.getInexid());
            // Return existing inexid ID
            bb.setInexid(existingBean.getInexid());
            TransactionManager.commit(con);
            return bb;
        }
        // Insert new inexid
        IncomExpendSettingsBean result = oDao.addIncomeExpenseDetails(con, bb);
        if (result == null || result.getInexid() == null) {
            TransactionManager.rollback(con);
            throw new RuntimeException("Failed to create inexid record.");
        }
        TransactionManager.commit(con);
        log.info("Inexid created successfully. inexid : {}", result.getInexid());
        return result;
    } catch (Exception e) {
        log.error("Exception in create inexid details", e);
        TransactionManager.rollback(con);
        throw e;
    } finally {
        TransactionManager.end(con);
        db.closeConnection(con);
        log.info("IncExpenSettngsService : inexid Details completed");
    }
}

public List<IncomExpendSettingsBean> getAllAccountTypeList(IncomExpendSettingsBean bb) {
    Connection con = null;
   try {
	   log.info("IncExpenSettngsService : "
	   		+ "Got Account settings details");
	   if(bb==null) {
		   throw new IllegalArgumentException("Details are empty");
	   }
        con = db.getconnection();
        TransactionManager.begin(con);
        List<IncomExpendSettingsBean> list =
        		oDao.getAllAccountTypeList(con,bb);
        TransactionManager.commit(con);
        return list;
    } catch (Exception e) {
        TransactionManager.rollback(con);
        return null;
    } finally {
        TransactionManager.end(con);
        db.closeConnection(con);
    }
}

public boolean updateIncomandExpenseDetails(IncomExpendSettingsBean bean) {
    Connection con = null;
    
    // Safety check to prevent NullPointerExceptions during initial state logging
    String inexid = (bean != null) ? bean.getInexid() : null;
    

    log.debug("Service starting income and expense details update process. Target INEXID: {}", inexid);

    try {
        con = db.getconnection();
        log.trace("Database connection successfully established for INEXID: {}", inexid);
        
        TransactionManager.begin(con);
        log.trace("Transaction context initiated for INEXID: {}", inexid);
        
        // Pass connection context to the DAO layer
        boolean status = oDao.updateIncomandExpenseDetails(con, bean);
        
        if (status) {
            TransactionManager.commit(con);
            log.info("income and expense details updated and committed successfully. INEXID: {}", inexid);
        } else {
            TransactionManager.rollback(con);
            log.warn("DAO reported zero rows affected. Transaction rolled back. INEXID: {}", inexid);
        }
        
        return status;
        
    } catch (Exception e) {
        TransactionManager.rollback(con);
        log.error("Critical error encountered during income and expense details update. Transaction rolled back. INEXID: {}", inexid,  e);
        return false;
        
    } finally {
        try {
            TransactionManager.end(con);
            log.trace("Transaction context finalized cleanly for INEXID: {}", inexid);
        } catch (Exception ex) {
            log.error("Failed to cleanly finalize transaction context for INEXID: {}", inexid, ex);
        }
        
        try {
            db.closeConnection(con);
            log.trace("Database connection returned to pool for INEXID: {}", inexid);
        } catch (Exception ex) {
            log.error("Failed to close database connection for INEXID: {}", inexid, ex);
        }
    }
}

public boolean deleteIncomExpenseDetl(IncomExpendSettingsBean bbean) {

    boolean allDeletionsSuccessful = true;
    String inexid = bbean.getInexid();
    // Validate input parameters
    if (inexid == null || inexid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Account Income and expense Details with null or empty ID. Returning false.");
        return false;
    }
    // Support single or multiple comma-separated IDs mapping loops
    String[] idsToDelete = inexid.split(",");
    for (String id : idsToDelete) {
        String trimmedId = id.trim();
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID. Skipping execution block.");
            continue;
        }
        IncomExpendSettingsBean currentDeleteBean = new IncomExpendSettingsBean();
        currentDeleteBean.setInexid(trimmedId);
        currentDeleteBean.setUsername(bbean.getUsername());
        boolean currentDeletionStatus = false;
        Connection con = null;
        try {
            // Establish localized connection context for transaction isolation boundaries
            con = db.getconnection();
            TransactionManager.begin(con);
            // Execute cascading deletion loop down inside the DAO layer block
            currentDeletionStatus = oDao.deleteIncomExpenseDetl(con, currentDeleteBean);
            if (currentDeletionStatus) {
                TransactionManager.commit(con);
                log.info("Service: Successfully deleted Account Income and expense Details record and committed transaction. ID: {}", trimmedId);

            } else {

                TransactionManager.rollback(con);
                log.warn("Service: Failed to delete Account Income and expense Details record or zero rows affected. Transaction rolled back. ID: {}", trimmedId);

                allDeletionsSuccessful = false;
            }

        } catch (DatabaseConnectionException e) {

            TransactionManager.rollback(con);
            log.error("Service: Database error while deleting Account Income and expense Details. Transaction rolled back. ID: {}", trimmedId, e);

            allDeletionsSuccessful = false;

        } catch (Exception e) {

            TransactionManager.rollback(con);
            log.error("Service: Unexpected error while deleting Account Income and expense Details. Transaction rolled back. ID: {}", trimmedId, e);

            allDeletionsSuccessful = false;
            
        } finally {
         
            // Clean up and release database session connections back to pool arrays
            try { TransactionManager.end(con); } catch (Exception ex) { log.error("Error ending context for ID: {}", trimmedId, ex); }
            try { db.closeConnection(con); } catch (Exception ex) { log.error("Error releasing connection for ID: {}", trimmedId, ex); }
        }
    }
    return allDeletionsSuccessful;
}
}