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
}