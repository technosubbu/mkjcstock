package com.mkjcstock.dao.invoice;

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
import com.mkjcstock.dao.connection.basedao.BaseDAO;
import com.mkjcstock.utility.date.dateconversion.DateConverter;

public class InvoiceDao extends BaseDAO  {
	final static Logger log = LogManager.getLogger(InvoiceDao.class);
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
				+ "vdrid,invfaid,gstid,rate,hsnid,quantity,remqty,unit,discount,totalamount,gstrate,username,description,status,createdat,igst)"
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
			ps.setString(11, bb.getInvqty());
			ps.setString(12, bb.getInvunit());
			ps.setString(13, bb.getInvdiscount());
			ps.setString(14, bb.getInvamount());
			ps.setString(15, bb.getGstrate());
			ps.setString(16, bb.getUsername());
			ps.setString(17, bb.getDescription());
			ps.setString(18, bb.getStatus());
			ps.setString(19, bb.getIgstpercentage());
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
	
	public InvoiceBean addDetailedItemSpecInvoiceDetails(Connection con, InvoiceBean bb) throws SQLException {
		InvoiceBean createdBean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "insert into itemspecinvoicedetails(acadid,depid,qureid,genitemid,"
				+ "vdrid,invfaid,rate,quantity,unit,discount,totalamount,gstrate,"
				+ "username,description,status,createdat,igst,gitpid,qupripid,invitpropid,invid)"
				+ " values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?)";
		try {
			log.info("InvoiceDao : Insert started");
			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, bb.getAcadid());
			ps.setString(2, bb.getDepid());
			ps.setString(3, bb.getQureid());
			ps.setString(4, bb.getGenitemid());
			ps.setString(5, bb.getVdrid());
			ps.setString(6, bb.getInvfaid());
			ps.setString(7, bb.getInvrate());
			ps.setString(8, bb.getInvqty());
			ps.setString(9, bb.getInvunit());
			ps.setString(10, bb.getInvdiscount());
			ps.setString(11, bb.getInvamount());
			ps.setString(12, bb.getGstpercentage());
			ps.setString(13, bb.getUsername());
			ps.setString(14, bb.getDescription());
			ps.setString(15, bb.getStatus());
			ps.setString(16, bb.getIgstpercentage());
			ps.setString(17, bb.getGitpid());
			ps.setString(18, bb.getQupripid());
			ps.setString(19, bb.getInvitpropid());
			ps.setString(20, bb.getInvid());
			
			int rows = ps.executeUpdate();
				if (rows > 0) {
					createdBean = bb;
					rs = ps.getGeneratedKeys();
				if (rs.next()) {
					createdBean.setItspecinvid(rs.getString(1));
					log.info("Generated Itspecinvid : {}", createdBean.getItspecinvid());
				}
			}
		} catch (SQLException e) {
			log.error("Exception in Itspecinvid attachment. create()", e);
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
		String sql = "select invid from invoicedetails where acadid=? and depid=? and "
				+ "qureid=? and vdrid=? and genitemid=? and invfaid=?";
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, bb.getAcadid());
			ps.setString(2, bb.getDepid());
			ps.setString(3, bb.getQureid());
			ps.setString(4, bb.getVdrid());
			ps.setString(5, bb.getGenitemid());
			ps.setString(6, bb.getInvfaid());
			rs = ps.executeQuery();
			
			if (rs.next()) {
				bean = new InvoiceBean();
				bean.setInvid(rs.getString("invid"));
				System.out.println("this is dao invid "+bean.getInvid());
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			close(rs);
			close(ps);
		}
		return bean;
	}
	
	public InvoiceBean getInvoiceIdDetails(Connection con, InvoiceBean bb) {
		
		InvoiceBean bean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "SELECT invid from invoicedetails WHERE acadid=? and depid=? and "
				+ "qureid=? and genitemid=?";
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, bb.getAcadid());
			ps.setString(2, bb.getDepid());
			ps.setString(3, bb.getQureid());
			ps.setString(4, bb.getGenitemid());
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = new InvoiceBean();
				bean.setInvid(rs.getString("invid"));
				System.out.println("get Invoice Id is "+bean.getInvid());
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			close(rs);
			close(ps);
		}
		return bean;
	}
	
public InvoiceBean getProsIdDetails(Connection con, InvoiceBean bb) {
		InvoiceBean bean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "SELECT prosid from propertysetup WHERE genitemid=? and gitpid=?";
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, bb.getGenitemid());
			ps.setString(2, bb.getGitpid());
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = new InvoiceBean();
				bean.setProsid(rs.getString("prosid"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			close(rs);
			close(ps);
		}
		return bean;
	}
		
	public InvoiceBean getVendorInvoiceFileDetailsGitpid(Connection con, InvoiceBean bb) {
		InvoiceBean bean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "SELECT itspecinvid from itemspecinvoicedetails WHERE acadid=? and depid=? and "
				+ "qureid=? and vdrid=? and gitpid=?";
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, bb.getAcadid());
			ps.setString(2, bb.getDepid());
			ps.setString(3, bb.getQureid());
			ps.setString(4, bb.getVdrid());
			ps.setString(5, bb.getGitpid());
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = new InvoiceBean();
				bean.setItspecinvid(rs.getString("itspecinvid"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			close(rs);
			close(ps);
		}
		return bean;
	}
	
	public InvoiceBean getDetildItemSpecInvDetlsInfo(Connection con, InvoiceBean bb) {
		InvoiceBean bean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "SELECT itspecinvid from itemspecinvoicedetails WHERE acadid=? and depid=? and "
				+ "qureid=? and genitemid=? and gitpid=? and qupripid=? and invitpropid=?";
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, bb.getAcadid());
			ps.setString(2, bb.getDepid());
			ps.setString(3, bb.getQureid());
			ps.setString(4, bb.getGenitemid());
			ps.setString(5, bb.getGitpid());
			ps.setString(6, bb.getQupripid());
			ps.setString(7, bb.getInvitpropid());
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = new InvoiceBean();
				bean.setItspecinvid(rs.getString("itspecinvid"));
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
					log.info("Generated gstid : {}", createdBean.getGstid());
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
	
	public List<InvoiceBean> getVendorInvoiceDetails(Connection con, InvoiceBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<InvoiceBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
				"SELECT vi.vdrinvid AS vdrinvid,vi.invid AS vi_invid, vi.qureid AS vi_qureid,vi.invno AS invno, "
				+ "vi.invdate AS invdate,vi.invqty AS invqty,vi.grandtotamt AS grandtotamt, "
				+ "vi.username AS vi_username, vi.description AS vi_description, vi.status AS vi_status, "
				+ "vi.createdat AS vi_createdat, id.invid AS invid, id.acadid AS id_acadid, "
				+ "id.depid AS id_depid,id.qureid AS id_qureid,id.genitemid AS genitemid,id.vdrid AS vdrid, "
				+ "id.invfaid AS invfaid,id.gstid AS gstid,id.igst AS igst,id.rate AS rate, "
				+ "id.hsnid AS hsnid,id.quantity AS quantity,id.unit AS unit,id.discount AS discount, "
				+ "id.totalamount AS totalamount,id.gstrate AS gstrate,id.username AS id_username, "
				+ "id.description AS id_description,id.status AS id_status,id.createdat AS id_createdat, "
				+ "vp.builogo AS builogo, vp.businessname AS businessname,vp.ownername AS ownername, "
				+ "vp.address AS address,vp.emailid AS emailid, vp.gstno AS gstno, vp.pancard AS pancard, "
				+ "vp.contactno AS contactno,vp.contactperson AS contactperson,vp.contperconta AS contperconta, "
				+ "qr.quotationno AS quotationno,qr.filename AS quotationfilename,qr.datevalue AS quotationdate, "
				+ "qr.totalamount AS quotationtotalamount,a.acadid AS acadid,a.academicyear AS academicyear, "
				+ "dt.depid AS depid,dt.depcode AS depcode, dt.departmentname AS departmentname, "
				+ "sup.userid AS userid,sup.staffname AS staffname,sup.type AS usertype,sup.photo AS userphoto, "
				+ "sup.emailid AS useremailid,sup.username AS username,ifa.invoiceno as mkjcinvoiceno from vdrinvinfos AS vi "
				+ "INNER JOIN invoicedetails AS id ON id.invid = vi.invid "
				+ "INNER JOIN vendorprofile AS vp ON vp.vdrid = id.vdrid "
				+ "INNER JOIN quotationregister AS qr ON qr.qureid = vi.qureid "
				+ "INNER JOIN academicyear AS a ON a.acadid = id.acadid "
				+ "INNER JOIN departmenttype AS dt ON dt.depid = id.depid "
				+ "LEFT JOIN stockuserprofiles AS sup ON sup.username = vi.username "
				+ "left join invfileattach as ifa on ifa.qureid=qr.qureid");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
				conditions.add("id.acadid = ?");
				parameters.add(bb.getAcadid());
			}
			if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
				conditions.add("id.depid = ?");
				parameters.add(bb.getDepid());
			}
			if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
				conditions.add("vi.qureid = ?");
				parameters.add(bb.getQureid());
			}
			if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
				conditions.add("id.vdrid = ?");
				parameters.add(bb.getVdrid());
			}
			if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
				conditions.add("vi.invid = ?");
				parameters.add(bb.getInvid());
			}
			if (bb.getInvoiceno() != null && !bb.getInvoiceno().isEmpty()) {
				conditions.add("vi.invno = ?");
				parameters.add(bb.getInvoiceno());
			}
			if (bb.getUsername() != null && !bb.getUsername().isEmpty()) {
				conditions.add("vi.username = ?");
				parameters.add(bb.getUsername());
			}
			if (bb.getStartdate() != null && !bb.getStartdate().trim().isEmpty()
			        && bb.getEnddate() != null && !bb.getEnddate().trim().isEmpty()) {
			    conditions.add("vi.invdate BETWEEN ? AND ?");
			    parameters.add(bb.getStartdate());
			    parameters.add(bb.getEnddate());
			}
		}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" WHERE ")
					  .append(String.join(" AND ", conditions));
		}
		sqlBuilder.append(" ORDER BY vi.vdrinvid DESC ");
		try {
			ps = con.prepareStatement(sqlBuilder.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				InvoiceBean currentBb = new InvoiceBean();
				// vdrinvinfos
				currentBb.setVdrinvid(rs.getString("vdrinvid"));
				currentBb.setInvid(rs.getString("vi_invid"));
				currentBb.setQureid(rs.getString("vi_qureid"));
				currentBb.setInvoiceno(rs.getString("invno"));
				currentBb.setInvoicedate(rs.getString("invdate"));
				String getdate=currentBb.getInvoicedate();
				String outputdate=DateConverter.convertDateFormat(getdate);
				currentBb.setInvoicedate(outputdate);
				currentBb.setInvqty(rs.getString("invqty"));
				currentBb.setGrdtotalamt(rs.getString("grandtotamt"));
				currentBb.setUsername(rs.getString("vi_username"));
				currentBb.setDescription(rs.getString("vi_description"));
				currentBb.setStatus(rs.getString("vi_status"));
				currentBb.setCreatedat(rs.getString("vi_createdat"));
				// invoicedetails
				currentBb.setGenitemid(rs.getString("genitemid"));
				currentBb.setVdrid(rs.getString("vdrid"));
				currentBb.setInvfaid(rs.getString("invfaid"));
				currentBb.setGstid(rs.getString("gstid"));
				currentBb.setIgst(rs.getString("igst"));
				currentBb.setRate(rs.getString("rate"));
				currentBb.setHsnid(rs.getString("hsnid"));
				currentBb.setQuantity(rs.getString("quantity"));
				currentBb.setUnit(rs.getString("unit"));
				currentBb.setDiscount(rs.getString("discount"));
				currentBb.setTotalamount(rs.getString("totalamount"));
				currentBb.setGstrate(rs.getString("gstrate"));
				// vendorprofile
				currentBb.setBuilogo(rs.getString("builogo"));
				currentBb.setBusinessname(rs.getString("businessname"));
				currentBb.setOwnername(rs.getString("ownername"));
				currentBb.setAddress(rs.getString("address"));
				currentBb.setEmailid(rs.getString("emailid"));
				currentBb.setGstno(rs.getString("gstno"));
				currentBb.setPancard(rs.getString("pancard"));
				currentBb.setContactno(rs.getString("contactno"));
				currentBb.setContactperson(rs.getString("contactperson"));
				currentBb.setContperconta(rs.getString("contperconta"));
				// quotationregister
				currentBb.setQuotationno(rs.getString("quotationno"));
				currentBb.setQuotationfilename(rs.getString("quotationfilename"));
				currentBb.setQuotationdate(rs.getString("quotationdate"));
				String quotedate=currentBb.getQuotationdate();
				String getquotedate=DateConverter.convertDateFormat(quotedate);
				currentBb.setQuotationdate(getquotedate);
				currentBb.setQuotationtotalamount(rs.getString("quotationtotalamount"));

				// academicyear
				currentBb.setAcadid(rs.getString("acadid"));
				currentBb.setAcademicyear(rs.getString("academicyear"));

				// departmenttype
				currentBb.setDepid(rs.getString("depid"));
				currentBb.setDepcode(rs.getString("depcode"));
				currentBb.setDepartmenttype(rs.getString("departmentname"));

				// stockuserprofiles
				currentBb.setUserid(rs.getString("userid"));
				currentBb.setStaffname(rs.getString("staffname"));
				currentBb.setUsertype(rs.getString("usertype"));
				currentBb.setUserphoto(rs.getString("userphoto"));
				currentBb.setUseremailid(rs.getString("useremailid"));
				currentBb.setMkjcinvoiceno(rs.getString("mkjcinvoiceno"));
				baseClasses.add(currentBb);
			}
		} catch (SQLException e) {
			log.error("Error retrieving vendor invoice details: "
					+ e.getMessage());
		} finally {
			close(rs);
			close(ps);
		}
		return baseClasses;
	}
	
	public List<InvoiceBean> getVendorInvoiceDetailsUser(Connection con, InvoiceBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<InvoiceBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
				"SELECT vi.vdrinvid AS vdrinvid,vi.invid AS vi_invid, vi.qureid AS vi_qureid,vi.invno AS invno, "
				+ "vi.invdate AS invdate,vi.invqty AS invqty,vi.grandtotamt AS grandtotamt, "
				+ "vi.username AS vi_username, vi.description AS vi_description, vi.status AS vi_status, "
				+ "vi.createdat AS vi_createdat, id.invid AS invid, id.acadid AS id_acadid, "
				+ "id.depid AS id_depid,id.qureid AS id_qureid,id.genitemid AS genitemid,id.vdrid AS vdrid, "
				+ "id.invfaid AS invfaid,id.gstid AS gstid,id.igst AS igst,id.rate AS rate, "
				+ "id.hsnid AS hsnid,id.quantity AS quantity,id.unit AS unit,id.discount AS discount, "
				+ "id.totalamount AS totalamount,id.gstrate AS gstrate,id.username AS id_username, "
				+ "id.description AS id_description,id.status AS id_status,id.createdat AS id_createdat, "
				+ "vp.builogo AS builogo, vp.businessname AS businessname,vp.ownername AS ownername, "
				+ "vp.address AS address,vp.emailid AS emailid, vp.gstno AS gstno, vp.pancard AS pancard, "
				+ "vp.contactno AS contactno,vp.contactperson AS contactperson,vp.contperconta AS contperconta, "
				+ "qr.quotationno AS quotationno,qr.status as quotestatus,qr.filename AS quotationfilename,qr.datevalue AS quotationdate, "
				+ "qr.totalamount AS quotationtotalamount,a.acadid AS acadid,a.academicyear AS academicyear, "
				+ "dt.depid AS depid,dt.depcode AS depcode, dt.departmentname AS departmentname, "
				+ "sup.userid AS userid,sup.staffname AS staffname,sup.type AS usertype,sup.photo AS userphoto, "
				+ "sup.emailid AS useremailid,sup.username AS username,ifa.invoiceno as mkjcinvoiceno from vdrinvinfos AS vi "
				+ "INNER JOIN invoicedetails AS id ON id.invid = vi.invid "
				+ "INNER JOIN vendorprofile AS vp ON vp.vdrid = id.vdrid "
				+ "INNER JOIN quotationregister AS qr ON qr.qureid = vi.qureid "
				+ "INNER JOIN academicyear AS a ON a.acadid = id.acadid "
				+ "INNER JOIN departmenttype AS dt ON dt.depid = id.depid "
				+ "LEFT JOIN stockuserprofiles AS sup ON sup.username = vi.username "
				+ "left join invfileattach as ifa on ifa.qureid=qr.qureid");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
				conditions.add("id.acadid = ?");
				parameters.add(bb.getAcadid());
			}
			if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
				conditions.add("id.depid = ?");
				parameters.add(bb.getDepid());
			}
			if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
				conditions.add("vi.qureid = ?");
				parameters.add(bb.getQureid());
			}
			if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
				conditions.add("id.vdrid = ?");
				parameters.add(bb.getVdrid());
			}
			if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
				conditions.add("vi.invid = ?");
				parameters.add(bb.getInvid());
			}
			if (bb.getInvoiceno() != null && !bb.getInvoiceno().isEmpty()) {
				conditions.add("vi.invno = ?");
				parameters.add(bb.getInvoiceno());
			}
			if (bb.getUsername() != null && !bb.getUsername().isEmpty()) {
				conditions.add("vi.username = ?");
				parameters.add(bb.getUsername());
			}
			if (bb.getStartdate() != null && !bb.getStartdate().trim().isEmpty()
			        && bb.getEnddate() != null && !bb.getEnddate().trim().isEmpty()) {
			    conditions.add("vi.invdate BETWEEN ? AND ?");
			    parameters.add(bb.getStartdate());
			    parameters.add(bb.getEnddate());
			}
		}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" WHERE ")
					  .append(String.join(" AND ", conditions));
		}
		sqlBuilder.append(" ORDER BY vi.vdrinvid DESC ");
		try {
			ps = con.prepareStatement(sqlBuilder.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				InvoiceBean currentBb = new InvoiceBean();
				currentBb.setVdrinvid(rs.getString("vdrinvid"));
				currentBb.setInvid(rs.getString("vi_invid"));
				currentBb.setQureid(rs.getString("vi_qureid"));
				currentBb.setInvoiceno(rs.getString("invno"));
				currentBb.setInvoicedate(rs.getString("invdate"));
				String getdate=currentBb.getInvoicedate();
				String outputdate=DateConverter.convertDateFormat(getdate);
				currentBb.setInvoicedate(outputdate);
				currentBb.setInvqty(rs.getString("invqty"));
				currentBb.setGrdtotalamt(rs.getString("grandtotamt"));
				currentBb.setUsername(rs.getString("vi_username"));
				currentBb.setDescription(rs.getString("vi_description"));
				currentBb.setStatus(rs.getString("vi_status"));
				currentBb.setCreatedat(rs.getString("vi_createdat"));
				// invoicedetails
				currentBb.setGenitemid(rs.getString("genitemid"));
				currentBb.setVdrid(rs.getString("vdrid"));
				currentBb.setInvfaid(rs.getString("invfaid"));
				currentBb.setGstid(rs.getString("gstid"));
				currentBb.setIgst(rs.getString("igst"));
				currentBb.setRate(rs.getString("rate"));
				currentBb.setHsnid(rs.getString("hsnid"));
				currentBb.setQuantity(rs.getString("quantity"));
				currentBb.setUnit(rs.getString("unit"));
				currentBb.setDiscount(rs.getString("discount"));
				currentBb.setTotalamount(rs.getString("totalamount"));
				currentBb.setGstrate(rs.getString("gstrate"));
				// vendorprofile
				currentBb.setBuilogo(rs.getString("builogo"));
				currentBb.setBusinessname(rs.getString("businessname"));
				currentBb.setOwnername(rs.getString("ownername"));
				currentBb.setAddress(rs.getString("address"));
				currentBb.setEmailid(rs.getString("emailid"));
				currentBb.setGstno(rs.getString("gstno"));
				currentBb.setPancard(rs.getString("pancard"));
				currentBb.setContactno(rs.getString("contactno"));
				currentBb.setContactperson(rs.getString("contactperson"));
				currentBb.setContperconta(rs.getString("contperconta"));
				// quotationregister
				currentBb.setQuotationno(rs.getString("quotationno"));
				currentBb.setQuotationfilename(rs.getString("quotationfilename"));
				currentBb.setQuotationdate(rs.getString("quotationdate"));
				String quotedate=currentBb.getQuotationdate();
				String getquotedate=DateConverter.convertDateFormat(quotedate);
				currentBb.setQuotationdate(getquotedate);
				currentBb.setQuotationtotalamount(rs.getString("quotationtotalamount"));

				// academicyear
				currentBb.setAcadid(rs.getString("acadid"));
				currentBb.setAcademicyear(rs.getString("academicyear"));

				// departmenttype
				currentBb.setDepid(rs.getString("depid"));
				currentBb.setDepcode(rs.getString("depcode"));
				currentBb.setDepartmenttype(rs.getString("departmentname"));

				// stockuserprofiles
				currentBb.setUserid(rs.getString("userid"));
				currentBb.setStaffname(rs.getString("staffname"));
				currentBb.setUsertype(rs.getString("usertype"));
				currentBb.setUserphoto(rs.getString("userphoto"));
				currentBb.setUseremailid(rs.getString("useremailid"));
				currentBb.setMkjcinvoiceno(rs.getString("mkjcinvoiceno"));
				currentBb.setQuotationstatus(rs.getString("quotestatus"));
				baseClasses.add(currentBb);
			}
		} catch (SQLException e) {
			log.error("Error retrieving vendor invoice details: "
					+ e.getMessage());
		} finally {
			close(rs);
			close(ps);
		}
		return baseClasses;
	}
	
	}