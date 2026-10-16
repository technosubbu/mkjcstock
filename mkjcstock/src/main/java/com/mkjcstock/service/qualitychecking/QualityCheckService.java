package com.mkjcstock.service.qualitychecking;

import java.sql.Connection;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.accounts.settings.IncomExpendSettingsBean;
import com.mkjcstock.bean.invoice.InvoiceBean;
import com.mkjcstock.bean.qualtychck.QualityCheckingBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;
import com.mkjcstock.dao.qualitychecking.QualityCheckDao;

public class QualityCheckService {
	private static final Logger log = LogManager.getLogger(QualityCheckService.class);
	private final QualityCheckDao dao = new QualityCheckDao();
	private final DBConnection db = new DBConnection();

	public QualityCheckingBean addQualityCheckDetails(QualityCheckingBean bean) throws Exception {
		if (bean == null) {
			throw new IllegalArgumentException("Quality check details are required.");
		}
		Connection con = null;
		try {
			log.info("Quality check creation started");
			con = db.getconnection();
			TransactionManager.begin(con);

			QualityCheckingBean existing = dao.getQualityCheckInvoiceDetails(con, bean);
			if (existing != null) {
				throw new IllegalArgumentException(
						"Already applied for defect product. Quality check ID: " + existing.getQcid());
			}

			QualityCheckingBean result = dao.addQualityCheckDetails(con, bean);
			if (result == null) {
				throw new IllegalStateException("Failed to create the quality check record.");
			}
			TransactionManager.commit(con);
			log.info("Quality check created successfully. qcid: {}", result.getQcid());
			return result;
		} catch (Exception e) {
			rollback(con);
			log.error("Error creating quality check", e);
			throw e;
		} finally {
			endAndClose(con);
		}
	}

	public List<QualityCheckingBean> getInvfaidDetails(QualityCheckingBean bean) throws Exception {
		Connection con = null;
		try {
			con = db.getconnection();
			TransactionManager.begin(con);
			List<QualityCheckingBean> results = dao.getInvfaidDetails(con, bean);
			TransactionManager.commit(con);
			return results;
		} catch (Exception e) {
			rollback(con);
			log.error("Error retrieving invoice details for quality check", e);
			throw e;
		} finally {
			endAndClose(con);
		}
	}

	public QualityCheckingBean addQualityCheckDetailsSerialNo(QualityCheckingBean bean) throws Exception {
		if (bean == null) {
			throw new IllegalArgumentException("Quality check details are required.");
		}
		Connection con = null;
		try {
			log.info("Quality check creation started");
			con = db.getconnection();
			TransactionManager.begin(con);
			QualityCheckingBean existing = dao.getQualityCheckInvoiceDetailsSiNo(con, bean);
			if (existing != null) {
				throw new IllegalArgumentException(
						"Already applied for defect product. Quality check ID: " + existing.getQcseid());
			}
			QualityCheckingBean result = dao.addQualityCheckDetailsSiNo(con, bean);
			if (result == null) {
				throw new IllegalStateException("Failed to create the quality check record.");
			}
			TransactionManager.commit(con);
			log.info("Quality check created successfully. qcid: {}", result.getQcseid());
			return result;
		} catch (Exception e) {
			rollback(con);
			log.error("Error creating quality check", e);
			throw e;
		} finally {
			endAndClose(con);
		}
	}
	
	public QualityCheckingBean addQualityCheckSpecDetailsSiNo(QualityCheckingBean bean) throws Exception {
		if (bean == null) {
			throw new IllegalArgumentException("Quality check details are required.");
		}
		Connection con = null;
		try {
			log.info("Quality check creation started");
			con = db.getconnection();
			TransactionManager.begin(con);
			QualityCheckingBean existing = dao.getQualitySpecInvoiceDetailsSiNo(con, bean);
			if (existing != null) {
				throw new IllegalArgumentException(
						"Already applied for defect product. Quality check ID: " + existing.getQcseid());
			}
			QualityCheckingBean result = dao.addQualityCheckSpecDetailsSiNo(con, bean);
			if (result == null) {
				throw new IllegalStateException("Failed to create the quality check record.");
			}
			TransactionManager.commit(con);
			log.info("Quality check created successfully. qcid: {}", result.getQcseid());
			return result;
		} catch (Exception e) {
			rollback(con);
			log.error("Error creating quality check", e);
			throw e;
		} finally {
			endAndClose(con);
		}
	}
	
	
	public List<QualityCheckingBean> getGenItemQualityCheckDetails(QualityCheckingBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Quality Check Service : Got Item Quality checking Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Item Quality checking details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<QualityCheckingBean> list =
	        		dao.getGenItemQualityCheckDetails(con,bb);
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
	
	public String updateQualtyCheckDeftProDetl(QualityCheckingBean bean) {
	    Connection con = null;
	    String propId = (bean != null)
	            ? bean.getQcid()
	            : null;
	    log.debug("Service starting item code validation/update. Target ID: {}",
	            propId
	    );
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        String status = dao.updateQualtyCheckDeftProDetl(con, bean);
	        
	        if ("SUCCESS".equals(status)) {
	            TransactionManager.commit(con);
	            log.info(
	                    "Generic item Quality check is updated successfully.",
	                    propId
	            );
	        } else {
	            TransactionManager.rollback(con);
	            log.warn(
	                    "Generic Item Quality Check is rejected. Transaction rolled back. ",
	                    propId, status
	            );
	        }
	        return status;
	    } catch (Exception e) {
	        try {
	            TransactionManager.rollback(con);
	        } catch (Exception rollbackEx) {
	            log.error("Rollback failed for qcid: {}", propId, rollbackEx);
	        }
	        log.error(
	                "Critical error during Generic Item Quality Check. qcid: {}",
	                propId, e
	        );
	        return "SYSTEM_ERROR";
	    } finally {
	        try {
	            TransactionManager.end(con);
	        } catch (Exception ex) {
	            log.error(
	                    "Failed to finalize transaction. qcid: {}",
	                    propId, ex
	            );
	        }
	        try {
	            db.closeConnection(con);
	        } catch (Exception ex) {
	            log.error(
	                    "Failed to close database connection. qcid: {}",
	                    propId, ex
	            );
	        }
	    }
	}
	
	public List<QualityCheckingBean> getQuaityControlItemwiseSerialNoDetl(QualityCheckingBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Quality Check Service Got Item Quality checking Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Item Quality checking details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<QualityCheckingBean> list =
	        		dao.getQuaityControlItemwiseSerialNoDetl(con,bb);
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
	
	public String deleteGenItemSerialNoQC(QualityCheckingBean bean) {
	    Connection con = null;
	    String qcseid = (bean != null)
	                    ? bean.getQcseid()
	                    : null;
	    log.debug("Service starting Generic Item Quality check delete. qcseid: {}",qcseid);
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        String status =dao.deleteGenItemSerialNoQC(con, bean);
	        if ("SUCCESS".equals(status)) {
	            TransactionManager.commit(con);
	            log.info("Generic Item Quality check delete committed successfully. qcseid: {}",qcseid);
	        } else {
	            TransactionManager.rollback(con);
	            log.warn("Generic Item Quality Check deletion rejected. Transaction rolled back. Qcseid: {}",qcseid);
	        }
	        return status;
	    } catch (Exception e) {
	        try {
	            TransactionManager.rollback(con);
	        } catch (Exception rollbackEx) {
	            log.error("Rollback failed. Qcseid: {}",qcseid,rollbackEx);
	        }
	        log.error("Critical error while deleting Generic Item Quality Check. Qcseid: {}",qcseid,e);
	        return "SYSTEM_ERROR";
	    } finally {
	        try {
	            TransactionManager.end(con);
	        } catch (Exception ex) {
	            log.error(
	                    "Failed to finalize transaction. Qcseid: {}",
	                    qcseid,
	                    ex
	            );
	        }
	        try {
	            db.closeConnection(con);
	        } catch (Exception ex) {
	            log.error("Failed to close database connection. Qcseid: {}",qcseid,ex);
	        }
	    }
	}
		
	public String deleteGenItemSpecSerialNoQC(QualityCheckingBean bean) {
	    Connection con = null;
	    String qcspseid = (bean != null)
	                    ? bean.getQcspseid()
	                    : null;
	    log.debug("Service starting Generic Item Quality check (Specification) delete. qcspseid: {}",qcspseid);
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        String status =dao.deleteGenItemSpecSerialNoQC(con, bean);
	        if ("SUCCESS".equals(status)) {
	            TransactionManager.commit(con);
	            log.info("Generic Item Quality check (Specification) delete committed successfully. qcspseid: {}",qcspseid);
	        } else {
	            TransactionManager.rollback(con);
	            log.warn("Generic Item Quality check (Specification) deletion rejected. Transaction rolled back. qcspseid: {}",qcspseid);
	        }
	        return status;
	    } catch (Exception e) {
	        try {
	            TransactionManager.rollback(con);
	        } catch (Exception rollbackEx) {
	            log.error("Rollback failed. qcspseid: {}",qcspseid,rollbackEx);
	        }
	        log.error("Critical error while deleting Generic Item Quality Check (Specification). qcspseid: {}",qcspseid,e);
	        return "SYSTEM_ERROR";
	    } finally {
	        try {
	            TransactionManager.end(con);
	        } catch (Exception ex) {
	            log.error(
	                    "Failed to finalize transaction. (Specification) qcspseid: {}",
	                    qcspseid,
	                    ex
	            );
	        }
	        try {
	            db.closeConnection(con);
	        } catch (Exception ex) {
	            log.error("Failed to close database connection. qcspseid: {}",qcspseid,ex);
	        }
	    }
	}
	
	public List<QualityCheckingBean> getQuaityControlItemwiseSpecSerialNoDetl(QualityCheckingBean bb) {
	    Connection con = null;
	   try {
	 	   log.info("Quality Check Service Got Item Quality checking Details");
	 	   if(bb==null) {
	 		   throw new IllegalArgumentException("Got Item Quality checking details are empty");
	 	    }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<QualityCheckingBean> list =
	        		dao.getQualtyCntlItmSpecSlNoDetl(con,bb); //pending on dao side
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
	
	public List<QualityCheckingBean> getQualityCheckingReportDetails(QualityCheckingBean bb) {
	    Connection con = null;
	   try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<QualityCheckingBean> list =
	        		dao.getQualityCheckingReportDetails(con,bb);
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
	
	public List<QualityCheckingBean> getQualityCheckingSerialNoDetails(QualityCheckingBean bb) {
	    Connection con = null;
	   try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<QualityCheckingBean> list =
	        		dao.getQualityCheckingSerialNoDetails(con,bb);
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
	
	public List<QualityCheckingBean> getQualityCheckingSpecificationDetails(QualityCheckingBean bb) {
	    Connection con = null;
	   try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        List<QualityCheckingBean> list =
	        		dao.getQualityCheckingSpecificationDetails(con,bb);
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
	
	public String deleteGenItemQC(QualityCheckingBean bean) {
	    Connection con = null;
	    String qcid = (bean != null) ? bean.getQcid() : null;
	    log.debug("Service starting Generic Item Quality check delete. qcid",qcid);
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        String status =dao.deleteGenItemQC(con, bean);
	        if ("SUCCESS".equals(status)) {
	            TransactionManager.commit(con);
	            log.info("Generic Item Quality check delete committed successfully. qcid",qcid);
	        } else {
	            TransactionManager.rollback(con);
	            log.warn("Generic Item Quality Check deletion rejected. Transaction rolled back. qcid",qcid);
	        }
	        return status;
	    } catch (Exception e) {
	        try {
	            TransactionManager.rollback(con);
	        } catch (Exception rollbackEx) {
	            log.error("Rollback failed.",qcid,rollbackEx);
	        }
	        log.error("Critical error while deleting Generic Item Quality Check. qcid",qcid,e);
	        return "SYSTEM_ERROR";
	    } finally {
	        try {
	            TransactionManager.end(con);
	        } catch (Exception ex) {
	            log.error(
	                    "Failed to finalize transaction. Qcid: {}",
	                    qcid,
	                    ex
	            );
	        }
	        try {
	            db.closeConnection(con);
	        } catch (Exception ex) {
	            log.error("Failed to close database connection. Qcid: {}",qcid,ex);
	        }
	    }
	}
	
	public QualityCheckingBean uploaddefectGenitem(
			QualityCheckingBean bb) throws Exception {
	    Connection con = null;
	    try {
	        log.info(
	            "QualityCheckService : createGenItmMdlImg started"
	        );
	        if (bb == null) {
	            throw new IllegalArgumentException(
	                "Value is Empty Refresh and try again."
	            );
	        }
	        if (bb.getQcid() == null ||
	            bb.getQcid().trim().isEmpty()) {
	            throw new IllegalArgumentException(
	                "Value is Empty and Refresh and try again"
	            );
	        }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        // --------------------------------------------------
	        // 1. Check duplicate record
	        // --------------------------------------------------
	        boolean exists =
	        		dao.isGenItemDefectFileExists(con, bb);
	        if (exists) {
	            throw new IllegalArgumentException(
	                "File Already Attached."
	            );
	        }
	        QualityCheckingBean result =
	                dao.createGenItmDefectFileAttachment(con, bb);
	        if (result == null) {
	            throw new RuntimeException(
	                "Failed to save Generic Item Model Image."
	            );
	        }
	        TransactionManager.commit(con);
	        log.info(
	            "Defected File attachment added successfully : {}",
	            result.getQcid()
	        );
	        return result;
	    } catch (Exception e) {
	        log.error("Exception in createGenItmDefectFileAttachment()",e);
	        if (con != null) {
	            try {
	                TransactionManager.rollback(con);
	            } catch (Exception rollbackException) {
	                log.error("Error while rolling back transaction",rollbackException);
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
	        log.info("QualityCheckService : createGenItmMdlImg completed");
	    }
	}
	
	public boolean deleteDefectRecordFilename(String qcid)
	        throws Exception {
	    Connection con = null;
	    try {
	        log.info(
	            "QualityCheckService : deleteDefectRecordFilename started. " +
	            "qcid={}",
	            qcid
	        );
	        if (qcid == null ||
	        		qcid.trim().isEmpty()) {
	            throw new IllegalArgumentException(
	                "Error or file Attachment Details is missing for delete the record in the Database"
	            );
	        }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        boolean deleted =
	                dao.deleteDefectRecordFilename(
	                    con,
	                    qcid
	                );
	        if (!deleted) {
	            throw new RuntimeException(
	                "Failed to delete Defected Item file attachment details."
	            );
	        }
	        TransactionManager.commit(con);
	        log.info(
	            "Defected Item File attachment deleted successfully. " +
	            "qcid={}",
	            qcid
	        );
	        return true;
	    } catch (Exception e) {
	        log.error(
	            "Exception in deleteDefectRecordFilename(). " +
	            "qcid=" + qcid,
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
	            "Quality Check Service : delete the record has been completed successfully"
	        );
	    }
	}
	
	public QualityCheckingBean uploaddefectGenitemSpec(
			QualityCheckingBean bb) throws Exception {
	    Connection con = null;
	    try {
	        log.info(
	            "QualityCheckService : createGenItmMdlImg started"
	        );
	        if (bb == null) {
	            throw new IllegalArgumentException(
	                "Value is Empty Refresh and try again."
	            );
	        }
	        if (bb.getQcspseid() == null ||
	            bb.getQcspseid().trim().isEmpty()) {
	            throw new IllegalArgumentException(
	                "Value is Empty and Refresh and try again"
	            );
	        }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        // --------------------------------------------------
	        // 1. Check duplicate record
	        // --------------------------------------------------
	        boolean exists =
	        		dao.isGenItemSpecDefectFileExists(con, bb);
	        if (exists) {
	            throw new IllegalArgumentException(
	                "File Already Attached."
	            );
	        }
	        QualityCheckingBean result =
	                dao.createGenItmSpecDefectFileAttachment(con, bb);
	        if (result == null) {
	            throw new RuntimeException(
	                "Failed to save Generic Item Model Image."
	            );
	        }
	        TransactionManager.commit(con);
	        log.info(
	            "Defected File attachment added successfully : {}",
	            result.getQcspseid()
	        );
	        return result;
	    } catch (Exception e) {
	        log.error("Exception in createGenItmDefectFileAttachment()",e);
	        if (con != null) {
	            try {
	                TransactionManager.rollback(con);
	            } catch (Exception rollbackException) {
	                log.error("Error while rolling back transaction",rollbackException);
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
	        log.info("QualityCheckService : createGenItmMdlImg completed");
	    }
	}
	
	public QualityCheckingBean uploadDefectGenitemSpecSrlNo(
			QualityCheckingBean bb) throws Exception {
	    Connection con = null;
	    try {
	        log.info(
	            "QualityCheckService : upload defect generic item serial no uploading has been started"
	        );
	        if (bb == null) {
	            throw new IllegalArgumentException(
	                "Value is Empty Refresh and try again."
	            );
	        }
	        if (bb.getQcseid() == null ||
	            bb.getQcseid().trim().isEmpty()) {
	            throw new IllegalArgumentException("Value is Empty and Refresh and try again");
	        }
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        // --------------------------------------------------
	        // 1. Check duplicate record
	        // --------------------------------------------------
	        boolean exists =
	        		dao.isGenItemSrlNoDefectFileExists(con, bb);
	        if (exists) {
	            throw new IllegalArgumentException(
	                "File Already Attached."
	            );
	        }
	        QualityCheckingBean result =
	                dao.createGenItmSrlNoDefectFileAttachment(con, bb);
	        if (result == null) {
	            throw new RuntimeException("Failed to save Generic Item Serial Number file attachment.");
	        }
	        TransactionManager.commit(con);
	        log.info("Defected File attachment Serial Number added successfully : {}",
	            result.getQcseid()
	        );
	        return result;
	    } catch (Exception e) {
	        log.error("Exception in createGenItmSrlNoDefectFileAttachment()",e);
	        if (con != null) {
	            try {
	                TransactionManager.rollback(con);
	            	} catch (Exception rollbackException) {
	                log.error("Error while rolling back transaction",rollbackException);
	            }
	        }
	        throw e;
	    } finally {
	        if (con != null) {
	            try {
	                TransactionManager.end(con);
	            } catch (Exception e) {
	                log.error("Error while ending transaction",e);
	            }
	            db.closeConnection(con);
	        }
	        log.info("QualityCheckService : createGenItmSrlNoDefectFileAttachment completed");
	    }
	}
	
	public String getGenItemDefectFilename(String qcid) throws Exception {
	    Connection con = null;

	    try {
	        con = db.getconnection();
	        return dao.getGenItemDefectFilename(con, qcid);
	    } finally {
	        if (con != null) {
	            db.closeConnection(con);
	        }
	    }
	}

	public QualityCheckingBean uploaddefectGenitemDetails(
	        QualityCheckingBean bean) throws Exception {
	    if (bean == null
	            || bean.getQcid() == null
	            || bean.getQcid().trim().isEmpty()
	            || bean.getFilename() == null
	            || bean.getFilename().trim().isEmpty()) {
	        throw new IllegalArgumentException("Required upload information is missing.");
	    }
	    Connection con = null;
	    boolean transactionStarted = false;
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        transactionStarted = true;
	        boolean updated = dao.updateGenItemDefectFile(con, bean);
	        if (!updated) {
	            throw new Exception("Quality-check record was not updated.");
	        }
	        TransactionManager.commit(con);
	        return bean;
	    } catch (Exception e) {
	        if (transactionStarted && con != null) {
	            try {
	                TransactionManager.rollback(con);
	            } catch (Exception rollbackException) {
	                log.error("Error while rolling back transaction", rollbackException);
	            }
	        }
	        throw e;

	    } finally {
	        if (con != null) {
	            if (transactionStarted) {
	                try {
	                    TransactionManager.end(con);
	                } catch (Exception e) {
	                    log.error("Error while ending transaction", e);
	                }
	            }
	            db.closeConnection(con);
	        }
	    }
	}
	
	//serial no file update
	public String getGenItemDefectSerialNoFilename(String qcseid) throws Exception {
	    Connection con = null;

	    try {
	        con = db.getconnection();
	        return dao.getGenItemDefectSrlNoFilename(con, qcseid);
	    } finally {
	        if (con != null) {
	            db.closeConnection(con);
	        }
	    }
	}

	public QualityCheckingBean uploaddefectGenitemSrlNoDetails(
	        QualityCheckingBean bean) throws Exception {
	    if (bean == null
	            || bean.getQcseid() == null
	            || bean.getQcseid().trim().isEmpty()
	            || bean.getFilename() == null
	            || bean.getFilename().trim().isEmpty()) {
	        throw new IllegalArgumentException("Required upload information is missing.");
	    }
	    Connection con = null;
	    boolean transactionStarted = false;
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        transactionStarted = true;
	        boolean updated = dao.updateGenItemDefectSrlNoFile(con, bean);
	        if (!updated) {
	            throw new Exception("Quality-check record was not updated.");
	        }
	        TransactionManager.commit(con);
	        return bean;
	    } catch (Exception e) {
	        if (transactionStarted && con != null) {
	            try {
	                TransactionManager.rollback(con);
	            } catch (Exception rollbackException) {
	                log.error("Error while rolling back transaction", rollbackException);
	            }
	        }
	        throw e;
	    } finally {
	        if (con != null) {
	            if (transactionStarted) {
	                try {
	                    TransactionManager.end(con);
	                } catch (Exception e) {
	                    log.error("Error while ending transaction", e);
	                }
	            }
	            db.closeConnection(con);
	        }
	    }
	}
	
	//generic item Specification serial no Update the attachment
	
	public String getGenItemDefectSpecSerialNoFilename(String qcspseid) throws Exception {
	    Connection con = null;
	    try {
	        con = db.getconnection();
	        return dao.getGenItemDefectSpecSrlNoFilename(con, qcspseid);
	    } finally {
	        if (con != null) {
	            db.closeConnection(con);
	        }
	    }
	}

	public QualityCheckingBean uploaddefectGenitemSpecSrlNoDetails(
	        QualityCheckingBean bean) throws Exception {
	    if (bean == null
	            || bean.getQcspseid() == null
	            || bean.getQcspseid().trim().isEmpty()
	            || bean.getFilename() == null
	            || bean.getFilename().trim().isEmpty()) {
	        throw new IllegalArgumentException("Required upload information is missing.");
	    }
	    Connection con = null;
	    boolean transactionStarted = false;
	    try {
	        con = db.getconnection();
	        TransactionManager.begin(con);
	        transactionStarted = true;
	        boolean updated = dao.updateGenItemDefectSpecSrlNoFile(con, bean);
	        if (!updated) {
	            throw new Exception("Quality-check record was not updated.");
	        }
	        TransactionManager.commit(con);
	        return bean;
	    } catch (Exception e) {
	        if (transactionStarted && con != null) {
	            try {
	                TransactionManager.rollback(con);
	            } catch (Exception rollbackException) {
	                log.error("Error while rolling back transaction", rollbackException);
	            }
	        }
	        throw e;
	    } finally {
	        if (con != null) {
	            if (transactionStarted) {
	                try {
	                    TransactionManager.end(con);
	                } catch (Exception e) {
	                    log.error("Error while ending transaction", e);
	                }
	            }
	            db.closeConnection(con);
	        }
	    }
	}
		
	private void rollback(Connection con){
		if (con != null) {
			try {
				TransactionManager.rollback(con);
			} catch (Exception rollbackError) {
				log.error("Error rolling back quality check transaction", rollbackError);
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