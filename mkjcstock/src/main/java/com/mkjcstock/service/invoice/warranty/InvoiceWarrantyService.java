package com.mkjcstock.service.invoice.warranty;

import java.sql.Connection;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;
import com.mkjcstock.bean.general.accounts.settings.IncomExpendSettingsBean;
import com.mkjcstock.bean.invoice.warranty.WarrantyTermsBean;
import com.mkjcstock.dao.invoice.warranty.InvoiceWarrantyTermsDao;

public class InvoiceWarrantyService {

	final static Logger log = LogManager.getLogger(InvoiceWarrantyService.class);
	InvoiceWarrantyTermsDao nDao;

	private DBConnection db = new DBConnection();

	public InvoiceWarrantyService() {
		nDao = new InvoiceWarrantyTermsDao();
	}

	public WarrantyTermsBean getVendorInvoiceNumber(WarrantyTermsBean bb) {
		Connection con = null;
		try {
			con = db.getconnection();
			TransactionManager.begin(con);
			WarrantyTermsBean list = nDao.getVendorInvoiceNumber(con, bb);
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

	/*
	 * public List<WarrantyTermsBean> getWarrantyDetailsCheck(WarrantyTermsBean bb)
	 * { Connection con = null; try { con = db.getconnection();
	 * TransactionManager.begin(con); List<WarrantyTermsBean> list =
	 * nDao.getWarrantyDetailsCheck(con,bb); TransactionManager.commit(con); return
	 * list; } catch (Exception e) { TransactionManager.rollback(con); return null;
	 * } finally { TransactionManager.end(con); db.closeConnection(con); } }
	 */

	public WarrantyTermsBean addDetailedInvoiceDetails(WarrantyTermsBean bb) throws Exception {
		Connection con = null;
		try {
			log.info("InvoiceService : Invoice file started");
			if (bb == null) {
				throw new IllegalArgumentException("Invoice details is empty.");
			}
			con = db.getconnection();
			TransactionManager.begin(con);

			WarrantyTermsBean checkBeanValue = nDao.getWarrantyDetailsCheck(con, bb);
			if (checkBeanValue.getInvwaid() != null) {
				log.error("Already Exists on That generic item warranty information");
				TransactionManager.rollback(con);
				throw new IllegalArgumentException("Already exists on particular item warranty information");
			} else {
				WarrantyTermsBean getBeanValue = nDao.getVendorInvoiceNumber(con, bb);
				String vdrinvid = getBeanValue.getVdrinvid();

				WarrantyTermsBean existingBean = nDao.getVendorInvoiceDetails(con, bb);
				String invid = existingBean.getInvid();
				bb.setInvid(invid);
				bb.setVdrinvid(vdrinvid);

				WarrantyTermsBean result = nDao.addVdrInvocWarrantyDetals(con, bb);
				if (result == null) {
					TransactionManager.rollback(con);
					throw new RuntimeException("Failed to create the record.");
				}
				TransactionManager.commit(con);
				log.info("Warranty term added Successfully", result.getInvwaid());
				return result;
			}
		} catch (Exception e) {
			log.error("Exception in create the Warranty term detils", e);
			TransactionManager.rollback(con);
			throw e;
		} finally {
			TransactionManager.end(con);
			db.closeConnection(con);
			log.info("InvoiceWarrantyService : Creation Warranty term has been completed");
		}
	}

	public List<WarrantyTermsBean> getQuoteWarrantyDetails(WarrantyTermsBean bean) {
		Connection con = null;
		try {
			con = db.getconnection();
			TransactionManager.begin(con);
			List<WarrantyTermsBean> list = nDao.getQuoteWarrantyDetails(con, bean);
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

	public boolean deleteGenItemWarInfos(String invwaid) throws Exception {
		Connection con = null;
		try {
			log.info("InvoiceWarrantyService : deleteGenItemWarInfos started. " + "invwaid={}", invwaid);
			if (invwaid == null || invwaid.trim().isEmpty()) {
				throw new IllegalArgumentException("Generic Item Model Image ID is missing.");
			}
			con = db.getconnection();
			TransactionManager.begin(con);
			boolean deleted = nDao.deleteGenItemWarInfos(con, invwaid);
			if (!deleted) {
				throw new RuntimeException("Failed to delete Generic Item Model Image.");
			}
			TransactionManager.commit(con);
			log.info("Generic Item Model Image deleted successfully. " + "invwaid={}", invwaid);
			return true;
		} catch (Exception e) {
			log.error("Exception in deleteGenItemWarInfos(). " + "invwaid=" + invwaid, e);
			if (con != null) {
				try {
					TransactionManager.rollback(con);
				} catch (Exception rollbackException) {
					log.error("Error while rolling back delete transaction", rollbackException);
				}
			}
			throw e;
		} finally {
			if (con != null) {
				try {
					TransactionManager.end(con);
				} catch (Exception e) {
					log.error("Error while ending delete transaction", e);
				}
				db.closeConnection(con);
			}
			log.info("InvoiceWarrantyService : deleteGenItemWarInfos completed");
		}
	}

}