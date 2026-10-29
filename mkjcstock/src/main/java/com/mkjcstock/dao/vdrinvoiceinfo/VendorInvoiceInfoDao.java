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
import com.mkjcstock.exception.DatabaseConnectionException;
import com.mkjcstock.utility.date.dateconversion.DateConverter;

public class VendorInvoiceInfoDao extends BaseDAO {

	final static Logger log = LogManager.getLogger(VendorInvoiceInfoDao.class);

	public List<InvoiceSerialNoBean> getVendorInvoiceFileDetails(Connection con, InvoiceSerialNoBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<InvoiceSerialNoBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder(
				"SELECT id.invid,id.qureid,id.genitemid,id.vdrid,id.invfaid,id.igst,id.rate,"
						+ "id.hsnid,hd.hsncode,id.quantity,id.unit,id.discount,id.totalamount,id.gstrate,"
						+ "id.username,id.description,id.status,id.createdat,gst.gstid,gst.gstpercentage,"
						+ "gi.genitem,gi.photo,vdr.businessname,"
						+ "GROUP_CONCAT(CONCAT(gp.propertyname, ': ', vp.propvalue) SEPARATOR ', ') AS item_properties "
						+ "FROM invoicedetails AS id " + "INNER JOIN vdrinvitemproperties AS vp ON id.invid = vp.invid "
						+ "INNER JOIN hsndetails AS hd ON hd.hsnid = id.hsnid "
						+ "INNER JOIN gstdetails AS gst ON gst.gstid = id.gstid "
						+ "INNER JOIN genericitem AS gi ON gi.genitemid = id.genitemid "
						+ "INNER JOIN genericitemproperties AS gp ON gp.gitpid = vp.gitpid "
						+ "INNER JOIN vendorprofile AS vdr ON id.vdrid = vdr.vdrid");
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

		sqlBuilder.append(" GROUP BY id.invid,id.qureid,id.genitemid,id.vdrid,id.invfaid,"
				+ "id.igst,id.rate,id.hsnid,hd.hsncode,id.quantity,id.unit,"
				+ "id.discount,id.totalamount,id.gstrate,id.username,id.description,"
				+ "id.status,id.createdat,gst.gstid,gst.gstpercentage," + "gi.genitem,gi.photo,vdr.businessname");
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
		StringBuilder sqlBuilder = new StringBuilder("SELECT id.invid,id.qureid,id.genitemid,id.vdrid,id.invfaid,"
				+ "id.username,id.description,id.status,id.createdat,gi.genitem,gi.photo,vdr.businessname,"
				+ "GROUP_CONCAT(DISTINCT CONCAT(gp.propertyname, ': ', vp.propvalue) "
				+ "ORDER BY gp.propertyname SEPARATOR ', ') AS item_properties," + "GROUP_CONCAT(DISTINCT isn.serialno "
				+ "ORDER BY isn.serialno SEPARATOR ', ') AS serial_numbers " + "FROM invoicedetails AS id "
				+ "INNER JOIN vdrinvitemproperties AS vp ON id.invid = vp.invid "
				+ "INNER JOIN genericitem AS gi ON gi.genitemid = id.genitemid "
				+ "INNER JOIN genericitemproperties AS gp ON gp.gitpid = vp.gitpid "
				+ "INNER JOIN vendorprofile AS vdr ON id.vdrid = vdr.vdrid "
				+ "LEFT JOIN invitemserialnos AS isn ON isn.invid = id.invid ");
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
		}
		if (!conditions.isEmpty()) {
			sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions));
		}
		sqlBuilder.append(" GROUP BY id.invid,id.qureid,id.genitemid,id.vdrid,id.invfaid,"
				+ "id.igst,id.rate,id.hsnid,id.quantity,id.unit,"
				+ "id.discount,id.totalamount,id.gstrate,id.username,id.description," + "id.status,id.createdat,"
				+ "gi.genitem,gi.photo,vdr.businessname");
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

	public List<InvoiceSerialNoBean> getVendorInvoiceItemSpecwiseSerialNoDetails(Connection con,
			InvoiceSerialNoBean bb) {

		PreparedStatement ps = null;
		ResultSet rs = null;
		List<InvoiceSerialNoBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("SELECT " + "id.invid, " + "id.qureid, " + "id.genitemid, "
				+ "id.vdrid, " + "id.invfaid, " + "id.username, " + "id.description, " + "id.status, "
				+ "id.createdat, "
				+ "gi.genitem, " + "gi.photo, " + "vdr.businessname, "
				+ "gp.propertyname, " + "vp.invitpropid, " + "vp.gitpid, " + "vp.qupripid, " + "vp.propvalue, "
				+ "GROUP_CONCAT(DISTINCT isn.serialno " + "ORDER BY isn.serialno SEPARATOR ', ') AS serial_numbers "
				+ "FROM invoicedetails AS id "
				+ "INNER JOIN vdrinvitemproperties AS vp " + "ON vp.invid = id.invid "
				+ "INNER JOIN genericitem AS gi " + "ON gi.genitemid = id.genitemid "
				+ "INNER JOIN genericitemproperties AS gp " + "ON gp.gitpid = vp.gitpid "
				+ "INNER JOIN vendorprofile AS vdr " + "ON vdr.vdrid = id.vdrid "
				+ "INNER JOIN invitemspecserialnos AS isn " + "ON isn.invitpropid = vp.invitpropid "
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

			if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
				conditions.add("id.invid = ?");
				parameters.add(bb.getInvid());
			}
		}

		if (!conditions.isEmpty()) {
			sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions));
		}

		sqlBuilder.append(" GROUP BY " + "id.invid, " + "id.qureid, " + "id.genitemid, " + "id.vdrid, " + "id.invfaid, "
				+ "id.username, " + "id.description, " + "id.status, " + "id.createdat, " + "gi.genitem, "
				+ "gi.photo, " + "vdr.businessname, " + "gp.propertyname, " + "vp.invitpropid, " + "vp.gitpid, "
				+ "vp.qupripid, " + "vp.propvalue ");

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

				// Property name + value
				currentBb.setPropvalue(rs.getString("propertyname") + ": " + rs.getString("propvalue"));

				// All serial numbers for this property
				currentBb.setSpecserialno(rs.getString("serial_numbers"));

				baseClasses.add(currentBb);
			}

		} catch (SQLException e) {

			log.error("Error retrieving invoice itemwise serial number details: " + e.getMessage(), e);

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
		StringBuilder sqlBuilder = new StringBuilder("SELECT id.invid,id.qureid,id.genitemid,id.vdrid,id.invfaid,"
				+ "id.username,id.description,id.status,id.createdat,"
				+ "gi.genitem,gi.photo,vdr.businessname,isn.invdate," + "isn.invqty,isn.grandtotamt,isn.invno,"
				+ "GROUP_CONCAT(DISTINCT CONCAT(gp.propertyname, ': ', vp.propvalue) "
				+ "ORDER BY gp.propertyname SEPARATOR ', ') AS item_properties " + "FROM invoicedetails AS id "
				+ "INNER JOIN vdrinvitemproperties AS vp ON id.invid = vp.invid "
				+ "INNER JOIN genericitem AS gi ON gi.genitemid = id.genitemid "
				+ "INNER JOIN genericitemproperties AS gp ON gp.gitpid = vp.gitpid "
				+ "INNER JOIN vendorprofile AS vdr ON id.vdrid = vdr.vdrid "
				+ "inner JOIN vdrinvinfos AS isn ON isn.invid = id.invid ");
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
		sqlBuilder.append(" GROUP BY id.invid,id.qureid,id.genitemid,id.vdrid,id.invfaid,"
				+ "id.igst,id.rate,id.hsnid,id.quantity,id.unit,"
				+ "id.discount,id.totalamount,id.gstrate,id.username,id.description,"
				+ "id.status,id.createdat,isn.invdate,isn.invqty,isn.grandtotamt,isn.invno,"
				+ "gi.genitem,gi.photo,vdr.businessname");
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
				String datevalue = currentBb.getInvdate();
				String formattedDate = DateConverter.convertDateFormat(datevalue);
				currentBb.setInvdate(formattedDate);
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

	// for all in one report
	/*
	 * public List<InvoiceSerialNoBean>
	 * getVendorInvoiceItemwiseDetailedInformations(Connection con,
	 * InvoiceSerialNoBean bb) { PreparedStatement ps = null; ResultSet rs = null;
	 * List<InvoiceSerialNoBean> baseClasses = new ArrayList<>(); StringBuilder
	 * sqlBuilder = new StringBuilder(
	 * "SELECT id.invid, id.qureid, id.genitemid, id.vdrid, id.invfaid, " +
	 * "id.username, id.description, id.status, id.createdat, " +
	 * "id.rate, id.igst, id.hsnid, id.quantity, id.unit, " +
	 * "id.discount, id.totalamount, id.gstrate, id.gstid, " +
	 * "gi.genitem, gi.photo, vdr.businessname, hd.hsncode, " +
	 * "gst.gstid, gst.gstpercentage, " +
	 * "vii.invdate, vii.invqty, vii.grandtotamt, vii.invno, " +
	 * "prop.item_properties, " + "sn.serial_numbers " +
	 * "FROM invoicedetails AS id " +
	 * "INNER JOIN genericitem AS gi ON gi.genitemid = id.genitemid " +
	 * "INNER JOIN hsndetails AS hd ON hd.hsnid = id.hsnid " +
	 * "INNER JOIN gstdetails AS gst ON gst.gstid = id.gstid " +
	 * "INNER JOIN vendorprofile AS vdr ON id.vdrid = vdr.vdrid " +
	 * "LEFT JOIN vdrinvinfos AS vii ON vii.qureid = id.qureid " + "LEFT JOIN (" +
	 * "    SELECT invid, genitemid, GROUP_CONCAT(DISTINCT serialno ORDER BY serialno SEPARATOR ', ') AS serial_numbers "
	 * + "    FROM invitemserialnos GROUP BY invid, genitemid" +
	 * ") AS sn ON sn.invid = id.invid AND sn.genitemid = id.genitemid " +
	 * "LEFT JOIN (" +
	 * "    SELECT vp.invid, vp.genitemid, GROUP_CONCAT(DISTINCT CONCAT(gp.propertyname, "
	 * +
	 * "': ', vp.propvalue) ORDER BY gp.propertyname SEPARATOR ', ') AS item_properties "
	 * + "    FROM vdrinvitemproperties AS vp " +
	 * "    INNER JOIN genericitemproperties AS gp ON gp.gitpid = vp.gitpid " +
	 * "    GROUP BY vp.invid, vp.genitemid" +
	 * ") AS prop ON prop.invid = id.invid AND prop.genitemid = id.genitemid" );
	 * 
	 * List<String> conditions = new ArrayList<>(); List<Object> parameters = new
	 * ArrayList<>();
	 * 
	 * if (bb != null) { if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	 * conditions.add("id.acadid = ?"); parameters.add(bb.getAcadid()); } if
	 * (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	 * conditions.add("id.depid = ?"); parameters.add(bb.getDepid()); } if
	 * (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	 * conditions.add("id.qureid = ?"); parameters.add(bb.getQureid()); } if
	 * (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
	 * conditions.add("id.vdrid = ?"); parameters.add(bb.getVdrid()); } if
	 * (bb.getInvfaid() != null && !bb.getInvfaid().isEmpty()) {
	 * conditions.add("id.invfaid = ?"); parameters.add(bb.getInvfaid()); } if
	 * (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	 * conditions.add("id.invid = ?"); parameters.add(bb.getInvid()); } if
	 * (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	 * conditions.add("id.genitemid = ?"); parameters.add(bb.getGenitemid()); } } if
	 * (!conditions.isEmpty()) {
	 * sqlBuilder.append(" WHERE ").append(String.join(" AND ", conditions)); } try
	 * { ps = con.prepareStatement(sqlBuilder.toString()); for (int i = 0; i <
	 * parameters.size(); i++) { ps.setObject(i + 1, parameters.get(i)); }
	 * 
	 * rs = ps.executeQuery(); while (rs.next()) { InvoiceSerialNoBean currentBb =
	 * new InvoiceSerialNoBean(); currentBb.setInvid(rs.getString("invid"));
	 * currentBb.setQureid(rs.getString("qureid"));
	 * currentBb.setGenitemid(rs.getString("genitemid"));
	 * currentBb.setVdrid(rs.getString("vdrid"));
	 * currentBb.setInvfaid(rs.getString("invfaid"));
	 * currentBb.setUsername(rs.getString("username"));
	 * currentBb.setDescription(rs.getString("description"));
	 * currentBb.setStatus(rs.getString("status"));
	 * currentBb.setCreatedat(rs.getString("createdat"));
	 * currentBb.setItemname(rs.getString("genitem"));
	 * currentBb.setItemphoto(rs.getString("photo"));
	 * currentBb.setBusinessname(rs.getString("businessname"));
	 * currentBb.setPropvalue(rs.getString("item_properties"));
	 * currentBb.setSerialno(rs.getString("serial_numbers"));
	 * currentBb.setInvdate(rs.getString("invdate"));
	 * 
	 * String datevalue = currentBb.getInvdate(); if (datevalue != null) { String
	 * formattedDate = DateConverter.convertDateFormat(datevalue);
	 * currentBb.setInvdate(formattedDate); }
	 * 
	 * currentBb.setInvoiceno(rs.getString("invno"));
	 * currentBb.setInvgrdqty(rs.getString("invqty"));
	 * currentBb.setInvgrdtotal(rs.getString("grandtotamt"));
	 * currentBb.setInvrate(rs.getString("rate"));
	 * currentBb.setIgstpercentage(rs.getString("igst"));
	 * currentBb.setHsnid(rs.getString("hsnid"));
	 * currentBb.setHsncode(rs.getString("hsncode"));
	 * currentBb.setInvqty(rs.getString("quantity"));
	 * currentBb.setInvunit(rs.getString("unit"));
	 * currentBb.setInvdiscount(rs.getString("discount"));
	 * currentBb.setTotalamount(rs.getString("totalamount"));
	 * currentBb.setGstrate(rs.getString("gstrate"));
	 * currentBb.setGstid(rs.getString("gstid"));
	 * currentBb.setGstpercentage(rs.getString("gstpercentage"));
	 * baseClasses.add(currentBb); } } catch (SQLException e) {
	 * log.error("Error retrieving invoice attachment Details: " + e.getMessage());
	 * } finally { if (rs != null) try { rs.close(); } catch (SQLException ignored)
	 * {} if (ps != null) try { ps.close(); } catch (SQLException ignored) {} }
	 * return baseClasses; }
	 */

	public List<InvoiceSerialNoBean> getVendorInvoiceItemwiseDetailedInformations(Connection con,
			InvoiceSerialNoBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<InvoiceSerialNoBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("SELECT id.invid, id.qureid, id.genitemid, id.vdrid, id.invfaid, "
				+ "id.username, id.description, id.status, id.createdat, "
				+ "id.rate, id.igst, id.hsnid, id.quantity, id.unit, "
				+ "id.discount, id.totalamount, id.gstrate, id.gstid, "
				+ "gi.genitem, gi.photo, vdr.businessname, hd.hsncode, " + "gst.gstid, gst.gstpercentage, "
				+ "vii.invdate, vii.invqty, vii.grandtotamt, vii.invno, " + "prop.item_properties "
				// + "sn.serial_numbers "
				+ "FROM invoicedetails AS id " + "INNER JOIN genericitem AS gi ON gi.genitemid = id.genitemid "
				+ "INNER JOIN hsndetails AS hd ON hd.hsnid = id.hsnid "
				+ "INNER JOIN gstdetails AS gst ON gst.gstid = id.gstid "
				+ "INNER JOIN vendorprofile AS vdr ON id.vdrid = vdr.vdrid "
				+ "LEFT JOIN vdrinvinfos AS vii ON vii.qureid = id.qureid "
				// + "LEFT JOIN ("
				// + " SELECT invid, genitemid, GROUP_CONCAT(DISTINCT serialno ORDER BY serialno
				// SEPARATOR ', ') AS serial_numbers "
				// + " FROM invitemserialnos GROUP BY invid, genitemid"
				// + ") AS sn ON sn.invid = id.invid AND sn.genitemid = id.genitemid "
				+ " LEFT JOIN (" + "    SELECT vp.invid, vp.genitemid, GROUP_CONCAT(DISTINCT CONCAT(gp.propertyname, "
				+ "': ', vp.propvalue) ORDER BY gp.propertyname SEPARATOR ', ') AS item_properties "
				+ "    FROM vdrinvitemproperties AS vp "
				+ "    INNER JOIN genericitemproperties AS gp ON gp.gitpid = vp.gitpid "
				+ "    GROUP BY vp.invid, vp.genitemid"
				+ ") AS prop ON prop.invid = id.invid AND prop.genitemid = id.genitemid");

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
				// currentBb.setSerialno(rs.getString("serial_numbers"));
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
				baseClasses.add(currentBb);
			}
		} catch (SQLException e) {
			log.error("Error retrieving invoice attachment Details: " + e.getMessage());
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

	public List<InvoiceSerialNoBean> getVendorInvoiceItemwisePropertyDetails(Connection con, InvoiceSerialNoBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<InvoiceSerialNoBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("SELECT id.invid, id.qureid, id.genitemid, id.vdrid, id.invfaid, "
				+ "id.username, id.description, id.status, id.createdat, "
				+ "id.rate, id.igst, id.hsnid, id.quantity, id.unit, "
				+ "id.discount, id.totalamount, id.gstrate, id.gstid, "
				+ "gi.genitem, gi.photo, vdr.businessname, hd.hsncode, " + "gst.gstid, gst.gstpercentage, "
				+ "vii.invdate, vii.invqty, vii.grandtotamt, vii.invno, "
				+ "vp.invitpropid, gp.propertyname, vp.propvalue FROM invoicedetails AS id "
				+ "INNER JOIN genericitem AS gi ON gi.genitemid = id.genitemid "
				+ "INNER JOIN hsndetails AS hd ON hd.hsnid = id.hsnid "
				+ "INNER JOIN gstdetails AS gst ON gst.gstid = id.gstid "
				+ "INNER JOIN vendorprofile AS vdr ON id.vdrid = vdr.vdrid "
				+ "LEFT JOIN vdrinvinfos AS vii ON vii.qureid = id.qureid "
				+ "LEFT JOIN vdrinvitemproperties AS vp ON vp.invid = id.invid AND vp.genitemid = id.genitemid "
				+ "LEFT JOIN genericitemproperties AS gp ON gp.gitpid = vp.gitpid");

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
				// Map the row-by-row tracking components safely
				currentBb.setInvitpropid(rs.getString("invitpropid")); // Primary tracking key
				currentBb.setItempropertyname(rs.getString("propertyname")); // Viewable label (e.g. BRAND NAME)
				currentBb.setPropvalue(rs.getString("propvalue")); // Update value field (e.g. BENQ)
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
				baseClasses.add(currentBb);
			}
		} catch (SQLException e) {
			log.error("Error retrieving invoice attachment Details: " + e.getMessage());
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

	public List<InvoiceSerialNoBean> getVendorInvoiceItemwiseSerialNoDetlUpdate(Connection con,
			InvoiceSerialNoBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<InvoiceSerialNoBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("SELECT id.invid, id.qureid, id.genitemid, id.vdrid, id.invfaid, "
				+ "id.username, id.status, id.createdat, " + "id.rate, id.igst, id.hsnid, id.quantity, id.unit, "
				+ "id.discount, id.totalamount, id.gstrate, id.gstid, "
				+ "gi.genitem, gi.photo, vdr.businessname, hd.hsncode, " + "gst.gstid, gst.gstpercentage, "
				+ "vii.invdate, vii.invqty, vii.grandtotamt, vii.invno, "
				+ "sn.invsnid, sn.serialno, sn.description AS serial_desc " 
				+ "FROM invoicedetails AS id " + "INNER JOIN genericitem AS gi ON gi.genitemid = id.genitemid "
				+ "INNER JOIN hsndetails AS hd ON hd.hsnid = id.hsnid "
				+ "INNER JOIN gstdetails AS gst ON gst.gstid = id.gstid "
				+ "INNER JOIN vendorprofile AS vdr ON id.vdrid = vdr.vdrid "
				+ "LEFT JOIN vdrinvinfos AS vii ON vii.qureid = id.qureid "
				+ "INNER JOIN invitemserialnos AS sn ON sn.qureid = id.qureid AND sn.genitemid = id.genitemid"); 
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
				InvoiceSerialNoBean currentBb = new InvoiceSerialNoBean();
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
				currentBb.setInvsnid(rs.getString("invsnid")); // Serial Primary Key
				currentBb.setSerialno(rs.getString("serialno")); // Actual Serial String
				currentBb.setDescription(rs.getString("serial_desc")); // Row Serial Description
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
				baseClasses.add(currentBb);
					}
					} catch (SQLException e) {
						log.error("Error retrieving invoice serial number details: " + e.getMessage());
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
	
	public List<InvoiceSerialNoBean> getVendorInvoiceItemSpecwiseSerialNoDetlUpdate(
	        Connection con, InvoiceSerialNoBean bb) {

	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    List<InvoiceSerialNoBean> baseClasses = new ArrayList<>();

	    StringBuilder sqlBuilder = new StringBuilder(
	            "SELECT "
	          + "id.invid, "
	          + "id.qureid, "
	          + "id.genitemid, "
	          + "id.vdrid, "
	          + "id.invfaid, "
	          + "id.username, "
	          + "id.status, "
	          + "id.createdat, "
	          + "id.rate, "
	          + "id.igst, "
	          + "id.hsnid, "
	          + "id.quantity, "
	          + "id.unit, "
	          + "id.discount, "
	          + "id.totalamount, "
	          + "id.gstrate, "
	          + "id.gstid, "

	          + "gi.genitem, "
	          + "gi.photo, "
	          + "vdr.businessname, "
	          + "hd.hsncode, "
	          + "gst.gstid, "
	          + "gst.gstpercentage, "

	          + "vii.invdate, "
	          + "vii.invqty, "
	          + "vii.grandtotamt, "
	          + "vii.invno, "

	          // Vendor invoice item property
	          + "vp.invitpropid, "
	          + "vp.gitpid, "
	          + "vp.qupripid, "
	          + "vp.propvalue, "

	          // Serial number
	        //  + "sn.invsnid, "
	          + "sn.invpropsnid,"
	          + "sn.serialno, "
	          + "sn.description AS serial_desc "
	          + "FROM invoicedetails AS id "
	          + "INNER JOIN genericitem AS gi "
	          + "ON gi.genitemid = id.genitemid "
	          + "INNER JOIN hsndetails AS hd "
	          + "ON hd.hsnid = id.hsnid "
	          + "INNER JOIN gstdetails AS gst "
	          + "ON gst.gstid = id.gstid "
	          + "INNER JOIN vendorprofile AS vdr "
	          + "ON vdr.vdrid = id.vdrid "
	          + "LEFT JOIN vdrinvinfos AS vii "
	          + "ON vii.qureid = id.qureid "
	          // IMPORTANT:
	          // vdrinvitemproperties must exist
	          + "INNER JOIN vdrinvitemproperties AS vp "
	          + "ON vp.invid = id.invid "
	          // IMPORTANT:
	          // serial number must exist for that property
	          + "INNER JOIN invitemspecserialnos AS sn "
	          + "ON sn.invitpropid = vp.invitpropid "
	          + "AND sn.serialno IS NOT NULL "
	          + "AND sn.serialno <> '' "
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

	        if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	            conditions.add("id.invid = ?");
	            parameters.add(bb.getInvid());
	        }

	        if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	            conditions.add("id.genitemid = ?");
	            parameters.add(bb.getGenitemid());
	        }
	        
	        if (bb.getInvitpropid() != null && !bb.getInvitpropid().isEmpty()) {
	            conditions.add("sn.invitpropid = ?");
	            parameters.add(bb.getInvitpropid());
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
	            InvoiceSerialNoBean currentBb =
	                    new InvoiceSerialNoBean();
	            currentBb.setInvid(
	                    rs.getString("invid"));
	            currentBb.setQureid(
	                    rs.getString("qureid"));

	            currentBb.setGenitemid(
	                    rs.getString("genitemid"));

	            currentBb.setVdrid(
	                    rs.getString("vdrid"));

	            currentBb.setInvfaid(
	                    rs.getString("invfaid"));

	            currentBb.setUsername(
	                    rs.getString("username"));

	            currentBb.setStatus(
	                    rs.getString("status"));

	            currentBb.setCreatedat(
	                    rs.getString("createdat"));

	            currentBb.setItemname(
	                    rs.getString("genitem"));

	            currentBb.setItemphoto(
	                    rs.getString("photo"));

	            currentBb.setBusinessname(
	                    rs.getString("businessname"));

	            // Property details
	            currentBb.setInvitpropid(
	                    rs.getString("invitpropid"));

	            currentBb.setGitpid(
	                    rs.getString("gitpid"));

	            currentBb.setQupripid(
	                    rs.getString("qupripid"));

	            currentBb.setPropvalue(
	                    rs.getString("propvalue"));

	            // Serial number details
				/*
				 * currentBb.setInvsnid( rs.getString("invsnid"));
				 */

	            currentBb.setSerialno(
	                    rs.getString("serialno"));

	            currentBb.setDescription(
	                    rs.getString("serial_desc"));

	            // Invoice information
	            currentBb.setInvdate(
	                    rs.getString("invdate"));

	            String datevalue = currentBb.getInvdate();

	            if (datevalue != null && !datevalue.isEmpty()) {
	                currentBb.setInvdate(
	                        DateConverter.convertDateFormat(datevalue));
	            }

	            currentBb.setInvoiceno(
	                    rs.getString("invno"));

	            currentBb.setInvgrdqty(
	                    rs.getString("invqty"));

	            currentBb.setInvgrdtotal(
	                    rs.getString("grandtotamt"));

	            // Invoice item details
	            currentBb.setInvrate(
	                    rs.getString("rate"));

	            currentBb.setIgstpercentage(
	                    rs.getString("igst"));

	            currentBb.setHsnid(
	                    rs.getString("hsnid"));

	            currentBb.setHsncode(
	                    rs.getString("hsncode"));

	            currentBb.setInvqty(
	                    rs.getString("quantity"));

	            currentBb.setInvunit(
	                    rs.getString("unit"));

	            currentBb.setInvdiscount(
	                    rs.getString("discount"));

	            currentBb.setTotalamount(
	                    rs.getString("totalamount"));

	            currentBb.setGstrate(
	                    rs.getString("gstrate"));

	            currentBb.setGstid(
	                    rs.getString("gstid"));

	            currentBb.setGstpercentage(
	                    rs.getString("gstpercentage"));
			currentBb.setInvpropsnid(rs.getString("sn.invpropsnid"));
	            baseClasses.add(currentBb);
	        }

	    } catch (SQLException e) {

	        log.error(
	                "Error retrieving invoice serial number details: "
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
	
	public List<InvoiceSerialNoBean> getVendorInvoiceItemSpecwiseSerialwoDeftProd(
	        Connection con, InvoiceSerialNoBean bb) {

	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    List<InvoiceSerialNoBean> baseClasses = new ArrayList<>();

	    StringBuilder sqlBuilder = new StringBuilder(
	            "SELECT "
	          + "id.invid, "
	          + "id.qureid, "
	          + "id.genitemid, "
	          + "id.vdrid, "
	          + "id.invfaid, "
	          + "id.username, "
	          + "id.status, "
	          + "id.createdat, "
	          + "id.rate, "
	          + "id.igst, "
	          + "id.hsnid, "
	          + "id.quantity, "
	          + "id.unit, "
	          + "id.discount, "
	          + "id.totalamount, "
	          + "id.gstrate, "
	          + "id.gstid, "

	          + "gi.genitem, "
	          + "gi.photo, "
	          + "vdr.businessname, "
	          + "hd.hsncode, "
	          + "gst.gstid, "
	          + "gst.gstpercentage, "

	          + "vii.invdate, "
	          + "vii.invqty, "
	          + "vii.grandtotamt, "
	          + "vii.invno, "
	          + "sn.invpropsnid AS invpropsnid, "
	          // Vendor invoice item property
	          + "vp.invitpropid, "
	          + "vp.gitpid, "
	          + "vp.qupripid, "
	          + "vp.propvalue, "

	          // Serial number
	        //  + "sn.invsnid, "
	          
	          + "sn.serialno, "
	          + "sn.description AS serial_desc "
	          + "FROM invoicedetails AS id "
	          + "INNER JOIN genericitem AS gi "
	          + "ON gi.genitemid = id.genitemid "
	          + "INNER JOIN hsndetails AS hd "
	          + "ON hd.hsnid = id.hsnid "
	          + "INNER JOIN gstdetails AS gst "
	          + "ON gst.gstid = id.gstid "
	          + "INNER JOIN vendorprofile AS vdr "
	          + "ON vdr.vdrid = id.vdrid "
	          + "LEFT JOIN vdrinvinfos AS vii "
	          + "ON vii.qureid = id.qureid "
	          // IMPORTANT:
	          // vdrinvitemproperties must exist
	          + "INNER JOIN vdrinvitemproperties AS vp "
	          + "ON vp.invid = id.invid "
	          // IMPORTANT:
	          // serial number must exist for that property
	          + "INNER JOIN invitemspecserialnos AS sn "
	          + "ON sn.invitpropid = vp.invitpropid "
	          + "AND sn.serialno IS NOT NULL "
	          + "AND sn.serialno <> '' "
	          + " LEFT JOIN qualitycheckspecserino AS qc "
	          + " ON qc.invpropsnid = sn.invpropsnid ");

	    List<String> conditions = new ArrayList<>();
	    conditions.add("qc.qcspseid IS NULL");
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
	        
	        if (bb.getInvitpropid() != null && !bb.getInvitpropid().isEmpty()) {
	            conditions.add("sn.invitpropid = ?");
	            parameters.add(bb.getInvitpropid());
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
	            InvoiceSerialNoBean currentBb =
	                    new InvoiceSerialNoBean();
	            currentBb.setInvid(
	                    rs.getString("invid"));
	            currentBb.setQureid(
	                    rs.getString("qureid"));

	            currentBb.setGenitemid(
	                    rs.getString("genitemid"));

	            currentBb.setVdrid(
	                    rs.getString("vdrid"));

	            currentBb.setInvfaid(
	                    rs.getString("invfaid"));

	            currentBb.setUsername(
	                    rs.getString("username"));

	            currentBb.setStatus(
	                    rs.getString("status"));

	            currentBb.setCreatedat(
	                    rs.getString("createdat"));

	            currentBb.setItemname(
	                    rs.getString("genitem"));

	            currentBb.setItemphoto(
	                    rs.getString("photo"));

	            currentBb.setBusinessname(
	                    rs.getString("businessname"));

	            // Property details
	            currentBb.setInvitpropid(
	                    rs.getString("invitpropid"));

	            currentBb.setGitpid(
	                    rs.getString("gitpid"));

	            currentBb.setQupripid(
	                    rs.getString("qupripid"));

	            currentBb.setPropvalue(
	                    rs.getString("propvalue"));

	            // Serial number details
				/*
				 * currentBb.setInvsnid( rs.getString("invsnid"));
				 */

	            currentBb.setSerialno(
	                    rs.getString("serialno"));

	            currentBb.setDescription(
	                    rs.getString("serial_desc"));

	            // Invoice information
	            currentBb.setInvdate(
	                    rs.getString("invdate"));

	            String datevalue = currentBb.getInvdate();

	            if (datevalue != null && !datevalue.isEmpty()) {
	                currentBb.setInvdate(
	                        DateConverter.convertDateFormat(datevalue));
	            }

	            currentBb.setInvoiceno(
	                    rs.getString("invno"));

	            currentBb.setInvgrdqty(
	                    rs.getString("invqty"));

	            currentBb.setInvgrdtotal(
	                    rs.getString("grandtotamt"));

	            // Invoice item details
	            currentBb.setInvrate(
	                    rs.getString("rate"));

	            currentBb.setIgstpercentage(
	                    rs.getString("igst"));

	            currentBb.setHsnid(
	                    rs.getString("hsnid"));
	            currentBb.setHsncode(
	                    rs.getString("hsncode"));
	            currentBb.setInvqty(
	                    rs.getString("quantity"));
	            currentBb.setInvunit(
	                    rs.getString("unit"));
	            currentBb.setInvdiscount(
	                    rs.getString("discount"));
	            currentBb.setTotalamount(
	                    rs.getString("totalamount"));
	            currentBb.setGstrate(
	                    rs.getString("gstrate"));
	            currentBb.setGstid(
	                    rs.getString("gstid"));
	            currentBb.setGstpercentage(
	                    rs.getString("gstpercentage"));
	            currentBb.setInvpropsnid(rs.getString("invpropsnid"));
			
	            baseClasses.add(currentBb);
	        }

	    } catch (SQLException e) {

	        log.error(
	                "Error retrieving invoice serial number details: "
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

	public List<InvoiceSerialNoBean> getInvoiceItemSpecPriceDetails(
	        Connection con, InvoiceSerialNoBean bb) {
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    List<InvoiceSerialNoBean> baseClasses = new ArrayList<>();
	    StringBuilder sqlBuilder = new StringBuilder("select itspecinvid,acadid,depid,"
	    		+ "qureid,invid,genitemid,gitpid,qupripid,"
	            + "invitpropid,vdrid,invfaid,igst,rate,quantity,unit,discount,totalamount,"
	            + "gstrate,username,description,status,createdat from itemspecinvoicedetails");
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
	        if (bb.getInvfaid() != null && !bb.getInvfaid().isEmpty()) {
	            conditions.add("invfaid = ?");
	            parameters.add(bb.getInvfaid());
	        }
	        if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	            conditions.add("invid = ?");
	            parameters.add(bb.getInvid());
	        }
	        if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	            conditions.add("genitemid = ?");
	            parameters.add(bb.getGenitemid());
	        }
	        if (bb.getInvitpropid() != null && !bb.getInvitpropid().isEmpty()) {
	            conditions.add("invitpropid = ?");
	            parameters.add(bb.getInvitpropid());
	        }
  	        if (bb.getGitpid() != null && !bb.getGitpid().isEmpty()) {
	            conditions.add("gitpid = ?");
	            parameters.add(bb.getGitpid());
	        }
	        if (bb.getQupripid() != null && !bb.getQupripid().isEmpty()) {
	            conditions.add("qupripid = ?");
	            parameters.add(bb.getQupripid());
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
	            InvoiceSerialNoBean currentBb = new InvoiceSerialNoBean();
	            currentBb.setItspecinvid(
	                    rs.getString("itspecinvid"));
	            currentBb.setAcadid(
	                    rs.getString("acadid"));
	            currentBb.setDepid(
	                    rs.getString("depid"));
	            currentBb.setQureid(
	                    rs.getString("qureid"));
	            currentBb.setInvid(
	                    rs.getString("invid"));
	            currentBb.setGenitemid(
	                    rs.getString("genitemid"));
	            currentBb.setGitpid(rs.getString("gitpid"));
	            currentBb.setQupripid(rs.getString("qupripid"));
	            currentBb.setInvitpropid(rs.getString("invitpropid"));
	            currentBb.setVdrid(rs.getString("vdrid"));
	            currentBb.setInvfaid(rs.getString("invfaid"));
	            currentBb.setIgst(rs.getString("igst"));
	            currentBb.setRate(rs.getString("rate"));
	            currentBb.setInvqty(rs.getString("quantity"));
	            currentBb.setInvunit(rs.getString("unit"));
	            currentBb.setInvdiscount(rs.getString("discount"));
	            currentBb.setTotalamount(rs.getString("totalamount"));
	            currentBb.setGstrate(rs.getString("gstrate"));
	            currentBb.setUsername(rs.getString("username"));
	            currentBb.setDescription(rs.getString("description"));
	            currentBb.setStatus(rs.getString("status"));
	            currentBb.setCreatedat(rs.getString("createdat"));
	            baseClasses.add(currentBb);
	        }
	    } catch (SQLException e) {
	        log.error(
	                "Error retrieving  "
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
	
	
	public boolean updateInvoicePriceDetails(Connection con, InvoiceSerialNoBean beanValue) {
		PreparedStatement psInvoice = null;
		PreparedStatement psGst = null;
		PreparedStatement psHsn = null;
		String invId = null;
		try {
			if (beanValue != null) {
				invId = beanValue.getInvid();
			}
			log.debug("DAO starting comprehensive isolated update sequence for invid: {}", invId);
			String updateInvoiceQuery = "UPDATE invoicedetails SET igst = ?, rate = ?, quantity = ?, unit = ?, discount = ?, totalamount = ? WHERE invid = ?";
			psInvoice = con.prepareStatement(updateInvoiceQuery);
			psInvoice.setString(1, beanValue.getIgstpercentage());
			psInvoice.setString(2, beanValue.getInvrate());
			psInvoice.setString(3, beanValue.getInvqty());
			psInvoice.setString(4, beanValue.getInvunit());
			psInvoice.setString(5, beanValue.getInvdiscount());
			psInvoice.setString(6, beanValue.getTotalamount());
			psInvoice.setString(7, beanValue.getInvid());
			int invoiceCount = psInvoice.executeUpdate();
			log.info("Invoicedetails table update complete. Rows modified: {}. invid: {}", invoiceCount, invId);
			String updateGstQuery = "UPDATE gstdetails SET gstpercentage = ? WHERE genitemid = ? AND status = 'active'";
			psGst = con.prepareStatement(updateGstQuery);
			psGst.setString(1, beanValue.getGstpercentage());
			psGst.setString(2, beanValue.getGenitemid());
			int gstCount = psGst.executeUpdate();
			log.info("Gstdetails table update complete. Rows modified: {}. genitemid: {}", gstCount,
					beanValue.getGenitemid());

			String updateHsnQuery = "UPDATE hsndetails SET hsncode = ? WHERE genitemid = ? AND status = 'active'";
			psHsn = con.prepareStatement(updateHsnQuery);
			psHsn.setString(1, beanValue.getHsncode()); // Pulls the target alpha-numeric HSN/SAC code string
			psHsn.setString(2, beanValue.getGenitemid());
			int hsnCount = psHsn.executeUpdate();
			log.info("Hsndetails table update complete. Rows modified: {}. genitemid: {}", hsnCount,
					beanValue.getGenitemid());
			return (invoiceCount > 0 || gstCount > 0 || hsnCount > 0);
		} catch (Exception e) {
			log.error("Fatal transaction execution exception encountered inside batch table update loop for invid: {}",
					invId, e);
			return false;
		} finally {
			close(psInvoice);
			close(psGst);
			close(psHsn);
		}
	}

	public boolean updateItemSpecification(Connection con, InvoiceSerialNoBean beanValue) {
		PreparedStatement ps = null;
		String propId = null;

		try {
			if (beanValue != null) {
				propId = beanValue.getInvitpropid();
			}
			log.debug("DAO starting update sequence for single item specification. Property ID: {}", propId);

			// Target query updating only the target text specification column matching the
			// primary key
			String updateQuery = "UPDATE vdrinvitemproperties SET propvalue = ? " + "WHERE invitpropid = ?";

			ps = con.prepareStatement(updateQuery);

			ps.setString(1, beanValue.getPropvalue());
			ps.setString(2, propId);

			log.trace("Executing single row specification prepared statement update for Property ID: {}", propId);
			int count = ps.executeUpdate();

			if (count > 0) {
				log.info("Item specification updated successfully. Rows modified: {}. Property ID: {}", count, propId);
				return true;
			} else {
				log.warn("No item specification row was targeted or found matching criteria for Property ID: {}",
						propId);
				return false;
			}
		} catch (Exception e) {
			log.error(
					"Fatal transaction execution exception encountered while updating item specification. Property ID: {}",
					propId, e);
			return false;
		} finally {
			// Keeps consistency with your custom resource release pattern wrapper
			close(ps);
		}
	}

	public boolean updateVendorInvoiceMasterDetails(Connection con, InvoiceSerialNoBean beanValue) {
		PreparedStatement ps = null;
		String vdrInvId = null;

		try {
			if (beanValue != null) {
				vdrInvId = beanValue.getInvid();
			}
			log.debug("DAO execution processing update against master table 'vdrinvinfos' for VDRINVID: {}", vdrInvId);

			String updateQuery = "UPDATE vdrinvinfos SET invno = ?, invdate = ?, invqty = ?, "
					+ "grandtotamt = ? WHERE invid = ?";

			ps = con.prepareStatement(updateQuery);

			ps.setString(1, beanValue.getInvoiceno());
			ps.setString(2, beanValue.getInvdate());
			ps.setString(3, beanValue.getInvgrdqty());
			ps.setString(4, beanValue.getInvgrdtotal());
			ps.setString(5, vdrInvId);

			int count = ps.executeUpdate();

			if (count > 0) {
				log.info("Vendor invoice master records modified successfully. Count: {}. VDRINVID: {}", count,
						vdrInvId);
				return true;
			} else {
				log.warn("No rows found matching provided parameters for update constraint targeting VDRINVID: {}",
						vdrInvId);
				return false;
			}
		} catch (Exception e) {
			log.error(
					"Fatal transaction execution exception encountered while saving invoice master info. VDRINVID: {}",
					vdrInvId, e);
			return false;
		} finally {
			close(ps);
		}
	}

	public boolean updateItemSpecSerialNumber(Connection con, InvoiceSerialNoBean beanValue) {
		PreparedStatement ps = null;
		String snId = null;

		try {
			if (beanValue != null) {
				snId = beanValue.getInvpropsnid();
			}
			log.debug("DAO starting update query execution against table 'invitemspecserialnos' for invpropsnid: {}", snId);

			// Query targets the exact record based on the bigint auto_increment primary key
			String updateQuery = "UPDATE invitemspecserialnos SET serialno = ? WHERE invpropsnid = ?";

			ps = con.prepareStatement(updateQuery);

			ps.setString(1, beanValue.getSerialno());

			ps.setString(2, snId.trim());

			log.trace(
					"Executing generic item specification serial number prepared statement query update parameters against target invsnid reference: {}",
					snId);
			int count = ps.executeUpdate();

			if (count > 0) {
				log.info("generic item specification Serial number entry record saved successfully. Rows modified: {}. invpropsnid: {}", count, snId);
				return true;
			} else {
				log.warn(
						"No generic item specification serial number rows targeted for modification or found matching criteria for constraint context invpropsnid: {}",
						snId);
				return false;
			}
		} catch (Exception e) {
			log.error(
					"Fatal transaction execution exception encountered while updating generic item specification serial number configuration metrics. Target invpropsnid: {}",
					snId, e);
			return false;
		} finally {
			// Keeps consistency with your custom resource release pattern wrapper
			close(ps);
		}
	}
	
	public boolean updateItemSerialNumber(Connection con, InvoiceSerialNoBean beanValue) {
		PreparedStatement ps = null;
		String snId = null;

		try {
			if (beanValue != null) {
				snId = beanValue.getInvsnid();
			}
			log.debug("DAO starting update query execution against table 'invitemserialnos' for INVSNID: {}", snId);

			// Query targets the exact record based on the bigint auto_increment primary key
			String updateQuery = "UPDATE invitemserialnos SET serialno = ? WHERE invsnid = ?";

			ps = con.prepareStatement(updateQuery);

			ps.setString(1, beanValue.getSerialno());

			ps.setString(2, snId.trim());

			log.trace(
					"Executing serial number prepared statement query update parameters against target invsnid reference: {}",
					snId);
			int count = ps.executeUpdate();

			if (count > 0) {
				log.info("Serial number entry record saved successfully. Rows modified: {}. INVSNID: {}", count, snId);
				return true;
			} else {
				log.warn(
						"No serial number rows targeted for modification or found matching criteria for constraint context INVSNID: {}",
						snId);
				return false;
			}
		} catch (Exception e) {
			log.error(
					"Fatal transaction execution exception encountered while updating serial number configuration metrics. Target INVSNID: {}",
					snId, e);
			return false;
		} finally {
			// Keeps consistency with your custom resource release pattern wrapper
			close(ps);
		}
	}

	public boolean deleteInvoiceLineItemRow(Connection con, InvoiceSerialNoBean sb) {
		boolean deletionSuccessful = false;
		String invId = sb.getInvid();
		int rowsAffected = 0;
		// Validate input parameters
		if (invId == null || invId.trim().isEmpty()) {
			log.warn("DAO: Attempt to delete Invoice Details with null or empty ID. Returning false.");
			return false;
		}
		// Try-with-resources handles statement closure automatically without needing a
		// finally block for ps
		try (PreparedStatement psSerial = con.prepareStatement("delete from invitemserialnos where invid = ?");
			 PreparedStatement psSpeci = con.prepareStatement("delete from vdrinvitemproperties where invid = ?");
			 PreparedStatement psInvoice = con.prepareStatement("delete from invoicedetails where invid = ?")) {
			con.setAutoCommit(false);
			long parsedInvId = Long.parseLong(invId.trim());
			// Step 1: Clean up child records from invitemserialnos
			psSerial.setLong(1, parsedInvId);
			psSerial.executeUpdate();
			// Step 2: Clean up child records from invvdritemspeci
			psSpeci.setLong(1, parsedInvId);
			psSpeci.executeUpdate();
			// Step 3: Clean up parent row from invoicedetails last
			psInvoice.setLong(1, parsedInvId);
			rowsAffected = psInvoice.executeUpdate();
			if (rowsAffected > 0) {
				con.commit();
				log.info("DAO: Successfully deleted Invoice Details with ID: " + invId);
				deletionSuccessful = true;
			} else {
				con.rollback();
				log.warn("DAO: No Invoice Details found with ID: " + invId + ". Rolling back transaction.");
			}
		} catch (SQLException e) {
			log.error("DAO: Database error during deletion of Invoice Details with ID: " + invId + ". Error: "
					+ e.getMessage(), e);
			try {
				if (con != null && !con.getAutoCommit()) {
					con.rollback();
					log.info("DAO: Transaction rolled back successfully.");
				}
			} catch (SQLException rollbackEx) {
				log.error("DAO: Error during rollback for Invoice Details ID: " + invId, rollbackEx);
			}
			throw new DatabaseConnectionException(
					"Database error occurred while deleting Invoice Details for ID: " + invId, e);
		} catch (Exception e) {
			log.error("DAO: Unexpected error while deleting Invoice Details with ID: " + invId, e);
		} finally {
			try {
				if (con != null) {
					// Reset auto-commit state so the connection is clean for the next service loop
					con.setAutoCommit(true);
				}
			} catch (Exception e) {
				log.error("Error while resetting auto-commit state on database connection.", e);
			}
		}

		return deletionSuccessful;
	}
	
	public boolean updateGenItemSpecDetails(Connection con, InvoiceSerialNoBean beanValue) {
		PreparedStatement psInvoice = null;
		PreparedStatement psGst = null;
		PreparedStatement psHsn = null;
		String invId = null;
		try {
			if (beanValue != null) {
				invId = beanValue.getInvid();
			}
			log.debug("DAO starting comprehensive isolated update sequence for itspecinvid: {}");
			String updateInvoiceQuery = "UPDATE itemspecinvoicedetails SET igst = ?, rate = ?, quantity = ?, "
					+ "unit = ?, discount = ?, totalamount = ?,gstrate=? WHERE itspecinvid = ?";
			psInvoice = con.prepareStatement(updateInvoiceQuery);
			psInvoice.setString(1, beanValue.getIgstpercentage());
			psInvoice.setString(2, beanValue.getInvrate());
			psInvoice.setString(3, beanValue.getInvqty());
			psInvoice.setString(4, beanValue.getInvunit());
			psInvoice.setString(5, beanValue.getInvdiscount());
			psInvoice.setString(6, beanValue.getTotalamount());
			psInvoice.setString(7, beanValue.getGstpercentage());
			psInvoice.setString(8, beanValue.getItspecinvid());
			int invoiceCount = psInvoice.executeUpdate();
			log.info("Invoice details update complete. ", invoiceCount, invId);
			return (invoiceCount > 0);
		} catch (Exception e) {
			log.error("Fatal transaction execution exception encountered inside batch table update loop for itspecinvid: {}",
					invId, e);
			return false;
		} finally {
			close(psInvoice);
			close(psGst);
			close(psHsn);
		}
	}
	
	public List<InvoiceSerialNoBean> getInvoiceItemSerialNumberwithoutDefectProducts(Connection con,InvoiceSerialNoBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<InvoiceSerialNoBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("SELECT id.invid, id.qureid, id.genitemid, id.vdrid, id.invfaid, "
				+ "id.username, id.status, id.createdat, " + "id.rate, id.igst, id.hsnid, id.quantity, id.unit, "
				+ "id.discount, id.totalamount, id.gstrate, id.gstid, "
				+ "gi.genitem, gi.photo, vdr.businessname, hd.hsncode, " + "gst.gstid, gst.gstpercentage, "
				+ "vii.invdate, vii.invqty, vii.grandtotamt, vii.invno, "
				+ "sn.invsnid, sn.serialno, sn.description AS serial_desc " 
				+ "FROM invoicedetails AS id " + "INNER JOIN genericitem AS gi ON gi.genitemid = id.genitemid "
				+ "INNER JOIN hsndetails AS hd ON hd.hsnid = id.hsnid "
				+ "INNER JOIN gstdetails AS gst ON gst.gstid = id.gstid "
				+ "INNER JOIN vendorprofile AS vdr ON id.vdrid = vdr.vdrid "
				+ "LEFT JOIN vdrinvinfos AS vii ON vii.qureid = id.qureid "
				+ "INNER JOIN invitemserialnos AS sn ON sn.qureid = id.qureid AND sn.genitemid = id.genitemid "
				+ "LEFT JOIN qualitycheckserino AS qc ON qc.invsnid = sn.invsnid");
		List<String> conditions = new ArrayList<>();
		conditions.add("qc.qcseid IS NULL");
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
				InvoiceSerialNoBean currentBb = new InvoiceSerialNoBean();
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
				currentBb.setInvsnid(rs.getString("invsnid")); // Serial Primary Key
				currentBb.setSerialno(rs.getString("serialno")); // Actual Serial String
				currentBb.setDescription(rs.getString("serial_desc")); // Row Serial Description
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
				baseClasses.add(currentBb);
					}
					} catch (SQLException e) {
						log.error("Error retrieving invoice serial number details: " + e.getMessage());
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

}