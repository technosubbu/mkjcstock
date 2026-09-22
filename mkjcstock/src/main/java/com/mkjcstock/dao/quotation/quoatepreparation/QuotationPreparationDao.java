package com.mkjcstock.dao.quotation.quoatepreparation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.exception.DatabaseConnectionException;
import com.mkjcstock.utility.amount.scitonormal.NumberUtil;
import com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean;

public class QuotationPreparationDao {
	
	final static Logger log = LogManager.getLogger(QuotationPreparationDao.class);

	public List<QuotationPreparationBean> createPreparationBatch(List<QuotationPreparationBean> beanList) throws SQLException {
        Connection c = null;
        PreparedStatement ps = null;
        PreparedStatement ps1 = null;
        ResultSet generatedKeys = null;
        
        List<QuotationPreparationBean> processedBeans = new ArrayList<>();
        
        try {
            c = new DBConnection().getconnection();
            c.setAutoCommit(false); // --- START DATABASE TRANSACTION ---

            // --- 1. INSERT THE MASTER RECORD EXACTLY ONCE ---
            QuotationPreparationBean masterBean = beanList.get(0);

            String sql = "insert into quotepreparation(qureid,acadid,asusdeid,iadpid,depid,"
                       + "genitemid,totalquantity,unitprice,totalamount,description,"
                       + "status,username,createdat) "
                       + "values(?,?,?,?,?,?,?,?,?,?,?,?,now())";
                       
            ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, masterBean.getQureid());
            ps.setString(2, masterBean.getAcadid());
            ps.setString(3, masterBean.getAsusdeid());
            ps.setString(4, masterBean.getIadpid());
            ps.setString(5, masterBean.getDepid());
            ps.setString(6, masterBean.getGenitemid());
            ps.setString(7, masterBean.getTotalquantity());
            ps.setString(8, masterBean.getUnitprice());
            ps.setString(9, masterBean.getTotalamount());
            ps.setString(10, masterBean.getDescription());
            ps.setString(11, masterBean.getStatus());
            ps.setString(12, masterBean.getUsername());

            int affectedRows = ps.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Failed to insert master quotation record, no rows affected.");
            }

            // Extract the unique master auto-increment identity value
            String sharedQupreid = "";
            generatedKeys = ps.getGeneratedKeys();
            if (generatedKeys.next()) {
                sharedQupreid = String.valueOf(generatedKeys.getInt(1));
            } else {
                throw new SQLException("Failed to obtain master auto-increment identity value (qupre).");
            }

            // --- 2. LOOP & BATCH INSERT PROPERTIES TO THE CHILD TABLE ---
            String sql1 = "insert into quoteprepitemprop(qupre,qureid,genitemid,iadpid,prosid,propvalue,gitpid) "
                        + "values(?,?,?,?,?,?,?)";
            ps1 = c.prepareStatement(sql1);

            for (QuotationPreparationBean bb : beanList) {
                ps1.setString(1, sharedQupreid); // Force every property item row to use the single master parent ID
                ps1.setString(2, bb.getQureid());
                ps1.setString(3, bb.getGenitemid());
                ps1.setString(4, bb.getIadpid());
                ps1.setString(5, bb.getProsid());
                ps1.setString(6, bb.getPropvalue());
                ps1.setString(7, bb.getGitpid());

                int affectedRows1 = ps1.executeUpdate();
                if (affectedRows1 == 0) {
                    throw new SQLException("Failed to insert child property item details row.");
                }

                // Construct mapping metadata bean to return to servlet
                QuotationPreparationBean createdBean = new QuotationPreparationBean();
                createdBean.setQupreid(sharedQupreid);
                createdBean.setQureid(bb.getQureid());
                processedBeans.add(createdBean);
                
                ps1.clearParameters(); // Clean up parameters for the next property iteration
            }

            // --- 3. COMMIT ALL DATA AT ONCE ON SUCCESS ---
            c.commit();
            log.info("Transaction successfully committed to Database. 1 Master and " + processedBeans.size() + " Child rows created.");
            return processedBeans;

        } catch (SQLException e) {
            // Roll back the entire transaction if anything fails to ensure data consistency
            if (c != null) {
                try {
                    log.error("Transaction execution caught an error. Initiating system state rollback...");
                    c.rollback();
                } catch (SQLException rollbackEx) {
                    log.error("Critical Failure: System rollback operation failed: " + rollbackEx.getMessage());
                }
            }
            log.error("SQL operational failure inside DAO processing batch layer: " + e.getMessage(), e);
            throw e;
        } finally {
            // Close open resources safely to avoid connection leaks
            if (generatedKeys != null) { try { generatedKeys.close(); } catch (SQLException e) { log.error(e); } }
            if (ps != null) { try { ps.close(); } catch (SQLException e) { log.error(e); } }
            if (ps1 != null) { try { ps1.close(); } catch (SQLException e) { log.error(e); } }
            if (c != null) {
                try {
                    c.setAutoCommit(true); // Reset connection to default state
                    new DBConnection().closeConnection(c);
                } catch (Exception e) {
                    log.error("Failed to release database connection safely: " + e.getMessage());
                }
            }
        }
    }

	public List<QuotationPreparationBean> createSinglePreparationBatch1(List<QuotationPreparationBean> beanList) throws SQLException {
        Connection c = null;
        PreparedStatement ps = null;
        PreparedStatement ps1 = null;
        ResultSet generatedKeys = null;
        
        List<QuotationPreparationBean> processedBeans = new ArrayList<>();
        
        try {
            c = new DBConnection().getconnection();
            c.setAutoCommit(false); // --- START DATABASE TRANSACTION ---
/*
            // --- 1. INSERT THE MASTER RECORD EXACTLY ONCE ---
            QuotationPreparationBean masterBean = beanList.get(0);

            String sql = "insert into quotepreparation(qureid,acadid,asusdeid,iadpid,depid,"
                       + "genitemid,totalquantity,unitprice,totalamount,description,"
                       + "status,username,createdat) "
                       + "values(?,?,?,?,?,?,?,?,?,?,?,?,now())";
                       
            ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, masterBean.getQureid());
            ps.setString(2, masterBean.getAcadid());
            ps.setString(3, masterBean.getAsusdeid());
            ps.setString(4, masterBean.getIadpid());
            ps.setString(5, masterBean.getDepid());
            ps.setString(6, masterBean.getGenitemid());
            ps.setString(7, masterBean.getTotalquantity());
            ps.setString(8, masterBean.getUnitprice());
            ps.setString(9, masterBean.getTotalamount());
            ps.setString(10, masterBean.getDescription());
            ps.setString(11, masterBean.getStatus());
            ps.setString(12, masterBean.getUsername());

            int affectedRows = ps.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Failed to insert master quotation record, no rows affected.");
            }

            // Extract the unique master auto-increment identity value
            String sharedQupreid = "";
            generatedKeys = ps.getGeneratedKeys();
            if (generatedKeys.next()) {
                sharedQupreid = String.valueOf(generatedKeys.getInt(1));
            } else {
                throw new SQLException("Failed to obtain master auto-increment identity value (qupre).");
            }
*/
            // --- 2. LOOP & BATCH INSERT PROPERTIES TO THE CHILD TABLE ---
            String sql1 = "insert into quoteprepitemprop(qupre,qureid,genitemid,iadpid,prosid,propvalue,gitpid) "
                        + "values(?,?,?,?,?,?,?)";
            ps1 = c.prepareStatement(sql1);

            for (QuotationPreparationBean bb : beanList) {
                ps1.setString(1, sharedQupreid); // Force every property item row to use the single master parent ID
                ps1.setString(2, bb.getQureid());
                ps1.setString(3, bb.getGenitemid());
                ps1.setString(4, bb.getIadpid());
                ps1.setString(5, bb.getProsid());
                ps1.setString(6, bb.getPropvalue());
                ps1.setString(7, bb.getGitpid());

                int affectedRows1 = ps1.executeUpdate();
                if (affectedRows1 == 0) {
                    throw new SQLException("Failed to insert child property item details row.");
                }

                // Construct mapping metadata bean to return to servlet
                QuotationPreparationBean createdBean = new QuotationPreparationBean();
                createdBean.setQupreid(sharedQupreid);
                createdBean.setQureid(bb.getQureid());
                processedBeans.add(createdBean);
                
                ps1.clearParameters(); // Clean up parameters for the next property iteration
            }

            // --- 3. COMMIT ALL DATA AT ONCE ON SUCCESS ---
            c.commit();
            log.info("Transaction successfully committed to Database. 1 Master and " + processedBeans.size() + " Child rows created.");
            return processedBeans;

        } catch (SQLException e) {
            // Roll back the entire transaction if anything fails to ensure data consistency
            if (c != null) {
                try {
                    log.error("Transaction execution caught an error. Initiating system state rollback...");
                    c.rollback();
                } catch (SQLException rollbackEx) {
                    log.error("Critical Failure: System rollback operation failed: " + rollbackEx.getMessage());
                }
            }
            log.error("SQL operational failure inside DAO processing batch layer: " + e.getMessage(), e);
            throw e;
        } finally {
            // Close open resources safely to avoid connection leaks
            if (generatedKeys != null) { try { generatedKeys.close(); } catch (SQLException e) { log.error(e); } }
            if (ps != null) { try { ps.close(); } catch (SQLException e) { log.error(e); } }
            if (ps1 != null) { try { ps1.close(); } catch (SQLException e) { log.error(e); } }
            if (c != null) {
                try {
                    c.setAutoCommit(true); // Reset connection to default state
                    new DBConnection().closeConnection(c);
                } catch (Exception e) {
                    log.error("Failed to release database connection safely: " + e.getMessage());
                }
            }
        }
    }
	
	public List<QuotationPreparationBean> createSinglePreparationBatch_dummy(
	        List<QuotationPreparationBean> beanList) throws SQLException {

	    if (beanList == null || beanList.isEmpty()) {
	        throw new SQLException("Property data cannot be empty.");
	    }

	    Connection c = null;
	    PreparedStatement findPs = null;
	    PreparedStatement insertPs = null;
	    ResultSet rs = null;

	    List<QuotationPreparationBean> processedBeans =
	            new ArrayList<>();

	    try {

	        c = new DBConnection().getconnection();
	        c.setAutoCommit(false);

	        // =====================================================
	        // ONLY ONE PROPERTY
	        // =====================================================

	        QuotationPreparationBean bean = beanList.get(0);

	        String iadpid = bean.getIadpid();
	        String genitemid = bean.getGenitemid();

	        if (iadpid == null || iadpid.trim().isEmpty()) {
	            throw new SQLException("iadpid is required.");
	        }

	        if (genitemid == null || genitemid.trim().isEmpty()) {
	            throw new SQLException("genitemid is required.");
	        }

	        if (bean.getProsid() == null ||
	                bean.getProsid().trim().isEmpty()) {
	            throw new SQLException("prosid is required.");
	        }

	        if (bean.getGitpid() == null ||
	                bean.getGitpid().trim().isEmpty()) {
	            throw new SQLException("gitpid is required.");
	        }

	        if (bean.getPropvalue() == null ||
	                bean.getPropvalue().trim().isEmpty()) {
	            throw new SQLException("propvalue is required.");
	        }

	        // =====================================================
	        // FIND EXISTING qupre
	        // =====================================================

	        String findSql =
	                "SELECT qupre " +
	                "FROM quoteprepitemprop " +
	                "WHERE iadpid = ? " +
	                "AND genitemid = ? " +
	                "AND qureid IS NULL " +
	                "AND qupre IS NOT NULL " +
	                "ORDER BY qupre DESC " +
	                "LIMIT 1";

	        findPs = c.prepareStatement(findSql);

	        findPs.setString(1, iadpid);
	        findPs.setString(2, genitemid);

	        rs = findPs.executeQuery();

	        String qupre = null;

	        if (rs.next()) {
	            qupre = rs.getString("qupre");
	        }

	        if (qupre == null || qupre.trim().isEmpty()) {
	            throw new SQLException(
	                    "Existing qupre not found for iadpid="
	                    + iadpid
	                    + ", genitemid="
	                    + genitemid
	            );
	        }

	        // =====================================================
	        // INSERT EXACTLY ONE RECORD
	        // =====================================================

	        String insertSql =
	                "INSERT INTO quoteprepitemprop " +
	                "(qupre, qureid, genitemid, iadpid, prosid, " +
	                "propvalue, gitpid) " +
	                "VALUES (?, ?, ?, ?, ?, ?, ?)";

	        insertPs = c.prepareStatement(insertSql);

	        // Existing qupre found from database
	        insertPs.setString(1, qupre);

	        // qureid = NULL
	        insertPs.setNull(2, java.sql.Types.INTEGER);

	        insertPs.setString(3, bean.getGenitemid());
	        insertPs.setString(4, bean.getIadpid());
	        insertPs.setString(5, bean.getProsid());

	        // THIS IS THE NEW VALUE
	        insertPs.setString(6, bean.getPropvalue());

	        insertPs.setString(7, bean.getGitpid());

	        int affectedRows = insertPs.executeUpdate();

	        if (affectedRows != 1) {
	            throw new SQLException(
	                    "Failed to insert property value."
	            );
	        }

	        // =====================================================
	        // COMMIT
	        // =====================================================

	        c.commit();

	        processedBeans.add(bean);

	        log.info(
	                "One property inserted successfully. qupre={}, iadpid={}, prosid={}, propvalue={}",
	                qupre,
	                iadpid,
	                bean.getProsid(),
	                bean.getPropvalue()
	        );

	        return processedBeans;

	    } catch (SQLException e) {

	        if (c != null) {
	            try {
	                c.rollback();
	            } catch (SQLException rollbackEx) {
	                log.error("Rollback failed.", rollbackEx);
	            }
	        }
	        log.error("Failed to insert single quotation property.",e);
	        throw e;
	    } finally {
	        if (rs != null) {
	            try {
	                rs.close();
	            } catch (SQLException e) {
	                log.warn("Failed to close ResultSet.", e);
	            }
	        }
	        if (findPs != null) {
	            try {
	                findPs.close();
	            } catch (SQLException e) {
	                log.warn("Failed to close find statement.", e);
	            }
	        }
	        if (insertPs != null) {
	            try {
	                insertPs.close();
	            } catch (SQLException e) {
	                log.warn("Failed to close insert statement.", e);
	            }
	        }
	        if (c != null) {
	            try {
	                c.setAutoCommit(true);
	                new DBConnection().closeConnection(c);
	            } catch (Exception e) {
	                log.error("Failed to close database connection.",e);
	            }
	        }
	    }
	}
	
	public List<QuotationPreparationBean> createSinglePreparationBatch(
	        List<QuotationPreparationBean> beanList) throws SQLException {
	    if (beanList == null || beanList.isEmpty()) {
	        throw new SQLException("Property data cannot be empty.");
	    }
	    Connection c = null;
	    PreparedStatement findPs = null;
	    PreparedStatement insertPs = null;
	    ResultSet rs = null;

	    List<QuotationPreparationBean> processedBeans =
	            new ArrayList<>();

	    try {

	        c = new DBConnection().getconnection();
	        c.setAutoCommit(false);

	        // =====================================================
	        // USE FIRST BEAN TO FIND EXISTING qupre
	        // =====================================================

	        QuotationPreparationBean firstBean = beanList.get(0);

	        String iadpid = firstBean.getIadpid();
	        String genitemid = firstBean.getGenitemid();

	        if (iadpid == null || iadpid.trim().isEmpty()) {
	            throw new SQLException("iadpid is required.");
	        }

	        if (genitemid == null || genitemid.trim().isEmpty()) {
	            throw new SQLException("genitemid is required.");
	        }

	        // =====================================================
	        // FIND EXISTING qupre
	        // =====================================================

	        String findSql =
	                "SELECT qupre " +
	                "FROM quoteprepitemprop " +
	                "WHERE iadpid = ? " +
	                "AND genitemid = ? " +
	                "AND qureid IS NULL " +
	                "AND qupre IS NOT NULL " +
	                "ORDER BY qupre DESC " +
	                "LIMIT 1";

	        findPs = c.prepareStatement(findSql);

	        findPs.setString(1, iadpid);
	        findPs.setString(2, genitemid);

	        rs = findPs.executeQuery();

	        String qupre = null;

	        if (rs.next()) {
	            qupre = rs.getString("qupre");
	        }

	        if (qupre == null || qupre.trim().isEmpty()) {
	            throw new SQLException(
	                    "Existing qupre not found for iadpid="
	                    + iadpid
	                    + ", genitemid="
	                    + genitemid
	            );
	        }

	        // =====================================================
	        // BATCH INSERT
	        // =====================================================

	        String insertSql =
	                "INSERT INTO quoteprepitemprop " +
	                "(qupre, qureid, genitemid, iadpid, prosid, " +
	                "propvalue, gitpid) " +
	                "VALUES (?, ?, ?, ?, ?, ?, ?)";

	        insertPs = c.prepareStatement(insertSql);

	        for (QuotationPreparationBean bean : beanList) {

	            // Validate each property
	            if (bean.getProsid() == null ||
	                    bean.getProsid().trim().isEmpty()) {
	                throw new SQLException("prosid is required.");
	            }

	            if (bean.getGitpid() == null ||
	                    bean.getGitpid().trim().isEmpty()) {
	                throw new SQLException("gitpid is required.");
	            }

	            if (bean.getPropvalue() == null ||
	                    bean.getPropvalue().trim().isEmpty()) {
	                throw new SQLException("propvalue is required.");
	            }

	            // Same existing qupre for every batch row
	            insertPs.setString(1, qupre);

	            // qureid = NULL
	            insertPs.setNull(2, java.sql.Types.INTEGER);

	            insertPs.setString(3, bean.getGenitemid());
	            insertPs.setString(4, bean.getIadpid());
	            insertPs.setString(5, bean.getProsid());
	            insertPs.setString(6, bean.getPropvalue());
	            insertPs.setString(7, bean.getGitpid());

	            // Add to batch instead of executing immediately
	            insertPs.addBatch();
	        }

	        // =====================================================
	        // EXECUTE BATCH
	        // =====================================================

	        int[] affectedRows = insertPs.executeBatch();

	        // Verify batch result
	        for (int i = 0; i < affectedRows.length; i++) {

	            if (affectedRows[i] != 1 &&
	                    affectedRows[i] != Statement.SUCCESS_NO_INFO) {

	                throw new SQLException("Failed to insert property at batch index "+ i
	                );
	            }
	        }

	        // =====================================================
	        // COMMIT
	        // =====================================================
	        c.commit();
	        // Return processed beans
	        for (QuotationPreparationBean bean : beanList) {
	            QuotationPreparationBean createdBean =
	                    new QuotationPreparationBean();
	            createdBean.setQupreid(qupre);
	            createdBean.setQureid(bean.getQureid());
	            createdBean.setGenitemid(bean.getGenitemid());
	            createdBean.setIadpid(bean.getIadpid());
	            createdBean.setProsid(bean.getProsid());
	            createdBean.setPropvalue(bean.getPropvalue());
	            createdBean.setGitpid(bean.getGitpid());
	            processedBeans.add(createdBean);
	        }
	        log.info("Batch property insertion successful. qupre={}, rows={}",
	                qupre,
	                processedBeans.size()
	        );
	        return processedBeans;
	    } catch (SQLException e) {
	        if (c != null) {
	            try {
	                c.rollback();
	            } catch (SQLException rollbackEx) {
	                log.error("Rollback failed.", rollbackEx);
	            }
	        }
	        log.error("Failed to batch insert quotation properties.",e);
	        throw e;
	    } finally {
	        if (rs != null) {
	            try {
	                rs.close();
	            } catch (SQLException e) {
	                log.warn("Failed to close ResultSet.", e);
	            }
	        }
	        if (findPs != null) {
	            try {
	                findPs.close();
	            } catch (SQLException e) {
	                log.warn("Failed to close find statement.", e);
	            }
	        }

	        if (insertPs != null) {
	            try {
	                insertPs.close();
	            } catch (SQLException e) {
	                log.warn("Failed to close insert statement.", e);
	            }
	        }

	        if (c != null) {
	            try {
	                c.setAutoCommit(true);
	                new DBConnection().closeConnection(c);
	            } catch (Exception e) {
	                log.error(
	                        "Failed to close database connection.",
	                        e
	                );
	            }
	        }
	    }
	}

	
		public QuotationPreparationBean getQuotationNumber(String depid,String quoteno)  { 
			QuotationPreparationBean bbean = null; 
              try (Connection c = new DBConnection().getconnection(); 
	             PreparedStatement ps = c.prepareStatement("select depid,quotationno from quotationregister"
	             		+ " where depid=? and quotationno=?")) {
	            ps.setString(1, depid);
	            ps.setString(2, quoteno);
	           
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) { 
	                    bbean = new QuotationPreparationBean();
	                    bbean.setQuotationno(rs.getString("quotationno"));
	                    }
	                }
	        } catch (SQLException e) {
	            log.error("Database error during creating quotation number retrieval for '" + quoteno + "': "+e);
	        }
	        return bbean; 
	    }
		
		public List<QuotationPreparationBean> getQuotationItemProperties(String qupreid) {
		    List<QuotationPreparationBean> propertyList = new ArrayList<>();

		    String sql =
		            "SELECT " +
		            "    qpi.qupripid, " +
		            "    ps.prosid, " +
		            "    COALESCE(qpi.propvalue, '') AS propvalue, " +
		            "    gp.gitpid, " +
		            "    qp.qupre, " +
		            "    d.departmentname, " +
		            "    d.depcode, " +
		            "    gi.photo, " +
		            "    gi.genitem AS itemname, " +
		            "    gp.propertyname " +
		            "FROM quotepreparation qp " +
		            "INNER JOIN genericitem gi " +
		            "    ON gi.genitemid = qp.genitemid " +
		            "INNER JOIN assitemsettodept aid " +
		            "    ON aid.iadpid = qp.iadpid " +
		            "INNER JOIN departmenttype d " +
		            "    ON d.depid = aid.depid " +
		            "INNER JOIN propertysetup ps " +
		            "    ON ps.genitemid = qp.genitemid " +
		            "INNER JOIN genericitemproperties gp " +
		            "    ON gp.gitpid = ps.gitpid " +
		            "LEFT JOIN quoteprepitemprop qpi " +
		            "    ON qpi.qupre = qp.qupre " +
		            "    AND qpi.genitemid = qp.genitemid " +
		            "    AND qpi.iadpid = qp.iadpid " +
		            "    AND qpi.gitpid = gp.gitpid " +
		            "    AND qpi.prosid = ps.prosid " +
		            "WHERE qp.qupre = ? " +
		            "ORDER BY gp.gitpid";


		    try (Connection con = new DBConnection().getconnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {

		        ps.setString(1, qupreid);
		        

		        try (ResultSet rs = ps.executeQuery()) {

		            while (rs.next()) {
		                QuotationPreparationBean bean = new QuotationPreparationBean();

		                bean.setQupripid(rs.getString("qupripid"));
		                bean.setProsid(rs.getString("prosid"));
		                bean.setGitpid(rs.getString("gitpid"));
		                bean.setQupreid(rs.getString("qupre"));
		                bean.setDepartmenttype(rs.getString("departmentname"));
		                bean.setDepcode(rs.getString("depcode"));
		                bean.setGenitemname(rs.getString("itemname"));
		                bean.setGenitemphoto(rs.getString("photo"));
		                bean.setGenitemproperty(rs.getString("propertyname"));
		                bean.setPropvalue(rs.getString("propvalue"));

		                propertyList.add(bean);
		            }
		        }

		    } catch (SQLException e) {
		        log.error(
		            "Error retrieving quotation item properties for Quotation ID: {}",
		            qupreid,
		            e
		        );
		    }

		    return propertyList;
		}

		
		public List<QuotationPreparationBean> getAllQuotePreparationNumberlist(QuotationPreparationBean bb) {
		    List<QuotationPreparationBean> baseClasses = new ArrayList<>();
		    
		    // Kept the base query clean of the WHERE clause for dynamic building
		    StringBuilder sqlBuilder = new StringBuilder(
		        "SELECT qp.qupre AS quote_prep_id,qr.datevalue AS prep_date, qp.acadid AS acadid,qr.qureid, " // Added explicit aliases for safety
		      + "qp.totalquantity AS quantity, qp.unitprice AS unit_price, qp.totalamount AS line_total,qr.quotationno , "
		      + "qp.username AS prepared_by, qp.description AS prep_description, qp.status AS prep_status, "
		      + "qp.depid AS depid, qp.genitemid AS genitemid, ac.academicyear AS academic_year,gi.photo,"
		      + "d.departmentname AS department_name, "
		      + "gi.genitem AS item_name, gi.photo AS item_photo, "
		      + "GROUP_CONCAT(qpp.propvalue SEPARATOR ', ') AS item_properties " 
		      + "FROM quotepreparation AS qp "
		      + "INNER JOIN academicyear AS ac ON qp.acadid = ac.acadid "
		      + "INNER JOIN departmenttype AS d ON qp.depid = d.depid "
		      + "INNER JOIN assitemsettodept AS a ON qp.iadpid = a.iadpid "
		      + "INNER JOIN genericitem AS gi ON qp.genitemid = gi.genitemid "
		      + "LEFT JOIN quotationregister AS qr ON qp.qureid = qr.qureid "
		      + "LEFT JOIN quoteprepitemprop AS qpp ON qp.qupre = qpp.qupre"
		    );

		    List<String> conditions = new ArrayList<>();
		    List<Object> parameters = new ArrayList<>();
		    // Logical fix: default to showing unassigned quotes unless a specific target is provided
		    boolean hasQureFilter = bb != null && (
		        (bb.getQuotationno() != null && !bb.getQuotationno().isEmpty()) || 
		        (bb.getQureid() != null && !bb.getQureid().isEmpty())
		    );
		    if (!hasQureFilter) {
		        conditions.add("qp.qureid IS NULL");
		    }
		    if (bb != null) {
		        if (bb.getQupreid() != null && !bb.getQupreid().isEmpty()) {
		            conditions.add("qp.qupre = ?");
		            parameters.add(bb.getQupreid());
		        }
		        if (bb.getDatevalue() != null && !bb.getDatevalue().isEmpty()) {
		            conditions.add("qp.datevalue = ?");
		            parameters.add(bb.getDatevalue());
		        }
		        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
		            conditions.add("qp.depid = ?");
		            parameters.add(bb.getDepid());
		        }
		        if (bb.getQuotationno() != null && !bb.getQuotationno().isEmpty()) {
		            conditions.add("qr.quotationno = ?");
		            parameters.add(bb.getQuotationno());
		        }
		        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
		            conditions.add("qr.qureid = ?"); 
		            parameters.add(bb.getQureid()); 
		        }
		    }
		    // Build the WHERE clause gracefully
		    if (!conditions.isEmpty()) {
		        sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions));
		    }
		    // Explicit structural grouping requirements
		    sqlBuilder.append(" GROUP BY qp.qupre, qp.datevalue, qp.acadid, qp.totalquantity, qp.unitprice, "
		                    + "qp.totalamount, qp.username, qp.description, qp.status, qp.depid, qp.genitemid, "
		                    + "ac.academicyear, d.departmentname, gi.genitem, gi.photo");
		    try (Connection cn = new DBConnection().getconnection();
		         PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {
		        for (int i = 0; i < parameters.size(); i++) {
		            s.setObject(i + 1, parameters.get(i));
		        }
		        try (ResultSet rs = s.executeQuery()) {
		            while (rs.next()) {
		                QuotationPreparationBean currentBb = new QuotationPreparationBean();
		                
		                currentBb.setAcadid(rs.getString("acadid"));
		                currentBb.setDepid(rs.getString("depid"));
		                currentBb.setQupreid(rs.getString("quote_prep_id"));
		                currentBb.setGenitemproperty(rs.getString("item_properties"));
		                currentBb.setDepartmenttype(rs.getString("department_name"));
		                currentBb.setGenitemid(rs.getString("genitemid"));
		                currentBb.setGenitemname(rs.getString("item_name"));
		                currentBb.setAcademicyear(rs.getString("academic_year"));
		                currentBb.setDatevalue(rs.getString("prep_date"));
		                currentBb.setDescription(rs.getString("prep_description"));
		                currentBb.setUsername(rs.getString("prepared_by"));
		                currentBb.setStatus(rs.getString("prep_status"));
		                currentBb.setQureid(rs.getString("qr.qureid"));
		                currentBb.setTotalamount(NumberUtil.toRsString(rs.getBigDecimal("line_total")));
		                currentBb.setUnitprice(NumberUtil.toRsString(rs.getBigDecimal("unit_price")));
		                currentBb.setTotalquantity(rs.getString("quantity"));
		                currentBb.setQuotationno(rs.getString("qr.quotationno"));
		                currentBb.setPhoto(rs.getString("gi.photo"));
		                baseClasses.add(currentBb);
		            }
		        }
		    } catch (SQLException e) {
		        log.error("Error retrieving Quotation Preparation list: " + e.getMessage(), e);
		    }
		    return baseClasses;
		}
		
		public List<QuotationPreparationBean> getAllQuotePreparationNumberReport() {
		    List<QuotationPreparationBean> baseClasses = new ArrayList<>();
		    // Kept the base query clean of the WHERE clause for dynamic building
		    StringBuilder sqlBuilder = new StringBuilder(
		        "SELECT qp.qupre, qp.qureid,qr.quotationno,ac.academicyear,d.departmentname,qp.username,"
		        + "qr.datevalue,qp.description,qp.status,qp.createdat,gi.genitem,qp.totalquantity,"
		        + "qp.unitprice,qp.totalamount,r.roomnumber,f.floorname,b.blockname, GROUP_CONCAT("
		        + " CONCAT(gip.propertyname, ' : ', qpp.propvalue) "
		        + " ORDER BY gip.propertyname "
		        + " SEPARATOR ', '"
		        + " ) AS specification FROM quotepreparation qp "
		        + "LEFT JOIN quoteprepitemprop qpp ON qp.qupre = qpp.qupre "
		        + " LEFT JOIN genericitemproperties gip ON qpp.gitpid = gip.gitpid "
		        + "LEFT JOIN academicyear ac ON qp.acadid = ac.acadid "
		        + "LEFT JOIN departmenttype d ON qp.depid = d.depid "
		        + " LEFT JOIN quotationregister qr ON qp.qureid = qr.qureid "
		        + "LEFT JOIN genericitem gi ON qp.genitemid = gi.genitemid "
		        +" left join room r on r.romid=qr.romid "
		        +" left join floor f on f.floid=r.floid "
		        +" left join block b on b.bloid=r.bloid "
		        + "GROUP BY qp.qupre,qp.qureid,qr.quotationno,ac.academicyear,"
		        + " d.departmentname,qp.username,qp.datevalue,qp.description,qp.status,qp.createdat,gi.genitem,"
		        + " qp.totalquantity,qp.unitprice,qp.totalamount");
		    
		    List<String> conditions = new ArrayList<>();
		    List<Object> parameters = new ArrayList<>();

			/*
			 * // Logical fix: default to showing unassigned quotes unless a specific target
			 * is provided boolean hasQureFilter = bb != null && ( (bb.getQuotationno() !=
			 * null && !bb.getQuotationno().isEmpty()) || (bb.getQureid() != null &&
			 * !bb.getQureid().isEmpty()) );
			 */

			/*
			 * if (!hasQureFilter) { conditions.add("qp.qureid IS NULL"); }
			 */

		  /*  if (bb != null) {
		        if (bb.getQupreid() != null && !bb.getQupreid().isEmpty()) {
		            conditions.add("qp.qupre = ?");
		            parameters.add(bb.getQupreid());
		        }
		        if (bb.getDatevalue() != null && !bb.getDatevalue().isEmpty()) {
		            conditions.add("qp.datevalue = ?");
		            parameters.add(bb.getDatevalue());
		        }
		        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
		            conditions.add("qp.depid = ?");
		            parameters.add(bb.getDepid());
		        }
		        if (bb.getQuotationno() != null && !bb.getQuotationno().isEmpty()) {
		            conditions.add("qr.quotationno = ?");
		            parameters.add(bb.getQuotationno());
		        }
		        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
		            conditions.add("qr.qureid = ?"); 
		            parameters.add(bb.getQureid()); 
		        }
		    }*/

		    // Build the WHERE clause gracefully
		    if (!conditions.isEmpty()) {
		        sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions));
		    }
		    try (Connection cn = new DBConnection().getconnection();
		         PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {
		        for (int i = 0; i < parameters.size(); i++) {
		            s.setObject(i + 1, parameters.get(i));
		        }
		            try (ResultSet rs = s.executeQuery()) {
		            while (rs.next()) {
		                QuotationPreparationBean currentBb = new QuotationPreparationBean();
		                
		                currentBb.setQupreid(rs.getString("qp.qupre"));
		                currentBb.setQureid(rs.getString("qp.qureid"));
		                currentBb.setQuotationno(rs.getString("qr.quotationno"));
		                currentBb.setAcademicyear(rs.getString("ac.academicyear"));
		                currentBb.setDepartmenttype(rs.getString("d.departmentname"));
		                currentBb.setDatevalue(rs.getString("qr.datevalue"));
		                currentBb.setDescription(rs.getString("qp.description"));
		                currentBb.setCreatedat(rs.getString("qp.createdat"));
		                currentBb.setGenitemname(rs.getString("gi.genitem"));
		                currentBb.setTotalquantity(rs.getString("qp.totalquantity"));
		                currentBb.setUnitprice(NumberUtil.toRsString(rs.getBigDecimal("qp.unitprice")));
		                currentBb.setTotalamount(NumberUtil.toRsString(rs.getBigDecimal("qp.totalamount")));
		                currentBb.setGenitemproperty(rs.getString("specification"));
		               	currentBb.setUsername(rs.getString("qp.username"));
		               	currentBb.setRoomnumber(rs.getString("r.roomnumber"));
		               	currentBb.setFloorname(rs.getString("f.floorname"));
		               	currentBb.setBlockname(rs.getString("b.blockname"));
		                baseClasses.add(currentBb);
		            }
		        }
		    } catch (SQLException e) {
		        log.error("Error retrieving Quotation Preparation list: " + e.getMessage(), e);
		    }
		    return baseClasses;
		}
		
		public List<QuotationPreparationBean> getAllQuotePreparationNumberReportUser(QuotationPreparationBean beanValue) {
			System.out.println("department name value "+beanValue.getDepid());
		    List<QuotationPreparationBean> baseClasses = new ArrayList<>();
		    // Kept the base query clean of the WHERE clause for dynamic building
		    StringBuilder sqlBuilder = new StringBuilder(
		    	    "SELECT qp.qupre, qp.qureid, qr.quotationno, ac.academicyear, d.departmentname, "
		    	    + "qp.username, qr.datevalue, qp.description, qp.status, qp.createdat, gi.genitem, "
		    	    + "qp.totalquantity, qp.unitprice, qp.totalamount, r.roomnumber, f.floorname, "
		    	    + "b.blockname, GROUP_CONCAT(CONCAT(gip.propertyname, ' : ', qpp.propvalue) "
		    	    + "ORDER BY gip.propertyname SEPARATOR ', ') AS specification "
		    	    + "FROM quotepreparation qp "
		    	    + "LEFT JOIN quoteprepitemprop qpp ON qp.qupre = qpp.qupre "
		    	    + "LEFT JOIN genericitemproperties gip ON qpp.gitpid = gip.gitpid "
		    	    + "LEFT JOIN academicyear ac ON qp.acadid = ac.acadid "
		    	    + "LEFT JOIN departmenttype d ON qp.depid = d.depid "
		    	    + "LEFT JOIN quotationregister qr ON qp.qureid = qr.qureid "
		    	    + "LEFT JOIN genericitem gi ON qp.genitemid = gi.genitemid "
		    	    + "LEFT JOIN room r ON r.romid = qr.romid "
		    	    + "LEFT JOIN floor f ON f.floid = r.floid "
		    	    + "LEFT JOIN block b ON b.bloid = r.bloid "
		    	);
		    	List<String> conditions = new ArrayList<>();
		    	List<Object> parameters = new ArrayList<>();
		    	if (beanValue != null
		    	        && beanValue.getDepid() != null
		    	        && !beanValue.getDepid().trim().isEmpty()) {
		    	    conditions.add("qp.depid = ?");
		    	    parameters.add(beanValue.getDepid().trim());
		    	}
		    	if (!conditions.isEmpty()) {
		    	    sqlBuilder.append(" WHERE ")
		    	              .append(String.join(" AND ", conditions));
		    	}

		    	sqlBuilder.append(
		    	    " GROUP BY qp.qupre, qp.qureid, qr.quotationno, ac.academicyear, "
		    	    + "d.departmentname, qp.username, qr.datevalue, qp.description, qp.status, "
		    	    + "qp.createdat, gi.genitem, qp.totalquantity, qp.unitprice, qp.totalamount, "
		    	    + "r.roomnumber, f.floorname, b.blockname"
		    	);
		      
		    try (Connection cn = new DBConnection().getconnection();
		         PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {
		        for (int i = 0; i < parameters.size(); i++) {
		            s.setObject(i + 1, parameters.get(i));
		        }
		            try (ResultSet rs = s.executeQuery()) {
		            while (rs.next()) {
		                QuotationPreparationBean currentBb = new QuotationPreparationBean();
		                currentBb.setQupreid(rs.getString("qp.qupre"));
		                currentBb.setQureid(rs.getString("qp.qureid"));
		                currentBb.setQuotationno(rs.getString("qr.quotationno"));
		                currentBb.setAcademicyear(rs.getString("ac.academicyear"));
		                currentBb.setDepartmenttype(rs.getString("d.departmentname"));
		                currentBb.setDatevalue(rs.getString("qr.datevalue"));
		                currentBb.setDescription(rs.getString("qp.description"));
		                currentBb.setCreatedat(rs.getString("qp.createdat"));
		                currentBb.setGenitemname(rs.getString("gi.genitem"));
		                currentBb.setTotalquantity(rs.getString("qp.totalquantity"));
		                currentBb.setUnitprice(NumberUtil.toRsString(rs.getBigDecimal("qp.unitprice")));
		                currentBb.setTotalamount(NumberUtil.toRsString(rs.getBigDecimal("qp.totalamount")));
		                currentBb.setGenitemproperty(rs.getString("specification"));
		               	currentBb.setUsername(rs.getString("qp.username"));
		               	currentBb.setRoomnumber(rs.getString("r.roomnumber"));
		               	currentBb.setFloorname(rs.getString("f.floorname"));
		               	currentBb.setBlockname(rs.getString("b.blockname"));
		                baseClasses.add(currentBb);
		            }
		        }
		    } catch (SQLException e) {
		        log.error("Error retrieving Quotation Preparation list: " + e.getMessage(), e);
		    }
		    return baseClasses;
			}
									
			public boolean updateQuotationDetails(QuotationPreparationBean cb) {
					
					Connection c = null;
					PreparedStatement ps = null;
					boolean updateSuccessfulm = false;
					String qureid = cb.getQureid();
					QuotationPreparationBean sbean = null;
					try {
						sbean = new QuotationPreparationBean();
						c = new DBConnection().getconnection();
						
						ps = c.prepareStatement("update quotationregister set datevalue=?,totalamount=?,description=? where qureid=?");
						c.setAutoCommit(false);
						ps.setString(1, cb.getDatevalue());
						ps.setString(2, cb.getTotalamount());
						ps.setString(3, cb.getDescription());
						ps.setString(4, qureid);
						
						int rowsAffected=ps.executeUpdate();
						if (rowsAffected > 0) {
							//System.out.println("updation complete ");
							updateSuccessfulm=true;
							c.commit();
							sbean.setQureid(cb.getQureid());
							}
						else {
			                c.rollback(); 
			                updateSuccessfulm=false;
			                 }
					} catch (SQLException e) {
			            log.error("SQL Error during Quotation Register details update id: " + qureid, e);
			            try {
			                if (c != null && !c.isClosed()) {
			                    log.info("Attempting rollback for Quotation Register id details: " + qureid);
			                    c.rollback();
			                }
			            } catch (SQLException rollbackEx) {
			                log.error("Error during rollback for Quotation Register details id: " + qureid, rollbackEx);
			            }
			            throw new DatabaseConnectionException("Database error occurred while updating "
			            		+ "Quotation Register details for ID: " + qureid, e);
						}finally {
						      new DBConnection().closeConnection(c);
					    }
					return updateSuccessfulm;
					}
				
				public boolean updateQuotationPreparationItemProp(QuotationPreparationBean cb) {

				    Connection c = null;
				    PreparedStatement ps = null;

				    boolean updateSuccessful = false;

				    String[] qupripid = cb.getQupripidvalues();
				    String[] propvalue = cb.getPropvaluevalues();

				    QuotationPreparationBean sbean = null;

				    try {

				        sbean = new QuotationPreparationBean();

				        c = new DBConnection().getconnection();

				        ps = c.prepareStatement(
				                "update quoteprepitemprop set propvalue=? where qupripid=?");

				        c.setAutoCommit(false);

				        for (int i = 0; i < qupripid.length; i++) {

				            ps.setString(1, propvalue[i]);
				            ps.setString(2, qupripid[i]);

				            ps.addBatch();
				        }

				        int[] rowsAffected = ps.executeBatch();

				        boolean batchSuccess = true;

				        for (int row : rowsAffected) {

				            if (row == PreparedStatement.EXECUTE_FAILED) {
				                batchSuccess = false;
				                break;
				            }
				        }

				        if (batchSuccess) {

				            c.commit();

				            updateSuccessful = true;

				            log.info("Quotation Preparation Item Properties updated successfully.");

				        } else {

				            c.rollback();

				            updateSuccessful = false;

				            log.warn("Batch update failed. Transaction rolled back.");

				        }

				    } catch (SQLException e) {

				        log.error("SQL Error during Quotation Preparation Item Property update.", e);

				        try {

				            if (c != null && !c.isClosed()) {

				                log.info("Attempting rollback for Quotation Preparation Item Property update.");

				                c.rollback();
				            }

				        } catch (SQLException rollbackEx) {

				            log.error("Error during rollback.", rollbackEx);
				        }

				        throw new DatabaseConnectionException(
				                "Database error occurred while updating Quotation Preparation Item Properties.", e);

				    } finally {

				        if (ps != null) {
				            try {
				                ps.close();
				            } catch (SQLException e) {
				                log.error(e);
				            }
				        }

				        if (c != null) {
				            try {
				                c.setAutoCommit(true);
				                new DBConnection().closeConnection(c);
				            } catch (Exception e) {
				                log.error("Failed to release database connection safely: " + e.getMessage());
				            }
				        }
				    }

				    return updateSuccessful;
				}
			

public boolean updateQuotationPreparationItem(QuotationPreparationBean bean) {

    Connection con = null;
    PreparedStatement ps = null;

    boolean status = false;

    String qupre = bean.getQupreid();

    try {

        con = new DBConnection().getconnection();

        con.setAutoCommit(false);

        ps = con.prepareStatement(
                "UPDATE quotepreparation SET totalquantity=?, unitprice=?, totalamount=? WHERE qupre=?");

        ps.setString(1, bean.getTotalquantity());
        ps.setDouble(2, Double.parseDouble(bean.getUnitprice()));
        ps.setDouble(3, Double.parseDouble(bean.getTotalamount()));
        ps.setInt(4, Integer.parseInt(qupre));

        int rowsAffected = ps.executeUpdate();

        if (rowsAffected > 0) {

            con.commit();
            status = true;

            log.info("Quotation Preparation item updated successfully. Item ID: {}", qupre);

        } else {

            con.rollback();
            status = false;

            log.warn("No record found for update. Item ID: {}", qupre);
        }

    } catch (SQLException e) {

        log.error("SQL Error during Quotation Preparation item update. Item ID: " + qupre, e);

        try {

            if (con != null && !con.isClosed()) {

                log.info("Attempting rollback for Item ID: " + qupre);
                con.rollback();
            }

        } catch (SQLException rollbackEx) {

            log.error("Rollback failed for Item ID: " + qupre, rollbackEx);
        }

        throw new DatabaseConnectionException(
                "Database error occurred while updating Quotation Preparation item ID: " + qupre, e);

    } finally {

        try {

            if (ps != null) {
                ps.close();
            }

        } catch (SQLException e) {

            log.error("Error closing PreparedStatement", e);
        }

        new DBConnection().closeConnection(con);
    }

    return status;
}
public boolean deleteQuotationPreparation(QuotationPreparationBean sb) {

    boolean deletionSuccessful = false;

    Connection connection = new DBConnection().getconnection();

    String qupreid = sb.getQupreid();

    int rowsAffected = 0;

    // Validate input
    if (qupreid == null || qupreid.trim().isEmpty()) {

        log.warn("DAO: Attempt to delete Quotation Preparation with null or empty ID. Returning false.");

        return false;
    }

    try (PreparedStatement psProp = connection.prepareStatement(
                "delete from quoteprepitemprop where qupre=?");
         PreparedStatement psPrep = connection.prepareStatement(
                "delete from quotepreparation where qupre=?")) {

        connection.setAutoCommit(false);

        // Delete child records first
        psProp.setString(1, qupreid);
        psProp.executeUpdate();

        // Delete parent record
        psPrep.setString(1, qupreid);
        rowsAffected = psPrep.executeUpdate();

        if (rowsAffected > 0) {

            connection.commit();

            log.info("DAO: Successfully deleted Quotation Preparation with ID: " + qupreid);

            deletionSuccessful = true;

        } else {

            connection.rollback();

            log.warn("DAO: No Quotation Preparation found with ID: "
                    + qupreid + ". Rolling back transaction.");

        }

    } catch (SQLException e) {

        log.error("DAO: Database error during deletion of Quotation Preparation with ID: "
                + qupreid + ". Error: " + e.getMessage(), e);

        try {

            if (connection != null && !connection.getAutoCommit()) {

                connection.rollback();

                log.info("DAO: Transaction rolled back successfully.");

            }

        } catch (SQLException rollbackEx) {

            log.error("DAO: Error during rollback for Quotation Preparation ID: "
                    + qupreid, rollbackEx);
        }

        throw new DatabaseConnectionException(
                "Database error occurred while deleting Quotation Preparation for ID: "
                        + qupreid,
                e);

    } catch (Exception e) {

        log.error("DAO: Unexpected error while deleting Quotation Preparation with ID: "
                + qupreid, e);

    } finally {

        try {

            if (connection != null) {

                connection.setAutoCommit(true);

                new DBConnection().closeConnection(connection);
            }

        } catch (Exception e) {

            log.error("Error while closing database connection.", e);
        }
    }

    return deletionSuccessful;
}
}