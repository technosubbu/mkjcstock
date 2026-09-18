package com.mkjcstock.service.roomutilization;

import java.sql.Connection;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.dao.connection.DBConnection;

import com.mkjcstock.bean.general.sitesettings.room.RoomSettingsBean;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;
import com.mkjcstock.dao.general.roomutilization.SpacesorAreasDao;
import com.mkjcstock.exception.DatabaseConnectionException;

public class SpacesorAreasService {

	final static Logger log = LogManager.getLogger(SpacesorAreasService.class);
	private SpacesorAreasDao dDao;
	private DBConnection db;

	public SpacesorAreasService() {
		dDao = new SpacesorAreasDao();
		db = new DBConnection();
	}

	public RoomSettingsBean addSpacesorAreas(RoomSettingsBean bb) throws Exception {
		Connection con = null;
		try {
			log.info("Spaces or Areas Service: Maintaining Spaces or Areas details started.");
			// =====================================================
			// VALIDATE INPUT
			// =====================================================
			if (bb == null) {
				throw new IllegalArgumentException("Spaces or Areas details is empty.");
			}
			if (bb.getType() == null || bb.getType().trim().isEmpty() || "0".equalsIgnoreCase(bb.getType().trim())
					|| "null".equalsIgnoreCase(bb.getType().trim())) {

				throw new IllegalArgumentException("Invalid Space or Areas type.");
			}

			if (bb.getDescription() == null || bb.getDescription().trim().isEmpty()
					|| "0".equalsIgnoreCase(bb.getDescription().trim())
					|| "null".equalsIgnoreCase(bb.getDescription().trim())) {

				throw new IllegalArgumentException("Description is empty.");
			}

			// =====================================================
			// DATABASE CONNECTION
			// =====================================================

			con = db.getconnection();

			TransactionManager.begin(con);

			RoomSettingsBean result = dDao.insertSpacesorAreasDetails(con, bb);

			if (result == null || result.getSpaceid() == null || result.getSpaceid().trim().isEmpty()) {

				TransactionManager.rollback(con);

				throw new RuntimeException("Failed to create Spaces or Areas record.");
			}

			TransactionManager.commit(con);

			log.info("Spaces or Areas created successfully. spaceid={}", result.getSpaceid());

			return result;

		} catch (IllegalArgumentException e) {

			// Validation error
			throw e;

		} catch (Exception e) {

			log.error("Exception in create Spaces or Areas details.", e);

			if (con != null) {
				try {
					TransactionManager.rollback(con);
				} catch (Exception rollbackException) {
					log.error("Rollback failed while creating Spaces or Areas.", rollbackException);
				}
			}

			throw e;

		} finally {
			if (con != null) {
				try {
					TransactionManager.end(con);
				} catch (Exception e) {
					log.error("Error ending Spaces or Areas transaction.", e);
				}
				try {
					db.closeConnection(con);
				} catch (Exception e) {
					log.error("Error closing Spaces or Areas database connection.", e);
				}
			}
			log.info("Spaces or Areas Details completed.");
		}
	}

	public List<RoomSettingsBean> getAllSpacesorAreasonQuery(RoomSettingsBean bean) {
		Connection con = null;
		try {
			log.info("Spaces or Areas Service : get Spaces or Areas details started");
			con = db.getconnection();
			TransactionManager.begin(con);
			List<RoomSettingsBean> list = dDao.getAllSpaceorareasonQuery(con, bean);
			TransactionManager.commit(con);
			log.info("Spaces or Areas Service : Combined Spaces or Areas details retrieved. count={}",
					list != null ? list.size() : 0);
			return list;
		} catch (Exception e) {
			log.error("Exception in get Spaces or Areas Details()", e);
			TransactionManager.rollback(con);
			return null;
		} finally {
			TransactionManager.end(con);
			db.closeConnection(con);

			log.info("Spaces or Areas Service : Spaces or Areas Details completed");
		}
	}

	public boolean updateSpacesorAreas(RoomSettingsBean bean) {
		Connection con = null;
		boolean transactionStarted = false;
		String spaceid = (bean != null) ? bean.getSpaceid() : null;
		log.debug("Service starting Space or Area update. spaceid: {}", spaceid);
		try {
			
			if (bean == null) {
				log.warn("Space or Area update failed: bean is null.");
				return false;
			}
			if (spaceid == null || spaceid.trim().isEmpty()) {
				log.warn("Space or Area update failed: spaceid is empty.");
				return false;
			}
			con = db.getconnection();
			if (con == null) {
				log.error("Space or Area update failed: database connection is null. spaceid: {}", spaceid);
				return false;
			}
			log.trace("Database connection established. spaceid: {}", spaceid);
			TransactionManager.begin(con);
			transactionStarted = true;
			log.trace("Transaction started. spaceid: {}", spaceid);
			boolean updated = dDao.updateSpacesorAreas(con, bean);
			if (updated) {
				TransactionManager.commit(con);
				log.info("Space or Area updated and committed successfully. spaceid: {}", spaceid);
				return true;
			} else {
				TransactionManager.rollback(con);
				log.warn("DAO reported zero rows affected. " + "Transaction rolled back. spaceid: {}", spaceid);
				return false;
			}
		} catch (Exception e) {
			log.error("Error updating Space or Area. " + "Transaction will be rolled back. spaceid: {}", spaceid, e);
			if (transactionStarted && con != null) {
				try {
					TransactionManager.rollback(con);
					log.debug("Transaction rolled back successfully. spaceid: {}", spaceid);
				} catch (Exception rollbackException) {
					log.error("Rollback failed. spaceid: {}", spaceid, rollbackException);
				}
			}
			return false;
		} finally {
			if (con != null) {
				try {
					TransactionManager.end(con);
					log.trace("Transaction finalized. spaceid: {}", spaceid);
				} catch (Exception e) {
					log.error("Failed to finalize transaction. spaceid: {}", spaceid, e);
				}
				try {
					db.closeConnection(con);
					log.trace("Database connection closed. spaceid: {}", spaceid);
				} catch (Exception e) {
					log.error("Failed to close database connection. spaceid: {}", spaceid, e);
				}
			}
		}
	}

	public boolean deleteSpacesorAreas(RoomSettingsBean bbean) {
		boolean allDeletionsSuccessful = true;
		String spaceid = bbean.getSpaceid();
		// Validate input parameters
		if (spaceid == null || spaceid.trim().isEmpty()) {
			log.warn("Service: Attempt to delete Space or Areas Details with null or empty ID. Returning false.");
			return false;
		}
		// Support single or multiple comma-separated IDs mapping loops
		String[] idsToDelete = spaceid.split(",");
		for (String id : idsToDelete) {
			String trimmedId = id.trim();
			if (trimmedId.isEmpty()) {
				log.warn("Service: Encountered an empty ID. Skipping execution block.");
				continue;
			}
			RoomSettingsBean currentDeleteBean = new RoomSettingsBean();
			currentDeleteBean.setSpaceid(trimmedId);
			boolean currentDeletionStatus = false;
			Connection con = null;
			try {
				con = db.getconnection();
				TransactionManager.begin(con);
				currentDeletionStatus = dDao.deleteSpacesorAreas(con, currentDeleteBean);
				if (currentDeletionStatus) {
					TransactionManager.commit(con);
					log.info(
							"Service: Successfully deleted Space or Areas Details record and committed transaction. ID: {}",
							trimmedId);
				} else {
					TransactionManager.rollback(con);
					log.warn(
							"Service: Failed to delete Space or Areas Details record or zero rows affected. Transaction rolled back. ID: {}",
							trimmedId);
					allDeletionsSuccessful = false;
				}
			} catch (DatabaseConnectionException e) {
				TransactionManager.rollback(con);
				log.error(
						"Service: Database error while deleting Space or Areas Details. Transaction rolled back. ID: {}",
						trimmedId, e);

				allDeletionsSuccessful = false;
			} catch (Exception e) {
				TransactionManager.rollback(con);
				log.error(
						"Service: Unexpected error while deleting Space or Areas Details. Transaction rolled back. ID: {}",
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
	
	
	public RoomSettingsBean addFloorMapDetails(RoomSettingsBean bb) throws Exception {

	    Connection con = null;

	    try {

	        log.info("Floor Map Details Service: Maintaining floor element details started.");

	        // =====================================================
	        // VALIDATE INPUT
	        // =====================================================

	        if (bb == null) {

	            throw new IllegalArgumentException(
	                    "Floor element details is empty."
	            );
	        }


	        // =====================================================
	        // ACADEMIC YEAR
	        // =====================================================

	        if (bb.getAcadid() == null
	                || bb.getAcadid().trim().isEmpty()
	                || "0".equalsIgnoreCase(bb.getAcadid().trim())
	                || "null".equalsIgnoreCase(bb.getAcadid().trim())) {

	            throw new IllegalArgumentException(
	                    "Invalid Academic Year."
	            );
	        }


	        // =====================================================
	        // BLOCK
	        // =====================================================

	        if (bb.getBlockname() == null
	                || bb.getBlockname().trim().isEmpty()
	                || "0".equalsIgnoreCase(bb.getBlockname().trim())
	                || "null".equalsIgnoreCase(bb.getBlockname().trim())) {

	            throw new IllegalArgumentException(
	                    "Invalid Block."
	            );
	        }


	        // =====================================================
	        // FLOOR
	        // =====================================================

	        if (bb.getFloorname() == null
	                || bb.getFloorname().trim().isEmpty()
	                || "0".equalsIgnoreCase(bb.getFloorname().trim())
	                || "null".equalsIgnoreCase(bb.getFloorname().trim())) {

	            throw new IllegalArgumentException(
	                    "Invalid Floor."
	            );
	        }


	        // =====================================================
	        // ELEMENT TYPE
	        // =====================================================

	        if (bb.getSpaceorarea() == null
	                || bb.getSpaceorarea().trim().isEmpty()
	                || "0".equalsIgnoreCase(bb.getSpaceorarea().trim())
	                || "null".equalsIgnoreCase(bb.getSpaceorarea().trim())) {

	            throw new IllegalArgumentException(
	                    "Invalid Space or Area."
	            );
	        }


	        // =====================================================
	        // ELEMENT NAME
	        // =====================================================

	        if (bb.getElementname() == null
	                || bb.getElementname().trim().isEmpty()
	                || "0".equalsIgnoreCase(bb.getElementname().trim())
	                || "null".equalsIgnoreCase(bb.getElementname().trim())) {

	            throw new IllegalArgumentException(
	                    "Element name is empty."
	            );
	        }


	        // =====================================================
	        // SHAPE TYPE
	        // =====================================================

	        if (bb.getShapetype() == null
	                || bb.getShapetype().trim().isEmpty()
	                || "0".equalsIgnoreCase(bb.getShapetype().trim())
	                || "null".equalsIgnoreCase(bb.getShapetype().trim())) {

	            throw new IllegalArgumentException(
	                    "Invalid Shape Type."
	            );
	        }


	        // =====================================================
	        // DATABASE CONNECTION
	        // =====================================================

	        con = db.getconnection();

	        TransactionManager.begin(con);


	        // =====================================================
	        // DAO INSERT
	        // =====================================================

	        RoomSettingsBean result =
	                dDao.insertFloorMapDetails(con, bb);


	        // =====================================================
	        // CHECK DAO RESULT
	        // =====================================================

	        if (result == null
	                || result.getFloorelementid() == null
	                || result.getFloorelementid().trim().isEmpty()) {

	            TransactionManager.rollback(con);

	            throw new RuntimeException(
	                    "Failed to create Floor Element record."
	            );
	        }


	        // =====================================================
	        // COMMIT
	        // =====================================================

	        TransactionManager.commit(con);


	        log.info(
	                "Floor Element created successfully. floorelementid={}",
	                result.getFloorelementid()
	        );


	        return result;


	    } catch (IllegalArgumentException e) {

	        // =====================================================
	        // VALIDATION ERROR
	        // =====================================================

	        throw e;


	    } catch (Exception e) {

	        // =====================================================
	        // SYSTEM ERROR
	        // =====================================================

	        log.error(
	                "Exception in create Floor Map Details.",
	                e
	        );


	        if (con != null) {

	            try {

	                TransactionManager.rollback(con);

	            } catch (Exception rollbackException) {

	                log.error(
	                        "Rollback failed while creating Floor Map Details.",
	                        rollbackException
	                );
	            }
	        }


	        throw e;


	    } finally {

	        // =====================================================
	        // END TRANSACTION + CLOSE CONNECTION
	        // =====================================================

	        if (con != null) {

	            try {

	                TransactionManager.end(con);

	            } catch (Exception e) {

	                log.error(
	                        "Error ending Floor Map Details transaction.",
	                        e
	                );
	            }


	            try {

	                db.closeConnection(con);

	            } catch (Exception e) {

	                log.error(
	                        "Error closing Floor Map Details database connection.",
	                        e
	                );
	            }
	        }


	        log.info(
	                "Floor Map Details completed."
	        );
	    }
	}

	public List<RoomSettingsBean> getAllFloorElementsonQuery(
	        RoomSettingsBean bean) {

	    Connection con = null;

	    try {

	        log.info(
	            "Floor Element Service : get Floor Element details started"
	        );

	        con = db.getconnection();

	        TransactionManager.begin(con);

	        List<RoomSettingsBean> list =
	                dDao.getAllFloorElementsonQuery(
	                    con,
	                    bean
	                );

	        TransactionManager.commit(con);

	        log.info(
	            "Floor Element Service : Floor Element details retrieved. count={}",
	            list != null ? list.size() : 0
	        );

	        return list;

	    } catch (Exception e) {

	        log.error(
	            "Exception in get Floor Element Details()",
	            e
	        );

	        TransactionManager.rollback(con);

	        return null;

	    } finally {

	        TransactionManager.end(con);

	        db.closeConnection(con);

	        log.info(
	            "Floor Element Service : Floor Element Details completed"
	        );
	    }
	}
	
}