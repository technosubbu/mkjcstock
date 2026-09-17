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
public SpacesorAreasService(){
	dDao=new SpacesorAreasDao();
	db=new DBConnection();
}

public RoomSettingsBean addSpacesorAreas(RoomSettingsBean bb) throws Exception {
	Connection con = null;
	try {
		log.info("Spaces or Areas Service : Spaces or Areas Details Maintained has been started");
		if (bb == null) {
			throw new IllegalArgumentException("Spaces or Areas details is empty.");
		}
		con = db.getconnection();
		TransactionManager.begin(con);

		RoomSettingsBean result = dDao.insertSpacesorAreasDetails(con, bb);
		if (result == null || result.getRomutid() == null) {
			TransactionManager.rollback(con);
			throw new RuntimeException("Failed to create record.");
		}

		TransactionManager.commit(con);
		log.info("Spaces or Areas Created successfully. : {}", result.getSpaceid());
		return result;

	} catch (IllegalArgumentException e) {
		throw e;
	} catch (Exception e) {
		log.error("Exception in create Spaces or Areas details", e);
		if (con != null) {
			TransactionManager.rollback(con);
		}
		throw e;
	} finally {
		if (con != null) {
			TransactionManager.end(con);
			db.closeConnection(con);
		}
		log.info("Spaces or Areas Details completed");
	}
}

public List<RoomSettingsBean> getAllSpacesorAreasonQuery(
		RoomSettingsBean bean) {
    Connection con = null;
    try {
        log.info(
            "Spaces or Areas Service : get Spaces or Areas details started"
        );
        con = db.getconnection();
        TransactionManager.begin(con);
        List<RoomSettingsBean> list =
                dDao.getAllSpaceorareasonQuery(con,bean);
        TransactionManager.commit(con);
        log.info(
            "Spaces or Areas Service : Combined Spaces or Areas details retrieved. count={}",
            list != null ? list.size() : 0
        );
        return list;
    } catch (Exception e) {
        log.error(
            "Exception in get Spaces or Areas Details()",
            e
        );
        TransactionManager.rollback(con);
        return null;
    } finally {
        TransactionManager.end(con);
        db.closeConnection(con);

        log.info(
            "Spaces or Areas Service : Spaces or Areas Details completed"
        );
    }
}

public boolean updateSpacesorAreas(RoomSettingsBean bean) {
	Connection con = null;
	// Safety check to prevent NullPointerExceptions during initial state logging
	String spaceid = (bean != null) ? bean.getSpaceid() : null;
	log.debug("Service starting Update Space or Areas details update process. Target  {}", spaceid);
	try {
		con = db.getconnection();
		log.trace("Database connection successfully established for spaceid: {}", spaceid);
		TransactionManager.begin(con);
		log.trace("Transaction context initiated for spaceid: {}", spaceid);
		// Pass connection context to the DAO layer
		boolean status = dDao.updateSpacesorAreas(con, bean);
		if (status) {
			TransactionManager.commit(con);
			log.info("Space or Areas details updated and committed successfully. spaceid: {}", spaceid);
		} else {
			TransactionManager.rollback(con);
			log.warn("DAO reported zero rows affected. Transaction rolled back. spaceid: {}", spaceid);
		}
		return status;
	} catch (Exception e) {
		TransactionManager.rollback(con);
		log.error(
				"Critical error encountered during Space or Areas details update. Transaction rolled back. spaceid: {}",
				spaceid, e);
		return false;
	} finally {
		try {
			TransactionManager.end(con);
			log.trace("Transaction context finalized cleanly for spaceid: {}", spaceid);
		} catch (Exception ex) {
			log.error("Failed to cleanly finalize transaction context for spaceid: {}", spaceid, ex);
		}
	try {
			db.closeConnection(con);
			log.trace("Database connection returned to pool for spaceid: {}", spaceid);
		} catch (Exception ex) {
			log.error("Failed to close database connection for spaceid: {}", spaceid, ex);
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
				log.info("Service: Successfully deleted Space or Areas Details record and committed transaction. ID: {}",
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
			log.error("Service: Database error while deleting Space or Areas Details. Transaction rolled back. ID: {}",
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
}