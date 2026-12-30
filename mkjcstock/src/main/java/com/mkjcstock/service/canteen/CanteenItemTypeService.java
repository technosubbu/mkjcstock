package com.mkjcstock.service.canteen;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.bean.canteen.ItemBean;
import com.mkjcstock.dao.canteen.CanteenDao;
import com.mkjcstock.dao.canteen.InvoiceOpenResult;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;
import com.mkjcstock.exception.DatabaseConnectionException;

public class CanteenItemTypeService {
	private static final Logger log = LogManager.getLogger(CanteenItemTypeService.class);
	private CanteenDao nDao;
	private DBConnection db;

	public CanteenItemTypeService() {
		nDao = new CanteenDao();
		db = new DBConnection();
	}

	public List<ItemBean> getCanteenItemTypes() {
		Connection con = null;
		try {
			log.info("CanteenItemTypeService : getCanteenItemTypes started");
			con = db.getconnection();
			TransactionManager.begin(con);
			List<ItemBean> list = nDao.getCanteenItemTypes(con);
			TransactionManager.commit(con);
			return list;
		} catch (Exception e) {
			log.error("Exception in getScheduleTypes()", e);
			TransactionManager.rollback(con);
			return null;
		} finally {
			TransactionManager.end(con);
			db.closeConnection(con);
			log.info("CanteenItemTypeService : getCanteenItemType completed");
		}
	}

	public ItemBean getCanteenItemTypeDetls(ItemBean bb) throws Exception {
		Connection con = null;
		try {
			log.info("CanteenItemTypeService : Calendar Item Type Details Maintained has been started");
			if (bb == null) {
				throw new IllegalArgumentException("Calendar Item Type details is empty.");
			}
			con = db.getconnection();
			TransactionManager.begin(con);
			// --- 1. DUPLICATE CHECK LOGIC ---
			ItemBean existingBean = nDao.getCanteenItemTypeDetls(con, bb);
			if (existingBean != null) {
				log.info("Canteen Item Type Details already exists. ", existingBean.getItemid());
				TransactionManager.rollback(con);
				throw new IllegalArgumentException(
						"Canteen Item Type Details already exist (ID: " + existingBean.getItemid() + ").");
			}
			// ---INSERT NEW RECORD---
			ItemBean result = nDao.insertCanteenItemType(con, bb);
			if (result == null || result.getItemid() == null) {
				TransactionManager.rollback(con);
				throw new RuntimeException("Failed to create record.");
			}
			TransactionManager.commit(con);
			log.info("Canteen Item Type Created successfully. : {}", result.getItemid());
			return result;
		} catch (IllegalArgumentException e) {
			throw e;
		} catch (Exception e) {
			log.error("Exception in create Canteen Item Type", e);
			if (con != null) {
				TransactionManager.rollback(con);
			}
			throw e;
		} finally {
			if (con != null) {
				TransactionManager.end(con);
				db.closeConnection(con);
			}
			log.info("Canteen Item Type Details completed");
		}
	}

	public ItemBean getCanteenItemNameBasedonIDDetls(ItemBean bean) throws Exception {
		if (bean == null || bean.getItemid() == null || bean.getItemid().trim().isEmpty()) {
			throw new IllegalArgumentException("Canteen Item ID is required.");
		}
		Connection con = null;
		try {
			log.info("Fetching canteen item by ID");
			con = db.getconnection();
			if (con == null) {
				throw new SQLException("Database connection is null.");
			}
			TransactionManager.begin(con);
			ItemBean result = nDao.getCanteenItemNameBasedonIDDetls(con, bean);
			TransactionManager.commit(con);
			return result;
		} catch (Exception e) {
			log.error("Error fetching canteen item by ID", e);
			if (con != null) {
				TransactionManager.rollback(con);
			}
			throw e;
		} finally {
			if (con != null) {
				TransactionManager.end(con);
				db.closeConnection(con);
			}
		}
	}

	public ItemBean addCanteenItemTypeDetails(ItemBean bean) throws Exception {
		Connection con = null;
		boolean transactionCompleted = false;
		try {
			log.info("Canteen Item Type Service: Add started");
			// 1. Validate input
			if (bean == null) {
				throw new IllegalArgumentException("Canteen Item name details are empty.");
			}
			if (bean.getItemname() == null || bean.getItemname().trim().isEmpty()) {
				throw new IllegalArgumentException("Canteen Item name is required.");
			}
			// 2. Get database connection
			con = db.getconnection();
			if (con == null) {
				throw new SQLException("Database connection is null.");
			}
			// 3. Start transaction
			con.setAutoCommit(false);
			// 4. Check duplicate item name
			boolean exists = nDao.checkItemName(con, bean);
			if (exists) {
				throw new IllegalArgumentException("Canteen Item name already exists.");
			}
			// 5. Insert item details
			ItemBean result = nDao.insertCanteenItemType(con, bean);
			if (result == null || result.getItemid() == null) {
				throw new SQLException("Failed to create Canteen Item name.");
			}
			// 6. Commit transaction
			con.commit();
			transactionCompleted = true;

			log.info("Canteen Item name added successfully. itemid={}", result.getItemid());
			return result;
		} catch (Exception e) {
			log.error("Exception in addCanteenItemTypeDetails()", e);
			// 7. Rollback only once
			if (con != null && !transactionCompleted) {
				try {
					if (!con.getAutoCommit()) {
						con.rollback();
					}
				} catch (SQLException rollbackEx) {
					log.error("Transaction rollback failed", rollbackEx);
					e.addSuppressed(rollbackEx);
				}
			}
			throw e;
		} finally {
			// 8. Close connection
			if (con != null) {
				try {
					db.closeConnection(con);
				} catch (Exception closeEx) {
					log.error("Error closing database connection", closeEx);
				}
			}
			log.info("Canteen Item Type Service: Add completed");
		}
	}

	public ItemBean insertCanteenItemType1(ItemBean bb) throws Exception {
		Connection con = null;
		try {
			log.info("Canteen Item Type Service : Event Creation has been started");
			if (bb == null) {
				throw new IllegalArgumentException("Event Creation details is empty.");
			}
			con = db.getconnection();
			TransactionManager.begin(con);
			// --- 1. INSERT NEW RECORD ---
			System.out.println("ths is service layer " + bb.getItemname());
			ItemBean result = nDao.insertCanteenItemType(con, bb);
			if (result == null || result.getItemid() == null) {
				TransactionManager.rollback(con);
				throw new RuntimeException("Failed to create record.");
			}
			TransactionManager.commit(con);
			log.info("Event Created successfully. : {}", result.getItemid());
			return result;

		} catch (IllegalArgumentException e) {
			// Propagate validation/duplicate exception directly up to the servlet
			// controller layer
			throw e;
		} catch (Exception e) {
			log.error("Exception in Event Creation", e);
			if (con != null) {
				TransactionManager.rollback(con);
			}
			throw e;
		} finally {
			if (con != null) {
				TransactionManager.end(con);
				db.closeConnection(con);
			}
			log.info("Event Creation Details completed");
		}
	}

	public boolean updateCanteenItemType(ItemBean bean) {
		Connection con = null;
		// Safety check to prevent NullPointerExceptions during initial state logging
		String itemid = (bean != null) ? bean.getItemid() : null;
		log.debug("Service starting Update Item Type details update process. Target itemid: {}", itemid);
		try {
			con = db.getconnection();
			log.trace("Database connection successfully established for itemid: {}", itemid);
			TransactionManager.begin(con);
			log.trace("Transaction context initiated for itemid: {}", itemid);
			// Pass connection context to the DAO layer
			boolean status = nDao.updateCanteenItemType(con, bean);
			if (status) {
				TransactionManager.commit(con);
				log.info("Item Type details updated and committed successfully. itemid: {}", itemid);
			} else {
				TransactionManager.rollback(con);
				log.warn("DAO reported zero rows affected. Transaction rolled back. itemid: {}", itemid);
			}
			return status;
		} catch (Exception e) {
			TransactionManager.rollback(con);
			log.error(
					"Critical error encountered during Created Item Type details update. Transaction rolled back. itemid: {}",
					itemid, e);
			return false;

		} finally {
			try {
				TransactionManager.end(con);
				log.trace("Transaction context finalized cleanly for itemid: {}", itemid);
			} catch (Exception ex) {
				log.error("Failed to cleanly finalize transaction context for itemid: {}", itemid, ex);
			}
			try {
				db.closeConnection(con);
				log.trace("Database connection returned to pool for itemid: {}", itemid);
			} catch (Exception ex) {
				log.error("Failed to close database connection for itemid: {}", itemid, ex);
			}
		}
	}

	public ItemBean addCanteenInvoiceItemTypeDetails(ItemBean bean) throws Exception {
		Connection con = null;
		boolean transactionCompleted = false;
		try {
			log.info("Canteen Item Invoice Entry Service: Add started");
			// 1. Validate input
			if (bean == null) {
				throw new IllegalArgumentException("Canteen Item Invoice Entry details are empty.");
			}
			if (bean.getItemid() == null || bean.getItemid().trim().isEmpty()) {
				throw new IllegalArgumentException("Canteen Item is not selected.");
			}
			// 2. Get database connection
			con = db.getconnection();
			if (con == null) {
				throw new SQLException("Database connection is null.");
			}
			// 3. Start transaction
			con.setAutoCommit(false);
			// 4. Insert item details
			ItemBean result = nDao.addCanteenInvoiceItemTypeDetails(con, bean);
			if (result == null || result.getCinid() == null) {
				throw new SQLException("Failed to create Canteen Item name.");
			}
			// 5. Commit transaction
			con.commit();
			transactionCompleted = true;
			log.info("Canteen Item name added successfully. itemid={}", result.getItemid());
			return result;
		} catch (Exception e) {
			log.error("Exception in addCanteenItemTypeDetails()", e);
			// 6. Rollback only once
			if (con != null && !transactionCompleted) {
				try {
					if (!con.getAutoCommit()) {
						con.rollback();
					}
				} catch (SQLException rollbackEx) {
					log.error("Transaction rollback failed", rollbackEx);
					e.addSuppressed(rollbackEx);
				}
			}
			throw e;
		} finally {
			// 7. Close connection
			if (con != null) {
				try {
					db.closeConnection(con);
				} catch (Exception closeEx) {
					log.error("Error closing database connection", closeEx);
				}
			}
			log.info("Canteen Item Type Service: Add completed");
		}
	}

	public List<ItemBean> getCanteenItemInvoiceDetails(ItemBean beanvalue) {
		Connection con = null;
		try {
			log.info("CanteenItemTypeService : getCanteenItemTypes started");
			con = db.getconnection();
			TransactionManager.begin(con);
			List<ItemBean> list = nDao.getCanteenItemInvoiceDetails(con, beanvalue);
			TransactionManager.commit(con);
			return list;
		} catch (Exception e) {
			log.error("Exception in Canteen Item Type()", e);
			TransactionManager.rollback(con);
			return null;
		} finally {
			TransactionManager.end(con);
			db.closeConnection(con);
			log.info("CanteenItemTypeService : getCanteenItemType completed");
		}
	}

	public List<ItemBean> getUniqueCanteenItemInvoiceDetails(ItemBean beanvalue) {
		Connection con = null;
		try {
			log.info("CanteenItemTypeService : getCanteenItemTypes started");
			con = db.getconnection();
			TransactionManager.begin(con);
			List<ItemBean> list = nDao.getUniqueCanteenItemInvoiceDetails(con, beanvalue);
			TransactionManager.commit(con);
			return list;
		} catch (Exception e) {
			log.error("Exception in Canteen Item Type()", e);
			TransactionManager.rollback(con);
			return null;
		} finally {
			TransactionManager.end(con);
			db.closeConnection(con);
			log.info("CanteenItemTypeService : getCanteenItemType completed");
		}
	}

	public boolean deleteCanteenInvoiceEntry(ItemBean bbean) {
		boolean allDeletionsSuccessful = true;
		String cinid = bbean.getCinid();
		if (cinid == null || cinid.trim().isEmpty()) {
			log.warn("Service: Attempt to delete Canteen Item Invoice Details with null");
			return false;
		}
		String[] idsToDelete = cinid.split(",");
		for (String id : idsToDelete) {
			String trimmedId = id.trim();
			if (trimmedId.isEmpty()) {
				log.warn("Service: Encountered an empty ID. Skipping execution block.");
				continue;
			}
			ItemBean currentDeleteBean = new ItemBean();
			currentDeleteBean.setCinid(trimmedId);
			boolean currentDeletionStatus = false;
			Connection con = null;
			try {
				con = db.getconnection();
				TransactionManager.begin(con);
				currentDeletionStatus = nDao.deleteCanteenInvoiceEntry(con, currentDeleteBean);
				if (currentDeletionStatus) {
					TransactionManager.commit(con);
					log.info(
							"Service: Successfully deleted Canteen Item Invoice Type Details record and committed transaction. ID: {}",
							trimmedId);
				} else {
					TransactionManager.rollback(con);
					log.warn(
							"Service: Failed to delete Canteen Item Invoice Type Details record or zero rows affected. Transaction rolled back. ID: {}",
							trimmedId);
					allDeletionsSuccessful = false;
				}
			} catch (DatabaseConnectionException e) {
				TransactionManager.rollback(con);
				log.error(
						"Service: Database error while deleting Canteen Item Invoice Type Details. Transaction rolled back. ID: {}",
						trimmedId, e);

				allDeletionsSuccessful = false;
			} catch (Exception e) {
				TransactionManager.rollback(con);
				log.error(
						"Service: Unexpected error while deleting Canteen Item Invoice Type Details. Transaction rolled back. ID: {}",
						trimmedId, e);
				allDeletionsSuccessful = false;
			} finally {
				try {
					TransactionManager.end(con);
				} catch (Exception ex) {
					log.error("Error ending context for ID: {}", trimmedId, ex);
				}
				try {
					db.closeConnection(con);
				} catch (Exception ex) {
					log.error("Error releasing connection for ID: {}", trimmedId, ex);
				}
			}
		}
		return allDeletionsSuccessful;
	}

	public List<ItemBean> getDateBasedInvoiceDetails(ItemBean bean) {
		Connection con = null;
		try {
			con = db.getconnection();
			TransactionManager.begin(con);
			List<ItemBean> list = nDao.getDateBasedInvoiceDetails(con, bean);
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

	public List<ItemBean> getTempBillEntryDetails(ItemBean bean) {
		Connection con = null;
		try {
			con = db.getconnection();
			TransactionManager.begin(con);
			List<ItemBean> list = nDao.getTempBillEntryDetails(con, bean);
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

	public ItemBean createInvoiceBillingDetails(ItemBean bean) throws Exception {
		Connection con = null;
		boolean transactionCompleted = false;
		try {
			log.info("Canteen Item Type Service: Add started");
			// 1. Validate input
			if (bean == null) {
				throw new IllegalArgumentException("Canteen Item name details are empty.");
			}
			if (bean.getItemid() == null || bean.getItemid().trim().isEmpty()) {
				throw new IllegalArgumentException("Canteen Item name is required.");
			}
			// 2.Get database connection
			con = db.getconnection();
			if (con == null) {
				throw new SQLException("Database connection is null.");
			}
			// 3. Start transaction
			con.setAutoCommit(false);
			// 4. Check duplicate item name
			boolean exists = nDao.checkItemExistsBilling(con, bean);
			if (exists) {
				throw new IllegalArgumentException("Canteen Billing item name already exists.");
			}
			// 5. Insert item details
			ItemBean result = nDao.createInvoiceBillingDetails(con, bean);
			if (result == null || result.getTbeid() == null) {
				throw new SQLException("Failed to create Canteen Item name.");
			}
			// 6. Commit transaction
			con.commit();
			transactionCompleted = true;
			log.info("Canteen Item name added successfully. tbeid={}", result.getTbeid());
			return result;
		} catch (Exception e) {
			log.error("Exception in addCanteenItemTypeDetails()", e);
			// 7. Rollback only once
			if (con != null && !transactionCompleted) {
				try {
					if (!con.getAutoCommit()) {
						con.rollback();
					}
				} catch (SQLException rollbackEx) {
					log.error("Transaction rollback failed", rollbackEx);
					e.addSuppressed(rollbackEx);
				}
			}
			throw e;
		} finally {
			// 8. Close connection
			if (con != null) {
				try {
					db.closeConnection(con);
				} catch (Exception closeEx) {
					log.error("Error closing database connection", closeEx);
				}
			}
			log.info("Canteen Item Type Service: Add completed");
		}
	}

	public boolean deleteMkjcCanteenInvoiceEntry(ItemBean bbean) {
		boolean allDeletionsSuccessful = true;
		String tbeid = bbean.getTbeid();
		if (tbeid == null || tbeid.trim().isEmpty()) {
			log.warn("Service: Attempt to delete Bill Details with null");
			return false;
		}
		String[] idsToDelete = tbeid.split(",");
		for (String id : idsToDelete) {
			String trimmedId = id.trim();
			if (trimmedId.isEmpty()) {
				log.warn("Service: Encountered an empty ID. Skipping execution block.");
				continue;
			}
			ItemBean currentDeleteBean = new ItemBean();
			currentDeleteBean.setTbeid(trimmedId);
			boolean currentDeletionStatus = false;
			Connection con = null;
			try {
				con = db.getconnection();
				TransactionManager.begin(con);
				currentDeletionStatus = nDao.deleteMkjcCanteenInvoiceEntry(con, currentDeleteBean);
				if (currentDeletionStatus) {
					TransactionManager.commit(con);
					log.info(
							"Service: Successfully deleted Bill Entry Details record and committed transaction. ID: {}",
							trimmedId);
				} else {
					TransactionManager.rollback(con);
					log.warn(
							"Service: Failed to delete Bill Entry Details record or zero rows affected. Transaction rolled back. ID: {}",
							trimmedId);
					allDeletionsSuccessful = false;
				}
			} catch (DatabaseConnectionException e) {
				TransactionManager.rollback(con);
				log.error(
						"Service: Database error while deleting Bill Entry Type Details. Transaction rolled back. ID: {}",
						trimmedId, e);

				allDeletionsSuccessful = false;
			} catch (Exception e) {
				TransactionManager.rollback(con);
				log.error(
						"Service: Unexpected error while deleting Bill Entry Type Details. Transaction rolled back. ID: {}",
						trimmedId, e);
				allDeletionsSuccessful = false;
			} finally {
				try {
					TransactionManager.end(con);
				} catch (Exception ex) {
					log.error("Error ending context for ID: {}", trimmedId, ex);
				}
				try {
					db.closeConnection(con);
				} catch (Exception ex) {
					log.error("Error releasing connection for ID: {}", trimmedId, ex);
				}
			}
		}
		return allDeletionsSuccessful;
	}

	public int moveTempBillToPermanent(Connection con, ItemBean beanValue) throws SQLException {

		CanteenDao dao = new CanteenDao();
		boolean originalAutoCommit = con.getAutoCommit();
		try {
			con.setAutoCommit(false);
			int billno = dao.moveTempBillToPermanent(con, beanValue);
			if (billno == 0) {
				con.rollback();
				return 0;
			}
			con.commit();
			return billno;
		} catch (SQLException e) {
			try {
				con.rollback();
			} catch (SQLException rollbackError) {
				e.addSuppressed(rollbackError);
			}

			throw e;

		} finally {

			con.setAutoCommit(originalAutoCommit);
		}
	}

	public List<ItemBean> getPermaBillEntryDetails(ItemBean bean) {

	    Connection con = null;

	    try {
	        con = db.getconnection();

	        TransactionManager.begin(con);

	        List<ItemBean> list =
	            nDao.getPermaBillEntryDetails(con, bean);

	        TransactionManager.commit(con);

	        return list;

	    } catch (Exception e) {

	        TransactionManager.rollback(con);
	        e.printStackTrace();

	        return new ArrayList<>();

	    } finally {

	        TransactionManager.end(con);
	        db.closeConnection(con);
	    }
	}
	
	public List<ItemBean> getTodayPermaBillEntryDetails(ItemBean bean) {

	    Connection con = null;

	    try {
	        con = db.getconnection();

	        TransactionManager.begin(con);

	        List<ItemBean> list =
	            nDao.getTodayPermaBillEntryDetails(con, bean);

	        TransactionManager.commit(con);

	        return list;

	    } catch (Exception e) {

	        TransactionManager.rollback(con);
	        e.printStackTrace();

	        return new ArrayList<>();

	    } finally {

	        TransactionManager.end(con);
	        db.closeConnection(con);
	    }
	}

	public List<ItemBean> getPermaBillFullEntryDetails(ItemBean bean) {
		Connection con = null;
		try {
			con = db.getconnection();
			TransactionManager.begin(con);
			List<ItemBean> list = nDao.getPermaBillIndividualItems(con, bean.getBillno());
			TransactionManager.commit(con);
			return list;
		} catch (Exception e) {
			TransactionManager.rollback(con);
			log.error("Error retrieving Permanent Bill Full Entry Details", e);
			return new ArrayList<>();
		} finally {
			TransactionManager.end(con);
			db.closeConnection(con);
		}
	}

	public boolean deleteMkjcCanBillHistory(ItemBean bbean) {
		boolean allDeletionsSuccessful = true;
		String billno = bbean.getBillno();
		if (billno == null || billno.trim().isEmpty()) {
			log.warn("Service: Attempt to delete Bill Details with null");
			return false;
		}
		String[] idsToDelete = billno.split(",");
		for (String id : idsToDelete) {
			String trimmedId = id.trim();
			if (trimmedId.isEmpty()) {
				log.warn("Service: Encountered an empty ID. Skipping execution block.");
				continue;
			}
			ItemBean currentDeleteBean = new ItemBean();
			currentDeleteBean.setBillno(trimmedId);
			boolean currentDeletionStatus = false;
			Connection con = null;
			try {
				con = db.getconnection();
				TransactionManager.begin(con);
				currentDeletionStatus = nDao.deleteMkjcCanBillHistory(con, currentDeleteBean);
				if (currentDeletionStatus) {
					TransactionManager.commit(con);
					log.info(
							"Service: Successfully deleted Bill Entry Details record and committed transaction. ID: {}",
							trimmedId);
				} else {
					TransactionManager.rollback(con);
					log.warn(
							"Service: Failed to delete Bill Entry Details record or zero rows affected. Transaction rolled back. ID: {}",
							trimmedId);
					allDeletionsSuccessful = false;
				}
			} catch (DatabaseConnectionException e) {
				TransactionManager.rollback(con);
				log.error(
						"Service: Database error while deleting Bill Entry Type Details. Transaction rolled back. ID: {}",
						trimmedId, e);

				allDeletionsSuccessful = false;
			} catch (Exception e) {
				TransactionManager.rollback(con);
				log.error(
						"Service: Unexpected error while deleting Bill Entry Type Details. Transaction rolled back. ID: {}",
						trimmedId, e);
				allDeletionsSuccessful = false;
			} finally {
				try {
					TransactionManager.end(con);
				} catch (Exception ex) {
					log.error("Error ending context for ID: {}", trimmedId, ex);
				}
				try {
					db.closeConnection(con);
				} catch (Exception ex) {
					log.error("Error releasing connection for ID: {}", trimmedId, ex);
				}
			}
		}
		return allDeletionsSuccessful;
	}

	public boolean deleteCanteenItemNameTypeValue(ItemBean bbean) {
		boolean allDeletionsSuccessful = true;
		String itemid = bbean.getItemid();
		if (itemid == null || itemid.trim().isEmpty()) {
			log.warn("Service: Attempt to delete Item Details with null");
			return false;
		}
		String[] idsToDelete = itemid.split(",");
		for (String id : idsToDelete) {
			String trimmedId = id.trim();
			if (trimmedId.isEmpty()) {
				log.warn("Service: Encountered an empty ID. Skipping execution block.");
				continue;
			}
			ItemBean currentDeleteBean = new ItemBean();
			currentDeleteBean.setItemid(trimmedId);
			boolean currentDeletionStatus = false;
			Connection con = null;
			try {
				con = db.getconnection();
				TransactionManager.begin(con);
				currentDeletionStatus = nDao.deleteCanteenItemNameTypeValue(con, currentDeleteBean);
				if (currentDeletionStatus) {
					TransactionManager.commit(con);
					log.info("Service: Successfully deleted Item Details record and committed transaction. ID: {}",
							trimmedId);
				} else {
					TransactionManager.rollback(con);
					log.warn(
							"Service: Failed to delete Item Details record or zero rows affected. Transaction rolled back. ID: {}",
							trimmedId);
					allDeletionsSuccessful = false;
				}
			} catch (DatabaseConnectionException e) {
				TransactionManager.rollback(con);
				log.error(
						"Service: Database error while deleting Item Entry Type Details. Transaction rolled back. ID: {}",
						trimmedId, e);

				allDeletionsSuccessful = false;
			} catch (Exception e) {
				TransactionManager.rollback(con);
				log.error(
						"Service: Unexpected error while deleting Item Entry Type Details. Transaction rolled back. ID: {}",
						trimmedId, e);
				allDeletionsSuccessful = false;
			} finally {
				try {
					TransactionManager.end(con);
				} catch (Exception ex) {
					log.error("Error ending context for ID: {}", trimmedId, ex);
				}
				try {
					db.closeConnection(con);
				} catch (Exception ex) {
					log.error("Error releasing connection for ID: {}", trimmedId, ex);
				}
			}
		}
		return allDeletionsSuccessful;
	}

	public List<ItemBean> getPermaBillEntryDetailsforAdmin(ItemBean bean) {
		Connection con = null;
		try {
			con = db.getconnection();
			TransactionManager.begin(con);
			List<ItemBean> list = nDao.getPermaBillEntryDetailsforAdmin(con, bean);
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

	public InvoiceOpenResult updateInvoiceOpenforOrders(ItemBean bean) {
		Connection con = null;
		try {
			con = db.getconnection();
			TransactionManager.begin(con);
			InvoiceOpenResult result = nDao.updateInvoiceOpenforOrders(con, bean);
			if (result == InvoiceOpenResult.OPENED) {
				TransactionManager.commit(con);
				log.info("Invoice opened successfully. cinid: {}", bean.getInvoiceno());
			} else {
				TransactionManager.rollback(con);
				log.warn("Invoice opening skipped. cinid: {}, result: {}", bean.getInvoiceno(), result);
			}
			return result;
		} catch (Exception e) {
			TransactionManager.rollback(con);
			log.error("Error opening invoice. cinid: {}", bean.getInvoiceno(), e);
			return InvoiceOpenResult.ERROR;
		} finally {
			try {
				TransactionManager.end(con);
			} catch (Exception ex) {
				log.error("Transaction cleanup failed", ex);
			}
			try {
				db.closeConnection(con);
			} catch (Exception ex) {
				log.error("Database connection cleanup failed", ex);
			}
		}
	}

	public InvoiceOpenResult updateOpenInvoiceCloseforOrders(ItemBean bean) {

	    Connection con = null;

	    try {

	        con = db.getconnection();

	        TransactionManager.begin(con);

	        InvoiceOpenResult result =
	                nDao.updateOpenInvoiceCloseforOrders(con, bean);

	        if (result == InvoiceOpenResult.CLOSED) {

	            TransactionManager.commit(con);

	            log.info("Invoice closed successfully. cinid: {}, date: {}",
	                    bean.getCinid(), bean.getDatevalue());

	        } else {

	            TransactionManager.rollback(con);

	            log.warn("Invoice closing skipped. cinid: {}, date: {}, result: {}",
	                    bean.getCinid(), bean.getDatevalue(), result);
	        }

	        return result;

	    } catch (Exception e) {

	        TransactionManager.rollback(con);

	        log.error("Error closing invoice. cinid: {}",
	                bean.getCinid(), e);

	        return InvoiceOpenResult.ERROR;

	    } finally {

	        try {

	            TransactionManager.end(con);

	        } catch (Exception ex) {

	            log.error("Transaction cleanup failed", ex);
	        }

	        try {

	            db.closeConnection(con);

	        } catch (Exception ex) {

	            log.error("Database connection cleanup failed", ex);
	        }
	    }
	}


	public List<ItemBean> getInvoiceBasedDetails(ItemBean bean) {
		Connection con = null;
		try {
			con = db.getconnection();
			TransactionManager.begin(con);
			List<ItemBean> list = nDao.getInvoiceBasedDetails(con, bean);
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

	public List<ItemBean> getSalesBasedDetails(ItemBean bean) {
		Connection con = null;
		try {
			con = db.getconnection();
			TransactionManager.begin(con);
			List<ItemBean> list = nDao.getSalesBasedDetails(con, bean);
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

	public InvoiceOpenResult updateCinidOpenforOrders(ItemBean bean) {
	    Connection con = null;
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        InvoiceOpenResult result =
	            nDao.updateCinidOpenforOrders(con, bean);
	        if (result == InvoiceOpenResult.OPENED) {
	            TransactionManager.commit(con);
	            log.info("Invoice opened successfully. cinid: {}",
	                    bean.getCinid());
	        } else {
	            TransactionManager.rollback(con);
	            log.warn("Invoice opening skipped. cinid: {}, result: {}",
	                    bean.getCinid(), result);
	        }
	        return result;
	    } catch (Exception e) {
	        TransactionManager.rollback(con);
	        log.error("Error opening invoice. cinid: {}",
	                bean.getCinid(), e);
	        return InvoiceOpenResult.ERROR;
	    } finally {
	        try {
	            TransactionManager.end(con);
	        } catch (Exception ex) {
	            log.error("Transaction cleanup failed", ex);
	        }
	        try {
	            db.closeConnection(con);
	        } catch (Exception ex) {
	            log.error("Database connection cleanup failed", ex);
	        }
	    }
	}
	public List<ItemBean> getDateBasOpendClosed(ItemBean bean) {
		Connection con = null;
		try {
			con = db.getconnection();
			TransactionManager.begin(con);
			List<ItemBean> list = nDao.getDateBasOpendClosed(con, bean);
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
	
	public List<ItemBean> getCafeUniqueInvoiceDetails(ItemBean bbean)
	{
		return nDao.getCafeUniqueInvoiceDetails(bbean);
	}
	public List<ItemBean> getCafeInvoiceDetails(ItemBean bbean)
	{
		return nDao.getCafeInvoiceDetails(bbean);
	}
	public InvoiceOpenResult updateInvoiceReturnItems(ItemBean bean) {
	    Connection con = null;
	    try {
	        con = db.getconnection();
	        if (con == null) {
	            throw new SQLException("Database connection is null.");
	        }
	        TransactionManager.begin(con);
	        InvoiceOpenResult result =
	                nDao.updateInvoiceReturnItems(con, bean);
	        if (result == InvoiceOpenResult.RETURNED) {
	            TransactionManager.commit(con);
	            log.info("Item return successful. cinid: {}, quantity: {}",
	            bean.getCinid(), bean.getRetitemqty());
	        } else {
	            TransactionManager.rollback(con);
	            log.warn("Item return failed. cinid: {}, result: {}",
	            bean.getCinid(), result);
	        }
	        return result;
	    } catch (Exception e) {
	        log.error("DATABASE ERROR in updateInvoiceReturnItems. cinid: {}, date: {}",
	                bean.getCinid(), bean.getDatevalue(), e);
	        if (con != null) {
	            try {
	                TransactionManager.rollback(con);
	            } catch (Exception rollbackEx) {
	                log.error("Rollback failed.", rollbackEx);
	            }
	        }
	        return InvoiceOpenResult.ERROR;
	    } finally {
	        if (con != null) {
	            try {
	                TransactionManager.end(con);
	            } catch (Exception e) {
	                log.error("Transaction cleanup failed.", e);
	            }
	            try {
	                db.closeConnection(con);
	            } catch (Exception e) {
	                log.error("Connection closing failed.", e);
	            }
	        }
	    }
	}
	
	public List<ItemBean> getCanteenReturnItemCheck(ItemBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Item Return Details are empty");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Item Return Details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<ItemBean> list =
	        		nDao.getCanteenReturnItemCheck(con,bb);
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
		
	public List<ItemBean> getCanteenReturnItemDetails(ItemBean bb) {
	    Connection con = null;
	   try {
	 	   log.info(" Canteen Return Item Details ");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Canteen Return Item Details ");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<ItemBean> list =
	        		nDao.getCanteenReturnItemDetails(con,bb);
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
	
	public boolean deleteCanteenReturnItemDetails(ItemBean bbean) {
		boolean allDeletionsSuccessful = true;
		String careid = bbean.getCareid();
		if (careid == null || careid.trim().isEmpty()) {
			log.warn("Service: Attempt to delete Canteen Return Item Details with null");
			return false;
		}
		String[] idsToDelete = careid.split(",");
		for (String id : idsToDelete) {
			String trimmedId = id.trim();
			if (trimmedId.isEmpty()) {
				log.warn("Service: Encountered an empty ID. Skipping execution block.");
				continue;
			}
			ItemBean currentDeleteBean = new ItemBean();
			currentDeleteBean.setCareid(trimmedId);
			boolean currentDeletionStatus = false;
			Connection con = null;
			try {
				con = db.getconnection();
				TransactionManager.begin(con);
				currentDeletionStatus = nDao.deleteCanteenReturnItemDetails(con, currentDeleteBean);
				if (currentDeletionStatus) {
					TransactionManager.commit(con);
					log.info("Service: Successfully deleted Canteen Return Item Details record and committed transaction. ID: {}",
							trimmedId);
				} else {
					TransactionManager.rollback(con);
					log.warn("Service: Failed to delete Canteen Return Item Details record or zero rows affected. Transaction rolled back. ID: {}",
							trimmedId);
					allDeletionsSuccessful = false;
				}
			} catch (DatabaseConnectionException e) {
				TransactionManager.rollback(con);
				log.error(
						"Service: Database error while deleting Canteen Return Item Details. Transaction rolled back. ID: {}",
						trimmedId, e);
				allDeletionsSuccessful = false;
			} catch (Exception e) {
				TransactionManager.rollback(con);
				log.error(
						"Service: Unexpected error while deleting Canteen Return Item Details. Transaction rolled back. ID: {}",
						trimmedId, e);
				allDeletionsSuccessful = false;
			} finally {
				try {
					TransactionManager.end(con);
				} catch (Exception ex) {
					log.error("Error ending context for ID: {}", trimmedId, ex);
				}
				try {
					db.closeConnection(con);
				} catch (Exception ex) {
					log.error("Error releasing connection for ID: {}", trimmedId, ex);
				}
			}
		}
		return allDeletionsSuccessful;
	}
	
	public int getTodayPermaBillCount() {
	    Connection con = null;
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        int count = nDao.getTodayPermaBillCount(con);
	        TransactionManager.commit(con);
	        return count;
	    } catch (Exception e) {
	        TransactionManager.rollback(con);
	        log.error("Error retrieving today's permanent bill count", e);
	        return 0;
	    } finally {
	        TransactionManager.end(con);
	        db.closeConnection(con);
	    }
	}
	
	public double getTodayTotalPurchaseAmount() {
	    Connection con = null;
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        double count = nDao.getTodayTotalPurchaseAmount(con);
	        TransactionManager.commit(con);
	        return count;
	    } catch (Exception e) {
	        TransactionManager.rollback(con);
	        log.error("Error retrieving today's permanent bill count", e);
	        return 0;
	    } finally {
	        TransactionManager.end(con);
	        db.closeConnection(con);
	    }
	}
	
	public double getTodayTotalPurchaseItemCount() {
	    Connection con = null;
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        double totalCount = nDao.getTodayTotalPurchaseItemCount(con);
	        TransactionManager.commit(con);
	        return totalCount;
	    } catch (Exception e) {
	        TransactionManager.rollback(con);
	        log.error("Error retrieving today's total purchase item count", e);
	        return 0.0;
	    } finally {
	        TransactionManager.end(con);
	        db.closeConnection(con);
	    }
	}
	
	public double getCurrentMonthTotalPurchaseAmount() {
	    Connection con = null;
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        double totalCount = nDao.getCurrentMonthTotalPurchaseAmount(con);
	        TransactionManager.commit(con);
	        return totalCount;
	    } catch (Exception e) {
	        TransactionManager.rollback(con);
	        log.error("Error retrieving today's total purchase item count", e);
	        return 0.0;
	    } finally {
	        TransactionManager.end(con);
	        db.closeConnection(con);
	    }
	}
		
	public double getTodayTotalItemsOpened() {
	    Connection con = null;
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        double totalCount = nDao.getTodayTotalItemsOpened(con);
	        TransactionManager.commit(con);
	        return totalCount;
	    } catch (Exception e) {
	        TransactionManager.rollback(con);
	        log.error("Error retrieving today's total purchase item count", e);
	        return 0.0;
	    } finally {
	        TransactionManager.end(con);
	        db.closeConnection(con);
	    }
	}
	
	public double getTodayTotalSalesAmount() {
	    Connection con = null;
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        double count = nDao.getTodayTotalSalesAmount(con);
	        TransactionManager.commit(con);
	        return count;
	    } catch (Exception e) {
	        TransactionManager.rollback(con);
	        log.error("Error retrieving today's total sales bills amount", e);
	        return 0;
	    } finally {
	        TransactionManager.end(con);
	        db.closeConnection(con);
	    }
	}
	
	public double getTodayTotalSalesItemCount() {
	    Connection con = null;
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        double count = nDao.getTodayTotalSalesItemCount(con);
	        TransactionManager.commit(con);
	        return count;
	    } catch (Exception e) {
	        TransactionManager.rollback(con);
	        log.error("Error retrieving today's total sales bills amount", e);
	        return 0;
	    } finally {
	        TransactionManager.end(con);
	        db.closeConnection(con);
	    }
	}
	
	public double getCurrentMonthTotalSalesAmount() {
	    Connection con = null;
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        double totalCount = nDao.getCurrentMonthTotalSalesAmount(con);
	        TransactionManager.commit(con);
	        return totalCount;
	    } catch (Exception e) {
	        TransactionManager.rollback(con);
	        log.error("Error retrieving today's total purchase item count", e);
	        return 0.0;
	    } finally {
	        TransactionManager.end(con);
	        db.closeConnection(con);
	    }
	}
	
	public double getTodayTotalItemsClosed() {
	    Connection con = null;
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        double totalCount = nDao.getTodayTotalItemsClosed(con);
	        TransactionManager.commit(con);
	        return totalCount;
	    } catch (Exception e) {
	        TransactionManager.rollback(con);
	        log.error("Error retrieving today's total purchase item count", e);
	        return 0.0;
	    } finally {
	        TransactionManager.end(con);
	        db.closeConnection(con);
	    }
	}
	
	public List<ItemBean> getTodayOpendClosed(ItemBean bean) {
		Connection con = null;
		try {
			con = db.getconnection();
			TransactionManager.begin(con);
			List<ItemBean> list = nDao.getTodayOpendClosed(con, bean);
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
	
	public List<ItemBean> getTodayVendorWiseSummary(ItemBean bean) {
		Connection con = null;
		try {
			con = db.getconnection();
			TransactionManager.begin(con);
			List<ItemBean> list = nDao.getTodayVendorWiseSummary(con, bean);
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
	
	public boolean updateCafeItemPhoto(ItemBean bb) {
		boolean updateResult = false;
	    try {
	        updateResult = nDao.updateItemPhotoDetail(bb);
	        if (updateResult) {
	            log.info("Service layer: Item details for updated successfully.");
	        } else {
	            log.warn("Service layer: Item with id '" + bb.getItemid()+ "' not found for update.");
	            log.error("Item with ID " + bb.getItemid() + " not found for update.");
	        }
	    	} catch (DatabaseConnectionException e) {
	        log.error("Service layer: DAO error occurred for Item name " + bb.getItemid(), e);
	        Throwable cause = e.getCause();
	        if (cause instanceof SQLException) {
	            SQLException sqlEx = (SQLException) cause;
	            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
	                log.warn("Duplicate entry for Item: " + bb.getItemid(), sqlEx);
	                log.error("A Generic Item with this unique detail already exists. Please check your input.", sqlEx);
	            } else {
	                log.error("A SQL error occurred during Item update.", sqlEx);
	            }
	        } else {
	            log.error("An internal application error occurred during Item update.", e);
	        }
	    } catch (Exception ex) {
	        log.error("Unexpected error in service while updating Item for class id: " + bb.getItemid(), ex);
	    }
	    return updateResult;
	}
	
	public List<ItemBean> getInvPrftdLossDetails(ItemBean bean) {
		Connection con = null;
		try {
			con = db.getconnection();
			TransactionManager.begin(con);
			List<ItemBean> list = nDao.getInvPrftdLossDetails(con, bean);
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