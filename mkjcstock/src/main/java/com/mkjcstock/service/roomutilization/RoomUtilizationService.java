package com.mkjcstock.service.roomutilization;

import java.sql.Connection;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.bean.calendar.CalendarBean;
import com.mkjcstock.bean.general.sitesettings.room.RoomSettingsBean;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;
import com.mkjcstock.dao.general.roomutilization.RoomUtilizationDao;
import com.mkjcstock.exception.DatabaseConnectionException;

public class RoomUtilizationService {
	
	final static Logger log = LogManager.getLogger(RoomUtilizationService.class);
	private RoomUtilizationDao dDao;
	private DBConnection db;
public RoomUtilizationService(){
	dDao=new RoomUtilizationDao();
	db=new DBConnection();
}

public RoomSettingsBean addRoomUtilization(RoomSettingsBean bb) throws Exception {
	Connection con = null;
	try {
		log.info("Room Utilization Service : Room Utilization Details Maintained has been started");
		if (bb == null) {
			throw new IllegalArgumentException("Room Utilization details is empty.");
		}
		con = db.getconnection();
		TransactionManager.begin(con);

	/*	// --- 1. DUPLICATE CHECK LOGIC ---
		RoomSettingsBean existingBean = dDao.getUtilizationRoomDetails(con, bb);
		if (existingBean != null) {
			log.info("Schedule Type Details already exists. ", existingBean.getSchid());

			TransactionManager.rollback(con);

			throw new IllegalArgumentException("Schedule Type Details already exist (ID: "
					+ existingBean.getSchid() + ").");
		}*/

		// --- 2. INSERT NEW RECORD ---
		RoomSettingsBean result = dDao.insertRoomUtilizationDetails(con, bb);
		if (result == null || result.getRomutid() == null) {
			TransactionManager.rollback(con);
			throw new RuntimeException("Failed to create record.");
		}

		TransactionManager.commit(con);
		log.info("Room Utilization Created successfully. : {}", result.getRomutid());
		return result;

	} catch (IllegalArgumentException e) {
		// Propagate validation/duplicate exception directly up to the servlet
		// controller layer
		throw e;
	} catch (Exception e) {
		log.error("Exception in create Room Utilization details", e);
		if (con != null) {
			TransactionManager.rollback(con);
		}
		throw e;
	} finally {
		if (con != null) {
			TransactionManager.end(con);
			db.closeConnection(con);
		}
		log.info("Room Utilization Details completed");
	}
}

public List<RoomSettingsBean> getAllRoomUtilizationonQuery(
		RoomSettingsBean bean) {
    Connection con = null;
    try {
        log.info(
            "Room Utilization Service : get Room utilization details started"
        );
        con = db.getconnection();
        TransactionManager.begin(con);
        List<RoomSettingsBean> list =
                dDao.getAllRoomUtilizationonQuery(
                    con,
                    bean
                );
        TransactionManager.commit(con);
        log.info(
            "Room Utilization Service : Combined Room Utilization details retrieved. count={}",
            list != null ? list.size() : 0
        );
        return list;
    } catch (Exception e) {
        log.error(
            "Exception in get Room utilization Details()",
            e
        );
        TransactionManager.rollback(con);
        return null;
    } finally {
        TransactionManager.end(con);
        db.closeConnection(con);

        log.info(
            "Room Utilization Service : Room utilizationDetails completed"
        );
    }
}

public boolean updateRoomUtilization(RoomSettingsBean bean) {
	Connection con = null;
	// Safety check to prevent NullPointerExceptions during initial state logging
	String romutid = (bean != null) ? bean.getRomutid() : null;
	log.debug("Service starting Update Room Utilization details update process. Target  {}", romutid);
	try {
		con = db.getconnection();
		log.trace("Database connection successfully established for romutid: {}", romutid);
		TransactionManager.begin(con);
		log.trace("Transaction context initiated for romutid: {}", romutid);
		// Pass connection context to the DAO layer
		boolean status = dDao.updateRoomUtilization(con, bean);
		if (status) {
			TransactionManager.commit(con);
			log.info("Room Utilization details updated and committed successfully. romutid: {}", romutid);
		} else {
			TransactionManager.rollback(con);
			log.warn("DAO reported zero rows affected. Transaction rolled back. romutid: {}", romutid);
		}
		return status;
	} catch (Exception e) {
		TransactionManager.rollback(con);
		log.error(
				"Critical error encountered during Room Utilization details update. Transaction rolled back. romutid: {}",
				romutid, e);
		return false;
	} finally {
		try {
			TransactionManager.end(con);
			log.trace("Transaction context finalized cleanly for romutid: {}", romutid);
		} catch (Exception ex) {
			log.error("Failed to cleanly finalize transaction context for romutid: {}", romutid, ex);
		}
	try {
			db.closeConnection(con);
			log.trace("Database connection returned to pool for romutid: {}", romutid);
		} catch (Exception ex) {
			log.error("Failed to close database connection for romutid: {}", romutid, ex);
		}
	}
}

public boolean deleteRoomUtilization(RoomSettingsBean bbean) {
	boolean allDeletionsSuccessful = true;
	String romutid = bbean.getRomutid();
	// Validate input parameters
	if (romutid == null || romutid.trim().isEmpty()) {
		log.warn("Service: Attempt to delete Events Details with null or empty ID. Returning false.");
		return false;
	}
	// Support single or multiple comma-separated IDs mapping loops
	String[] idsToDelete = romutid.split(",");
	for (String id : idsToDelete) {
		String trimmedId = id.trim();
		if (trimmedId.isEmpty()) {
			log.warn("Service: Encountered an empty ID. Skipping execution block.");
			continue;
		}
		RoomSettingsBean currentDeleteBean = new RoomSettingsBean();
		currentDeleteBean.setRomutid(trimmedId);
		boolean currentDeletionStatus = false;
		Connection con = null;
		try {
			con = db.getconnection();
			TransactionManager.begin(con);
			currentDeletionStatus = dDao.deleteRoomUtilization(con, currentDeleteBean);
			if (currentDeletionStatus) {
				TransactionManager.commit(con);
				log.info("Service: Successfully deleted Events Details record and committed transaction. ID: {}",
						trimmedId);
			} else {
				TransactionManager.rollback(con);
				log.warn(
						"Service: Failed to delete Events Details record or zero rows affected. Transaction rolled back. ID: {}",
						trimmedId);
				allDeletionsSuccessful = false;
			}
		} catch (DatabaseConnectionException e) {
			TransactionManager.rollback(con);
			log.error("Service: Database error while deleting Events Details. Transaction rolled back. ID: {}",
					trimmedId, e);

			allDeletionsSuccessful = false;
		} catch (Exception e) {
			TransactionManager.rollback(con);
			log.error(
					"Service: Unexpected error while deleting Events Details. Transaction rolled back. ID: {}",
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
}