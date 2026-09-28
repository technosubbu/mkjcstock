package com.mkjcstock.service.invoice;

import java.sql.Connection;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.invoice.InvoiceBean;
import com.mkjcstock.dao.connection.DBConnection;

import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;
import com.mkjcstock.dao.invoice.InvoiceDao;

public class InvoiceService {
	
	final static Logger log = LogManager.getLogger(InvoiceService.class);
	InvoiceDao nDao;
	
	private DBConnection db = new DBConnection();
	
public InvoiceService(){
	nDao=new InvoiceDao();
}

public InvoiceBean getInvoiceIncreNo(InvoiceBean bb) {
    Connection con = null;
    InvoiceBean resultBean = new InvoiceBean();
    try {
        con = db.getconnection();
        TransactionManager.begin(con);
        resultBean = nDao.getInvoiceIncreNo(con, bb);
        TransactionManager.commit(con);
    } catch (Exception e) {
        TransactionManager.rollback(con);
        log.error("Error while generating invoice increment number", e);
    } finally {
        TransactionManager.end(con);
        db.closeConnection(con);
    }
    return resultBean;
}

public InvoiceBean createInvoiceDetails(InvoiceBean bb) throws Exception {
    Connection con = null;
    try {
        log.info("InvoiceService : Invoice file started");
        if (bb == null) {
            throw new IllegalArgumentException("Invoice details is empty.");
        }
        con = db.getconnection();
        TransactionManager.begin(con);
        InvoiceBean existingBean = nDao.getAttachDetails(con, bb);
        if (existingBean != null) {
            log.error("Already attached. invfaid : {}",
                    existingBean.getInvfaid());
            TransactionManager.rollback(con);
            throw new IllegalArgumentException(
                    "Already attached file for this invoice. invfaid : "
                            + existingBean.getInvfaid());
        }
        InvoiceBean result = nDao.createFileAttach(con, bb);
        if (result == null) {
           TransactionManager.rollback(con);
            throw new RuntimeException("Failed to upload the file.");
        }
        TransactionManager.commit(con);
        log.info("Price List created successfully. invfaid : {}",
                result.getInvfaid());
        return result;
    } catch (Exception e) {
        log.error("Exception in create invoice file attach()", e);
        TransactionManager.rollback(con);
        throw e;
    } finally {
        TransactionManager.end(con);
        db.closeConnection(con);
        log.info("InvoiceService : create invoice file attach completed");
    }
}

public List<InvoiceBean> getInvoiceFileDetails(InvoiceBean bb) {
    Connection con = null;
   try {
        con = db.getconnection();
        TransactionManager.begin(con);
        List<InvoiceBean> list =
        		nDao.getInvoiceFileDetails(con,bb);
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

public List<InvoiceBean> getInvoiceFileDetilwithDescription(InvoiceBean bb) {
    Connection con = null;
   try {
        con = db.getconnection();
        TransactionManager.begin(con);
        List<InvoiceBean> list =
        		nDao.getInvoiceFileDetilwithDescription(con,bb);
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

public boolean updateInvoiceDetails(InvoiceBean bean) {
    Connection con = null;
    try {
        con = db.getconnection();
        TransactionManager.begin(con);
        boolean status = nDao.updateInvoiceDetails(con, bean);
        TransactionManager.commit(con);
        log.info("Invoice updated successfully. INVFAID {}", bean.getInvfaid());
        return status;
    	} catch (Exception e) {
        TransactionManager.rollback(con);
        log.error("Error while updating Vendor Invoice. INVFAID: {}", bean.getInvfaid(), e);
        return false;
    	} finally {
    		TransactionManager.end(con);
    		db.closeConnection(con);
    	}
}

public boolean updateNullInvoiceDetails(InvoiceBean bean) {
    Connection con = null;
    try {
        con = db.getconnection();
        TransactionManager.begin(con);
        boolean status = nDao.updateNullInvoiceDetails(con, bean);
        TransactionManager.commit(con);
        log.info("Invoice updated successfully. INVFAID {}", bean.getInvfaid());
        return status;
    } catch (Exception e) {
        TransactionManager.rollback(con);
        log.error("Error while updating Vendor Invoice. INVFAID: {}", bean.getInvfaid(), e);
        return false;
    } finally {
        TransactionManager.end(con);
        db.closeConnection(con);
    }
}

public InvoiceBean addDetailedInvoiceDetails(InvoiceBean bb) throws Exception {
	Connection con = null;
    try {
    	log.info("InvoiceService : Invoice file started");
        if (bb == null) {
           throw new IllegalArgumentException("Invoice details is empty.");
        }
        con= db.getconnection();
        TransactionManager.begin(con);
      
        InvoiceBean existingBean = nDao.getVendorInvoiceFileDetails(con, bb);
        if (existingBean != null) {
           log.error("Already attached. invid : {}",existingBean.getInvid());
           TransactionManager.rollback(con);
           throw new IllegalArgumentException("Already attached file for this invoice. invid : "+ existingBean.getInvid());
        }
        InvoiceBean result = nDao.addDetailedInvoiceDetails(con, bb);
        if (result == null) {
           TransactionManager.rollback(con);
            throw new RuntimeException("Failed to create the record.");
        }
        TransactionManager.commit(con);
        log.info("Price List created successfully. invid : {}",
                result.getInvfaid());
        return result;
    } catch (Exception e) {
        log.error("Exception in create invoice file detils", e);
        TransactionManager.rollback(con);
        throw e;
    } finally {
        TransactionManager.end(con);
        db.closeConnection(con);
        log.info("InvoiceService : create invoice file attach completed");
    }
}

public InvoiceBean addDetailedItemSpecInvoiceDetails(InvoiceBean bb) throws Exception {
    Connection con = null;
    try {
        log.info("InvoiceService : Invoice file started");
        if (bb == null) {
            throw new IllegalArgumentException("Invoice details is empty.");
        }
        con = db.getconnection();
        log.debug("Connection autoCommit before begin: {}", con.getAutoCommit());
        TransactionManager.begin(con);
        log.debug("Connection autoCommit after begin: {}", con.getAutoCommit());
        InvoiceBean existingBean =
                nDao.getVendorInvoiceFileDetailsGitpid(con, bb);
        if (existingBean != null) {
            log.error("Already attached this generic item specification: {}",
                    existingBean.getItspecinvid());
            throw new IllegalArgumentException(
                    "Already attached this generic item specification: "
                            + existingBean.getItspecinvid());
        }
        InvoiceBean result =
                nDao.addDetailedItemSpecInvoiceDetails(con, bb);
        if (result == null) {
            throw new RuntimeException("Failed to create the record.");
        }
        TransactionManager.commit(con);
        log.info("Invoice file created successfully. itspecinvid: {}",
                result.getItspecinvid());
        return result;
    } catch (Exception e) {
        log.error("Exception in create invoice file details", e);
        if (con != null) {
            TransactionManager.rollback(con);
        }
        throw e;
    } finally {
        if (con != null) {
            TransactionManager.end(con);
            db.closeConnection(con);
        }
        log.info("InvoiceService:create invoice file attach completed");
    }
}

public InvoiceBean getDetildItemSpecInvDetlsInfo(InvoiceBean bb) throws Exception {
    Connection con = null;
    try {
        log.info("InvoiceService : Invoice file started");
        if (bb == null) {
            throw new IllegalArgumentException("Invoice details is empty.");
        }
        con = db.getconnection();
        log.debug("Connection autoCommit before begin: {}", con.getAutoCommit());
        TransactionManager.begin(con);
        log.debug("Connection autoCommit after begin: {}", con.getAutoCommit());
        InvoiceBean existingBean = nDao.getDetildItemSpecInvDetlsInfo(con, bb);
        if (!(existingBean != null)) {
            log.error("Already attached this generic item specification: {}",
                    existingBean.getItspecinvid());
            throw new IllegalArgumentException(
                    " Please enter the invoice details: "
                            + existingBean.getItspecinvid());
        }
        TransactionManager.commit(con);
        return existingBean;
    } catch (Exception e) {
        log.error("Exception in create invoice file details", e);
        if (con != null) {
            TransactionManager.rollback(con);
        }
        throw e;
    } finally {
        if (con != null) {
            TransactionManager.end(con);
            db.closeConnection(con);
        }
        log.info("InvoiceService : create invoice file attach completed");
    }
}

public InvoiceBean getInvoiceIdDetails(InvoiceBean bb) throws Exception {
    Connection con = null;
    try {
        log.info("InvoiceService : Invoice file started");
        if (bb == null) {
            throw new IllegalArgumentException("Invoice details is empty.");
        }
        con = db.getconnection();
        log.debug("Connection autoCommit before begin: {}", con.getAutoCommit());
        TransactionManager.begin(con);
        log.debug("Connection autoCommit after begin: {}", con.getAutoCommit());
        InvoiceBean existingBean = nDao.getInvoiceIdDetails(con, bb);
        if (!(existingBean != null)) {
            log.error("Already attached this generic item specification: {}",
                    existingBean.getInvid());
            throw new IllegalArgumentException(
                    "Please enter the invoice details before we upload images"
                            + existingBean.getInvid());
        }
        TransactionManager.commit(con);
        return existingBean;
    } catch (Exception e) {
        log.error("Exception in create invoice file details", e);
        if (con != null) {
            TransactionManager.rollback(con);
        }
        throw e;
    } finally {
        if (con != null) {
            TransactionManager.end(con);
            db.closeConnection(con);
        }
        log.info("InvoiceService : create invoice file attach completed");
    }
}

public List<InvoiceBean> getInvoiceFileDetilQureidBased(InvoiceBean bb) {
    Connection con = null;
   try {
        con = db.getconnection();
        TransactionManager.begin(con);
        List<InvoiceBean> list =
        		nDao.getInvoiceFileDetilQureidBased(con,bb);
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

public InvoiceBean getVendorInvoiceFileDetails(InvoiceBean bb) throws Exception {
    Connection con = null;
    try {
        log.info("InvoiceService : Invoice file started");
        if (bb == null) {
            throw new IllegalArgumentException("Invoice details is empty.");
        }
        con = db.getconnection();
        TransactionManager.begin(con);
        InvoiceBean existingBean = nDao.getAttachDetails(con, bb);
        if (existingBean != null) {
            log.error("Already attached. invfaid : {}",
                    existingBean.getInvfaid());
            TransactionManager.rollback(con);
            throw new IllegalArgumentException(
                    "Already attached file for this invoice. invfaid : "
                            + existingBean.getInvfaid());
        }
        InvoiceBean result = nDao.addDetailedInvoiceDetails(con, bb);
        if (result == null) {
           TransactionManager.rollback(con);
            throw new RuntimeException("Failed to upload the file.");
        }
        TransactionManager.commit(con);
        log.info("Price List created successfully. invfaid : {}",
                result.getInvfaid());
        return result;
    } catch (Exception e) {
        log.error("Exception in create invoice file attach()", e);
        TransactionManager.rollback(con);
        throw e;
    } finally {
        TransactionManager.end(con);
        db.closeConnection(con);
        log.info("InvoiceService : create invoice file attach completed");
    }
}

public InvoiceBean getInvoiceInvidDetails(InvoiceBean bb) throws Exception {
    Connection con = null;
    try {
        log.info("InvoiceService : Invoice file started");
        if (bb == null) {
            throw new IllegalArgumentException("Invoice details is empty.");
        }
        con = db.getconnection();
        TransactionManager.begin(con);
        InvoiceBean existingBean = nDao.getVendorInvoiceFileDetails(con, bb);
        if (existingBean == null) {
            log.error("Invid not available");
            TransactionManager.rollback(con);
           throw new IllegalArgumentException(
                    "Follow Step 1, then move on to Step 6. Invid is not available.");
        }
        TransactionManager.commit(con);
        log.info("Invoice details retrieved successfully. invid : {}",
                existingBean.getInvid());
        return existingBean;
    } catch (Exception e) {
        log.error(
                "Exception in getInvoiceInvidDetails",
                e
        );

        if (con != null) {
            TransactionManager.rollback(con);
        }

        throw e;

    } finally {
        if (con != null) {
            TransactionManager.end(con);
            db.closeConnection(con);
        }

        log.info("InvoiceService : Invoice file completed");
    }
}


public InvoiceBean getItemSpecInvidDetails(InvoiceBean bb) throws Exception {
    Connection con = null;
    try {
        log.info("InvoiceService : Invoice file started");
        if (bb == null) {
            throw new IllegalArgumentException("Invoice details is empty.");
        }
        con = db.getconnection();
        TransactionManager.begin(con);
        InvoiceBean existingBean = nDao.getAttachDetails(con, bb);
        if (existingBean != null) {
            log.error("Already attached. invfaid : {}",
                    existingBean.getInvfaid());
            TransactionManager.rollback(con);
            throw new IllegalArgumentException(
                    "Already attached file for this invoice. invfaid : "
                            + existingBean.getInvfaid());
        }
        InvoiceBean result = nDao.addDetailedInvoiceDetails(con, bb);
        if (result == null) {
           TransactionManager.rollback(con);
            throw new RuntimeException("Failed to upload the file.");
        }
        TransactionManager.commit(con);
        log.info("Price List created successfully. invfaid : {}",
                result.getInvfaid());
        return result;
    } catch (Exception e) {
        log.error("Exception in create invoice file attach()", e);
        TransactionManager.rollback(con);
        throw e;
    } finally {
        TransactionManager.end(con);
        db.closeConnection(con);
        log.info("InvoiceService : create invoice file attach completed");
    }
}

public InvoiceBean addHSNDetailedInvoiceDetails(InvoiceBean bb) throws Exception {
    Connection con = null;

    try {
        log.info("InvoiceService : HSN Details Maintained has been started");

        if (bb == null) {
            throw new IllegalArgumentException("HSN details is empty.");
        }

        con = db.getconnection();
        TransactionManager.begin(con);

        // Check whether HSN already exists
        InvoiceBean existingBean = nDao.getItemHSNDetails(con, bb);

        if (existingBean != null) {
            log.info("HSN already exists. HSN ID : {}", existingBean.getHsnid());

            // Return existing HSN ID
            bb.setHsnid(existingBean.getHsnid());

            TransactionManager.commit(con);

            return bb;
        }

        // Insert new HSN
        InvoiceBean result = nDao.addGenItemHSNDetails(con, bb);

        if (result == null || result.getHsnid() == null) {
            throw new RuntimeException("Failed to create HSN record.");
        }

        TransactionManager.commit(con);

        log.info(
            "HSN created successfully. HSN ID : {}",
            result.getHsnid()
        );

        return result;

    } catch (Exception e) {
        log.error("Exception in create HSN details", e);

        if (con != null) {
            TransactionManager.rollback(con);
        }

        throw e;

    } finally {
        if (con != null) {
            TransactionManager.end(con);
            db.closeConnection(con);
        }

        log.info("InvoiceService : HSN Details completed");
    }
}


public InvoiceBean addGSTRateDetailedInvoiceDetails(InvoiceBean bb) throws Exception {
    Connection con = null;

    try {
        log.info("InvoiceService : GST Rate Details Maintenance started");

        if (bb == null) {
            throw new IllegalArgumentException("GST Rate details is empty.");
        }

        con = db.getconnection();
        TransactionManager.begin(con);

        // Check whether GST details already exist
        InvoiceBean existingBean = nDao.getItemGSTRateDetails(con, bb);

        if (existingBean != null
                && existingBean.getGstid() != null
                && !existingBean.getGstid().trim().isEmpty()) {

            // Already exists - don't insert duplicate
            log.info("GST details already exist. Returning existing gstid : {}",
                    existingBean.getGstid());

            TransactionManager.commit(con);
            return existingBean;
        }

        // GST details don't exist - insert new record
        InvoiceBean result = nDao.addGenGSTRateDetails(con, bb);

        if (result == null
                || result.getGstid() == null
                || result.getGstid().trim().isEmpty()) {

            throw new RuntimeException("Failed to create GST Rate Details.");
        }

        TransactionManager.commit(con);

        log.info("GST Rate Details created successfully. gstid : {}",
                result.getGstid());

        return result;

    } catch (Exception e) {
        log.error("Exception in GST Rate Details", e);

        if (con != null) {
            TransactionManager.rollback(con);
        }

        throw e;

    } finally {
        TransactionManager.end(con);

        if (con != null) {
            db.closeConnection(con);
        }

        log.info("InvoiceService : GST Rate Details maintenance completed");
    }
}

public List<InvoiceBean> getVendorInvoiceDetails(InvoiceBean bb) {
    Connection con = null;
   try {
        con = db.getconnection();
        TransactionManager.begin(con);
        List<InvoiceBean> list =
        		nDao.getVendorInvoiceDetails(con,bb);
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

public List<InvoiceBean> getVendorInvoiceDetailsUser(InvoiceBean bb) {
    Connection con = null;
   try {
        con = db.getconnection();
        TransactionManager.begin(con);
        List<InvoiceBean> list =
        		nDao.getVendorInvoiceDetailsUser(con,bb);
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


public InvoiceBean getProsIdDetails(InvoiceBean bb) throws Exception {
    Connection con = null;
    try {
        log.info("InvoiceService : Invoice file started");
        if (bb == null) {
            throw new IllegalArgumentException("Details are empty.");
        }
        con = db.getconnection();
        log.debug("Connection autoCommit before begin: {}", con.getAutoCommit());
        TransactionManager.begin(con);
        log.debug("Connection autoCommit after begin: {}", con.getAutoCommit());
        InvoiceBean existingBean = nDao.getProsIdDetails(con, bb);
        if (!(existingBean != null)) {
            log.error("Already attached this generic item specification: {}",
                    existingBean.getProsid());
            throw new IllegalArgumentException(
                    "Please enter the invoice details before we upload images"
                            + existingBean.getProsid());
        }
        TransactionManager.commit(con);
        return existingBean;
    } catch (Exception e) {
        log.error("Exception in create invoice file details", e);
        if (con != null) {
            TransactionManager.rollback(con);
        }
        throw e;
    } finally {
        if (con != null) {
            TransactionManager.end(con);
            db.closeConnection(con);
        }
        log.info("InvoiceService : create invoice file attach completed");
    }
}

}