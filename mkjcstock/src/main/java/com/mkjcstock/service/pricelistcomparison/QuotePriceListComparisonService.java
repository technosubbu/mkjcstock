package com.mkjcstock.service.pricelistcomparison;

import java.sql.Connection;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;

import com.mkjcstock.dao.pricelist.comparison.PriceListComparisonDao;

import com.mkjcstock.bean.pricelist.plcomparison.PLComparisonBean;
import com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean;

public class QuotePriceListComparisonService {
	private static final Logger log = LogManager.getLogger(QuotePriceListComparisonService.class);
	private DBConnection db = new DBConnection();
	private PriceListComparisonDao dao = new PriceListComparisonDao();

	public PLComparisonBean createPLComparison(PLComparisonBean bb) throws Exception {

	    Connection con = null;

	    try {

	        log.info("PLComparisonService : createPLComparison started");

	        if (bb == null) {
	            throw new IllegalArgumentException("PLComparisonBean is null.");
	        }

	        con = db.getconnection();

	        TransactionManager.begin(con);

	        PLComparisonBean existingBean = dao.get(con, bb);

	        if (existingBean != null) {

	            log.error("Quote price list already exists. QPLID : {}",
	                    existingBean.getQplid());

	            TransactionManager.rollback(con);

	            throw new IllegalArgumentException(
	                    "Quote price list already exists for this vendor. QPLID : "
	                            + existingBean.getQplid());
	        }

	        PLComparisonBean result = dao.create(con, bb);

	        if (result == null) {

	            TransactionManager.rollback(con);

	            throw new RuntimeException("Failed to create quotation price list.");
	        }

	        TransactionManager.commit(con);

	        log.info("Price List created successfully. QPLID : {}",
	                result.getQplid());

	        return result;

	    } catch (Exception e) {

	        log.error("Exception in createPLComparison()", e);

	        TransactionManager.rollback(con);

	        throw e;

	    } finally {

	        TransactionManager.end(con);

	        db.closeConnection(con);

	        log.info("PLComparisonService : createPLComparison completed");
	    }
	}
	
	
	public boolean isQuotePriceAvailable(Connection con, PLComparisonBean bean) {

	    PLComparisonBean existingBean = dao.get(con, bean);
	    
	    return existingBean != null;
	}
	
	public PLComparisonBean createPLComFileAttach(PLComparisonBean bb) throws Exception {

	    Connection con = null;

	    try {

	        log.info("PLComparisonService : createPLComparison started");

	        if (bb == null) {
	            throw new IllegalArgumentException("PLComparisonBean is null.");
	        }

	        con = db.getconnection();

	        TransactionManager.begin(con);

	        PLComparisonBean existingBean = dao.getAttachDetails(con, bb);

	        if (existingBean != null) {

	            log.error("Already attached. QPLFID : {}",
	                    existingBean.getQplfid());

	            TransactionManager.rollback(con);

	            throw new IllegalArgumentException(
	                    "Already attached file for this vendor. QPLFID : "
	                            + existingBean.getQplfid());
	        }

	        PLComparisonBean result = dao.createFileAttach(con, bb);

	        if (result == null) {

	            TransactionManager.rollback(con);

	            throw new RuntimeException("Failed to upload the file.");
	        }

	        TransactionManager.commit(con);

	        log.info("Price List created successfully. QPLFID : {}",
	                result.getQplfid());

	        return result;

	    } catch (Exception e) {

	        log.error("Exception in createPLComparison()", e);

	        TransactionManager.rollback(con);

	        throw e;

	    } finally {

	        TransactionManager.end(con);

	        db.closeConnection(con);

	        log.info("PLComparisonService : createPLComparison completed");
	    }
	}
	
	
	public List<PLComparisonBean> getPriceListbasedQuoteNumber(PLComparisonBean bb) {

        Connection con = null;
       
        try {
            con = db.getconnection();

            TransactionManager.begin(con);

            List<PLComparisonBean> list =
                    dao.getPriceListbasedQuoteNumber(con,bb);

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
	
	public List<PLComparisonBean> getPriceListbasQuoteNumAlltheVendor(PLComparisonBean bb) {

        Connection con = null;
       
        try {
            con = db.getconnection();

            TransactionManager.begin(con);

            List<PLComparisonBean> list =
                    dao.getPriceListbasQuoteNumAlltheVendor(con,bb);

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
	
	public List<PLComparisonBean> getQuoteNoBaseVendrDetVerify(PLComparisonBean bb) {

        Connection con = null;
       
        try {
            con = db.getconnection();

            TransactionManager.begin(con);

            List<PLComparisonBean> list =
                    dao.getQuoteNoBaseVendrDetVerify(con,bb);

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
	
	public List<PLComparisonBean> getVendrDetailsVerify(PLComparisonBean bb) {

        Connection con = null;
       
        try {
            con = db.getconnection();

            TransactionManager.begin(con);

            List<PLComparisonBean> list =
                    dao.getVendrDetailsVerify(con,bb);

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
	
	public List<PLComparisonBean> getPriceListbasedFileAttachment(PLComparisonBean bb) {

        Connection con = null;
        
        try {
            con = db.getconnection();

            TransactionManager.begin(con);

            List<PLComparisonBean> list =
                    dao.getPriceListbasedFileAttachment(con,bb);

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
	public boolean updateQuotePricelistFileAttachmentDetails(PLComparisonBean bean) {

        Connection con = null;

        try {

            con = db.getconnection();

            TransactionManager.begin(con);

            boolean status = dao.updateQuotePricelistDetails(con, bean);

            TransactionManager.commit(con);

            log.info("Quote Pricelist updated successfully. QPLID: {}", bean.getQplfid());

            return status;

        } catch (Exception e) {

            TransactionManager.rollback(con);

            log.error("Error while updating Quote Pricelist. QPLID: {}", bean.getQplfid(), e);

            return false;

        } finally {

            TransactionManager.end(con);
            db.closeConnection(con);
        }
    }
	
	public List<PLComparisonBean> getVdrBasPricLstQuoteInfoDetls(
			PLComparisonBean bean) {

        Connection con = null;

        try {

            con = db.getconnection();

            TransactionManager.begin(con);

            List<PLComparisonBean> list =
                    dao.getVdrBasPricLstQuoteInfoDetls(con, bean);

            TransactionManager.commit(con);

            return list;

        } catch (Exception e) {

            TransactionManager.rollback(con);
            e.printStackTrace();
            return null;

        } finally {

            TransactionManager.end(con);
            db.closeConnection(con);
        }
    }
	
	public boolean deleteQuotePriceRecord(String qplid) {

	    Connection con = null;

	    try {

	        con = db.getconnection();

	        TransactionManager.begin(con);

	        boolean status = dao.deleteQuotePriceRecord(con, qplid);

	        TransactionManager.commit(con);

	        return status;

	    } catch (Exception e) {

	        TransactionManager.rollback(con);
	        e.printStackTrace();
	        return false;

	    } finally {

	        TransactionManager.end(con);
	        db.closeConnection(con);
	    }
	}
	
	public boolean deleteQuotePriceListDetails(String qplid) {

	    Connection con = null;

	    try {

	        con = db.getconnection();

	        TransactionManager.begin(con);

	        boolean status = dao.deleteQuotePriceListDetails(con, qplid);

	        TransactionManager.commit(con);

	        return status;

	    } catch (Exception e) {

	        TransactionManager.rollback(con);
	        e.printStackTrace();
	        return false;

	    } finally {

	        TransactionManager.end(con);
	        db.closeConnection(con);
	    }
	}
	
	public PLComparisonBean getCountofQplidDetails(
			PLComparisonBean bean) {

        Connection con = null;

        try {

            con = db.getconnection();

            TransactionManager.begin(con);

            PLComparisonBean list =
                    dao.getCountofQplidDetails(con, bean);

            TransactionManager.commit(con);

            return list;

        } catch (Exception e) {

            TransactionManager.rollback(con);
            e.printStackTrace();
            return null;

        } finally {

            TransactionManager.end(con);
            db.closeConnection(con);
        }
    }
	
	public List<PLComparisonBean> getVdrBasPricLstComparisonDetails(
			PLComparisonBean bean) {

        Connection con = null;

        try {

            con = db.getconnection();

            TransactionManager.begin(con);

            List<PLComparisonBean> list =
                    dao.getVdrBasPricLstComparisonDetails(con, bean);

            TransactionManager.commit(con);

            return list;

        } catch (Exception e) {

            TransactionManager.rollback(con);
            e.printStackTrace();
            return null;

        } finally {

            TransactionManager.end(con);
            db.closeConnection(con);
        }
    }
	
}
