package com.mkjcstock.service.general.accounts.settings;

import java.io.File;
import java.sql.Connection;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.accounts.settings.IncomExpendSettingsBean;
import com.mkjcstock.bean.pricelist.plcomparison.PLComparisonBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;
import com.mkjcstock.dao.general.accounts.settings.IncomdExpenSettings;
import com.mkjcstock.exception.DatabaseConnectionException;

public class IncExpenSettngsService {
	final static Logger log = LogManager.getLogger(IncExpenSettngsService.class);
	IncomdExpenSettings oDao;
	private DBConnection db = new DBConnection();

	public IncExpenSettngsService() {
		oDao = new IncomdExpenSettings();
	}

	public IncomExpendSettingsBean addInvandExpenseDetails(IncomExpendSettingsBean bb) throws Exception {
		Connection con = null;
		try {
			log.info("IncExpenSettngsService : Income and Expense Details Maintained has been started");
			if (bb == null) {
				throw new IllegalArgumentException("Income and Expense details is empty.");
			}

			con = db.getconnection();
			TransactionManager.begin(con);

			// --- 1. DUPLICATE CHECK LOGIC ---
			IncomExpendSettingsBean existingBean = oDao.getIncomeExpenseDetl(con, bb);
			if (existingBean != null) {
				log.info("Income and Expense already exists. Income and Expense ID : {}", existingBean.getInexid());

				// Rollback transaction since we are intentionally aborting the database write
				// process
				TransactionManager.rollback(con);

				// Throwing an explicit exception prevents a silent success state in the calling
				// controller
				throw new IllegalArgumentException("Income and Expense records already exist for this category (ID: "
						+ existingBean.getInexid() + ").");
			}

			// --- 2. INSERT NEW RECORD ---
			IncomExpendSettingsBean result = oDao.addIncomeExpenseDetails(con, bb);
			if (result == null || result.getInexid() == null) {
				TransactionManager.rollback(con);
				throw new RuntimeException("Failed to create inexid record.");
			}

			TransactionManager.commit(con);
			log.info("Inexid created successfully. inexid : {}", result.getInexid());
			return result;

		} catch (IllegalArgumentException e) {
			// Propagate validation/duplicate exception directly up to the servlet
			// controller layer
			throw e;
		} catch (Exception e) {
			log.error("Exception in create inexid details", e);
			if (con != null) {
				TransactionManager.rollback(con);
			}
			throw e;
		} finally {
			if (con != null) {
				TransactionManager.end(con);
				db.closeConnection(con);
			}
			log.info("IncExpenSettngsService : inexid Details completed");
		}
	}

	public List<IncomExpendSettingsBean> getAllAccountTypeList(IncomExpendSettingsBean bb) {
		Connection con = null;
		try {
			log.info("IncExpenSettngsService : " + "Got Account settings details");
			if (bb == null) {
				throw new IllegalArgumentException("Details are empty");
			}
			con = db.getconnection();
			TransactionManager.begin(con);
			List<IncomExpendSettingsBean> list = oDao.getAllAccountTypeList(con, bb);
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

	public boolean updateIncomandExpenseDetails(IncomExpendSettingsBean bean) {
		Connection con = null;

		// Safety check to prevent NullPointerExceptions during initial state logging
		String inexid = (bean != null) ? bean.getInexid() : null;
		log.debug("Service starting income and expense details update process. Target INEXID: {}", inexid);
		try {
			con = db.getconnection();
			log.trace("Database connection successfully established for INEXID: {}", inexid);
			TransactionManager.begin(con);
			log.trace("Transaction context initiated for INEXID: {}", inexid);
			// Pass connection context to the DAO layer
			boolean status = oDao.updateIncomandExpenseDetails(con, bean);
			if (status) {
				TransactionManager.commit(con);
				log.info("income and expense details updated and committed successfully. INEXID: {}", inexid);
			} else {
				TransactionManager.rollback(con);
				log.warn("DAO reported zero rows affected. Transaction rolled back. INEXID: {}", inexid);
			}
			return status;
		} catch (Exception e) {
			TransactionManager.rollback(con);
			log.error(
					"Critical error encountered during income and expense details update. Transaction rolled back. INEXID: {}",
					inexid, e);
			return false;

		} finally {
			try {
				TransactionManager.end(con);
				log.trace("Transaction context finalized cleanly for INEXID: {}", inexid);
			} catch (Exception ex) {
				log.error("Failed to cleanly finalize transaction context for INEXID: {}", inexid, ex);
			}

			try {
				db.closeConnection(con);
				log.trace("Database connection returned to pool for INEXID: {}", inexid);
			} catch (Exception ex) {
				log.error("Failed to close database connection for INEXID: {}", inexid, ex);
			}
		}
	}

	public boolean deleteIncomExpenseDetl(IncomExpendSettingsBean bbean) {
		boolean allDeletionsSuccessful = true;
		String inexid = bbean.getInexid();
		// Validate input parameters
		if (inexid == null || inexid.trim().isEmpty()) {
			log.warn(
					"Service: Attempt to delete Account Income and expense Details with null or empty ID. Returning false.");
			return false;
		}
		// Support single or multiple comma-separated IDs mapping loops
		String[] idsToDelete = inexid.split(",");
		for (String id : idsToDelete) {
			String trimmedId = id.trim();
			if (trimmedId.isEmpty()) {
				log.warn("Service: Encountered an empty ID. Skipping execution block.");
				continue;
			}
			IncomExpendSettingsBean currentDeleteBean = new IncomExpendSettingsBean();
			currentDeleteBean.setInexid(trimmedId);
			currentDeleteBean.setUsername(bbean.getUsername());
			boolean currentDeletionStatus = false;
			Connection con = null;
			try {
				// Establish localized connection context for transaction isolation boundaries
				con = db.getconnection();
				TransactionManager.begin(con);
				// Execute cascading deletion loop down inside the DAO layer block
				currentDeletionStatus = oDao.deleteIncomExpenseDetl(con, currentDeleteBean);
				if (currentDeletionStatus) {
					TransactionManager.commit(con);
					log.info(
							"Service: Successfully deleted Account Income and expense Details record and committed transaction. ID: {}",
							trimmedId);

				} else {

					TransactionManager.rollback(con);
					log.warn(
							"Service: Failed to delete Account Income and expense Details record or zero rows affected. Transaction rolled back. ID: {}",
							trimmedId);

					allDeletionsSuccessful = false;
				}

			} catch (DatabaseConnectionException e) {

				TransactionManager.rollback(con);
				log.error(
						"Service: Database error while deleting Account Income and expense Details. Transaction rolled back. ID: {}",
						trimmedId, e);

				allDeletionsSuccessful = false;

			} catch (Exception e) {

				TransactionManager.rollback(con);
				log.error(
						"Service: Unexpected error while deleting Account Income and expense Details. Transaction rolled back. ID: {}",
						trimmedId, e);

				allDeletionsSuccessful = false;

			} finally {

				// Clean up and release database session connections back to pool arrays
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

	public IncomExpendSettingsBean addInvoiceExpenseDetails(IncomExpendSettingsBean bb) throws Exception {
		Connection con = null;
		try {
			log.info("Invoice Expense Settings Service : Invoice Expense Details Maintained has been started");
			if (bb == null) {
				throw new IllegalArgumentException("Invoice Expense details is empty.");
			}

			con = db.getconnection();
			TransactionManager.begin(con);

			// --- 1. DUPLICATE CHECK LOGIC ---
			IncomExpendSettingsBean existingBean = oDao.getInvoiceExpenseDetails(con, bb);
			if (existingBean != null) {
				log.info("Invoice Expense already exists. ID : {}", existingBean.getInvexid());

				// Rollback transaction since we are intentionally aborting the write process
				TransactionManager.rollback(con);

				// Throwing a dedicated Exception prevents the controller from interpreting this
				// as a success route
				throw new IllegalArgumentException("Invoice Expense records already exist for this category (ID: "
						+ existingBean.getInvexid() + ").");
			}

			// --- 2. INSERT NEW RECORD ---
			IncomExpendSettingsBean result = oDao.addInvoiceExpenseDetails(con, bb);
			if (result == null || result.getInvexid() == null) {
				TransactionManager.rollback(con);
				throw new RuntimeException("Failed to create invexid record.");
			}

			TransactionManager.commit(con);
			log.info("Invexid created successfully. inexid : {}", result.getInvexid());
			return result;

		} catch (IllegalArgumentException e) {
			// Propagate up to ensure controller reads explicit warning string message
			throw e;
		} catch (Exception e) {
			log.error("Exception in create invexid details", e);
			if (con != null) {
				TransactionManager.rollback(con);
			}
			throw e;
		} finally {
			if (con != null) {
				TransactionManager.end(con);
				db.closeConnection(con);
			}
			log.info("Invoice Expense Settngs Service : invexid Details completed");
		}
	}

	public List<IncomExpendSettingsBean> getAllInvoiceExpenseDetailsList(IncomExpendSettingsBean bb) {
		Connection con = null;
		try {
			log.info("IncExpenSettngsService : " + "Got Account settings details");
			if (bb == null) {
				throw new IllegalArgumentException("Details are empty");
			}
			con = db.getconnection();
			TransactionManager.begin(con);
			List<IncomExpendSettingsBean> list = oDao.getAllInvoiceExpenseDetailsList(con, bb);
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

	public boolean updateInvoiceExpense(IncomExpendSettingsBean bean) {
		Connection con = null;
		String propId = (bean != null) ? bean.getInvexid() : null;

		log.debug("Service starting invoice expense update process. Target ID: {}", propId);

		try {
			// 1. Fetch the managed transaction connection
			con = db.getconnection();
			log.trace("Database connection established for specification update invoice expense.  ID: {}", propId);

			// 2. Open explicit transaction block boundary
			TransactionManager.begin(con);
			log.trace("Transaction context initiated for ID: {}", propId);

			// 3. Execute the DAO operation passing the connection context down
			// Ensure this exact signature is implemented inside your Specification DAO
			// class
			boolean status = oDao.updateInvoiceExpense(con, bean);

			if (status) {
				// Commit structural textual adjustments securely to the storage engine
				TransactionManager.commit(con);
				log.info("Invoice expense details updated and committed successfully ID: {}", propId);
			} else {
				// Discard execution loop changes if database rules modified zero rows
				TransactionManager.rollback(con);
				log.warn("DAO reported zero rows modified for invoice expense updates. Transaction rolled back ID: {}",
						propId);
			}

			return status;

		} catch (Exception e) {
			// Rollback on runtime data conversion failures or general database errors
			TransactionManager.rollback(con);
			log.error("Critical error encountered during invoice expense update. Transaction rolled back ID: {}",
					propId, e);
			return false;

		} finally {
			// 4. Safely close transactional connections and release resource locks
			try {
				TransactionManager.end(con);
				log.trace("Transaction context finalized cleanly for ID: {}", propId);
			} catch (Exception ex) {
				log.error("Failed to cleanly finalize transaction context for ID: {}", propId, ex);
			}

			try {
				db.closeConnection(con);
				log.trace("Database connection returned to pool for ID: {}", propId);
			} catch (Exception ex) {
				log.error("Failed to close database connection for ID: {}", propId, ex);
			}
		}
	}

	public boolean deleteInvExpenseDetl(IncomExpendSettingsBean bbean) {
		boolean allDeletionsSuccessful = true;
		String invexid = bbean.getInvexid();
		// Validate input parameters
		if (invexid == null || invexid.trim().isEmpty()) {
			log.warn("Service: Attempt to delete Invoice expense Details with null or empty ID. Returning false.");
			return false;
		}
		String[] idsToDelete = invexid.split(",");
		for (String id : idsToDelete) {
			String trimmedId = id.trim();
			if (trimmedId.isEmpty()) {
				log.warn("Service: Encountered an empty ID. Skipping execution block.");
				continue;
			}
			IncomExpendSettingsBean currentDeleteBean = new IncomExpendSettingsBean();
			currentDeleteBean.setInvexid(trimmedId);
			currentDeleteBean.setUsername(bbean.getUsername());
			boolean currentDeletionStatus = false;
			Connection con = null;
			try {
				con = db.getconnection();
				TransactionManager.begin(con);
				currentDeletionStatus = oDao.deleteInvExpenseDetl(con, currentDeleteBean);
				if (currentDeletionStatus) {
					TransactionManager.commit(con);
					log.info(
							"Service: Successfully deleted Invoice expense Details record and committed transaction. ID: {}",
							trimmedId);
				} else {
					TransactionManager.rollback(con);
					log.warn(
							"Service: Failed to delete Invoice expense Details record or zero rows affected. Transaction rolled back. ID: {}",
							trimmedId);
					allDeletionsSuccessful = false;
				}
			} catch (DatabaseConnectionException e) {
				TransactionManager.rollback(con);
				log.error(
						"Service: Database error while deleting Invoice expense Details. Transaction rolled back. ID: {}",
						trimmedId, e);
				allDeletionsSuccessful = false;
			} catch (Exception e) {
				TransactionManager.rollback(con);
				log.error(
						"Service: Unexpected error while deleting Invoice expense Details. Transaction rolled back. ID: {}",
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

	public List<IncomExpendSettingsBean> getVdrInvoiceDetails(IncomExpendSettingsBean bb) {
		Connection con = null;
		try {
			con = db.getconnection();
			TransactionManager.begin(con);
			List<IncomExpendSettingsBean> list = oDao.getVdrInvoiceDetails(con, bb);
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
	
	

	public IncomExpendSettingsBean createGenItmMdlImg(
	        IncomExpendSettingsBean bb) throws Exception {

	    Connection con = null;

	    try {

	        log.info(
	            "IncExpenSettngsService : createGenItmMdlImg started"
	        );

	        if (bb == null) {
	            throw new IllegalArgumentException(
	                "IncomExpendSettingsBean is null."
	            );
	        }

	        if (bb.getAcadid() == null ||
	            bb.getAcadid().trim().isEmpty()) {

	            throw new IllegalArgumentException(
	                "Academic Year is missing."
	            );
	        }

	        if (bb.getDepid() == null ||
	            bb.getDepid().trim().isEmpty()) {

	            throw new IllegalArgumentException(
	                "Department is missing."
	            );
	        }

	        if (bb.getQureid() == null ||
	            bb.getQureid().trim().isEmpty()) {

	            throw new IllegalArgumentException(
	                "Quotation ID is missing."
	            );
	        }

	        if (bb.getGenitemid() == null ||
	            bb.getGenitemid().trim().isEmpty()) {

	            throw new IllegalArgumentException(
	                "Generic Item ID is missing."
	            );
	        }

	        con = db.getconnection();

	        TransactionManager.begin(con);

	        // --------------------------------------------------
	        // 1. Check duplicate record
	        // --------------------------------------------------

	        boolean exists =
	                oDao.isGenItemModelImageExists(con, bb);

	        if (exists) {

	            throw new IllegalArgumentException(
	                "Generic Item Model Image already exists."
	            );
	        }

	        // --------------------------------------------------
	        // 2. Get invoice / photo property details
	        // --------------------------------------------------

	        IncomExpendSettingsBean details =
	                oDao.getGenItemModelImageDetails(con, bb);

	        if (details == null) {

	            throw new IllegalArgumentException(
	                "Photo property details not found for this Generic Item."
	            );
	        }
	        bb.setInvid(details.getInvid());
	        bb.setGitpid(details.getGitpid());
	        bb.setProsid(details.getProsid());
	        IncomExpendSettingsBean result =
	                oDao.createGenItmMdlImg(con, bb);

	        if (result == null) {

	            throw new RuntimeException(
	                "Failed to save Generic Item Model Image."
	            );
	        }

	        // --------------------------------------------------
	        // 5. Commit
	        // --------------------------------------------------

	        TransactionManager.commit(con);

	        log.info(
	            "Itmmdlimgid created successfully : {}",
	            result.getItmmdlimgid()
	        );

	        return result;

	    } catch (Exception e) {

	        log.error(
	            "Exception in createGenItmMdlImg()",
	            e
	        );

	        if (con != null) {

	            try {
	                TransactionManager.rollback(con);
	            } catch (Exception rollbackException) {

	                log.error(
	                    "Error while rolling back transaction",
	                    rollbackException
	                );
	            }
	        }

	        throw e;

	    } finally {

	        if (con != null) {

	            try {
	                TransactionManager.end(con);
	            } catch (Exception e) {

	                log.error(
	                    "Error while ending transaction",
	                    e
	                );
	            }

	            db.closeConnection(con);
	        }

	        log.info(
	            "IncExpenSettngsService : createGenItmMdlImg completed"
	        );
	    }
	}
	
	public IncomExpendSettingsBean createGenItmSpecMdlImg(IncomExpendSettingsBean bb) throws Exception {
	    Connection con = null;
	    try {
	        log.info(
	            "IncExpenSettngsService : createGenItmSpecMdlImg started"
	        );
	        if (bb == null) {
	            throw new IllegalArgumentException(
	                "IncomExpendSettingsBean value is null."
	            );
	        }

	        if (bb.getAcadid() == null ||
	            bb.getAcadid().trim().isEmpty()) {

	            throw new IllegalArgumentException(
	                "Academic Year is missing."
	            );
	        }

	        if (bb.getDepid() == null ||
	            bb.getDepid().trim().isEmpty()) {

	            throw new IllegalArgumentException(
	                "Department is missing."
	            );
	        }

	        if (bb.getQureid() == null ||
	            bb.getQureid().trim().isEmpty()) {

	            throw new IllegalArgumentException(
	                "Quotation ID is missing."
	            );
	        }

	        if (bb.getGenitemid() == null ||
	            bb.getGenitemid().trim().isEmpty()) {

	            throw new IllegalArgumentException(
	                "Generic Item ID is missing."
	            );
	        }

	        con = db.getconnection();

	        TransactionManager.begin(con);

	        // --------------------------------------------------
	        // 1. Check duplicate record
	        // --------------------------------------------------

	        boolean exists =
	                oDao.isGenItemSpecModelImageExists(con, bb);

	        if (exists) {

	            throw new IllegalArgumentException(
	                "Generic Item Model Image already exists."
	            );
	        }

	        // --------------------------------------------------
	        // 2. Get invoice / photo property details
	        // --------------------------------------------------

	        IncomExpendSettingsBean details =
	                oDao.getGenItemModelImageDetails(con, bb);

	        if (details == null) {

	            throw new IllegalArgumentException(
	                "Photo property details not found for this Generic Item."
	            );
	        }
	        bb.setInvid(details.getInvid());
	        bb.setGitpid(details.getGitpid());
	        bb.setProsid(details.getProsid());
	        IncomExpendSettingsBean result =
	                oDao.createGenItmMdlImg(con, bb);

	        if (result == null) {

	            throw new RuntimeException(
	                "Failed to save Generic Item Model Image."
	            );
	        }

	        // --------------------------------------------------
	        // 5. Commit
	        // --------------------------------------------------

	        TransactionManager.commit(con);

	        log.info(
	            "Itmmdlimgid created successfully : {}",
	            result.getItmmdlimgid()
	        );

	        return result;

	    } catch (Exception e) {

	        log.error(
	            "Exception in createGenItmMdlImg()",
	            e
	        );

	        if (con != null) {

	            try {
	                TransactionManager.rollback(con);
	            } catch (Exception rollbackException) {

	                log.error(
	                    "Error while rolling back transaction",
	                    rollbackException
	                );
	            }
	        }

	        throw e;

	    } finally {

	        if (con != null) {

	            try {
	                TransactionManager.end(con);
	            } catch (Exception e) {

	                log.error(
	                    "Error while ending transaction",
	                    e
	                );
	            }

	            db.closeConnection(con);
	        }

	        log.info(
	            "IncExpenSettngsService : createGenItmMdlImg completed"
	        );
	    }
	}
	
	public IncomExpendSettingsBean createGenItmSpecAssembledMdlImg(IncomExpendSettingsBean bb) throws Exception {
	    Connection con = null;
	    try {
	        log.info(
	            "IncExpenSettngsService : createGenItmSpecMdlImg started"
	        );
	        if (bb == null) {
	            throw new IllegalArgumentException(
	                "IncomExpendSettingsBean value is null."
	            );
	        }

	        if (bb.getAcadid() == null ||
	            bb.getAcadid().trim().isEmpty()) {

	            throw new IllegalArgumentException(
	                "Academic Year is missing."
	            );
	        }

	        if (bb.getDepid() == null ||
	            bb.getDepid().trim().isEmpty()) {

	            throw new IllegalArgumentException(
	                "Department is missing."
	            );
	        }

	        if (bb.getQureid() == null ||
	            bb.getQureid().trim().isEmpty()) {

	            throw new IllegalArgumentException(
	                "Quotation ID is missing."
	            );
	        }

	        if (bb.getGenitemid() == null ||
	            bb.getGenitemid().trim().isEmpty()) {

	            throw new IllegalArgumentException(
	                "Generic Item ID is missing."
	            );
	        }

	        con = db.getconnection();

	        TransactionManager.begin(con);

	        // --------------------------------------------------
	        // 1. Check duplicate record
	        // --------------------------------------------------

	        boolean exists =
	                oDao.isGenItemSpecModelImageCheckalreadyExistsorNot(con, bb);

	        if (exists) {

	            throw new IllegalArgumentException(
	                "Generic Item Specification Model Image already exists."
	            );
	        }
	       
	        IncomExpendSettingsBean result =
	                oDao.createGenItmSpecMdlImg(con, bb);

	        if (result == null) {

	            throw new RuntimeException(
	                "Failed to save Generic Item specification model image."
	            );
	        }

	        // --------------------------------------------------
	        // 5. Commit
	        // --------------------------------------------------

	        TransactionManager.commit(con);

	        log.info(
	            "Itmmdlimgid created successfully : {}",
	            result.getItmmdlimgid()
	        );

	        return result;

	    } catch (Exception e) {

	        log.error(
	            "Exception in createGenItmSpecMdlImg()",
	            e
	        );

	        if (con != null) {

	            try {
	                TransactionManager.rollback(con);
	            } catch (Exception rollbackException) {

	                log.error(
	                    "Error while rolling back transaction",
	                    rollbackException
	                );
	            }
	        }
	        throw e;
	    } finally {
	        if (con != null) {
	            try {
	                TransactionManager.end(con);
	            } catch (Exception e) {
	                log.error(
	                    "Error while ending transaction",e);
	            }

	            db.closeConnection(con);
	        }

	        log.info(
	            "IncExpenSettngsService : createGenItmMdlImg completed"
	        );
	    }
	}
	
	
	
	
	public boolean deleteGenItmMdlImg(String itmmdlimgid)
	        throws Exception {

	    Connection con = null;

	    try {

	        log.info(
	            "IncExpenSettngsService : deleteGenItmMdlImg started. " +
	            "itmmdlimgid={}",
	            itmmdlimgid
	        );

	        if (itmmdlimgid == null ||
	            itmmdlimgid.trim().isEmpty()) {

	            throw new IllegalArgumentException(
	                "Generic Item Model Image ID is missing."
	            );
	        }

	        con = db.getconnection();

	        TransactionManager.begin(con);

	        boolean deleted =
	                oDao.deleteGenItmMdlImg(
	                    con,
	                    itmmdlimgid
	                );

	        if (!deleted) {

	            throw new RuntimeException(
	                "Failed to delete Generic Item Model Image."
	            );
	        }

	        TransactionManager.commit(con);

	        log.info(
	            "Generic Item Model Image deleted successfully. " +
	            "itmmdlimgid={}",
	            itmmdlimgid
	        );

	        return true;

	    } catch (Exception e) {

	        log.error(
	            "Exception in deleteGenItmMdlImg(). " +
	            "itmmdlimgid=" + itmmdlimgid,
	            e
	        );

	        if (con != null) {

	            try {

	                TransactionManager.rollback(con);

	            } catch (Exception rollbackException) {

	                log.error(
	                    "Error while rolling back delete transaction",
	                    rollbackException
	                );
	            }
	        }

	        throw e;

	    } finally {

	        if (con != null) {

	            try {

	                TransactionManager.end(con);

	            } catch (Exception e) {

	                log.error(
	                    "Error while ending delete transaction",
	                    e
	                );
	            }

	            db.closeConnection(con);
	        }

	        log.info(
	            "IncExpenSettngsService : deleteGenItmMdlImg completed"
	        );
	    }
	}
	
	public IncomExpendSettingsBean getGenItemModelImageById(
	        String itmmdlimgid) throws Exception {

	    Connection con = null;

	    try {

	        log.info(
	            "IncExpenSettngsService : " +
	            "getGenItemModelImageById started. " +
	            "itmmdlimgid={}",
	            itmmdlimgid
	        );

	        if (itmmdlimgid == null ||
	            itmmdlimgid.trim().isEmpty()) {

	            throw new IllegalArgumentException(
	                "Generic Item Model Image ID is missing."
	            );
	        }

	        con = db.getconnection();

	        return oDao.getGenItemModelImageById(
	            con,
	            itmmdlimgid
	        );

	    } catch (Exception e) {

	        log.error(
	            "Exception in getGenItemModelImageById(). " +
	            "itmmdlimgid=" + itmmdlimgid,
	            e
	        );

	        throw e;

	    } finally {

	        if (con != null) {
	            db.closeConnection(con);
	        }

	        log.info(
	            "IncExpenSettngsService : " +
	            "getGenItemModelImageById completed"
	        );
	    }
	}
	
	public boolean deleteActionGenItmMdlImg(String itmmdlimgid) throws Exception {
	    Connection con = null;
	    try {
	        log.info(
	            "IncExpenSettngsService : deleteGenItmMdlImg started. " +
	            "itmmdlimgid={}",
	            itmmdlimgid
	        );
	        if (itmmdlimgid == null ||
	            itmmdlimgid.trim().isEmpty()) {

	            throw new IllegalArgumentException(
	                "Generic Item Model Image ID is missing."
	            );
	        }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        IncomExpendSettingsBean details =
	                oDao.getGenItemModelImageById(
	                    con,
	                    itmmdlimgid
	                );
	        if (details == null) {
	            throw new IllegalArgumentException(
	                "Generic Item Model Image details not found."
	            );
	        }

	        String filename = details.getFilename();
	        if (filename == null ||
	            filename.trim().isEmpty()) {
	            throw new IllegalArgumentException(
	                "Image filename not found."
	            );
	        }

	        final String uploadDir =
	                "/opt/stockerp/genitemmodelimg/";
	        File uploadFolder =
	                new File(uploadDir);
	        File imageFile =
	                new File(uploadFolder, filename);
	        String uploadFolderPath =
	                uploadFolder.getCanonicalPath();

	        String imageFilePath =
	                imageFile.getCanonicalPath();

	        if (!imageFilePath.startsWith(
	                uploadFolderPath + File.separator)) {

	            throw new IllegalArgumentException(
	                "Invalid image file path."
	            );
	        }
	        if (imageFile.exists()) {

	            log.info(
	                "Deleting Generic Item Model Image file. " +
	                "file={}",
	                imageFile.getAbsolutePath()
	            );

	            boolean fileDeleted =
	                    imageFile.delete();

	            if (!fileDeleted) {

	                throw new RuntimeException(
	                    "Image file could not be deleted."
	                );
	            }

	            log.info(
	                "Generic Item Model Image file deleted successfully. " +
	                "file={}",
	                imageFile.getAbsolutePath()
	            );

	        } else {

	            log.warn(
	                "Generic Item Model Image file does not exist. " +
	                "file={}",
	                imageFile.getAbsolutePath()
	            );
	        }
	        boolean dbDeleted =
	                oDao.deleteGenItmMdlImg(
	                    con,
	                    itmmdlimgid
	                );

	        if (!dbDeleted) {

	            throw new RuntimeException(
	                "Generic Item Model Image database record could not be deleted."
	            );
	        }
	        TransactionManager.commit(con);
	        log.info(
	            "Generic Item Model Image deleted successfully. " +
	            "itmmdlimgid={}",
	            itmmdlimgid
	        );
	        return true;
	    } catch (Exception e) {
	        log.error(
	            "Exception in deleteGenItmMdlImg(). " +
	            "itmmdlimgid=" + itmmdlimgid,
	            e
	        );
	        if (con != null) {
	            try {
	                TransactionManager.rollback(con);
	            } catch (Exception rollbackException) {
	                log.error(
	                    "Error while rolling back transaction",
	                    rollbackException
	                );
	            }
	        }
	        throw e;
	    } finally {
	        if (con != null) {
	            try {
	                TransactionManager.end(con);
	            } catch (Exception e) {
	                log.error(
	                    "Error while ending transaction",
	                    e
	                );
	            }
	            db.closeConnection(con);
	        }
	        log.info(
	            "IncExpenSettngsService : " +
	            "deleteGenItmMdlImg completed"
	        );
	    }
	}
	
	public List<IncomExpendSettingsBean> getGenItemModelImagesList(
			IncomExpendSettingsBean bean) {
        Connection con = null;
        try {
            con = db.getconnection();
            TransactionManager.begin(con);
            List<IncomExpendSettingsBean> list =
                    oDao.getGenItemModelImagesList(con, bean);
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
	
	public List<IncomExpendSettingsBean> getGenItemSpecModelImagesList(
			IncomExpendSettingsBean bean) {
        Connection con = null;
        try {
            con = db.getconnection();
            TransactionManager.begin(con);
            List<IncomExpendSettingsBean> list =
                    oDao.getGenItemSpecModelImagesList(con, bean);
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
	
	public boolean deleteGenItmSpecMdlImg(String itmpropmdlimgid)
	        throws Exception {
	    Connection con = null;
	    try {
	        log.info(
	            "IncExpenSettngsService : deleteGenItmSpecMdlImg started. " +
	            "itmpropmdlimgid={}",
	            itmpropmdlimgid
	        );
	        if (itmpropmdlimgid == null ||
	        		itmpropmdlimgid.trim().isEmpty()) {

	            throw new IllegalArgumentException(
	                "Generic Item Model Specification Image ID is missing."
	            );
	        }

	        con = db.getconnection();
	        TransactionManager.begin(con);
	        boolean deleted =
	                oDao.deleteGenItmSpecMdlImg(
	                    con,
	                    itmpropmdlimgid
	                );

	        if (!deleted) {

	            throw new RuntimeException(
	                "Failed to delete Generic Item Model Image."
	            );
	        }

	        TransactionManager.commit(con);

	        log.info(
	            "Generic Item Model Image deleted successfully. " +
	            "itmpropmdlimgid={}",
	            itmpropmdlimgid
	        );

	        return true;

	    } catch (Exception e) {

	        log.error(
	            "Exception in deleteGenItmSpecMdlImg(). " +
	            "itmpropmdlimgid=" + itmpropmdlimgid,
	            e
	        );

	        if (con != null) {

	            try {

	                TransactionManager.rollback(con);

	            } catch (Exception rollbackException) {

	                log.error(
	                    "Error while rolling back delete transaction",
	                    rollbackException
	                );
	            }
	        }

	        throw e;

	    } finally {

	        if (con != null) {
	            try {
	                TransactionManager.end(con);
	            } catch (Exception e) {
	                log.error("Error while ending delete transaction",e);
	            }
	            db.closeConnection(con);
	        }
	        log.info("IncExpenSettngsService : deleteGenItmSpecMdlImg completed");
	    }
	}
	
	public String updateDiffItemCode(IncomExpendSettingsBean bean) {

	    Connection con = null;
	    String propId = (bean != null)
	            ? bean.getItmmdlimgid()
	            : null;
	    log.debug(
	            "Service starting item code validation/update. Target ID: {}",
	            propId
	    );
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        String status = oDao.updateDiffItemCode(con, bean);
	        /*
	         * Commit only when actual update was successful.
	         */
	        if ("SUCCESS".equals(status)) {
	            TransactionManager.commit(con);
	            log.info(
	                    "Item code update committed successfully. itmmdlimgid: {}",
	                    propId
	            );
	        } else {
	            TransactionManager.rollback(con);
	            log.warn(
	                    "Item code update rejected. Transaction rolled back. itmmdlimgid: {}, status: {}",
	                    propId, status
	            );
	        }
	        return status;
	    } catch (Exception e) {
	        try {
	            TransactionManager.rollback(con);
	        } catch (Exception rollbackEx) {
	            log.error("Rollback failed for itmmdlimgid: {}", propId, rollbackEx);
	        }
	        log.error(
	                "Critical error during item code update. itmmdlimgid: {}",
	                propId, e
	        );
	        return "SYSTEM_ERROR";
	    } finally {
	        try {
	            TransactionManager.end(con);
	        } catch (Exception ex) {
	            log.error(
	                    "Failed to finalize transaction. itmmdlimgid: {}",
	                    propId, ex
	            );
	        }
	        try {
	            db.closeConnection(con);
	        } catch (Exception ex) {
	            log.error(
	                    "Failed to close database connection. itmmdlimgid: {}",
	                    propId, ex
	            );
	        }
	    }
	}
	
	public String deleteGenItemModelItemCode(IncomExpendSettingsBean bean) {

	    Connection con = null;
	    String propId = (bean != null)
	                    ? bean.getItmmdlimgid()
	                    : null;
	    log.debug("Service starting item code delete. itmmdlimgid: {}",propId);
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        String status =oDao.deleteGenItemModelItemCode(con, bean);
	        if ("SUCCESS".equals(status)) {
	            TransactionManager.commit(con);
	            log.info(
	                    "Item code delete committed successfully. itmmdlimgid: {}",
	                    propId
	            );
	        } else {

	            TransactionManager.rollback(con);

	            log.warn(
	                    "Item code delete rejected. Transaction rolled back. itmmdlimgid: {}, status: {}",
	                    propId,
	                    status
	            );
	        }

	        return status;

	    } catch (Exception e) {

	        try {
	            TransactionManager.rollback(con);
	        } catch (Exception rollbackEx) {
	            log.error(
	                    "Rollback failed. itmmdlimgid: {}",
	                    propId,
	                    rollbackEx
	            );
	        }

	        log.error(
	                "Critical error while deleting item code. itmmdlimgid: {}",
	                propId,
	                e
	        );

	        return "SYSTEM_ERROR";

	    } finally {

	        try {
	            TransactionManager.end(con);
	        } catch (Exception ex) {
	            log.error(
	                    "Failed to finalize transaction. itmmdlimgid: {}",
	                    propId,
	                    ex
	            );
	        }

	        try {
	            db.closeConnection(con);
	        } catch (Exception ex) {
	            log.error(
	                    "Failed to close database connection. itmmdlimgid: {}",
	                    propId,
	                    ex
	            );
	        }
	    }
	}

	
	public String updateDiffItemSpecCode(IncomExpendSettingsBean bean) {

	    Connection con = null;
	    String propId = (bean != null)
	            ? bean.getItmpropmdlimgid()
	            : null;
	    log.debug(
	            "Service starting item code validation/update. Target ID: {}",
	            propId
	    );
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        String status = oDao.updateDiffItemSpecCode(con, bean);
	        /*
	         * Commit only when actual update was successful.
	         */
	        if ("SUCCESS".equals(status)) {
	            TransactionManager.commit(con);
	            log.info(
	                    "Item code update committed successfully. itmmdlimgid: {}",
	                    propId
	            );
	        } else {
	            TransactionManager.rollback(con);
	            log.warn(
	                    "Item code update rejected. Transaction rolled back. itmmdlimgid: {}, status: {}",
	                    propId, status
	            );
	        }
	        return status;
	    } catch (Exception e) {
	        try {
	            TransactionManager.rollback(con);
	        } catch (Exception rollbackEx) {
	            log.error("Rollback failed for itmmdlimgid: {}", propId, rollbackEx);
	        }
	        log.error(
	                "Critical error during item code update. itmmdlimgid: {}",
	                propId, e
	        );
	        return "SYSTEM_ERROR";
	    } finally {
	        try {
	            TransactionManager.end(con);
	        } catch (Exception ex) {
	            log.error(
	                    "Failed to finalize transaction. itmmdlimgid: {}",
	                    propId, ex
	            );
	        }
	        try {
	            db.closeConnection(con);
	        } catch (Exception ex) {
	            log.error(
	                    "Failed to close database connection. itmmdlimgid: {}",
	                    propId, ex
	            );
	        }
	    }
	}

	public String deleteGenItemSpecModelItemCode(IncomExpendSettingsBean bean) {

	    Connection con = null;
	    String propId = (bean != null)
	                    ? bean.getItmpropmdlimgid()
	                    : null;
	    log.debug("Service starting item code delete. itmpropmdlimgid: {}",propId);
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        String status =oDao.deleteGenItemModelItemCode(con, bean);
	        if ("SUCCESS".equals(status)) {
	            TransactionManager.commit(con);
	            log.info(
	                    "Item code delete committed successfully. itmpropmdlimgid: {}",
	                    propId
	            );
	        } else {

	            TransactionManager.rollback(con);

	            log.warn(
	                    "Item code delete rejected. Transaction rolled back. itmpropmdlimgid: {}, status: {}",
	                    propId,
	                    status
	            );
	        }

	        return status;

	    } catch (Exception e) {

	        try {
	            TransactionManager.rollback(con);
	        } catch (Exception rollbackEx) {
	            log.error(
	                    "Rollback failed. itmpropmdlimgid: {}",
	                    propId,
	                    rollbackEx
	            );
	        }

	        log.error(
	                "Critical error while deleting item code. itmpropmdlimgid: {}",
	                propId,
	                e
	        );

	        return "SYSTEM_ERROR";

	    } finally {

	        try {
	            TransactionManager.end(con);
	        } catch (Exception ex) {
	            log.error(
	                    "Failed to finalize transaction. itmpropmdlimgid: {}",
	                    propId,
	                    ex
	            );
	        }

	        try {
	            db.closeConnection(con);
	        } catch (Exception ex) {
	            log.error(
	                    "Failed to close database connection.Itmpropmdlimgid: {}",
	                    propId,
	                    ex
	            );
	        }
	    }
	}
	public List<IncomExpendSettingsBean> getQuoteRoomDetails(IncomExpendSettingsBean bb) {
		Connection con = null;
		try {
			con = db.getconnection();
			TransactionManager.begin(con);
			List<IncomExpendSettingsBean> list = oDao.getQuoteRoomDetails(con, bb);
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