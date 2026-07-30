package com.mkjcstock.dao.vdrinvoiceinfo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.invoice.InvoiceSerialNoBean;
import com.mkjcstock.dao.connection.basedao.BaseDAO;

public class VendorInvoiceInfoDao extends BaseDAO  {

	final static Logger log = LogManager.getLogger(VendorInvoiceInfoDao.class);

	public List<InvoiceSerialNoBean> getVendorInvoiceFileDetails(Connection con, InvoiceSerialNoBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<InvoiceSerialNoBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
			    "SELECT id.invid,id.qureid,id.genitemid,id.vdrid,id.invfaid,id.igst,id.rate,"
			  + "id.hsnid,hd.hsncode,id.quantity,id.unit,id.discount,id.totalamount,id.gstrate,"
			  + "id.username,id.description,id.status,id.createdat,"
			  + "gst.gstid,gst.gstpercentage,"
			  + "gi.genitem,gi.photo,vdr.businessname,"
			  + "GROUP_CONCAT(CONCAT(gp.propertyname, ': ', vp.propvalue) SEPARATOR ', ') AS item_properties "
			  + "FROM invoicedetails AS id "
			  + "INNER JOIN vdrinvitemproperties AS vp ON id.invid = vp.invid "
			  + "INNER JOIN hsndetails AS hd ON hd.hsnid = id.hsnid "
			  + "INNER JOIN gstdetails AS gst ON gst.gstid = id.gstid "
			  + "INNER JOIN genericitem AS gi ON gi.genitemid = id.genitemid "
			  + "INNER JOIN genericitemproperties AS gp ON gp.gitpid = vp.gitpid "
			  + "INNER JOIN vendorprofile AS vdr ON id.vdrid = vdr.vdrid"
			);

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
			}

			if (!conditions.isEmpty()) {
			    sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions));
			}

			sqlBuilder.append(
			    " GROUP BY id.invid,id.qureid,id.genitemid,id.vdrid,id.invfaid,"
			  + "id.igst,id.rate,id.hsnid,hd.hsncode,id.quantity,id.unit,"
			  + "id.discount,id.totalamount,id.gstrate,id.username,id.description,"
			  + "id.status,id.createdat,gst.gstid,gst.gstpercentage,"
			  + "gi.genitem,gi.photo,vdr.businessname"
			);
			try {
				ps = con.prepareStatement(sqlBuilder.toString());
				for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				InvoiceSerialNoBean currentBb = new InvoiceSerialNoBean();
				currentBb.setInvid(rs.getString("invid"));
				currentBb.setQureid(rs.getString("qureid"));
				currentBb.setGenitemid(rs.getString("genitemid"));
				currentBb.setVdrid(rs.getString("vdrid"));
				currentBb.setInvfaid(rs.getString("invfaid"));
				currentBb.setIgstpercentage(rs.getString("igst"));
				currentBb.setInvrate(rs.getString("rate"));
				currentBb.setHsnid(rs.getString("hsnid"));
				currentBb.setHsncode(rs.getString("hsncode"));
				currentBb.setInvqty(rs.getString("quantity"));
				currentBb.setInvunit(rs.getString("unit"));
				currentBb.setInvdiscount(rs.getString("discount"));
				currentBb.setTotalamount(rs.getString("totalamount"));
				currentBb.setGstrate(rs.getString("gstrate"));
				currentBb.setUsername(rs.getString("username"));
				currentBb.setDescription(rs.getString("description"));
				currentBb.setStatus(rs.getString("status"));
				currentBb.setCreatedat(rs.getString("createdat"));
				currentBb.setGstid(rs.getString("gstid"));
				currentBb.setGstpercentage(rs.getString("gstpercentage"));
				currentBb.setItemname(rs.getString("genitem"));
				currentBb.setItemphoto(rs.getString("photo"));
				currentBb.setBusinessname(rs.getString("businessname"));
				currentBb.setPropvalue(rs.getString("item_properties"));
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
	
	public List<InvoiceSerialNoBean> getVendorInvoiceItemwiseSerialNoDetails(Connection con, InvoiceSerialNoBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<InvoiceSerialNoBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
			    "SELECT id.invid,id.qureid,id.genitemid,id.vdrid,id.invfaid,"
			  + "id.username,id.description,id.status,id.createdat,"
			  + "gi.genitem,gi.photo,vdr.businessname,"
			  + "GROUP_CONCAT(DISTINCT CONCAT(gp.propertyname, ': ', vp.propvalue) "
			  + "ORDER BY gp.propertyname SEPARATOR ', ') AS item_properties,"
			  + "GROUP_CONCAT(DISTINCT isn.serialno "
			  + "ORDER BY isn.serialno SEPARATOR ', ') AS serial_numbers "
			  + "FROM invoicedetails AS id "
			  + "INNER JOIN vdrinvitemproperties AS vp ON id.invid = vp.invid "
			  + "INNER JOIN genericitem AS gi ON gi.genitemid = id.genitemid "
			  + "INNER JOIN genericitemproperties AS gp ON gp.gitpid = vp.gitpid "
			  + "INNER JOIN vendorprofile AS vdr ON id.vdrid = vdr.vdrid "
			  + "LEFT JOIN invitemserialnos AS isn ON isn.invid = id.invid "
			);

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
			}

			if (!conditions.isEmpty()) {
			    sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions));
			}

			sqlBuilder.append(
			    " GROUP BY id.invid,id.qureid,id.genitemid,id.vdrid,id.invfaid,"
			  + "id.igst,id.rate,id.hsnid,id.quantity,id.unit,"
			  + "id.discount,id.totalamount,id.gstrate,id.username,id.description,"
			  + "id.status,id.createdat,"
			  + "gi.genitem,gi.photo,vdr.businessname"
			);
			
			try {
				ps = con.prepareStatement(sqlBuilder.toString());
				for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				InvoiceSerialNoBean currentBb = new InvoiceSerialNoBean();
				currentBb.setInvid(rs.getString("invid"));
				currentBb.setQureid(rs.getString("qureid"));
				currentBb.setGenitemid(rs.getString("genitemid"));
				currentBb.setVdrid(rs.getString("vdrid"));
				currentBb.setInvfaid(rs.getString("invfaid"));

				currentBb.setUsername(rs.getString("username"));
				currentBb.setDescription(rs.getString("description"));
				currentBb.setStatus(rs.getString("status"));
				currentBb.setCreatedat(rs.getString("createdat"));

				currentBb.setItemname(rs.getString("genitem"));
				currentBb.setItemphoto(rs.getString("photo"));
				currentBb.setBusinessname(rs.getString("businessname"));
				currentBb.setPropvalue(rs.getString("item_properties"));
				currentBb.setSerialno(rs.getString("serial_numbers"));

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
	
	public List<InvoiceSerialNoBean> getVendorInvoiceGeneralInformation(Connection con, InvoiceSerialNoBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<InvoiceSerialNoBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
			    "SELECT id.invid,id.qureid,id.genitemid,id.vdrid,id.invfaid,"
			  + "id.username,id.description,id.status,id.createdat,"
			  + "gi.genitem,gi.photo,vdr.businessname,isn.invdate,"
			  + "isn.invqty,isn.grandtotamt,isn.invno,"
			  + "GROUP_CONCAT(DISTINCT CONCAT(gp.propertyname, ': ', vp.propvalue) "
			  + "ORDER BY gp.propertyname SEPARATOR ', ') AS item_properties,"
			  + "GROUP_CONCAT(DISTINCT isn.serialno "
			  + "INNER JOIN vdrinvitemproperties AS vp ON id.invid = vp.invid "
			  + "INNER JOIN genericitem AS gi ON gi.genitemid = id.genitemid "
			  + "INNER JOIN genericitemproperties AS gp ON gp.gitpid = vp.gitpid "
			  + "INNER JOIN vendorprofile AS vdr ON id.vdrid = vdr.vdrid "
			  + "LEFT JOIN vdrinvinfos AS isn ON isn.invid = id.invid "
			);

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
			}

			if (!conditions.isEmpty()) {
			    sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions));
			}

			sqlBuilder.append(
			    " GROUP BY id.invid,id.qureid,id.genitemid,id.vdrid,id.invfaid,"
			  + "id.igst,id.rate,id.hsnid,id.quantity,id.unit,"
			  + "id.discount,id.totalamount,id.gstrate,id.username,id.description,"
			  + "id.status,id.createdat,"
			  + "gi.genitem,gi.photo,vdr.businessname"
			);
			
			try {
				ps = con.prepareStatement(sqlBuilder.toString());
				for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				InvoiceSerialNoBean currentBb = new InvoiceSerialNoBean();
				currentBb.setInvid(rs.getString("invid"));
				currentBb.setQureid(rs.getString("qureid"));
				currentBb.setGenitemid(rs.getString("genitemid"));
				currentBb.setVdrid(rs.getString("vdrid"));
				currentBb.setInvfaid(rs.getString("invfaid"));

				currentBb.setUsername(rs.getString("username"));
				currentBb.setDescription(rs.getString("description"));
				currentBb.setStatus(rs.getString("status"));
				currentBb.setCreatedat(rs.getString("createdat"));

				currentBb.setItemname(rs.getString("genitem"));
				currentBb.setItemphoto(rs.getString("photo"));
				currentBb.setBusinessname(rs.getString("businessname"));
				currentBb.setPropvalue(rs.getString("item_properties"));
				currentBb.setInvdate(rs.getString("isn.invdate"));
				currentBb.setInvoiceno(rs.getString("isn.invno"));
				currentBb.setInvgrdqty(rs.getString("isn.invqty"));
				currentBb.setInvgrdtotal(rs.getString("isn.grandtotamt"));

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