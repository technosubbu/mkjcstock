package com.mkjcstock.service.roomutilization;

import java.sql.Connection;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.dao.connection.DBConnection;

import com.mkjcstock.bean.general.sitesettings.room.RoomSettingsBean;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;
import com.mkjcstock.dao.general.roomutilization.RoomUtilizationDao;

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

}