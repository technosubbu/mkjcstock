package com.mkjcstock.service.invvdritemspeci;

import java.sql.Connection;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.invoice.InvoiceSerialNoBean;

import com.mkjcstock.dao.connection.DBConnection;

import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;
import com.mkjcstock.dao.invvdrspecification.VdrInvoiceSpeciDao;


public class InvVdrItemSpeciService {
	
	final static Logger log = LogManager.getLogger(InvVdrItemSpeciService.class);
	VdrInvoiceSpeciDao nDao;
	
	private DBConnection db = new DBConnection();
	
public InvVdrItemSpeciService(){
	nDao=new VdrInvoiceSpeciDao();
}

public List<InvoiceSerialNoBean> createVdrInvoicePreparationBatch(List<InvoiceSerialNoBean> beanList) throws Exception {
	InvoiceSerialNoBean beanValue=new InvoiceSerialNoBean();
	Connection con = null;
    try {
        log.info("InvoiceService : Invoice file started");
        if (beanList == null|| beanList.isEmpty()) {
            throw new IllegalArgumentException("Generic Item Specification details is empty.");
        }
        con = db.getconnection();
        TransactionManager.begin(con);
       
        List<InvoiceSerialNoBean> result = nDao.createVdrInvoicePreparationBatch(con, beanList);
        if (result == null) {
           TransactionManager.rollback(con);
            throw new RuntimeException("Failed to upload the file.");
        }
        TransactionManager.commit(con);
        log.info("Price List created successfully. invfaid : {}",
                result.get(0).getInvitpropid());
        beanValue.setInvitpropid(result.get(0).getInvitpropid());
        return beanValue;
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

}