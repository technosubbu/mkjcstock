package com.mkjcstock.dao.invoice.warranty;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.invoice.warranty.WarrantyTermsBean;
import com.mkjcstock.dao.connection.basedao.BaseDAO;

public class InvoiceWarrantyTermsDao extends BaseDAO {
	final static Logger log = LogManager.getLogger(InvoiceWarrantyTermsDao.class);

	public WarrantyTermsBean getVendorInvoiceNumber(Connection con, WarrantyTermsBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		WarrantyTermsBean baseClasses = new WarrantyTermsBean();
		StringBuilder sqlBuilder = new StringBuilder("select vdrinvid,invid,invno,invdate,invqty from vdrinvinfos");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
				conditions.add("qureid = ?");
				parameters.add(bb.getQureid());
			}
			if (bb.getVdrinvid() != null && !bb.getVdrinvid().isEmpty()) {
				conditions.add("vdrinvid = ?");
				parameters.add(bb.getVdrinvid());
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
				baseClasses.setVdrinvid(rs.getString("vdrinvid"));
				baseClasses.setInvid(rs.getString("invid"));
				baseClasses.setInvoiceno(rs.getString("invno"));
				baseClasses.setInvoicedate(rs.getString("invdate"));
				baseClasses.setInvqty(rs.getString("invqty"));
			}
		} catch (SQLException e) {
			log.error("Error retrieving Invoice number details: " + e.getMessage());
		} finally {
			close(rs);
			close(ps);
		}
		return baseClasses;
	}

	public WarrantyTermsBean getVendorInvoiceDetails(Connection con, WarrantyTermsBean bb) {
		WarrantyTermsBean bean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "SELECT invid from invoicedetails WHERE acadid=? and depid=? and " + "qureid=? and genitemid=?";
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, bb.getAcadid());
			ps.setString(2, bb.getDepid());
			ps.setString(3, bb.getQureid());
			ps.setString(4, bb.getGenitemid());
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = new WarrantyTermsBean();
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

	public WarrantyTermsBean getWarrantyDetailsCheck(Connection con, WarrantyTermsBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		WarrantyTermsBean baseClasses = new WarrantyTermsBean();
		StringBuilder sqlBuilder = new StringBuilder("select invwaid from invitemwarterms");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
				conditions.add("qureid = ?");
				parameters.add(bb.getQureid());
			}
			if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
				conditions.add("acadid = ?");
				parameters.add(bb.getAcadid());
			}
			if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
				conditions.add("depid = ?");
				parameters.add(bb.getDepid());
			}
			if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
				conditions.add("genitemid = ?");
				parameters.add(bb.getGenitemid());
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
				baseClasses.setInvwaid(rs.getString("invwaid"));
			}
		} catch (SQLException e) {
			log.error("Error retrieving Invoice number details: " + e.getMessage());
		} finally {
			close(rs);
			close(ps);
		}
		return baseClasses;
	}

	public WarrantyTermsBean addVdrInvocWarrantyDetals(Connection con, WarrantyTermsBean bb) throws SQLException {
		WarrantyTermsBean createdBean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "insert into invitemwarterms(acadid,depid,qureid,genitemid,vdrinvid,invid,"
				+ "instaldate,duraterm,durano,warrexpidate,status,description,username,createdat)"
				+ " values(?,?,?,?,?,?,?,?,?,?,?,?,?,now())";
		try {
			log.info("InvoiceWarrantyTermsDao : Insert started");
			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, bb.getAcadid());
			ps.setString(2, bb.getDepid());
			ps.setString(3, bb.getQureid());
			ps.setString(4, bb.getGenitemid());
			ps.setString(5, bb.getVdrinvid());
			ps.setString(6, bb.getInvid());
			ps.setString(7, bb.getInstallationdate());
			ps.setString(8, bb.getDurationterm());
			ps.setString(9, bb.getDurationno());
			ps.setString(10, bb.getWarrantydate());
			ps.setString(11, bb.getStatus());
			ps.setString(12, bb.getDescription());
			ps.setString(13, bb.getUsername());
			int rows = ps.executeUpdate();
			if (rows > 0) {
				createdBean = bb;
				rs = ps.getGeneratedKeys();
				if (rs.next()) {
					createdBean.setInvwaid(rs.getString(1));
					log.info("Generated Invwaid : {}", createdBean.getInvwaid());
				}
			}
		} catch (SQLException e) {
			log.error("Exception in Invwaid attachment. create()", e);
			throw e;
		} finally {
			close(rs);
			close(ps);
			log.info("InvoiceWarrantyTermsDao : Insert completed");
		}
		return createdBean;
	}

	public List<WarrantyTermsBean> getQuoteWarrantyDetails(Connection con, WarrantyTermsBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<WarrantyTermsBean> list = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
				"SELECT iwt.invwaid,iwt.acadid,ay.academicyear,iwt.depid,dt.departmentname,iwt.qureid,"
						+ "qr.quotationno,qr.datevalue AS quotationdate,iwt.vdrinvid,vi.invno,vi.invdate, "
						+ "vi.invqty,vi.grandtotamt,iwt.invid,id.vdrid,vp.businessname,vp.ownername,vp.contactno, "
						+ "iwt.genitemid,gi.genitem,gi.photo AS genitemphoto, "

						// Model images
						+ "(SELECT GROUP_CONCAT(DISTINCT gim.filename ORDER BY gim.itmmdlimgid " + "SEPARATOR ',') "
						+ "FROM genitemmodelimages gim WHERE gim.genitemid = iwt.genitemid "
						+ "AND gim.invid = iwt.invid AND gim.qureid = iwt.qureid" + ") AS genitemmodelimages, "
						+ "iwt.instaldate,iwt.duraterm,iwt.durano,iwt.warrexpidate,iwt.status, "
						+ "iwt.description,iwt.username,iwt.createdat FROM invitemwarterms iwt "
						+ "LEFT JOIN academicyear ay ON ay.acadid = iwt.acadid "
						+ "LEFT JOIN departmenttype dt ON dt.depid = iwt.depid "
						+ "LEFT JOIN quotationregister qr ON qr.qureid = iwt.qureid "
						+ "LEFT JOIN vdrinvinfos vi ON vi.vdrinvid = iwt.vdrinvid "
						+ "LEFT JOIN invoicedetails id ON id.invid = iwt.invid "
						+ "AND id.genitemid = iwt.genitemid LEFT JOIN genericitem gi "
						+ "ON gi.genitemid = iwt.genitemid LEFT JOIN vendorprofile vp " + "ON vp.vdrid = id.vdrid ");

		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getAcadid() != null && !bb.getAcadid().trim().isEmpty()) {
				conditions.add("iwt.acadid = ?");
				parameters.add(bb.getAcadid());
			}
			if (bb.getDepid() != null && !bb.getDepid().trim().isEmpty()) {
				conditions.add("iwt.depid = ?");
				parameters.add(bb.getDepid());
			}
			if (bb.getQureid() != null && !bb.getQureid().trim().isEmpty()) {
				conditions.add("iwt.qureid = ?");
				parameters.add(bb.getQureid());
			}
			if (bb.getVdrinvid() != null && !bb.getVdrinvid().trim().isEmpty()) {
				conditions.add("iwt.vdrinvid = ?");
				parameters.add(bb.getVdrinvid());
			}
			if (bb.getInvid() != null && !bb.getInvid().trim().isEmpty()) {
				conditions.add("iwt.invid = ?");
				parameters.add(bb.getInvid());
			}
			if (bb.getGenitemid() != null && !bb.getGenitemid().trim().isEmpty()) {
				conditions.add("iwt.genitemid = ?");
				parameters.add(bb.getGenitemid());
			}
		}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" WHERE ");
			sqlBuilder.append(String.join(" AND ", conditions));
		}
		sqlBuilder.append(" ORDER BY iwt.invwaid DESC");
		try {
			ps = con.prepareStatement(sqlBuilder.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				WarrantyTermsBean bean = new WarrantyTermsBean();
				// Warranty
				bean.setInvwaid(rs.getString("invwaid"));
				bean.setAcadid(rs.getString("acadid"));
				bean.setDepid(rs.getString("depid"));
				bean.setQureid(rs.getString("qureid"));
				bean.setVdrinvid(rs.getString("vdrinvid"));
				bean.setInvid(rs.getString("invid"));
				bean.setGenitemid(rs.getString("genitemid"));
				bean.setInstallationdate(rs.getString("instaldate"));
				bean.setDurationterm(rs.getString("duraterm"));
				bean.setDurationno(rs.getString("durano"));
				bean.setWarrantydate(rs.getString("warrexpidate"));
				bean.setStatus(rs.getString("status"));
				bean.setDescription(rs.getString("description"));
				bean.setUsername(rs.getString("username"));
				bean.setCreatedat(rs.getString("createdat"));

				// Academic year
				bean.setAcademicyear(rs.getString("academicyear"));
				// Department
				bean.setDepartmenttype(rs.getString("departmentname"));
				// Quotation
				bean.setQuotationno(rs.getString("quotationno"));
				bean.setQuotationdate(rs.getString("quotationdate"));
				// Vendor invoice
				bean.setInvoiceno(rs.getString("invno"));
				bean.setInvoicedate(rs.getString("invdate"));
				bean.setInvqty(rs.getString("invqty"));
				bean.setTotalamount(rs.getString("grandtotamt"));
				// Vendor
				bean.setVdrid(rs.getString("vdrid"));
				bean.setBusinessname(rs.getString("businessname"));
				bean.setOwnername(rs.getString("ownername"));
				bean.setContactno(rs.getString("contactno"));
				// Generic item
				bean.setGenericitem(rs.getString("genitem"));
				bean.setGenitemphoto(rs.getString("genitemphoto"));
				// Model images
				bean.setGenitemmodelimage(rs.getString("genitemmodelimages"));

				list.add(bean);
			}

		} catch (SQLException e) {

			log.error("Error retrieving warranty terms details", e);

		} finally {

			close(rs);
			close(ps);
		}

		return list;
	}
	
	public boolean deleteGenItemWarInfos(
	        Connection con,
	        String invwaid) throws SQLException {

	    PreparedStatement ps = null;

	    String sql =
	            "DELETE FROM invitemwarterms " +
	            "WHERE invwaid = ?";

	    try {

	        log.info(
	            "IncomExpenSettings : Generic Item warranty terms deleted " +
	            "invwaid={}",
	            invwaid
	        );

	        ps = con.prepareStatement(sql);

	        ps.setString(1, invwaid);

	        int rows = ps.executeUpdate();

	        log.info(
	            "Generic Item Warranty information delete completed. " +
	            "invwaid={}, rows={}",
	            invwaid,
	            rows
	        );

	        return rows > 0;

	    } catch (SQLException e) {

	        log.error(
	            "Exception while deleting Generic Item Warranty information. " +
	            "invwaid=" + invwaid,
	            e
	        );

	        throw e;

	    } finally {

	        close(ps);
	    }
	}

}