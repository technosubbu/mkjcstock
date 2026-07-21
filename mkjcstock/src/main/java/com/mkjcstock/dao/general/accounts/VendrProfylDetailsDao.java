package com.mkjcstock.dao.general.accounts;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.accounts.vendorprofile.VendorProfileBean;
import com.mkjcstock.dao.connection.basedao.BaseDAO;


public class VendrProfylDetailsDao extends BaseDAO  {

	final static Logger log = LogManager.getLogger(VendorProfileDao.class);

	public List<VendorProfileBean> getIdBasedVendorDetails(Connection con, VendorProfileBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<VendorProfileBean> baseClasses = new ArrayList<>();

		// 1. Rewrite using an internal aggregated subquery to enforce 1 row per qureid
		StringBuilder sqlBuilder = new StringBuilder(
				"SELECT vdrid,builogo,businessname,ownername,"
				+ "address,emailid,gstno,contperconta from vendorprofile");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();

		if (bb != null) {
			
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
				VendorProfileBean currentBb = new VendorProfileBean();
				currentBb.setVdrid(rs.getString("vdrid"));
				currentBb.setBusinessname(rs.getString("businessname"));
				currentBb.setGstno(rs.getString("gstno"));
				currentBb.setBuilogo(rs.getString("builogo"));
				currentBb.setContactPersonContactno(rs.getString("contperconta"));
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