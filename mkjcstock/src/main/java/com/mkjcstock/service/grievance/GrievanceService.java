package com.mkjcstock.service.grievance;

import java.sql.Connection;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;
import com.mkjcstock.bean.grievance.GrievanceBean;
import com.mkjcstock.dao.grievance.GrievanceDao;

public class GrievanceService {
	private static final Logger log = LogManager.getLogger(GrievanceService.class);
	GrievanceDao dao = new GrievanceDao();
	private final DBConnection db = new DBConnection();

	public List<GrievanceBean> getGrialidDetails(GrievanceBean bb) {
		Connection con = null;
		try {
			log.info("Room Shifting Service Details");
			if (bb == null) {
				throw new IllegalArgumentException("The item details are empty ");
			}
			con = db.getconnection();
			TransactionManager.begin(con);
			List<GrievanceBean> list = dao.getGrialidBasedDetails(con, bb);
			TransactionManager.commit(con);
			if (list != null && !list.isEmpty()) {
				boolean ticketAlreadyRaised = list.stream()
						.anyMatch(g -> g.getStatus() != null && !g.getStatus().equalsIgnoreCase("resolved"));
				if (ticketAlreadyRaised) {
					bb.setMessage("Already ticket raised and that ticket is under process.");
					bb.setStatus("logged");
				} else {
					bb.setMessage("Previous ticket resolved. You can raise a new ticket.");
					bb.setStatus("resolved");
				}
			} else {
				bb.setMessage("You can raise a new ticket.");
			}
			return list;
		} catch (Exception e) {
			TransactionManager.rollback(con);
			log.error("Error retrieving Room Shifting details", e);
			return null;
		} finally {
			TransactionManager.end(con);
			db.closeConnection(con);
		}
	}

	public GrievanceBean raiseNewTicket(GrievanceBean bean) throws Exception {
		if (bean == null) {
			throw new IllegalArgumentException("Details are required.");
		}
		Connection con = null;
		try {
			con = db.getconnection();
			TransactionManager.begin(con);
			GrievanceBean result = dao.addGrievanceDetails(con, bean);
			if (result == null) {
				throw new IllegalStateException("Failed to Raise the ticket.");
			}
			TransactionManager.commit(con);
			return result;
		} catch (Exception e) {
			TransactionManager.rollback(con);
			log.error("Error raise the ticket.", e);
			throw e;
		} finally {
			TransactionManager.end(con);
			db.closeConnection(con);
		}
	}
	
	public List<GrievanceBean> getRaisedTicketDetails(GrievanceBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Shifting Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Raised Ticket details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<GrievanceBean> list =
	        		dao.getRaisedTicketDetails(con,bb);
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