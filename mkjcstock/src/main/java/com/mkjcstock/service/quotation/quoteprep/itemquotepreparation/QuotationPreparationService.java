package com.mkjcstock.service.quotation.quoteprep.itemquotepreparation;

import java.sql.Connection;
import java.util.List;

import com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;


import com.mkjcstock.dao.quotation.quoatepreparation.QuotationPreparationItemViewDao;


public class QuotationPreparationService {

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

}