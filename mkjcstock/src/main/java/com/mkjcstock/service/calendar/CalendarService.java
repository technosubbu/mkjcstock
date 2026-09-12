package com.mkjcstock.service.calendar;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.calendar.CalendarBean;
import com.mkjcstock.dao.calendar.CalendarDao;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;
import com.mkjcstock.exception.DatabaseConnectionException;

public class CalendarService {

    private static final Logger log =
            LogManager.getLogger(CalendarService.class);

    private CalendarDao nDao;

    private DBConnection db;

    public CalendarService() {
        nDao = new CalendarDao();
        db= new DBConnection();
    }
    
    public CalendarBean addScheduleTypeDetails(CalendarBean bb) throws Exception {
		Connection con = null;
		try {
			log.info("CalendarService : Schedule Type Details Maintained has been started");
			if (bb == null) {
				throw new IllegalArgumentException("Schedule Type details is empty.");
			}
			con = db.getconnection();
			TransactionManager.begin(con);

			// --- 1. DUPLICATE CHECK LOGIC ---
			CalendarBean existingBean = nDao.getScheduleTypeDetls(con, bb);
			if (existingBean != null) {
				log.info("Schedule Type Details already exists. ", existingBean.getSchid());

				TransactionManager.rollback(con);

				throw new IllegalArgumentException("Schedule Type Details already exist (ID: "
						+ existingBean.getSchid() + ").");
			}

			// --- 2. INSERT NEW RECORD ---
			CalendarBean result = nDao.insertScheduleType(con, bb);
			if (result == null || result.getSchid() == null) {
				TransactionManager.rollback(con);
				throw new RuntimeException("Failed to create record.");
			}

			TransactionManager.commit(con);
			log.info("Schedule Created successfully. : {}", result.getSchid());
			return result;

		} catch (IllegalArgumentException e) {
			// Propagate validation/duplicate exception directly up to the servlet
			// controller layer
			throw e;
		} catch (Exception e) {
			log.error("Exception in create Schedule details", e);
			if (con != null) {
				TransactionManager.rollback(con);
			}
			throw e;
		} finally {
			if (con != null) {
				TransactionManager.end(con);
				db.closeConnection(con);
			}
			log.info("Schedule Details completed");
		}
	}
    
    
    
    public List<CalendarBean> getScheduleTypes() {
        Connection con = null;
        try {
            log.info(
                "CalendarService : getScheduleTypes started"
            );
            con = db.getconnection();
            TransactionManager.begin(con);
            List<CalendarBean> list =
                    nDao.getScheduleTypes(con);
            TransactionManager.commit(con);
            return list;
        } catch (Exception e) {
            log.error(
                "Exception in getScheduleTypes()",
                e
            );
            TransactionManager.rollback(con);
            return null;
        } finally {
            TransactionManager.end(con);
            db.closeConnection(con);
            log.info(
                "CalendarService : getScheduleTypes completed"
            );
        }
    }

    public CalendarBean addCalendarEventDetails(CalendarBean bb) throws Exception {
		Connection con = null;
		try {
			log.info("CalendarService : Event Creation has been started");
			if (bb == null) {
				throw new IllegalArgumentException("Event Creation details is empty.");
			}
			con = db.getconnection();
			TransactionManager.begin(con);
			// --- 1. INSERT NEW RECORD ---
			System.out.println("ths is service layer "+bb.getTypename());
			CalendarBean result = nDao.insertEvents(con, bb);
			if (result == null || result.getEventid() == null) {
				TransactionManager.rollback(con);
				throw new RuntimeException("Failed to create record.");
			}
			TransactionManager.commit(con);
			log.info("Event Created successfully. : {}", result.getEventid());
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
    
    public List<CalendarBean> getAllEventsDetailsBasedonQuery(
            CalendarBean bean) {

        Connection con = null;

        try {

            log.info(
                "CalendarService : getScheduleEventDetails started"
            );

            con = db.getconnection();

            TransactionManager.begin(con);

            List<CalendarBean> list =
                    nDao.getAllEventsDetailsBasedonQuery(
                        con,
                        bean
                    );

            TransactionManager.commit(con);

            log.info(
                "CalendarService : Combined schedule details retrieved. count={}",
                list != null ? list.size() : 0
            );

            return list;

        } catch (Exception e) {

            log.error(
                "Exception in getScheduleEventDetails()",
                e
            );

            TransactionManager.rollback(con);

            return null;

        } finally {

            TransactionManager.end(con);

            db.closeConnection(con);

            log.info(
                "CalendarService : getScheduleEventDetails completed"
            );
        }
    }

	public List<CalendarBean> getAllScheduleTypeList(CalendarBean bb) {
		Connection con = null;
		try {
			log.info("IncExpenSettngsService : " + "Got Account settings details");
			if (bb == null) {
				throw new IllegalArgumentException("Details are empty");
			}
			con = db.getconnection();
			TransactionManager.begin(con);
			List<CalendarBean> list = nDao.getAlltheScheduleTypeList(con, bb);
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

    /*
     * ============================================================
     * 3. GET SINGLE EVENT BY ID
     * ============================================================
     */
    public CalendarBean getScheduleEventById(
            String eventId) {

        Connection con = null;

        try {

            if (eventId == null ||
                eventId.trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Event ID is missing."
                );
            }

            log.info(
                "CalendarService : getScheduleEventById started. eventId={}",
                eventId
            );

            con = db.getconnection();

            TransactionManager.begin(con);

            CalendarBean bean =
                    nDao.getScheduleEventById(
                        con,
                        eventId
                    );

            TransactionManager.commit(con);

            return bean;

        } catch (Exception e) {

            log.error(
                "Exception in getScheduleEventById(). eventId="
                + eventId,
                e
            );

            TransactionManager.rollback(con);

            return null;

        } finally {

            TransactionManager.end(con);

            db.closeConnection(con);
        }
    }


    /*
     * ============================================================
     * 4. INSERT SCHEDULE TYPE
     *
     * Table:
     * scheduletype
     * ============================================================
     */
    public CalendarBean addScheduleType(CalendarBean bean)throws Exception {

    	Connection con = null;

    	try {

    	    log.info("CalendarService : addScheduleType started");

    	    if (bean == null) {
    	        throw new IllegalArgumentException(
    	            "Schedule type details are empty."
    	        );
    	    }

    	    if (bean.getTypename() == null ||
    	        bean.getTypename().trim().isEmpty()) {

    	        throw new IllegalArgumentException(
    	            "Schedule type name is required."
    	        );
    	    }

    	    con = db.getconnection();

    	    if (con == null) {
    	        throw new SQLException("Database connection is null.");
    	    }

    	    TransactionManager.begin(con);

    	    boolean exists = nDao.checkScheduleType(con, bean);

    	    if (exists) {

    	        TransactionManager.rollback(con);

    	        throw new IllegalArgumentException(
    	            "Schedule type already exists."
    	        );
    	    }

    	    CalendarBean result =
    	        nDao.insertScheduleType(con, bean);

    	    if (result == null) {

    	        TransactionManager.rollback(con);

    	        throw new RuntimeException(
    	            "Failed to create schedule type."
    	        );
    	    }

    	    TransactionManager.commit(con);

    	    log.info(
    	        "Schedule type added successfully. schid={}",
    	        result.getSchid()
    	    );

    	    return result;

    	} catch (Exception e) {

    	    log.error(
    	        "Exception in addScheduleType()",
    	        e
    	    );

    	    try {
    	        if (con != null) {
    	            TransactionManager.rollback(con);
    	        }
    	    } catch (Exception rollbackEx) {
    	        log.error(
    	            "Rollback failed",
    	            rollbackEx
    	        );
    	    }

    	    throw e;

    	} finally {

    	    try {
    	        if (con != null) {
    	            TransactionManager.end(con);
    	            db.closeConnection(con);
    	        }
    	    } catch (Exception closeEx) {
    	        log.error(
    	            "Error closing database connection",
    	            closeEx
    	        );
    	    }

    	    log.info(
    	        "CalendarService : addScheduleType completed"
    	    );
    	}

           
    }
  
    
    
    public CalendarBean addScheduleEvent(
            CalendarBean bean)
            throws Exception {

        Connection con = null;

        try {

            log.info(
                "CalendarService : addScheduleEvent started"
            );


            /*
             * Basic validation
             */
            if (bean == null) {

                throw new IllegalArgumentException(
                    "Schedule event details are empty."
                );
            }


            if (bean.getSchid() == null ||
                bean.getSchid().trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Schedule type is required."
                );
            }


            if (bean.getTitle() == null ||
                bean.getTitle().trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Event title is required."
                );
            }


            if (bean.getStartdate() == null ||
                bean.getStartdate().trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Start date is required."
                );
            }


            con = db.getconnection();

            TransactionManager.begin(con);


            /*
             * Check duplicate event
             */
            boolean exists =
                    nDao.checkScheduleEvent(
                        con,
                        bean
                    );

            if (exists) {

                log.error(
                    "Schedule event already exists. title={}",
                    bean.getTitle()
                );

                TransactionManager.rollback(con);

                throw new IllegalArgumentException(
                    "Schedule event already exists."
                );
            }


            /*
             * Insert event
             */
            CalendarBean result =
                    nDao.insertScheduleEvent(
                        con,
                        bean
                    );

            if (result == null) {

                TransactionManager.rollback(con);

                throw new RuntimeException(
                    "Failed to create schedule event."
                );
            }


            TransactionManager.commit(con);

            log.info(
                "Schedule event added successfully. eventId={}",
                result.getEventid()
            );

            return result;

        } catch (Exception e) {

            log.error(
                "Exception in addScheduleEvent()",
                e
            );

            TransactionManager.rollback(con);

            throw e;

        } finally {

            TransactionManager.end(con);

            db.closeConnection(con);

            log.info(
                "CalendarService : addScheduleEvent completed"
            );
        }
    }
 
    public boolean updateCalenderDetails(CalendarBean bean) {
		Connection con = null;

		// Safety check to prevent NullPointerExceptions during initial state logging
		String schid = (bean != null) ? bean.getSchid() : null;
		log.debug("Service starting Update Calendar details update process. Target SCHID: {}", schid);
		try {
			con = db.getconnection();
			log.trace("Database connection successfully established for schid: {}", schid);
			TransactionManager.begin(con);
			log.trace("Transaction context initiated for schid: {}", schid);
			// Pass connection context to the DAO layer
			boolean status = nDao.updateCalenderDetails(con, bean);
			if (status) {
				TransactionManager.commit(con);
				log.info("Schdeule Type details updated and committed successfully. schid: {}", schid);
			} else {
				TransactionManager.rollback(con);
				log.warn("DAO reported zero rows affected. Transaction rolled back. schid: {}", schid);
			}
			return status;
		} catch (Exception e) {
			TransactionManager.rollback(con);
			log.error(
					"Critical error encountered during Schedule Type details update. Transaction rolled back. schid: {}",
					schid, e);
			return false;

		} finally {
			try {
				TransactionManager.end(con);
				log.trace("Transaction context finalized cleanly for schid: {}", schid);
			} catch (Exception ex) {
				log.error("Failed to cleanly finalize transaction context for INEXID: {}", schid, ex);
			}

			try {
				db.closeConnection(con);
				log.trace("Database connection returned to pool for schid: {}", schid);
			} catch (Exception ex) {
				log.error("Failed to close database connection for schid: {}", schid, ex);
			}
		}
	}
    
    public boolean updateEventDetails(CalendarBean bean) {
		Connection con = null;
		// Safety check to prevent NullPointerExceptions during initial state logging
		String eventid = (bean != null) ? bean.getEventid() : null;
		log.debug("Service starting Update Calendar details update process. Target  {}", eventid);
		try {
			con = db.getconnection();
			log.trace("Database connection successfully established for eventid: {}", eventid);
			TransactionManager.begin(con);
			log.trace("Transaction context initiated for eventid: {}", eventid);
			// Pass connection context to the DAO layer
			boolean status = nDao.updateEventDetails(con, bean);
			if (status) {
				TransactionManager.commit(con);
				log.info("Schdeule Type details updated and committed successfully. eventid: {}", eventid);
			} else {
				TransactionManager.rollback(con);
				log.warn("DAO reported zero rows affected. Transaction rolled back. eventid: {}", eventid);
			}
			return status;
		} catch (Exception e) {
			TransactionManager.rollback(con);
			log.error(
					"Critical error encountered during Schedule Type details update. Transaction rolled back. eventid: {}",
					eventid, e);
			return false;
		} finally {
			try {
				TransactionManager.end(con);
				log.trace("Transaction context finalized cleanly for eventid: {}", eventid);
			} catch (Exception ex) {
				log.error("Failed to cleanly finalize transaction context for INEXID: {}", eventid, ex);
			}

			try {
				db.closeConnection(con);
				log.trace("Database connection returned to pool for schid: {}", eventid);
			} catch (Exception ex) {
				log.error("Failed to close database connection for schid: {}", eventid, ex);
			}
		}
	}

    public boolean deleteScheduleTypeValue(CalendarBean bbean) {
		boolean allDeletionsSuccessful = true;
		String schid = bbean.getSchid();
		// Validate input parameters
		if (schid == null || schid.trim().isEmpty()) {
			log.warn(
					"Service: Attempt to delete Schedule Type Details with null or empty ID. Returning false.");
			return false;
		}
		// Support single or multiple comma-separated IDs mapping loops
		String[] idsToDelete = schid.split(",");
		for (String id : idsToDelete) {
			String trimmedId = id.trim();
			if (trimmedId.isEmpty()) {
				log.warn("Service: Encountered an empty ID. Skipping execution block.");
				continue;
			}
			CalendarBean currentDeleteBean = new CalendarBean();
			currentDeleteBean.setSchid(trimmedId);
			boolean currentDeletionStatus = false;
			Connection con = null;
			try {
				// Establish localized connection context for transaction isolation boundaries
				con = db.getconnection();
				TransactionManager.begin(con);
				// Execute cascading deletion loop down inside the DAO layer block
				currentDeletionStatus = nDao.deleteScheduleTypeValue(con, currentDeleteBean);
				if (currentDeletionStatus) {
					TransactionManager.commit(con);
					log.info(
							"Service: Successfully deleted Schedule Type Details record and committed transaction. ID: {}",
							trimmedId);
				} else {
					TransactionManager.rollback(con);
					log.warn(
							"Service: Failed to delete Schedule Type Details record or zero rows affected. Transaction rolled back. ID: {}",
							trimmedId);

					allDeletionsSuccessful = false;
				}
			} catch (DatabaseConnectionException e) {
				TransactionManager.rollback(con);
				log.error("Service: Database error while deleting Schedule Type Details. Transaction rolled back. ID: {}",
						trimmedId, e);

				allDeletionsSuccessful = false;
			} catch (Exception e) {
				TransactionManager.rollback(con);
				log.error(
						"Service: Unexpected error while deleting Schedule Type Details. Transaction rolled back. ID: {}",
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
    
    public boolean deleteCalendarEventsValue(CalendarBean bbean) {
		boolean allDeletionsSuccessful = true;
		String eventid = bbean.getEventid();
		// Validate input parameters
		if (eventid == null || eventid.trim().isEmpty()) {
			log.warn("Service: Attempt to delete Events Details with null or empty ID. Returning false.");
			return false;
		}
		// Support single or multiple comma-separated IDs mapping loops
		String[] idsToDelete = eventid.split(",");
		for (String id : idsToDelete) {
			String trimmedId = id.trim();
			if (trimmedId.isEmpty()) {
				log.warn("Service: Encountered an empty ID. Skipping execution block.");
				continue;
			}
			CalendarBean currentDeleteBean = new CalendarBean();
			currentDeleteBean.setEventid(trimmedId);
			boolean currentDeletionStatus = false;
			Connection con = null;
			try {
				// Establish localized connection context for transaction isolation boundaries
				con = db.getconnection();
				TransactionManager.begin(con);
				// Execute cascading deletion loop down inside the DAO layer block
				currentDeletionStatus = nDao.deleteCalendarEventsValue(con, currentDeleteBean);
				if (currentDeletionStatus) {
					TransactionManager.commit(con);
					log.info(
							"Service: Successfully deleted Events Details record and committed transaction. ID: {}",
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
    
    public boolean updateScheduleEvent(
            CalendarBean bean)
            throws Exception {

        Connection con = null;

        try {

            log.info(
                "CalendarService : updateScheduleEvent started"
            );


            if (bean == null) {

                throw new IllegalArgumentException(
                    "Schedule event details are empty."
                );
            }


            if (bean.getEventid() == null ||
                bean.getEventid().trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Event ID is missing."
                );
            }


            if (bean.getSchid() == null ||
                bean.getSchid().trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Schedule type is required."
                );
            }


            if (bean.getTitle() == null ||
                bean.getTitle().trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Event title is required."
                );
            }


            if (bean.getStartdate() == null ||
                bean.getStartdate().trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Start date is required."
                );
            }


            con = db.getconnection();

            TransactionManager.begin(con);


            /*
             * Check duplicate event excluding
             * current event ID.
             */
            boolean exists =
                    nDao.checkScheduleEventForUpdate(
                        con,
                        bean
                    );

            if (exists) {

                log.error(
                    "Another schedule event already exists. title={}",
                    bean.getTitle()
                );

                TransactionManager.rollback(con);

                throw new IllegalArgumentException(
                    "Another schedule event already exists."
                );
            }


            /*
             * Update
             */
            boolean updated =
                    nDao.updateScheduleEvent(
                        con,
                        bean
                    );

            if (!updated) {

                TransactionManager.rollback(con);

                throw new RuntimeException(
                    "Failed to update schedule event."
                );
            }


            TransactionManager.commit(con);

            log.info(
                "Schedule event updated successfully. eventId={}",
                bean.getEventid()
            );

            return true;

        } catch (Exception e) {

            log.error(
                "Exception in updateScheduleEvent(). eventId="
                + (bean != null ? bean.getEventid() : null),
                e
            );

            TransactionManager.rollback(con);

            throw e;

        } finally {

            TransactionManager.end(con);

            db.closeConnection(con);

            log.info(
                "CalendarService : updateScheduleEvent completed"
            );
        }
    }


    /*
     * ============================================================
     * 8. DELETE SCHEDULE EVENT
     *
     * Table:
     * schedule_events
     * ============================================================
     */
    public boolean deleteScheduleEvent(
            String eventId)
            throws Exception {

        Connection con = null;

        try {

            log.info(
                "CalendarService : deleteScheduleEvent started. eventId={}",
                eventId
            );


            if (eventId == null ||
                eventId.trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Event ID is missing."
                );
            }


            con = db.getconnection();

            TransactionManager.begin(con);


            boolean deleted =
                    nDao.deleteScheduleEvent(
                        con,
                        eventId
                    );

            if (!deleted) {

                TransactionManager.rollback(con);

                throw new RuntimeException(
                    "Failed to delete schedule event."
                );
            }


            TransactionManager.commit(con);

            log.info(
                "Schedule event deleted successfully. eventId={}",
                eventId
            );

            return true;

        } catch (Exception e) {

            log.error(
                "Exception in deleteScheduleEvent(). eventId="
                + eventId,
                e
            );

            TransactionManager.rollback(con);

            throw e;

        } finally {

            TransactionManager.end(con);

            db.closeConnection(con);

            log.info(
                "CalendarService : deleteScheduleEvent completed"
            );
        }
    }


    /*
     * ============================================================
     * 9. DELETE SCHEDULE TYPE
     *
     * IMPORTANT:
     *
     * scheduletype
     *       ↓
     * schedule_events
     *
     * ON DELETE CASCADE
     *
     * Therefore deleting a schedule type also deletes
     * all schedule_events having the same schid.
     * ============================================================
     */
    public boolean deleteScheduleType(
            String schid)
            throws Exception {

        Connection con = null;

        try {

            log.info(
                "CalendarService : deleteScheduleType started. schid={}",
                schid
            );


            if (schid == null ||
                schid.trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Schedule ID is missing."
                );
            }


            con = db.getconnection();

            TransactionManager.begin(con);


            boolean deleted =
                    nDao.deleteScheduleType(
                        con,
                        schid
                    );

            if (!deleted) {

                TransactionManager.rollback(con);

                throw new RuntimeException(
                    "Failed to delete schedule type."
                );
            }


            TransactionManager.commit(con);

            log.info(
                "Schedule type deleted successfully. schid={}",
                schid
            );

            return true;

        } catch (Exception e) {

            log.error(
                "Exception in deleteScheduleType(). schid="
                + schid,
                e
            );

            TransactionManager.rollback(con);

            throw e;

        } finally {

            TransactionManager.end(con);

            db.closeConnection(con);

            log.info(
                "CalendarService : deleteScheduleType completed"
            );
        }
    }


    /*
     * ============================================================
     * 10. GET ACTIVE EVENTS
     *
     * Used by FullCalendar.
     * ============================================================
     */
    public List<CalendarBean> getActiveScheduleEvents(CalendarBean bean) {

        Connection con = null;

        try {

            log.info(
                "CalendarService : getActiveScheduleEvents started"
            );

            con = db.getconnection();

            TransactionManager.begin(con);

            List<CalendarBean> list =
                    nDao.getActiveScheduleEvents(con,bean);

            TransactionManager.commit(con);

            return list;

        } catch (Exception e) {

            log.error(
                "Exception in getActiveScheduleEvents()",
                e
            );

            TransactionManager.rollback(con);

            return null;

        } finally {

            TransactionManager.end(con);

            db.closeConnection(con);

            log.info(
                "CalendarService : getActiveScheduleEvents completed"
            );
        }
    }

   
    public CalendarBean addScheduleTypeAndEvent(CalendarBean bean) {

        Connection con = null;

        try {

            /*
             * =====================================================
             * VALIDATION
             * =====================================================
             */

            if (bean == null) {
                throw new IllegalArgumentException(
                        "Schedule details are missing.");
            }

            if (bean.getTypename() == null
                    || bean.getTypename().trim().isEmpty()) {

                throw new IllegalArgumentException(
                        "Schedule type is required.");
            }

            if (bean.getTitle() == null
                    || bean.getTitle().trim().isEmpty()) {

                throw new IllegalArgumentException(
                        "Event title is required.");
            }

            if (bean.getStartdate() == null
                    || bean.getStartdate().trim().isEmpty()) {

                throw new IllegalArgumentException(
                        "Start date is required.");
            }

            if (bean.getEnddate() == null
                    || bean.getEnddate().trim().isEmpty()) {

                throw new IllegalArgumentException(
                        "End date is required.");
            }


            /*
             * =====================================================
             * GET CONNECTION
             * =====================================================
             */

            con = db.getconnection();

            TransactionManager.begin(con);


            /*
             * =====================================================
             * CHECK DUPLICATE SCHEDULE TYPE
             *
             * DAO returns BOOLEAN
             * =====================================================
             */

            boolean typeExists =
                    nDao.checkScheduleType(con, bean);

            if (typeExists) {

                log.warn(
                        "Schedule type already exists: {}",
                        bean.getTypename());

                TransactionManager.rollback(con);

                return null;
            }


            /*
             * =====================================================
             * INSERT SCHEDULE TYPE
             *
             * DAO returns CalendarBean
             * containing generated schid
             * =====================================================
             */

            CalendarBean typeResult =
                    nDao.insertScheduleType(con, bean);

            if (typeResult == null
                    || typeResult.getSchid() == null
                    || typeResult.getSchid().trim().isEmpty()) {

                log.error(
                        "Failed to insert schedule type.");

                TransactionManager.rollback(con);

                return null;
            }


            /*
             * =====================================================
             * SET GENERATED SCHID
             * =====================================================
             */

            bean.setSchid(
                    typeResult.getSchid());


            log.info(
                    "Schedule type inserted successfully. schid={}",
                    bean.getSchid());


            /*
             * =====================================================
             * CHECK DUPLICATE EVENT
             *
             * DAO returns BOOLEAN
             * =====================================================
             */

            boolean eventExists =
                    nDao.checkScheduleEvent(con, bean);

            if (eventExists) {

                log.warn(
                        "Schedule event already exists. "
                        + "schid={}, title={}",
                        bean.getSchid(),
                        bean.getTitle());

                /*
                 * IMPORTANT:
                 *
                 * The schedule type was already inserted
                 * in this transaction.
                 *
                 * Rollback removes it too.
                 */

                TransactionManager.rollback(con);

                return null;
            }


            /*
             * =====================================================
             * INSERT EVENT
             * =====================================================
             */

            CalendarBean eventResult =
                    nDao.insertScheduleEvent(con, bean);

            if (eventResult == null) {

                log.error(
                        "Failed to insert schedule event.");

                TransactionManager.rollback(con);

                return null;
            }


            /*
             * =====================================================
             * SUCCESS
             * =====================================================
             */

            TransactionManager.commit(con);

            log.info(
                    "Schedule type and event inserted successfully. "
                    + "schid={}, eventId={}",
                    bean.getSchid(),
                    eventResult.getEventid());


            /*
             * Keep generated event ID in same bean
             */

            bean.setEventid(
                    eventResult.getEventid());


            return bean;


        } catch (IllegalArgumentException e) {

            log.warn(
                    "Invalid calendar data: {}",
                    e.getMessage(),
                    e);

            if (con != null) {
                TransactionManager.rollback(con);
            }

            throw e;


        } catch (Exception e) {

            log.error(
                    "Error while adding schedule type and event.",
                    e);

            if (con != null) {
                TransactionManager.rollback(con);
            }

            return null;


        } finally {

            if (con != null) {

                TransactionManager.end(con);

                db.closeConnection(con);
            }
        }
    }
    

    

    
    
    public List<CalendarBean> getScheduleEventsByDateRange(
            String startDate,
            String endDate) {

        Connection con = null;

        try {

            if (startDate == null ||
                startDate.trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Start date is missing."
                );
            }

            if (endDate == null ||
                endDate.trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "End date is missing."
                );
            }


            log.info(
                "CalendarService : getScheduleEventsByDateRange started. "
                + "startDate={}, endDate={}",
                startDate,
                endDate
            );


            con = db.getconnection();

            TransactionManager.begin(con);

            List<CalendarBean> list =
                    nDao.getScheduleEventsByDateRange(
                        con,
                        startDate,
                        endDate
                    );

            TransactionManager.commit(con);

            return list;

        } catch (Exception e) {

            log.error(
                "Exception in getScheduleEventsByDateRange()",
                e
            );

            TransactionManager.rollback(con);

            return null;

        } finally {

            TransactionManager.end(con);

            db.closeConnection(con);

            log.info(
                "CalendarService : getScheduleEventsByDateRange completed"
            );
        }
    }
    
}

