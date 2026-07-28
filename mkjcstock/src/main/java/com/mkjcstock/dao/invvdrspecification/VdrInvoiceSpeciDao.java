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

public class VdrInvoiceSpeciDao extends BaseDAO  {

	final static Logger log = LogManager.getLogger(VdrInvoiceSpeciDao.class);

	public List<InvoiceSerialNoBean> createVdrInvoicePreparationBatch(Connection con, List<InvoiceSerialNoBean> beanList) throws SQLException {
		String invid = "";
	    List<InvoiceSerialNoBean> processedBeans = new ArrayList<>();
	    PreparedStatement ps = null;
	    PreparedStatement ps1 = null;
	    ResultSet rs = null;

	    String sql = "SELECT invid FROM vdrinvitemproperties "
	            + "WHERE qureid=? AND genitemid=? "
	            + "AND acadid=? AND depid=? AND vdrid=? LIMIT 1";

	    String sql1 = "insert into vdrinvitemproperties(invid,qureid,genitemid,qupripid,"
	    		+ "gitpid,propvalue,username,description,status,createdat) "
	            + "values(?,?,?,?,?,?,?,?,?,now())";
	    try {
	        log.info("InvoiceDao : Preparation Batch Insert Started");
        
	        InvoiceSerialNoBean masterBean = beanList.get(0);

	        ps = con.prepareStatement(sql);
	        ps.setString(1, masterBean.getQureid());
	        ps.setString(2, masterBean.getGenitemid());
	        ps.setString(3, masterBean.getAcadid());
	        ps.setString(4, masterBean.getDepid());
	        ps.setString(5, masterBean.getVdrid());
	               
	      rs = ps.executeQuery();
                if (rs.next()) {
	            	invid = rs.getString(1);
	            	System.out.println("I got Invid: "+invid);
	                log.info("Generated invid : {}", invid);
	            }
	            close(rs);
	            rs = null;
	            // Insert Child Records
	            ps1 = con.prepareStatement(sql1);
                  
	            
	            for (InvoiceSerialNoBean bb : beanList) {

	                ps1.setString(1, invid);
	                ps1.setString(2, bb.getQureid());
	                ps1.setString(3, bb.getGenitemid());
	                ps1.setString(4, bb.getQupripid());
	                ps1.setString(5, bb.getGitpid());
	                ps1.setString(6, bb.getPropvalue());
	                ps1.setString(7, bb.getUsername());
	                ps1.setString(8, bb.getDescription());
	                ps1.setString(9, bb.getStatus());
	               
	                int childRows = ps1.executeUpdate();

	                if (childRows > 0) {
	                    InvoiceSerialNoBean createdBean = bb;
	                    createdBean.setInvitpropid(invid);
	                    processedBeans.add(createdBean);
	                }

	                ps1.clearParameters();
	            }
	        

	    } catch (SQLException e) {
	        log.error("Exception in createPreparationBatch()", e);
	        throw e;
	    } finally {
	        close(rs);
	        close(ps);
	        close(ps1);
	        log.info("InvoiceDao : Preparation Batch Insert Completed");
	    }

	    return processedBeans;
	}
	
	
	public InvoiceBean getInvoiceIncreNo(Connection con, InvoiceBean bb) {
	    PreparedStatement ps = null;
	    PreparedStatement ps1 = null;
	    ResultSet rs = null;
	    ResultSet rs1 = null;

	    InvoiceBean resultBean = new InvoiceBean();

	    // Get Department Details
	    StringBuilder sqlBuilder = new StringBuilder(
	            "SELECT depcode, departmentname FROM departmenttype");

	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();

	    if (bb != null) {
	        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	            conditions.add("depid = ?");
	            parameters.add(bb.getDepid());
	        }
	    }

	    if (!conditions.isEmpty()) {
	        sqlBuilder.append(" WHERE ")
	                  .append(String.join(" AND ", conditions));
	    }

	    try {
	        ps = con.prepareStatement(sqlBuilder.toString());

	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }

	        rs = ps.executeQuery();

	        if (rs.next()) {

	            String depCode = rs.getString("depcode");
	            String depName = rs.getString("departmentname");

	            resultBean.setDepcode(depCode);
	            resultBean.setDepartmenttype(depName);

	            String prefix = depCode + "INV";

	            String quoteSql =
	                    "SELECT invoiceno " +
	                    "FROM invfileattach " +
	                    "WHERE invoiceno LIKE ? " +
	                    "ORDER BY CAST(SUBSTRING(invoiceno, LENGTH(?) + 1) AS UNSIGNED) DESC " +
	                    "LIMIT 1";

	            ps1 = con.prepareStatement(quoteSql);
	            ps1.setString(1, prefix + "%");
	            ps1.setString(2, prefix);

	            rs1 = ps1.executeQuery();

	            if (rs1.next()) {
	                String lastCode = rs1.getString("invoiceno");
	                String numberPart = lastCode.substring(prefix.length());

	                int number;
	                try {
	                    number = Integer.parseInt(numberPart) + 1;
	                } catch (NumberFormatException e) {
	                    number = 1;
	                }

	                resultBean.setInvoiceno(prefix + number);
	            } else {
	                resultBean.setInvoiceno(prefix + "1");
	            }
	        }

	    } catch (SQLException e) {
	        log.error("Error retrieving invoice increment number: " + e.getMessage());
	    } finally {
	        close(rs1);
	        close(ps1);
	        close(rs);
	        close(ps);
	    }

	    return resultBean;
	}
	
	public InvoiceBean createFileAttach(Connection con, InvoiceBean bb) throws SQLException {
		InvoiceBean createdBean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "insert into invfileattach(acadid,depid,qureid,"
				+ "vdrid,invoiceno,filename,createdat,username,status)"
				+ " values(?,?,?,?,?,?,now(),?,?)";
		try {
			log.info("InvoiceDao : Insert started");
			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, bb.getAcadid());
			ps.setString(2, bb.getDepid());
			ps.setString(3, bb.getQureid());
			ps.setString(4, bb.getVdrid());
			ps.setString(5, bb.getInvoiceno());
			ps.setString(6, bb.getFilename());
			ps.setString(7, bb.getUsername());
			ps.setString(8, bb.getStatus());
			int rows = ps.executeUpdate();
			if (rows > 0) {
				createdBean = bb;
				rs = ps.getGeneratedKeys();
				if (rs.next()) {
					createdBean.setInvfaid(rs.getString(1));
					log.info("Generated Invfaid : {}", createdBean.getInvfaid());
				}
			}
		} catch (SQLException e) {
			log.error("Exception in Invfaid attachment. create()", e);
			throw e;
		} finally {
			close(rs);
			close(ps);
			log.info("InvoiceDao : Insert completed");
		}
		return createdBean;
	}
	
	public InvoiceBean getAttachDetails(Connection con, InvoiceBean bb) {
		InvoiceBean bean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "SELECT invfaid from invfileattach WHERE acadid=? and depid=? and qureid=? and vdrid=? ";
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, bb.getAcadid());
			ps.setString(2, bb.getDepid());
			ps.setString(3, bb.getQureid());
			ps.setString(4, bb.getVdrid());
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = new InvoiceBean();
				bean.setInvfaid(rs.getString("invfaid"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			close(rs);
			close(ps);
		}
		return bean;
	}
	
	public List<InvoiceBean> getIdBasedInvoiceDetails(Connection con, InvoiceBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<InvoiceBean> baseClasses = new ArrayList<>();

		// 1. Rewrite using an internal aggregated subquery to enforce 1 row per qureid
		StringBuilder sqlBuilder = new StringBuilder(
				"SELECT invfaid,invoiceno,filename from invfileattach");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();

		if (bb != null) {
			
			if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
				conditions.add("acadid = ?");
				parameters.add(bb.getAcadid());
			}
			if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
				conditions.add("depid = ?");
				parameters.add(bb.getDepid());
			}
			if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
				conditions.add("qureid = ?");
				parameters.add(bb.getQureid());
			}
			if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
				conditions.add("vdrid = ?");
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
				InvoiceBean currentBb = new InvoiceBean();
				currentBb.setFilename(rs.getString("filename"));
				currentBb.setInvoiceno(rs.getString("invoiceno"));
				currentBb.setInvfaid(rs.getString("invfaid"));
				baseClasses.add(currentBb);
			}
		} catch (SQLException e) {
			log.error("Error retrieving invoice attachment Details: " + e.getMessage());
		} finally {
			close(rs);
			close(ps);
		}
		return baseClasses;
	}
		
	public List<InvoiceBean> getInvoiceFileDetails(Connection con, InvoiceBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<InvoiceBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
				"SELECT vp.businessname,ifa.invfaid,ifa.invoiceno,ifa.filename,ifa.username from invfileattach as ifa "
				+ "inner join vendorprofile as vp on vp.vdrid=ifa.vdrid ");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
				conditions.add("ifa.acadid = ?");
				parameters.add(bb.getAcadid());
			}
			if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
				conditions.add("ifa.depid = ?");
				parameters.add(bb.getDepid());
			}
			if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
				conditions.add("ifa.qureid = ?");
				parameters.add(bb.getQureid());
			}
			if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
				conditions.add("ifa.vdrid = ?");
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
				InvoiceBean currentBb = new InvoiceBean();
				currentBb.setFilename(rs.getString("ifa.filename"));
				currentBb.setInvoiceno(rs.getString("ifa.invoiceno"));
				currentBb.setInvfaid(rs.getString("ifa.invfaid"));
				currentBb.setUsername(rs.getString("ifa.username"));
				currentBb.setBusinessname(rs.getString("vp.businessname"));
				baseClasses.add(currentBb);
			}
		} catch (SQLException e) {
			log.error("Error retrieving invoice attachment Details: " + e.getMessage());
		} finally {
			close(rs);
			close(ps);
		}
		return baseClasses;
	}
	
	public List<InvoiceBean> getInvoiceFileDetilwithDescription(Connection con, InvoiceBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<InvoiceBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
				"SELECT vp.businessname,ifa.invfaid,ifa.invoiceno,qr.quotationno,"
				+ "qr.totalamount,dt.depid,dt.depcode,dt.departmentname,vp.builogo,"
				+ "ifa.filename,ifa.username,ifa.createdat,"
				+ "a.acadid,a.academicyear from invfileattach as ifa "
				+ "inner join vendorprofile as vp on vp.vdrid=ifa.vdrid "
				+ "inner join quotationregister as qr on qr.qureid=ifa.qureid "
				+ "inner join academicyear as a on a.acadid=ifa.acadid "
				+ "inner join departmenttype as dt on dt.depid=ifa.depid ");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
				conditions.add("ifa.acadid = ?");
				parameters.add(bb.getAcadid());
			}
			if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
				conditions.add("ifa.depid = ?");
				parameters.add(bb.getDepid());
			}
			if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
				conditions.add("ifa.qureid = ?");
				parameters.add(bb.getQureid());
			}
			if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
				conditions.add("ifa.vdrid = ?");
				parameters.add(bb.getVdrid());
			}
			if (bb.getInvfaid() != null && !bb.getInvfaid().isEmpty()) {
				conditions.add("ifa.invfaid = ?");
				parameters.add(bb.getInvfaid());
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
				InvoiceBean currentBb = new InvoiceBean();
				currentBb.setFilename(rs.getString("ifa.filename"));
				currentBb.setInvoiceno(rs.getString("ifa.invoiceno"));
				currentBb.setInvfaid(rs.getString("ifa.invfaid"));
				currentBb.setUsername(rs.getString("ifa.username"));
				currentBb.setBuilogo(rs.getString("vp.builogo"));
				currentBb.setBusinessname(rs.getString("vp.businessname"));
				currentBb.setQuotationno(rs.getString("qr.quotationno"));
				currentBb.setAcadid(rs.getString("a.acadid"));
				currentBb.setAcademicyear(rs.getString("a.academicyear"));
				currentBb.setDepid(rs.getString("dt.depid"));
				currentBb.setDepcode(rs.getString("dt.depcode"));
				currentBb.setDepartmenttype(rs.getString("dt.departmentname"));
				currentBb.setCreatedat(rs.getString("ifa.createdat"));
				currentBb.setUsername(rs.getString("ifa.username"));
				baseClasses.add(currentBb);
			}
		} catch (SQLException e) {
			log.error("Error retrieving invoice attachment Details: " + e.getMessage());
		} finally {
			close(rs);
			close(ps);
		}
		return baseClasses;
	}
	
	public List<InvoiceBean> getInvoiceFileDetilQureidBased(Connection con, InvoiceBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<InvoiceBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
				"SELECT vp.businessname,vp.vdrid,ifa.invfaid,ifa.invoiceno,qr.quotationno,"
				+ "qr.totalamount,dt.depid,dt.depcode,dt.departmentname,vp.builogo,"
				+ "ifa.filename,ifa.username,ifa.createdat,"
				+ "a.acadid,a.academicyear from invfileattach as ifa "
				+ "inner join vendorprofile as vp on vp.vdrid=ifa.vdrid "
				+ "inner join quotationregister as qr on qr.qureid=ifa.qureid "
				+ "inner join academicyear as a on a.acadid=ifa.acadid "
				+ "inner join departmenttype as dt on dt.depid=ifa.depid ");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
				conditions.add("ifa.qureid = ?");
				parameters.add(bb.getQureid());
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
				InvoiceBean currentBb = new InvoiceBean();
				currentBb.setFilename(rs.getString("ifa.filename"));
				currentBb.setInvoiceno(rs.getString("ifa.invoiceno"));
				currentBb.setInvfaid(rs.getString("ifa.invfaid"));
				currentBb.setUsername(rs.getString("ifa.username"));
				currentBb.setBuilogo(rs.getString("vp.builogo"));
				currentBb.setBusinessname(rs.getString("vp.businessname"));
				currentBb.setQuotationno(rs.getString("qr.quotationno"));
				currentBb.setAcadid(rs.getString("a.acadid"));
				currentBb.setAcademicyear(rs.getString("a.academicyear"));
				currentBb.setDepid(rs.getString("dt.depid"));
				currentBb.setDepcode(rs.getString("dt.depcode"));
				currentBb.setDepartmenttype(rs.getString("dt.departmentname"));
				currentBb.setCreatedat(rs.getString("ifa.createdat"));
				currentBb.setUsername(rs.getString("ifa.username"));
				currentBb.setVdrid(rs.getString("vp.vdrid"));
				baseClasses.add(currentBb);
			}
		} catch (SQLException e) {
			log.error("Error retrieving invoice attachment Details: " + e.getMessage());
		} finally {
			close(rs);
			close(ps);
		}
		return baseClasses;
	}
	public boolean updateInvoiceDetails(Connection con, InvoiceBean beanValue) {
		PreparedStatement ps = null;
		try {
			String updateQuery = "UPDATE invfileattach SET filename = ?,createdat = now() "
					+ "WHERE invfaid = ?";
			ps = con.prepareStatement(updateQuery);
			ps.setString(1, beanValue.getFilename());
			ps.setString(2, beanValue.getInvfaid());
			int count = ps.executeUpdate();
			if (count > 0) {
				log.info("Vendor Invoice updated successfully. invfaid: {}", beanValue.getInvfaid());
				return true;
			} else {
				log.warn("No Vendor Invoice found for invfaid: {}", beanValue.getInvfaid());
				return false;
			}
		} catch (Exception e) {
			log.error("Error updating Vendor Invoice. invfaid: {}", beanValue.getInvfaid(), e);
			return false;
		} finally {
			close(ps);
		}
	}
	
	public boolean updateNullInvoiceDetails(Connection con, InvoiceBean beanValue) {
		PreparedStatement ps = null;
		try {
			String updateQuery = "UPDATE invfileattach SET filename = null WHERE invfaid = ?";
			ps = con.prepareStatement(updateQuery);
			ps.setString(1, beanValue.getInvfaid());
			int count = ps.executeUpdate();
			if (count > 0) {
				log.info("Vendor Invoice updated successfully. invfaid: {}", beanValue.getInvfaid());
				return true;
			} else {
				log.warn("No Vendor Invoice found for invfaid: {}", beanValue.getInvfaid());
				return false;
			}
		} catch (Exception e) {
			log.error("Error updating Vendor Invoice. invfaid: {}", beanValue.getInvfaid(), e);
			return false;
		} finally {
			close(ps);
		}
	}
	
	public InvoiceBean addDetailedInvoiceDetails(Connection con, InvoiceBean bb) throws SQLException {
		InvoiceBean createdBean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "insert into invoicedetails(acadid,depid,qureid,genitemid,"
				+ "vdrid,invfaid,gstid,rate,hsnid,quantity,unit,discount,totalamount,gstrate,username,description,status,createdat,igst)"
				+ " values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?)";
		try {
			log.info("InvoiceDao : Insert started");
			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, bb.getAcadid());
			ps.setString(2, bb.getDepid());
			ps.setString(3, bb.getQureid());
			ps.setString(4, bb.getGenitemid());
			ps.setString(5, bb.getVdrid());
			ps.setString(6, bb.getInvfaid());
			ps.setString(7, bb.getGstid());
			ps.setString(8, bb.getInvrate());
			ps.setString(9, bb.getHsnid());
			ps.setString(10, bb.getInvqty());
			ps.setString(11, bb.getInvunit());
			ps.setString(12, bb.getInvdiscount());
			ps.setString(13, bb.getInvamount());
			ps.setString(14, bb.getGstrate());
			ps.setString(15, bb.getUsername());
			ps.setString(16, bb.getDescription());
			ps.setString(17, bb.getStatus());
			ps.setString(18, bb.getIgstpercentage());
			int rows = ps.executeUpdate();
			if (rows > 0) {
				createdBean = bb;
				rs = ps.getGeneratedKeys();
				if (rs.next()) {
					createdBean.setInvid(rs.getString(1));
					log.info("Generated Invid : {}", createdBean.getInvid());
				}
			}
		} catch (SQLException e) {
			log.error("Exception in Invfaid attachment. create()", e);
			throw e;
		} finally {
			close(rs);
			close(ps);
			log.info("InvoiceDao : Insert completed");
		}
		return createdBean;
	}
	
	public InvoiceBean getVendorInvoiceFileDetails(Connection con, InvoiceBean bb) {
		InvoiceBean bean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "SELECT invid from invoicedetails WHERE acadid=? and depid=? and "
				+ "qureid=? and vdrid=? and genitemid=?";
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, bb.getAcadid());
			ps.setString(2, bb.getDepid());
			ps.setString(3, bb.getQureid());
			ps.setString(4, bb.getVdrid());
			ps.setString(5, bb.getGenitemid());
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = new InvoiceBean();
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
	
	public InvoiceBean getItemHSNDetails(Connection con, InvoiceBean bb) {

	    InvoiceBean bean = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    String sql = "SELECT hsnid FROM hsndetails WHERE genitemid=? AND hsncode=?";

	    try {

	        ps = con.prepareStatement(sql);
	        ps.setString(1, bb.getGenitemid());
	        ps.setString(2, bb.getInvhsn());   

	        rs = ps.executeQuery();

	        if (rs.next()) {
	            bean = new InvoiceBean();
	            bean.setHsnid(rs.getString("hsnid"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        close(rs);
	        close(ps);
	    }

	    return bean;
	}
		
	public InvoiceBean addGenItemHSNDetails(Connection con, InvoiceBean bb) throws SQLException {
		System.out.println("Enter on hsn details add ");
		InvoiceBean createdBean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "insert into hsndetails(genitemid,hsncode,username,description,status,createdat)"
				+ " values(?,?,?,?,?,now())";
		try {
			log.info("InvoiceDao : HSN Insert started");
			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, bb.getGenitemid());
			ps.setString(2, bb.getInvhsn());
			ps.setString(3, bb.getUsername());
			ps.setString(4, bb.getDescription());
			ps.setString(5, bb.getStatus());
			int rows = ps.executeUpdate();
			if (rows > 0) {
				createdBean = bb;
				rs = ps.getGeneratedKeys();
				if (rs.next()) {
					createdBean.setHsnid(rs.getString(1));
					log.info("Generated hsnid : {}", createdBean.getHsnid());
					System.out.println("already attached HSN id is: "+createdBean.getHsnid());
					}
			}
		} catch (SQLException e) {
			log.error("Exception in Invfaid attachment. create()", e);
			throw e;
		} finally {
			close(rs);
			close(ps);
			log.info("InvoiceDao : Insert completed");
		}
		return createdBean;
	}
	
	public InvoiceBean getItemGSTRateDetails(Connection con, InvoiceBean bb) {
		InvoiceBean bean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "SELECT gstid from gstdetails WHERE genitemid=? and gstpercentage=?";
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, bb.getGenitemid());
			ps.setString(2, bb.getGstpercentage());
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = new InvoiceBean();
				bean.setGstid(rs.getString("gstid"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			close(rs);
			close(ps);
		}
		return bean;
	}
	
	public InvoiceBean addGenGSTRateDetails(Connection con, InvoiceBean bb) throws SQLException {
		InvoiceBean createdBean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "insert into gstdetails(genitemid,gstpercentage,username,description,status,createdat)"
				+ " values(?,?,?,?,?,now())";
		try {
			log.info("InvoiceDao : GST Percentage Insertion started");
			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, bb.getGenitemid());
			ps.setString(2, bb.getGstpercentage());
			ps.setString(3, bb.getUsername());
			ps.setString(4, bb.getDescription());
			ps.setString(5, bb.getStatus());
			int rows = ps.executeUpdate();
			if (rows > 0) {
				createdBean = bb;
				rs = ps.getGeneratedKeys();
				if (rs.next()) {
					createdBean.setGstid(rs.getString(1));
					log.info("Generated gstid : {}", createdBean.getHsnid());
					}
			}
		} catch (SQLException e) {
			log.error("Exception in gstid attachment. create()", e);
			throw e;
		} finally {
			close(rs);
			close(ps);
			log.info("InvoiceDao : GST Percentage Insertion completed");
		}
		return createdBean;
	}
	
	}