package com.mkjcstock.dao.qualitychecking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.qualtychck.QualityCheckingBean;
import com.mkjcstock.dao.connection.basedao.BaseDAO;
import com.mkjcstock.utility.date.dateconversion.DateConverter;

public class QualityCheckDao extends BaseDAO {
	private static final Logger log = LogManager.getLogger(QualityCheckDao.class);

	public QualityCheckingBean addQualityCheckDetails(Connection con, QualityCheckingBean bean) throws SQLException {
		String sql = "insert into qualitychecking(acadid,depid,qureid,genitemid,invid,"
				+ "username,description,status,createdat,dfctprodcnt) values(?,?,?,?,?,?,?,?,now(),?)";
		try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, bean.getAcadid());
			ps.setString(2, bean.getDepid());
			ps.setString(3, bean.getQureid());
			ps.setString(4, bean.getGenitemid());
			ps.setString(5, bean.getInvid());
			ps.setString(6, bean.getUsername());
			ps.setString(7, bean.getDescription());
			ps.setString(8, bean.getStatus());
			ps.setString(9, bean.getDefectproduct());
			if (ps.executeUpdate() == 0) {
				return null;
			}
			try (ResultSet rs = ps.getGeneratedKeys()) {
				if (rs.next()) {
					bean.setQcid(rs.getString(1));
				}
			}
			return bean;
		} catch (SQLException e) {
			log.error("Error inserting quality check", e);
			throw e;
		}
	}

	public QualityCheckingBean addQualityCheckDetailsSiNo(Connection con, QualityCheckingBean bean)
			throws SQLException {
		String sql = "insert into qualitycheckserino(acadid,depid,qureid,genitemid,invid,invfaid,invsnid,"
				+ "username,description,status,createdat,dfctprodcnt) values(?,?,?,?,?,?,?,?,?,?,now(),?)";
		try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, bean.getAcadid());
			ps.setString(2, bean.getDepid());
			ps.setString(3, bean.getQureid());
			ps.setString(4, bean.getGenitemid());
			ps.setString(5, bean.getInvid());
			ps.setString(6, bean.getInvfaid());
			ps.setString(7, bean.getInvsnid());
			ps.setString(8, bean.getUsername());
			ps.setString(9, bean.getDescription());
			ps.setString(10, bean.getStatus());
			ps.setString(11, bean.getDefectproduct());
			if (ps.executeUpdate() == 0) {
				return null;
			}
			try (ResultSet rs = ps.getGeneratedKeys()) {
				if (rs.next()) {
					bean.setQcseid(rs.getString(1));
				}
			}
			return bean;
		} catch (SQLException e) {
			log.error("Error inserting quality check", e);
			throw e;
		}
	}

	public QualityCheckingBean addQualityCheckSpecDetailsSiNo(Connection con, QualityCheckingBean bean)
			throws SQLException {
		String sql = "insert into qualitycheckspecserino(acadid,depid,qureid,genitemid,invid,invfaid,invpropsnid,"
				+ "dfctprodcnt,username,description,status,createdat) values(?,?,?,?,?,?,?,?,?,?,?,now())";
		try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, bean.getAcadid());
			ps.setString(2, bean.getDepid());
			ps.setString(3, bean.getQureid());
			ps.setString(4, bean.getGenitemid());
			ps.setString(5, bean.getInvid());
			ps.setString(6, bean.getInvfaid());
			// ps.setString(7, bean.getInvsnid());
			ps.setString(7, bean.getInvpropsnid());
			ps.setString(8, bean.getDefectproduct());
			ps.setString(9, bean.getUsername());
			ps.setString(10, bean.getDescription());
			ps.setString(11, bean.getStatus());
			if (ps.executeUpdate() == 0) {
				return null;
			}
			try (ResultSet rs = ps.getGeneratedKeys()) {
				if (rs.next()) {
					bean.setQcspseid(rs.getString(1));
				}
			}
			return bean;
		} catch (SQLException e) {
			log.error("Error inserting quality check", e);
			throw e;
		}
	}

	public QualityCheckingBean getQualityCheckInvoiceDetails(Connection con, QualityCheckingBean bean)
			throws SQLException {
		String sql = "select qcid,acadid,depid,qureid,genitemid,invid,username,"
				+ "description,status,createdat from qualitychecking where acadid=? and "
				+ "depid=? and qureid=? and genitemid=? and invid=?";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, bean.getAcadid());
			ps.setString(2, bean.getDepid());
			ps.setString(3, bean.getQureid());
			ps.setString(4, bean.getGenitemid());
			ps.setString(5, bean.getInvid());
			try (ResultSet rs = ps.executeQuery()) {
				if (!rs.next()) {
					return null;
				}
				QualityCheckingBean found = new QualityCheckingBean();
				found.setQcid(rs.getString("qcid"));
				found.setAcadid(rs.getString("acadid"));
				found.setDepid(rs.getString("depid"));
				found.setQureid(rs.getString("qureid"));
				found.setGenitemid(rs.getString("genitemid"));
				found.setInvid(rs.getString("invid"));
				// found.setInvsnid(rs.getString("invsnid"));
				found.setUsername(rs.getString("username"));
				found.setDescription(rs.getString("description"));
				found.setStatus(rs.getString("status"));
				found.setCreatedat(rs.getString("createdat"));
				return found;
			}
		}
	}

	public QualityCheckingBean getQualityCheckInvoiceDetailsSiNo(Connection con, QualityCheckingBean bean)
			throws SQLException {
		String sql = "select qcseid,acadid,invsnid,invfaid,depid,qureid,genitemid,invid,username,"
				+ "description,status,createdat from qualitycheckserino where acadid=? and "
				+ "depid=? and qureid=? and genitemid=? and invid=? and invfaid=? and invsnid=?";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, bean.getAcadid());
			ps.setString(2, bean.getDepid());
			ps.setString(3, bean.getQureid());
			ps.setString(4, bean.getGenitemid());
			ps.setString(5, bean.getInvid());
			ps.setString(6, bean.getInvfaid());
			ps.setString(7, bean.getInvsnid());
			try (ResultSet rs = ps.executeQuery()) {
				if (!rs.next()) {
					return null;
				}
				QualityCheckingBean found = new QualityCheckingBean();
				found.setQcseid(rs.getString("qcseid"));
				found.setAcadid(rs.getString("acadid"));
				found.setDepid(rs.getString("depid"));
				found.setQureid(rs.getString("qureid"));
				found.setGenitemid(rs.getString("genitemid"));
				found.setInvid(rs.getString("invid"));
				found.setInvsnid(rs.getString("invsnid"));
				found.setInvfaid(rs.getString("invfaid"));
				found.setUsername(rs.getString("username"));
				found.setDescription(rs.getString("description"));
				found.setStatus(rs.getString("status"));
				found.setCreatedat(rs.getString("createdat"));
				return found;
			}
		}
	}

	public QualityCheckingBean getQualitySpecInvoiceDetailsSiNo(Connection con, QualityCheckingBean bean)
			throws SQLException {
		String sql = "select qcspseid,acadid,invfaid,depid,qureid,genitemid,invid,username,"
				+ "description,status,createdat from qualitycheckspecserino where acadid=? and "
				+ "depid=? and qureid=? and genitemid=? and invid=? and invfaid=? and invpropsnid=?";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, bean.getAcadid());
			ps.setString(2, bean.getDepid());
			ps.setString(3, bean.getQureid());
			ps.setString(4, bean.getGenitemid());
			ps.setString(5, bean.getInvid());
			ps.setString(6, bean.getInvfaid());
			ps.setString(7, bean.getInvpropsnid());
			try (ResultSet rs = ps.executeQuery()) {
				if (!rs.next()) {
					return null;
				}
				QualityCheckingBean found = new QualityCheckingBean();
				found.setQcspseid(rs.getString("qcspseid"));
				found.setAcadid(rs.getString("acadid"));
				found.setDepid(rs.getString("depid"));
				found.setQureid(rs.getString("qureid"));
				found.setGenitemid(rs.getString("genitemid"));
				found.setInvid(rs.getString("invid"));
				found.setInvfaid(rs.getString("invfaid"));
				found.setUsername(rs.getString("username"));
				found.setDescription(rs.getString("description"));
				found.setStatus(rs.getString("status"));
				found.setCreatedat(rs.getString("createdat"));
				return found;
			}
		}
	}

	public List<QualityCheckingBean> getInvfaidDetails(Connection con, QualityCheckingBean bean) throws SQLException {
		if (bean == null) {
			throw new IllegalArgumentException("Quality check search details are required.");
		}
		StringBuilder sql = new StringBuilder("select invid,invfaid,acadid,depid,qureid,genitemid from invoicedetails");
		List<String> conditions = new ArrayList<>();
		List<String> parameters = new ArrayList<>();
		addCondition(conditions, parameters, "acadid", bean.getAcadid());
		addCondition(conditions, parameters, "depid", bean.getDepid());
		addCondition(conditions, parameters, "qureid", bean.getQureid());
		addCondition(conditions, parameters, "genitemid", bean.getGenitemid());
		addCondition(conditions, parameters, "invid", bean.getInvid());
		if (conditions.isEmpty()) {
			throw new IllegalArgumentException("At least one search value is required.");
		}
		sql.append(" where ").append(String.join(" and ", conditions));
		List<QualityCheckingBean> results = new ArrayList<>();
		try (PreparedStatement ps = con.prepareStatement(sql.toString())) {
			for (int i = 0; i < parameters.size(); i++) {
				ps.setString(i + 1, parameters.get(i));
			}
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					QualityCheckingBean found = new QualityCheckingBean();
					found.setInvid(rs.getString("invid"));
					found.setInvfaid(rs.getString("invfaid"));
					found.setAcadid(rs.getString("acadid"));
					found.setDepid(rs.getString("depid"));
					found.setQureid(rs.getString("qureid"));
					found.setGenitemid(rs.getString("genitemid"));
					results.add(found);
				}
			}
		}
		return results;
	}

	public List<QualityCheckingBean> getGenItemQualityCheckDetails(Connection con, QualityCheckingBean bb) {
		List<QualityCheckingBean> results = new ArrayList<>();
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		StringBuilder sql = new StringBuilder("SELECT qc.qcid, qc.acadid, qc.depid, qc.qureid, "
				+ "qc.genitemid, qc.invid, qc.dfctprodcnt, "
				+ "qc.description AS qcdescription, qc.status AS qcstatus, "
				+ "qc.username AS qcusername, qc.createdat AS qccreatedat, "
				+ "gmi.itmmdlimgid, gmi.filename AS modelimagefilename,gmi.itemcode, "
				+ "id.vdrid, id.invfaid, id.rate, id.igst, id.hsnid,id.remqty, "
				+ "id.quantity, id.unit, id.discount, id.totalamount, id.gstrate, id.gstid, "
				+ "gi.genitem, gi.photo, vdr.businessname, hd.hsncode, "
				+ "gst.gstpercentage, vii.invdate, vii.invqty, vii.grandtotamt, vii.invno, "
				+ "vp.invitpropid, gp.propertyname, vp.propvalue from qualitychecking AS qc "
				+ "INNER JOIN invoicedetails AS id ON id.invid = qc.invid AND id.genitemid = qc.genitemid "
				+ "INNER JOIN genericitem AS gi ON gi.genitemid = qc.genitemid "
				+ "INNER JOIN hsndetails AS hd ON hd.hsnid = id.hsnid "
				+ "INNER JOIN gstdetails AS gst ON gst.gstid = id.gstid "
				+ "INNER JOIN vendorprofile AS vdr ON vdr.vdrid = id.vdrid "
				+ "LEFT JOIN vdrinvinfos AS vii ON vii.qureid = qc.qureid "
				+ "LEFT JOIN vdrinvitemproperties AS vp "
				+ "ON vp.invid = qc.invid AND vp.genitemid = qc.genitemid "
				+ "LEFT JOIN genericitemproperties AS gp ON gp.gitpid = vp.gitpid "
				+ "LEFT JOIN genitemmodelimages AS gmi "
				+ "ON gmi.genitemid = qc.genitemid AND gmi.invid = qc.invid ");
		if (bb != null) {
			if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
				conditions.add("qc.acadid = ?");
				parameters.add(bb.getAcadid());
			}
			if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
				conditions.add("qc.depid = ?");
				parameters.add(bb.getDepid());
			}
			if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
				conditions.add("qc.qureid = ?");
				parameters.add(bb.getQureid());
			}
			if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
				conditions.add("qc.invid = ?");
				parameters.add(bb.getInvid());
			}
			if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
				conditions.add("qc.genitemid = ?");
				parameters.add(bb.getGenitemid());
			}
		}
		if (!conditions.isEmpty()) {
			sql.append(" WHERE ").append(String.join(" AND ", conditions));
		}
		sql.append(" ORDER BY qc.qcid DESC");
		try (PreparedStatement ps = con.prepareStatement(sql.toString())) {
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					QualityCheckingBean bean = new QualityCheckingBean();
					bean.setQcid(rs.getString("qcid"));
					bean.setAcadid(rs.getString("acadid"));
					bean.setDepid(rs.getString("depid"));
					bean.setQureid(rs.getString("qureid"));
					bean.setGenitemid(rs.getString("genitemid"));
					bean.setInvid(rs.getString("invid"));
					bean.setDfctprodcnt(rs.getString("dfctprodcnt"));
					bean.setQcdescription(rs.getString("qcdescription"));
					bean.setQcstatus(rs.getString("qcstatus"));
					bean.setQcusername(rs.getString("qcusername"));
					bean.setQccreatedat(rs.getString("qccreatedat"));
					// Related invoice and item details
					bean.setVdrid(rs.getString("vdrid"));
					bean.setInvfaid(rs.getString("invfaid"));
					bean.setItemname(rs.getString("genitem"));
					bean.setItemphoto(rs.getString("photo"));
					bean.setBusinessname(rs.getString("businessname"));
					bean.setInvrate(rs.getString("rate"));
					bean.setIgstpercentage(rs.getString("igst"));
					bean.setHsnid(rs.getString("hsnid"));
					bean.setHsncode(rs.getString("hsncode"));
					bean.setInvqty(rs.getString("quantity"));
					bean.setInvunit(rs.getString("unit"));
					bean.setInvdiscount(rs.getString("discount"));
					bean.setTotalamount(rs.getString("totalamount"));
					bean.setGstrate(rs.getString("gstrate"));
					bean.setGstid(rs.getString("gstid"));
					bean.setGstpercentage(rs.getString("gstpercentage"));
					// Vendor invoice information
					bean.setInvdate(rs.getString("invdate"));
					bean.setInvoiceno(rs.getString("invno"));
					bean.setInvgrdqty(rs.getString("invqty"));
					bean.setInvgrdtotal(rs.getString("grandtotamt"));
					bean.setRemainingcount(rs.getString("id.remqty"));
					// Item properties
					bean.setInvitpropid(rs.getString("invitpropid"));
					bean.setItempropertyname(rs.getString("propertyname"));
					bean.setPropvalue(rs.getString("propvalue"));
					bean.setItemmodelimage(rs.getString("modelimagefilename"));
					bean.setItemcode(rs.getString("gmi.itemcode"));
					results.add(bean);
				}
			}
		} catch (SQLException e) {
			log.error("Error retrieving quality-checking details: " + e.getMessage(), e);
		}

		return results;
	}

	public String updateQualtyCheckDeftProDetl(Connection con, QualityCheckingBean beanValue) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		String qcid = null;
		String description = null;
		String defectprod = null;
		try {
			if (beanValue == null) {
				return "INVALID_REQUEST";
			}
			qcid = beanValue.getQcid();
			description = beanValue.getDescription();
			defectprod = beanValue.getDefectproduct();
			log.debug("Starting quality checking Generic Item validation. qcid ", qcid);
			String updateQuery = "update qualitychecking set dfctprodcnt = ?,description=? where qcid = ?";
			ps = con.prepareStatement(updateQuery);
			ps.setString(1, defectprod);
			ps.setString(2, description);
			ps.setString(3, qcid);
			int count = ps.executeUpdate();
			if (count > 0) {
				log.info("Generic Item Quality Check has been updated successfully. qcid rows modified: {}", qcid,
						count);
				return "SUCCESS";
			}
			log.warn("No rows updated for qcid: {}", qcid);
			return "FAILED_TO_UPDATE";
		} catch (Exception e) {
			log.error("Error while validating/updating Quality Check. qcid ", qcid, e);
			return "SYSTEM_ERROR";
		} finally {
			close(rs);
			close(ps);
		}
	}

	public List<QualityCheckingBean> getQuaityControlItemwiseSerialNoDetl(Connection con, QualityCheckingBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<QualityCheckingBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("SELECT qcs.qcseid, qcs.acadid, qcs.depid,"
				+ "qcs.qureid, qcs.genitemid, qcs.invid, qcs.invfaid, qcs.invsnid, "
				+ "qcs.dfctprodcnt, qcs.description AS qc_description, "
				+ "qcs.status AS qc_status, qcs.username AS qc_username, qcs.createdat AS qc_createdat, "
				+ "id.vdrid, id.username, id.status, id.createdat, "
				+ "id.rate, id.igst, id.hsnid, id.quantity, id.unit, "
				+ "id.discount, id.totalamount, id.gstrate, id.gstid,gi.genitem, gi.photo, vdr.businessname, "
				+ "hd.hsncode, gst.gstid, gst.gstpercentage, vii.invdate, vii.invqty, vii.grandtotamt, vii.invno, "
				+ "sn.invsnid, sn.serialno, sn.description AS serial_desc FROM qualitycheckserino AS qcs "
				+ "INNER JOIN invoicedetails AS id ON id.invid = qcs.invid AND id.qureid = qcs.qureid AND "
				+ "id.genitemid = qcs.genitemid INNER JOIN genericitem AS gi ON gi.genitemid = qcs.genitemid "
				+ "INNER JOIN hsndetails AS hd ON hd.hsnid = id.hsnid INNER JOIN gstdetails AS gst "
				+ "ON gst.gstid = id.gstid INNER JOIN vendorprofile AS vdr "
				+ "ON vdr.vdrid = id.vdrid LEFT JOIN vdrinvinfos AS vii "
				+ "ON vii.qureid = qcs.qureid INNER JOIN invitemserialnos AS sn "
				+ "ON sn.invsnid = qcs.invsnid AND sn.qureid = qcs.qureid AND sn.genitemid = qcs.genitemid");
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
				conditions.add("id.qureid = ?");
				parameters.add(bb.getQureid());
			}
			if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
				conditions.add("id.vdrid = ?");
				parameters.add(bb.getVdrid());
			}
			if (bb.getInvfaid() != null && !bb.getInvfaid().isEmpty()) {
				conditions.add("id.invfaid = ?");
				parameters.add(bb.getInvfaid());
			}
			if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
				conditions.add("id.invid = ?");
				parameters.add(bb.getInvid());
			}
			if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
				conditions.add("id.genitemid = ?");
				parameters.add(bb.getGenitemid());
			}
		}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions));
		}
		try {
			ps = con.prepareStatement(sqlBuilder.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				QualityCheckingBean currentBb = new QualityCheckingBean();
				currentBb.setQcseid(rs.getString("qcs.qcseid"));
				currentBb.setInvid(rs.getString("invid"));
				currentBb.setQureid(rs.getString("qureid"));
				currentBb.setGenitemid(rs.getString("genitemid"));
				currentBb.setVdrid(rs.getString("vdrid"));
				currentBb.setInvfaid(rs.getString("invfaid"));
				currentBb.setUsername(rs.getString("username"));
				currentBb.setStatus(rs.getString("status"));
				currentBb.setCreatedat(rs.getString("createdat"));
				currentBb.setItemname(rs.getString("genitem"));
				currentBb.setItemphoto(rs.getString("photo"));
				currentBb.setBusinessname(rs.getString("businessname"));
				currentBb.setInvsnid(rs.getString("sn.invsnid"));
				currentBb.setSerialno(rs.getString("sn.serialno"));
				currentBb.setDescription(rs.getString("serial_desc"));
				currentBb.setInvdate(rs.getString("invdate"));
				String datevalue = currentBb.getInvdate();
				if (datevalue != null) {
					String formattedDate = DateConverter.convertDateFormat(datevalue);
					currentBb.setInvdate(formattedDate);
				}
				currentBb.setInvoiceno(rs.getString("invno"));
				currentBb.setInvgrdqty(rs.getString("invqty"));
				currentBb.setInvgrdtotal(rs.getString("grandtotamt"));
				currentBb.setInvrate(rs.getString("rate"));
				currentBb.setIgstpercentage(rs.getString("igst"));
				currentBb.setHsnid(rs.getString("hsnid"));
				currentBb.setHsncode(rs.getString("hsncode"));
				currentBb.setInvqty(rs.getString("quantity"));
				currentBb.setInvunit(rs.getString("unit"));
				currentBb.setInvdiscount(rs.getString("discount"));
				currentBb.setTotalamount(rs.getString("totalamount"));
				currentBb.setGstrate(rs.getString("gstrate"));
				currentBb.setGstid(rs.getString("gstid"));
				currentBb.setGstpercentage(rs.getString("gstpercentage"));
				currentBb.setQcdescription(rs.getString("qc_description"));
				currentBb.setDefectproduct(rs.getString("qcs.dfctprodcnt"));
				baseClasses.add(currentBb);
			}
		} catch (SQLException e) {
			log.error("Error retrieving Quality Check serial number details: " + e.getMessage());
		} finally {
			if (rs != null)
				try {
					rs.close();
				} catch (SQLException ignored) {
				}
			if (ps != null)
				try {
					ps.close();
				} catch (SQLException ignored) {
				}
		}
		return baseClasses;
	}

	public String deleteGenItemSerialNoQC(Connection con, QualityCheckingBean beanValue) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		String qcseid = null;
		try {
			if (beanValue == null) {
				return "INVALID_REQUEST";
			}
			qcseid = beanValue.getQcseid();
			if (qcseid == null || qcseid.trim().isEmpty()) {
				return "INVALID_REQUEST";
			}
			String deleteQuery = "delete from qualitycheckserino where qcseid = ?";
			ps = con.prepareStatement(deleteQuery);
			ps.setString(1, qcseid);
			int count = ps.executeUpdate();
			if (count > 0) {
				log.info("Quality Check serial number details deleted successfully. qcseid ", qcseid, count);
				return "SUCCESS";
			}
			log.warn("No rows modified while deleting Quality Check serial number. qcseid: {}", qcseid);
			return "FAILED_TO_DELETE";
		} catch (Exception e) {
			log.error("Error while deleting Quality Check serial number. qcseid: {}", qcseid, e);
			return "SYSTEM_ERROR";
		} finally {
			close(rs);
			close(ps);
		}
	}

	public String deleteGenItemSpecSerialNoQC(Connection con, QualityCheckingBean beanValue) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		String qcspseid = null;
		try {
			if (beanValue == null) {
				return "INVALID_REQUEST";
			}
			qcspseid = beanValue.getQcspseid();
			if (qcspseid == null || qcspseid.trim().isEmpty()) {
				return "INVALID_REQUEST";
			}
			String deleteQuery = "delete from qualitycheckspecserino where qcspseid = ?";
			ps = con.prepareStatement(deleteQuery);
			ps.setString(1, qcspseid);
			int count = ps.executeUpdate();
			if (count > 0) {
				log.info("Quality Check serial number (Specification) details deleted successfully. qcspseid ",
						qcspseid, count);
				return "SUCCESS";
			}
			log.warn("No rows modified while deleting Quality Check serial number (Specification). qcspseid: {}",
					qcspseid);
			return "FAILED_TO_DELETE";
		} catch (Exception e) {
			log.error("Error while deleting Quality Check serial number (Specification). qcspseid: {}", qcspseid, e);
			return "SYSTEM_ERROR";
		} finally {
			close(rs);
			close(ps);
		}
	}

	public List<QualityCheckingBean> getQualtyCntlItmSpecSlNoDetl(Connection con, QualityCheckingBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<QualityCheckingBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("SELECT " + "qcs.qcspseid AS qcspseid, "
				+ "qcs.acadid AS qc_acadid, " + "qcs.depid AS qc_depid, " + "qcs.qureid AS qc_qureid, "
				+ "qcs.genitemid AS qc_genitemid, " + "qcs.invid AS qc_invid, " + "qcs.invfaid AS qc_invfaid, "
				+ "qcs.invpropsnid AS qc_invpropsnid, " + "qcs.dfctprodcnt AS qc_dfctprodcnt, "
				+ "qcs.description AS qc_description, " + "qcs.status AS qc_status, " + "qcs.username AS qc_username, "
				+ "qcs.createdat AS qc_createdat, "
				+ "id.vdrid AS vdrid, id.username AS inv_username, " + "id.status AS inv_status, "
				+ "id.createdat AS inv_createdat, id.rate AS rate, " + "id.igst AS igst, " + "id.hsnid AS hsnid, "
				+ "id.quantity AS quantity, id.unit AS unit, " + "id.discount AS discount, "
				+ "id.totalamount AS totalamount, id.gstrate AS gstrate, " + "id.gstid AS gstid, "
				+ "gi.genitem AS genitem, gi.photo AS photo, "
				+ "vdr.businessname AS businessname, "
				+ "hd.hsncode AS hsncode, "
				+ "gst.gstid AS gst_gstid, gst.gstpercentage AS gstpercentage, "
				+ "vii.invdate AS invdate, vii.invqty AS invqty, " + "vii.grandtotamt AS grandtotamt, "
				+ "vii.invno AS invno,sn.serialno, "
				+ "sn.invpropsnid AS sn_invpropsnid "
				+ "FROM qualitycheckspecserino AS qcs "
				+ "INNER JOIN invoicedetails AS id ON id.invid = qcs.invid " + "AND id.qureid = qcs.qureid "
				+ "AND id.genitemid = qcs.genitemid "
				+ "INNER JOIN genericitem AS gi ON gi.genitemid = qcs.genitemid "
				+ "INNER JOIN hsndetails AS hd ON hd.hsnid = id.hsnid "
				+ "INNER JOIN gstdetails AS gst ON gst.gstid = id.gstid "
				+ "INNER JOIN vendorprofile AS vdr ON vdr.vdrid = id.vdrid "
				+ "LEFT JOIN vdrinvinfos AS vii ON vii.qureid = qcs.qureid " + "AND vii.invid = qcs.invid "
				+ "INNER JOIN invitemspecserialnos AS sn ON sn.invpropsnid = qcs.invpropsnid "
				+ "AND sn.qureid = qcs.qureid AND sn.invid = qcs.invid ");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
				conditions.add("qcs.acadid = ?");
				parameters.add(bb.getAcadid());
			}
			if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
				conditions.add("qcs.depid = ?");
				parameters.add(bb.getDepid());
			}
			if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
				conditions.add("qcs.qureid = ?");
				parameters.add(bb.getQureid());
			}
			if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
				conditions.add("id.vdrid = ?");
				parameters.add(bb.getVdrid());
			}
			if (bb.getInvfaid() != null && !bb.getInvfaid().isEmpty()) {
				conditions.add("qcs.invfaid = ?");
				parameters.add(bb.getInvfaid());
			}
			if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
				conditions.add("qcs.invid = ?");
				parameters.add(bb.getInvid());
			}
			if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
				conditions.add("qcs.genitemid = ?");
				parameters.add(bb.getGenitemid());
			}
			if (bb.getQcspseid() != null && !bb.getQcspseid().isEmpty()) {
				conditions.add("qcs.qcspseid = ?");
				parameters.add(bb.getQcspseid());
			}
		}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions));
		}
		try {
			ps = con.prepareStatement(sqlBuilder.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				QualityCheckingBean currentBb = new QualityCheckingBean();
				currentBb.setQcspseid(rs.getString("qcspseid"));
				currentBb.setInvid(rs.getString("qc_invid"));
				currentBb.setQureid(rs.getString("qc_qureid"));
				currentBb.setGenitemid(rs.getString("qc_genitemid"));
				currentBb.setVdrid(rs.getString("vdrid"));
				currentBb.setInvfaid(rs.getString("qc_invfaid"));
				currentBb.setUsername(rs.getString("qc_username"));
				currentBb.setStatus(rs.getString("qc_status"));
				currentBb.setCreatedat(rs.getString("qc_createdat"));
				currentBb.setItemname(rs.getString("genitem"));
				currentBb.setItemphoto(rs.getString("photo"));
				currentBb.setBusinessname(rs.getString("businessname"));
				currentBb.setInvpropsnid(rs.getString("sn_invpropsnid"));
				currentBb.setInvdate(rs.getString("invdate"));
				String datevalue = currentBb.getInvdate();
				if (datevalue != null) {
					String formattedDate = DateConverter.convertDateFormat(datevalue);
					currentBb.setInvdate(formattedDate);
					}
				currentBb.setInvoiceno(rs.getString("invno"));
				currentBb.setInvgrdqty(rs.getString("invqty"));
				currentBb.setInvgrdtotal(rs.getString("grandtotamt"));
				currentBb.setInvrate(rs.getString("rate"));
				currentBb.setIgstpercentage(rs.getString("igst"));
				currentBb.setHsnid(rs.getString("hsnid"));
				currentBb.setHsncode(rs.getString("hsncode"));
				currentBb.setInvqty(rs.getString("quantity"));
				currentBb.setInvunit(rs.getString("unit"));
				currentBb.setInvdiscount(rs.getString("discount"));
				currentBb.setTotalamount(rs.getString("totalamount"));
				currentBb.setGstrate(rs.getString("gstrate"));
				currentBb.setGstid(rs.getString("gstid"));
				currentBb.setGstpercentage(rs.getString("gstpercentage"));
				currentBb.setQcdescription(rs.getString("qc_description"));
				currentBb.setDefectproduct(rs.getString("qc_dfctprodcnt"));
				currentBb.setSerialno(rs.getString("sn.serialno"));
				baseClasses.add(currentBb);
			}
		} catch (SQLException e) {
			log.error("Error retrieving Quality Check specification serial number details: " + e.getMessage(), e);
		} finally {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException ignored) {
				}
			}
			if (ps != null) {
				try {
					ps.close();
				} catch (SQLException ignored) {
				}
			}
		}
		return baseClasses;
	}

	public List<QualityCheckingBean> getQualityCheckingReportDetails(
	        Connection con, QualityCheckingBean bb) {
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    List<QualityCheckingBean> baseClasses = new ArrayList<>();
	    StringBuilder sqlBuilder = new StringBuilder(
	        "SELECT qcs.qcid AS qcid,q.quotationno,q.datevalue,ia.invoiceno,vi.invdate, " +
	        "qcs.acadid AS qc_acadid,a.academicyear,qcs.depid AS qc_depid,d.departmentname, " +
	        "qcs.qureid AS qc_qureid,qcs.genitemid AS qc_genitemid, " +
	        "qcs.invid AS qc_invid,qcs.dfctprodcnt AS qc_dfctprodcnt, " +
	        "qcs.description AS qc_description,qcs.status AS qc_status, " +
	        "qcs.username AS qc_username,qcs.createdat AS qc_createdat, " +
	        "id.vdrid AS vdrid,id.username AS inv_username, " +
	        "id.status AS inv_status,id.createdat AS inv_createdat, " +
	        "id.rate AS rate,id.igst AS igst,id.hsnid AS hsnid, " +
	        "id.quantity AS quantity,id.unit AS unit,id.discount AS discount, " +
	        "id.totalamount AS totalamount,id.gstrate AS gstrate, " +
	        "id.gstid AS gstid,gi.genitem AS genitem, " +
	        "gi.photo AS photo,vdr.businessname AS businessname,vdr.gstno,vdr.contactperson, " +
	        "hd.hsncode AS hsncode,gst.gstpercentage AS gstpercentage, " +
	        "vii.invdate AS invdate, vii.invqty AS invqty, " +
	        "vii.grandtotamt AS grandtotamt,vii.invno AS invno, " +
	        "props.item_properties AS item_properties " +
	        "from qualitychecking AS qcs " +
	        "INNER JOIN invoicedetails AS id " +
	        "ON id.invid = qcs.invid AND id.qureid = qcs.qureid " +
	        "AND id.genitemid = qcs.genitemid "+
	        "LEFT JOIN invfileattach AS ia ON ia.invfaid = id.invfaid " +
	        "left join vdrinvinfos as vi on vi.invid=id.invid "+
	        "INNER JOIN academicyear AS a on a.acadid=qcs.acadid "+
	        "inner join departmenttype as d on d.depid=qcs.depid "+
	        "INNER JOIN genericitem AS gi " +
	        "ON gi.genitemid = qcs.genitemid " +
	        "inner join quotationregister as q on q.qureid=qcs.qureid "+
	        "LEFT JOIN hsndetails AS hd " +
	        "ON hd.hsnid = id.hsnid LEFT JOIN gstdetails AS gst " +
	        "ON gst.gstid = id.gstid INNER JOIN vendorprofile AS vdr " +
	        "ON vdr.vdrid = id.vdrid LEFT JOIN vdrinvinfos AS vii " +
	        "ON vii.qureid = qcs.qureid AND vii.invid = qcs.invid " +
	        "LEFT JOIN ( SELECT vip.invid, vip.qureid, vip.genitemid, " +
	        " GROUP_CONCAT(DISTINCT CONCAT(gp.propertyname, ': ', vip.propvalue) " +
	        " SEPARATOR ', ') AS item_properties FROM vdrinvitemproperties AS vip " +
	        " INNER JOIN genericitemproperties AS gp ON gp.gitpid = vip.gitpid " +
	        "    GROUP BY vip.invid, vip.qureid, vip.genitemid " +
	        ") AS props " +
	        "ON props.invid = qcs.invid AND props.qureid = qcs.qureid " +
	        "AND props.genitemid = qcs.genitemid ");
	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();
	    if (bb != null) {
	        if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	            conditions.add("qcs.acadid = ?");
	            parameters.add(bb.getAcadid());
	        }
	        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	            conditions.add("qcs.depid = ?");
	            parameters.add(bb.getDepid());
	        }
	        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	            conditions.add("qcs.qureid = ?");
	            parameters.add(bb.getQureid());
	        }
	        if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
	            conditions.add("vdr.vdrid = ?");
	            parameters.add(bb.getVdrid());
	        }
	        if (bb.getInvfaid() != null && !bb.getInvfaid().isEmpty()) {
	            conditions.add("id.invfaid = ?");
	            parameters.add(bb.getInvfaid());
	        }
	        if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	            conditions.add("qcs.invid = ?");
	            parameters.add(bb.getInvid());
	        }
	        if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	            conditions.add("qcs.genitemid = ?");
	            parameters.add(bb.getGenitemid());
	        }
	        if (bb.getQcid() != null && !bb.getQcid().isEmpty()) {
	            conditions.add("qcs.qcid = ?");
	            parameters.add(bb.getQcid());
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
	        while (rs.next()) {
	            QualityCheckingBean currentBb = new QualityCheckingBean();
	            currentBb.setQcid(rs.getString("qcid"));
	            currentBb.setInvid(rs.getString("qc_invid"));
	            currentBb.setQureid(rs.getString("qc_qureid"));
	            currentBb.setGenitemid(rs.getString("qc_genitemid"));
	            currentBb.setVdrid(rs.getString("vdrid"));
	            currentBb.setUsername(rs.getString("qc_username"));
	            currentBb.setStatus(rs.getString("qc_status"));
	            currentBb.setCreatedat(rs.getString("qc_createdat"));
	            currentBb.setItemname(rs.getString("genitem"));
	            currentBb.setItemphoto(rs.getString("photo"));
	            currentBb.setBusinessname(rs.getString("businessname"));
	            currentBb.setInvdate(rs.getString("invdate"));
	            String datevalue = currentBb.getInvdate();
	            if (datevalue != null){
	                currentBb.setInvdate(DateConverter.convertDateFormat(datevalue));
	            }
	            currentBb.setInvoiceno(rs.getString("invno"));
	            currentBb.setInvgrdqty(rs.getString("invqty"));
	            currentBb.setInvgrdtotal(rs.getString("grandtotamt"));
	            currentBb.setInvrate(rs.getString("rate"));
	            currentBb.setIgstpercentage(rs.getString("igst"));
	            currentBb.setHsnid(rs.getString("hsnid"));
	            currentBb.setHsncode(rs.getString("hsncode"));
	            currentBb.setInvqty(rs.getString("quantity"));
	            currentBb.setInvunit(rs.getString("unit"));
	            currentBb.setInvdiscount(rs.getString("discount"));
	            currentBb.setTotalamount(rs.getString("totalamount"));
	            currentBb.setGstrate(rs.getString("gstrate"));
	            currentBb.setGstid(rs.getString("gstid"));
	            currentBb.setVendorgstno(rs.getString("vdr.gstno"));
	            currentBb.setGstpercentage(rs.getString("gstpercentage"));
	            currentBb.setQcdescription(rs.getString("qc_description"));
	            currentBb.setDefectproduct(rs.getString("qc_dfctprodcnt"));
	            currentBb.setItemproperties(rs.getString("item_properties"));
	            currentBb.setQuotationno(rs.getString("q.quotationno"));
	            currentBb.setQuotationdate(rs.getString("q.datevalue"));
	            currentBb.setAcademicyear(rs.getString("a.academicyear"));
	            currentBb.setDepartmenttype(rs.getString("d.departmentname"));
	            currentBb.setMkjcinvoiceno(rs.getString("ia.invoiceno"));
	            currentBb.setInvoicedate(rs.getString("vi.invdate"));
	            currentBb.setVendorcontactperson(rs.getString("vdr.contactperson"));
	            currentBb.setGenericitemname(rs.getString("genitem"));
	            baseClasses.add(currentBb);
	        	}
	    } catch (SQLException e) {
	        log.error("Error retrieving quality checking report details: "
	                + e.getMessage(), e);
	    } finally {
	        if (rs != null) {
	            try {
	                rs.close();
	            } catch (SQLException ignored) {
	            }
	        }
	        if (ps != null) {
	            try {
	                ps.close();
	            } catch (SQLException ignored) {
	            }
	        }
	    }

	    return baseClasses;
	}
	
	public List<QualityCheckingBean> getQualityCheckingSerialNoDetails(
	        Connection con, QualityCheckingBean bb) {
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    List<QualityCheckingBean> baseClasses = new ArrayList<>();
	    StringBuilder sqlBuilder = new StringBuilder(
	        "SELECT qcs.qcseid AS qcseid, " +
	        "qcs.acadid AS qc_acadid, a.academicyear AS academicyear, " +
	        "qcs.depid AS qc_depid, d.departmentname AS departmentname, " +
	        "qcs.qureid AS qc_qureid, q.quotationno AS quotationno, " +
	        "q.datevalue AS quotationdate,qcs.genitemid AS qc_genitemid, " +
	        "qcs.invid AS qc_invid,qcs.invfaid AS qc_invfaid, " +
	        "qcs.invsnid AS qc_invsnid, sn.serialno AS serialno, " +
	        "qcs.dfctprodcnt AS qc_dfctprodcnt,qcs.description AS qc_description,"+ 
	        "qcs.status AS qc_status,qcs.username AS qc_username,qcs.createdat AS qc_createdat, " +
	        "id.vdrid AS vdrid,id.rate AS rate, id.igst AS igst, id.hsnid AS hsnid, " +
	        "id.quantity AS quantity, id.unit AS unit,id.discount AS discount, "+
	        "id.totalamount AS totalamount,id.gstrate AS gstrate, id.gstid AS gstid, " +
	        "gi.genitem AS genitem, gi.photo AS photo, " +
	        "vdr.businessname AS businessname, " +
	        "vdr.gstno AS gstno, vdr.contactperson AS contactperson, " +
	        "hd.hsncode AS hsncode, gst.gstpercentage AS gstpercentage, " +
	        "ia.invoiceno AS invoiceno, vi.invdate AS invdate, vi.invqty AS invqty, vi.invno," +
	        "vi.grandtotamt AS grandtotamt,props.item_properties AS item_properties " +
	        "from qualitycheckserino AS qcs inner join invoicedetails AS id " +
	        "on id.invid = qcs.invid and id.qureid = qcs.qureid " +
	        "AND id.genitemid = qcs.genitemid " +
	        "INNER JOIN academicyear AS a ON a.acadid = qcs.acadid " +
	        "INNER JOIN departmenttype AS d ON d.depid = qcs.depid " +
	        "INNER JOIN quotationregister AS q ON q.qureid = qcs.qureid " +
	        "INNER JOIN genericitem AS gi ON gi.genitemid = qcs.genitemid " +
	        "LEFT JOIN invfileattach AS ia ON ia.invfaid = qcs.invfaid " +
	        "LEFT JOIN invitemserialnos AS sn ON sn.invsnid = qcs.invsnid " +
	        "AND sn.invid = qcs.invid AND sn.qureid = qcs.qureid " +
	        "LEFT JOIN hsndetails AS hd ON hd.hsnid = id.hsnid " +
	        "LEFT JOIN gstdetails AS gst ON gst.gstid = id.gstid " +
	        "INNER JOIN vendorprofile AS vdr ON vdr.vdrid = id.vdrid " +
	        "LEFT JOIN vdrinvinfos AS vi ON vi.qureid = qcs.qureid " +
	        "AND vi.invid = qcs.invid LEFT JOIN ( " +
	        "SELECT vip.invid, vip.qureid, vip.genitemid, " +
	        "           GROUP_CONCAT(DISTINCT CONCAT(gp.propertyname, ': ', vip.propvalue) " +
	        "           SEPARATOR ', ') AS item_properties " +
	        "    FROM vdrinvitemproperties AS vip " +
	        "    INNER JOIN genericitemproperties AS gp " +
	        "        ON gp.gitpid = vip.gitpid " +
	        "    GROUP BY vip.invid, vip.qureid, vip.genitemid ) "+
	        "AS props ON props.invid = qcs.invid AND props.qureid = qcs.qureid " +
	        "AND props.genitemid = qcs.genitemid ");
	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();
	    if (bb != null) {
	        if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	            conditions.add("qcs.acadid = ?");
	            parameters.add(bb.getAcadid());
	        }
	        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	            conditions.add("qcs.depid = ?");
	            parameters.add(bb.getDepid());
	        }
	        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	            conditions.add("qcs.qureid = ?");
	            parameters.add(bb.getQureid());
	        }
	        if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
	            conditions.add("id.vdrid = ?");
	            parameters.add(bb.getVdrid());
	        }
	        if (bb.getInvfaid() != null && !bb.getInvfaid().isEmpty()) {
	            conditions.add("qcs.invfaid = ?");
	            parameters.add(bb.getInvfaid());
	        }
	        if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	            conditions.add("qcs.invid = ?");
	            parameters.add(bb.getInvid());
	        }
	        if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	            conditions.add("qcs.genitemid = ?");
	            parameters.add(bb.getGenitemid());
	        }
	        if (bb.getQcseid() != null && !bb.getQcseid().isEmpty()) {
	            conditions.add("qcs.qcseid = ?");
	            parameters.add(bb.getQcseid());
	        }
	    }
	    if (!conditions.isEmpty()) {
	        sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions));
	    }
	    sqlBuilder.append(" ORDER BY qcs.qcseid DESC");
	    try {
	        ps = con.prepareStatement(sqlBuilder.toString());
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        rs = ps.executeQuery();
	        while (rs.next()) {
	            QualityCheckingBean currentBb = new QualityCheckingBean();
	            currentBb.setQcseid(rs.getString("qcseid"));
	            currentBb.setInvid(rs.getString("qc_invid"));
	            currentBb.setQureid(rs.getString("qc_qureid"));
	            currentBb.setGenitemid(rs.getString("qc_genitemid"));
	            currentBb.setInvfaid(rs.getString("qc_invfaid"));
	            currentBb.setVdrid(rs.getString("vdrid"));
	            currentBb.setUsername(rs.getString("qc_username"));
	            currentBb.setStatus(rs.getString("qc_status"));
	            currentBb.setCreatedat(rs.getString("qc_createdat"));
	            currentBb.setItemname(rs.getString("genitem"));
	            currentBb.setItemphoto(rs.getString("photo"));
	            currentBb.setBusinessname(rs.getString("businessname"));
	            currentBb.setVendorgstno(rs.getString("gstno"));
	            currentBb.setVendorcontactperson(rs.getString("contactperson"));
	            currentBb.setInvoiceno(rs.getString("vi.invno"));
	            currentBb.setInvdate(rs.getString("invdate"));
	            String invoiceDate = currentBb.getInvdate();
	            if (invoiceDate != null) {currentBb.setInvdate(DateConverter.convertDateFormat(invoiceDate));}
	            currentBb.setQuotationno(rs.getString("quotationno"));
	            currentBb.setQuotationdate(rs.getString("quotationdate"));
	            currentBb.setAcademicyear(rs.getString("academicyear"));
	            currentBb.setDepartmenttype(rs.getString("departmentname"));
	            currentBb.setInvgrdqty(rs.getString("invqty"));
	            currentBb.setInvgrdtotal(rs.getString("grandtotamt"));
	            currentBb.setInvrate(rs.getString("rate"));
	            currentBb.setIgstpercentage(rs.getString("igst"));
	            currentBb.setHsnid(rs.getString("hsnid"));
	            currentBb.setHsncode(rs.getString("hsncode"));
	            currentBb.setInvqty(rs.getString("quantity"));
	            currentBb.setInvunit(rs.getString("unit"));
	            currentBb.setInvdiscount(rs.getString("discount"));
	            currentBb.setTotalamount(rs.getString("totalamount"));
	            currentBb.setGstrate(rs.getString("gstrate"));
	            currentBb.setGstid(rs.getString("gstid"));
	            currentBb.setGstpercentage(rs.getString("gstpercentage"));
	            currentBb.setQcdescription(rs.getString("qc_description"));
	            currentBb.setDefectproduct(rs.getString("qc_dfctprodcnt"));
	            currentBb.setSerialno(rs.getString("serialno"));
	            currentBb.setItemproperties(rs.getString("item_properties"));
	            currentBb.setMkjcinvoiceno(rs.getString("ia.invoiceno"));
	            currentBb.setInvoicedate(rs.getString("vi.invdate"));
	            currentBb.setGenericitemname(rs.getString("genitem"));
	            baseClasses.add(currentBb);
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving quality checking serial number report details: "+ e.getMessage(), e);
	    } finally {
	        if (rs != null) {
	            	try {
	            		rs.close();
	            	} catch (SQLException ignored) {
	            	}
	        	}
	        if (ps != null) {
	            try {
	                ps.close();
	            } catch (SQLException ignored) {
	            }
	        }
	    }
	    return baseClasses;
	}
	
	public List<QualityCheckingBean> getQualityCheckingSpecificationDetails(
	        Connection con, QualityCheckingBean bb) {

	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    List<QualityCheckingBean> baseClasses = new ArrayList<>();

	    StringBuilder sqlBuilder = new StringBuilder(
	        "SELECT " +
	        "qcs.qcspseid AS qcspseid, " +
	        "qcs.acadid AS qc_acadid, a.academicyear AS academicyear, " +
	        "qcs.depid AS qc_depid, d.departmentname AS departmentname, " +
	        "qcs.qureid AS qc_qureid, q.quotationno AS quotationno, " +
	        "q.datevalue AS quotationdate, " +
	        "qcs.genitemid AS qc_genitemid, " +
	        "qcs.invid AS qc_invid, qcs.invfaid AS qc_invfaid, " +
	        "qcs.invpropsnid AS qc_invpropsnid, " +
	        "qcs.dfctprodcnt AS qc_dfctprodcnt, " +
	        "qcs.description AS qc_description, " +
	        "qcs.status AS qc_status, qcs.username AS qc_username, " +
	        "qcs.createdat AS qc_createdat, " +

	        "isi.vdrid AS vdrid, isi.rate AS rate, isi.igst AS igst, " +
	        "isi.quantity AS quantity, isi.unit AS unit, " +
	        "isi.discount AS discount, isi.totalamount AS totalamount, " +
	        "isi.gstrate AS gstrate, isi.qupripid AS qupripid, " +

	        "qpip.propvalue AS propvalue, gp.propertyname AS propertyname, " +

	        "gi.genitem AS genitem, gi.photo AS photo, " +
	        "vdr.businessname AS businessname, " +
	        "vdr.gstno AS gstno, vdr.contactperson AS contactperson, " +
	        "hd.hsncode AS hsncode, gst.gstpercentage AS gstpercentage, " +

	        "ia.invoiceno AS mkjcinvoiceno, " +
	        "vi.invno AS invoiceno, vi.invdate AS invdate, " +
	        "vi.invqty AS invqty, vi.grandtotamt AS grandtotamt, " +
	        "sn.serialno AS serialno, " +
	        "props.item_properties AS item_properties " +

	        "FROM qualitycheckspecserino AS qcs " +
	        "INNER JOIN invitemspecserialnos AS sn " +
	        "ON sn.invpropsnid = qcs.invpropsnid " +
	        "INNER JOIN itemspecinvoicedetails AS isi " +
	        "ON isi.invitpropid = sn.invitpropid " +
	        "AND isi.invid = qcs.invid " +
	        "AND isi.qureid = qcs.qureid " +
	        "AND isi.genitemid = qcs.genitemid " +

	        "LEFT JOIN quoteprepitemprop AS qpip " +
	        "ON qpip.qupripid = isi.qupripid " +
	        "AND qpip.gitpid = isi.gitpid " +
	        "LEFT JOIN genericitemproperties AS gp " +
	        "ON gp.gitpid = qpip.gitpid " +

	        "INNER JOIN academicyear AS a ON a.acadid = qcs.acadid " +
	        "INNER JOIN departmenttype AS d ON d.depid = qcs.depid " +
	        "INNER JOIN quotationregister AS q ON q.qureid = qcs.qureid " +
	        "INNER JOIN genericitem AS gi ON gi.genitemid = qcs.genitemid " +
	        "LEFT JOIN invfileattach AS ia ON ia.invfaid = qcs.invfaid " +
	        "INNER JOIN vendorprofile AS vdr ON vdr.vdrid = isi.vdrid " +
	        "LEFT JOIN hsndetails AS hd ON hd.genitemid = isi.genitemid " +
	        "LEFT JOIN gstdetails AS gst ON gst.genitemid = isi.genitemid " +
	        "LEFT JOIN vdrinvinfos AS vi " +
	        "ON vi.qureid = qcs.qureid AND vi.invid = qcs.invid " +

	        "LEFT JOIN ( " +
	        "    SELECT isi2.invid, isi2.qureid, isi2.genitemid, " +
	        "           GROUP_CONCAT(DISTINCT CONCAT(gp2.propertyname, ': ', qpip2.propvalue) " +
	        "           SEPARATOR ', ') AS item_properties " +
	        "    FROM itemspecinvoicedetails AS isi2 " +
	        "    INNER JOIN quoteprepitemprop AS qpip2 " +
	        "        ON qpip2.qupripid = isi2.qupripid " +
	        "        AND qpip2.gitpid = isi2.gitpid " +
	        "    INNER JOIN genericitemproperties AS gp2 " +
	        "        ON gp2.gitpid = qpip2.gitpid " +
	        "    GROUP BY isi2.invid, isi2.qureid, isi2.genitemid " +
	        ") AS props " +
	        "ON props.invid = qcs.invid " +
	        "AND props.qureid = qcs.qureid " +
	        "AND props.genitemid = qcs.genitemid "
	    );

	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();

	    if (bb != null) {
	        if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	            conditions.add("qcs.acadid = ?");
	            parameters.add(bb.getAcadid());
	        }
	        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	            conditions.add("qcs.depid = ?");
	            parameters.add(bb.getDepid());
	        }
	        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	            conditions.add("qcs.qureid = ?");
	            parameters.add(bb.getQureid());
	        }
	        if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
	            conditions.add("isi.vdrid = ?");
	            parameters.add(bb.getVdrid());
	        }
	        if (bb.getInvfaid() != null && !bb.getInvfaid().isEmpty()) {
	            conditions.add("qcs.invfaid = ?");
	            parameters.add(bb.getInvfaid());
	        }
	        if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	            conditions.add("qcs.invid = ?");
	            parameters.add(bb.getInvid());
	        }
	        if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	            conditions.add("qcs.genitemid = ?");
	            parameters.add(bb.getGenitemid());
	        }
	        if (bb.getQcspseid() != null && !bb.getQcspseid().isEmpty()) {
	            conditions.add("qcs.qcspseid = ?");
	            parameters.add(bb.getQcspseid());
	        }
	    }

	    if (!conditions.isEmpty()) {
	        sqlBuilder.append(" WHERE ")
	                  .append(String.join(" AND ", conditions));
	    }

	    sqlBuilder.append(" ORDER BY qcs.qcspseid DESC");

	    try {
	        ps = con.prepareStatement(sqlBuilder.toString());

	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }

	        rs = ps.executeQuery();

	        while (rs.next()) {
	            QualityCheckingBean currentBb = new QualityCheckingBean();

	            currentBb.setQcspseid(rs.getString("qcspseid"));
	            currentBb.setInvid(rs.getString("qc_invid"));
	            currentBb.setQureid(rs.getString("qc_qureid"));
	            currentBb.setGenitemid(rs.getString("qc_genitemid"));
	            currentBb.setInvfaid(rs.getString("qc_invfaid"));
	            currentBb.setInvpropsnid(rs.getString("qc_invpropsnid"));
	            currentBb.setVdrid(rs.getString("vdrid"));

	            currentBb.setUsername(rs.getString("qc_username"));
	            currentBb.setStatus(rs.getString("qc_status"));
	            currentBb.setCreatedat(rs.getString("qc_createdat"));
	            currentBb.setItemname(rs.getString("genitem"));
	            currentBb.setItemphoto(rs.getString("photo"));
	            currentBb.setBusinessname(rs.getString("businessname"));
	            currentBb.setVendorgstno(rs.getString("gstno"));
	            currentBb.setVendorcontactperson(rs.getString("contactperson"));
	            currentBb.setInvoiceno(rs.getString("invoiceno"));
	            currentBb.setMkjcinvoiceno(rs.getString("mkjcinvoiceno"));
	            currentBb.setInvdate(rs.getString("invdate"));
	            if (currentBb.getInvdate() != null) {
	                currentBb.setInvdate(
	                    DateConverter.convertDateFormat(currentBb.getInvdate())
	                );
	                currentBb.setInvoicedate(currentBb.getInvdate());
	            }
	            currentBb.setQuotationno(rs.getString("quotationno"));
	            currentBb.setQuotationdate(rs.getString("quotationdate"));
	            currentBb.setAcademicyear(rs.getString("academicyear"));
	            currentBb.setDepartmenttype(rs.getString("departmentname"));
	            currentBb.setInvgrdqty(rs.getString("invqty"));
	            currentBb.setInvgrdtotal(rs.getString("grandtotamt"));
	            currentBb.setInvrate(rs.getString("rate"));
	            currentBb.setIgstpercentage(rs.getString("igst"));
	            currentBb.setHsncode(rs.getString("hsncode"));
	            currentBb.setInvqty(rs.getString("quantity"));
	            currentBb.setInvunit(rs.getString("unit"));
	            currentBb.setInvdiscount(rs.getString("discount"));
	            currentBb.setTotalamount(rs.getString("totalamount"));
	            currentBb.setGstrate(rs.getString("gstrate"));
	            currentBb.setGstpercentage(rs.getString("gstpercentage"));
	            currentBb.setPropertyname(rs.getString("propertyname"));
	            currentBb.setPropvalue(rs.getString("propvalue"));
	            currentBb.setItemproperties(rs.getString("item_properties"));
	            currentBb.setQcdescription(rs.getString("qc_description"));
	            currentBb.setDefectproduct(rs.getString("qc_dfctprodcnt"));
	            currentBb.setSerialno(rs.getString("serialno"));
	            currentBb.setGenericitemname(rs.getString("genitem"));
	            baseClasses.add(currentBb);
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving quality check specification details: "
	                + e.getMessage(), e);
	    } finally {
	        if (rs != null) {
	            try {
	                rs.close();
	            } catch (SQLException ignored) {
	            }
	        }
	        if (ps != null) {
	            try {
	                ps.close();
	            } catch (SQLException ignored) {
	            }
	        }
	    }

	    return baseClasses;
	}
	
	public String deleteGenItemQC(Connection con, QualityCheckingBean beanValue) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		String qcid = null;
		try {
			if (beanValue == null) {
				return "INVALID_REQUEST";
			}
			qcid = beanValue.getQcid();
			if (qcid == null || qcid.trim().isEmpty()) {
				return "INVALID_REQUEST";
			}
			String deleteQuery = "delete from qualitychecking where qcid = ?";
			ps = con.prepareStatement(deleteQuery);
			ps.setString(1, qcid);
			int count = ps.executeUpdate();
			if (count > 0) {
				log.info("Quality Checking deleted successfully. qcid ", qcid, count);
				return "SUCCESS";
			}
			log.warn("No rows modified while deleting Quality checking. qcid: {}", qcid);
			return "FAILED_TO_DELETE";
		} catch (Exception e) {
			log.error("Error while deleting Quality checking qcid: {}", qcid, e);
			return "SYSTEM_ERROR";
		} finally {
			close(rs);
			close(ps);
		}
	}
	
	public boolean isGenItemDefectFileExists(Connection con, QualityCheckingBean bb) throws SQLException {
	    String sql =
	            "SELECT 1 " +
	            "FROM qualitychecking " +
	            "WHERE qcid = ? " +
	            "AND filename IS NOT NULL " +
	            "AND filename <> '' " +
	            "LIMIT 1";
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, bb.getQcid());
	        try (ResultSet rs = ps.executeQuery()) {
	            return rs.next();
	        }
	    }
	}
	
	public QualityCheckingBean createGenItmDefectFileAttachment(
	        Connection con, QualityCheckingBean bb) throws SQLException {
	    String sql = "UPDATE qualitychecking SET filename = ? WHERE qcid = ?";
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, bb.getFilename());
	        ps.setString(2, bb.getQcid());
	        int rows = ps.executeUpdate();
	        return rows > 0 ? bb : null;
	    }
	}
	
	public boolean deleteDefectRecordFilename(Connection con, String qcid)
	        throws SQLException {
	    String sql = "UPDATE qualitychecking SET filename = NULL WHERE qcid = ?";
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, qcid);
	        return ps.executeUpdate() > 0;
	    }
	}
	
	// this is general item serial number details
	public boolean isGenItemSrlNoDefectFileExists(Connection con, QualityCheckingBean bb) 
				throws SQLException {
		 String sql = "SELECT 1 FROM qualitycheckserino " +
		            "WHERE qcseid = ? " +
		            "AND filename IS NOT NULL " +
		            "AND filename <> '' " +
		            "LIMIT 1";
		    try (PreparedStatement ps = con.prepareStatement(sql)) {
		        ps.setString(1, bb.getQcseid());
		        try (ResultSet rs = ps.executeQuery()) {
		            return rs.next();
		        	}
		    	}
			}
		
		public QualityCheckingBean createGenItmSrlNoDefectFileAttachment(Connection con, QualityCheckingBean bb) 
				throws SQLException {
		    String sql = "UPDATE qualitycheckserino SET filename = ? WHERE qcseid = ?";
		    try (PreparedStatement ps = con.prepareStatement(sql)) {
		        ps.setString(1, bb.getFilename());
		        ps.setString(2, bb.getQcseid());
		        int rows = ps.executeUpdate();
		        return rows > 0 ? bb : null;
		    	}
			}
		
		public boolean deleteSrlNoDefectRecordFilename(Connection con, String qcseid)
		        throws SQLException {
		    String sql = "UPDATE qualitycheckserino SET filename = NULL WHERE qcseid = ?";
		    try (PreparedStatement ps = con.prepareStatement(sql)) {
		        ps.setString(1, qcseid);
		        return ps.executeUpdate() > 0;
		    	}
			}
	
		//This below table generic item specification details menstion on the details here
		public boolean isGenItemSpecDefectFileExists(Connection con, QualityCheckingBean bb) throws SQLException {
			String sql =
	            "SELECT 1 " +
	            "FROM qualitycheckspecserino " +
	            "WHERE qcspseid = ? " +
	            "AND filename IS NOT NULL " +
	            "AND filename <> '' " +
	            "LIMIT 1";
			try (PreparedStatement ps = con.prepareStatement(sql)) {
				ps.setString(1, bb.getQcspseid());
				try (ResultSet rs = ps.executeQuery()) {
					return rs.next();
	        		}
	    		}
			}
	
		public QualityCheckingBean createGenItmSpecDefectFileAttachment(
	        Connection con, QualityCheckingBean bb) throws SQLException {
			String sql = "UPDATE qualitycheckspecserino SET filename = ? WHERE qcspseid = ?";
			try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, bb.getFilename());
	        ps.setString(2, bb.getQcspseid());
	        int rows = ps.executeUpdate();
	        return rows > 0 ? bb : null;
	    	}
		}
	
		public boolean deleteSpecDefectRecordFilename(Connection con, String qcspseid)
	        throws SQLException {
			String sql = "UPDATE qualitycheckspecserino SET filename = NULL WHERE qcspseid = ?";
			try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, qcspseid);
	        return ps.executeUpdate() > 0;
			}
		}
			
	/*
	 * private String getSerialNoByInvsnid(Connection con, String invsnid) { if
	 * (invsnid == null || invsnid.trim().isEmpty()) { return null; }
	 * System.out.println("invsnid value is "+invsnid); String sql =
	 * "SELECT serialno FROM invitemserialnos WHERE invsnid = ?";
	 * 
	 * try (PreparedStatement ps = con.prepareStatement(sql)) { ps.setString(1,
	 * invsnid);
	 * 
	 * try (ResultSet rs = ps.executeQuery()) { return rs.next() ?
	 * rs.getString("serialno") : null; } } catch (SQLException e) {
	 * log.error("Error retrieving serial number for invsnid " + invsnid, e); return
	 * null; } }
	 */
	
	public String getGenItemDefectFilename(Connection con, String qcid)
	        throws SQLException {
	    String sql = "select filename from qualitychecking where qcid = ?";
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, qcid);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (!rs.next()) {
	                throw new SQLException("Quality-check record not found.");
	            	}
	            return rs.getString("filename");
	        }
	    }
	}
	
	public boolean updateGenItemDefectFile(
	        Connection con, QualityCheckingBean bean) throws SQLException {
	    String sql = "update qualitychecking set filename = ? where qcid = ?";
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, bean.getFilename());
	        ps.setString(2, bean.getQcid());
	        return ps.executeUpdate() == 1;
	    }
	}
	
	public String getGenItemDefectSrlNoFilename(Connection con, String qcseid)
	        throws SQLException {
	    String sql = "select filename from qualitycheckserino where qcseid = ?";
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, qcseid);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (!rs.next()) {
	                throw new SQLException("Quality-check Serial Number file attachment record not found.");
	            	}
	            return rs.getString("filename");
	        }
	    }
	}
	
	public boolean updateGenItemDefectSrlNoFile(Connection con, QualityCheckingBean bean) throws SQLException {
	    String sql = "update qualitycheckserino set filename = ? where qcseid = ?";
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, bean.getFilename());
	        ps.setString(2, bean.getQcseid());
	        return ps.executeUpdate() == 1;
	    }
	}
	
	//specification serial no wise document upload
	public String getGenItemDefectSpecSrlNoFilename(Connection con, String qcspseid)
	        throws SQLException {
	    String sql = "select filename from qualitycheckspecserino where qcspseid = ?";
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, qcspseid);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (!rs.next()) {
	                throw new SQLException("Quality-check Serial Number file attachment record not found.");
	            	}
	            return rs.getString("filename");
	        }
	    }
	}
	
	public boolean updateGenItemDefectSpecSrlNoFile(Connection con, QualityCheckingBean bean) throws SQLException {
	    String sql = "update qualitycheckspecserino set filename = ? where qcspseid = ?";
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, bean.getFilename());
	        ps.setString(2, bean.getQcspseid());
	        return ps.executeUpdate() == 1;
	    }
	}
		
	private void addCondition(List<String> conditions, List<String> parameters, String column, String value) {
		if (value != null && !value.trim().isEmpty()) {
			conditions.add(column + " = ?");
			parameters.add(value.trim());
		}
	}

}