package com.mkjcstock.dao.pricelist.comparison;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.pricelist.plcomparison.PLComparisonBean;
import com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.dao.connection.basedao.BaseDAO;
import com.mkjcstock.utility.amount.scitonormal.NumberUtil;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


public class PriceListComparisonDao extends BaseDAO {
	private static final Logger log = LogManager.getLogger(PriceListComparisonDao.class);

	public PLComparisonBean create(Connection con, PLComparisonBean bb) throws SQLException {

	    PLComparisonBean createdBean = null;

	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    String sql =
	            "insert into quotepricelist("
	            + "qupre,qureid,datevalue,acadid,depid,mrpvalue,totalquantity,totalamount,"
	            + "discount,finalamount,techspecs,warrentyterms,paymentterms,"
	            + "checkstatus,description,createdat,comparedby,status,vdrid)"
	            + " values(?,?,?,?,?,?,?,?,?,?,?,?,?,?, ?,now(),?,?,?)";

	    try {

	        log.info("PLComparisonDao : Insert started");

	        ps = con.prepareStatement(
	                sql,
	                Statement.RETURN_GENERATED_KEYS);

	        ps.setString(1, bb.getQupre());
	        ps.setString(2, bb.getQureid());
	        ps.setString(3, bb.getDatevalue());
	        ps.setString(4, bb.getAcadid());
	        ps.setString(5, bb.getDepid());
	        ps.setString(6, bb.getMrpvalue());
	        ps.setString(7, bb.getTotalquantity());
	        ps.setString(8, bb.getTotalamount());
	        ps.setString(9, bb.getDiscount());
	        ps.setString(10, bb.getFinalamount());
	        ps.setString(11, bb.getTechspecs());
	        ps.setString(12, bb.getWarrentyterms());
	        ps.setString(13, bb.getPaymentterms());
	        ps.setString(14, bb.getCheckstatus());
	        ps.setString(15, bb.getDescription());
	        ps.setString(16, bb.getComparedby());
	        ps.setString(17, bb.getStatus());
	        ps.setString(18, bb.getVdrid());

	        int rows = ps.executeUpdate();

	        if (rows > 0) {

	            createdBean = bb;

	            rs = ps.getGeneratedKeys();

	            if (rs.next()) {

	                createdBean.setQplid(rs.getString(1));

	                log.info("Generated QPLID : {}",
	                        createdBean.getQplid());
	            }
	        }

	    } catch (SQLException e) {

	        log.error("Exception in PLComparisonDao.create()", e);

	        throw e;

	    } finally {

	        close(rs);
	        close(ps);

	        log.info("PLComparisonDao : Insert completed");
	    }

	    return createdBean;
	}
	
	 public PLComparisonBean get(
	            Connection con,
	            PLComparisonBean bb) {
		 PLComparisonBean bean = null;
	        PreparedStatement ps = null;
	        ResultSet rs = null;
	        String sql =
	                "SELECT qplid from quotepricelist "
	              + "WHERE acadid=? and depid=? and vdrid=? and qureid=? and qupre=? ";
	        try {
	            ps = con.prepareStatement(sql);
	            ps.setString(1, bb.getAcadid());
	            ps.setString(2, bb.getDepid());
	            ps.setString(3, bb.getVdrid());
	            ps.setString(4, bb.getQureid());
	            ps.setString(5, bb.getQupre());
	            
	            rs = ps.executeQuery();
	            if (rs.next()) {
	                bean = new PLComparisonBean();
	                bean.setQplid(rs.getString("qplid"));
	               }
	        } catch (Exception e) {
	            e.printStackTrace();
	        } finally {
	            close(rs);
	            close(ps);
	        }
	        return bean;
	    }
	
	 public List<PLComparisonBean> getPriceListbasedQuoteNumber(Connection con, PLComparisonBean bb) {
		    PreparedStatement ps = null;
		    ResultSet rs = null;
		    List<PLComparisonBean> baseClasses = new ArrayList<>();
		    
		    // 1. Rewrite using an internal aggregated subquery to enforce 1 row per qureid
		    StringBuilder sqlBuilder = new StringBuilder(
		        "select qpl.qureid, qr.quotationno as quoteno,v.vdrid,v.businessname,v.gstno,"
		        + "v.builogo,v.contperconta, qpl.qplid "
		        + "from quotepricelist as qpl "
		        + "inner join ( "
		        + "    select qureid, max(qplid) as max_qplid "
		        + "    from quotepricelist "
		        + "    group by qureid "
		        + ") as unique_qpl on qpl.qplid = unique_qpl.max_qplid "
		        + "inner join vendorprofile as v on v.vdrid = qpl.vdrid "
		        + "inner join quotationregister as qr on qr.qureid = qpl.qureid "
		        + "inner join departmenttype as d on d.depid = qpl.depid "
		        + "inner join academicyear as a on a.acadid = qpl.acadid"
		    );
		    
		    List<String> conditions = new ArrayList<>();
		    List<Object> parameters = new ArrayList<>();

		    if (bb != null) {
		        if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
		            conditions.add("qpl.acadid = ?");
		            parameters.add(bb.getAcadid());
		        }
		                                    
		        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
		            conditions.add("qpl.depid = ?"); 
		            parameters.add(bb.getDepid()); 
		        }
		        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
		            conditions.add("qpl.qureid = ?"); 
		            parameters.add(bb.getQureid()); 
		        }
		        if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
		            conditions.add("v.vdrid = ?"); 
		            parameters.add(bb.getVdrid()); 
		        }
		    }

		    if (!conditions.isEmpty()) {
		        sqlBuilder.append(" where ").append(String.join(" and ", conditions));
		    }
		    
		    

		    try {
		        ps = con.prepareStatement(sqlBuilder.toString());

		        for (int i = 0; i < parameters.size(); i++) {
		            ps.setObject(i + 1, parameters.get(i));
		        }
		        
		        rs = ps.executeQuery();
		        while (rs.next()) {
		            PLComparisonBean currentBb = new PLComparisonBean();
		            
		            // 2. Fixed column mappings: Use alias or plain column name, NOT table prefixes
		            currentBb.setQureid(rs.getString("qureid"));
		            currentBb.setVdrid(rs.getString("v.vdrid"));
		            currentBb.setQuotationno(rs.getString("quoteno"));
		            currentBb.setQplid(rs.getString("qplid"));
		            currentBb.setBusinessname(rs.getString("businessname"));
		            currentBb.setBuilogo(rs.getString("v.builogo"));   
		            currentBb.setGstno(rs.getString("v.gstno"));
		            currentBb.setContperconta(rs.getString("v.contperconta"));
		            baseClasses.add(currentBb);
		        }
		        
		    } catch (SQLException e) {
		        log.error("Error retrieving vendor's Price list details: " + e.getMessage());
		    } finally {
		        close(rs);
		        close(ps);
		    }
		    return baseClasses;
		}

	 public PLComparisonBean getAttachDetails(
	            Connection con,
	            PLComparisonBean bb) {
		 
		 PLComparisonBean bean = null;
	        PreparedStatement ps = null;
	        ResultSet rs = null;
	        
	        String sql =
	                "SELECT qplid from quotepricelistfile "
	              + "WHERE qplid=? ";
	        
	        try {
	            ps = con.prepareStatement(sql);
	        
	            ps.setString(1, bb.getQplid());
	           
	           	            
	            rs = ps.executeQuery();
	            if (rs.next()) {
	                bean = new PLComparisonBean();
	                bean.setQplid(rs.getString("qplid"));
	               }
	        } catch (Exception e) {
	            e.printStackTrace();
	        } finally {
	            close(rs);
	            close(ps);
	        }
	        return bean;
	    }
	 
	 public PLComparisonBean createFileAttach(Connection con, PLComparisonBean bb) throws SQLException {

		    PLComparisonBean createdBean = null;

		    PreparedStatement ps = null;
		    ResultSet rs = null;

		    String sql =
		            "insert into quotepricelistfile("
		            + "qplid,attachment,createdat,username,status)"
		            + " values(?,?,now(),?,?)";

		    try {

		        log.info("PLComparisonDao : Insert started");

		        ps = con.prepareStatement(
		                sql,
		                Statement.RETURN_GENERATED_KEYS);

		        ps.setString(1, bb.getQplid());
		        ps.setString(2, bb.getFilename());
		        ps.setString(3, bb.getUsername());
		        ps.setString(4, bb.getStatus());
		        
		        int rows = ps.executeUpdate();

		        if (rows > 0) {

		            createdBean = bb;

		            rs = ps.getGeneratedKeys();
		            if (rs.next()) {
		                createdBean.setQplid(rs.getString(1));
		                log.info("Generated QPLID : {}",
		                        createdBean.getQplfid());
		            }
		        }
		    } catch (SQLException e) {
		        log.error("Exception in PLComfile attachment.create()", e);
		        throw e;
		    } finally {
		        close(rs);
		        close(ps);

		        log.info("PLComparisonDao : Insert completed");
		    }
		    return createdBean;
		}
	 
	 public List<PLComparisonBean> getPriceListbasedFileAttachment(Connection con, PLComparisonBean bb) {

		    PreparedStatement ps = null;
		    ResultSet rs = null;
		    List<PLComparisonBean> baseClasses = new ArrayList<>();
		    StringBuilder sqlBuilder = new StringBuilder(
		            "SELECT " +
		            "qpl.qplid, " +
		            "v.businessname,qr.quotationno,qpl.qureid,qpl.datevalue, " +
		            "v.gstno, " +
		            "v.builogo, " +
		            "v.contperconta, " +
		            "qpf.qplfid, " +
		            "qpf.attachment, " +
		            "qpf.createdat, " +
		            "qpf.username, " +
		            "qpf.status " +
		            "FROM quotepricelistfile qpf " +
		            "LEFT JOIN quotepricelist qpl ON qpf.qplid = qpl.qplid "+
		            "INNER JOIN vendorprofile v ON v.vdrid = qpl.vdrid " +
		            "INNER JOIN quotationregister qr ON qr.qureid = qpl.qureid " 
		    );
		    List<String> conditions = new ArrayList<>();
		    List<Object> parameters = new ArrayList<>();
		    if (bb != null) {

		        if (bb.getAcadid() != null && !bb.getAcadid().trim().isEmpty()) {
		            conditions.add(" qpl.acadid = ? ");
		            parameters.add(bb.getAcadid());
		        }

		        if (bb.getDepid() != null && !bb.getDepid().trim().isEmpty()) {
		            conditions.add(" qpl.depid = ? ");
		            parameters.add(bb.getDepid());
		        }

		        if (bb.getQureid() != null && !bb.getQureid().trim().isEmpty()) {
		            conditions.add(" qpl.qureid = ? ");
		            parameters.add(bb.getQureid());
		        }
		       if(bb.getQplfid()!=null && !bb.getQplfid().trim().isEmpty()) {
		    	   conditions.add(" qpf.qplfid=? ");
		    	   parameters.add(bb.getQplfid());
		       }
		    }

		    if (!conditions.isEmpty()) {
		        sqlBuilder.append(" WHERE ");
		        sqlBuilder.append(String.join(" AND ", conditions));
		    }

		    sqlBuilder.append(" ORDER BY qpl.qplid DESC");

		    try {

		        ps = con.prepareStatement(sqlBuilder.toString());

		        for (int i = 0; i < parameters.size(); i++) {
		            ps.setObject(i + 1, parameters.get(i));
		        }

		        rs = ps.executeQuery();

		        while (rs.next()) {

		            PLComparisonBean currentBb = new PLComparisonBean();
		            // Quotation Details
		            currentBb.setQplid(rs.getString("qpl.qplid"));
		            currentBb.setQureid(rs.getString("qpl.qureid"));
		            currentBb.setQuotationno(rs.getString("qr.quotationno"));
		            // Vendor Details
		            currentBb.setBusinessname(rs.getString("v.businessname"));
		            currentBb.setGstno(rs.getString("v.gstno"));
		            currentBb.setBuilogo(rs.getString("v.builogo"));
		            currentBb.setContperconta(rs.getString("v.contperconta"));
		            // Attachment Details
		            currentBb.setQplfid(rs.getString("qpf.qplfid"));
		            currentBb.setFilename(rs.getString("qpf.attachment"));
		            currentBb.setCreatedat(rs.getString("qpf.createdat"));
		            currentBb.setUsername(rs.getString("qpf.username"));
		            currentBb.setStatus(rs.getString("qpf.status"));
		            currentBb.setDatevalue(rs.getString("qpl.datevalue"));
		            baseClasses.add(currentBb);
		        }
		    } catch (SQLException e) {
		        log.error("Error retrieving price list attachment details", e);
		    } finally {
		        close(rs);
		        close(ps);
		    }
		    return baseClasses;
		}
	 public boolean updateQuotePricelistDetails(Connection con,
			 PLComparisonBean beanValue) {
	        PreparedStatement ps = null;
	        try {
	            String updateQuery = "UPDATE quotepricelistfile SET "
	                    + "attachment = ?, "
	                    + "createdat = now() "
	                    + "WHERE qplfid = ?";
	            ps = con.prepareStatement(updateQuery);
	            ps.setString(1, beanValue.getFilename());
	            ps.setString(2, beanValue.getQplfid());
	            int count = ps.executeUpdate();
	            if (count > 0) {
	                log.info("Vendor Pricelist updated successfully. QPLFID: {}", beanValue.getQplfid());
	                return true;
	            } else {
	                log.warn("No Vendor Pricelist found for QPLFID: {}", beanValue.getQplfid());
	                return false;
	            }
	        } catch (Exception e) {
	            log.error("Error updating Vendor Pricelist. QPLFID: {}", beanValue.getQplfid(), e);
	            return false;
	        } finally {
	            close(ps);
	        }
	    }
	 
	 public List<PLComparisonBean> getVdrBasPricLstQuoteInfoDetls(Connection con, PLComparisonBean bb) {

		    PreparedStatement ps = null;
		    ResultSet rs = null;
		    List<PLComparisonBean> list = new ArrayList<>();

		    StringBuilder sqlBuilder = new StringBuilder(
		            "SELECT " +
		            "qp.qupre, " +
		            "gi.genitem, " +
		            "qpl.totalquantity, " +
		            "qpl.mrpvalue, " +
		            "qpl.discount, " +
		            "qpl.finalamount, " +
		            "qpl.totalamount, " +
		            "qplf.qplfid, " +
		            "qplf.qplid, " +
		            "qplf.attachment, " +
		            "props.item_properties " +
		            "FROM quotepricelist qpl " +
		            "left JOIN quotepricelistfile qplf ON qpl.qplid = qplf.qplid " +
		            "INNER JOIN quotepreparation qp ON qpl.qupre = qp.qupre " +
		            "inner join vendorprofile v on v.vdrid = qpl.vdrid "+
		            "INNER JOIN genericitem gi ON qp.genitemid = gi.genitemid " +
		            "LEFT JOIN ( " +
		            "    SELECT qupre, " +
		            "           GROUP_CONCAT(propvalue ORDER BY gitpid SEPARATOR ', ') AS item_properties " +
		            "    FROM quoteprepitemprop " +
		            "    GROUP BY qupre " +
		            ") props ON qp.qupre = props.qupre "
		    );

		    List<String> conditions = new ArrayList<>();
		    List<Object> parameters = new ArrayList<>();

		    if (bb != null) {

		        if (bb.getAcadid() != null && !bb.getAcadid().trim().isEmpty()) {
		            conditions.add("qpl.acadid = ?");
		            parameters.add(bb.getAcadid());
		        }

		        if (bb.getDepid() != null && !bb.getDepid().trim().isEmpty()) {
		            conditions.add("qpl.depid = ?");
		            parameters.add(bb.getDepid());
		        }

		        if (bb.getQureid() != null && !bb.getQureid().trim().isEmpty()) {
		            conditions.add("qpl.qureid = ?");
		            parameters.add(bb.getQureid());
		        }

		        if (bb.getQplid() != null && !bb.getQplid().trim().isEmpty()) {
		            conditions.add("qpl.qplid = ?");
		            parameters.add(bb.getQplid());
		        }

		        if (bb.getQplfid() != null && !bb.getQplfid().trim().isEmpty()) {
		            conditions.add("qplf.qplfid = ?");
		            parameters.add(bb.getQplfid());
		        }

		        if (bb.getQupre() != null && !bb.getQupre().trim().isEmpty()) {
		            conditions.add("qp.qupre = ?");
		            parameters.add(bb.getQupre());
		        }
		        if (bb.getVdrid() != null && !bb.getVdrid().trim().isEmpty()) {
		            conditions.add("qpl.vdrid = ?");
		            parameters.add(bb.getVdrid());
		        }
		    }

		    if (!conditions.isEmpty()) {
		        sqlBuilder.append(" WHERE ");
		        sqlBuilder.append(String.join(" AND ", conditions));
		    }

		    sqlBuilder.append(" ORDER BY qp.qupre");

		    try {

		        ps = con.prepareStatement(sqlBuilder.toString());

		        for (int i = 0; i < parameters.size(); i++) {
		            ps.setObject(i + 1, parameters.get(i));
		        }

		        rs = ps.executeQuery();

		        while (rs.next()) {

		            PLComparisonBean bean = new PLComparisonBean();

		            bean.setQupre(rs.getString("qupre"));
		            bean.setGenitemname(rs.getString("genitem"));
		            bean.setGenitemproperty(rs.getString("item_properties"));

		            bean.setVdrtotqty(rs.getString("totalquantity"));
		            bean.setVdrmrp(rs.getString("mrpvalue"));
		            bean.setVdrdiscount(rs.getString("discount"));
		            bean.setVdrfinamt(rs.getString("finalamount"));
		            bean.setVdrtotamt(rs.getString("totalamount"));

		            bean.setFilename(rs.getString("attachment"));
		            bean.setQplfid(rs.getString("qplfid"));
		            bean.setQplid(rs.getString("qplid"));

		            list.add(bean);
		        }

		    } catch (SQLException e) {
		        log.error("Error retrieving vendor price list quote details", e);
		    } finally {
		        close(rs);
		        close(ps);
		    }

		    return list;
		}
	 
	 public boolean deleteQuotePriceList(Connection con, String qplid) {

		    PreparedStatement psFile = null;
		    PreparedStatement psMain = null;

		    boolean deletionSuccessful = false;

		    try {

		        if (qplid == null || qplid.trim().isEmpty()) {
		            log.warn("DAO: qplid is null or empty.");
		            return false;
		        }


		        // Delete attachment records (if available)
		        String fileSql = "DELETE FROM quotepricelistfile WHERE qplid = ?";

		        psFile = con.prepareStatement(fileSql);
		        psFile.setString(1, qplid);
		        int fileRows = psFile.executeUpdate();

		        log.info("Deleted " + fileRows + " file record(s) for qplid: " + qplid);



		        // Delete quote price list record
		        String mainSql = "DELETE FROM quotepricelist WHERE qplid = ?";

		        psMain = con.prepareStatement(mainSql);
		        psMain.setString(1, qplid);

		        int mainRows = psMain.executeUpdate();


		        if (mainRows > 0) {

		            deletionSuccessful = true;
		            log.info("Successfully deleted Quote Price List qplid: " + qplid);

		        } else {

		            log.warn("No Quote Price List found for qplid: " + qplid);

		        }


		    } catch (SQLException e) {

		        log.error("Error deleting Quote Price List qplid: " + qplid, e);

		    } finally {

		        close(psFile);
		        close(psMain);
		    }


		    return deletionSuccessful;
		}
	 
}
