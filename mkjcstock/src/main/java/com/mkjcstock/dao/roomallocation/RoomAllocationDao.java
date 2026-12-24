package com.mkjcstock.dao.roomallocation;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.bean.roomallocation.RoomAllocationBean;
import com.mkjcstock.dao.connection.basedao.BaseDAO;
import com.mkjcstock.utility.date.dateconversion.DateConverter;

public class RoomAllocationDao extends BaseDAO {
	private static final Logger log = LogManager.getLogger(RoomAllocationDao.class);
	/*
	 * public RoomAllocationBean addRoomAllocationDetails(Connection con,
	 * RoomAllocationBean bean) throws SQLException { String sql =
	 * "insert into itemroomallocation(acadid,depid,qureid,genitemid,invid,romid," +
	 * "allotedqty,datevalue,description,status,username," +
	 * "createdat) values(?,?,?,?,?,?,?,?,?,?,?,now())"; try (PreparedStatement ps =
	 * con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) { ps.setString(1,
	 * bean.getAcadid()); ps.setString(2, bean.getDepid()); ps.setString(3,
	 * bean.getQureid()); ps.setString(4, bean.getGenitemid()); ps.setString(5,
	 * bean.getInvid()); ps.setString(6, bean.getRoomid()); ps.setString(7,
	 * bean.getAllotedqty()); ps.setString(8, bean.getDatevalue()); ps.setString(9,
	 * bean.getDescription()); ps.setString(10, bean.getStatus()); ps.setString(11,
	 * bean.getUsername()); if (ps.executeUpdate() == 0) { return null; } try
	 * (ResultSet rs = ps.getGeneratedKeys()) { if (rs.next()) {
	 * bean.setGrialid(rs.getString(1)); } } return bean; } catch (SQLException e) {
	 * log.error("Error Inserting Room Allocation", e); throw e; } }
	 */
	
	public RoomAllocationBean addRoomAllocationDetails(Connection con, RoomAllocationBean bean) throws SQLException {
		String updateSql = "UPDATE invoicedetails SET remqty = COALESCE(remqty, quantity) - ? "
				+ "WHERE invid = ? AND COALESCE(remqty, quantity) >= ?";
		String insertSql = "INSERT INTO itemroomallocation (acadid, depid, qureid, genitemid, invid, romid, "
				+ "allotedqty, datevalue, description, status, username, createdat) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";
		try {
			BigDecimal qty = new BigDecimal(bean.getAllotedqty());
			if (qty.signum() <= 0) {
				throw new SQLException("Allocated quantity must be greater than zero");
			}
			try (PreparedStatement updatePs = con.prepareStatement(updateSql)) {
				updatePs.setBigDecimal(1, qty);
				updatePs.setString(2, bean.getInvid());
				updatePs.setBigDecimal(3, qty);
				if (updatePs.executeUpdate() != 1) {
					throw new SQLException(
							"Invoice detail not found or remaining quantity is insufficient. invid=" + bean.getInvid());
				}
			}
			try (PreparedStatement insertPs = con.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
				insertPs.setString(1, bean.getAcadid());
				insertPs.setString(2, bean.getDepid());
				insertPs.setString(3, bean.getQureid());
				insertPs.setString(4, bean.getGenitemid());
				insertPs.setString(5, bean.getInvid());
				insertPs.setString(6, bean.getRoomid());
				insertPs.setBigDecimal(7, qty);
				insertPs.setString(8, bean.getDatevalue());
				insertPs.setString(9, bean.getDescription());
				insertPs.setString(10, bean.getStatus());
				insertPs.setString(11, bean.getUsername());
				if (insertPs.executeUpdate() != 1) {
					throw new SQLException("Room allocation insert failed");
				}
				try (ResultSet rs = insertPs.getGeneratedKeys()) {
					if (rs.next()) {
						bean.setGrialid(rs.getString(1));
					}
				}
			}
			return bean;
		} catch (SQLException e) {
			log.error("Error inserting room allocation or updating invoice details remqty", e);
			throw e;
		} catch (NumberFormatException e) {
			throw new SQLException("Invalid allocated quantity: " + bean.getAllotedqty(), e);
		}
	}

	public List<RoomAllocationBean> getInvidDetails(Connection con, RoomAllocationBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<RoomAllocationBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("SELECT ia.invfaid,ia.filename,id.invid FROM invfileattach AS ia "
				+ "INNER JOIN invoicedetails AS id ON id.invfaid = ia.invfaid");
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
			if (bb.getInvoiceno() != null && !bb.getInvoiceno().isEmpty()) {
				conditions.add("ia.invoiceno = ?");
				parameters.add(bb.getInvoiceno());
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
				RoomAllocationBean currentBb = new RoomAllocationBean();
				currentBb.setInvid(rs.getString("id.invid"));
				currentBb.setInvfaid(rs.getString("ia.invfaid"));
				currentBb.setFilename(rs.getString("ia.filename"));
				baseClasses.add(currentBb);
			}
		} catch (SQLException e) {
			log.error("Error retrieving Room Allocation details: " + e.getMessage());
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

	public List<RoomAllocationBean> getRoomAllocationDetails(Connection con, RoomAllocationBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<RoomAllocationBean> allocations = new ArrayList<>();
		StringBuilder sql = new StringBuilder("SELECT ira.grialid AS ira_grialid,dt.departmentname,gi.genitem, "
				+ "ip.itemproperties AS itemproperties, ira.acadid AS ira_acadid, ira.depid AS ira_depid, "
				+ "ira.qureid AS ira_qureid, ira.genitemid AS ira_genitemid, ira.invid AS ira_invid, "
				+ "ira.romid AS ira_romid, ira.allotedqty AS ira_allotedqty,ira.datevalue AS ira_datevalue, "
				+ "ira.description AS ira_description, ira.status AS ira_status, "
				+ "ira.username AS ira_username, ira.createdat AS ira_createdat, "
				+ "img.itemcodes AS itemcodes, img.filenames AS filenames, "
				+ "ay.academicyear AS academicyear, dt.departmentname AS departmentname, "
				+ "qr.quotationno AS quotationno, gi.genitem AS genitem, gi.photo AS photo,gi.itemcode, "
				+ "id.vdrid AS vdrid, id.rate AS rate, id.igst AS igst, id.hsnid AS hsnid, "
				+ "id.quantity AS quantity, id.unit AS unit, id.discount AS discount, "
				+ "id.totalamount AS totalamount, id.gstrate AS gstrate, id.gstid AS gstid, "
				+ "vdr.businessname AS businessname, r.roomnumber AS roomnumber, " + "r.status AS roomstatus, "
				+ "r.description AS roomdescription, b.bloid AS bloid, b.blockname AS blockname, "
				+ "b.alias AS blockalias, f.floid AS floid, f.floorname AS floorname, "
				+ "f.alias AS flooralias, rp.rpid AS rpid, rp.roompurpose AS roompurpose,vidt.invdate as vendorinvoicedate, "
				+ "vidt.invno as vendorinvoicenumber,ifa.invoiceno as instinvno,"
				+ "vidt.invdate as vendorinvoicedate FROM itemroomallocation AS ira "
				+ "LEFT JOIN academicyear AS ay ON ay.acadid = ira.acadid "
				+ "LEFT JOIN departmenttype AS dt ON dt.depid = ira.depid "
				+ "LEFT JOIN quotationregister AS qr ON qr.qureid = ira.qureid "
				+ "LEFT JOIN genericitem AS gi ON gi.genitemid = ira.genitemid LEFT JOIN invoicedetails AS id "
				+ "ON id.invid = ira.invid AND id.qureid = ira.qureid AND id.genitemid = ira.genitemid "
				+ "LEFT JOIN (SELECT acadid, depid, qureid, genitemid, invid, "
				+ "           GROUP_CONCAT(DISTINCT itemcode ORDER BY itmmdlimgid "
				+ "               SEPARATOR ', ') AS itemcodes, "
				+ "           GROUP_CONCAT(filename ORDER BY itmmdlimgid "
				+ "               SEPARATOR ', ') AS filenames "
				+ "    FROM genitemmodelimages "
				+ "    GROUP BY acadid, depid, qureid, genitemid, invid) AS img "
				+ "ON img.acadid = ira.acadid AND img.depid = ira.depid "
				+ "AND img.qureid = ira.qureid AND img.genitemid = ira.genitemid "
				+ "AND img.invid = ira.invid "
				+ "LEFT JOIN (SELECT vip.invid, vip.qureid, vip.genitemid, GROUP_CONCAT("
				+ " CONCAT(gip.propertyname, ': ', vip.propvalue) "
				+ " ORDER BY vip.gitpid SEPARATOR ', ') AS itemproperties "
				+ "    FROM vdrinvitemproperties AS vip LEFT JOIN genericitemproperties AS gip "
				+ "        ON gip.gitpid = vip.gitpid GROUP BY vip.invid, vip.qureid, vip.genitemid "
				+ ") AS ip ON ip.invid = ira.invid AND ip.qureid = ira.qureid "
				+ "AND ip.genitemid = ira.genitemid LEFT JOIN vendorprofile AS vdr ON vdr.vdrid = id.vdrid "
				+ "LEFT JOIN room AS r ON r.romid = ira.romid LEFT JOIN block AS b ON b.bloid = r.bloid "
				+ "LEFT JOIN floor AS f ON f.floid = r.floid LEFT JOIN purposeofroom AS rp ON rp.rpid = r.rpid "
				+"LEFT JOIN vdrinvinfos as vidt on vidt.invid=id.invid "
				+ "left join invfileattach as ifa on ifa.qureid=qr.qureid");
		
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
				conditions.add("ira.acadid = ?");
				parameters.add(bb.getAcadid());
			}
			if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
				conditions.add("ira.depid = ?");
				parameters.add(bb.getDepid());
			}
			if (bb.getQureid() != null && !bb.getQureid().isEmpty()){
				conditions.add("ira.qureid = ?");
				parameters.add(bb.getQureid());
			}
			if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
				conditions.add("ira.genitemid = ?");
				parameters.add(bb.getGenitemid());
			}
			if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
				conditions.add("ira.invid = ?");
				parameters.add(bb.getInvid());
			}
			if (bb.getRoomid() != null && !bb.getRoomid().isEmpty()) {
				conditions.add("ira.romid = ?");
				parameters.add(bb.getRoomid());
			}
			if (bb.getGrialid() != null && !bb.getGrialid().isEmpty()) {
				conditions.add("ira.grialid = ?");
				parameters.add(bb.getGrialid());
			}
			if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
				conditions.add("vdrid = ?");
				parameters.add(bb.getVdrid());
			}
			if (bb.getStatus()!= null && !bb.getStatus().isEmpty()) {
				conditions.add("ira.status = ?");
				parameters.add(bb.getStatus());
			}
		}
			if (!conditions.isEmpty()) {
				sql.append(" WHERE ").append(String.join(" AND ", conditions));
			}
		try {
			ps = con.prepareStatement(sql.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				RoomAllocationBean current = new RoomAllocationBean();
				current.setGrialid(rs.getString("ira_grialid"));
				current.setAcadid(rs.getString("ira_acadid"));
				current.setDepid(rs.getString("ira_depid"));
				current.setQureid(rs.getString("ira_qureid"));
				current.setGenitemid(rs.getString("ira_genitemid"));
				current.setInvid(rs.getString("ira_invid"));
				current.setRoomid(rs.getString("ira_romid"));
				current.setDepartmentname(rs.getString("dt.departmentname"));
				current.setAllotedqty(rs.getString("ira_allotedqty"));
				String allocationDate = rs.getString("ira_datevalue");
				if (allocationDate != null) {
					current.setDatevalue(DateConverter.convertDateFormat(allocationDate));
				}
				current.setDescription(rs.getString("ira_description"));
				current.setStatus(rs.getString("ira_status"));
				current.setUsername(rs.getString("ira_username"));
				current.setCreatedat(rs.getString("ira_createdat"));
				current.setAcademicyear(rs.getString("academicyear"));
				current.setDepartmentname(rs.getString("departmentname"));
				current.setQuotationno(rs.getString("quotationno"));
				current.setItemname(rs.getString("genitem"));
				current.setItemphoto(rs.getString("photo"));
				current.setVdrid(rs.getString("vdrid"));
				current.setBusinessname(rs.getString("businessname"));
				current.setInvrate(rs.getString("rate"));
				current.setIgstpercentage(rs.getString("igst"));
				current.setHsnid(rs.getString("hsnid"));
				current.setInvqty(rs.getString("quantity"));
				current.setInvunit(rs.getString("unit"));
				current.setInvdiscount(rs.getString("discount"));
				current.setTotalamount(rs.getString("totalamount"));
				current.setGstrate(rs.getString("gstrate"));
				current.setGstid(rs.getString("gstid"));
				current.setRoomnumber(rs.getString("roomnumber"));
				current.setRoomstatus(rs.getString("roomstatus"));
				current.setRoomdescription(rs.getString("roomdescription"));
				current.setBloid(rs.getString("bloid"));
				current.setBlockname(rs.getString("blockname"));
				current.setBlockalias(rs.getString("blockalias"));
				current.setFloid(rs.getString("floid"));
				current.setFloorname(rs.getString("floorname"));
				current.setFlooralias(rs.getString("flooralias"));
				current.setRpid(rs.getString("rpid"));
				current.setRoompurpose(rs.getString("roompurpose"));
				current.setItemproperties(rs.getString("itemproperties"));
				current.setGenitemmodelcode(rs.getString("itemcodes"));
				current.setFilename(rs.getString("filenames"));
				current.setVendorinvoicenumber(rs.getString("vendorinvoicenumber"));
				current.setInstituteinvoicenumber(rs.getString("instinvno"));
				current.setInvoicedate(rs.getString("vendorinvoicedate"));
				current.setGenericitemname(rs.getString("gi.genitem"));
				current.setQuantity(rs.getString("quantity"));
				current.setUnit(rs.getString("unit"));
				current.setGenitemcode(rs.getString("gi.itemcode"));
				allocations.add(current);
			}
		} catch (SQLException e) {
			log.error("Error retrieving item room allocation details: " + e.getMessage(), e);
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
		return allocations;
	}
	
	public String deleteAllottedItem(Connection con, RoomAllocationBean beanValue) {
	    if (beanValue == null
	            || beanValue.getGrialid() == null
	            || beanValue.getGrialid().trim().isEmpty()) {
	        return "INVALID_REQUEST";
	    }
	    String grialid = beanValue.getGrialid().trim();
	    boolean originalAutoCommit = true;
	    try {
	        originalAutoCommit = con.getAutoCommit();
	        con.setAutoCommit(false);
	        String selectSql =
	            "SELECT invid, qureid, genitemid, allotedqty "
	          + "FROM itemroomallocation "
	          + "WHERE grialid = ? FOR UPDATE";
	        long invid;
	        int qureid;
	        int genitemid;
	        BigDecimal allotedqty;
	        try (PreparedStatement selectPs = con.prepareStatement(selectSql)) {
	            selectPs.setString(1, grialid);
	            try (ResultSet rs = selectPs.executeQuery()) {
	                if (!rs.next()) {
	                    con.rollback();
	                    return "FAILED_TO_DELETE";
	                }
	                invid = rs.getLong("invid");
	                qureid = rs.getInt("qureid");
	                genitemid = rs.getInt("genitemid");
	                String qty = rs.getString("allotedqty");
	                if (qty == null || qty.trim().isEmpty()) {
	                    con.rollback();
	                    return "INVALID_ALLOTTED_QTY";
	                }
	                allotedqty = new java.math.BigDecimal(qty.trim());
	            }
	        }
	        String deleteSql ="DELETE FROM itemroomallocation WHERE grialid = ?";
	        try (PreparedStatement deletePs = con.prepareStatement(deleteSql)) {
	            deletePs.setString(1, grialid);
	            if (deletePs.executeUpdate() == 0) {
	                con.rollback();
	                return "FAILED_TO_DELETE";
	            }
	        }
	        String updateSql = "UPDATE invoicedetails "
	          + "SET remqty = COALESCE(remqty, quantity) + ? "
	          + "WHERE invid = ? AND qureid = ? AND genitemid = ?";
	        try (PreparedStatement updatePs = con.prepareStatement(updateSql)) {
	            updatePs.setBigDecimal(1, allotedqty);
	            updatePs.setLong(2, invid);
	            updatePs.setInt(3, qureid);
	            updatePs.setInt(4, genitemid);
	            if (updatePs.executeUpdate() == 0) {
	                con.rollback();
	                return "INVOICE_NOT_FOUND";
	            }
	        }
	        con.commit();
	        log.info("Item allocation deleted and invoice remaining quantity restored. grialid: {}", grialid);
	        return "SUCCESS";
	    } catch (NumberFormatException e) {
	        rollbackQuietly(con);
	        log.error("Invalid allotedqty for allocation grialid: {}", grialid, e);
	        return "INVALID_ALLOTTED_QTY";
	    } catch (Exception e) {
	        rollbackQuietly(con);
	        log.error("Error deleting allocation and restoring invoice quantity. grialid: {}", grialid, e);
	        return "SYSTEM_ERROR";
	    } finally {
	        try {
	            con.setAutoCommit(originalAutoCommit);
	        } catch (SQLException e) {
	            log.error("Could not restore connection auto-commit state", e);
	        }
	    }
	}
	
	public RoomAllocationBean getSerialnoDetailsAlreadyAlloted(Connection con, RoomAllocationBean bean)
			throws SQLException {
		String sql = "select arsnid from allotromsrlnos where invsnid=?";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, bean.getInvsnid());
			try (ResultSet rs = ps.executeQuery()) {
				if (!rs.next()){
					return null;
				}
				RoomAllocationBean found = new RoomAllocationBean();
				found.setArsnid(rs.getString("arsnid"));
				return found;
			}
		}
	}
	
	public RoomAllocationBean allotSerialnoDtltoRoom(Connection con, RoomAllocationBean bean)
			throws SQLException {
		String sql = "insert into allotromsrlnos(acadid,depid,qureid,genitemid,invid,invfaid,invsnid,romid,utilisedcount,"
				+ "username,description,status,createdat) values(?,?,?,?,?,?,?,?,?,?,?,?,now())";
		try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, bean.getAcadid());
			ps.setString(2, bean.getDepid());
			ps.setString(3, bean.getQureid());
			ps.setString(4, bean.getGenitemid());
			ps.setString(5, bean.getInvid());
			ps.setString(6, bean.getInvfaid());
			ps.setString(7, bean.getInvsnid());
			ps.setString(8, bean.getRoomid());
			ps.setString(9, bean.getUtilisedcount());
			ps.setString(10, bean.getUsername());
			ps.setString(11, bean.getDescription());
			ps.setString(12, bean.getStatus());
			if (ps.executeUpdate() == 0) {
				return null; }
			try (ResultSet rs = ps.getGeneratedKeys()) {
				if (rs.next()) {
					bean.setArsnid(rs.getString(1));
					}
				}
				return bean;
		} catch (SQLException e) {
			log.error("Error inserting serial number for room allottment", e);
			throw e;
		}
	}

	public List<RoomAllocationBean> getInvcGenItmSpecDtls(Connection con, RoomAllocationBean bb) {
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    List<RoomAllocationBean> baseClasses = new ArrayList<>();
	    StringBuilder sqlBuilder = new StringBuilder(
	        "SELECT q.qcspseid,q.invfaid,q.invpropsnid,q.dfctprodcnt,q.filename, "

	        // Academic year
	        + "a.academicyear AS academicYearName, "

	        // Department
	        + "d.departmentname AS departmentName, "
	        + "d.depcode AS departmentCode, "

	        // Generic item
	        + "g.genitem AS genericItemName, "
	        + "g.photo AS genericItemPhoto, "
	        + "g.itemcode AS genericItemCode, "

	        // Quotation
	        + "qr.filename AS quotationFilename, "
	        + "qr.quotationno AS quotationNumber, "
	        + "qr.datevalue AS quotationDate, "
	        + "qr.totalamount AS quotationTotalAmount, "

	        // Invoice attachment
	        + "ifa.invoiceno AS invoiceNumber, "
	        + "ifa.filename AS invoiceFilename, "
	        + "ifa.vdrid AS invoiceVendorId, "

	        // Invoice details
	        + "id.gstid, id.igst AS invoiceIgst, "
	        + "id.rate AS invoiceRate, "
	        + "id.hsnid, id.quantity AS invoiceQuantity, "
	        + "id.remqty AS invoiceRemainingQuantity, "
	        + "id.unit AS invoiceUnit, "
	        + "id.discount AS invoiceDiscount, "
	        + "id.totalamount AS invoiceTotalAmount, "
	        + "id.gstrate AS invoiceGstRate, "

	        // Specification serial number
	        + "iss.serialno AS specificationSerialNo, "
	        + "iss.gitpid AS serialPropertyId, "
	        + "iss.qupripid AS serialQuotationPropertyId, "
	        + "iss.invitpropid AS serialInvoicePropertyId, "

	        // Invoice specification details
	        + "isd.itspecinvid, "
	        + "isd.gitpid AS specGitpid, "
	        + "isd.qupripid AS specQupripid, "
	        + "isd.invitpropid AS specInvitpropid, "
	        + "isd.vdrid AS specVendorId, "
	        + "isd.igst AS specIgst, "
	        + "isd.rate AS specRate, "
	        + "isd.quantity AS specQuantity, "
	        + "isd.unit AS specUnit, "
	        + "isd.discount AS specDiscount, "
	        + "isd.totalamount AS specTotalAmount, "
	        + "isd.gstrate AS specGstRate, "
	        + "isd.username AS specUsername, "
	        + "isd.description AS specDescription, "
	        + "isd.status AS specStatus, "
	        + "isd.createdat AS specCreatedAt, "

	        // Generic item property
	        + "gp.propertyname AS propertyName, "

	        // Invoice item property values
	        + "vip.propvalue AS invoicePropertyValue, "

	        // Quotation property values
	        + "qpp.propvalue AS quotationPropertyValue "

	        + "FROM qualitycheckspecserino q "

	        + "LEFT JOIN academicyear a "
	        + "ON q.acadid = a.acadid "

	        + "LEFT JOIN departmenttype d "
	        + "ON q.depid = d.depid "

	        + "LEFT JOIN genericitem g "
	        + "ON q.genitemid = g.genitemid "

	        + "LEFT JOIN quotationregister qr "
	        + "ON q.qureid = qr.qureid "

	        + "LEFT JOIN invfileattach ifa "
	        + "ON q.invfaid = ifa.invfaid "

	        + "LEFT JOIN invoicedetails id "
	        + "ON q.invid = id.invid "

	        + "LEFT JOIN invitemspecserialnos iss "
	        + "ON q.invpropsnid = iss.invpropsnid "

	        + "LEFT JOIN itemspecinvoicedetails isd "
	        + "ON q.acadid = isd.acadid "
	        + "AND q.depid = isd.depid "
	        + "AND q.qureid = isd.qureid "
	        + "AND q.genitemid = isd.genitemid "
	        + "AND q.invid = isd.invid "
	        + "AND q.invfaid = isd.invfaid "
	        + "AND iss.invitpropid = isd.invitpropid "
	        + "LEFT JOIN genericitemproperties gp "
	        + "ON iss.gitpid = gp.gitpid "
	        + "LEFT JOIN vdrinvitemproperties vip "
	        + "ON iss.invitpropid = vip.invitpropid "
	        + "LEFT JOIN quoteprepitemprop qpp "
	        + "ON iss.qupripid = qpp.qupripid "
	    );
	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();
	    if (bb != null) {
	        if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	            conditions.add("q.acadid = ?");
	            parameters.add(bb.getAcadid());
	        }
	        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	            conditions.add("q.depid = ?");
	            parameters.add(bb.getDepid());
	        }
	        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	            conditions.add("q.qureid = ?");
	            parameters.add(bb.getQureid());
	        }
	        if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	            conditions.add("q.invid = ?");
	            parameters.add(bb.getInvid());
	        }
	        if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	            conditions.add("q.genitemid = ?");
	            parameters.add(bb.getGenitemid());
	        }
	        if (bb.getInvfaid() != null && !bb.getInvfaid().isEmpty()) {
	            conditions.add("q.invfaid = ?");
	            parameters.add(bb.getInvfaid());
	        }
	        if (bb.getInvpropsnid() != null && !bb.getInvpropsnid().isEmpty()) {
	            conditions.add("q.invpropsnid = ?");
	            parameters.add(bb.getInvpropsnid());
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
	        	RoomAllocationBean currentBb = new RoomAllocationBean();

	            // Main table: qualitycheckspecserino
	            currentBb.setQcspseid(rs.getString("qcspseid"));
	           // currentBb.setAcadid(rs.getString("acadid"));
	           //  currentBb.setDepid(rs.getString("depid"));
	          //  currentBb.setQureid(rs.getString("qureid"));
	           // currentBb.setGenitemid(rs.getString("genitemid"));
	            //currentBb.setInvid(rs.getString("invid"));
	           // currentBb.setInvfaid(rs.getString("invfaid"));
	            currentBb.setInvpropsnid(rs.getString("invpropsnid"));
	            currentBb.setDfctprodcnt(rs.getString("dfctprodcnt"));
	            currentBb.setFilename(rs.getString("filename"));
	            //currentBb.setDescription(rs.getString("description"));
	          //  currentBb.setStatus(rs.getString("status"));
	           // currentBb.setUsername(rs.getString("username"));
	          //  currentBb.setCreatedat(rs.getString("createdat"));

	            // Academic year and department
	            currentBb.setAcademicyear(rs.getString("academicYearName"));
	            currentBb.setDepartmentname(rs.getString("departmentName"));
	            currentBb.setDepcode(rs.getString("departmentCode"));

	            // Generic item
	            currentBb.setGenericitemname(rs.getString("genericItemName"));
	            currentBb.setItemphoto(rs.getString("genericItemPhoto"));
	            //currentBb.setGenericItemCode(rs.getString("genericItemCode"));

	            // Quotation
	           // currentBb.setQuotationFilename(rs.getString("quotationFilename"));
	            //currentBb.setQuotationNumber(rs.getString("quotationNumber"));
	          //  currentBb.setQuotationDate(rs.getString("quotationDate"));
	           // currentBb.setQuotationTotalAmount(rs.getString("quotationTotalAmount"));

	            // Invoice attachment
	          //  currentBb.setInvoiceNumber(rs.getString("invoiceNumber"));
	           // currentBb.setInvoiceFilename(rs.getString("invoiceFilename"));
	         //   currentBb.setInvoiceVendorId(rs.getString("invoiceVendorId"));

	            // Invoice details
	            currentBb.setGstid(rs.getString("gstid"));
	            currentBb.setIgst(rs.getString("invoiceIgst"));
	            currentBb.setRate(rs.getString("invoiceRate"));
	            currentBb.setHsnid(rs.getString("hsnid"));
	            currentBb.setInvqty(rs.getString("invoiceQuantity"));
	            currentBb.setRemqty(rs.getString("invoiceRemainingQuantity"));
	            currentBb.setInvunit(rs.getString("invoiceUnit"));
	            currentBb.setInvdiscount(rs.getString("invoiceDiscount"));
	            currentBb.setTotalamount(rs.getString("invoiceTotalAmount"));
	            currentBb.setGstrate(rs.getString("invoiceGstRate"));

	            // Specification serial number
	            currentBb.setSerialno(rs.getString("specificationSerialNo"));

	            // Invoice specification details
	            currentBb.setItspecinvid(rs.getString("itspecinvid"));
	            currentBb.setGitpid(rs.getString("specGitpid"));
	            currentBb.setQupripid(rs.getString("specQupripid"));
	            currentBb.setInvitpropid(rs.getString("specInvitpropid"));
	            currentBb.setSpecVendorId(rs.getString("specVendorId"));
	            currentBb.setSpecIgst(rs.getString("specIgst"));
	            currentBb.setSpecRate(rs.getString("specRate"));
	            currentBb.setSpecQuantity(rs.getString("specQuantity"));
	            currentBb.setSpecUnit(rs.getString("specUnit"));
	            currentBb.setSpecDiscount(rs.getString("specDiscount"));
	            currentBb.setSpecTotalAmount(rs.getString("specTotalAmount"));
	            currentBb.setSpecGstRate(rs.getString("specGstRate"));
	            currentBb.setSpecUsername(rs.getString("specUsername"));
	            currentBb.setSpecDescription(rs.getString("specDescription"));
	            currentBb.setSpecStatus(rs.getString("specStatus"));
	            currentBb.setSpecCreatedAt(rs.getString("specCreatedAt"));

	            // Property details
	            currentBb.setPropertyName(rs.getString("propertyName"));
	            currentBb.setInvoicePropertyValue(rs.getString("invoicePropertyValue"));
	            currentBb.setQuotationPropertyValue(rs.getString("quotationPropertyValue"));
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
		
	public List<RoomAllocationBean> getInvcGenItmSpecCountDtls(
	        Connection con, RoomAllocationBean bb) {
	    List<RoomAllocationBean> baseClasses = new ArrayList<>();
	    String defectCount = "0";
	    String utilisedCount = "0";
	    List<String> defectConditions = new ArrayList<>();
	    List<Object> defectParameters = new ArrayList<>();
	    List<String> allocationConditions = new ArrayList<>();
	    List<Object> allocationParameters = new ArrayList<>();
	    if (bb != null) {
	        if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	            defectConditions.add("q.acadid = ?");
	            defectParameters.add(bb.getAcadid());
	            allocationConditions.add("a.acadid = ?");
	            allocationParameters.add(bb.getAcadid());
	        }
	        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	            defectConditions.add("q.depid = ?");
	            defectParameters.add(bb.getDepid());
	            allocationConditions.add("a.depid = ?");
	            allocationParameters.add(bb.getDepid());
	        }
	        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	            defectConditions.add("q.qureid = ?");
	            defectParameters.add(bb.getQureid());
	            allocationConditions.add("a.qureid = ?");
	            allocationParameters.add(bb.getQureid());
	        }
	        if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	            defectConditions.add("q.invid = ?");
	            defectParameters.add(bb.getInvid());
	            allocationConditions.add("a.invid = ?");
	            allocationParameters.add(bb.getInvid());
	        }
	        if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	            defectConditions.add("q.genitemid = ?");
	            defectParameters.add(bb.getGenitemid());
	            allocationConditions.add("a.genitemid = ?");
	            allocationParameters.add(bb.getGenitemid());
	        }
	        if (bb.getInvfaid() != null && !bb.getInvfaid().isEmpty()) {
	            defectConditions.add("q.invfaid = ?");
	            defectParameters.add(bb.getInvfaid());
	            allocationConditions.add("a.invfaid = ?");
	            allocationParameters.add(bb.getInvfaid());
	        }
	        if (bb.getInvitpropid() != null && !bb.getInvitpropid().isEmpty()) {
	            defectConditions.add("iss.invitpropid = ?");
	            defectParameters.add(bb.getInvitpropid());
	        }
	    }
	    String defectSql =
	            "SELECT COALESCE(COUNT(DISTINCT q.qcspseid), 0) AS dfctprodcnt " +
	            "FROM qualitycheckspecserino q " +
	            "INNER JOIN invitemspecserialnos iss " +
	            "ON iss.invpropsnid = q.invpropsnid " +
	            (defectConditions.isEmpty()
	                    ? ""
	                    : "WHERE " + String.join(" AND ", defectConditions));
	    List<String> utilisedConditions = new ArrayList<>(allocationConditions);
	    utilisedConditions.add("a.allotedqty IS NOT NULL");
	    utilisedConditions.add("a.allotedqty <> ''");
	    boolean filterByInvitpropid =
	            bb != null
	            && bb.getInvitpropid() != null
	            && !bb.getInvitpropid().isEmpty();
	    String utilisedSql =
	            "SELECT COALESCE(SUM(a.allotedqty), 0) AS utilisedcount " +
	            "FROM allotspecromsrlnos a " +
	            "JOIN itemspecinvoicedetails d " +
	            "  ON d.itspecinvid = a.itspecinvid " +
	            "WHERE " + String.join(" AND ", utilisedConditions) +
	            " AND EXISTS (SELECT 1 " +
	            "  FROM invitemspecserialnos iss " +
	            "  WHERE iss.invid = d.invid " +
	            "    AND iss.qureid = d.qureid " +
	            "    AND iss.gitpid = d.gitpid " +
	            "    AND iss.qupripid = d.qupripid " +
	            "    AND iss.invitpropid = d.invitpropid " +
	            (filterByInvitpropid ? " AND iss.invitpropid = ? " : "") +
	            ")";
	    try {
	        try (PreparedStatement defectPs = con.prepareStatement(defectSql)) {
	            for (int i = 0; i < defectParameters.size(); i++) {
	                defectPs.setObject(i + 1, defectParameters.get(i));
	            }
	            try (ResultSet rs = defectPs.executeQuery()) {
	                if (rs.next()) {
	                    defectCount = rs.getString("dfctprodcnt");
	                }
	            }
	        }
	        try (PreparedStatement utilisedPs = con.prepareStatement(utilisedSql)) {
	            int parameterIndex = 1;
	            for (Object parameter : allocationParameters) {
	                utilisedPs.setObject(parameterIndex++, parameter);
	            }
	            if (filterByInvitpropid) {
	                utilisedPs.setObject(parameterIndex, bb.getInvitpropid());
	            }
	            try (ResultSet rs = utilisedPs.executeQuery()) {
	                if (rs.next()) {
	                    utilisedCount = Long.toString(rs.getLong("utilisedcount"));
	                    }
	            }
	        }
	        RoomAllocationBean result = new RoomAllocationBean();
	        result.setDefprodcount(defectCount);
	        result.setUtilisedcount(utilisedCount);
	        baseClasses.add(result);
	    } catch (SQLException e) {
	        log.error("Error retrieving inventory specification counts", e);
	    }
	    return baseClasses;
	}

	public RoomAllocationBean addSpecificationRoomAllocationDetails(Connection con, RoomAllocationBean bean) throws SQLException {
		String updateSql = "UPDATE itemspecinvoicedetails SET remqty = COALESCE(remqty, quantity) - ? "
				+ "WHERE itspecinvid = ? AND COALESCE(remqty, quantity) >= ?";
		String insertSql = "INSERT INTO allotspecromsrlnos (acadid, depid, qureid, genitemid, invid, invfaid, "
				+ "romid, itspecinvid, allotedqty, datevalue, description, status, username, createdat) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";
		try {
			BigDecimal qty = new BigDecimal(bean.getAllotedqty());
			if (qty.signum() <= 0) {
				throw new SQLException("Allocated quantity must be greater than zero");
			}
			try (PreparedStatement updatePs = con.prepareStatement(updateSql)) {
				updatePs.setBigDecimal(1, qty);
				updatePs.setString(2, bean.getItspecinvid());
				updatePs.setBigDecimal(3, qty);
				if (updatePs.executeUpdate() != 1) {
					throw new SQLException(
							"Invoice detail not found or remaining quantity is insufficient. invid=" + bean.getItspecinvid());
				}
			}
			try (PreparedStatement insertPs = con.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
				insertPs.setString(1, bean.getAcadid());
				insertPs.setString(2, bean.getDepid());
				insertPs.setString(3, bean.getQureid());
				insertPs.setString(4, bean.getGenitemid());
				insertPs.setString(5, bean.getInvid());
				insertPs.setString(6, bean.getInvfaid());
				insertPs.setString(7, bean.getRoomid());
				insertPs.setString(8, bean.getItspecinvid());
				insertPs.setBigDecimal(9, qty);
				insertPs.setString(10, bean.getDatevalue());
				insertPs.setString(11, bean.getDescription());
				insertPs.setString(12, bean.getStatus());
				insertPs.setString(13, bean.getUsername());
				if (insertPs.executeUpdate() != 1) {
					throw new SQLException("Room allocation insert failed");
				}
				try (ResultSet rs = insertPs.getGeneratedKeys()) {
					if (rs.next()) {
						bean.setGrialid(rs.getString(1));
					}
				}
			}
			return bean;
		} catch (SQLException e) {
			log.error("Error inserting room allocation or updating invoice details remqty", e);
			throw e;
		} catch (NumberFormatException e) {
			throw new SQLException("Invalid allocated quantity: " + bean.getAllotedqty(), e);
		}
	}
	
	public List<RoomAllocationBean> getItemSpecInvoiceIdDetails(Connection con, RoomAllocationBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<RoomAllocationBean> baseClasses = new ArrayList<>();
		StringBuilder sqlBuilder = new StringBuilder("select itspecinvid from itemspecinvoicedetails");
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
			if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
				conditions.add("genitemid = ?");
				parameters.add(bb.getGenitemid());
			}
			if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
				conditions.add("invid = ?");
				parameters.add(bb.getInvid());
			}
			if (bb.getInvpropid() != null && !bb.getInvpropid().isEmpty()) {
				conditions.add("invitpropid= ?");
				parameters.add(bb.getInvpropid());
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
				RoomAllocationBean currentBb = new RoomAllocationBean();
				currentBb.setItspecinvid(rs.getString("itspecinvid"));
				System.out.println("The selected itspecinvid is: "+currentBb.getItspecinvid());
				baseClasses.add(currentBb);
			}
		} catch (SQLException e) {
			log.error("Error retrieving Generic Item Specification Room Allocation details: " + e.getMessage());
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
		
	public int getSpecSerialAllocationLimit(Connection con, RoomAllocationBean bean)
	        throws SQLException {
	    String sql = "SELECT allotedqty FROM allotspecromsrlnos "+
	        "WHERE acadid = ? AND depid = ? AND qureid = ? AND genitemid = ? " +
	          " AND invid = ? AND romid = ? AND itspecinvid = ? FOR UPDATE";
	    int limit = 0;
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, bean.getAcadid());
	        ps.setString(2, bean.getDepid());
	        ps.setString(3, bean.getQureid());
	        ps.setString(4, bean.getGenitemid());
	        ps.setString(5, bean.getInvid());
	        ps.setString(6, bean.getRoomid());
	        ps.setString(7, bean.getItspecinvid());
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                String quantity = rs.getString("allotedqty");
	                if (quantity != null && !quantity.isBlank()) {
	                    limit += Integer.parseInt(quantity.trim());
	                }
	            }
	        }
	    }
	    return limit;
	}

	public int countSpecSerialsAllotted(Connection con, RoomAllocationBean bean)
	       throws SQLException {
	    String sql = "SELECT COUNT(*) FROM allotgenitemspecromsrlnos" +
	        " WHERE acadid = ? AND depid = ? AND qureid = ? AND genitemid = ? "+
	          " AND invid = ? AND romid = ? AND itspecinvid = ?";
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, bean.getAcadid());
	        ps.setString(2, bean.getDepid());
	        ps.setString(3, bean.getQureid());
	        ps.setString(4, bean.getGenitemid());
	        ps.setString(5, bean.getInvid());
	        ps.setString(6, bean.getRoomid());
	        ps.setString(7, bean.getItspecinvid());
	        try (ResultSet rs = ps.executeQuery()) {
	            return rs.next() ? rs.getInt(1) : 0;
	        }
	    }
	}
	
	public RoomAllocationBean getSpecSerialnoDetailsAlreadyAlloted(Connection con, RoomAllocationBean bean)
			throws SQLException {
		String sql = "select agenitmspsrlid from allotgenitemspecromsrlnos where invpropsnid=?";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, bean.getInvpropsnid());
			try (ResultSet rs = ps.executeQuery()) {
				if (!rs.next()){
					return null;
				}
				RoomAllocationBean found = new RoomAllocationBean();
				found.setAgenitmspsrlid(rs.getString("agenitmspsrlid"));
				return found;
			}
		}
	}
	
	public RoomAllocationBean allotSpecSerialnoDtltoRoom(Connection con, RoomAllocationBean bean)
			throws SQLException {
		String sql = "insert into allotgenitemspecromsrlnos(acadid,depid,qureid,genitemid,invid,invfaid,"
				+ "romid,itspecinvid,invpropsnid,utilisedcount,"
				+ "username,description,status,createdat) values(?,?,?,?,?,?,?,?,?,?,?,?,?,now())";
		try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, bean.getAcadid());
			ps.setString(2, bean.getDepid());
			ps.setString(3, bean.getQureid());
			ps.setString(4, bean.getGenitemid());
			ps.setString(5, bean.getInvid());
			ps.setString(6, bean.getInvfaid());
			ps.setString(7, bean.getRoomid());
			ps.setString(8, bean.getItspecinvid());
			ps.setString(9, bean.getInvpropsnid());
			ps.setString(10, bean.getUtilisedcount());
			ps.setString(11, bean.getUsername());
			ps.setString(12, bean.getDescription());
			ps.setString(13, bean.getStatus());
			if (ps.executeUpdate() == 0) {
				return null; }
			try (ResultSet rs = ps.getGeneratedKeys()) {
				if (rs.next()) {
					bean.setAgenitmspsrlid(rs.getString(1));
					}
				}
				return bean;
			} catch (SQLException e) {
			log.error("Error inserting serial number for room allottment", e);
			throw e;
		}
	}
	
	public int getSerialAllocationLimit(Connection con, RoomAllocationBean bean)
	        throws SQLException {
	    String sql = "SELECT allotedqty FROM itemroomallocation "+
	        "where acadid = ? AND depid = ? AND qureid = ? "+
	          " AND genitemid = ? AND invid = ? AND romid = ? FOR UPDATE";
	    int limit = 0;
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, bean.getAcadid());
	        ps.setString(2, bean.getDepid());
	        ps.setString(3, bean.getQureid());
	        ps.setString(4, bean.getGenitemid());
	        ps.setString(5, bean.getInvid());
	        ps.setString(6, bean.getRoomid());
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                String qty = rs.getString("allotedqty");
	                if (qty != null && !qty.isBlank()) {
	                    limit += Integer.parseInt(qty.trim());
	                }
	            }
	        }
	    }
	    return limit;
	}
	
	public List<RoomAllocationBean> getSpecItmImgdCodeDtls(Connection con,RoomAllocationBean bb) {
	    List<RoomAllocationBean> items = new ArrayList<>();
	    StringBuilder sql = new StringBuilder("SELECT gi.genitemid AS genitemid, gi.genitem AS genitem, " +
	        "gi.photo AS photo, gi.itemcode AS genericitemcode, " +
	        "gi.description AS genericdescription, gi.status AS genericstatus, " +
	        "gi.username AS genericusername, gi.createdat AS genericcreatedat, " +
	        "img.itmpropmdlimgid AS itmpropmdlimgid, img.genitemid AS imagegenitemid, " +
	        "img.filename AS filename, img.itemcode AS imageitemcode, " +
	        "img.description AS imagedescription, img.status AS imagestatus, " +
	        "img.username AS imageusername, img.createdat AS imagecreatedat " +
	        "FROM genitemspecmodelimages img " +
	        "LEFT JOIN genericitem gi ON img.genitemid = gi.genitemid");
	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();
	    if (bb != null) {
	         if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
		        conditions.add("img.acadid = ?");
		        parameters.add(bb.getAcadid());
		        }
	    	 if (bb.getDepid()!= null && !bb.getDepid().isEmpty()) {
		        conditions.add("img.depid = ?");
		        parameters.add(bb.getDepid());
		        }
	    	 if (bb.getQureid()!= null && !bb.getQureid().isEmpty()) {
		        conditions.add("img.qureid = ?");
		        parameters.add(bb.getQureid());
		        }
	    	 if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	            conditions.add("gi.genitemid = ?");
	            parameters.add(bb.getGenitemid());
	    	 	}
	    	 if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
		        conditions.add("img.invid= ?");
		        parameters.add(bb.getInvid());
		    	}
	    	 if (bb.getItspecinvid() != null && !bb.getItspecinvid().isEmpty()) {
		        conditions.add("img.itspecinvid= ?");
		        parameters.add(bb.getItspecinvid());
		    	}
	    	}
	    if (!conditions.isEmpty()) {
	        sql.append(" WHERE ").append(String.join(" AND ", conditions));
	    }
	    try (
	         PreparedStatement ps = con.prepareStatement(sql.toString())) {
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                RoomAllocationBean item = new RoomAllocationBean();
	                item.setItemphoto(rs.getString("photo"));
	                item.setItmmodelphoto(rs.getString("filename"));
	                item.setItemcode(rs.getString("genericitemcode"));
	                items.add(item);
	            }
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving assembled item (specification) generic item and image details: " + e.getMessage(), e);
	    }
	    return items;
	}

	public List<RoomAllocationBean> getSpecItemRoomAllocationDetails(
	        Connection con, RoomAllocationBean bb) {
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    List<RoomAllocationBean> allocations = new ArrayList<>();
	    StringBuilder sql = new StringBuilder(
	            "SELECT ira.aspsrlid AS aspsrlid, "
	            + "qr.filename AS quotationfilename, "
	            + "qr.datevalue AS quotationdate, "
	            + "qr.totalamount AS quotationtotalamount, "
	            + "ifa.invoiceno AS mkjcinvoicenumber, "
	            + "vidt.invdate AS vendorinvoicedate, "
	            + "vidt.invno AS vendorinvoiceno, "
	            + "ifa.filename AS invoiceattachmentfilename, "
	            + "ira.acadid AS ira_acadid, "
	            + "ira.depid AS ira_depid, "
	            + "ira.qureid AS ira_qureid, "
	            + "ira.genitemid AS ira_genitemid, "
	            + "ira.invid AS ira_invid, "
	            + "ira.romid AS ira_romid, "
	            + "ira.itspecinvid AS ira_itspecinvid, "
	            + "ira.invfaid AS ira_invfaid, "
	            + "ira.allotedqty AS ira_allotedqty, "
	            + "ira.datevalue AS ira_datevalue, "
	            + "ira.description AS ira_description, "
	            + "ira.status AS ira_status, "
	            + "ira.username AS ira_username, "
	            + "ira.createdat AS ira_createdat, "
	            + "CONCAT(gip.propertyname, ': ', vip.propvalue) AS itemproperties, "
	            + "img.itemcodes AS itemcodes, "
	            + "img.filenames AS filenames, "
	            + "ay.academicyear AS academicyear, "
	            + "dt.departmentname AS departmentname, "
	            + "qr.quotationno AS quotationno, "
	            + "gi.genitem AS genitem,"
	            + "gi.photo AS photo,gi.itemcode as genitemcode, "
	            + "isi.vdrid AS vdrid, "
	            + "isi.rate AS rate, "
	            + "isi.igst AS igst, "
	            + "id.hsnid AS hsnid, "
	            + "isi.quantity AS quantity, "
	            + "isi.unit AS unit, "
	            + "isi.discount AS discount, "
	            + "isi.totalamount AS totalamount, "
	            + "isi.gstrate AS gstrate, "
	            + "id.gstid AS gstid, "
	            + "vdr.businessname AS businessname, "
	            + "r.roomnumber AS roomnumber, "
	            + "r.status AS roomstatus, "
	            + "r.description AS roomdescription, "
	            + "b.bloid AS bloid, "
	            + "b.blockname AS blockname, "
	            + "b.alias AS blockalias, "
	            + "f.floid AS floid, "
	            + "f.floorname AS floorname, "
	            + "f.alias AS flooralias, "
	            + "rp.rpid AS rpid, "
	            + "rp.roompurpose AS roompurpose "
	            + "FROM allotspecromsrlnos AS ira "
	            + "LEFT JOIN academicyear AS ay "
	            + "ON ay.acadid = ira.acadid "
	            + "LEFT JOIN departmenttype AS dt "
	            + "ON dt.depid = ira.depid "
	            + "LEFT JOIN quotationregister AS qr "
	            + "ON qr.qureid = ira.qureid "
	            + "LEFT JOIN invfileattach AS ifa "
	            + "ON ifa.invfaid = ira.invfaid "
	            + "LEFT JOIN genericitem AS gi "
	            + "ON gi.genitemid = ira.genitemid "
	            + "LEFT JOIN invoicedetails AS id "
	            + "ON id.invid = ira.invid "
	            + "AND id.qureid = ira.qureid "
	            + "AND id.genitemid = ira.genitemid "
	            + "LEFT JOIN vdrinvinfos AS vidt "
	            + "ON vidt.invid = ira.invid "
	            + "LEFT JOIN itemspecinvoicedetails AS isi "
	            + "ON isi.itspecinvid = ira.itspecinvid "
	            + "LEFT JOIN vdrinvitemproperties AS vip "
	            + "ON vip.invitpropid = isi.invitpropid "
	            + "LEFT JOIN genericitemproperties AS gip "
	            + "ON gip.gitpid = isi.gitpid "
	            + "LEFT JOIN ("
	            + "    SELECT itspecinvid, "
	            + "           GROUP_CONCAT(DISTINCT itemcode "
	            + "               ORDER BY itmpropmdlimgid SEPARATOR ', ') AS itemcodes, "
	            + "           GROUP_CONCAT(filename "
	            + "               ORDER BY itmpropmdlimgid SEPARATOR ', ') AS filenames "
	            + "    FROM genitemspecmodelimages "
	            + "    GROUP BY itspecinvid"
	            + ") AS img "
	            + "ON img.itspecinvid = ira.itspecinvid "
	            + "LEFT JOIN vendorprofile AS vdr "
	            + "ON vdr.vdrid = isi.vdrid "
	            + "LEFT JOIN room AS r "
	            + "ON r.romid = ira.romid "
	            + "LEFT JOIN block AS b "
	            + "ON b.bloid = r.bloid "
	            + "LEFT JOIN floor AS f "
	            + "ON f.floid = r.floid "
	            + "LEFT JOIN purposeofroom AS rp "
	            + "ON rp.rpid = r.rpid "
	    );
	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();
	    if (bb != null) {
	        if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	            conditions.add("ira.acadid = ?");
	            parameters.add(bb.getAcadid());
	        }
	        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	            conditions.add("ira.depid = ?");
	            parameters.add(bb.getDepid());
	        }
	        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	            conditions.add("ira.qureid = ?");
	            parameters.add(bb.getQureid());
	        }
	        if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	            conditions.add("ira.genitemid = ?");
	            parameters.add(bb.getGenitemid());
	        }
	        if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	            conditions.add("ira.invid = ?");
	            parameters.add(bb.getInvid());
	        }
	        if (bb.getRoomid() != null && !bb.getRoomid().isEmpty()) {
	            conditions.add("ira.romid = ?");
	            parameters.add(bb.getRoomid());
	        }
	        // The existing bean property grialid is used for the table's aspsrlid.
	        if (bb.getGrialid() != null && !bb.getGrialid().isEmpty()) {
	            conditions.add("ira.aspsrlid = ?");
	            parameters.add(bb.getGrialid());
	        }
	    }
	    if (!conditions.isEmpty()) {
	        sql.append(" WHERE ").append(String.join(" AND ", conditions));
	    }
	    try {
	        ps = con.prepareStatement(sql.toString());
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        rs = ps.executeQuery();
	        while (rs.next()) {
	            RoomAllocationBean current = new RoomAllocationBean();
	            // Maps allotspecromsrlnos.aspsrlid to the existing bean property grialid.
	            current.setAspsrlid(rs.getString("aspsrlid"));
	            current.setAcadid(rs.getString("ira_acadid"));
	            current.setDepid(rs.getString("ira_depid"));
	            current.setQureid(rs.getString("ira_qureid"));
	            current.setGenitemid(rs.getString("ira_genitemid"));
	            current.setGenericitemname(rs.getString("genitem"));
	            current.setGenitemcode(rs.getString("genitemcode"));
	            current.setInvid(rs.getString("ira_invid"));
	            current.setRoomid(rs.getString("ira_romid"));
	            current.setAllotedqty(rs.getString("ira_allotedqty"));
	            current.setQuotationfilename(rs.getString("quotationfilename"));
	            current.setQuotationdate(rs.getString("quotationdate"));
	            //current.setQuotationtotalamount(rs.getString("quotationtotalamount"));
	            current.setInstituteinvoicenumber(rs.getString("mkjcinvoicenumber"));
	            //current.setInvoiceattachmentfilename(rs.getString("invoiceattachmentfilename"));
	            current.setInvoicedate(rs.getString("vendorinvoicedate"));
	            current.setVendorinvoicenumber(rs.getString("vendorinvoiceno"));
	            String allocationDate = rs.getString("ira_datevalue");
	            if (allocationDate != null) {
	                current.setDatevalue(DateConverter.convertDateFormat(allocationDate));
	            }
	            current.setDescription(rs.getString("ira_description"));
	            current.setStatus(rs.getString("ira_status"));
	            current.setUsername(rs.getString("ira_username"));
	            current.setCreatedat(rs.getString("ira_createdat"));
	            current.setAcademicyear(rs.getString("academicyear"));
	            current.setDepartmentname(rs.getString("departmentname"));
	            current.setQuotationno(rs.getString("quotationno"));
	            current.setItemname(rs.getString("genitem"));
	            current.setItemphoto(rs.getString("photo"));
	            current.setVdrid(rs.getString("vdrid"));
	            current.setBusinessname(rs.getString("businessname"));
	            current.setInvrate(rs.getString("rate"));
	            current.setIgstpercentage(rs.getString("igst"));
	            current.setHsnid(rs.getString("hsnid"));
	            current.setInvqty(rs.getString("quantity"));
	            current.setInvunit(rs.getString("unit"));
	            current.setInvdiscount(rs.getString("discount"));
	            current.setTotalamount(rs.getString("totalamount"));
	            current.setGstrate(rs.getString("gstrate"));
	            current.setGstid(rs.getString("gstid"));
	            current.setRoomnumber(rs.getString("roomnumber"));
	            current.setRoomstatus(rs.getString("roomstatus"));
	            current.setRoomdescription(rs.getString("roomdescription"));
	            current.setBloid(rs.getString("bloid"));
	            current.setBlockname(rs.getString("blockname"));
	            current.setBlockalias(rs.getString("blockalias"));
	            current.setFloid(rs.getString("floid"));
	            current.setFloorname(rs.getString("floorname"));
	            current.setQuantity(rs.getString("quantity"));
	            current.setUnit(rs.getString("unit"));
	            current.setFlooralias(rs.getString("flooralias"));
	            current.setRpid(rs.getString("rpid"));
	            current.setRoompurpose(rs.getString("roompurpose"));
	            current.setItemproperties(rs.getString("itemproperties"));
	            current.setItemcode(rs.getString("itemcodes"));
	            current.setGenitemmodelcode(rs.getString("itemcodes"));
	            current.setSpecfilename(rs.getString("filenames"));
	            allocations.add(current);
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving spec item room allocation details: "+ e.getMessage(),e);
	    } finally {
	        if (rs != null) {
	            try {
	                rs.close();
	            } catch (SQLException ignored1) {
	            	log.info("ignored error 1"+ignored1);
	            }
	        }
	        if (ps != null) {
	            try {
	                ps.close();
	            } catch (SQLException ignored2) {
	            	log.info("ignored error 2"+ignored2);
	            }
	        }
	    }
	    return allocations;
	}
	
	public int countSerialsAllottedToRoom(Connection con, RoomAllocationBean bean)
	        throws SQLException {
	    String sql = "SELECT count(*) from allotromsrlnos where acadid = ? and depid = ? and qureid = ? "+
	          " and genitemid = ? and invid = ? and romid = ?";
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, bean.getAcadid());
	        ps.setString(2, bean.getDepid());
	        ps.setString(3, bean.getQureid());
	        ps.setString(4, bean.getGenitemid());
	        ps.setString(5, bean.getInvid());
	        ps.setString(6, bean.getRoomid());
	        try (ResultSet rs = ps.executeQuery()) {
	            return rs.next() ? rs.getInt(1) : 0;
	        	}
	    	}
		}
	
	public String deleteSpecAllottedItem(Connection con, RoomAllocationBean beanValue) {
	    if (beanValue == null
	            || beanValue.getAspsrlid() == null
	            || beanValue.getAspsrlid().trim().isEmpty()) {
	        return "INVALID_REQUEST";
	    }
	    String aspsrlid = beanValue.getAspsrlid().trim();
	    boolean originalAutoCommit = true;
	    try {
	        originalAutoCommit = con.getAutoCommit();
	        con.setAutoCommit(false);
	        String selectSql =
	            "SELECT invid, qureid, genitemid,itspecinvid, allotedqty "
	          + "FROM allotspecromsrlnos "
	          + "WHERE aspsrlid = ? FOR UPDATE";
	        int qureid;
	        int genitemid;
	        String itspecinvid;
	        BigDecimal allotedqty;
	        try (PreparedStatement selectPs = con.prepareStatement(selectSql)) {
	            selectPs.setString(1, aspsrlid);
	            try (ResultSet rs = selectPs.executeQuery()) {
	                if (!rs.next()) {
	                    con.rollback();
	                    return "FAILED_TO_DELETE";
	                }
	               // invid = rs.getLong("invid");
	                qureid = rs.getInt("qureid");
	                genitemid = rs.getInt("genitemid");
	                itspecinvid=rs.getString("itspecinvid");
	                String qty = rs.getString("allotedqty");
	                if (qty == null || qty.trim().isEmpty()) {
	                    con.rollback();
	                    return "INVALID_ALLOTTED_QTY";
	                }
	                allotedqty = new BigDecimal(qty.trim());
	            }
	        }
	        String deleteSql ="DELETE FROM allotspecromsrlnos WHERE aspsrlid = ?";
	        try (PreparedStatement deletePs = con.prepareStatement(deleteSql)) {
	            deletePs.setString(1, aspsrlid);
	            if (deletePs.executeUpdate() == 0) {
	                con.rollback();
	                return "FAILED_TO_DELETE";
	            }
	        }
	        String updateSql = "UPDATE itemspecinvoicedetails "
	          + "SET remqty = COALESCE(remqty, quantity) + ? "
	          + "WHERE itspecinvid = ? AND qureid = ? AND genitemid = ?";
	        try (PreparedStatement updatePs = con.prepareStatement(updateSql)) {
	            updatePs.setBigDecimal(1, allotedqty);
	            updatePs.setString(2, itspecinvid);
	            updatePs.setInt(3, qureid);
	            updatePs.setInt(4, genitemid);
	            if (updatePs.executeUpdate() == 0) {
	                con.rollback();
	                return "INVOICE_NOT_FOUND";
	            }
	        }
	        con.commit();
	        log.info("Item allocation (Custom Build Generic Item) deleted and invoice remaining "
	        		+ "quantity restored. aspsrlid: {}", aspsrlid);
	        return "SUCCESS";
	    } catch (NumberFormatException e) {
	        rollbackQuietly(con);
	        log.error("Invalid allotedqty for allocation aspsrlid: {}", aspsrlid, e);
	        return "INVALID_ALLOTTED_QTY";
	    } catch (Exception e) {
	        rollbackQuietly(con);
	        log.error("Error deleting allocation (Custom Build Generic Item) and restoring "
	        		+ "invoice quantity. aspsrlid: {}", aspsrlid, e);
	        return "SYSTEM_ERROR";
	    } finally {
	        try {
	            con.setAutoCommit(originalAutoCommit);
	        } catch (SQLException e) {
	            log.error("Could not restore connection auto-commit state", e);
	        }
	    }
	}
	
	public List<RoomAllocationBean> getRoomAllocationwithSerialNoDetails(Connection con, RoomAllocationBean bb) {
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    List<RoomAllocationBean> allocations = new ArrayList<>();
	    StringBuilder sql = new StringBuilder(
	    	    "SELECT ars.arsnid AS arsnid, " +
	    	    "vdr.businessname AS vendorname, " +
	    	    "vidt.invdate AS vendorinvoicedate, " +
	    	    "vidt.invno AS vendorinvoiceno, " +
	    	    "ifa.invoiceno AS mkjcinvoicenumber, "+
	    	    "gi.genitem AS genericitemname, gi.itemcode AS genitemcode, " +
	    	    "ip.itemproperties AS itemproperties, img.itemcodes AS modelitemcodes, " +
	    	    "img.filenames AS modelitemfilenames, "+
	    	    "ars.acadid AS ira_acadid, ars.depid AS ira_depid, " +
	    	    "ars.qureid AS ira_qureid, ars.genitemid AS ira_genitemid, " +
	    	    "ars.invid AS ira_invid, ars.romid AS ira_romid, " +
	    	    "ars.utilisedcount AS utilisedcount, " +
	    	    "isn.invsnid AS invsnid, isn.serialno AS serialno, " +
	    	    "isn.username AS serial_username, isn.description AS serial_description, " +
	    	    "isn.status AS serial_status, isn.createdat AS serial_createdat, " +
	    	    "ay.academicyear AS academicyear, dt.departmentname AS departmentname, " +
	    	    "qr.quotationno AS quotationno, gi.genitem AS genitem, gi.photo AS photo, " +
	    	    "id.vdrid AS vdrid, id.rate AS rate, id.quantity AS quantity, id.unit AS unit, " +
	    	    "r.roomnumber AS roomnumber, r.status AS roomstatus, " +
	    	    "r.description AS roomdescription, b.bloid AS bloid, b.blockname AS blockname, " +
	    	    "b.alias AS blockalias, f.floid AS floid, f.floorname AS floorname, " +
	    	    "f.alias AS flooralias, rp.rpid AS rpid, rp.roompurpose AS roompurpose " +
	    	    "FROM allotromsrlnos AS ars " +
	    	    "LEFT JOIN invoicedetails AS id ON id.invid = ars.invid " +
	    	    "AND id.qureid = ars.qureid AND id.genitemid = ars.genitemid " +
	    	    "LEFT JOIN vendorprofile AS vdr ON vdr.vdrid = id.vdrid " +
	    	    "LEFT JOIN vdrinvinfos AS vidt ON vidt.invid = ars.invid " +
	    	    "LEFT JOIN invfileattach AS ifa ON ifa.invfaid = ars.invfaid " +
	    	    "LEFT JOIN (" +
	    	    "    SELECT acadid, depid, qureid, genitemid, invid, " +
	    	    "           GROUP_CONCAT(DISTINCT itemcode ORDER BY itmmdlimgid SEPARATOR ', ') AS itemcodes, " +
	    	    "           GROUP_CONCAT(filename ORDER BY itmmdlimgid SEPARATOR ', ') AS filenames " +
	    	    "    FROM genitemmodelimages " +
	    	    "    GROUP BY acadid, depid, qureid, genitemid, invid" +
	    	    ") AS img ON img.acadid = ars.acadid AND img.depid = ars.depid " +
	    	    "AND img.qureid = ars.qureid AND img.genitemid = ars.genitemid " +
	    	    "AND img.invid = ars.invid " +
	    	    "LEFT JOIN (" +
	    	    "    SELECT vip.invid, vip.qureid, vip.genitemid, " +
	    	    "           GROUP_CONCAT(CONCAT(gip.propertyname, ': ', vip.propvalue) " +
	    	    "           ORDER BY vip.gitpid SEPARATOR ', ') AS itemproperties " +
	    	    "    FROM vdrinvitemproperties AS vip " +
	    	    "    LEFT JOIN genericitemproperties AS gip ON gip.gitpid = vip.gitpid " +
	    	    "    GROUP BY vip.invid, vip.qureid, vip.genitemid" +
	    	    ") AS ip ON ip.invid = ars.invid AND ip.qureid = ars.qureid " +
	    	    "AND ip.genitemid = ars.genitemid "+
	    	    "LEFT JOIN invitemserialnos AS isn ON isn.invsnid = ars.invsnid " +
	    	    "LEFT JOIN academicyear AS ay ON ay.acadid = ars.acadid " +
	    	    "LEFT JOIN departmenttype AS dt ON dt.depid = ars.depid " +
	    	    "LEFT JOIN quotationregister AS qr ON qr.qureid = ars.qureid " +
	    	    "LEFT JOIN genericitem AS gi ON gi.genitemid = ars.genitemid " +
	    	    //"LEFT JOIN invoicedetails AS id ON id.invid = ars.invid " +
	    	    //"AND id.qureid = ars.qureid AND id.genitemid = ars.genitemid " +
	    	    "LEFT JOIN room AS r ON r.romid = ars.romid " +
	    	    "LEFT JOIN block AS b ON b.bloid = r.bloid " +
	    	    "LEFT JOIN floor AS f ON f.floid = r.floid " +
	    	    "LEFT JOIN purposeofroom AS rp ON rp.rpid = r.rpid "
	    	);

	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();

	    if (bb != null) {
	        if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	            conditions.add("ars.acadid = ?");
	            parameters.add(bb.getAcadid());
	        }
	        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	            conditions.add("ars.depid = ?");
	            parameters.add(bb.getDepid());
	        }
	        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	            conditions.add("ars.qureid = ?");
	            parameters.add(bb.getQureid());
	        }
	        if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	            conditions.add("ars.genitemid = ?");
	            parameters.add(bb.getGenitemid());
	        }
	        if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	            conditions.add("ars.invid = ?");
	            parameters.add(bb.getInvid());
	        }
	        if (bb.getRoomid() != null && !bb.getRoomid().isEmpty()) {
	            conditions.add("ars.romid = ?");
	            parameters.add(bb.getRoomid());
	        }
	        if (bb.getArsnid() != null && !bb.getArsnid().isEmpty()) {
	            conditions.add("ars.arsnid = ?");
	            parameters.add(bb.getArsnid());
	        }
	        if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
	        	conditions.add("vdr.vdrid = ?");
	            parameters.add(bb.getVdrid());
	        }
	    }
	    if (!conditions.isEmpty()) {
	        sql.append(" WHERE ").append(String.join(" AND ", conditions));
	    }

	    try {
	        ps = con.prepareStatement(sql.toString());
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        rs = ps.executeQuery();
	        while (rs.next()) {
	        	RoomAllocationBean current = new RoomAllocationBean();

	        	current.setGrialid(rs.getString("arsnid")); // Use a dedicated arsnid setter if the bean has one
	        	current.setAcadid(rs.getString("ira_acadid"));
	        	current.setDepid(rs.getString("ira_depid"));
	        	current.setQureid(rs.getString("ira_qureid"));
	        	current.setGenitemid(rs.getString("ira_genitemid"));
	        	current.setInvid(rs.getString("ira_invid"));
	        	current.setRoomid(rs.getString("ira_romid"));

	        	current.setAcademicyear(rs.getString("academicyear"));
	        	current.setDepartmentname(rs.getString("departmentname"));
	        	current.setQuotationno(rs.getString("quotationno"));
	        	current.setItemname(rs.getString("genitem"));
	        	current.setItemphoto(rs.getString("photo"));

	        	current.setVdrid(rs.getString("vdrid"));
	        	current.setInvrate(rs.getString("rate"));
	        	current.setInvqty(rs.getString("quantity"));
	        	current.setInvunit(rs.getString("unit"));

	        	current.setRoomnumber(rs.getString("roomnumber"));
	        	current.setRoomstatus(rs.getString("roomstatus"));
	        	current.setRoomdescription(rs.getString("roomdescription"));
	        	current.setBloid(rs.getString("bloid"));
	        	current.setBlockname(rs.getString("blockname"));
	        	current.setBlockalias(rs.getString("blockalias"));
	        	current.setFloid(rs.getString("floid"));
	        	current.setFloorname(rs.getString("floorname"));
	        	current.setFlooralias(rs.getString("flooralias"));
	        	current.setRpid(rs.getString("rpid"));
	        	current.setRoompurpose(rs.getString("roompurpose"));
	        	current.setGenericitemname(rs.getString("genitem"));
	        	// New allocation and serial details
	        	current.setInvsnid(rs.getString("invsnid")); // Add this setter/field if missing
	        	current.setSerialno(rs.getString("serialno")); // Add this setter/field if missing
	        	current.setUtilisedcount(rs.getString("utilisedcount")); // Add this setter/field if missing
	        	current.setUsername(rs.getString("serial_username")); // If needed
	        	current.setDescription(rs.getString("serial_description")); // If needed
	        	current.setStatus(rs.getString("serial_status")); // If needed
	        	current.setCreatedat(rs.getString("serial_createdat")); // If needed
	        	//
	        	current.setGenericitemname(rs.getString("genericitemname"));
	        	current.setGenitemcode(rs.getString("genitemcode"));
	        	current.setItemproperties(rs.getString("itemproperties"));
	        	current.setGenitemmodelcode(rs.getString("modelitemcodes"));
	        	current.setFilename(rs.getString("modelitemfilenames"));
	        	current.setBusinessname(rs.getString("vendorname"));
	        	current.setInvoicedate(rs.getString("vendorinvoicedate"));
	        	current.setVendorinvoicenumber(rs.getString("vendorinvoiceno"));
	        	current.setInstituteinvoicenumber(rs.getString("mkjcinvoicenumber"));
	        	allocations.add(current);
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving item room allocation details: " + e.getMessage(), e);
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
	    return allocations;
	}
	
	public List<RoomAllocationBean> getSpecItemSrlNoRoomAllocationDetails(
	        Connection con, RoomAllocationBean bb) {
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    List<RoomAllocationBean> allocations = new ArrayList<>();
	    StringBuilder sql = new StringBuilder(
	            "SELECT ira.agenitmspsrlid AS agenitmspsrlid,"
	            + "ira.utilisedcount AS utilisedcount,"
	            + "iss.invpropsnid AS invpropsnid,"
	            + "iss.serialno AS serialno,"
	            + "iss.username AS serial_username, "
	            + "iss.description AS serial_description,"
	            + "iss.status AS serial_status,"
	            + "iss.createdat AS serial_createdat,"
	            + "qr.filename AS quotationfilename, "
	            + "qr.datevalue AS quotationdate, "
	            + "qr.totalamount AS quotationtotalamount, "
	            + "ifa.invoiceno AS mkjcinvoicenumber, "
	            + "vidt.invdate AS vendorinvoicedate, "
	            + "vidt.invno AS vendorinvoiceno, "
	            + "ifa.filename AS invoiceattachmentfilename, "
	            + "ira.acadid AS ira_acadid, "
	            + "ira.depid AS ira_depid, "
	            + "ira.qureid AS ira_qureid, "
	            + "ira.genitemid AS ira_genitemid, "
	            + "ira.invid AS ira_invid, "
	            + "ira.romid AS ira_romid, "
	            + "ira.itspecinvid AS ira_itspecinvid, "
	            + "ira.invfaid AS ira_invfaid, "
	            + "ira.description AS ira_description, "
	            + "ira.status AS ira_status, "
	            + "ira.username AS ira_username, "
	            + "ira.createdat AS ira_createdat, "
	            + "CONCAT(gip.propertyname, ': ', vip.propvalue) AS itemproperties, "
	            + "img.itemcodes AS itemcodes, "
	            + "img.filenames AS filenames, "
	            + "ay.academicyear AS academicyear, "
	            + "dt.departmentname AS departmentname, "
	            + "qr.quotationno AS quotationno, "
	            + "gi.genitem AS genitem,"
	            + "gi.photo AS photo,gi.itemcode as genitemcode, "
	            + "isi.vdrid AS vdrid, "
	            + "isi.rate AS rate, "
	            + "isi.igst AS igst, "
	            + "id.hsnid AS hsnid, "
	            + "isi.quantity AS quantity, "
	            + "isi.unit AS unit, "
	            + "isi.discount AS discount, "
	            + "isi.totalamount AS totalamount, "
	            + "isi.gstrate AS gstrate, "
	            + "id.gstid AS gstid, "
	            + "vdr.businessname AS businessname, "
	            + "r.roomnumber AS roomnumber, "
	            + "r.status AS roomstatus, "
	            + "r.description AS roomdescription, "
	            + "b.bloid AS bloid, "
	            + "b.blockname AS blockname, "
	            + "b.alias AS blockalias, "
	            + "f.floid AS floid, "
	            + "f.floorname AS floorname, "
	            + "f.alias AS flooralias, "
	            + "rp.rpid AS rpid, "
	            + "rp.roompurpose AS roompurpose "
	            + "FROM allotgenitemspecromsrlnos AS ira "
	            + "LEFT JOIN academicyear AS ay "
	            + "ON ay.acadid = ira.acadid "
	            + "LEFT JOIN departmenttype AS dt "
	            + "ON dt.depid = ira.depid "
	            + "LEFT JOIN quotationregister AS qr "
	            + "ON qr.qureid = ira.qureid "
	            + "LEFT JOIN invfileattach AS ifa "
	            + "ON ifa.invfaid = ira.invfaid "
	            + "LEFT JOIN genericitem AS gi "
	            + "ON gi.genitemid = ira.genitemid "
	            + "LEFT JOIN invoicedetails AS id "
	            + "ON id.invid = ira.invid "
	            + "AND id.qureid = ira.qureid "
	            + "AND id.genitemid = ira.genitemid "
	            + "LEFT JOIN vdrinvinfos AS vidt "
	            + "ON vidt.invid = ira.invid "
	            + "LEFT JOIN itemspecinvoicedetails AS isi "
	            + "ON isi.itspecinvid = ira.itspecinvid "
	            + "LEFT JOIN invitemspecserialnos AS iss "
	            + "ON iss.invpropsnid = ira.invpropsnid "
	            + "LEFT JOIN vdrinvitemproperties AS vip "
	            + "ON vip.invitpropid = isi.invitpropid "
	            + "LEFT JOIN genericitemproperties AS gip "
	            + "ON gip.gitpid = isi.gitpid "
	            + "LEFT JOIN ("
	            + "    SELECT itspecinvid, "
	            + "           GROUP_CONCAT(DISTINCT itemcode "
	            + "               ORDER BY itmpropmdlimgid SEPARATOR ', ') AS itemcodes, "
	            + "           GROUP_CONCAT(filename "
	            + "               ORDER BY itmpropmdlimgid SEPARATOR ', ') AS filenames "
	            + "    FROM genitemspecmodelimages "
	            + "    GROUP BY itspecinvid"
	            + ") AS img "
	            + "ON img.itspecinvid = ira.itspecinvid "
	            + "LEFT JOIN vendorprofile AS vdr "
	            + "ON vdr.vdrid = isi.vdrid "
	            + "LEFT JOIN room AS r "
	            + "ON r.romid = ira.romid "
	            + "LEFT JOIN block AS b "
	            + "ON b.bloid = r.bloid "
	            + "LEFT JOIN floor AS f "
	            + "ON f.floid = r.floid "
	            + "LEFT JOIN purposeofroom AS rp "
	            + "ON rp.rpid = r.rpid "
	    );
	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();
	    if (bb != null) {
	        if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	            conditions.add("ira.acadid = ?");
	            parameters.add(bb.getAcadid());
	        }
	        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	            conditions.add("ira.depid = ?");
	            parameters.add(bb.getDepid());
	        }
	        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	            conditions.add("ira.qureid = ?");
	            parameters.add(bb.getQureid());
	        }
	        if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	            conditions.add("ira.genitemid = ?");
	            parameters.add(bb.getGenitemid());
	        }
	        if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	            conditions.add("ira.invid = ?");
	            parameters.add(bb.getInvid());
	        }
	        if (bb.getRoomid() != null && !bb.getRoomid().isEmpty()) {
	            conditions.add("ira.romid = ?");
	            parameters.add(bb.getRoomid());
	        }
	        // The existing bean property grialid is used for the table's aspsrlid.
	        if (bb.getGrialid() != null && !bb.getGrialid().isEmpty()) {
	            conditions.add("ira.aspsrlid = ?");
	            parameters.add(bb.getGrialid());
	        }
	    }
	    if (!conditions.isEmpty()) {
	        sql.append(" WHERE ").append(String.join(" AND ", conditions));
	    }
	    try {
	        ps = con.prepareStatement(sql.toString());
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        rs = ps.executeQuery();
	        while (rs.next()) {
	            RoomAllocationBean current = new RoomAllocationBean();
	            // Maps allotspecromsrlnos.aspsrlid to the existing bean property grialid.
	            //current.setAspsrlid(rs.getString("aspsrlid"));
	            current.setAcadid(rs.getString("ira_acadid"));
	            current.setDepid(rs.getString("ira_depid"));
	            current.setQureid(rs.getString("ira_qureid"));
	            current.setGenitemid(rs.getString("ira_genitemid"));
	            current.setGenericitemname(rs.getString("genitem"));
	            current.setGenitemcode(rs.getString("genitemcode"));
	            current.setInvid(rs.getString("ira_invid"));
	            current.setRoomid(rs.getString("ira_romid"));
	            //current.setAllotedqty(rs.getString("ira_allotedqty"));
	            current.setQuotationfilename(rs.getString("quotationfilename"));
	            current.setQuotationdate(rs.getString("quotationdate"));
	            //current.setQuotationtotalamount(rs.getString("quotationtotalamount"));
	            current.setInstituteinvoicenumber(rs.getString("mkjcinvoicenumber"));
	            //current.setInvoiceattachmentfilename(rs.getString("invoiceattachmentfilename"));
	            current.setInvoicedate(rs.getString("vendorinvoicedate"));
	            current.setVendorinvoicenumber(rs.getString("vendorinvoiceno"));
	            current.setDescription(rs.getString("ira_description"));
	            current.setStatus(rs.getString("ira_status"));
	            current.setUsername(rs.getString("ira_username"));
	            current.setCreatedat(rs.getString("ira_createdat"));
	            current.setAcademicyear(rs.getString("academicyear"));
	            current.setDepartmentname(rs.getString("departmentname"));
	            current.setQuotationno(rs.getString("quotationno"));
	            current.setItemname(rs.getString("genitem"));
	            current.setItemphoto(rs.getString("photo"));
	            current.setVdrid(rs.getString("vdrid"));
	            current.setBusinessname(rs.getString("businessname"));
	            current.setInvrate(rs.getString("rate"));
	            current.setIgstpercentage(rs.getString("igst"));
	            current.setHsnid(rs.getString("hsnid"));
	            current.setInvqty(rs.getString("quantity"));
	            current.setInvunit(rs.getString("unit"));
	            current.setInvdiscount(rs.getString("discount"));
	            current.setTotalamount(rs.getString("totalamount"));
	            current.setGstrate(rs.getString("gstrate"));
	            current.setGstid(rs.getString("gstid"));
	            current.setRoomnumber(rs.getString("roomnumber"));
	            current.setRoomstatus(rs.getString("roomstatus"));
	            current.setRoomdescription(rs.getString("roomdescription"));
	            current.setBloid(rs.getString("bloid"));
	            current.setBlockname(rs.getString("blockname"));
	            current.setBlockalias(rs.getString("blockalias"));
	            current.setFloid(rs.getString("floid"));
	            current.setFloorname(rs.getString("floorname"));
	            current.setQuantity(rs.getString("quantity"));
	            current.setUnit(rs.getString("unit"));
	            current.setFlooralias(rs.getString("flooralias"));
	            current.setRpid(rs.getString("rpid"));
	            current.setRoompurpose(rs.getString("roompurpose"));
	            current.setItemproperties(rs.getString("itemproperties"));
	            current.setItemcode(rs.getString("itemcodes"));
	            current.setGenitemmodelcode(rs.getString("itemcodes"));
	            current.setSpecfilename(rs.getString("filenames"));
	            current.setAgenitmspsrlid(rs.getString("agenitmspsrlid"));
	            current.setUtilisedcount(rs.getString("utilisedcount"));
	            current.setInvpropsnid(rs.getString("invpropsnid"));
	            current.setSerialno(rs.getString("serialno"));
	            current.setUsername(rs.getString("serial_username"));
	            current.setStatus(rs.getString("serial_status"));
	            current.setCreatedat(rs.getString("serial_createdat"));
	            allocations.add(current);
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving Custom Generic item room allocation details: "+ e.getMessage(),e);
	    } finally {
	        if (rs != null) {
	            try {
	                rs.close();
	            } catch (SQLException ignored1) {
	            	log.info("ignored error 1"+ignored1);
	            }
	        }
	        if (ps != null) {
	            try {
	                ps.close();
	            } catch (SQLException ignored2) {
	            	log.info("ignored error 2"+ignored2);
	            }
	        }
	    }
	    return allocations;
	}
	
	/*public List<RoomAllocationBean> getRoomAllocationCriteriaAppliedDetails(
	        Connection con, RoomAllocationBean bb) {
	    List<RoomAllocationBean> allocations = new ArrayList<>();
	    StringBuilder sql = new StringBuilder(
	        "SELECT ira.grialid AS grialid, " +
	        "       ira.acadid AS acadid, " +
	        "       ira.depid AS depid, " +
	        "       ira.qureid AS qureid, " +
	        "       ira.genitemid AS genitemid, " +
	        "       ira.invid AS invid, " +
	        "       ira.romid AS romid, " +
	        "       ira.allotedqty AS allotedqty, " +
	        "       ira.shiftqty AS allocation_shiftqty, " +
	        "       ira.datevalue AS datevalue, " +
	        "       ira.description AS description, " +
	        "       ira.status AS allocation_status, " +
	        "       ira.username AS username, " +
	        "       ira.createdat AS createdat, " +
	        "		id.unit as units,"+
	        "		f.floorname AS floorname, "+
	        "		b.blockname AS blockname, "+
	        "       ay.academicyear AS academicyear, " +
	        "       dt.departmentname AS departmentname, " +
	        "       qr.quotationno AS quotationno, " +
	        "       gi.genitem AS genitem, " +
	        "       gi.itemcode AS genitemcode, " +
	        "       r.roomnumber AS roomnumber, " +
	        "		rp.roompurpose AS roompurpose, "+
	        "       ip.itemproperties AS itemproperties, " +
	        "       rs.rsftid AS rsftid, " +
	        "       rs.fromromid AS fromromid, " +
	        "       rs.toromid AS toromid, " +
	        "       rs.shiftqty AS roomshift_qty, " +
	        "       rs.datevalue AS roomshift_datevalue, " +
	        "       rs.description AS roomshift_description " +
	        "FROM itemroomallocation ira " +
	        "LEFT JOIN academicyear ay ON ay.acadid = ira.acadid " +
	        "LEFT JOIN departmenttype dt ON dt.depid = ira.depid " +
	        "LEFT JOIN quotationregister qr ON qr.qureid = ira.qureid " +
	        "LEFT JOIN genericitem gi ON gi.genitemid = ira.genitemid " +
	        "LEFT JOIN room r ON r.romid = ira.romid " +
	        "LEFT JOIN purposeofroom AS rp ON rp.rpid = r.rpid "+
	        "LEFT JOIN block AS b ON b.bloid = r.bloid "+
            "LEFT JOIN floor AS f ON f.floid = r.floid "+
	        "LEFT JOIN invoicedetails AS id ON id.invid = ira.invid " +
	        "LEFT JOIN ( " +
	        "    SELECT vip.invid, vip.qureid, vip.genitemid, " +
	        "           GROUP_CONCAT(CONCAT(gip.propertyname, ': ', vip.propvalue) " +
	        "                        ORDER BY vip.gitpid SEPARATOR ', ') AS itemproperties " +
	        "    FROM vdrinvitemproperties vip " +
	        "    LEFT JOIN genericitemproperties gip ON gip.gitpid = vip.gitpid " +
	        "    GROUP BY vip.invid, vip.qureid, vip.genitemid " +
	        ") ip ON ip.invid = ira.invid " +
	        "   AND ip.qureid = ira.qureid " +
	        "   AND ip.genitemid = ira.genitemid " +
	        "LEFT JOIN roomshifting rs " +
	        "       ON rs.grialid = ira.grialid " +
	        "      AND rs.status = 'current' " +
	        "WHERE CAST(COALESCE(NULLIF(TRIM(ira.allotedqty), ''), '0') AS DECIMAL(18,3)) " +
	        "   <> CAST(COALESCE(NULLIF(TRIM(ira.shiftqty), ''), '0') AS DECIMAL(18,3)) "
	    );

	    List<Object> parameters = new ArrayList<>();

	    if (bb != null) {
	        if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	            sql.append(" AND ira.acadid = ?");
	            parameters.add(bb.getAcadid());
	        }
	        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	            sql.append(" AND ira.depid = ?");
	            parameters.add(bb.getDepid());
	        }
	        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	            sql.append(" AND ira.qureid = ?");
	            parameters.add(bb.getQureid());
	        }
	        if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	            sql.append(" AND ira.genitemid = ?");
	            parameters.add(bb.getGenitemid());
	        }
	        if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	            sql.append(" AND ira.invid = ?");
	            parameters.add(bb.getInvid());
	        }
	        if (bb.getRomid() != null && !bb.getRomid().isEmpty()) {
	            sql.append(" AND ira.romid = ?");
	            parameters.add(bb.getRomid());
	        }
	        if (bb.getGrialid() != null && !bb.getGrialid().isEmpty()) {
	            sql.append(" AND ira.grialid = ?");
	            parameters.add(bb.getGrialid());
	        }
	        if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
	            sql.append(" AND ira.status = ?");
	            parameters.add(bb.getStatus());
	        }
	    }
	    try (PreparedStatement ps = con.prepareStatement(sql.toString())) {
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                RoomAllocationBean item = new RoomAllocationBean();
	                // Master allocation data
	                item.setGrialid(rs.getString("grialid"));
	                item.setAcadid(rs.getString("acadid"));
	                item.setDepid(rs.getString("depid"));
	                item.setQureid(rs.getString("qureid"));
	                item.setGenitemid(rs.getString("genitemid"));
	                item.setInvid(rs.getString("invid"));
	                item.setRomid(rs.getString("romid"));
	                item.setAllotedqty(rs.getString("allotedqty"));
	                item.setDescription(rs.getString("description"));
	                item.setStatus(rs.getString("allocation_status"));
	                item.setUsername(rs.getString("username"));
	                item.setCreatedat(rs.getString("createdat"));
	                item.setGenericitemname(rs.getString("genitem"));
	                item.setUnit(rs.getString("units"));
	                String dateValue = rs.getString("datevalue");
	                if (dateValue != null) {
	                    item.setDatevalue(DateConverter.convertDateFormat(dateValue));
	                }
	                // Joined display properties
	                item.setAcademicyear(rs.getString("academicyear"));
	                item.setDepartmentname(rs.getString("departmentname"));
	                item.setQuotationno(rs.getString("quotationno"));
	                item.setGenitemcode(rs.getString("genitemcode"));
	                item.setRoomnumber(rs.getString("roomnumber"));
	                item.setItemproperties(rs.getString("itemproperties"));
	                item.setRoompurpose(rs.getString("roompurpose"));
	                item.setBlockname(rs.getString("blockname"));
	                item.setFloorname(rs.getString("floorname"));
	                allocations.add(item);
	            }
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving item room allocation details", e);
	    }

	    return allocations;
	}
	*/
	public List<RoomAllocationBean> getRoomAllocationCriteriaAppliedDetails(
	        Connection con, RoomAllocationBean bb) {
	    List<RoomAllocationBean> results = new ArrayList<>();
	    results.addAll(getAllocationRows(con, bb));
	    results.addAll(getCurrentShiftRows(con, bb));
	    return results;
	}
	
	private List<RoomAllocationBean> getAllocationRows(Connection con, RoomAllocationBean bb) {
	    StringBuilder sql = new StringBuilder(
	        "SELECT ira.grialid, ira.acadid, ira.depid, ira.qureid, gi.photo, " +
	        "ira.genitemid, ira.invid, ira.romid, ira.allotedqty, ira.shiftqty, " +
	        "ira.datevalue, ira.description, ira.status, ira.username, ira.createdat,vp.businessname, " +
	        "id.unit AS units, f.floorname, b.blockname, ay.academicyear,vi.invno as invoicenumber, " +
	        "dt.departmentname, qr.quotationno, gi.genitem, gi.itemcode AS genitemcode, " +
	        "r.roomnumber, rp.roompurpose, ip.itemproperties " +
	        "FROM itemroomallocation ira left join academicyear ay ON ay.acadid = ira.acadid " +
	        "LEFT JOIN departmenttype dt ON dt.depid = ira.depid " +
	        "LEFT JOIN quotationregister qr ON qr.qureid = ira.qureid " +
	        "LEFT JOIN genericitem gi ON gi.genitemid = ira.genitemid " +
	        "LEFT JOIN invoicedetails id ON id.invid = ira.invid " +
	        "LEFT JOIN vendorprofile vp on vp.vdrid=id.vdrid "+
	        "left join vdrinvinfos vi on vi.qureid=qr.qureid "+
	        "LEFT JOIN room r ON r.romid = ira.romid " +
	        "LEFT JOIN purposeofroom rp ON rp.rpid = r.rpid " +
	        "LEFT JOIN block b ON b.bloid = r.bloid " +
	        "LEFT JOIN floor f ON f.floid = r.floid " +
	        "LEFT JOIN (SELECT vip.invid, vip.qureid, vip.genitemid, " +
	        "  GROUP_CONCAT(CONCAT(gip.propertyname, ': ', vip.propvalue) " +
	        "  ORDER BY vip.gitpid SEPARATOR ', ') AS itemproperties " +
	        "  FROM vdrinvitemproperties vip " +
	        "  LEFT JOIN genericitemproperties gip ON gip.gitpid = vip.gitpid " +
	        "  GROUP BY vip.invid, vip.qureid, vip.genitemid " +
	        ") ip ON ip.invid = ira.invid AND ip.qureid = ira.qureid " +
	        "AND ip.genitemid = ira.genitemid " +
	        "WHERE CAST(COALESCE(NULLIF(TRIM(ira.allotedqty), ''), '0') " +
	        "AS DECIMAL(18,3)) <> " +
	        "CAST(COALESCE(NULLIF(TRIM(ira.shiftqty), ''), '0') AS DECIMAL(18,3)) "
	    );
	    List<Object> parameters = new ArrayList<>();
	    appendAllocationFilters(sql, parameters, bb);
	    return executeAllocationQuery(con, sql.toString(), parameters, "ALLOCATION");
	}
	
	private List<RoomAllocationBean> getCurrentShiftRows(
	        Connection con, RoomAllocationBean bb) {
    StringBuilder sql = new StringBuilder(
	        "SELECT rs.rsftid, rs.grialid,rs.acadid,rs.depid,rs.qureid,rs.genitemid,rs.invid, "
	       // + "ira.acadid, ira.depid, ira.qureid, " +
	       // "ira.genitemid, ira.invid, "
	        + "rs.fromromid AS romid,vp.businessname, vi.invno as invoicenumber,"
	       // + "ira.allotedqty,ira.shiftqty AS allocationshiftqty, "
	        + "rs.shiftqty AS roomshiftqty, " +
	        "rs.fromromid, rs.toromid, rs.datevalue AS shiftdate, " +
	        "rs.description AS shiftdescription, rs.status, " +
	        "id.unit AS units, f.floorname, b.blockname, ay.academicyear, " +
	        "dt.departmentname, qr.quotationno, gi.genitem, " +
	        "gi.itemcode AS genitemcode, r.roomnumber, rp.roompurpose, " +
	        "ip.itemproperties " +
	        "FROM roomshifting rs " +
	        //"left JOIN itemroomallocation ira ON ira.grialid = rs.grialid " +
	        "LEFT JOIN academicyear ay ON ay.acadid = rs.acadid " +
	        "LEFT JOIN departmenttype dt ON dt.depid = rs.depid " +
	        "LEFT JOIN quotationregister qr ON qr.qureid = rs.qureid " +
	        "LEFT JOIN genericitem gi ON gi.genitemid = rs.genitemid " +
	        "LEFT JOIN invoicedetails id ON id.invid = rs.invid " +
	        "LEFT JOIN vendorprofile vp on vp.vdrid=id.vdrid "+
	        "left join vdrinvinfos vi on vi.qureid=qr.qureid "+
	        "LEFT JOIN room r ON r.romid = rs.fromromid " +
	        "LEFT JOIN purposeofroom rp ON rp.rpid = r.rpid " +
	        "LEFT JOIN block b ON b.bloid = r.bloid " +
	        "LEFT JOIN floor f ON f.floid = r.floid " +
	        "LEFT JOIN (SELECT vip.invid, vip.qureid, vip.genitemid, " +
	        "  GROUP_CONCAT(CONCAT(gip.propertyname, ': ', vip.propvalue) " +
	        "  ORDER BY vip.gitpid SEPARATOR ', ') AS itemproperties " +
	        "  FROM vdrinvitemproperties vip " +
	        "  LEFT JOIN genericitemproperties gip ON gip.gitpid = vip.gitpid " +
	        "  GROUP BY vip.invid, vip.qureid, vip.genitemid " +
	        ") ip ON ip.invid = rs.invid AND ip.qureid = rs.qureid " +
	        "AND ip.genitemid = rs.genitemid " +
    		"WHERE rs.status = 'current' and rs.toromid=?");
	    List<Object> parameters = new ArrayList<>();
	    parameters.add(bb.getRomid());
	    appendShiftFilters(sql, parameters, bb);
	    return executeShiftQuery(con, sql.toString(), parameters, "SHIFT");
	}
	
	private void appendAllocationFilters(StringBuilder sql,List<Object> parameters,RoomAllocationBean bb) {
	    if (bb == null) {
	        return;
	    }
	    if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	        sql.append(" AND ira.acadid = ?");
	        parameters.add(bb.getAcadid());
	    }
	    if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	        sql.append(" AND ira.depid = ?");
	        parameters.add(bb.getDepid());
	    }
	    if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	        sql.append(" AND ira.qureid = ?");
	        parameters.add(bb.getQureid());
	    }
	    if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	        sql.append(" AND ira.genitemid = ?");
	        parameters.add(bb.getGenitemid());
	    }
	    if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	        sql.append(" AND ira.invid = ?");
	        parameters.add(bb.getInvid());
	    }
	    if (bb.getRomid() != null && !bb.getRomid().isEmpty()) {
	        sql.append(" AND ira.romid = ?");
	        parameters.add(bb.getRomid());
	    }
	    if (bb.getGrialid() != null && !bb.getGrialid().isEmpty()) {
	        sql.append(" AND ira.grialid = ?");
	        parameters.add(bb.getGrialid());
	    }
	    if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
	        sql.append(" AND ira.status = ?");
	        parameters.add(bb.getStatus());
	    }
	    if (bb.getBlockid()!= null && !bb.getBlockid().isEmpty()) {
	        sql.append(" AND b.bloid = ?");
	        parameters.add(bb.getBlockid());
	    }
	    if (bb.getFloid() != null && !bb.getFloid().isEmpty()) {
	        sql.append(" AND f.floid = ?");
	        parameters.add(bb.getFloid());
	    }
	}
	
	private List<RoomAllocationBean> executeAllocationQuery(Connection con,String sql,List<Object> parameters,String rowType) {
	    List<RoomAllocationBean> result = new ArrayList<>();
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                RoomAllocationBean item = new RoomAllocationBean();
	                item.setGenitemphoto(rs.getString("gi.photo"));
	                item.setGrialid(rs.getString("grialid"));
	                item.setAcadid(rs.getString("acadid"));
	                item.setDepid(rs.getString("depid"));
	                item.setQureid(rs.getString("qureid"));
	                item.setGenitemid(rs.getString("genitemid"));
	                item.setInvid(rs.getString("invid"));
	                item.setRomid(rs.getString("romid"));
	                item.setAllotedqty(rs.getString("allotedqty"));
	                item.setDescription(rs.getString("description"));
	                item.setStatus(rs.getString("status"));
	                item.setUsername(rs.getString("username"));
	                item.setCreatedat(rs.getString("createdat"));
	                item.setUnit(rs.getString("units"));
	                item.setFloorname(rs.getString("floorname"));
	                item.setBlockname(rs.getString("blockname"));
	                item.setAcademicyear(rs.getString("academicyear"));
	                item.setDepartmentname(rs.getString("departmentname"));
	                item.setQuotationno(rs.getString("quotationno"));
	                item.setGenericitemname(rs.getString("genitem"));
	                item.setGenitemcode(rs.getString("genitemcode"));
	                item.setRoomnumber(rs.getString("roomnumber"));
	                item.setRoompurpose(rs.getString("roompurpose"));
	                item.setItemproperties(rs.getString("itemproperties"));
	                item.setBusinessname(rs.getString("businessname"));
	                item.setInvoiceno(rs.getString("invoicenumber"));
	                String dateValue = rs.getString("datevalue");
	                if (dateValue != null) {
	                    item.setDatevalue(DateConverter.convertDateFormat(dateValue));
	                }

	                // If your bean has rowtype, set it here:
	                // item.setRowtype(rowType);

	                result.add(item);
	            }
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving allocation rows", e);
	    }

	    return result;
	}
	
	private void appendShiftFilters(StringBuilder sql,
	        List<Object> parameters,
	        RoomAllocationBean bb) {

	    if (bb == null) {
	        return;
	    }

	    if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	        sql.append(" AND rs.acadid = ?");
	        parameters.add(bb.getAcadid());
	    }
	    if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	        sql.append(" AND rs.depid = ?");
	        parameters.add(bb.getDepid());
	    }
	    if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	        sql.append(" AND rs.qureid = ?");
	        parameters.add(bb.getQureid());
	    }
	    if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	        sql.append(" AND rs.genitemid = ?");
	        parameters.add(bb.getGenitemid());
	    }
	    if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	        sql.append(" AND rs.invid = ?");
	        parameters.add(bb.getInvid());
	    }
	    
	    if (bb.getBlockid()!= null && !bb.getBlockid().isEmpty()) {
	        sql.append(" AND b.bloid = ?");
	        parameters.add(bb.getBlockid());
	    }
	    if (bb.getFloid() != null && !bb.getFloid().isEmpty()) {
	        sql.append(" AND f.floid = ?");
	        parameters.add(bb.getFloid());
	    }
	    /*if (bb.getRomid() != null && !bb.getRomid().isEmpty()) {
	        sql.append(" AND rs.fromromid = ?");
	        parameters.add(bb.getRomid());
	    }
	   if (bb.getGrialid() != null && !bb.getGrialid().isEmpty()) {
	        sql.append(" AND ira.grialid = ?");
	        parameters.add(bb.getGrialid());
	    }*/
	}
	
	private List<RoomAllocationBean> executeShiftQuery(Connection con,String sql,
	        List<Object> parameters,String rowType) {
	    List<RoomAllocationBean> result = new ArrayList<>();
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                RoomAllocationBean item = new RoomAllocationBean();
	                // Master allocation fields
	               // item.setGrialid(rs.getString("grialid"));
	                item.setAcadid(rs.getString("acadid"));
	                item.setDepid(rs.getString("depid"));
	                item.setQureid(rs.getString("qureid"));
	                item.setGenitemid(rs.getString("genitemid"));
	                item.setInvid(rs.getString("invid"));
	                item.setRomid(rs.getString("romid"));
	               // item.setAllotedqty(rs.getString("allotedqty"));
	                item.setGenericitemname(rs.getString("genitem"));
	                item.setUnit(rs.getString("units"));
	                item.setFloorname(rs.getString("floorname"));
	                item.setBlockname(rs.getString("blockname"));
	                item.setAcademicyear(rs.getString("academicyear"));
	                item.setDepartmentname(rs.getString("departmentname"));
	                item.setQuotationno(rs.getString("quotationno"));
	                item.setGenitemcode(rs.getString("genitemcode"));
	                item.setRoomnumber(rs.getString("roomnumber"));
	                item.setRoompurpose(rs.getString("roompurpose"));
	                item.setItemproperties(rs.getString("itemproperties"));
	                // Current room shift fields
	                item.setRsftid(rs.getString("rsftid"));
	                item.setFromromid(rs.getString("fromromid"));
	                item.setToromid(rs.getString("toromid"));
	                item.setShiftqty(rs.getString("roomshiftqty"));
	                item.setStatus(rs.getString("status"));
	                item.setDescription(rs.getString("shiftdescription"));
	                String shiftDate = rs.getString("shiftdate");
	                if (shiftDate != null) {
	                    item.setDatevalue(DateConverter.convertDateFormat(shiftDate));
	                }
	                result.add(item);
	            }
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving current room shift rows", e);
	    }

	    return result;
	}
	
	public List<RoomAllocationBean> getRoomItemShiftAgain(Connection con, RoomAllocationBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<RoomAllocationBean> allocations = new ArrayList<>();
		StringBuilder sql = new StringBuilder("SELECT from_room.romid AS from_romid,"
				+ "from_room.roomnumber AS from_roomnumber,"
				+ "from_room.status AS from_roomstatus,"
				+ "from_room.description AS from_roomdescription,"
				+ "to_room.romid AS to_romid,"
				+ "to_room.roomnumber AS to_roomnumber,"
				+ "to_room.status AS to_roomstatus,"
				+ "from_room.roomnumber AS from_roomnumber, "
				+ "from_block.blockname AS from_blockname, "
				+ "from_floor.floorname AS from_floorname, "
				+ "from_purpose.roompurpose AS from_roompurpose, "
				+ "to_room.roomnumber AS to_roomnumber, "
				+ "to_block.blockname AS to_blockname, "
				+ "to_floor.floorname AS to_floorname, "
				+ "to_purpose.roompurpose AS to_roompurpose, "
				+ "to_room.description AS to_roomdescription,rs.rsftid,rs.shiftqty,rs.datevalue,rs.filename,rs.description,"
				+ "ira.grialid AS ira_grialid,dt.departmentname,gi.genitem, "
				+ "ip.itemproperties AS itemproperties, ira.acadid AS ira_acadid, ira.depid AS ira_depid, "
				+ "ira.qureid AS ira_qureid, ira.genitemid AS ira_genitemid, ira.invid AS ira_invid, "
				+ "ira.romid AS ira_romid, ira.allotedqty AS ira_allotedqty,ira.datevalue AS ira_datevalue, "
				+ "ira.description AS ira_description, ira.status AS ira_status, "
				+ "ira.username AS ira_username, ira.createdat AS ira_createdat, "
				+ "img.itemcodes AS itemcodes, img.filenames AS filenames, "
				+ "ay.academicyear AS academicyear, dt.departmentname AS departmentname, "
				+ "qr.quotationno AS quotationno, gi.genitem AS genitem, gi.photo AS photo,gi.itemcode, "
				+ "id.vdrid AS vdrid, id.rate AS rate, id.igst AS igst, id.hsnid AS hsnid, "
				+ "id.quantity AS quantity, id.unit AS unit, id.discount AS discount, "
				+ "id.totalamount AS totalamount, id.gstrate AS gstrate, id.gstid AS gstid, "
				+ "vdr.businessname AS businessname, r.roomnumber AS roomnumber, " + "r.status AS roomstatus, "
				+ "r.description AS roomdescription, b.bloid AS bloid, b.blockname AS blockname, "
				+ "b.alias AS blockalias, f.floid AS floid, f.floorname AS floorname, "
				+ "f.alias AS flooralias, rp.rpid AS rpid, rp.roompurpose AS roompurpose,vidt.invdate as vendorinvoicedate, "
				+ "vidt.invno as vendorinvoicenumber,ifa.invoiceno as instinvno,"
				+ "vidt.invdate as vendorinvoicedate from roomshifting AS rs "
				+ "LEFT JOIN itemroomallocation as ira on ira.grialid=rs.grialid "
				+ "LEFT JOIN academicyear AS ay ON ay.acadid = ira.acadid "
				+ "LEFT JOIN departmenttype AS dt ON dt.depid = ira.depid "
				+ "LEFT JOIN quotationregister AS qr ON qr.qureid = ira.qureid "
				+ "LEFT JOIN room AS from_room ON from_room.romid = rs.fromromid "
				+ "LEFT JOIN block AS from_block ON from_block.bloid = from_room.bloid "
				+ "LEFT JOIN floor AS from_floor ON from_floor.floid = from_room.floid "
				+ "LEFT JOIN purposeofroom AS from_purpose ON from_purpose.rpid = from_room.rpid "
				+ "LEFT JOIN room AS to_room ON to_room.romid = rs.toromid "
				+ "LEFT JOIN block AS to_block ON to_block.bloid = to_room.bloid "
				+ "LEFT JOIN floor AS to_floor ON to_floor.floid = to_room.floid "
				+ "LEFT JOIN purposeofroom AS to_purpose ON to_purpose.rpid = to_room.rpid "
				+ "LEFT JOIN genericitem AS gi ON gi.genitemid = ira.genitemid LEFT JOIN invoicedetails AS id "
				+ "ON id.invid = ira.invid AND id.qureid = ira.qureid AND id.genitemid = ira.genitemid "
				+ "LEFT JOIN (SELECT acadid, depid, qureid, genitemid, invid, "
				+ "           GROUP_CONCAT(DISTINCT itemcode ORDER BY itmmdlimgid "
				+ "               SEPARATOR ', ') AS itemcodes, "
				+ "           GROUP_CONCAT(filename ORDER BY itmmdlimgid "
				+ "               SEPARATOR ', ') AS filenames "
				+ "    FROM genitemmodelimages "
				+ "    GROUP BY acadid, depid, qureid, genitemid, invid) AS img "
				+ "ON img.acadid = ira.acadid AND img.depid = ira.depid "
				+ "AND img.qureid = ira.qureid AND img.genitemid = ira.genitemid "
				+ "AND img.invid = ira.invid "
				+ "LEFT JOIN (SELECT vip.invid, vip.qureid, vip.genitemid, GROUP_CONCAT("
				+ " CONCAT(gip.propertyname, ': ', vip.propvalue) "
				+ " ORDER BY vip.gitpid SEPARATOR ', ') AS itemproperties "
				+ "    FROM vdrinvitemproperties AS vip LEFT JOIN genericitemproperties AS gip "
				+ "        ON gip.gitpid = vip.gitpid GROUP BY vip.invid, vip.qureid, vip.genitemid "
				+ ") AS ip ON ip.invid = ira.invid AND ip.qureid = ira.qureid "
				+ "AND ip.genitemid = ira.genitemid LEFT JOIN vendorprofile AS vdr ON vdr.vdrid = id.vdrid "
				+ "LEFT JOIN room AS r ON r.romid = ira.romid LEFT JOIN block AS b ON b.bloid = r.bloid "
				+ "LEFT JOIN floor AS f ON f.floid = r.floid LEFT JOIN purposeofroom AS rp ON rp.rpid = r.rpid "
				+"LEFT JOIN vdrinvinfos as vidt on vidt.invid=id.invid "
				+ "left join invfileattach as ifa on ifa.qureid=qr.qureid");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
				conditions.add("ira.acadid = ?");
				parameters.add(bb.getAcadid());
			}
			if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
				conditions.add("ira.depid = ?");
				parameters.add(bb.getDepid());
			}
			if (bb.getQureid() != null && !bb.getQureid().isEmpty()){
				conditions.add("ira.qureid = ?");
				parameters.add(bb.getQureid());
			}
			if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
				conditions.add("ira.genitemid = ?");
				parameters.add(bb.getGenitemid());
			}
			if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
				conditions.add("ira.invid = ?");
				parameters.add(bb.getInvid());
			}
			if (bb.getRoomid() != null && !bb.getRoomid().isEmpty()) {
				conditions.add("ira.romid = ?");
				parameters.add(bb.getRoomid());
			}
			if (bb.getRsftid() != null && !bb.getRsftid().isEmpty()) {
				conditions.add("rs.rsftid = ?");
				parameters.add(bb.getRsftid());
			}
			if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
				conditions.add("vdrid = ?");
				parameters.add(bb.getVdrid());
			}
			if (bb.getStatus()!= null && !bb.getStatus().isEmpty()) {
				conditions.add("ira.status = ?");
				parameters.add(bb.getStatus());
			}
			}
			if (!conditions.isEmpty()) {
				sql.append(" WHERE ").append(String.join(" AND ", conditions));
			}
		try {
			ps = con.prepareStatement(sql.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				RoomAllocationBean current = new RoomAllocationBean();
				current.setGrialid(rs.getString("ira_grialid"));
				current.setAcadid(rs.getString("ira_acadid"));
				current.setDepid(rs.getString("ira_depid"));
				current.setQureid(rs.getString("ira_qureid"));
				current.setGenitemid(rs.getString("ira_genitemid"));
				current.setInvid(rs.getString("ira_invid"));
				current.setRoomid(rs.getString("ira_romid"));
				current.setDepartmentname(rs.getString("dt.departmentname"));
				current.setAllotedqty(rs.getString("ira_allotedqty"));
				current.setShiftqty(rs.getString("rs.shiftqty"));
				String allocationDate = rs.getString("ira_datevalue");
				if (allocationDate != null) {
				current.setDatevalue(DateConverter.convertDateFormat(allocationDate));
				}
				current.setDescription(rs.getString("ira_description"));
				current.setStatus(rs.getString("ira_status"));
				current.setUsername(rs.getString("ira_username"));
				current.setCreatedat(rs.getString("ira_createdat"));
				current.setAcademicyear(rs.getString("academicyear"));
				current.setDepartmentname(rs.getString("departmentname"));
				current.setQuotationno(rs.getString("quotationno"));
				current.setItemname(rs.getString("genitem"));
				current.setItemphoto(rs.getString("photo"));
				current.setVdrid(rs.getString("vdrid"));
				current.setBusinessname(rs.getString("businessname"));
				current.setInvrate(rs.getString("rate"));
				current.setIgstpercentage(rs.getString("igst"));
				current.setHsnid(rs.getString("hsnid"));
				current.setInvqty(rs.getString("quantity"));
				current.setInvunit(rs.getString("unit"));
				current.setInvdiscount(rs.getString("discount"));
				current.setTotalamount(rs.getString("totalamount"));
				current.setGstrate(rs.getString("gstrate"));
				current.setGstid(rs.getString("gstid"));
				current.setRoomnumber(rs.getString("roomnumber"));
				current.setRoomstatus(rs.getString("roomstatus"));
				current.setRoomdescription(rs.getString("roomdescription"));
				current.setBloid(rs.getString("bloid"));
				current.setBlockname(rs.getString("blockname"));
				current.setBlockalias(rs.getString("blockalias"));
				current.setFloid(rs.getString("floid"));
				current.setFloorname(rs.getString("floorname"));
				current.setFlooralias(rs.getString("flooralias"));
				current.setRpid(rs.getString("rpid"));
				current.setRoompurpose(rs.getString("roompurpose"));
				current.setItemproperties(rs.getString("itemproperties"));
				current.setGenitemmodelcode(rs.getString("itemcodes"));
				current.setFilename(rs.getString("filenames"));
				current.setVendorinvoicenumber(rs.getString("vendorinvoicenumber"));
				current.setInstituteinvoicenumber(rs.getString("instinvno"));
				current.setInvoicedate(rs.getString("vendorinvoicedate"));
				current.setGenericitemname(rs.getString("gi.genitem"));
				current.setQuantity(rs.getString("quantity"));
				current.setUnit(rs.getString("unit"));
				current.setGenitemcode(rs.getString("gi.itemcode"));
				current.setRsftid(rs.getString("rs.rsftid"));
				current.setFromroomid(rs.getString("from_romid"));
				current.setFromroomnumber(rs.getString("from_roomnumber"));
				current.setToroomid(rs.getString("to_romid"));
				current.setToroomnumber(rs.getString("to_roomnumber"));
				current.setFromblockname(rs.getString("from_blockname"));
				current.setFromfloorname(rs.getString("from_floorname"));
				current.setFromroompurpose(rs.getString("from_roompurpose"));
				current.setToblockname(rs.getString("to_blockname"));
				current.setTofloorname(rs.getString("to_floorname"));
				current.setToroompurpose(rs.getString("to_roompurpose"));
				allocations.add(current);
			}
		} catch (SQLException e) {
			log.error("Error retrieving item room allocation details: " + e.getMessage(), e);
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
		return allocations;
	}
	
	public List<RoomAllocationBean> getRoomAllotSrlNoCriteriaDetails(
	        Connection con, RoomAllocationBean bb) {
	    List<RoomAllocationBean> results = new ArrayList<>();
	    results.addAll(getAllocationSrlNoRows(con, bb));
	    results.addAll(getCurrentShiftSrlNORows(con, bb));
	    return results;
	}
	
	private List<RoomAllocationBean> getAllocationSrlNoRows(Connection con, RoomAllocationBean bb) {
	    StringBuilder sql = new StringBuilder("SELECT ira.arsnid, ira.acadid, ira.depid, ira.qureid,gi.genitem, " +
	        "ira.genitemid, ira.invid, ira.romid, ira.utilisedcount, ira.shiftqty,"+
	        "iisn.serialno,ira.utilisedcount,ira.invsnid,ira.description,vrpe.businessname, "+
	        "ira.status, ira.username,ira.createdat,vii.invno,ifa.invoiceno, " +
	        "id.unit AS units,f.floorname, b.blockname, ay.academicyear, " +
	        "dt.departmentname,qr.quotationno, gi.genitem, gi.itemcode AS genitemcode, " +
	        "r.roomnumber, rp.roompurpose, ip.itemproperties from allotromsrlnos ira " +
	        "LEFT JOIN academicyear ay ON ay.acadid = ira.acadid " +
	        "LEFT JOIN departmenttype dt ON dt.depid = ira.depid " +
	        "LEFT JOIN quotationregister qr ON qr.qureid = ira.qureid " +
	        "LEFT JOIN vdrinvinfos vii on vii.qureid=qr.qureid "+
	        "LEFT JOIN genericitem gi ON gi.genitemid = ira.genitemid " +
	        "LEFT JOIN invoicedetails id ON id.invid = ira.invid " +
	        "left join invfileattach ifa on ifa.qureid=qr.qureid "+
	        "LEFT JOIN vendorprofile vrpe on vrpe.vdrid=id.vdrid "+
	        "LEFT JOIN room r ON r.romid = ira.romid " +
	        "LEFT JOIN purposeofroom rp ON rp.rpid = r.rpid " +
	        "LEFT JOIN block b ON b.bloid = r.bloid " +
	        "LEFT JOIN floor f ON f.floid = r.floid " +
	        "left join invitemserialnos iisn on iisn.invsnid=ira.invsnid "+
	        "LEFT JOIN (SELECT vip.invid, vip.qureid, vip.genitemid, " +
	        "  GROUP_CONCAT(CONCAT(gip.propertyname, ': ', vip.propvalue) " +
	        "  ORDER BY vip.gitpid SEPARATOR ', ') AS itemproperties " +
	        "  FROM vdrinvitemproperties vip " +
	        "  LEFT JOIN genericitemproperties gip ON gip.gitpid = vip.gitpid " +
	        "  GROUP BY vip.invid, vip.qureid, vip.genitemid " +
	        ") ip ON ip.invid = ira.invid AND ip.qureid = ira.qureid " +
	        "AND ip.genitemid = ira.genitemid " +
	        "WHERE CAST(COALESCE(NULLIF(TRIM(ira.utilisedcount), ''), '0') " +
	        "AS DECIMAL(18,3)) <> " +
	        "CAST(COALESCE(NULLIF(TRIM(ira.shiftqty), ''), '0') AS DECIMAL(18,3)) "
	    );
	    List<Object> parameters = new ArrayList<>();
	    appendSrlNoAllocationFilters(sql, parameters, bb);
	    return executeSrlNoAllocationQuery(con, sql.toString(), parameters, "ALLOCATION");
	}
	
	private List<RoomAllocationBean> getCurrentShiftSrlNORows(
	        Connection con, RoomAllocationBean bb) {
			StringBuilder sql = new StringBuilder(
	        "SELECT rs.rsfsrnoid,rs.arsnid,rs.acadid,rs.depid,rs.qureid,rs.invid, "
	        // + "ira.acadid, ira.depid, ira.qureid, " +
	        // "ira.genitemid, ira.invid, "
			// + "ira.allotedqty,ira.shiftqty AS allocationshiftqty, "
	        + "rs.shiftqty AS roomshiftqty,gi.genitemid,vp.businessname,vii.invno, " +
	        "rs.fromromid, rs.toromid, rs.datevalue AS shiftdate,rs.invsnid, " +
	        "rs.description AS shiftdescription, rs.status,rs.createdat, " +
	        "id.unit AS units, f.floorname, b.blockname, ay.academicyear, " +
	        "dt.departmentname, qr.quotationno,gi.genitem,gi.itemcode AS genitemcode, "+
	        "r.roomnumber, rp.roompurpose,isn.serialno,ifa.invoiceno, " +
	        "ip.itemproperties from roomshiftingsrlno rs " +
	        //"left JOIN itemroomallocation ira ON ira.grialid = rs.grialid " +
	        "LEFT JOIN academicyear ay ON ay.acadid = rs.acadid " +
	        "LEFT JOIN departmenttype dt ON dt.depid = rs.depid " +
	        "LEFT JOIN quotationregister qr ON qr.qureid = rs.qureid " +
	        "left join vdrinvinfos vii on vii.qureid=qr.qureid "+
	        "left join invfileattach ifa on ifa.qureid=qr.qureid "+
	        "left join invitemserialnos isn on isn.invsnid = rs.invsnid "+
	        "LEFT JOIN genericitem gi ON gi.genitemid = isn.genitemid " +
	        "LEFT JOIN invoicedetails id ON id.invid = rs.invid " +
	        "left join vendorprofile vp on vp.vdrid=id.vdrid "+
	        "LEFT JOIN room r ON r.romid = rs.fromromid " +
	        "LEFT JOIN purposeofroom rp ON rp.rpid = r.rpid " +
	        "LEFT JOIN block b ON b.bloid = r.bloid " +
	        "LEFT JOIN floor f ON f.floid = r.floid " +
	        "LEFT JOIN (SELECT vip.invid, vip.qureid, vip.genitemid, " +
	        "  GROUP_CONCAT(CONCAT(gip.propertyname, ': ', vip.propvalue) " +
	        "  ORDER BY vip.gitpid SEPARATOR ', ') AS itemproperties " +
	        "  FROM vdrinvitemproperties vip "+
	        "  LEFT JOIN genericitemproperties gip ON gip.gitpid = vip.gitpid " +
	        "  GROUP BY vip.invid, vip.qureid, vip.genitemid " +
	        ") ip ON ip.invid = rs.invid AND ip.qureid = rs.qureid " +
	        //"AND ip.genitemid = rs.genitemid " +
    		"WHERE rs.status = 'current' and rs.toromid=?");
	    List<Object> parameters = new ArrayList<>();
	    parameters.add(bb.getRomid());
	    appendSrlNoShiftFilters(sql, parameters, bb);
	    return executeSrlnoShiftQuery(con, sql.toString(), parameters, "SHIFT");
	}
	
	private void appendSrlNoAllocationFilters(
	        StringBuilder sql,
	        List<Object> parameters,
	        RoomAllocationBean bb) {
	    if (bb == null) {
	        return;
	    }
	    if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	        sql.append(" AND ira.acadid = ?");
	        parameters.add(bb.getAcadid());
	    }
	    if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	        sql.append(" AND ira.depid = ?");
	        parameters.add(bb.getDepid());
	    }
	    if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	        sql.append(" AND ira.qureid = ?");
	        parameters.add(bb.getQureid());
	    }
	    if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	        sql.append(" AND ira.genitemid = ?");
	        parameters.add(bb.getGenitemid());
	    }
	    if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	        sql.append(" and ira.invid = ?");
	        parameters.add(bb.getInvid());
	    }
	    if (bb.getArsnid() != null && !bb.getArsnid().isEmpty()) {
	        sql.append(" and ira.arsnid = ?");
	        parameters.add(bb.getArsnid());
	    }
	    if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
	        sql.append(" and ira.status = ?");
	        parameters.add(bb.getStatus());
	    }
	    if (bb.getRomid() != null && !bb.getRomid().isEmpty()) {
	        sql.append(" and ira.romid = ?");
	        parameters.add(bb.getRomid());
	    }
	}
	
	private List<RoomAllocationBean> executeSrlNoAllocationQuery(Connection con,String sql,
	        List<Object> parameters,String rowType) {
	    List<RoomAllocationBean> result = new ArrayList<>();
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                RoomAllocationBean item = new RoomAllocationBean();
	                item.setArsnid(rs.getString("arsnid"));
	                item.setAcadid(rs.getString("acadid"));
	                item.setDatevalue(rs.getString("createdat"));
	                item.setDepid(rs.getString("depid"));
	                item.setQureid(rs.getString("qureid"));
	                item.setGenitemid(rs.getString("genitemid"));
	                item.setInvid(rs.getString("invid"));
	                item.setRomid(rs.getString("romid"));
	                item.setAllotedqty(rs.getString("utilisedcount"));
	                item.setDescription(rs.getString("description"));
	                item.setStatus(rs.getString("status"));
	                item.setUsername(rs.getString("username"));
	                item.setCreatedat(rs.getString("createdat"));
	                item.setUnit(rs.getString("units"));
	                item.setFloorname(rs.getString("floorname"));
	                item.setBlockname(rs.getString("blockname"));
	                item.setAcademicyear(rs.getString("academicyear"));
	                item.setDepartmentname(rs.getString("departmentname"));
	                item.setQuotationno(rs.getString("quotationno"));
	                item.setGenericitemname(rs.getString("genitem"));
	                item.setGenitemcode(rs.getString("genitemcode"));
	                item.setRoomnumber(rs.getString("roomnumber"));
	                item.setRoompurpose(rs.getString("roompurpose"));
	                item.setItemproperties(rs.getString("itemproperties"));
	                item.setSerialno(rs.getString("iisn.serialno"));
	                item.setBusinessname(rs.getString("vrpe.businessname"));
	                item.setInvoiceno(rs.getString("vii.invno"));
	                item.setInstiinvceno(rs.getString("ifa.invoiceno"));
	                result.add(item);
	            }
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving allocation rows", e);
	    }
	    return result;
	}
	
	public List<RoomAllocationBean> getRoomSrlNoAllocationDetails(Connection con, RoomAllocationBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<RoomAllocationBean> allocations = new ArrayList<>();
		StringBuilder sql = new StringBuilder("SELECT ira.arsnid AS ira_arsnid,ira.invsnid,ira.utilisedcount,"
				+ "dt.departmentname,gi.genitem,ip.itemproperties AS itemproperties, ira.acadid AS ira_acadid, "
				+ "ira.depid AS ira_depid, ira.qureid AS ira_qureid, ira.genitemid AS ira_genitemid, "
				+ "ira.invid AS ira_invid, ira.romid AS ira_romid,ira.shiftqty as ira_shiftqty,isn.serialno,"
				+ "ira.description AS ira_description, ira.status AS ira_status, "
				+ "ira.username AS ira_username, ira.createdat AS ira_createdat, "
				+ "img.itemcodes AS itemcodes, img.filenames AS filenames, "
				+ "ay.academicyear AS academicyear, dt.departmentname AS departmentname, "
				+ "qr.quotationno AS quotationno, gi.genitem AS genitem, gi.photo AS photo,gi.itemcode, "
				+ "id.vdrid AS vdrid, id.rate AS rate, id.igst AS igst, id.hsnid AS hsnid, "
				+ "id.quantity AS quantity, id.unit AS unit, id.discount AS discount, "
				+ "id.totalamount AS totalamount, id.gstrate AS gstrate, id.gstid AS gstid, "
				+ "vdr.businessname AS businessname, r.roomnumber AS roomnumber, " + "r.status AS roomstatus, "
				+ "r.description AS roomdescription, b.bloid AS bloid, b.blockname AS blockname, "
				+ "b.alias AS blockalias, f.floid AS floid, f.floorname AS floorname, "
				+ "f.alias AS flooralias, rp.rpid AS rpid, rp.roompurpose AS roompurpose,vidt.invdate as vendorinvoicedate, "
				+ "vidt.invno as vendorinvoicenumber,ifa.invoiceno as instinvno,"
				+ "vidt.invdate as vendorinvoicedate FROM allotromsrlnos AS ira "
				+ "LEFT JOIN academicyear AS ay ON ay.acadid = ira.acadid "
				+ "LEFT JOIN departmenttype AS dt ON dt.depid = ira.depid "
				+ "LEFT JOIN quotationregister AS qr ON qr.qureid = ira.qureid "
				+ "left join invitemserialnos as isn on isn.invsnid= ira.invsnid "
				+ "LEFT JOIN genericitem AS gi ON gi.genitemid = ira.genitemid "
				+ "LEFT JOIN invoicedetails AS id ON id.invid = ira.invid AND "
				+ "id.qureid = ira.qureid AND id.genitemid = ira.genitemid "
				+ "LEFT JOIN (SELECT acadid, depid, qureid, genitemid, invid, "
				+ "           GROUP_CONCAT(DISTINCT itemcode ORDER BY itmmdlimgid "
				+ "               SEPARATOR ', ') AS itemcodes, "
				+ "           GROUP_CONCAT(filename ORDER BY itmmdlimgid "
				+ "               SEPARATOR ', ') AS filenames "
				+ "    FROM genitemmodelimages "
				+ "    GROUP BY acadid, depid, qureid, genitemid, invid) AS img "
				+ "ON img.acadid = ira.acadid AND img.depid = ira.depid "
				+ "AND img.qureid = ira.qureid AND img.genitemid = ira.genitemid "
				+ "AND img.invid = ira.invid "
				+ "LEFT JOIN (SELECT vip.invid, vip.qureid, vip.genitemid, GROUP_CONCAT("
				+ " CONCAT(gip.propertyname, ': ', vip.propvalue) "
				+ " ORDER BY vip.gitpid SEPARATOR ', ') AS itemproperties "
				+ "    FROM vdrinvitemproperties AS vip LEFT JOIN genericitemproperties AS gip "
				+ "        ON gip.gitpid = vip.gitpid GROUP BY vip.invid, vip.qureid, vip.genitemid "
				+ ") AS ip ON ip.invid = ira.invid AND ip.qureid = ira.qureid "
				+ "AND ip.genitemid = ira.genitemid LEFT JOIN vendorprofile AS vdr ON vdr.vdrid = id.vdrid "
				+ "LEFT JOIN room AS r ON r.romid = ira.romid LEFT JOIN block AS b ON b.bloid = r.bloid "
				+ "LEFT JOIN floor AS f ON f.floid = r.floid LEFT JOIN purposeofroom AS rp ON rp.rpid = r.rpid "
				+"LEFT JOIN vdrinvinfos as vidt on vidt.invid=id.invid "
				+ "left join invfileattach as ifa on ifa.qureid=qr.qureid");
		
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
				conditions.add("ira.acadid = ?");
				parameters.add(bb.getAcadid());
			}
			if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
				conditions.add("ira.depid = ?");
				parameters.add(bb.getDepid());
			}
			if (bb.getQureid() != null && !bb.getQureid().isEmpty()){
				conditions.add("ira.qureid = ?");
				parameters.add(bb.getQureid());
			}
			if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
				conditions.add("ira.genitemid = ?");
				parameters.add(bb.getGenitemid());
			}
			if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
				conditions.add("ira.invid = ?");
				parameters.add(bb.getInvid());
			}
			if (bb.getRoomid() != null && !bb.getRoomid().isEmpty()) {
				conditions.add("ira.romid = ?");
				parameters.add(bb.getRoomid());
			}
			if (bb.getArsnid() != null && !bb.getArsnid().isEmpty()) {
				conditions.add("ira.arsnid = ?");
				parameters.add(bb.getArsnid());
			}
			if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
				conditions.add("vdrid = ?");
				parameters.add(bb.getVdrid());
			}
			if (bb.getStatus()!= null && !bb.getStatus().isEmpty()) {
				conditions.add("ira.status = ?");
				parameters.add(bb.getStatus());
			}
			}
			if (!conditions.isEmpty()) {
				sql.append(" WHERE ").append(String.join(" AND ", conditions));
			}
		try {
			ps = con.prepareStatement(sql.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				RoomAllocationBean current = new RoomAllocationBean();
				current.setArsnid(rs.getString("ira_arsnid"));
				current.setAcadid(rs.getString("ira_acadid"));
				current.setDepid(rs.getString("ira_depid"));
				current.setQureid(rs.getString("ira_qureid"));
				current.setGenitemid(rs.getString("ira_genitemid"));
				current.setInvid(rs.getString("ira_invid"));
				current.setRoomid(rs.getString("ira_romid"));
				current.setDepartmentname(rs.getString("dt.departmentname"));
				current.setAllotedqty(rs.getString("ira.utilisedcount"));
				/*String allocationDate = rs.getString("ira_datevalue");
				if (allocationDate != null) {
					current.setDatevalue(DateConverter.convertDateFormat(allocationDate));
				}*/
				current.setDescription(rs.getString("ira_description"));
				current.setStatus(rs.getString("ira_status"));
				current.setUsername(rs.getString("ira_username"));
				current.setCreatedat(rs.getString("ira_createdat"));
				current.setAcademicyear(rs.getString("academicyear"));
				current.setDepartmentname(rs.getString("departmentname"));
				current.setQuotationno(rs.getString("quotationno"));
				current.setItemname(rs.getString("genitem"));
				current.setItemphoto(rs.getString("photo"));
				current.setVdrid(rs.getString("vdrid"));
				current.setBusinessname(rs.getString("businessname"));
				current.setInvrate(rs.getString("rate"));
				current.setIgstpercentage(rs.getString("igst"));
				current.setHsnid(rs.getString("hsnid"));
				current.setInvqty(rs.getString("quantity"));
				current.setInvunit(rs.getString("unit"));
				current.setInvdiscount(rs.getString("discount"));
				current.setTotalamount(rs.getString("totalamount"));
				current.setGstrate(rs.getString("gstrate"));
				current.setGstid(rs.getString("gstid"));
				current.setRoomnumber(rs.getString("roomnumber"));
				current.setRoomstatus(rs.getString("roomstatus"));
				current.setRoomdescription(rs.getString("roomdescription"));
				current.setBloid(rs.getString("bloid"));
				current.setBlockname(rs.getString("blockname"));
				current.setBlockalias(rs.getString("blockalias"));
				current.setFloid(rs.getString("floid"));
				current.setFloorname(rs.getString("floorname"));
				current.setFlooralias(rs.getString("flooralias"));
				current.setRpid(rs.getString("rpid"));
				current.setRoompurpose(rs.getString("roompurpose"));
				current.setItemproperties(rs.getString("itemproperties"));
				current.setGenitemmodelcode(rs.getString("itemcodes"));
				current.setFilename(rs.getString("filenames"));
				current.setVendorinvoicenumber(rs.getString("vendorinvoicenumber"));
				current.setInstituteinvoicenumber(rs.getString("instinvno"));
				current.setInvoicedate(rs.getString("vendorinvoicedate"));
				current.setGenericitemname(rs.getString("gi.genitem"));
				current.setQuantity(rs.getString("quantity"));
				current.setUnit(rs.getString("unit"));
				current.setGenitemcode(rs.getString("gi.itemcode"));
				current.setSerialno(rs.getString("isn.serialno"));
				allocations.add(current);
			}
		} catch (SQLException e) {
			log.error("Error retrieving item room allocation details: " + e.getMessage(), e);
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
		return allocations;
	}
	
	private void appendSrlNoShiftFilters(StringBuilder sql,List<Object> parameters,RoomAllocationBean bb) {
	    if (bb == null) {
	        return;
	    }
	    if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	        sql.append(" AND rs.acadid = ?");
	        parameters.add(bb.getAcadid());
	    }
	    if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	        sql.append(" AND rs.depid = ?");
	        parameters.add(bb.getDepid());
	    }
	    if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	        sql.append(" AND rs.qureid = ?");
	        parameters.add(bb.getQureid());
	    }
	    if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	        sql.append(" AND rs.genitemid = ?");
	        parameters.add(bb.getGenitemid());
	    }
	    if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	        sql.append(" AND rs.invid = ?");
	        parameters.add(bb.getInvid());
	    }
	    if (bb.getRomid() != null && !bb.getRomid().isEmpty()) {
	        sql.append(" AND rs.toromid = ?");
	        parameters.add(bb.getRomid());
	    }
	    /*
	   if (bb.getGrialid() != null && !bb.getGrialid().isEmpty()) {
	        sql.append(" AND ira.grialid = ?");
	        parameters.add(bb.getGrialid());
	    }*/
	}
	
	private List<RoomAllocationBean> executeSrlnoShiftQuery(Connection con,String sql,
	        List<Object> parameters,String rowType) {
	    List<RoomAllocationBean> result = new ArrayList<>();
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                RoomAllocationBean item = new RoomAllocationBean();
	                // Master allocation fields
	               // item.setGrialid(rs.getString("grialid"));
	                item.setRsfsrnoid(rs.getString("rs.rsfsrnoid"));
	                item.setAcadid(rs.getString("acadid"));
	                item.setDepid(rs.getString("depid"));
	                item.setQureid(rs.getString("qureid"));
	                item.setGenitemid(rs.getString("genitemid"));
	                item.setInvid(rs.getString("invid"));
	                //item.setRomid(rs.getString("romid"));
	               // item.setAllotedqty(rs.getString("allotedqty"));
	                item.setGenericitemname(rs.getString("genitem"));
	                item.setUnit(rs.getString("units"));
	                item.setFloorname(rs.getString("floorname"));
	                item.setBlockname(rs.getString("blockname"));
	                item.setAcademicyear(rs.getString("academicyear"));
	                item.setDepartmentname(rs.getString("departmentname"));
	                item.setQuotationno(rs.getString("quotationno"));
	                item.setGenitemcode(rs.getString("genitemcode"));
	                item.setRoomnumber(rs.getString("roomnumber"));
	                item.setRoompurpose(rs.getString("roompurpose"));
	                item.setItemproperties(rs.getString("itemproperties"));
	                item.setBusinessname(rs.getString("businessname"));
	                // item.setRsftid(rs.getString("rsftid"));
	                item.setFromromid(rs.getString("fromromid"));
	                item.setToromid(rs.getString("toromid"));
	                item.setShiftqty(rs.getString("roomshiftqty"));
	                item.setSerialno(rs.getString("isn.serialno"));
	                item.setStatus(rs.getString("status"));
	                item.setDescription(rs.getString("shiftdescription"));
	                item.setInvoiceno(rs.getString("vii.invno"));
	                
	                item.setInstiinvceno(rs.getString("ifa.invoiceno"));
	                String shiftDate = rs.getString("shiftdate");
	                if (shiftDate != null) {
	                    item.setDatevalue(DateConverter.convertDateFormat(shiftDate));
	                }
	                result.add(item);
	            }
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving current room shift rows", e);
	    }

	    return result;
	}
	
	public List<RoomAllocationBean> getRoomSrlnoItemShiftAgain(Connection con, RoomAllocationBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<RoomAllocationBean> allocations = new ArrayList<>();
		StringBuilder sql = new StringBuilder("SELECT isn.serialno,"
				+ "from_room.romid AS from_romid,"
				+ "from_room.roomnumber AS from_roomnumber,"
				+ "from_room.status AS from_roomstatus,"
				+ "from_room.description AS from_roomdescription,"
				+ "to_room.romid AS to_romid,"
				+ "to_room.roomnumber AS to_roomnumber,"
				+ "to_room.status AS to_roomstatus,"
				+ "from_room.roomnumber AS from_roomnumber, "
				+ "from_block.blockname AS from_blockname, "
				+ "from_floor.floorname AS from_floorname, "
				+ "from_purpose.roompurpose AS from_roompurpose, "
				+ "to_room.roomnumber AS to_roomnumber, "
				+ "to_block.blockname AS to_blockname, "
				+ "to_floor.floorname AS to_floorname, "
				+ "to_purpose.roompurpose AS to_roompurpose, "
				+ "to_room.description AS to_roomdescription,rs.rsfsrnoid,rs.shiftqty,rs.datevalue,rs.filename,rs.description,"
				+ "ira.arsnid AS ira_arsnid,dt.departmentname,gi.genitem, "
				+ "ip.itemproperties AS itemproperties, ira.acadid AS ira_acadid, ira.depid AS ira_depid, "
				+ "ira.qureid AS ira_qureid, ira.genitemid AS ira_genitemid, ira.invid AS ira_invid,ira.invsnid, "
				+ "ira.romid AS ira_romid, ira.utilisedcount AS ira_utilisedcount,ira.shiftqty, "
				+ "ira.description AS ira_description, ira.status AS ira_status, "
				+ "ira.username AS ira_username, ira.createdat AS ira_createdat, "
				+ "img.itemcodes AS itemcodes, img.filenames AS filenames, "
				+ "ay.academicyear AS academicyear, dt.departmentname AS departmentname, "
				+ "qr.quotationno AS quotationno, gi.genitem AS genitem, gi.photo AS photo,gi.itemcode, "
				+ "id.vdrid AS vdrid, id.rate AS rate, id.igst AS igst, id.hsnid AS hsnid, "
				+ "id.quantity AS quantity, id.unit AS unit, id.discount AS discount, "
				+ "id.totalamount AS totalamount, id.gstrate AS gstrate, id.gstid AS gstid, "
				+ "vdr.businessname AS businessname, r.roomnumber AS roomnumber, " + "r.status AS roomstatus, "
				+ "r.description AS roomdescription, b.bloid AS bloid, b.blockname AS blockname, "
				+ "b.alias AS blockalias, f.floid AS floid, f.floorname AS floorname, "
				+ "f.alias AS flooralias, rp.rpid AS rpid, rp.roompurpose AS roompurpose,vidt.invdate as vendorinvoicedate, "
				+ "vidt.invno as vendorinvoicenumber,ifa.invoiceno as instinvno,"
				+ "vidt.invdate as vendorinvoicedate from roomshiftingsrlno AS rs "
				+ "left join invitemserialnos as isn on isn.invsnid=rs.invsnid "
				+ "LEFT JOIN allotromsrlnos as ira on ira.arsnid=rs.arsnid "
				+ "LEFT JOIN academicyear AS ay ON ay.acadid = ira.acadid "
				+ "LEFT JOIN departmenttype AS dt ON dt.depid = ira.depid "
				+ "LEFT JOIN quotationregister AS qr ON qr.qureid = ira.qureid "
				+ "LEFT JOIN room AS from_room ON from_room.romid = rs.fromromid "
				+ "LEFT JOIN block AS from_block ON from_block.bloid = from_room.bloid "
				+ "LEFT JOIN floor AS from_floor ON from_floor.floid = from_room.floid "
				+ "LEFT JOIN purposeofroom AS from_purpose ON from_purpose.rpid = from_room.rpid "
				+ "LEFT JOIN room AS to_room ON to_room.romid = rs.toromid "
				+ "LEFT JOIN block AS to_block ON to_block.bloid = to_room.bloid "
				+ "LEFT JOIN floor AS to_floor ON to_floor.floid = to_room.floid "
				+ "LEFT JOIN purposeofroom AS to_purpose ON to_purpose.rpid = to_room.rpid "
				+ "LEFT JOIN genericitem AS gi ON gi.genitemid = ira.genitemid LEFT JOIN invoicedetails AS id "
				+ "ON id.invid = ira.invid AND id.qureid = ira.qureid AND id.genitemid = ira.genitemid "
				+ "LEFT JOIN (SELECT acadid, depid, qureid, genitemid, invid, "
				+ "           GROUP_CONCAT(DISTINCT itemcode ORDER BY itmmdlimgid "
				+ "               SEPARATOR ', ') AS itemcodes, "
				+ "           GROUP_CONCAT(filename ORDER BY itmmdlimgid "
				+ "               SEPARATOR ', ') AS filenames "
				+ "    FROM genitemmodelimages "
				+ "    GROUP BY acadid, depid, qureid, genitemid, invid) AS img "
				+ "ON img.acadid = ira.acadid AND img.depid = ira.depid "
				+ "AND img.qureid = ira.qureid AND img.genitemid = ira.genitemid "
				+ "AND img.invid = ira.invid "
				+ "LEFT JOIN (SELECT vip.invid, vip.qureid, vip.genitemid, GROUP_CONCAT("
				+ " CONCAT(gip.propertyname, ': ', vip.propvalue) "
				+ " ORDER BY vip.gitpid SEPARATOR ', ') AS itemproperties "
				+ "    FROM vdrinvitemproperties AS vip LEFT JOIN genericitemproperties AS gip "
				+ "        ON gip.gitpid = vip.gitpid GROUP BY vip.invid, vip.qureid, vip.genitemid "
				+ ") AS ip ON ip.invid = ira.invid AND ip.qureid = ira.qureid "
				+ "AND ip.genitemid = ira.genitemid LEFT JOIN vendorprofile AS vdr ON vdr.vdrid = id.vdrid "
				+ "LEFT JOIN room AS r ON r.romid = ira.romid LEFT JOIN block AS b ON b.bloid = r.bloid "
				+ "LEFT JOIN floor AS f ON f.floid = r.floid LEFT JOIN purposeofroom AS rp ON rp.rpid = r.rpid "
				+"LEFT JOIN vdrinvinfos as vidt on vidt.invid=id.invid "
				+ "left join invfileattach as ifa on ifa.qureid=qr.qureid");
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
				conditions.add("ira.acadid = ?");
				parameters.add(bb.getAcadid());
			}
			if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
				conditions.add("ira.depid = ?");
				parameters.add(bb.getDepid());
			}
			if (bb.getQureid() != null && !bb.getQureid().isEmpty()){
				conditions.add("ira.qureid = ?");
				parameters.add(bb.getQureid());
			}
			if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
				conditions.add("ira.genitemid = ?");
				parameters.add(bb.getGenitemid());
			}
			if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
				conditions.add("ira.invid = ?");
				parameters.add(bb.getInvid());
			}
			if (bb.getRoomid() != null && !bb.getRoomid().isEmpty()) {
				conditions.add("ira.romid = ?");
				parameters.add(bb.getRoomid());
			}
			if (bb.getRsfsrnoid() != null && !bb.getRsfsrnoid().isEmpty()) {
				conditions.add("rs.rsfsrnoid = ?");
				parameters.add(bb.getRsfsrnoid());
			}
			if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
				conditions.add("vdrid = ?");
				parameters.add(bb.getVdrid());
			}
			if (bb.getStatus()!= null && !bb.getStatus().isEmpty()) {
				conditions.add("ira.status = ?");
				parameters.add(bb.getStatus());
			}
			}
			if (!conditions.isEmpty()) {
				sql.append(" WHERE ").append(String.join(" AND ", conditions));
			}
		try {
			ps = con.prepareStatement(sql.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				RoomAllocationBean current = new RoomAllocationBean();
				current.setArsnid(rs.getString("ira_arsnid"));
				current.setRsfsrnoid(rs.getString("rsfsrnoid"));
				current.setAcadid(rs.getString("ira_acadid"));
				current.setDepid(rs.getString("ira_depid"));
				current.setQureid(rs.getString("ira_qureid"));
				current.setGenitemid(rs.getString("ira_genitemid"));
				current.setInvid(rs.getString("ira_invid"));
				current.setRoomid(rs.getString("ira_romid"));
				current.setDepartmentname(rs.getString("dt.departmentname"));
				current.setAllotedqty(rs.getString("ira_utilisedcount"));
				current.setShiftqty(rs.getString("rs.shiftqty"));
				/*String allocationDate = rs.getString("ira_datevalue");
				if (allocationDate != null) {
				current.setDatevalue(DateConverter.convertDateFormat(allocationDate));
				}*/
				current.setDescription(rs.getString("ira_description"));
				current.setStatus(rs.getString("ira_status"));
				current.setUsername(rs.getString("ira_username"));
				current.setCreatedat(rs.getString("ira_createdat"));
				current.setAcademicyear(rs.getString("academicyear"));
				current.setDepartmentname(rs.getString("departmentname"));
				current.setQuotationno(rs.getString("quotationno"));
				current.setItemname(rs.getString("genitem"));
				current.setItemphoto(rs.getString("photo"));
				current.setVdrid(rs.getString("vdrid"));
				current.setBusinessname(rs.getString("businessname"));
				current.setInvrate(rs.getString("rate"));
				current.setIgstpercentage(rs.getString("igst"));
				current.setHsnid(rs.getString("hsnid"));
				current.setInvqty(rs.getString("quantity"));
				current.setInvunit(rs.getString("unit"));
				current.setInvdiscount(rs.getString("discount"));
				current.setTotalamount(rs.getString("totalamount"));
				current.setGstrate(rs.getString("gstrate"));
				current.setGstid(rs.getString("gstid"));
				current.setRoomnumber(rs.getString("roomnumber"));
				current.setRoomstatus(rs.getString("roomstatus"));
				current.setRoomdescription(rs.getString("roomdescription"));
				current.setBloid(rs.getString("bloid"));
				current.setBlockname(rs.getString("blockname"));
				current.setBlockalias(rs.getString("blockalias"));
				current.setFloid(rs.getString("floid"));
				current.setFloorname(rs.getString("floorname"));
				current.setFlooralias(rs.getString("flooralias"));
				current.setRpid(rs.getString("rpid"));
				current.setRoompurpose(rs.getString("roompurpose"));
				current.setItemproperties(rs.getString("itemproperties"));
				current.setGenitemmodelcode(rs.getString("itemcodes"));
				current.setFilename(rs.getString("filenames"));
				current.setVendorinvoicenumber(rs.getString("vendorinvoicenumber"));
				current.setInstituteinvoicenumber(rs.getString("instinvno"));
				current.setInvoicedate(rs.getString("vendorinvoicedate"));
				current.setGenericitemname(rs.getString("gi.genitem"));
				current.setQuantity(rs.getString("quantity"));
				current.setUnit(rs.getString("unit"));
				current.setGenitemcode(rs.getString("gi.itemcode"));
				//current.setRsftid(rs.getString("rs.rsftid"));
				current.setFromroomid(rs.getString("from_romid"));
				current.setFromroomnumber(rs.getString("from_roomnumber"));
				current.setToroomid(rs.getString("to_romid"));
				current.setToroomnumber(rs.getString("to_roomnumber"));
				current.setFromblockname(rs.getString("from_blockname"));
				current.setFromfloorname(rs.getString("from_floorname"));
				current.setFromroompurpose(rs.getString("from_roompurpose"));
				current.setToblockname(rs.getString("to_blockname"));
				current.setTofloorname(rs.getString("to_floorname"));
				current.setToroompurpose(rs.getString("to_roompurpose"));
				current.setSerialno(rs.getString("isn.serialno"));
				allocations.add(current);
			}
		} catch (SQLException e) {
			log.error("Error retrieving item room allocation details: " + e.getMessage(), e);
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
		return allocations;
	}
	
	public List<RoomAllocationBean> getRoomSpecAllocationCriteriaAppliedDetails(
	        Connection con, RoomAllocationBean bb) {
	    List<RoomAllocationBean> results = new ArrayList<>();
	    results.addAll(getSpecAllocationRows(con, bb));
	    results.addAll(getSpecCustomItemCurrentShiftRows(con, bb));
	    return results;
	}
	
	private List<RoomAllocationBean> getSpecAllocationRows(
	        Connection con, RoomAllocationBean bb) {
			StringBuilder sql = new StringBuilder(
	        "select ira.aspsrlid as aspsrlid, ira.acadid, ira.depid, ira.qureid,vp.businessname, " +
	        "ira.genitemid, ira.invid,ira.invfaid, ira.romid,ira.itspecinvid, ira.allotedqty, ira.shiftqty, " +
	        "ira.datevalue, ira.description, ira.status, ira.username, ira.createdat,ifa.invoiceno, " +
	        "id.unit AS units,isid.invitpropid,f.floorname, b.blockname, ay.academicyear,vif.invno, " +
	        "dt.departmentname, qr.quotationno, gi.genitem, gi.itemcode AS genitemcode, " +
	        "r.roomnumber, rp.roompurpose, ip.itemproperties from allotspecromsrlnos ira " +
	        "left join academicyear ay ON ay.acadid = ira.acadid " +
	        "left join departmenttype dt ON dt.depid = ira.depid " +
	        "LEFT JOIN quotationregister qr ON qr.qureid = ira.qureid " +
	        "left join invfileattach ifa on ifa.qureid=qr.qureid "+
	        "left join vdrinvinfos vif on vif.qureid=qr.qureid "+
	        "LEFT JOIN genericitem gi ON gi.genitemid = ira.genitemid " +
	        "LEFT JOIN invoicedetails id ON id.invid = ira.invid " +
	        "left join vendorprofile vp on vp.vdrid=id.vdrid "+
	        "LEFT JOIN room r ON r.romid = ira.romid " +
	        "LEFT JOIN purposeofroom rp ON rp.rpid = r.rpid " +
	        "LEFT JOIN block b ON b.bloid = r.bloid " +
	        "left join itemspecinvoicedetails isid on isid.itspecinvid=ira.itspecinvid "+
	        "LEFT JOIN floor f ON f.floid = r.floid " +
	        "LEFT JOIN (select vip.invid, vip.qureid, vip.genitemid, " +
	        "  GROUP_CONCAT(CONCAT(gip.propertyname, ': ', vip.propvalue) " +
	        "  ORDER BY vip.gitpid SEPARATOR ', ') AS itemproperties " +
	        "  FROM vdrinvitemproperties vip " +
	        "  LEFT JOIN genericitemproperties gip ON gip.gitpid = vip.gitpid " +
	        "  GROUP BY vip.invid, vip.qureid, vip.genitemid) ip ON ip.invid = ira.invid "+
	        "AND ip.qureid = ira.qureid AND ip.genitemid = ira.genitemid " +
	        "WHERE CAST(COALESCE(NULLIF(TRIM(ira.allotedqty), ''), '0') " +
	        "AS DECIMAL(18,3)) <> " +
	        "CAST(COALESCE(NULLIF(TRIM(ira.shiftqty), ''), '0') AS DECIMAL(18,3))");
	    List<Object> parameters = new ArrayList<>();
	    appendSpecAllocationFilters(sql, parameters, bb);
	    return executeSpecAllocationQuery(con, sql.toString(), parameters, "ALLOCATION");
	}
	
	private void appendSpecAllocationFilters(
	        StringBuilder sql,
	        List<Object> parameters,
	        RoomAllocationBean bb) {
	    if (bb == null) {
	        return;
	    }
	    if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	        sql.append(" AND ira.acadid = ?");
	        parameters.add(bb.getAcadid());
	    }
	    if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	        sql.append(" AND ira.depid = ?");
	        parameters.add(bb.getDepid());
	    }
	    if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	        sql.append(" AND ira.qureid = ?");
	        parameters.add(bb.getQureid());
	    }
	    if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	        sql.append(" AND ira.genitemid = ?");
	        parameters.add(bb.getGenitemid());
	    }
	    if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	        sql.append(" AND ira.invid = ?");
	        parameters.add(bb.getInvid());
	    }
	    if (bb.getRomid() != null && !bb.getRomid().isEmpty()) {
	        sql.append(" AND ira.romid = ?");
	        parameters.add(bb.getRomid());
	    }
	    if (bb.getAspsrlid() != null && !bb.getAspsrlid().isEmpty()) {
	        sql.append(" AND ira.aspsrlid = ?");
	        parameters.add(bb.getAspsrlid());
	    }
	    if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
	        sql.append(" AND ira.status = ?");
	        parameters.add(bb.getStatus());
	    }
	}
	
	private List<RoomAllocationBean> executeSpecAllocationQuery(Connection con,String sql,List<Object> parameters,String rowType) {
	    List<RoomAllocationBean> result = new ArrayList<>();
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                RoomAllocationBean item = new RoomAllocationBean();
	                item.setAspsrlid(rs.getString("aspsrlid"));
	                item.setAcadid(rs.getString("acadid"));
	                item.setDepid(rs.getString("depid"));
	                item.setQureid(rs.getString("qureid"));
	                item.setGenitemid(rs.getString("genitemid"));
	                item.setInvid(rs.getString("invid"));
	                item.setRomid(rs.getString("romid"));
	                item.setAllotedqty(rs.getString("allotedqty"));
	                item.setDescription(rs.getString("description"));
	                item.setStatus(rs.getString("status"));
	                item.setUsername(rs.getString("username"));
	                item.setCreatedat(rs.getString("createdat"));
	                item.setUnit(rs.getString("units"));
	                item.setFloorname(rs.getString("floorname"));
	                item.setBlockname(rs.getString("blockname"));
	                item.setAcademicyear(rs.getString("academicyear"));
	                item.setDepartmentname(rs.getString("departmentname"));
	                item.setQuotationno(rs.getString("quotationno"));
	                item.setGenericitemname(rs.getString("genitem"));
	                item.setGenitemcode(rs.getString("genitemcode"));
	                item.setRoomnumber(rs.getString("roomnumber"));
	                item.setRoompurpose(rs.getString("roompurpose"));
	                item.setItemproperties(rs.getString("itemproperties"));
	                item.setShiftqty(rs.getString("shiftqty"));
	                item.setInstiinvceno(rs.getString("ifa.invoiceno"));
	                item.setBusinessname(rs.getString("businessname"));
	                item.setInvoiceno(rs.getString("vif.invno"));
	                /*String dateValue = rs.getString("datevalue");
	                if (dateValue != null) {
	                    item.setDatevalue(DateConverter.convertDateFormat(dateValue));
	                }*/
	                result.add(item);
	            }
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving allocation rows", e);
	    }
	    return result;
	}
	
	public List<RoomAllocationBean> getSpecRoomAllocationDetails(Connection con, RoomAllocationBean bb) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<RoomAllocationBean> allocations = new ArrayList<>();
		StringBuilder sql = new StringBuilder("SELECT ira.aspsrlid AS ira_aspsrlid,dt.departmentname,gi.genitem, "
				+ "ip.itemproperties AS itemproperties, ira.acadid AS ira_acadid,ira.depid AS ira_depid,ira.itspecinvid, "
				+ "ira.qureid AS ira_qureid, ira.genitemid AS ira_genitemid, ira.invid AS ira_invid, "
				+ "ira.romid AS ira_romid, ira.allotedqty AS ira_allotedqty,ira.shiftqty as ira_shiftqty,ira.datevalue AS ira_datevalue, "
				+ "ira.description AS ira_description, ira.status AS ira_status, "
				+ "ira.username AS ira_username, ira.createdat AS ira_createdat, "
				+ "img.itemcodes AS itemcodes, img.filenames AS filenames, "
				+ "ay.academicyear AS academicyear, dt.departmentname AS departmentname, "
				+ "qr.quotationno AS quotationno, gi.genitem AS genitem, gi.photo AS photo,gi.itemcode, "
				+ "id.vdrid AS vdrid, id.rate AS rate, id.igst AS igst, id.hsnid AS hsnid, "
				+ "id.quantity AS quantity, id.unit AS unit, id.discount AS discount, "
				+ "id.totalamount AS totalamount, id.gstrate AS gstrate, id.gstid AS gstid, "
				+ "vdr.businessname AS businessname, r.roomnumber AS roomnumber, " + "r.status AS roomstatus, "
				+ "r.description AS roomdescription, b.bloid AS bloid, b.blockname AS blockname, "
				+ "b.alias AS blockalias, f.floid AS floid, f.floorname AS floorname, "
				+ "f.alias AS flooralias, rp.rpid AS rpid, rp.roompurpose AS roompurpose,vidt.invdate as vendorinvoicedate, "
				+ "vidt.invno as vendorinvoicenumber,ifa.invoiceno as instinvno,"
				+ "vidt.invdate as vendorinvoicedate from allotspecromsrlnos AS ira "
				+ "LEFT JOIN academicyear AS ay ON ay.acadid = ira.acadid "
				+ "LEFT JOIN departmenttype AS dt ON dt.depid = ira.depid "
				+ "LEFT JOIN quotationregister AS qr ON qr.qureid = ira.qureid "
				+ "LEFT JOIN genericitem AS gi ON gi.genitemid = ira.genitemid LEFT JOIN invoicedetails AS id "
				+ "ON id.invid = ira.invid AND id.qureid = ira.qureid AND id.genitemid = ira.genitemid "
				+ "LEFT JOIN (SELECT acadid, depid, qureid, genitemid, invid, "
				+ "           GROUP_CONCAT(DISTINCT itemcode ORDER BY itmmdlimgid "
				+ "               SEPARATOR ', ') AS itemcodes, "
				+ "           GROUP_CONCAT(filename ORDER BY itmmdlimgid "
				+ "               SEPARATOR ', ') AS filenames "
				+ "    FROM genitemmodelimages "
				+ "    GROUP BY acadid, depid, qureid, genitemid, invid) AS img "
				+ "ON img.acadid = ira.acadid AND img.depid = ira.depid "
				+ "AND img.qureid = ira.qureid AND img.genitemid = ira.genitemid "
				+ "AND img.invid = ira.invid "
				+ "LEFT JOIN (SELECT vip.invid, vip.qureid, vip.genitemid, GROUP_CONCAT("
				+ " CONCAT(gip.propertyname, ': ', vip.propvalue) "
				+ " ORDER BY vip.gitpid SEPARATOR ', ') AS itemproperties "
				+ "    FROM vdrinvitemproperties AS vip LEFT JOIN genericitemproperties AS gip "
				+ "        ON gip.gitpid = vip.gitpid GROUP BY vip.invid, vip.qureid, vip.genitemid "
				+ ") AS ip ON ip.invid = ira.invid AND ip.qureid = ira.qureid "
				+ "AND ip.genitemid = ira.genitemid LEFT JOIN vendorprofile AS vdr ON vdr.vdrid = id.vdrid "
				+ "LEFT JOIN room AS r ON r.romid = ira.romid LEFT JOIN block AS b ON b.bloid = r.bloid "
				+ "LEFT JOIN floor AS f ON f.floid = r.floid LEFT JOIN purposeofroom AS rp ON rp.rpid = r.rpid "
				+"LEFT JOIN vdrinvinfos as vidt on vidt.invid=id.invid "
				+ "left join invfileattach as ifa on ifa.qureid=qr.qureid");
		
		List<String> conditions = new ArrayList<>();
		List<Object> parameters = new ArrayList<>();
		if (bb != null) {
			if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
				conditions.add("ira.acadid = ?");
				parameters.add(bb.getAcadid());
			}
			if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
				conditions.add("ira.depid = ?");
				parameters.add(bb.getDepid());
			}
			if (bb.getQureid() != null && !bb.getQureid().isEmpty()){
				conditions.add("ira.qureid = ?");
				parameters.add(bb.getQureid());
			}
			if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
				conditions.add("ira.genitemid = ?");
				parameters.add(bb.getGenitemid());
			}
			if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
				conditions.add("ira.invid = ?");
				parameters.add(bb.getInvid());
			}
			if (bb.getRoomid() != null && !bb.getRoomid().isEmpty()) {
				conditions.add("ira.romid = ?");
				parameters.add(bb.getRoomid());
			}
			if (bb.getAspsrlid() != null && !bb.getAspsrlid().isEmpty()) {
				conditions.add("ira.aspsrlid = ?");
				parameters.add(bb.getAspsrlid());
			}
			if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
				conditions.add("vdrid = ?");
				parameters.add(bb.getVdrid());
			}
			if (bb.getStatus()!= null && !bb.getStatus().isEmpty()) {
				conditions.add("ira.status = ?");
				parameters.add(bb.getStatus());
			}
		}
			if (!conditions.isEmpty()) {
				sql.append(" WHERE ").append(String.join(" AND ", conditions));
			}
		try {
			ps = con.prepareStatement(sql.toString());
			for (int i = 0; i < parameters.size(); i++) {
				ps.setObject(i + 1, parameters.get(i));
			}
			rs = ps.executeQuery();
			while (rs.next()) {
				RoomAllocationBean current = new RoomAllocationBean();
				current.setAspsrlid(rs.getString("ira_aspsrlid"));
				current.setAcadid(rs.getString("ira_acadid"));
				current.setDepid(rs.getString("ira_depid"));
				current.setQureid(rs.getString("ira_qureid"));
				current.setGenitemid(rs.getString("ira_genitemid"));
				current.setInvid(rs.getString("ira_invid"));
				current.setRoomid(rs.getString("ira_romid"));
				current.setDepartmentname(rs.getString("dt.departmentname"));
				current.setAllotedqty(rs.getString("ira_allotedqty"));
				String allocationDate = rs.getString("ira_datevalue");
				if (allocationDate != null) {
					current.setDatevalue(DateConverter.convertDateFormat(allocationDate));
				}
				current.setDescription(rs.getString("ira_description"));
				current.setStatus(rs.getString("ira_status"));
				current.setUsername(rs.getString("ira_username"));
				current.setCreatedat(rs.getString("ira_createdat"));
				current.setAcademicyear(rs.getString("academicyear"));
				current.setDepartmentname(rs.getString("departmentname"));
				current.setQuotationno(rs.getString("quotationno"));
				current.setItemname(rs.getString("genitem"));
				current.setItemphoto(rs.getString("photo"));
				current.setVdrid(rs.getString("vdrid"));
				current.setBusinessname(rs.getString("businessname"));
				current.setInvrate(rs.getString("rate"));
				current.setIgstpercentage(rs.getString("igst"));
				current.setHsnid(rs.getString("hsnid"));
				current.setInvqty(rs.getString("quantity"));
				current.setInvunit(rs.getString("unit"));
				current.setInvdiscount(rs.getString("discount"));
				current.setTotalamount(rs.getString("totalamount"));
				current.setGstrate(rs.getString("gstrate"));
				current.setGstid(rs.getString("gstid"));
				current.setRoomnumber(rs.getString("roomnumber"));
				current.setRoomstatus(rs.getString("roomstatus"));
				current.setRoomdescription(rs.getString("roomdescription"));
				current.setBloid(rs.getString("bloid"));
				current.setBlockname(rs.getString("blockname"));
				current.setBlockalias(rs.getString("blockalias"));
				current.setFloid(rs.getString("floid"));
				current.setFloorname(rs.getString("floorname"));
				current.setFlooralias(rs.getString("flooralias"));
				current.setRpid(rs.getString("rpid"));
				current.setRoompurpose(rs.getString("roompurpose"));
				current.setItemproperties(rs.getString("itemproperties"));
				current.setGenitemmodelcode(rs.getString("itemcodes"));
				current.setFilename(rs.getString("filenames"));
				current.setVendorinvoicenumber(rs.getString("vendorinvoicenumber"));
				current.setInstituteinvoicenumber(rs.getString("instinvno"));
				current.setInvoicedate(rs.getString("vendorinvoicedate"));
				current.setGenericitemname(rs.getString("gi.genitem"));
				current.setQuantity(rs.getString("quantity"));
				current.setUnit(rs.getString("unit"));
				current.setGenitemcode(rs.getString("gi.itemcode"));
				allocations.add(current);
			}
		} catch (SQLException e) {
			log.error("Error retrieving item room allocation details: " + e.getMessage(), e);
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
		return allocations;
	}
	
	private List<RoomAllocationBean> getSpecCustomItemCurrentShiftRows(
	Connection con, RoomAllocationBean bb) {
    StringBuilder sql = new StringBuilder(
	        "SELECT rs.sitrsid,rs.aspsrlid,rs.acadid,rs.depid,rs.qureid,rs.genitemid,rs.invid, "
	       // + "ira.acadid, ira.depid, ira.qureid, " +
	       // "ira.genitemid, ira.invid, "
	        + "rs.fromromid AS romid,rs.itspecinvid,vp.businessname,ifa.invoiceno, "
	       // + "ira.allotedqty,ira.shiftqty AS allocationshiftqty, "
	        + "rs.shiftqty AS roomshiftqty,vii.invno, " +
	        "rs.fromromid, rs.toromid, rs.datevalue AS shiftdate, " +
	        "rs.description AS shiftdescription, rs.status, " +
	        "id.unit AS units, f.floorname, b.blockname, ay.academicyear, " +
	        "dt.departmentname, qr.quotationno, gi.genitem, " +
	        "gi.itemcode AS genitemcode, r.roomnumber, rp.roompurpose, " +
	        "ip.itemproperties FROM specitemroomshifting rs " +
	        //"left JOIN itemroomallocation ira ON ira.grialid = rs.grialid " +
	        "LEFT JOIN academicyear ay ON ay.acadid = rs.acadid " +
	        "LEFT JOIN departmenttype dt ON dt.depid = rs.depid " +
	        "LEFT JOIN quotationregister qr ON qr.qureid = rs.qureid " +
	        "left join vendorprofile vp on vp.qureid=rs.qureid "+
	        "left join vdrinvinfos vii on vii.qureid=rs.qureid "+
	        "LEFT JOIN genericitem gi ON gi.genitemid = rs.genitemid " +
	        "LEFT JOIN invoicedetails id ON id.invid = rs.invid " +
	        "left join invfileattach ifa on ifa.qureid=qr.qureid "+
	        "LEFT JOIN room r ON r.romid = rs.fromromid " +
	        "LEFT JOIN purposeofroom rp ON rp.rpid = r.rpid " +
	        "LEFT JOIN block b ON b.bloid = r.bloid " +
	        "LEFT JOIN floor f ON f.floid = r.floid " +
	        "LEFT JOIN (SELECT vip.invid, vip.qureid, vip.genitemid, " +
	        "  GROUP_CONCAT(CONCAT(gip.propertyname, ': ', vip.propvalue) " +
	        "  ORDER BY vip.gitpid SEPARATOR ', ') AS itemproperties " +
	        "  FROM vdrinvitemproperties vip " +
	        "  LEFT JOIN genericitemproperties gip ON gip.gitpid = vip.gitpid " +
	        "  GROUP BY vip.invid, vip.qureid, vip.genitemid " +
	        ") ip ON ip.invid = rs.invid AND ip.qureid = rs.qureid " +
	        "AND ip.genitemid = rs.genitemid " +
    		"WHERE rs.status = 'current' and rs.toromid=?");
	    List<Object> parameters = new ArrayList<>();
	    parameters.add(bb.getRomid());
	    appendShiftFilters(sql, parameters, bb);
	    return executeSpecShiftQuery(con, sql.toString(), parameters, "SHIFT");
	}
	
	private List<RoomAllocationBean> executeSpecShiftQuery(
	        Connection con,
	        String sql,
	        List<Object> parameters,
	        String rowType) {
	    List<RoomAllocationBean> result = new ArrayList<>();
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                RoomAllocationBean item = new RoomAllocationBean();
	                // Master allocation fields
	               // item.setGrialid(rs.getString("grialid"));
	                item.setSitrsid(rs.getString("sitrsid"));
	                item.setAcadid(rs.getString("acadid"));
	                item.setDepid(rs.getString("depid"));
	                item.setQureid(rs.getString("qureid"));
	                item.setGenitemid(rs.getString("genitemid"));
	                item.setInvid(rs.getString("invid"));
	                item.setRomid(rs.getString("romid"));
	                item.setGenericitemname(rs.getString("genitem"));
	                item.setUnit(rs.getString("units"));
	                item.setFloorname(rs.getString("floorname"));
	                item.setBlockname(rs.getString("blockname"));
	                item.setAcademicyear(rs.getString("academicyear"));
	                item.setDepartmentname(rs.getString("departmentname"));
	                item.setQuotationno(rs.getString("quotationno"));
	                item.setGenitemcode(rs.getString("genitemcode"));
	                item.setRoomnumber(rs.getString("roomnumber"));
	                item.setRoompurpose(rs.getString("roompurpose"));
	                item.setItemproperties(rs.getString("itemproperties"));
	                item.setInstiinvceno(rs.getString("ifa.invoiceno"));
	                item.setInvoiceno(rs.getString("vii.invno"));
	                // Current room shift fields
	                // item.setAspsrlid(rs.getString("aspsrlid"));
	                item.setFromromid(rs.getString("fromromid"));
	                item.setToromid(rs.getString("toromid"));
	                item.setShiftqty(rs.getString("roomshiftqty"));
	                item.setStatus(rs.getString("status"));
	                item.setDescription(rs.getString("shiftdescription"));
	                item.setBusinessname(rs.getString("businessname"));
	                String shiftDate = rs.getString("shiftdate");
	                if (shiftDate != null) {
	                item.setDatevalue(DateConverter.convertDateFormat(shiftDate));
	                }
	                result.add(item);
	            }
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving current room shift rows", e);
	    }

	    return result;
	}
	
	private void rollbackQuietly(Connection con) {
	    try {
	        con.rollback();
	    } catch (SQLException e) {
	        log.error("Rollback failed", e);
	    }
	}	
	
	public List<RoomAllocationBean> getRoomSpecAllotSrlNoCriteriaAppDetls(
	        Connection con, RoomAllocationBean bb) {
	    List<RoomAllocationBean> results = new ArrayList<>();
	    results.addAll(getSpecSrlnoAllotRows(con, bb));
	    results.addAll(getSpecSrlnoItemCurShiftRows(con, bb));
	    return results;
	}
	
	private List<RoomAllocationBean> getSpecSrlnoAllotRows(Connection con, RoomAllocationBean bb) {
		 StringBuilder sql = new StringBuilder("SELECT ira.agenitmspsrlid, " +
			        "ira.acadid,ira.depid, ira.qureid,ira.genitemid, " +
			        "ira.invid, ira.invfaid,ira.romid, ira.itspecinvid, " +
			        "ira.invpropsnid, ira.utilisedcount, ira.username, " +
			        "ira.description,ira.status,ira.createdat, " +
			        "ira.shiftqty,psrno.serialno, concat(gip.propertyname, ': ', vip.propvalue) AS itemproperties, "+
			        "id.unit AS units,isid.invitpropid,f.floorname, " +
			        "b.blockname,ay.academicyear, dt.departmentname, " +
			        "qr.quotationno, gi.genitem, gi.itemcode AS genitemcode, " +
			        "r.roomnumber, rp.roompurpose from allotgenitemspecromsrlnos ira " +
			        // "LEFT JOIN specitmsrlromshifting rs " +
			        // "ON rs.agenitmspsrlid = ira.agenitmspsrlid " +
			        "LEFT JOIN invitemspecserialnos psrno ON psrno.invpropsnid = ira.invpropsnid " +
			        "LEFT JOIN academicyear ay ON ay.acadid = ira.acadid " +
			        "LEFT JOIN departmenttype dt ON dt.depid = ira.depid " +
			        "LEFT JOIN quotationregister qr ON qr.qureid = ira.qureid " +
			        "LEFT JOIN genericitem gi ON gi.genitemid = ira.genitemid " +
			        "LEFT JOIN invoicedetails id ON id.invid = ira.invid " +
			        "LEFT JOIN room r ON r.romid = ira.romid " +
			        "LEFT JOIN purposeofroom rp ON rp.rpid = r.rpid " +
			        "LEFT JOIN block b ON b.bloid = r.bloid " +
			        "LEFT JOIN itemspecinvoicedetails isid ON isid.itspecinvid = ira.itspecinvid " +
			        "LEFT JOIN floor f ON f.floid = r.floid " +
			        /* "LEFT JOIN ( " +
			        "   SELECT vip.invid, vip.qureid, vip.genitemid, " +
			        "   GROUP_CONCAT(CONCAT(gip.propertyname, ': ', vip.propvalue) " +
			        "   ORDER BY vip.gitpid SEPARATOR ', ') AS itemproperties " +
			        "   FROM vdrinvitemproperties vip " +
			        "   LEFT JOIN genericitemproperties gip " +
			        "   ON gip.gitpid = vip.gitpid " +
			        "   GROUP BY vip.invid, vip.qureid, vip.genitemid " +
			        ") ip ON ip.invid = ira.invid " +
			        "AND ip.qureid = ira.qureid " +
			        "AND ip.genitemid = ira.genitemid " +*/
			        "LEFT JOIN vdrinvitemproperties vip ON vip.invitpropid = psrno.invitpropid " +
			        "LEFT JOIN genericitemproperties gip ON gip.gitpid = vip.gitpid "+
			        "WHERE CAST(COALESCE(NULLIF(TRIM(ira.utilisedcount), ''), '0') " +
			        "AS DECIMAL(18,3)) <> " +
			        "CAST(COALESCE(NULLIF(TRIM(ira.shiftqty), ''), '0') " +
			        "AS DECIMAL(18,3)) ");
	    List<Object> parameters = new ArrayList<>();
	    appendSpecAllotFilters(sql, parameters, bb);
	    return executeSpecAllotQuery(con, sql.toString(), parameters, "ALLOCATION");
	}
	
	private List<RoomAllocationBean> getSpecSrlnoItemCurShiftRows(
			Connection con, RoomAllocationBean bb) {
		    StringBuilder sql = new StringBuilder(
			        "SELECT rs.sitrsrid,rs.agenitmspsrlid,rs.acadid,rs.depid,rs.qureid,rs.genitemid,rs.invid, "
			       // + "ira.acadid, ira.depid, ira.qureid, " +
			       // "ira.genitemid, ira.invid, "
			        + "rs.fromromid AS romid,ira.genitemid,"//rs.itspecinvid, "
			        + "ira.utilisedcount,ira.shiftqty AS allocationshiftqty, "
			        +" CONCAT(gip.propertyname, ': ', vip.propvalue) AS itemproperties, "+
			         "rs.shiftqty AS roomshiftqty, " +
			        "rs.fromromid, rs.toromid, rs.datevalue AS shiftdate, " +
			        "rs.description AS shiftdescription, rs.status, " +
			        "id.unit AS units, f.floorname, b.blockname, ay.academicyear, " +
			        "dt.departmentname, qr.quotationno, gi.genitem, " +
			        "gi.itemcode AS genitemcode, r.roomnumber, rp.roompurpose,iss.serialno " +
			        " FROM specitmsrlromshifting rs " +
			        "left JOIN allotgenitemspecromsrlnos ira ON ira.agenitmspsrlid = rs.agenitmspsrlid " +
			        "LEFT JOIN academicyear ay ON ay.acadid = rs.acadid " +
			        "LEFT JOIN departmenttype dt ON dt.depid = rs.depid " +
			        "LEFT JOIN quotationregister qr ON qr.qureid = rs.qureid " +
			        "LEFT JOIN genericitem gi ON gi.genitemid = rs.genitemid " +
			        "LEFT JOIN invoicedetails id ON id.invid = rs.invid " +
			        "LEFT JOIN room r ON r.romid = rs.fromromid " +
			        "LEFT JOIN purposeofroom rp ON rp.rpid = r.rpid " +
			        "LEFT JOIN block b ON b.bloid = r.bloid " +
			        "LEFT JOIN floor f ON f.floid = r.floid " +
			        //"LEFT JOIN invitemspecserialnos iss ON iss.invpropsnid = rs.invpropsnid " +
			        "LEFT JOIN invitemspecserialnos iss ON iss.invpropsnid = ira.invpropsnid " +
			        "LEFT JOIN vdrinvitemproperties vip ON vip.invitpropid = iss.invitpropid " +
			        "LEFT JOIN genericitemproperties gip ON gip.gitpid = vip.gitpid "+

			        /*"LEFT JOIN (SELECT vip.invid, vip.qureid, vip.genitemid, " +
			        " GROUP_CONCAT(CONCAT(gip.propertyname, ': ', vip.propvalue) " +
			        " ORDER BY vip.gitpid SEPARATOR ', ') AS itemproperties " +
			        " FROM vdrinvitemproperties vip " +
			        " LEFT JOIN genericitemproperties gip ON gip.gitpid = vip.gitpid " +
			        " GROUP BY vip.invid, vip.qureid, vip.genitemid " +
			        ") ip ON ip.invid = rs.invid AND ip.qureid = rs.qureid " +
			        "AND ip.genitemid = rs.genitemid "*/
			        "WHERE rs.status = 'current' and rs.toromid=?");
			    List<Object> parameters = new ArrayList<>();
			    parameters.add(bb.getRomid());
			    appendShiftsrlnoFilters(sql, parameters, bb);
			    return executeSpecSrlnoShiftQuery(con, sql.toString(), parameters, "SHIFT");
			}	
	
	private void appendSpecAllotFilters(StringBuilder sql,List<Object> parameters,RoomAllocationBean bb) {
	    if (bb == null) {
	        return;
	    }
	    if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	        sql.append(" AND ira.acadid = ?");
	        parameters.add(bb.getAcadid());
	    }
	    if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	        sql.append(" AND ira.depid = ?");
	        parameters.add(bb.getDepid());
	    }
	    if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	        sql.append(" AND ira.qureid = ?");
	        parameters.add(bb.getQureid());
	    }
	    if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	        sql.append(" AND ira.genitemid = ?");
	        parameters.add(bb.getGenitemid());
	    }
	    if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	        sql.append(" AND ira.invid = ?");
	        parameters.add(bb.getInvid());
	    }
	    if (bb.getRomid() != null && !bb.getRomid().isEmpty()) {
	        sql.append(" AND ira.romid = ?");
	        parameters.add(bb.getRomid());
	    }
	    if (bb.getAgenitmspsrlid() != null && !bb.getAgenitmspsrlid().isEmpty()) {
	        sql.append(" AND ira.agenitmspsrlid = ?");
	        parameters.add(bb.getAgenitmspsrlid());
	    }
	    if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
	        sql.append(" AND ira.status = ?");
	        parameters.add(bb.getStatus());
	    }
	}
	
	private List<RoomAllocationBean> executeSpecAllotQuery(Connection con,String sql,List<Object> parameters,String rowType) {
	    List<RoomAllocationBean> result = new ArrayList<>();
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                RoomAllocationBean item = new RoomAllocationBean();
	                item.setAgenitmspsrlid(rs.getString("agenitmspsrlid"));
	                item.setAcadid(rs.getString("acadid"));
	                item.setDepid(rs.getString("depid"));
	                item.setQureid(rs.getString("qureid"));
	                item.setGenitemid(rs.getString("genitemid"));
	                item.setInvid(rs.getString("invid"));
	                item.setRomid(rs.getString("romid"));
	                item.setAllotedqty(rs.getString("utilisedcount"));
	                item.setDescription(rs.getString("description"));
	                item.setStatus(rs.getString("status"));
	                item.setUsername(rs.getString("username"));
	                item.setCreatedat(rs.getString("createdat"));
	                item.setUnit(rs.getString("units"));
	                item.setFloorname(rs.getString("floorname"));
	                item.setBlockname(rs.getString("blockname"));
	                item.setAcademicyear(rs.getString("academicyear"));
	                item.setDepartmentname(rs.getString("departmentname"));
	                item.setQuotationno(rs.getString("quotationno"));
	                item.setGenericitemname(rs.getString("genitem"));
	                item.setGenitemcode(rs.getString("genitemcode"));
	                item.setRoomnumber(rs.getString("roomnumber"));
	                item.setRoompurpose(rs.getString("roompurpose"));
	                item.setItemproperties(rs.getString("itemproperties"));
	                item.setShiftqty(rs.getString("shiftqty"));
	                item.setSerialno(rs.getString("serialno"));
	                result.add(item);
	            }
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving allocation rows", e);
	    }
	    return result;
	}
	
	private void appendShiftsrlnoFilters(StringBuilder sql,
	        List<Object> parameters,
	        RoomAllocationBean bb) {
	    if (bb == null) {
	        return;
	    }
	    if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	        sql.append(" AND rs.acadid = ?");
	        parameters.add(bb.getAcadid());
	    }
	    if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	        sql.append(" AND rs.depid = ?");
	        parameters.add(bb.getDepid());
	    }
	    if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	        sql.append(" AND rs.qureid = ?");
	        parameters.add(bb.getQureid());
	    }
	    if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	        sql.append(" AND rs.genitemid = ?");
	        parameters.add(bb.getGenitemid());
	    }
	    if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	        sql.append(" AND rs.invid = ?");
	        parameters.add(bb.getInvid());
	    }
	    
	    if (bb.getSitrsrid() != null && !bb.getSitrsrid().isEmpty()) {
	        sql.append(" AND rs.getSitrsrid = ?");
	        parameters.add(bb.getInvid());
	    }
	    }
	
	private List<RoomAllocationBean> executeSpecSrlnoShiftQuery(Connection con,
	        String sql,List<Object> parameters,String rowType) {
	    List<RoomAllocationBean> result = new ArrayList<>();
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                RoomAllocationBean item = new RoomAllocationBean();
	                item.setSitrsrid(rs.getString("sitrsrid"));
	                item.setAgenitmspsrlid(rs.getString("agenitmspsrlid"));
	                item.setAcadid(rs.getString("acadid"));
	                item.setDepid(rs.getString("depid"));
	                item.setQureid(rs.getString("qureid"));
	                item.setGenitemid(rs.getString("genitemid"));
	                item.setInvid(rs.getString("invid"));
	                item.setRomid(rs.getString("romid"));
	                item.setAllotedqty(rs.getString("utilisedcount"));
	                item.setGenericitemname(rs.getString("genitem"));
	                item.setUnit(rs.getString("units"));
	                item.setFloorname(rs.getString("floorname"));
	                item.setBlockname(rs.getString("blockname"));
	                item.setAcademicyear(rs.getString("academicyear"));
	                item.setDepartmentname(rs.getString("departmentname"));
	                item.setQuotationno(rs.getString("quotationno"));
	                item.setGenitemcode(rs.getString("genitemcode"));
	                item.setRoomnumber(rs.getString("roomnumber"));
	                item.setRoompurpose(rs.getString("roompurpose"));
	                item.setItemproperties(rs.getString("itemproperties"));
	                item.setFromromid(rs.getString("fromromid"));
	                item.setToromid(rs.getString("toromid"));
	                item.setShiftqty(rs.getString("roomshiftqty"));
	                item.setStatus(rs.getString("status"));
	                item.setDescription(rs.getString("shiftdescription"));
	                item.setSerialno(rs.getString("serialno"));
	                String shiftDate = rs.getString("shiftdate");
	                if (shiftDate != null) {
	                    item.setDatevalue(DateConverter.convertDateFormat(shiftDate));
	                }
	                result.add(item);
	            }
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving current room shift rows", e);
	    }
	    return result;
	}

	public List<RoomAllocationBean> getRoomSpecItemSrlnoShiftAgain(Connection con, RoomAllocationBean bb) {
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    List<RoomAllocationBean> allocations = new ArrayList<>();
	    StringBuilder sql = new StringBuilder(
	        "SELECT rs.sitrsrid,iss.serialno AS serialno, "+
	        "rs.agenitmspsrlid AS rs_agenitmspsrlid, " +
	        "rs.acadid AS rs_acadid, " +
	        "rs.depid AS rs_depid, " +
	        "rs.qureid AS rs_qureid, " +
	        "rs.genitemid AS rs_genitemid, " +
	        "rs.invid AS rs_invid, " +
	        "rs.shiftqty AS rs_shiftqty, " +
	        "rs.datevalue AS rs_datevalue, " +
	        "rs.filename AS rs_filename, " +
	        "rs.description AS rs_description, " +
	        "rs.username AS rs_username, " +
	        "rs.status AS rs_status, " +
	        "rs.createdat AS rs_createdat, " +
	        "ira.utilisedcount AS ira_utilisedcount, " +
	        "ira.shiftqty AS ira_shiftqty, " +
	        "ira.invpropsnid, " +
	        "ira.itspecinvid, CASE WHEN CAST(COALESCE(NULLIF(TRIM(ira.utilisedcount), ''), '0') AS DECIMAL(18,3)) " +
	        "= CAST(COALESCE(NULLIF(TRIM(ira.shiftqty), ''), '0') AS DECIMAL(18,3)) " +
	        "THEN rs.sitrsrid " +
	        "ELSE ira.agenitmspsrlid " +
	        "END AS displayid, " +
	        "ay.academicyear, " +
	        "dt.departmentname, " +
	        "qr.quotationno, " +
	        "gi.genitem, " +
	        "gi.photo, " +
	        "gi.itemcode, " +
	        "id.vdrid, " +
	        "id.rate, " +
	        "id.igst, " +
	        "id.hsnid, " +
	        "id.quantity, " +
	        "id.unit, " +
	        "id.discount, " +
	        "id.totalamount, " +
	        "id.gstrate, " +
	        "id.gstid, " +
	        "ip.itemproperties, " +
	        "from_room.romid AS from_romid, " +
	        "from_room.roomnumber AS from_roomnumber, " +
	        "from_room.status AS from_roomstatus, " +
	        "from_block.blockname AS from_blockname, " +
	        "from_floor.floorname AS from_floorname, " +
	        "from_purpose.roompurpose AS from_roompurpose, " +
	        "to_room.romid AS to_romid, " +
	        "to_room.roomnumber AS to_roomnumber, " +
	        "to_room.status AS to_roomstatus, " +
	        "to_block.blockname AS to_blockname, " +
	        "to_floor.floorname AS to_floorname, " +
	        "to_purpose.roompurpose AS to_roompurpose, " +
	        "r.roomnumber, " +
	        "r.status AS roomstatus, " +
	        "r.description AS roomdescription, " +
	        "b.bloid, " +
	        "b.blockname, " +
	        "b.alias AS blockalias, " +
	        "f.floid, " +
	        "f.floorname, " +
	        "f.alias AS flooralias, " +
	        "rp.rpid, " +
	        "rp.roompurpose, " +
	        "vdr.businessname, " +
	        "vidt.invdate AS vendorinvoicedate, " +
	        "vidt.invno AS vendorinvoicenumber, " +
	        "ifa.invoiceno AS instinvno " +
	        "FROM specitmsrlromshifting rs " +
	        "LEFT JOIN allotgenitemspecromsrlnos ira " +
	        "ON ira.agenitmspsrlid = rs.agenitmspsrlid " +
	        "LEFT JOIN invitemspecserialnos iss " +
			"ON iss.invpropsnid = ira.invpropsnid " +
			"LEFT JOIN academicyear ay ON ay.acadid = rs.acadid " +
	        "LEFT JOIN departmenttype dt ON dt.depid = rs.depid " +
	        "LEFT JOIN quotationregister qr ON qr.qureid = rs.qureid " +
	        "LEFT JOIN genericitem gi ON gi.genitemid = rs.genitemid " +
	        "LEFT JOIN invoicedetails id " +
	        "ON id.invid = rs.invid " +
	        "LEFT JOIN (SELECT vip.invitpropid, " +
	        "GROUP_CONCAT(CONCAT(gip.propertyname, ': ', vip.propvalue) " +
	        "ORDER BY vip.gitpid SEPARATOR ', ') AS itemproperties " +
	        "FROM vdrinvitemproperties vip " +
	        "LEFT JOIN genericitemproperties gip ON gip.gitpid = vip.gitpid " +
	        "GROUP BY vip.invitpropid ) ip ON ip.invitpropid = ( " +
	        "SELECT iss.invitpropid FROM invitemspecserialnos iss " +
	        "WHERE iss.invpropsnid = ira.invpropsnid ) " +
	        "LEFT JOIN vendorprofile vdr ON vdr.vdrid = id.vdrid " +
	        "LEFT JOIN room from_room ON from_room.romid = rs.fromromid " +
	        "LEFT JOIN block from_block ON from_block.bloid = from_room.bloid " +
	        "LEFT JOIN floor from_floor ON from_floor.floid = from_room.floid " +
	        "LEFT JOIN purposeofroom from_purpose ON from_purpose.rpid = from_room.rpid " +
	        "LEFT JOIN room to_room ON to_room.romid = rs.toromid " +
	        "LEFT JOIN block to_block ON to_block.bloid = to_room.bloid " +
	        "LEFT JOIN floor to_floor ON to_floor.floid = to_room.floid " +
	        "LEFT JOIN purposeofroom to_purpose ON to_purpose.rpid = to_room.rpid " +
	        "LEFT JOIN room r ON r.romid = ira.romid " +
	        "LEFT JOIN block b ON b.bloid = r.bloid " +
	        "LEFT JOIN floor f ON f.floid = r.floid " +
	        "LEFT JOIN purposeofroom rp ON rp.rpid = r.rpid " +
	        "LEFT JOIN vdrinvinfos vidt ON vidt.invid = id.invid " +
	        "LEFT JOIN invfileattach ifa ON ifa.qureid = qr.qureid ");
	    List<String> conditions = new ArrayList<>();
	    List<Object> parameters = new ArrayList<>();
	    if (bb != null) {
	        if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
	            conditions.add("rs.acadid = ?");
	            parameters.add(bb.getAcadid());
	        }
	        if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
	            conditions.add("rs.depid = ?");
	            parameters.add(bb.getDepid());
	        }
	        if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
	            conditions.add("rs.qureid = ?");
	            parameters.add(bb.getQureid());
	        }
	        if (bb.getGenitemid() != null && !bb.getGenitemid().isEmpty()) {
	            conditions.add("rs.genitemid = ?");
	            parameters.add(bb.getGenitemid());
	        }
	        if (bb.getInvid() != null && !bb.getInvid().isEmpty()) {
	            conditions.add("rs.invid = ?");
	            parameters.add(bb.getInvid());
	        }
	        if (bb.getRoomid() != null && !bb.getRoomid().isEmpty()) {
	            conditions.add("rs.fromromid = ?");
	            parameters.add(bb.getRoomid());
	        }
	        if (bb.getSitrsrid() != null && !bb.getSitrsrid().isEmpty()) {
	            conditions.add("rs.sitrsrid = ?");
	            parameters.add(bb.getSitrsrid());
	        }
	        if (bb.getAgenitmspsrlid() != null &&
	                !bb.getAgenitmspsrlid().isEmpty()) {
	            conditions.add("rs.agenitmspsrlid = ?");
	            parameters.add(bb.getAgenitmspsrlid());
	        }
	        if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
	            conditions.add("rs.status = ?");
	            parameters.add(bb.getStatus());
	        }
	    }
	    if (!conditions.isEmpty()) {
	        sql.append(" WHERE ").append(String.join(" AND ", conditions));
	    }
	    try {
	        ps = con.prepareStatement(sql.toString());
	        for (int i = 0; i < parameters.size(); i++) {
	            ps.setObject(i + 1, parameters.get(i));
	        }
	        rs = ps.executeQuery();
	        while (rs.next()) {
	            RoomAllocationBean current = new RoomAllocationBean();
	            current.setSitrsrid(rs.getString("sitrsrid"));
	            current.setSerialno(rs.getString("serialno"));
	            current.setAgenitmspsrlid(rs.getString("rs_agenitmspsrlid"));
	            current.setAcadid(rs.getString("rs_acadid"));
	            current.setDepid(rs.getString("rs_depid"));
	            current.setQureid(rs.getString("rs_qureid"));
	            current.setGenitemid(rs.getString("rs_genitemid"));
	            current.setInvid(rs.getString("rs_invid"));
	            current.setAllotedqty(rs.getString("ira_utilisedcount"));
	            current.setShiftqty(rs.getString("rs_shiftqty"));
	            current.setDatevalue(
	                rs.getString("rs_datevalue") != null
	                ? DateConverter.convertDateFormat(
	                    rs.getString("rs_datevalue"))
	                : null
	            );
	            current.setDescription(rs.getString("rs_description"));
	            current.setStatus(rs.getString("rs_status"));
	            current.setUsername(rs.getString("rs_username"));
	            current.setCreatedat(rs.getString("rs_createdat"));
	            current.setAcademicyear(rs.getString("academicyear"));
	            current.setDepartmentname(rs.getString("departmentname"));
	            current.setQuotationno(rs.getString("quotationno"));
	            current.setGenericitemname(rs.getString("genitem"));
	            current.setItemphoto(rs.getString("photo"));
	            current.setGenitemcode(rs.getString("itemcode"));
	            current.setVdrid(rs.getString("vdrid"));
	            current.setBusinessname(rs.getString("businessname"));
	            current.setInvrate(rs.getString("rate"));
	            current.setIgstpercentage(rs.getString("igst"));
	            current.setHsnid(rs.getString("hsnid"));
	            current.setInvqty(rs.getString("quantity"));
	            current.setInvunit(rs.getString("unit"));
	            current.setInvdiscount(rs.getString("discount"));
	            current.setTotalamount(rs.getString("totalamount"));
	            current.setGstrate(rs.getString("gstrate"));
	            current.setGstid(rs.getString("gstid"));
	            current.setItemproperties(rs.getString("itemproperties"));
	            current.setRoomnumber(rs.getString("roomnumber"));
	            current.setRoomstatus(rs.getString("roomstatus"));
	            current.setRoomdescription(rs.getString("roomdescription"));
	            current.setBloid(rs.getString("bloid"));
	            current.setBlockname(rs.getString("blockname"));
	            current.setBlockalias(rs.getString("blockalias"));
	            current.setFloid(rs.getString("floid"));
	            current.setFloorname(rs.getString("floorname"));
	            current.setFlooralias(rs.getString("flooralias"));
	            current.setRpid(rs.getString("rpid"));
	            current.setRoompurpose(rs.getString("roompurpose"));
	            current.setFromroomid(rs.getString("from_romid"));
	            current.setFromroomnumber(rs.getString("from_roomnumber"));
	            current.setFromblockname(rs.getString("from_blockname"));
	            current.setFromfloorname(rs.getString("from_floorname"));
	            current.setFromroompurpose(rs.getString("from_roompurpose"));
	            current.setToroomid(rs.getString("to_romid"));
	            current.setToroomnumber(rs.getString("to_roomnumber"));
	            current.setToblockname(rs.getString("to_blockname"));
	            current.setTofloorname(rs.getString("to_floorname"));
	            current.setToroompurpose(rs.getString("to_roompurpose"));
	            current.setVendorinvoicenumber(rs.getString("vendorinvoicenumber"));
	            current.setInstituteinvoicenumber(rs.getString("instinvno"));
	            current.setInvoicedate(rs.getString("vendorinvoicedate"));
	            allocations.add(current);
	        }
	    } catch (SQLException e) {
	        log.error("Error retrieving specification serial number shifting details", e);
	    } finally {
	        if (rs != null) {
	            try {
	                rs.close();
	            } catch (SQLException ignored) {}
	        }
	        if (ps != null) {
	            try {
	                ps.close();
	            } catch (SQLException ignored) {}
	        }
	    }
	    return allocations;
	}
	
}