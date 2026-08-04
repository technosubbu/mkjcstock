package com.mkjcstock.service.general.accounts.settings;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.invoice.InvoiceBean;
import com.mkjcstock.bean.invoice.InvoiceSerialNoBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;
import com.mkjcstock.dao.general.accounts.settings.IncomdExpenSettings;
import com.mkjcstock.dao.invvdrspecification.VdrInvoiceSpeciDao;
import com.mkjcstock.dao.vdrinvoiceinfo.VendorInvoiceInfoDao;
import com.mkjcstock.exception.DatabaseConnectionException;

public class IncExpenSettngsService {
	
	final static Logger log = LogManager.getLogger(IncExpenSettngsService.class);
	
	IncomdExpenSettings oDao;
	private DBConnection db = new DBConnection();
	
public IncExpenSettngsService(){
	oDao=new IncomdExpenSettings();
}

public List<InvoiceSerialNoBean> addAccountsSettingsDetails(List<InvoiceSerialNoBean> beanList) throws Exception {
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
       
        List<InvoiceSerialNoBean> result = oDao.addAccountsSettingsDetails(con, beanList);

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

public InvoiceSerialNoBean getAccTypeInfoDetl(InvoiceSerialNoBean bb) throws Exception {
    Connection con = null;
    try {
        log.info("InvVdrItemSpeciService : Vendor Information Details addition has been started");
        if (bb == null) {
            throw new IllegalArgumentException("Vendor Information Details addition is empty.");
        }
        con = db.getconnection();
        TransactionManager.begin(con);
        InvoiceSerialNoBean existingBean = nDao.getAccTypeInfoDetl(con, bb);
        
        if (existingBean != null) {
            log.error("Already attached. invid : {}",
                    existingBean.getInvid());
            TransactionManager.rollback(con);
            throw new IllegalArgumentException("Already Added this info on that invoice. invid : "
                            + existingBean.getInvid());   
            }
        InvoiceSerialNoBean result = nDao.addAccountsSettingsDetails(con, bb);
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
}