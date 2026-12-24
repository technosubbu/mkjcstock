package com.mkjcstock.service.roomshifting;

import java.sql.Connection;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.roomshifting.RoomShiftingBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;
import com.mkjcstock.dao.roomallocation.RoomAllocationDao;
import com.mkjcstock.dao.roomshifting.RoomShiftingDao;

public class RoomShiftingService {
	private static final Logger log = LogManager.getLogger(RoomShiftingService.class);
	RoomShiftingDao dao=new RoomShiftingDao();
	private final DBConnection db = new DBConnection();

	public List<RoomShiftingBean> getGrialidBasedDetails(RoomShiftingBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Shifting Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Room Shifting details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomShiftingBean> list =
	        		dao.getGrialidBasedDetails(con,bb); //pending on dao side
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
		
	public RoomShiftingBean addRoomSpecShiftingDetails(RoomShiftingBean bean) throws Exception {
		if (bean == null) {
			throw new IllegalArgumentException("Details are required.");
		}
		Connection con = null;
		try {
			log.info("Room Allocation started");
			con = db.getconnection();
			TransactionManager.begin(con);
			RoomShiftingBean result = dao.addRoomSpecShiftingDetails(con, bean);
			if (result == null) {
				throw new IllegalStateException("Failed to create the room shifting record");
			}
			TransactionManager.commit(con);
			log.info("Room shifting successfully. aspsrlid: {}", result.getAspsrlid());
			return result;
		} catch (Exception e) {
			rollback(con);
			log.error("Error creating Room shifting", e);
			throw e;
		} finally {
			endAndClose(con);
		}
	}
		
	public List<RoomShiftingBean> getRsftidBasedDetails(RoomShiftingBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Shifting Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Room Shifting details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomShiftingBean> list =
	        		dao.getRsftidBasedDetails(con,bb);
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
	
	public RoomShiftingBean addRoomShiftingAgainDetails(RoomShiftingBean bean)
	        throws Exception {
	    if (bean == null) {
	        throw new IllegalArgumentException("Details are required.");
	    }
	    Connection con = null;
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);

	        RoomShiftingBean result = dao.addRoomShiftingAgainDetails(con, bean);
	        if (result == null) {
	            throw new IllegalStateException(
	                    "Failed to create the room shifting record.");
	        }

	        TransactionManager.commit(con);
	        return result;
	    } catch (Exception e) {
	        TransactionManager.rollback(con);
	        log.error("Error creating room shifting record", e);
	        throw e;
	    } finally {
	        TransactionManager.end(con);
	        db.closeConnection(con);
	    }
	}
	
	public List<RoomShiftingBean> getArsnidBasedDetails(RoomShiftingBean bb) {
	    Connection con = null;
	   try {
	 	    log.info("Room Shifting Service Details");
	 	    if(bb==null) {
	 		   throw new IllegalArgumentException("Got Arsnid Room Shifting details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomShiftingBean> list =
	        		dao.getArsnidBasedDetails(con,bb); //pending on dao side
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
	
	public RoomShiftingBean addSrlNoRoomShiftingDetails(RoomShiftingBean bean) throws Exception {
		if (bean == null) {
			throw new IllegalArgumentException("Details are required.");
		}
		Connection con = null;
		try {
			log.info("Room Allocation started");
			con = db.getconnection();
			TransactionManager.begin(con);
			RoomShiftingBean result = dao.addSrlNoRoomShiftingDetails(con, bean);
			if (result == null) {
				throw new IllegalStateException("Failed to create the room shifting record");
			}
			TransactionManager.commit(con);
			log.info("Room shifting successfully. arsnid: {}", result.getArsnid());
			return result;
		} catch (Exception e) {
			rollback(con);
			log.error("Error creating Room shifting", e);
			throw e;
		} finally {
			endAndClose(con);
		}
	}
	
	public List<RoomShiftingBean> getRsfsrnoidBasedDetails(RoomShiftingBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Shifting Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Room Shifting details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomShiftingBean> list =
	        		dao.getRsfsrnoidBasedDetails(con,bb);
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
	
	public RoomShiftingBean addRoomSrlNoShiftingAgainDetails(RoomShiftingBean bean)
	        throws Exception {
	    if (bean == null) {
	        throw new IllegalArgumentException("Details are required.");
	    }
	    Connection con = null;
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);

	        RoomShiftingBean result = dao.addRoomSrlNoShiftingAgainDetails(con, bean);
	        if (result == null) {
	            throw new IllegalStateException(
	                    "Failed to create the room shifting record.");
	        }

	        TransactionManager.commit(con);
	        return result;
	    } catch (Exception e) {
	        TransactionManager.rollback(con);
	        log.error("Error creating room shifting record", e);
	        throw e;
	    } finally {
	        TransactionManager.end(con);
	        db.closeConnection(con);
	    }
	}
	
	public List<RoomShiftingBean> getAspsrlidBasedDetails(RoomShiftingBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Room Shifting Service Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Room Shifting details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<RoomShiftingBean> list =
	        		dao.getAspsrlidBasedDetails(con,bb); //pending on dao side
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
	
	public RoomShiftingBean addRoomShiftingDetails(RoomShiftingBean bean) throws Exception {
		if (bean == null) {
			throw new IllegalArgumentException("Details are required.");
		}
		Connection con = null;
		try {
			log.info("Room Allocation started");
			con = db.getconnection();
			TransactionManager.begin(con);
			RoomShiftingBean result = dao.addRoomShiftingDetails(con, bean);
			if (result == null) {
				throw new IllegalStateException("Failed to create the room shifting record");
			}
			TransactionManager.commit(con);
			log.info("Room shifting successfully. grialid: {}", result.getGrialid());
			return result;
		} catch (Exception e) {
			rollback(con);
			log.error("Error creating Room shifting", e);
			throw e;
		} finally {
			endAndClose(con);
		}
	}
	
		public RoomShiftingBean addSpecSrlNoRoomShiftingDetails(RoomShiftingBean bean) throws Exception {
		if (bean == null) {
			throw new IllegalArgumentException("Details are required.");
		}
		Connection con = null;
		try {
			log.info("Room Allocation started");
			con = db.getconnection();
			TransactionManager.begin(con);
			RoomShiftingBean result = dao.addSpecSrlNoRoomShiftingDetails(con, bean);
			if (result == null) {
				throw new IllegalStateException("Failed to create the room shifting record");
			}
			TransactionManager.commit(con);
			log.info("Room shifting successfully. arsnid: {}", result.getArsnid());
			return result;
		} catch (Exception e) {
			rollback(con);
			log.error("Error creating Room shifting", e);
			throw e;
		} finally {
			endAndClose(con);
			}
		}
	
		public List<RoomShiftingBean> getAgenitmspsrlidBasedDetails(RoomShiftingBean bb) {
		    Connection con = null;
		   try {
		 	    log.info("Room Shifting Service Details");
		 	    if(bb==null) {
		 		   throw new IllegalArgumentException("Got Agenitmspsrlid Room Shifting details are empty");
		 	    }
		        con = db.getconnection();
		        TransactionManager.begin(con);
		        List<RoomShiftingBean> list =
		        		dao.getAgenitmspsrlidBasedDetails(con,bb); 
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
		
		public List<RoomShiftingBean> getSitrsridBasedDetails(RoomShiftingBean bb) {
		    Connection con = null;
		   try {
		 	   log.info("Room Shifting Service Details");
		 	   if(bb==null) {
		 		   throw new IllegalArgumentException("Got Room Shifting details are empty");
		 	    }
		        con = db.getconnection();
		        TransactionManager.begin(con);
		        List<RoomShiftingBean> list =
		        		dao.getSitrsridBasedDetails(con,bb);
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
		
		public RoomShiftingBean addRoomSrlNoSpecShiftingAgainDetails(RoomShiftingBean bean)
		        throws Exception {
		    if (bean == null) {
		        throw new IllegalArgumentException("Details are required.");
		    }
		    Connection con = null;
		    try {
		        con = db.getconnection();
		        TransactionManager.begin(con);
		        RoomShiftingBean result = dao.addRoomSrlNoSpecShiftingAgainDetails(con, bean);
		        if (result == null) {
		            throw new IllegalStateException(
		                    "Failed to create the room shifting record.");
		        }
		        TransactionManager.commit(con);
		        return result;
		    } catch (Exception e) {
		        TransactionManager.rollback(con);
		        log.error("Error creating room shifting record", e);
		        throw e;
		    } finally {
		        TransactionManager.end(con);
		        db.closeConnection(con);
		    }
		}
		
		
		public List<RoomShiftingBean> getGrialidDetails(RoomShiftingBean bb) {
		    Connection con = null;
		   try {
		 	   log.info("Room Shifting Service Details");
		 	   if(bb==null) {
		 		   throw new IllegalArgumentException("Got Room Shifting details are empty");
		 	    }
		        con = db.getconnection();
		        TransactionManager.begin(con);
		        List<RoomShiftingBean> list =
		        		dao.getGrialidDetails(con,bb);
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
		
		public RoomShiftingBean addRoomSrlNoSpecShiftingAgainDetails(RoomShiftingBean bean)
		        throws Exception {
		    if (bean == null) {
		        throw new IllegalArgumentException("Details are required.");
		    }
		    Connection con = null;
		    try {
		        con = db.getconnection();
		        TransactionManager.begin(con);
		        RoomShiftingBean result = dao.addRoomSrlNoSpecShiftingAgainDetails(con, bean);
		        if (result == null) {
		            throw new IllegalStateException(
		                    "Failed to create the room shifting record.");
		        }
		        TransactionManager.commit(con);
		        return result;
		    } catch (Exception e) {
		        TransactionManager.rollback(con);
		        log.error("Error creating room shifting record", e);
		        throw e;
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
}