package com.mkjcstock.dao.pricelist.comparison;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.pricelist.plcomparison.PLComparisonBean;

import com.mkjcstock.dao.connection.basedao.BaseDAO;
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
		String sql = "insert into quotepricelist("
				+ "qupre,qureid,datevalue,acadid,depid,mrpvalue,totalquantity,totalamount,"
				+ "discount,finalamount,techspecs,warrentyterms,paymentterms,"
				+ "checkstatus,description,createdat,comparedby,status,vdrid)"
				+ " values(?,?,?,?,?,?,?,?,?,?,?,?,?,?, ?,now(),?,?,?)";

		try {

			log.info("PLComparisonDao : Insert started");

			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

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
					log.info("Generated QPLID : {}", createdBean.getQplid());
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

	public PLComparisonBean get(Connection con, PLComparisonBean bb) {
		PLComparisonBean bean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "SELECT qplid from quotepricelist "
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
						+ "inner join (select qureid, max(qplid) as max_qplid from quotepricelist "
						+ "    group by qureid ) as unique_qpl on qpl.qplid = unique_qpl.max_qplid "
						+ "inner join vendorprofile as v on v.vdrid = qpl.vdrid "
						+ "inner join quotationregister as qr on qr.qureid = qpl.qureid "
						+ "inner join departmenttype as d on d.depid = qpl.depid "
						+ "inner join academicyear as a on a.acadid = qpl.acadid");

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
			if (bb.getQuotationstatus() != null && !bb.getQuotationstatus().isEmpty()) {
				conditions.add("qr.status = ?");
				parameters.add(bb.getQuotationstatus());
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

	public List<PLComparisonBean> getPriceListbasQuoteNumAlltheVendor(Connection con, PLComparisonBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<PLComparisonBean> baseClasses = new ArrayList<>();

		// 1. Rewrite using an internal aggregated subquery to enforce 1 row per qureid
		StringBuilder sqlBuilder = new StringBuilder(
				"SELECT qpl.qureid, qr.quotationno AS quoteno,v.vdrid,v.businessname,"
				+ " v.gstno,v.builogo,v.contperconta, qpl.qplid FROM quotepricelist AS qpl "
				+ "INNER JOIN vendorprofile AS v ON v.vdrid = qpl.vdrid "
				+ "INNER JOIN (SELECT qureid, vdrid, MAX(qplid) AS max_qplid FROM quotepricelist "
				+ " GROUP BY qureid, vdrid) AS unique_qpl ON qpl.qplid = unique_qpl.max_qplid "
				+ "INNER JOIN quotationregister AS qr ON qr.qureid = qpl.qureid "
				+ "INNER JOIN departmenttype AS d ON d.depid = qpl.depid "
				+ "INNER JOIN academicyear AS a ON a.acadid = qpl.acadid ");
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
			if (bb.getQuotationstatus() != null && !bb.getQuotationstatus().isEmpty()) {
				conditions.add("qr.status = ?");
				parameters.add(bb.getQuotationstatus());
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
	
	public List<PLComparisonBean> getQuoteNoBaseVendrDetVerify(Connection con, PLComparisonBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<PLComparisonBean> baseClasses = new ArrayList<>();

		// 1. Rewrite using an internal aggregated subquery to enforce 1 row per qureid
		StringBuilder sqlBuilder = new StringBuilder(
				"SELECT qpl.qureid, qr.quotationno AS quoteno,v.vdrid,v.businessname,qpl.quotetotamt,qpl.status,"
				+ " v.gstno,v.builogo,v.contperconta, qpl.qplid FROM quotepricelist AS qpl "
				+ "INNER JOIN vendorprofile AS v ON v.vdrid = qpl.vdrid "
				+ "INNER JOIN (SELECT qureid, vdrid, MAX(qplid) AS max_qplid FROM quotepricelist "
				+ " GROUP BY qureid, vdrid) AS unique_qpl ON qpl.qplid = unique_qpl.max_qplid "
				+ "INNER JOIN quotationregister AS qr ON qr.qureid = qpl.qureid "
				+ "INNER JOIN departmenttype AS d ON d.depid = qpl.depid "
				+ "INNER JOIN academicyear AS a ON a.acadid = qpl.acadid ");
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
			if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
				conditions.add("qpl.status = ?");
				parameters.add(bb.getStatus());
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
				currentBb.setQureid(rs.getString("qureid"));
				currentBb.setVdrid(rs.getString("v.vdrid"));
				currentBb.setQuotationno(rs.getString("quoteno"));
				currentBb.setQplid(rs.getString("qplid"));
				currentBb.setBusinessname(rs.getString("businessname"));
				currentBb.setBuilogo(rs.getString("v.builogo"));
				currentBb.setGstno(rs.getString("v.gstno"));
				currentBb.setContperconta(rs.getString("v.contperconta"));
				currentBb.setGrandtotalamount(rs.getString("qpl.quotetotamt"));
				currentBb.setStatus(rs.getString("qpl.status"));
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
		
	public PLComparisonBean getAttachDetails(Connection con, PLComparisonBean bb) {
		PLComparisonBean bean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "SELECT qplid from quotepricelistfile " + "WHERE qplid=? ";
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

		String sql = "insert into quotepricelistfile(" + "qplid,attachment,createdat,username,status)"
				+ " values(?,?,now(),?,?)";

		try {

			log.info("PLComparisonDao : Insert started");

			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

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
					log.info("Generated QPLID : {}", createdBean.getQplfid());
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
				"SELECT " + "qpl.qplid, v.businessname,qr.quotationno,qpl.qureid,qpl.datevalue,v.gstno, "
						+ "v.builogo, v.contperconta, qpf.qplfid, qpf.attachment, qpf.createdat, "
						+ "qpf.username,qpf.status FROM quotepricelistfile qpf "
						+ "LEFT JOIN quotepricelist qpl ON qpf.qplid = qpl.qplid "
						+ "INNER JOIN vendorprofile v ON v.vdrid = qpl.vdrid "
						+ "INNER JOIN quotationregister qr ON qr.qureid = qpl.qureid ");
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
			if (bb.getQplfid() != null && !bb.getQplfid().trim().isEmpty()) {
				conditions.add(" qpf.qplfid=? ");
				parameters.add(bb.getQplfid());
			}
			if (bb.getQplid() != null && !bb.getQplid().trim().isEmpty()) {
				conditions.add(" qpf.qplid=? ");
				parameters.add(bb.getQplid());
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

	public boolean updateQuotePricelistDetails(Connection con, PLComparisonBean beanValue) {
		PreparedStatement ps = null;
		try {
			String updateQuery = "UPDATE quotepricelistfile SET attachment = ?, createdat = now() "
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

		/*
		 * StringBuilder sqlBuilder = new StringBuilder("SELECT " + "qp.qupre, " +
		 * "gi.genitem,"//qr.filename, " + "qpl.totalquantity, " + "qpl.mrpvalue, " +
		 * "qpl.discount, " + "qpl.finalamount, " + "qpl.totalamount, " +
		 * "qplf.qplfid, " + "qplf.qplid, " + "qplf.attachment, " +
		 * "props.item_properties " + "FROM quotepricelist qpl " +
		 * "left JOIN quotepricelistfile qplf ON qpl.qplid = qplf.qplid " //+
		 * "join quotationregister qr on qr.qureid=qpl.qureid " +
		 * "INNER JOIN quotepreparation qp ON qpl.qupre = qp.qupre " +
		 * "inner join vendorprofile v on v.vdrid = qpl.vdrid " +
		 * "INNER JOIN genericitem gi ON qp.genitemid = gi.genitemid " + "LEFT JOIN ( "
		 * + "    SELECT qupre, " +
		 * "           GROUP_CONCAT(propvalue ORDER BY gitpid SEPARATOR ', ') AS item_properties "
		 * + "    FROM quoteprepitemprop " + "    GROUP BY qupre " +
		 * ") props ON qp.qupre = props.qupre ");
		 */

		StringBuilder sqlBuilder = new StringBuilder(
				"SELECT qp.qupre, gi.genitem,qpl.totalquantity,qpl.mrpvalue,qr.filename,"
						+ "qpl.discount, qpl.finalamount, qpl.totalamount,qplf.qplfid, qpl.qplid,qplf.attachment, props.item_properties "
						+ " FROM quotepreparation qp "
						+ "INNER JOIN genericitem gi ON qp.genitemid = gi.genitemid "
						+ "LEFT JOIN quotepricelist qpl ON qp.qupre = qpl.qupre "
						+ "inner join quotationregister qr on qr.qureid=qpl.qureid "
						+ "LEFT JOIN quotepricelistfile qplf ON qpl.qplid = qplf.qplid LEFT JOIN ( SELECT "
						+ "qupre, GROUP_CONCAT(propvalue ORDER BY gitpid SEPARATOR ', ') AS item_properties FROM quoteprepitemprop "
						+ " GROUP BY qupre ) props ON qp.qupre = props.qupre");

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

		// sqlBuilder.append(" ORDER BY qp.qupre");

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
				bean.setQuotefileattachment(rs.getString("qr.filename"));
				String quotefilename = bean.getQuotefileattachment();

				// String dbFilename = rs.getString(quotefilename);

				if (quotefilename != null) {
					String cutFilename = quotefilename.split("(?i)q")[0];
					bean.setDepcode(cutFilename);
				}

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

	public boolean deleteQuotePriceRecord(Connection con, String qplid) {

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

	public boolean deleteQuotePriceListDetails(Connection con, String qplid) {

		PreparedStatement psMain = null;
		boolean deletionSuccessful = false;

		try {

			if (qplid == null || qplid.trim().isEmpty()) {
				log.warn("DAO: qplid is null or empty.");
				return false;
			}

			String mainSql = "DELETE FROM quotepricelist WHERE qplid = ?";

			psMain = con.prepareStatement(mainSql);
			psMain.setString(1, qplid);

			int rows = psMain.executeUpdate();

			if (rows > 0) {
				deletionSuccessful = true;
				log.info("Successfully deleted Quote Price List qplid: " + qplid);
			} else {
				log.warn("No Quote Price List found for qplid: " + qplid);
			}

		} catch (SQLException e) {
			log.error("Error deleting Quote Price List qplid: " + qplid, e);
		} finally {
			close(psMain);
		}

		return deletionSuccessful;
	}

	public PLComparisonBean getCountofQplidDetails(Connection con, PLComparisonBean bb) {

		PreparedStatement ps = null;
		ResultSet rs = null;
		List<PLComparisonBean> list = new ArrayList<>();
		PLComparisonBean getBeanValue = null;
		StringBuilder sqlBuilder = new StringBuilder("SELECT count(qplid)as totquplid from quotepricelist");

		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();

		if (bb != null) {
			if (bb.getQplid() != null && !bb.getQplid().trim().isEmpty()) {
				conditions.add("qplid = ?");
				parameters.add(bb.getQplid());
			}
		}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" WHERE ");
			sqlBuilder.append(String.join(" AND ", conditions));
		}

		// sqlBuilder.append(" ORDER BY qp.qupre");

		try {

			ps = con.prepareStatement(sqlBuilder.toString());

			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}

			rs = ps.executeQuery();

			while (rs.next()) {
				getBeanValue = new PLComparisonBean();
				PLComparisonBean bean = new PLComparisonBean();
				bean.setQplidcount(rs.getString("totquplid"));
				getBeanValue.setQplidcount(bean.getQplidcount());
				list.add(bean);
			}

		} catch (SQLException e) {
			log.error("Error retrieving total quplid details", e);
		} finally {
			close(rs);
			close(ps);
		}

		return getBeanValue;
	}

	public List<PLComparisonBean> getVdrBasPricLstComparisonDetails(Connection con, PLComparisonBean bb) {

		PreparedStatement ps = null;
		ResultSet rs = null;
		List<PLComparisonBean> list = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
				"SELECT " +
						"qp.qupre, " + "qp.qureid, " +
						// quotation preparation values
						"qp.totalquantity AS qptotalquantity, " + "qp.unitprice AS qpuntprice, "
						+ "qp.totalamount AS qptotalamount, " +
						// item
						"gi.genitem, " +
						// quotation file
						"qr.filename AS quotationfile, " +
						// vendor
						"v.businessname, " + "qpl.totalquantity, " + "qpl.mrpvalue, " + "qpl.discount, "
						+ "qpl.finalamount, " + "qpl.totalamount, " + "qpl.techspecs, " + "qpl.warrentyterms,"
								+ "qpl.quotetotamt, "
						+ "qpl.paymentterms,qpl.status, " +
						// ids
						"qpl.qplid, " + "qplf.qplfid, " + "qplf.attachment, " +
						// properties
						"props.item_properties " +
						"FROM quotepreparation qp " +
						"INNER JOIN genericitem gi " + "ON gi.genitemid = qp.genitemid " +
						"LEFT JOIN quotepricelist qpl " + "ON qpl.qupre = qp.qupre " +
						"LEFT JOIN vendorprofile v " + "ON v.vdrid = qpl.vdrid " +
						"LEFT JOIN quotationregister qr " + "ON qr.qureid = qp.qureid " +
						"LEFT JOIN quotepricelistfile qplf " + "ON qpl.qplid = qplf.qplid " +
						"LEFT JOIN ( " +
						"SELECT " + "qupre, "
						+ "GROUP_CONCAT(propvalue ORDER BY gitpid SEPARATOR ', ') AS item_properties " +
						"FROM quoteprepitemprop " +
						"GROUP BY qupre " +
						") props " +
						"ON props.qupre = qp.qupre "
		);

		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();

		if (bb != null) {
			if (bb.getAcadid() != null && !bb.getAcadid().trim().isEmpty()) {
				conditions.add("qp.acadid = ?");
				parameters.add(bb.getAcadid());
			}
			if (bb.getDepid() != null && !bb.getDepid().trim().isEmpty()) {
				conditions.add("qp.depid = ?");
				parameters.add(bb.getDepid());
			}
			if (bb.getQureid() != null && !bb.getQureid().trim().isEmpty()) {
				conditions.add("qp.qureid = ?");
				parameters.add(bb.getQureid());
			}
			if (bb.getStatus() != null && !bb.getStatus().trim().isEmpty()) {
				conditions.add("qpl.status = ?");
				parameters.add(bb.getStatus());
			}
			
		}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" WHERE ");
			sqlBuilder.append(String.join(" AND ", conditions));
		}

		sqlBuilder.append(" ORDER BY qp.qupre, qpl.vdrid ");

		try {

			
			/*
			 * System.out.println("QUERY : "); System.out.println(sqlBuilder);
			 * System.out.println("PARAMETERS : ");
			 * 
			 * for (Object obj : parameters) {
			 * 
			 * System.out.println(obj);
			 * 
			 * }
			 */
			 

			ps = con.prepareStatement(sqlBuilder.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}

			rs = ps.executeQuery();

			while (rs.next()) {

			    PLComparisonBean bean = new PLComparisonBean();

			    // quotation preparation
			    bean.setQupre(rs.getString("qupre"));
			    bean.setQureid(rs.getString("qureid"));
			    bean.setQpquantity(rs.getString("qptotalquantity"));
			    bean.setUnitprice(rs.getString("qpuntprice"));
			    bean.setQptotalamount(rs.getString("qptotalamount"));

			    // item
			    bean.setGenitemname(rs.getString("genitem"));
			    bean.setGenitemproperty(rs.getString("item_properties"));

			    // vendor
			    bean.setBusinessname(rs.getString("businessname"));
			    bean.setVdrtotqty(rs.getString("totalquantity"));
			    bean.setVdrmrp(rs.getString("mrpvalue"));
			    bean.setVdrdiscount(rs.getString("discount"));
			    bean.setVdrfinamt(rs.getString("finalamount"));
			    bean.setVdrtotamt(rs.getString("totalamount"));
			    bean.setTechspecs(rs.getString("techspecs"));
			    bean.setWarrentyterms(rs.getString("warrentyterms"));
			    bean.setPaymentterms(rs.getString("paymentterms"));

			    // quotation file
			    bean.setQuotefileattachment(rs.getString("quotationfile"));

			    // attachments
			    bean.setQplid(rs.getString("qplid"));
			    bean.setQplfid(rs.getString("qplfid"));
			    bean.setFilename(rs.getString("attachment"));
			    bean.setGrandtotalamount(rs.getString("qpl.quotetotamt"));
			    bean.setStatus(rs.getString("qpl.status"));
			    list.add(bean);
			}
			// Find the lowest vendor amount
			double lowestAmount = Double.MAX_VALUE;

			for (PLComparisonBean bean : list) {

			    try {

			        double amount = Double.parseDouble(bean.getVdrfinamt());

			        if (amount < lowestAmount) {
			            lowestAmount = amount;
			        }

			    } catch (Exception e) {
			        // Ignore invalid amount
			    }
			}

			// Calculate rating for every vendor
			for (PLComparisonBean bean : list) {

			    double rating = calculateVendorRating(
			            bean.getVdrfinamt(),
			            bean.getTechspecs(),
			            bean.getWarrentyterms(),
			            lowestAmount);

			   // System.out.println(bean.getBusinessname() + " Rating = " + rating);

			    bean.setVendorRating(String.valueOf((int) Math.round(rating)));

			    if (rating >= 80) {

			        bean.setRecommendation("Recommended");

			    } else if (rating >= 60) {

			        bean.setRecommendation("Good");

			    } else {

			        bean.setRecommendation("Average");

			    }
			}

		} catch (SQLException e) {

			log.error("Error retrieving vendor price list quote comparison details", e);

		} finally {
			close(rs);
			close(ps);
		}
		return list;
	}

	private double calculateVendorRating(String amount, String techspecs, String warranty, double lowestAmount) {
	    double score = 0;

	    /*
	     * 1. Price Score (Weight: 50%)
	     */
	    try {
	        if (amount != null && !amount.trim().isEmpty() && lowestAmount > 0) {
	            double vendorAmount = Double.parseDouble(amount);
	            if (vendorAmount > 0) {
	                double priceScore = (lowestAmount / vendorAmount) * 50;
	                score += Math.min(priceScore, 50.0);
	            } else {
	                score += 10.0; // Fallback for zero or negative invalid prices
	            }
	        } else {
	            score += 10.0; // Fallback for null or empty prices
	        }
	    } catch (NumberFormatException e) {
	        score += 10.0; // Safe fallback for unparseable prices
	    }

	    /*
	     * 2. Technical Specification Score (Weight: 30%)
	     */
	    if (techspecs != null && !techspecs.trim().isEmpty()) {
	        String specsLower = techspecs.toLowerCase();
	        if (specsLower.contains("advanced")) {
	            score += 30.0;
	        } else if (specsLower.contains("standard")) {
	            score += 25.0;
	        } else {
	            score += 15.0; // Has text but non-standard keywords
	        }
	    } else {
	        score += 5.0; // Fallback minimum for missing or completely blank specifications
	    }

	    /*
	     * 3. Warranty Score (Weight: 20%)
	     */
	    if (warranty != null && !warranty.trim().isEmpty()) {
	        String warrantyLower = warranty.toLowerCase();
	        double warrantyYears = 0;
	        
	        try {
	            // Match any decimal or integer number safely
	            java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("\\d+(\\.\\d+)?").matcher(warrantyLower);
	            if (matcher.find()) {
	                double value = Double.parseDouble(matcher.group());
	                if (warrantyLower.contains("year")) {
	                    warrantyYears = value;
	                } else if (warrantyLower.contains("month") || warrantyLower.contains("mon")) {
	                    warrantyYears = value / 12.0;
	                } else {
	                    warrantyYears = value; // Fallback assumption to years if unit text is missing
	                }
	            }

	            // Cap evaluation at 5 years max milestone
	            double warrantyScore = (warrantyYears / 5.0) * 20.0;
	            score += Math.max(5.0, Math.min(warrantyScore, 20.0)); // Range bounded between 5 and 20

	        } catch (NumberFormatException e) {
	            score += 5.0; // Fallback for invalid numeric data structures
	        }
	    } else {
	        score += 5.0; // Fair unified base score for missing or blank fields
	    }

	    return score;
	}

	
	public List<PLComparisonBean> getVendrDetailsVerify(Connection con, PLComparisonBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<PLComparisonBean> baseClasses = new ArrayList<>();

		// 1. Rewrite using an internal aggregated subquery to enforce 1 row per qureid
		StringBuilder sqlBuilder = new StringBuilder(
				"SELECT qpl.qureid, qr.quotationno AS quoteno,v.vdrid,v.businessname,qpl.quotetotamt,qpl.status,"
				+ " v.gstno,v.builogo,v.contperconta, qpl.qplid FROM quotepricelist AS qpl "
				+ "INNER JOIN vendorprofile AS v ON v.vdrid = qpl.vdrid "
				+ "INNER JOIN (SELECT qureid, vdrid, MAX(qplid) AS max_qplid FROM quotepricelist "
				+ " GROUP BY qureid, vdrid) AS unique_qpl ON qpl.qplid = unique_qpl.max_qplid "
				+ "INNER JOIN quotationregister AS qr ON qr.qureid = qpl.qureid "
				+ "INNER JOIN departmenttype AS d ON d.depid = qpl.depid "
				+ "INNER JOIN academicyear AS a ON a.acadid = qpl.acadid ");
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
				currentBb.setQureid(rs.getString("qureid"));
				currentBb.setVdrid(rs.getString("v.vdrid"));
				currentBb.setQuotationno(rs.getString("quoteno"));
				currentBb.setQplid(rs.getString("qplid"));
				currentBb.setBusinessname(rs.getString("businessname"));
				currentBb.setBuilogo(rs.getString("v.builogo"));
				currentBb.setGstno(rs.getString("v.gstno"));
				currentBb.setContperconta(rs.getString("v.contperconta"));
				currentBb.setGrandtotalamount(rs.getString("qpl.quotetotamt"));
				currentBb.setStatus(rs.getString("qpl.status"));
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
	
}
