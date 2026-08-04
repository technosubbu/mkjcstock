package com.mkjcstock.dao.general.accounts.settings;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.accounts.settings.IncomExpendSettingsBean;
import com.mkjcstock.dao.connection.basedao.BaseDAO;

public class IncomdExpenSettings extends BaseDAO {

    private static final Logger log = LogManager.getLogger(IncomdExpenSettings.class);

    public IncomExpendSettingsBean addAccountsSettingsDetails(Connection con, IncomExpendSettingsBean bb) throws SQLException {
    	IncomExpendSettingsBean createdBean = null;
		PreparedStatement ps = null;
		PreparedStatement psGetInv=null;
		ResultSet rs = null;
		ResultSet rsInv=null;
		
		
		String sql = "insert into incexpensetngs(type,category,description,status,username,createdat)"
				+ " values(?,?,?,?,?,now())";
		try {
			log.info("IncomdExpenSettings : Type of account Information insertion started");
			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, bb.getType());
			ps.setString(2, bb.getCategory());
			ps.setString(3, bb.getDescription());
			ps.setString(4, bb.getStatus());
			ps.setString(5, bb.getUsername());
			int rows = ps.executeUpdate();
			if (rows > 0) {
				createdBean = bb;
				rs = ps.getGeneratedKeys();
				if (rs.next()) {
					createdBean.setInexid(rs.getString(1));
					log.info("Generated inexid : {}", createdBean.getInexid());
					}
			}
		} catch (SQLException e) {
			log.error("Exception in Type of account Information. create()", e);
			throw e;
		} finally {
			close(rs);
			close(ps);
			log.info("IncomdExpenSettings : Type of account Information Insertion completed");
		}
		return createdBean;
	}

    
    public IncomExpendSettingsBean getAccTypeInfoDetl(Connection con, IncomExpendSettingsBean bb) {
    	IncomExpendSettingsBean bean = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "SELECT inexid from incexpensetngs WHERE type=? and category=?";
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, bb.getType());
			ps.setString(2, bb.getCategory());
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = new IncomExpendSettingsBean();
				bean.setInexid(rs.getString("inexid"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			close(rs);
			close(ps);
		}
		return bean;
	}
    
   
}