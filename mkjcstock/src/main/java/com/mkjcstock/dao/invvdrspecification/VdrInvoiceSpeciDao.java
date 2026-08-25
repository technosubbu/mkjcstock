package com.mkjcstock.dao.invvdrspecification;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.invoice.InvoiceBean;
import com.mkjcstock.bean.invoice.InvoiceSerialNoBean;
import com.mkjcstock.dao.connection.basedao.BaseDAO;

public class VdrInvoiceSpeciDao extends BaseDAO {

    private static final Logger log = LogManager.getLogger(VdrInvoiceSpeciDao.class);

    public List<InvoiceSerialNoBean> createVdrInvoicePreparationBatch(
            Connection con,
            List<InvoiceSerialNoBean> beanList) throws SQLException {

        List<InvoiceSerialNoBean> processedBeans = new ArrayList<>();

        PreparedStatement psGetInv = null;
        PreparedStatement psCheck = null;
        PreparedStatement psInsert = null;

        ResultSet rsInv = null;
        ResultSet rsCheck = null;

        int insertedCount = 0;
        int skippedCount = 0;
        int totalCount = beanList.size();

        try {

            log.info("Invoice Property Batch Insert Started");

            if (beanList == null || beanList.isEmpty()) {
                return processedBeans;
            }

            InvoiceSerialNoBean masterBean = beanList.get(0);

            String getInvSql =
                    "SELECT invid "
                  + "FROM invoicedetails "
                  + "WHERE acadid=? "
                  + "AND depid=? "
                  + "AND qureid=? "
                  + "AND genitemid=? "
                //  + "AND vdrid=? "
                  + "LIMIT 1";

            psGetInv = con.prepareStatement(getInvSql);

            psGetInv.setString(1, masterBean.getAcadid());
            psGetInv.setString(2, masterBean.getDepid());
            psGetInv.setString(3, masterBean.getQureid());
            psGetInv.setString(4, masterBean.getGenitemid());
           // psGetInv.setString(5, masterBean.getVdrid());

            rsInv = psGetInv.executeQuery();

            String invid = null;

            if (rsInv.next()) {
                invid = rsInv.getString("invid");
            }

            close(rsInv);

            if (invid == null || invid.trim().isEmpty()) {
                throw new SQLException(
                        "Invoice Details not found for "
                        + "Quotation : " + masterBean.getQureid());
                       // + ", Vendor : " + masterBean.getVdrid());
            }

            String checkSql =
                    "SELECT invitpropid "
                  + "FROM vdrinvitemproperties "
                  + "WHERE invid=? "
                  + "AND qupripid=? "
                  + "AND gitpid=? "
                  + "LIMIT 1";

            String insertSql = "INSERT INTO vdrinvitemproperties(invid,qureid,"
                  + "genitemid,qupripid,gitpid,propvalue,username,description,"
                  + "status,createdat) VALUES(?,?,?,?,?,?,?,?,?,NOW())";

            psCheck = con.prepareStatement(checkSql);
            psInsert = con.prepareStatement(insertSql);
            
         // --------------------------------------------------------------------
         // Process Every Property
         // --------------------------------------------------------------------

         for (InvoiceSerialNoBean bb : beanList) {

             // ---------------- Duplicate Check ----------------

             psCheck.clearParameters();

             psCheck.setString(1, invid);
             psCheck.setString(2, bb.getQupripid());
             psCheck.setString(3, bb.getGitpid());

             rsCheck = psCheck.executeQuery();

             if (rsCheck.next()) {

                 skippedCount++;

                 log.info(
                     "Duplicate Property Skipped : invid={}, qupripid={}, gitpid={}, value={}",
                     invid,
                     bb.getQupripid(),
                     bb.getGitpid(),
                     bb.getPropvalue());

                 close(rsCheck);
                 rsCheck = null;

                 continue;
             }

             close(rsCheck);
             rsCheck = null;

             // ---------------- Insert New Property ----------------

             psInsert.clearParameters();

             psInsert.setString(1, invid);
             psInsert.setString(2, bb.getQureid());
             psInsert.setString(3, bb.getGenitemid());
             psInsert.setString(4, bb.getQupripid());
             psInsert.setString(5, bb.getGitpid());
             psInsert.setString(6, bb.getPropvalue());
             psInsert.setString(7, bb.getUsername());
             psInsert.setString(8, bb.getDescription());
             psInsert.setString(9, bb.getStatus());

             int rows = psInsert.executeUpdate();

             if (rows > 0) {

                 insertedCount++;

                 bb.setInvid(invid);

                 processedBeans.add(bb);

                 log.info(
                     "Inserted Property : qupripid={}, gitpid={}, value={}",
                     bb.getQupripid(),
                     bb.getGitpid(),
                     bb.getPropvalue());
             }

         }
      // -----------------------------------------------------
      // Batch Summary
      // -----------------------------------------------------

      log.info("====================================================");
      log.info("Invoice Property Batch Completed");
      log.info("Total Records   : {}", totalCount);
      log.info("Inserted Records: {}", insertedCount);
      log.info("Skipped Records : {}", skippedCount);
      log.info("====================================================");

      /*
       * Store the summary in the first bean so that the
       * Service/Servlet can display it without creating
       * another Bean class.
       */
      if (!beanList.isEmpty()) {

          InvoiceSerialNoBean resultBean = beanList.get(0);

          resultBean.setDescription(
                  "TOTAL=" + totalCount
                + ",INSERTED=" + insertedCount
                + ",SKIPPED=" + skippedCount);

          processedBeans.add(0, resultBean);
      }
     
        }
      
      catch (SQLException e) {
    	    log.error("Exception while saving Invoice Properties", e.getMessage());
    	    throw e;
    	}
        
      finally {

    	    close(rsInv);
    	    close(rsCheck);

    	    close(psGetInv);
    	    close(psCheck);
    	    close(psInsert);

    	    log.info("Invoice Property Batch DAO Completed");
    	}
        return processedBeans;
    }

    public List<InvoiceSerialNoBean> createVdrInvItemSerialnoBatch(
            Connection con,
            List<InvoiceSerialNoBean> beanList) throws SQLException {

        List<InvoiceSerialNoBean> processedBeans = new ArrayList<>();

        PreparedStatement psGetInv = null;
        PreparedStatement psCheck = null;
        PreparedStatement psInsert = null;

        ResultSet rsInv = null;
        ResultSet rsCheck = null;

        int insertedCount = 0;
        int skippedCount = 0;
        int totalCount = beanList.size();

        try {
            log.info("Enterprise Serial No Batch Process Initiated.");

            if (beanList == null || beanList.isEmpty()) {
                return processedBeans;
            }

            InvoiceSerialNoBean masterBean = beanList.get(0);

            // --- 1. GET PARENT INVOICE ID ---
            String getInvSql =
                    "SELECT invid FROM invoicedetails "
                  + "WHERE acadid=? AND depid=? AND qureid=? AND genitemid=? LIMIT 1";

            psGetInv = con.prepareStatement(getInvSql);
            psGetInv.setString(1, masterBean.getAcadid());
            psGetInv.setString(2, masterBean.getDepid());
            psGetInv.setString(3, masterBean.getQureid());
            psGetInv.setString(4, masterBean.getGenitemid());

            rsInv = psGetInv.executeQuery();
            String invid = null;
            if (rsInv.next()) {
                invid = rsInv.getString("invid");
            }
            close(rsInv);

            if (invid == null || invid.trim().isEmpty()) {
                throw new SQLException("Invoice Details not found for Quotation: " + masterBean.getQureid());
            }

            // --- 2. PREPARE STATEMENTS FOR BATCHING ---
            String checkSql = "SELECT invsnid FROM invitemserialnos WHERE invid=? AND serialno=? LIMIT 1";
            String insertSql = "INSERT INTO invitemserialnos(invid, qureid, genitemid, serialno, username, description, status, createdat) VALUES(?,?,?,?,?,?,?,NOW())";

            psCheck = con.prepareStatement(checkSql);
            psInsert = con.prepareStatement(insertSql);
            
            // --- 3. FILTER DUPLICATES & BUILD MEMORY BATCH ---
         // --- Inside VdrInvoiceSpeciDao.java ---

         for (InvoiceSerialNoBean bb : beanList) {

             // ---------------- Duplicate Check ----------------
             psCheck.clearParameters();
             psCheck.setString(1, invid);
             psCheck.setString(2, bb.getSerialno());
             rsCheck = psCheck.executeQuery();

             if (rsCheck.next()) {
                 skippedCount++;
                 close(rsCheck);
                 rsCheck = null;
                 continue;
             }
             close(rsCheck);
             rsCheck = null;

             // ---------------- Add to Batch Pipeline ----------------
             psInsert.clearParameters();
             psInsert.setString(1, invid);
             psInsert.setString(2, bb.getQureid());
             psInsert.setString(3, bb.getGenitemid());
             psInsert.setString(4, bb.getSerialno());
             psInsert.setString(5, bb.getUsername()); 
             psInsert.setString(6, bb.getDescription());
             psInsert.setString(7, bb.getStatus());

             psInsert.addBatch(); // Groups inserts into memory queue buffer
             insertedCount++;

             bb.setInvid(invid);
             processedBeans.add(bb);
         }

         // CHIEF DAO OPERATION FIX: Execute all batched inserts over the network at once
         if (insertedCount > 0) {
             int[] batchResults = psInsert.executeBatch();
             log.info("JDBC Batch finalized. Staged rows in database memory: {}", batchResults.length);
         }
            // --- 5. LOG SUMMARY METRICS ---
            log.info("====================================================");
            log.info("Multi-User Shared Environment Batch Finalized");
            log.info("Total Network Records Requested : {}", totalCount);
            log.info("Total Batched Rows Inserted     : {}", insertedCount);
            log.info("Total Confirmed Duplicates Skipped: {}", skippedCount);
            log.info("====================================================");

            if (!beanList.isEmpty()) {
                InvoiceSerialNoBean resultBean = beanList.get(0);
                resultBean.setDescription(
                        "TOTAL=" + totalCount
                      + ",INSERTED=" + insertedCount
                      + ",SKIPPED=" + skippedCount);
                processedBeans.add(0, resultBean);
            }
        } catch (SQLException e) {
            log.error("Enterprise Batch Transaction execution rolled back or failed: {}", e.getMessage(), e);
            throw e;
        } finally {
            close(rsInv);
            close(rsCheck);
            close(psGetInv);
            close(psCheck);
            close(psInsert);
            log.info("Invoice Serial Number Resource Cleanup Finalized.");
        }
        
        return processedBeans;
    }
    
    public List<InvoiceSerialNoBean> createVdrInvGenItemPropSerialnoBatch(
            Connection con,
            List<InvoiceSerialNoBean> beanList) throws SQLException {

        List<InvoiceSerialNoBean> processedBeans = new ArrayList<>();

        PreparedStatement psGetInv = null;
        PreparedStatement psCheck = null;
        PreparedStatement psInsert = null;

        ResultSet rsInv = null;
        ResultSet rsCheck = null;

        int insertedCount = 0;
        int skippedCount = 0;
        int totalCount = beanList.size();

        try {
            log.info("Enterprise Serial No Batch Process Initiated.");

            if (beanList == null || beanList.isEmpty()) {
                return processedBeans;
            }

            InvoiceSerialNoBean masterBean = beanList.get(0);

            // --- 1. GET PARENT INVOICE ID ---
            String getInvSql =
                    "SELECT invid FROM invoicedetails "
                  + "WHERE acadid=? AND depid=? AND qureid=? AND genitemid=? LIMIT 1";

            psGetInv = con.prepareStatement(getInvSql);
            psGetInv.setString(1, masterBean.getAcadid());
            psGetInv.setString(2, masterBean.getDepid());
            psGetInv.setString(3, masterBean.getQureid());
            psGetInv.setString(4, masterBean.getGenitemid());

            rsInv = psGetInv.executeQuery();
            String invid = null;
            if (rsInv.next()) {
                invid = rsInv.getString("invid");
            }
            close(rsInv);

            if (invid == null || invid.trim().isEmpty()) {
                throw new SQLException("Invoice Details not found for Quotation: " + masterBean.getQureid());
            }

            // --- 2. PREPARE STATEMENTS FOR BATCHING ---
            String checkSql = "SELECT invpropsnid FROM invitemspecserialnos WHERE invid=? AND serialno=? LIMIT 1";
            String insertSql = "INSERT INTO invitemspecserialnos(invid, qureid, gitpid, qupripid, serialno, username, description, "
            		+ "status, createdat,invitpropid) VALUES(?,?,?,?,?,?,?,?,NOW(),?)";

            psCheck = con.prepareStatement(checkSql);
            psInsert = con.prepareStatement(insertSql);
            
            // --- 3. FILTER DUPLICATES & BUILD MEMORY BATCH ---
         // --- Inside VdrInvoiceSpeciDao.java ---

         for (InvoiceSerialNoBean bb : beanList) {

             // ---------------- Duplicate Check ----------------
             psCheck.clearParameters();
             psCheck.setString(1, invid);
             psCheck.setString(2, bb.getSerialno());
             rsCheck = psCheck.executeQuery();

             if (rsCheck.next()) {
                 skippedCount++;
                 close(rsCheck);
                 rsCheck = null;
                 continue;
             }
             close(rsCheck);
             rsCheck = null;

             // ---------------- Add to Batch Pipeline ----------------
             psInsert.clearParameters();
             psInsert.setString(1, invid);
             psInsert.setString(2, bb.getQureid());
             psInsert.setString(3, bb.getGitpid());
             psInsert.setString(4, bb.getQupripid());
             psInsert.setString(5, bb.getSerialno());
             psInsert.setString(6, bb.getUsername()); 
             psInsert.setString(7, bb.getDescription());
             psInsert.setString(8, bb.getStatus());
             psInsert.setString(9, bb.getInvitpropid());

             psInsert.addBatch(); // Groups inserts into memory queue buffer
             insertedCount++;

             bb.setInvid(invid);
             processedBeans.add(bb);
         }

         // CHIEF DAO OPERATION FIX: Execute all batched inserts over the network at once
         if (insertedCount > 0) {
             int[] batchResults = psInsert.executeBatch();
             log.info("JDBC Batch finalized. Staged rows in database memory: {}", batchResults.length);
         }
            // --- 5. LOG SUMMARY METRICS ---
            log.info("====================================================");
            log.info("Multi-User Shared Environment Batch Finalized");
            log.info("Total Network Records Requested : {}", totalCount);
            log.info("Total Batched Rows Inserted     : {}", insertedCount);
            log.info("Total Confirmed Duplicates Skipped: {}", skippedCount);
            log.info("====================================================");

            if (!beanList.isEmpty()) {
                InvoiceSerialNoBean resultBean = beanList.get(0);
                resultBean.setDescription(
                        "TOTAL=" + totalCount
                      + ",INSERTED=" + insertedCount
                      + ",SKIPPED=" + skippedCount);
                processedBeans.add(0, resultBean);
            }
        } catch (SQLException e) {
            log.error("Enterprise Batch Transaction execution rolled back or failed: {}", e.getMessage(), e);
            throw e;
        } finally {
            close(rsInv);
            close(rsCheck);
            close(psGetInv);
            close(psCheck);
            close(psInsert);
            log.info("Invoice Serial Number Resource Cleanup Finalized.");
        }
        
        return processedBeans;
    }
    
    public InvoiceSerialNoBean getInvoiceInformationDetails(Connection con, InvoiceSerialNoBean bb) {
    	InvoiceSerialNoBean bean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "SELECT invid from vdrinvinfos WHERE qureid=?";
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, bb.getQureid());
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = new InvoiceSerialNoBean();
				bean.setInvid(rs.getString("invid"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			close(rs);
			close(ps);
		}
		return bean;
	}
    
    public InvoiceSerialNoBean addInvoiceInformationDetails(Connection con, InvoiceSerialNoBean bb) throws SQLException {
    	InvoiceSerialNoBean createdBean = null;
		PreparedStatement ps = null;
		PreparedStatement psGetInv=null;
		ResultSet rs = null;
		ResultSet rsInv=null;
		
		// --- 1. GET PARENT INVOICE ID ---
        String getInvSql =
                "SELECT invid FROM invoicedetails "
              + "WHERE qureid=? LIMIT 1";

        psGetInv = con.prepareStatement(getInvSql);
        psGetInv.setString(1, bb.getQureid());
        
        rsInv = psGetInv.executeQuery();
        String invid = null;
        if (rsInv.next()) {
            invid = rsInv.getString("invid");
        }
        close(rsInv);

        if (invid == null || invid.trim().isEmpty()) {
            throw new SQLException("Invoice Details not found for this "
            		+ "Vendor Invoice Try add Pricing Details - (Step - 1): " + bb.getQureid());
        }
		
		String sql = "insert into vdrinvinfos(invid,qureid,invno,invdate,invqty,"
				+ "grandtotamt,username,description,status,createdat)"
				+ " values(?,?,?,?,?,?,?,?,?,now())";
		try {
			log.info("VdrInvoiceSpeciDao : Vendor invoice Information insertion started");
			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, invid);
			ps.setString(2, bb.getQureid());
			ps.setString(3, bb.getInvoiceno());
			ps.setString(4, bb.getInvdate());
			ps.setString(5, bb.getInvqty());
			ps.setString(6, bb.getInvgrdtotal());
			ps.setString(7, bb.getUsername());
			ps.setString(8, bb.getDescription());
			ps.setString(9, bb.getStatus());
			int rows = ps.executeUpdate();
			if (rows > 0) {
				createdBean = bb;
				rs = ps.getGeneratedKeys();
				if (rs.next()) {
					createdBean.setVdrinvid(rs.getString(1));
					log.info("Generated vdrinvid : {}", createdBean.getVdrinvid());
					}
			}
		} catch (SQLException e) {
			log.error("Exception in Vendor Invoice Information. create()", e);
			throw e;
		} finally {
			close(rs);
			close(ps);
			log.info("VdrInvoiceSpeciDao : Vendor Invoice Information Insertion completed");
		}
		return createdBean;
	}
}