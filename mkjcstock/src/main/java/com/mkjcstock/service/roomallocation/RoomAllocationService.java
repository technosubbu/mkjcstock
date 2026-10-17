package com.mkjcstock.service.roomallocation;

import java.sql.Connection;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


import com.mkjcstock.bean.invoice.InvoiceBean;
import com.mkjcstock.bean.qualtychck.QualityCheckingBean;
import com.mkjcstock.bean.roomallocation.RoomAllocationBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;
import com.mkjcstock.dao.roomallocation.RoomAllocationDao;

public class RoomAllocationService {
	private static final Logger log = LogManager.getLogger(RoomAllocationService.class);
	RoomAllocationDao dao=new RoomAllocationDao();
	private final DBConnection db = new DBConnection();

	public RoomAllocationBean addRoomAllocationDetails(RoomAllocationBean bean) throws Exception {
		if (bean == null) {
			throw new IllegalArgumentException("Details are required.");
		}
		Connection con = null;
		try {
			log.info("Room Allocation started");
			con = db.getconnection();
			TransactionManager.begin(con);
			RoomAllocationBean result = dao.addRoomAllocationDetails(con, bean);
			if (result == null) {
				throw new IllegalStateException("Failed to create the room allotment record");
			}
			TransactionManager.commit(con);
			log.info("Room Allotment created successfully. grialid: {}", result.getGrialid());
			return result;
		} catch (Exception e) {
			rollback(con);
			log.error("Error creating Room Allocation", e);
			throw e;
		} finally {
			endAndClose(con);
		}
	}
		
	public List<RoomAllocationBean> getInvidDetails(RoomAllocationBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Allocation Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Room Allocation details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomAllocationBean> list =
	        		dao.getInvidDetails(con,bb); //pending on dao side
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
	
	public List<RoomAllocationBean> getRoomAllocationDetails(RoomAllocationBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Allocation Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Room Allocation details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomAllocationBean> list =
	        		dao.getRoomAllocationDetails(con,bb); //pending on dao side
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
	
	private void rollback(Connection con){
		if (con != null) {
			try {
				TransactionManager.rollback(con);
			} catch (Exception rollbackError) {
				log.error("Error rolling back Room Allocation transaction", rollbackError);
			}
		}
	}

	private void endAndClose(Connection con){
		if (con != null) {
			try {
				TransactionManager.end(con);
			} catch (Exception endError) {
				log.error("Error ending quality check transaction", endError);
			} finally {
				db.closeConnection(con);
			}
		}
	}
}