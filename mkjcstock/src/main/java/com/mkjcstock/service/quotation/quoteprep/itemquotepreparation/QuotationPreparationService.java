package com.mkjcstock.service.quotation.quoteprep.itemquotepreparation;

import java.sql.Connection;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;


import com.mkjcstock.dao.quotation.quoatepreparation.QuotationPreparationItemViewDao;


public class QuotationPreparationService {
	final static Logger log = LogManager.getLogger(QuotationPreparationService.class);
    private DBConnection db = new DBConnection();
    private QuotationPreparationItemViewDao dao = new QuotationPreparationItemViewDao();

    // ================= LIST ALL QUOTE PREPARATION =================
    public List<QuotationPreparationBean> getAllQuotePreparationNumberlist(QuotationPreparationBean bb) {

        Connection con = null;

        try {
            con = db.getconnection();

            TransactionManager.begin(con);

            List<QuotationPreparationBean> list =
                    dao.getAllQuotePreparationNumberlist(bb);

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
    
    
    public List<QuotationPreparationBean> getAllQuotePreparationDetaildlist(QuotationPreparationBean bb) {

        Connection con = null;

        try {
            con = db.getconnection();

            TransactionManager.begin(con);

            List<QuotationPreparationBean> list =
                    dao.getAllQuotePreparationDetaildlist(bb);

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
    
    public List<QuotationPreparationBean> getAllQuotePreparationNumberDetails(QuotationPreparationBean bb) {

        Connection con = null;

        try {
            con = db.getconnection();

            TransactionManager.begin(con);

            List<QuotationPreparationBean> list =
                    dao.getAllQuotePreparationNumberDetails(bb);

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
    
    
    public List<QuotationPreparationBean> getItemBasedQuotePrepPriceDetails(QuotationPreparationBean bb) {

        Connection con = null;

        try {
            con = db.getconnection();

            TransactionManager.begin(con);

            List<QuotationPreparationBean> list =
                    dao.getItemBasedQuotePrepPriceDetails(bb);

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
    
    public boolean movePreparedItemsToQuotation(List<QuotationPreparationBean> quotationList) {

        Connection con = null;

        try {

            con = db.getconnection();

            TransactionManager.begin(con);

            boolean status = dao.movePreparedItemsToQuotation(con, quotationList);

            if (status) {
                TransactionManager.commit(con);
            } else {
                TransactionManager.rollback(con);
            }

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
    
    
    public QuotationPreparationBean getStaffNameValue(
            QuotationPreparationBean bean) {

        Connection con = null;

        try {

            con = db.getconnection();

            TransactionManager.begin(con);

            QuotationPreparationBean headerBean =
                    dao.getStaffNameValue(con, bean);

            TransactionManager.commit(con);

            return headerBean;

        } catch (Exception e) {

            TransactionManager.rollback(con);
            e.printStackTrace();
            return null;

        } finally {

            TransactionManager.end(con);
            db.closeConnection(con);
        }
    }
    
    public QuotationPreparationBean getQuotationPreparationHeader(
            QuotationPreparationBean bean) {

        Connection con = null;

        try {

            con = db.getconnection();

            TransactionManager.begin(con);

            QuotationPreparationBean headerBean =
                    dao.getQuotationPreparationHeader(con, bean);

            TransactionManager.commit(con);

            return headerBean;

        } catch (Exception e) {

            TransactionManager.rollback(con);
            e.printStackTrace();
            return null;

        } finally {

            TransactionManager.end(con);
            db.closeConnection(con);
        }
    }

    public boolean moveAlreadyPreparedItemsToPreparationList(QuotationPreparationBean beanValue) {

        Connection con = null;

        try {

            con = db.getconnection();

            TransactionManager.begin(con);

            boolean status = dao.moveAlreadyPreparedItemsToPreparationList(con, beanValue);

            if (status) {
                TransactionManager.commit(con);
            } else {
                TransactionManager.rollback(con);
            }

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
    
    public List<QuotationPreparationBean> getQuotationPreparationItems(
            QuotationPreparationBean bean) {

        Connection con = null;

        try {

            con = db.getconnection();

            TransactionManager.begin(con);

            List<QuotationPreparationBean> list =
                    dao.getQuotationPreparationItems(con, bean);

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
    public boolean updateQuotePricelistDetails(QuotationPreparationBean bean) {

        Connection con = null;

        try {

            con = db.getconnection();

            TransactionManager.begin(con);

            boolean status = dao.updateQuotePricelistDetails(con, bean);

            TransactionManager.commit(con);

            log.info("Quote Pricelist updated successfully. QPLID: {}", bean.getQplid());

            return status;

        } catch (Exception e) {

            TransactionManager.rollback(con);

            log.error("Error while updating Quote Pricelist. QPLID: {}", bean.getQplid(), e);

            return false;

        } finally {

            TransactionManager.end(con);
            db.closeConnection(con);
        }
    }
    
    public boolean updateQuotePriceGrandTotal(QuotationPreparationBean bean) {

        Connection con = null;

        try {

            con = db.getconnection();

            TransactionManager.begin(con);

            boolean status = dao.updateQuotePriceGrandTotal(con, bean);

            TransactionManager.commit(con);

            log.info("Quote Pricelist updated successfully. QPLID: {}", bean.getQplid());

            return status;

        } catch (Exception e) {

            TransactionManager.rollback(con);

            log.error("Error while updating Quote Pricelist. QPLID: {}", bean.getQplid(), e);

            return false;

        } finally {

            TransactionManager.end(con);
            db.closeConnection(con);
        }
    }
    
    public boolean updateFinaliseVendorPriceList(QuotationPreparationBean bean) {

        Connection con = null;

        try {

            con = db.getconnection();

            TransactionManager.begin(con);

            boolean status = dao.updateFinaliseVendorPriceList(con, bean);

            TransactionManager.commit(con);

            log.info("Quote Pricelist updated successfully. QPLID: {}", bean.getQplid());

            return status;

        } catch (Exception e) {

            TransactionManager.rollback(con);

            log.error("Error while updating Quote Pricelist. QPLID: {}", bean.getQplid(), e);

            return false;

        } finally {

            TransactionManager.end(con);
            db.closeConnection(con);
        }
    }
    
    
    public boolean updateRevokeVendorPriceList(QuotationPreparationBean bean) {

        Connection con = null;

        try {

            con = db.getconnection();

            TransactionManager.begin(con);

            boolean status = dao.updateRevokeVendorPriceList(con, bean);

            TransactionManager.commit(con);

            log.info("Quote Pricelist updated successfully. QPLID: {}", bean.getQplid());

            return status;

        } catch (Exception e) {

            TransactionManager.rollback(con);

            log.error("Error while updating Quote Pricelist. QPLID: {}", bean.getQplid(), e);

            return false;

        } finally {

            TransactionManager.end(con);
            db.closeConnection(con);
        }
    }
    
}