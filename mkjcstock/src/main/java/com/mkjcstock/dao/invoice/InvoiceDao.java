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

import com.mkjcstock.bean.general.accounts.vendorprofile.VendorProfileBean;
import com.mkjcstock.bean.invoice.InvoiceBean;
import com.mkjcstock.dao.connection.basedao.BaseDAO;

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
}
