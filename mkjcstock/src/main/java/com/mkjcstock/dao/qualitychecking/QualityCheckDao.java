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
	
	public QualityCheckingBean addQualityCheckDetailsSiNo(Connection con, QualityCheckingBean bean)
			throws SQLException {
		String sql = "insert into qualitycheckspecserino(acadid,depid,qureid,genitemid,invid,invfaid,invsnid,invpropsnid,"
				+ "username,description,status,createdat,dfctprodcnt) values(?,?,?,?,?,?,?,?,?,?,?,now(),?)";
		try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, bean.getAcadid());
			ps.setString(2, bean.getDepid());
			ps.setString(3, bean.getQureid());
			ps.setString(4, bean.getGenitemid());
			ps.setString(5, bean.getInvid());
			ps.setString(6, bean.getInvfaid());
			ps.setString(7, bean.getInvsnid());
			ps.setString(8, bean.getInvpropsnid());
			ps.setString(9, bean.getUsername());
			ps.setString(10, bean.getDescription());
			ps.setString(11, bean.getStatus());
			ps.setString(12, bean.getDefectproduct());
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

	private void addCondition(List<String> conditions, List<String> parameters, String column, String value) {
		if (value != null && !value.trim().isEmpty()) {
			conditions.add(column + " = ?");
			parameters.add(value.trim());
		}
	}
}