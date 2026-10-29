package com.mkjcstock.service.invvdritemspeci;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.invoice.InvoiceBean;
import com.mkjcstock.bean.invoice.InvoiceSerialNoBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;
import com.mkjcstock.dao.invvdrspecification.VdrInvoiceSpeciDao;
import com.mkjcstock.dao.vdrinvoiceinfo.VendorInvoiceInfoDao;
import com.mkjcstock.exception.DatabaseConnectionException;

public class InvVdrItemSpeciService {
	
	final static Logger log = LogManager.getLogger(InvVdrItemSpeciService.class);
	VdrInvoiceSpeciDao nDao;
	VendorInvoiceInfoDao oDao;
	private DBConnection db = new DBConnection();
	
public InvVdrItemSpeciService(){
	nDao=new VdrInvoiceSpeciDao();
	oDao=new VendorInvoiceInfoDao();
}

public List<InvoiceSerialNoBean> createVdrInvoicePreparationBatch(List<InvoiceSerialNoBean> beanList) throws Exception {
    Connection con = null;
    try {
        log.info("InvoiceService : Invoice file started");
        if (beanList == null || beanList.isEmpty()) {
            throw new IllegalArgumentException("Generic Item Specification details is empty.");
        }
        con = db.getconnection();
        // FORCE AUTOCOMMIT TO FALSE HERE
        if (con != null) {
            con.setAutoCommit(false); 
        }
        TransactionManager.begin(con);
       
        List<InvoiceSerialNoBean> result = nDao.createVdrInvoicePreparationBatch(con, beanList);

        // Correctly catches empty list from database
        if (result == null || result.isEmpty()) {
            throw new RuntimeException("Failed to save Invoice Properties: No records created.");
        }
        
        TransactionManager.commit(con);
        InvoiceSerialNoBean summary = result.get(0);
        log.info(summary.getDescription());
        return result;
           
    } catch (Exception e) {
        log.error("Exception in create invoice details", e);
        
        // Safe explicit rollback if framework manager fails
        if (con != null) {
            try {
                if (!con.getAutoCommit()) { // Only rollback if autocommit is false
                    con.rollback();
                }
            } catch (Exception rollbackEx) {
                log.error("Manual rollback fallback failed", rollbackEx);
            }
        }
        throw e;
    } finally {
        TransactionManager.end(con);
        db.closeConnection(con);
        log.info("InvoiceService : create invoice file attach completed");
    }
}

public List<InvoiceSerialNoBean> createVdrInvItemSerialnoBatch(List<InvoiceSerialNoBean> beanList) throws Exception {
    Connection con = null;
    try {
        log.info("InvoiceService : Invoice file started");
        if (beanList == null || beanList.isEmpty()) {
            throw new IllegalArgumentException("Generic Item Specification details is empty.");
        }
        con = db.getconnection();
        if (con == null) {
            throw new SQLException("Failed to establish a valid database connection.");
        }
        
        // 1. Establish absolute transaction isolation mode
        con.setAutoCommit(false); 
        
        // 2. Register across system framework manager tracking layer
        TransactionManager.begin(con);
       
        // 3. Process records down stream
        List<InvoiceSerialNoBean> result = nDao.createVdrInvItemSerialnoBatch(con, beanList);

        if (result == null || result.isEmpty()) {
            throw new RuntimeException("Failed to save Invoice Properties: No records created.");
        }
        
        // CHIEF SERVICE OPERATION FIX: Commit straight to JDBC socket FIRST 
        con.commit(); 
        log.info("JDBC level commit completed successfully.");
        
        // 4. Notify container framework management layer
        TransactionManager.commit(con);
        
        InvoiceSerialNoBean summary = result.get(0);
        log.info("Service completed summary metrics log statement: {}", summary.getDescription());
        return result;
           
    } catch (Exception e) {
        log.error("Exception in create invoice details", e);
        if (con != null) {
            try {
                if (!con.getAutoCommit()) { 
                    log.warn("Rolling back open database transactional pipeline sandboxes.");
                    con.rollback();
                }
            } catch (Exception rollbackEx) {
                log.error("Manual rollback fallback failed", rollbackEx);
            }
        }
        throw e;
    } finally {
        // Guarantee resource disposal across multi-user environments
        TransactionManager.end(con);
        db.closeConnection(con);
        log.info("InvVdrItemSpeciService : create invoice file attach completed");
    }
}

public List<InvoiceSerialNoBean> createVdrInvGenItemPropSerialnoBatch(List<InvoiceSerialNoBean> beanList) throws Exception {
    Connection con = null;
    try {
        log.info("InvoiceService : Invoice file started");
        if (beanList == null || beanList.isEmpty()) {
            throw new IllegalArgumentException("Generic Item Specification details is empty.");
        }
        con = db.getconnection();
        if (con == null) {
            throw new SQLException("Failed to establish a valid database connection.");
        }
        
        // 1. Establish absolute transaction isolation mode
        con.setAutoCommit(false); 
        
        // 2. Register across system framework manager tracking layer
        TransactionManager.begin(con);
       
        // 3. Process records down stream
        List<InvoiceSerialNoBean> result = nDao.createVdrInvGenItemPropSerialnoBatch(con, beanList);

        if (result == null || result.isEmpty()) {
            throw new RuntimeException("Failed to save Invoice Properties: No records created.");
        }
        
        // CHIEF SERVICE OPERATION FIX: Commit straight to JDBC socket FIRST 
        con.commit(); 
        log.info("JDBC level commit completed successfully.");
        
        // 4. Notify container framework management layer
        TransactionManager.commit(con);
        
        InvoiceSerialNoBean summary = result.get(0);
        log.info("Service completed summary metrics log statement: {}", summary.getDescription());
        return result;
           
    } catch (Exception e) {
        log.error("Exception in create invoice details", e);
        if (con != null) {
            try {
                if (!con.getAutoCommit()) { 
                    log.warn("Rolling back open database transactional pipeline sandboxes.");
                    con.rollback();
                }
            } catch (Exception rollbackEx) {
                log.error("Manual rollback fallback failed", rollbackEx);
            }
        }
        throw e;
    } finally {
        // Guarantee resource disposal across multi-user environments
        TransactionManager.end(con);
        db.closeConnection(con);
        log.info("InvVdrItemSpeciService : create invoice file attach completed");
    }
}

public InvoiceSerialNoBean addVendorInvoiceInformationDetails(InvoiceSerialNoBean bb) throws Exception {
    Connection con = null;
    try {
        log.info("InvVdrItemSpeciService : Vendor Information Details addition has been started");
        if (bb == null) {
            throw new IllegalArgumentException("Vendor Information Details addition is empty.");
        }
        con = db.getconnection();
        TransactionManager.begin(con);
        InvoiceSerialNoBean existingBean = nDao.getInvoiceInformationDetails(con, bb);
        
        if (existingBean != null) {
            log.error("Already attached. invid : {}",
                    existingBean.getInvid());
            TransactionManager.rollback(con);
            throw new IllegalArgumentException("Already Added this info on that invoice. invid : "
                            + existingBean.getInvid());   
            }
        InvoiceSerialNoBean result = nDao.addInvoiceInformationDetails(con, bb);
        if (result == null) {
           TransactionManager.rollback(con);
            throw new RuntimeException("Failed to create the record.");
        }
        TransactionManager.commit(con);
        log.info("Vendor Information details addition successfully. Invid : {}",
                result.getInvid());
        return result;
    } catch (Exception e) {
        log.error("Exception in Vendor Information details addition", e);
        TransactionManager.rollback(con);
        throw e;
    } finally {
        TransactionManager.end(con);
        db.closeConnection(con);
        log.info("InvVdrItemSpeciService: Vendor Information details addition completed");
    }
}

public List<InvoiceSerialNoBean> getVendorInvoiceFileDetails(InvoiceSerialNoBean bb) {
    Connection con = null;
   try {
	   log.info("InvVdrItemSpeciService : "
	   		+ "Got Vendor Invoice's Details");
	   if(bb==null) {
		   throw new IllegalArgumentException("Vendor Invoice's details is empty");
	    }
        con = db.getconnection();
        TransactionManager.begin(con);
        List<InvoiceSerialNoBean> list =
        		oDao.getVendorInvoiceFileDetails(con,bb);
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

public List<InvoiceSerialNoBean> getVendorInvoiceItemwiseSerialNoDetails(InvoiceSerialNoBean bb) {
    Connection con = null;
   try {
	   log.info("InvVdrItemSpeciService : Got Vendor Invoice's Details");
	   if(bb==null) {
		   throw new IllegalArgumentException("Vendor Invoice Item Serial No.'s details are empty");
	   }
        con = db.getconnection();
        TransactionManager.begin(con);
        List<InvoiceSerialNoBean> list =
        		oDao.getVendorInvoiceItemwiseSerialNoDetails(con,bb);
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

public List<InvoiceSerialNoBean> getVendorInvoiceItemSpecwiseSerialNoDetails(InvoiceSerialNoBean bb) {
    Connection con = null;
   try {
	   log.info("InvVdrItemSpeciService : "
	   		+ "Got Vendor Invoice's Details");
	   if(bb==null) {
		   throw new IllegalArgumentException("Vendor Invoice Item Serial No.'s details are empty");
	   }
        con = db.getconnection();
        TransactionManager.begin(con);
        List<InvoiceSerialNoBean> list =
        		oDao.getVendorInvoiceItemSpecwiseSerialNoDetails(con,bb);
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


public List<InvoiceSerialNoBean> getVendorInvoiceGeneralInformation(InvoiceSerialNoBean bb) {
    Connection con = null;
   try {
	   log.info("InvVdrItemSpeciService : "
	   		+ "Got Vendor Invoice's Details");
	   if(bb==null) {
		   throw new IllegalArgumentException("Vendor Invoice's General details is empty");
	    }
        con = db.getconnection();
        TransactionManager.begin(con);
        List<InvoiceSerialNoBean> list =
        		oDao.getVendorInvoiceGeneralInformation(con,bb);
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
 
public List<InvoiceSerialNoBean> getVendorInvoiceItemwiseDetailedInformations(InvoiceSerialNoBean bb) {
    Connection con = null;
   try {
 	   log.info("InvVdrItemSpeciService : "
 	   		+ "Got Vendor Invoice's Details");
 	   if(bb==null) {
 		   throw new IllegalArgumentException("Vendor Invoice's General details is empty");
 	    }
        con = db.getconnection();
        TransactionManager.begin(con);
        List<InvoiceSerialNoBean> list =
        		oDao.getVendorInvoiceItemwiseDetailedInformations(con,bb);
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

public List<InvoiceSerialNoBean> getVendorInvoiceItemwisePropertyDetails(InvoiceSerialNoBean bb) {
    Connection con = null;
   try {
 	   log.info("InvVdrItemSpeciService : "
 	   		+ "Got Vendor Invoice's Details");
 	   if(bb==null) {
 		   throw new IllegalArgumentException("Vendor Invoice's General details is empty");
 	    }
        con = db.getconnection();
        TransactionManager.begin(con);
        List<InvoiceSerialNoBean> list =
        		oDao.getVendorInvoiceItemwisePropertyDetails(con,bb);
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

public List<InvoiceSerialNoBean> getVendorInvoiceItemwiseSerialNoDetlUpdate(InvoiceSerialNoBean bb) {
    Connection con = null;
   try {
 	   log.info("InvVdrItemSpeciService : "
 	   		+ "Got Vendor Invoice's Details");
 	   if(bb==null) {
 		   throw new IllegalArgumentException("Vendor Invoice's General details is empty");
 	    }
        con = db.getconnection();
        TransactionManager.begin(con);
        List<InvoiceSerialNoBean> list =
        		oDao.getVendorInvoiceItemwiseSerialNoDetlUpdate(con,bb);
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

public List<InvoiceSerialNoBean> getVendorInvoiceItemSpecwiseSerialNoDetlUpdate(InvoiceSerialNoBean bb) {
    Connection con = null;
   try {
 	   log.info("InvVdrItemSpeciService : "
 	   		+ "Got Vendor Invoice's Details");
 	   if(bb==null) {
 		   throw new IllegalArgumentException("Vendor Invoice's General details is empty");
 	    }
        con = db.getconnection();
        TransactionManager.begin(con);
        List<InvoiceSerialNoBean> list =
        		oDao.getVendorInvoiceItemSpecwiseSerialNoDetlUpdate(con,bb);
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

public List<InvoiceSerialNoBean> getVendorInvoiceItemSpecwiseSerialwoDeftProd(InvoiceSerialNoBean bb) {
    Connection con = null;
   try {
 	   log.info("InvVdrItemSpeciService : "
 	   		+ "Got Vendor Invoice's Details");
 	   if(bb==null) {
 		   throw new IllegalArgumentException("Vendor Invoice's General details is empty");
 	    }
        con = db.getconnection();
        TransactionManager.begin(con);
        List<InvoiceSerialNoBean> list =
        		oDao.getVendorInvoiceItemSpecwiseSerialwoDeftProd(con,bb);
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

public boolean updateInvoicePriceDetails(InvoiceSerialNoBean bean) {
    Connection con = null;
    
    // Safety check to prevent NullPointerExceptions during initial state logging
    String invId = (bean != null) ? bean.getInvid() : null;
    

    log.debug("Service starting invoice detail update process. Target INVID: {}, INVFAID: {}", invId);

    try {
        con = db.getconnection();
        log.trace("Database connection successfully established for INVID: {}", invId);
        
        TransactionManager.begin(con);
        log.trace("Transaction context initiated for INVID: {}", invId);
        
        // Pass connection context to the DAO layer
        boolean status = oDao.updateInvoicePriceDetails(con, bean);
        
        if (status) {
            TransactionManager.commit(con);
            log.info("Invoice details updated and committed successfully. INVID: {}, INVFAID: {}", invId);
        } else {
            TransactionManager.rollback(con);
            log.warn("DAO reported zero rows affected. Transaction rolled back. INVID: {}, INVFAID: {}", invId);
        }
        
        return status;
        
    } catch (Exception e) {
        TransactionManager.rollback(con);
        log.error("Critical error encountered during invoice detail update. Transaction rolled back. INVID: {}, INVFAID: {}", invId,  e);
        return false;
        
    } finally {
        try {
            TransactionManager.end(con);
            log.trace("Transaction context finalized cleanly for INVID: {}", invId);
        } catch (Exception ex) {
            log.error("Failed to cleanly finalize transaction context for INVID: {}", invId, ex);
        }
        
        try {
            db.closeConnection(con);
            log.trace("Database connection returned to pool for INVID: {}", invId);
        } catch (Exception ex) {
            log.error("Failed to close database connection for INVID: {}", invId, ex);
        }
    }
}

public boolean updateItemSpecification(InvoiceSerialNoBean bean) {
    Connection con = null;
    String propId = (bean != null) ? bean.getInvitpropid() : null;

    log.debug("Service starting item specification update process. Target Property ID: {}", propId);

    try {
        // 1. Fetch the managed transaction connection
        con = db.getconnection();
        log.trace("Database connection established for specification update. Property ID: {}", propId);
        
        // 2. Open explicit transaction block boundary
        TransactionManager.begin(con);
        log.trace("Transaction context initiated for Property ID: {}", propId);
        
        // 3. Execute the DAO operation passing the connection context down
        // Ensure this exact signature is implemented inside your Specification DAO class
        boolean status = oDao.updateItemSpecification(con, bean);
        
        if (status) {
            // Commit structural textual adjustments securely to the storage engine
            TransactionManager.commit(con);
            log.info("Item specification details updated and committed successfully. Property ID: {}", propId);
        } else {
            // Discard execution loop changes if database rules modified zero rows
            TransactionManager.rollback(con);
            log.warn("DAO reported zero rows modified for property updates. Transaction rolled back. Property ID: {}", propId);
        }
        
        return status;
        
    } catch (Exception e) {
        // Rollback on runtime data conversion failures or general database errors
        TransactionManager.rollback(con);
        log.error("Critical error encountered during item specification update. Transaction rolled back. Property ID: {}", propId, e);
        return false;
        
    } finally {
        // 4. Safely close transactional connections and release resource locks
        try {
            TransactionManager.end(con);
            log.trace("Transaction context finalized cleanly for Property ID: {}", propId);
        } catch (Exception ex) {
            log.error("Failed to cleanly finalize transaction context for Property ID: {}", propId, ex);
        }
        
        try {
            db.closeConnection(con);
            log.trace("Database connection returned to pool for Property ID: {}", propId);
        } catch (Exception ex) {
            log.error("Failed to close database connection for Property ID: {}", propId, ex);
        }
    }
}

public boolean updateVendorInvoiceMasterRecords(InvoiceSerialNoBean bean) {
    Connection con = null;
    String InvNo = (bean != null) ? bean.getInvid() : null;

    log.debug("Service starting vendor invoice master details update tracking loop. Target VDRINVID: {}", InvNo);

    try {
        con = db.getconnection();
        TransactionManager.begin(con);
        
        // Forward operation connection block scope reference to the DAO layer object
        boolean status = oDao.updateVendorInvoiceMasterDetails(con, bean);
        
        if (status) {
            TransactionManager.commit(con);
            log.info("Invoice master data details successfully committed to transaction storage engine. VDRINVID: {}", InvNo);
        } else {
            TransactionManager.rollback(con);
            log.warn("DAO altered zero row records. Operational transaction rolled back. VDRINVID: {}", InvNo);
        }
        return status;
        
    } catch (Exception e) {
        TransactionManager.rollback(con);
        log.error("Fatal exception intercepted during invoice master update loop execution. Changes rolled back. VDRINVID: {}", InvNo, e);
        return false;
        
    } finally {
        try { TransactionManager.end(con); } catch (Exception ex) { log.error("Error ending master context.", ex); }
        try { db.closeConnection(con); } catch (Exception ex) { log.error("Error releasing master connection.", ex); }
    }
}

public boolean updateItemSerialNumber(InvoiceSerialNoBean bean) {
    Connection con = null;
    String snId = (bean != null) ? bean.getInvsnid() : null;

    log.debug("Service starting transactional single item serial number update loop. Target INVSNID: {}", snId);

    try {
        // Fetch explicit connection context map instance
        con = db.getconnection();
        
        // Initiate transaction context isolation configuration boundary
        TransactionManager.begin(con);
        
        // Call the specific underlying query executor pipeline
        boolean status = oDao.updateItemSerialNumber(con, bean);
        
        if (status) {
            // Commit structural textual adjustments to the storage engine
            TransactionManager.commit(con);
            log.info("Serial number row modified and explicitly committed successfully. INVSNID: {}", snId);
        } else {
            // Revert changes if database constraints or missing keys updated zero rows
            TransactionManager.rollback(con);
            log.warn("DAO reported zero affected record instances. Transaction context rolled back. INVSNID: {}", snId);
        }
        return status;
        
    } catch (Exception e) {
        // Rollback operations immediately upon hardware loss or execution failures
        TransactionManager.rollback(con);
        log.error("Critical error encountered during item serial number modification. Transaction rolled back. INVSNID: {}", snId, e);
        return false;
        
    } finally {
        // Close and return resources to pool
        try { 
            TransactionManager.end(con); 
        } catch (Exception ex) { 
            log.error("Failed to cleanly finalize transaction context loop for INVSNID: {}", snId, ex); 
        }
        try { 
            db.closeConnection(con); 
        } catch (Exception ex) { 
            log.error("Failed to return active data source connection handle back to pool for INVSNID: {}", snId, ex); 
        }
    }
}

public boolean updateItemSpecSerialNumber(InvoiceSerialNoBean bean) {
    Connection con = null;
    String snId = (bean != null) ? bean.getInvsnid() : null;

    log.debug("Service starting transactional single item serial number update loop. Target INVSNID: {}", snId);

    try {
        // Fetch explicit connection context map instance
        con = db.getconnection();
        
        // Initiate transaction context isolation configuration boundary
        TransactionManager.begin(con);
        
        // Call the specific underlying query executor pipeline
        boolean status = oDao.updateItemSpecSerialNumber(con, bean);
        
        if (status) {
            // Commit structural textual adjustments to the storage engine
            TransactionManager.commit(con);
            log.info("Serial number row modified and explicitly committed successfully. INVSNID: {}", snId);
        } else {
            // Revert changes if database constraints or missing keys updated zero rows
            TransactionManager.rollback(con);
            log.warn("DAO reported zero affected record instances. Transaction context rolled back. INVSNID: {}", snId);
        }
        return status;
        
    } catch (Exception e) {
        // Rollback operations immediately upon hardware loss or execution failures
        TransactionManager.rollback(con);
        log.error("Critical error encountered during item serial number modification. Transaction rolled back. INVSNID: {}", snId, e);
        return false;
        
    } finally {
        // Close and return resources to pool
        try { 
            TransactionManager.end(con); 
        } catch (Exception ex) { 
            log.error("Failed to cleanly finalize transaction context loop for INVSNID: {}", snId, ex); 
        }
        try { 
            db.closeConnection(con); 
        } catch (Exception ex) { 
            log.error("Failed to return active data source connection handle back to pool for INVSNID: {}", snId, ex); 
        }
    }
}

public boolean deleteInvoiceLineItemRecord(InvoiceSerialNoBean bbean) {

    boolean allDeletionsSuccessful = true;

    String invid = bbean.getInvid();

    // Validate input parameters
    if (invid == null || invid.trim().isEmpty()) {

        log.warn("Service: Attempt to delete Invoice Details with null or empty ID. Returning false.");

        return false;
    }

    // Support single or multiple comma-separated IDs mapping loops
    String[] idsToDelete = invid.split(",");

    for (String id : idsToDelete) {

        String trimmedId = id.trim();

        if (trimmedId.isEmpty()) {

            log.warn("Service: Encountered an empty ID. Skipping execution block.");
            continue;
        }

        InvoiceSerialNoBean currentDeleteBean = new InvoiceSerialNoBean();

        currentDeleteBean.setInvid(trimmedId);
        
        // Pass parent bean metadata (like audit usernames) down into individual loop elements
        currentDeleteBean.setUsername(bbean.getUsername());

        boolean currentDeletionStatus = false;
        Connection con = null;

        try {
            // Establish localized connection context for transaction isolation boundaries
            con = db.getconnection();
            TransactionManager.begin(con);

            // Execute cascading deletion loop down inside the DAO layer block
            currentDeletionStatus = oDao.deleteInvoiceLineItemRow(con, currentDeleteBean);

            if (currentDeletionStatus) {
                
                TransactionManager.commit(con);
                log.info("Service: Successfully deleted Invoice Details record and committed transaction. ID: {}", trimmedId);

            } else {

                TransactionManager.rollback(con);
                log.warn("Service: Failed to delete Invoice Details record or zero rows affected. Transaction rolled back. ID: {}", trimmedId);

                allDeletionsSuccessful = false;
            }

        } catch (DatabaseConnectionException e) {

            TransactionManager.rollback(con);
            log.error("Service: Database error while deleting Invoice Details. Transaction rolled back. ID: {}", trimmedId, e);
            allDeletionsSuccessful = false;
        } catch (Exception e) {
            TransactionManager.rollback(con);
            log.error("Service: Unexpected error while deleting Invoice Details. Transaction rolled back. ID: {}", trimmedId, e);
            allDeletionsSuccessful = false;
       } finally {
           // Clean up and release database session connections back to pool arrays
            try { TransactionManager.end(con); } catch (Exception ex) { log.error("Error ending context for ID: {}", trimmedId, ex); }
            try { db.closeConnection(con); } catch (Exception ex) { log.error("Error releasing connection for ID: {}", trimmedId, ex); }
        }
    }
    return allDeletionsSuccessful;
}

public List<InvoiceSerialNoBean> getInvoiceItemSpecPriceDetails(InvoiceSerialNoBean bb) {
    Connection con = null;
   try {
 	   log.info("InvVdrItemSpeciService : Got Vendor Invoice's Details");
 	   if(bb==null) {
 		   throw new IllegalArgumentException("Vendor Invoice's Item Specification details is empty");
 	    }
        con = db.getconnection();
        TransactionManager.begin(con);
        List<InvoiceSerialNoBean> list =
        		oDao.getInvoiceItemSpecPriceDetails(con,bb);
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

public boolean updateGenItemSpecDetails(InvoiceSerialNoBean bean) {
    Connection con = null;
    
    // Safety check to prevent NullPointerExceptions during initial state logging
    String invId = (bean != null) ? bean.getInvid() : null;
    

    log.debug("Service starting invoice detail update process. Target INVID: {}, INVFAID: {}", invId);

    try {
        con = db.getconnection();
        log.trace("Database connection successfully established for INVID: {}", invId);
        
        TransactionManager.begin(con);
        log.trace("Transaction context initiated for INVID: {}", invId);
        
        // Pass connection context to the DAO layer
        boolean status = oDao.updateGenItemSpecDetails(con, bean);
        
        if (status) {
            TransactionManager.commit(con);
            log.info("Invoice details updated and committed successfully. INVID: {}, INVFAID: {}", invId);
        } else {
            TransactionManager.rollback(con);
            log.warn("DAO reported zero rows affected. Transaction rolled back. INVID: {}, INVFAID: {}", invId);
        }
        
        return status;
        
    } catch (Exception e) {
        TransactionManager.rollback(con);
        log.error("Critical error encountered during invoice detail update. Transaction rolled back. INVID: {}, INVFAID: {}", invId,  e);
        return false;
        
    } finally {
        try {
            TransactionManager.end(con);
            log.trace("Transaction context finalized cleanly for INVID: {}", invId);
        } catch (Exception ex) {
            log.error("Failed to cleanly finalize transaction context for INVID: {}", invId, ex);
        }
        
        try {
            db.closeConnection(con);
            log.trace("Database connection returned to pool for INVID: {}", invId);
        } catch (Exception ex) {
            log.error("Failed to close database connection for INVID: {}", invId, ex);
        }
    }
}

public List<InvoiceSerialNoBean> getInvoiceItemSerialNumberwithoutDefectProducts(InvoiceSerialNoBean bb) {
    Connection con = null;
   try {
 	   log.info("InvVdrItemSpeciService : "
 	   		+ "Got Vendor Invoice's Details");
 	   if(bb==null) {
 		   throw new IllegalArgumentException("Vendor Invoice's General details is empty");
 	    }
        con = db.getconnection();
        TransactionManager.begin(con);
        List<InvoiceSerialNoBean> list =
        		oDao.getInvoiceItemSerialNumberwithoutDefectProducts(con,bb);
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

}