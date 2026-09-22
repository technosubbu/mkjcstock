package com.mkjcstock.dao.general.activeacadidddepid;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.generalbean.GeneralBean;
import com.mkjcstock.dao.connection.DBConnection;

public class GeneralAcadidDepidDao {
		final static Logger log = LogManager.getLogger(GeneralAcadidDepidDao.class);
		
		public GeneralBean getActiveDepid(String username) {
		    GeneralBean bbean = null;

		    String sql =
		        "SELECT s.userid, s.staffname, s.type, s.photo, s.emailid, " +
		        "s.username, a.asusdeid, a.depid, d.depcode, d.departmentname " +
		        "FROM stockuserprofiles s " +
		        "JOIN assigndepartment a ON s.userid = a.userid " +
		        "JOIN departmenttype d ON d.depid = a.depid " +
		        "WHERE s.username = ?";
		    try (Connection c = new DBConnection().getconnection();
		         PreparedStatement ps = c.prepareStatement(sql)) {
		        ps.setString(1, username);
		        try (ResultSet rs = ps.executeQuery()) {
		            if (rs.next()) {
		                bbean = new GeneralBean();
		                bbean.setUserid(rs.getString("userid"));
		                bbean.setStaffname(rs.getString("staffname"));
		                bbean.setType(rs.getString("type"));
		                bbean.setPhoto(rs.getString("photo"));
		                bbean.setEmailid(rs.getString("emailid"));
		                bbean.setUsername(rs.getString("username"));
		                bbean.setAsusdeid(rs.getString("asusdeid"));
		                bbean.setDepid(rs.getString("depid"));
		                bbean.setDepcode(rs.getString("depcode"));
		                bbean.setDepartmentname(rs.getString("departmentname"));
		                }
		        }
		    } catch (SQLException e) {
		        log.error("Error retrieving department for username: " + username, e);
		    }

		    return bbean;
		}
		
		public GeneralBean getActiveAcademicYear(String status)  { 
			GeneralBean bbean = null; 
            try (Connection c = new DBConnection().getconnection(); 
	             PreparedStatement ps = c.prepareStatement("select acadid,academicyear,description,status "
	             		+ "from academicyear where status=?")) {
	            ps.setString(1, status); 
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) { 
	                    bbean = new GeneralBean();
	                    bbean.setAcadid(rs.getString("acadid"));
	                    bbean.setAcademicyear(rs.getString("academicyear"));
	                    bbean.setStatus(rs.getString("status"));
	                    bbean.setDescription(rs.getString("description"));
	                   }
	                }
	        } catch (SQLException e) {
	            log.error("Database error during get active academic year '" + status + "': "+e);
	        }
	        return bbean; 
	    }
}