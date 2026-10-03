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

public class QualityCheckDao extends BaseDAO {
	private static final Logger log = LogManager.getLogger(QualityCheckDao.class);

	public QualityCheckingBean addQualityCheckDetails(Connection con, QualityCheckingBean bean)
			throws SQLException {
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
			//ps.setString(7, bean.getInvsnid());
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
				//found.setInvsnid(rs.getString("invsnid"));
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

	public List<QualityCheckingBean> getInvfaidDetails(Connection con, QualityCheckingBean bean)
			throws SQLException {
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
	
	public List<QualityCheckingBean> getGenItemQualityCheckDetails(
	        Connection con, QualityCheckingBean bb) {

	    List<QualityCheckingBean> results = new ArrayList<>();
	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();

	    StringBuilder sql = new StringBuilder(
	            "SELECT qc.qcid, qc.acadid, qc.depid, qc.qureid, "
	          + "qc.genitemid, qc.invid, qc.dfctprodcnt, "
	          + "qc.description AS qcdescription, qc.status AS qcstatus, "
	          + "qc.username AS qcusername, qc.createdat AS qccreatedat, "
	          + "id.vdrid, id.invfaid, id.rate, id.igst, id.hsnid, "
	          + "id.quantity, id.unit, id.discount, id.totalamount, "
	          + "id.gstrate, id.gstid, "
	          + "gi.genitem, gi.photo, vdr.businessname, hd.hsncode, "
	          + "gst.gstpercentage, vii.invdate, vii.invqty, "
	          + "vii.grandtotamt, vii.invno, "
	          + "vp.invitpropid, gp.propertyname, vp.propvalue "
	          + "FROM qualitychecking AS qc "
	          + "INNER JOIN invoicedetails AS id "
	          + "ON id.invid = qc.invid AND id.genitemid = qc.genitemid "
	          + "INNER JOIN genericitem AS gi ON gi.genitemid = qc.genitemid "
	          + "INNER JOIN hsndetails AS hd ON hd.hsnid = id.hsnid "
	          + "INNER JOIN gstdetails AS gst ON gst.gstid = id.gstid "
	          + "INNER JOIN vendorprofile AS vdr ON vdr.vdrid = id.vdrid "
	          + "LEFT JOIN vdrinvinfos AS vii ON vii.qureid = qc.qureid "
	          + "LEFT JOIN vdrinvitemproperties AS vp "
	          + "ON vp.invid = qc.invid AND vp.genitemid = qc.genitemid "
	          + "LEFT JOIN genericitemproperties AS gp ON gp.gitpid = vp.gitpid");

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

	                // Quality-check record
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

	                // Item properties
	                bean.setInvitpropid(rs.getString("invitpropid"));
	                bean.setItempropertyname(rs.getString("propertyname"));
	                bean.setPropvalue(rs.getString("propvalue"));

	                results.add(bean);
	            }
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving quality-checking details: "
	                + e.getMessage(), e);
	    }

	    return results;
	}
	
	private void addCondition(List<String> conditions, List<String> parameters, String column, String value) {
		if (value != null && !value.trim().isEmpty()) {
			conditions.add(column + " = ?");
			parameters.add(value.trim());
		}
	}
	
	
	
	
}