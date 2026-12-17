package com.mkjcstock.service.roomallocation;

import java.sql.Connection;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;
import com.mkjcstock.dao.roomallocation.RoomAllocationDao;
import com.mkjcstock.bean.roomallocation.RoomAllocationBean;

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
	
	public String deleteAllottedItem(RoomAllocationBean bean) {
	    Connection con = null;
	    String grialid = (bean != null)
	                    ? bean.getGrialid()
	                    : null;
	    log.debug("Service starting Room Allocation. grialid: {}",grialid);
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        String status =dao.deleteAllottedItem(con, bean);
	        if ("SUCCESS".equals(status)) {
	            TransactionManager.commit(con);
	            log.info("Generic Item Room Allocation delete committed successfully. grialid: {}",grialid);
	        } else {
	            TransactionManager.rollback(con);
	            log.warn("Generic Item Room Allocation deletion rejected. Transaction rolled back. grialid: {}",grialid);
	        }
	        return status;
	    } catch (Exception e) {
	        try {
	            TransactionManager.rollback(con);
	        } catch (Exception rollbackEx) {
	            log.error("Rollback failed. grialid: {}",grialid,rollbackEx);
	        }
	        log.error("Critical error while deleting Generic Item Room Allocation. grialid: {}",grialid,e);
	        return "SYSTEM_ERROR";
	    } finally {
	        try {
	            TransactionManager.end(con);
	        } catch (Exception ex) {
	            log.error("Failed to finalize transaction. grialid: {}",grialid,ex);
	        }
	        try {
	            db.closeConnection(con);
	        } catch (Exception ex) {
	            log.error("Failed to close database connection. grialid:{}",grialid,ex);
	        }
	    }
	}
	
	public RoomAllocationBean allotSerialnoDtltoRoom(RoomAllocationBean bean) throws Exception {
		if (bean == null) {
			throw new IllegalArgumentException("Allotted serial number details are required.");
		}
		Connection con = null;
		try {
			log.info("Serial number allotted has been started");
			con = db.getconnection();
			TransactionManager.begin(con);
			RoomAllocationBean existing =
			        dao.getSerialnoDetailsAlreadyAlloted(con, bean);

			if (existing != null) {
			    throw new IllegalArgumentException(
			        "Already utilized this serial number: " + existing.getArsnid());
			}

			int limit = dao.getSerialAllocationLimit(con, bean);
			int allotted = dao.countSerialsAllottedToRoom(con, bean);

			if (allotted >= limit) {
			    throw new IllegalArgumentException(
			        "Room allocation limit reached. Allowed: " + limit
			        + ", already allotted: " + allotted);
			}

			RoomAllocationBean result = dao.allotSerialnoDtltoRoom(con, bean);
			if (result == null) {
				throw new IllegalStateException("Failed to allotted serial number record.");
			}
			TransactionManager.commit(con);
			log.info("This serial number allotted successfully on the room. arsnid: {}", result.getArsnid());
			return result;
		} catch (Exception e) {
			rollback(con);
			log.error("Error creating quality check", e);
			throw e;
		} finally {
			endAndClose(con);
		}
	}
	
	public List<RoomAllocationBean> getInvcGenItmSpecDtls(RoomAllocationBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("RoomAllocationService : Got Room allocation details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Vendor Invoice's Item Specification details is empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomAllocationBean> list =
	        		dao.getInvcGenItmSpecDtls(con,bb);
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
		
	public List<RoomAllocationBean> getInvcGenItmSpecCountDtls(RoomAllocationBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("RoomAllocationService : Got Room allocation details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Vendor Invoice's Item Specification details is empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomAllocationBean> list = dao.getInvcGenItmSpecCountDtls(con,bb);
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
	
	public RoomAllocationBean addSpecificationRoomAllocationDetails(RoomAllocationBean bean)
								throws Exception {
		if (bean == null) {
			throw new IllegalArgumentException("Details are required.");
		}
		Connection con = null;
		try {
			log.info("Generic Item (Assembled system) Room Allocation started");
			con = db.getconnection();
			TransactionManager.begin(con);
			RoomAllocationBean result = dao.addSpecificationRoomAllocationDetails(con, bean);
			if (result == null) {
				throw new IllegalStateException("Failed to create the Generic Item (Assembled Computer) room allotment record");
			}
			TransactionManager.commit(con);
			log.info("Generic Item (Assembled Computer) created successfully. aspsrlid: {}", result.getAspsrlid());
			return result;
		} catch (Exception e) {
			rollback(con);
			log.error("Error creating Generic Item (Assembled Computer)", e);
			throw e;
		} finally {
			endAndClose(con);
		}
	}
	
	public List<RoomAllocationBean> getItemSpecInvoiceIdDetails(RoomAllocationBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Allocation generic item assembled system Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Room Allocation generic item assembled system details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomAllocationBean> list =
	        		dao.getItemSpecInvoiceIdDetails(con,bb); //pending on dao side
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
	
	public RoomAllocationBean allotSpecSerialnoDtltoRoom(RoomAllocationBean bean) throws Exception {
		if (bean == null) {
			throw new IllegalArgumentException("Allotted serial number details are required.");
		}
		Connection con = null;
		try {
			log.info("Serial number allotted has been started");
			con = db.getconnection();
			TransactionManager.begin(con);
			RoomAllocationBean existing =
			        dao.getSpecSerialnoDetailsAlreadyAlloted(con, bean);

			if (existing != null) {
			    throw new IllegalArgumentException(
			        "This serial number is already allotted: " + existing.getAgenitmspsrlid());
			}
			int limit = dao.getSpecSerialAllocationLimit(con, bean);
			int allotted = dao.countSpecSerialsAllotted(con, bean);
			
			if (allotted >= limit) {
			    throw new IllegalArgumentException(
			        "Room allocation limit reached. Allowed: " + limit
			        + ", already allotted: " + allotted);
			}
			
			RoomAllocationBean result = dao.allotSpecSerialnoDtltoRoom(con, bean);
			if (result == null) {
				throw new IllegalStateException("Failed to allotted serial number record.");
			}
			TransactionManager.commit(con);
			log.info("This serial number allotted successfully on the room. arsnid: {}", result.getAgenitmspsrlid());
			return result;
		} catch (Exception e) {
			rollback(con);
			log.error("Error creating quality check", e);
			throw e;
		} finally {
			endAndClose(con);
		}
	}
	
	public List<RoomAllocationBean> getSpecItmImgdCodeDtls(RoomAllocationBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Allocation generic item assembled system Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Room Allocation generic item assembled system details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomAllocationBean> list =
	        		dao.getSpecItmImgdCodeDtls(con,bb);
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
	
	public List<RoomAllocationBean> getSpecItemRoomAllocationDetails(RoomAllocationBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Allocation Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Room Allocation details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomAllocationBean> list =
	        		dao.getSpecItemRoomAllocationDetails(con,bb); //pending on dao side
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
		
	public String deleteSpecAllottedItem(RoomAllocationBean bean) {
	    Connection con = null;
	    String aspsrlid = (bean != null)
	                    ? bean.getAspsrlid()
	                    : null;
	    log.debug("Service starting Room Allocation. grialid: {}",aspsrlid);
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        String status =dao.deleteSpecAllottedItem(con, bean);
	        if ("SUCCESS".equals(status)) {
	            TransactionManager.commit(con);
	            log.info("Custom Generic Item (Generic Item) Room Allocation delete "
	            		+ "committed successfully. aspsrlid: {}",aspsrlid);
	        } else {
	            TransactionManager.rollback(con);
	            log.warn("Custom Generic Item (Generic Item) Room Allocation deletion rejected. "
	            		+ "Transaction rolled back. aspsrlid: {}",aspsrlid);
	        }
	        return status;
	    } catch (Exception e) {
	        try {
	            TransactionManager.rollback(con);
	        } catch (Exception rollbackEx) {
	            log.error("Rollback failed. aspsrlid: {}",aspsrlid,rollbackEx);
	        }
	        log.error("Critical error while deleting Generic Item Room Allocation. aspsrlid: {}",aspsrlid,e);
	        return "SYSTEM_ERROR";
	    } finally {
	        try {
	            TransactionManager.end(con);
	        } catch (Exception ex) {
	            log.error("Failed to finalize transaction. aspsrlid: {}",aspsrlid,ex);
	        }
	        try {
	            db.closeConnection(con);
	        } catch (Exception ex) {
	            log.error("Failed to close database connection. aspsrlid:{}",aspsrlid,ex);
	        }
	    }
	}
	
	public List<RoomAllocationBean> getRoomAllocationwithSerialNoDetails(RoomAllocationBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Allocation Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Room Allocation details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomAllocationBean> list =
	        		dao.getRoomAllocationwithSerialNoDetails(con,bb); //pending on dao side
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
	
	public List<RoomAllocationBean> getSpecItemSrlNoRoomAllocationDetails(RoomAllocationBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Allocation Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Room Allocation details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomAllocationBean> list =
	        		dao.getSpecItemSrlNoRoomAllocationDetails(con,bb); //pending on dao side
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
	
	public List<RoomAllocationBean> getRoomAllocationCriteriaAppliedDetails(RoomAllocationBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Allocation Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Room Allocation details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomAllocationBean> list =
	        		dao.getRoomAllocationCriteriaAppliedDetails(con,bb); //pending on dao side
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
	
	public List<RoomAllocationBean> getRoomItemShiftAgain(RoomAllocationBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Allocation Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Room Allocation details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomAllocationBean> list =
	        		dao.getRoomItemShiftAgain(con,bb); //pending on dao side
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
	
	public List<RoomAllocationBean> getRoomAllotSrlNoCriteriaDetails(RoomAllocationBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Allocation Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Room Allocation details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomAllocationBean> list = dao.getRoomAllotSrlNoCriteriaDetails(con,bb); //pending on dao side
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
	
	public List<RoomAllocationBean> getRoomSrlNoAllocationDetails(RoomAllocationBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Allocation Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Room Allocation details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomAllocationBean> list = dao.getRoomSrlNoAllocationDetails(con,bb); //pending on dao side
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
	
	public List<RoomAllocationBean> getRoomSrlnoItemShiftAgain(RoomAllocationBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Allocation Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Room Allocation details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomAllocationBean> list = dao.getRoomSrlnoItemShiftAgain(con,bb); //pending on dao side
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
	
	public List<RoomAllocationBean> getRoomSpecAllocationCriteriaAppliedDetails(RoomAllocationBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Allocation Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Room Allocation details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomAllocationBean> list = dao.getRoomSpecAllocationCriteriaAppliedDetails(con,bb); //pending on dao side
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
	
	public List<RoomAllocationBean> getSpecRoomAllocationDetails(RoomAllocationBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Allocation Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Room Allocation details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomAllocationBean> list = dao.getSpecRoomAllocationDetails(con,bb); //pending on dao side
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
				log.error("Error ending Room Allocation transaction", endError);
			} finally {
				db.closeConnection(con);
			}
		}
	}
	
	public List<RoomAllocationBean> getRoomSpecAllotSrlNoCriteriaAppDetls(RoomAllocationBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Allocation Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Room Allocation details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomAllocationBean> list =
	        		dao.getRoomSpecAllotSrlNoCriteriaAppDetls(con,bb); //pending on dao side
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
	
	public List<RoomAllocationBean> getRoomSpecItemSrlnoShiftAgain(RoomAllocationBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Allocation Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Room Allocation details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomAllocationBean> list =
	        		dao.getRoomSpecItemSrlnoShiftAgain(con,bb); //pending on dao side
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