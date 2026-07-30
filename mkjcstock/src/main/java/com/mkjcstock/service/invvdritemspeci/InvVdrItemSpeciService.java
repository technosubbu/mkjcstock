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
	   log.info("InvVdrItemSpeciService : "
	   		+ "Got Vendor Invoice's Details");
	   if(bb==null) {
		   throw new IllegalArgumentException("Vendor Invoice's details is empty");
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

getVendorInvoiceGeneralInformation

}