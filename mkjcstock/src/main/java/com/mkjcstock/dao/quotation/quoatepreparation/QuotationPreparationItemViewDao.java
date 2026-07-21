package com.mkjcstock.dao.quotation.quoatepreparation;

import com.mkjcstock.dao.connection.basedao.BaseDAO;
import com.mkjcstock.utility.amount.scitonormal.NumberUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean;

public class QuotationPreparationItemViewDao extends BaseDAO {
	final static Logger log = LogManager.getLogger(QuotationPreparationItemViewDao.class);
	
    public List<QuotationPreparationBean> getAllQuotePreparationNumberlist(QuotationPreparationBean bb) {

        List<QuotationPreparationBean> list = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
            "SELECT qp.qupre AS quote_prep_id, qp.datevalue AS prep_date, qp.acadid, " +
            "qp.totalquantity AS quantity, qp.unitprice AS unit_price, qp.totalamount AS line_total, " +
            "qp.username AS prepared_by, qp.description AS prep_description, qp.status AS prep_status, " +
            "qp.depid, qp.genitemid, ac.academicyear AS academic_year, d.departmentname AS department_name, " +
            "gi.genitem AS item_name, gi.photo AS item_photo, " +
            "GROUP_CONCAT(DISTINCT qpp.propvalue SEPARATOR ', ') AS item_properties " +
            "FROM quotepreparation qp " +
            "INNER JOIN academicyear ac ON qp.acadid = ac.acadid " +
            "INNER JOIN departmenttype d ON qp.depid = d.depid " +
            "INNER JOIN assitemsettodept a ON qp.iadpid = a.iadpid " +
            "INNER JOIN genericitem gi ON qp.genitemid = gi.genitemid " +
            "LEFT JOIN quotationregister qr ON qp.qureid = qr.qureid " +
            "LEFT JOIN quoteprepitemprop qpp ON qp.qupre = qpp.qupre "
        );

        List<String> conditions = new ArrayList<>();
        List<Object> params = new ArrayList<>();

        boolean hasQuotationFilter = bb != null &&
            ((bb.getQuotationno() != null && !bb.getQuotationno().isEmpty()) ||
             (bb.getQureid() != null && !bb.getQureid().isEmpty()));

        // default condition
        if (!hasQuotationFilter) {
            conditions.add("qp.qureid IS NULL");
        }

        if (bb != null) {

            if (bb.getQupreid() != null && !bb.getQupreid().isEmpty()) {
                conditions.add("qp.qupre = ?");
                params.add(bb.getQupreid());
            }

            if (bb.getDatevalue() != null && !bb.getDatevalue().isEmpty()) {
                conditions.add("qp.datevalue = ?");
                params.add(bb.getDatevalue());
            }

            if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
                conditions.add("qp.depid = ?");
                params.add(bb.getDepid());
            }

            if (bb.getQuotationno() != null && !bb.getQuotationno().isEmpty()) {
                conditions.add("qr.quotationno = ?");
                params.add(bb.getQuotationno());
            }

            if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
                conditions.add("qr.qureid = ?");
                params.add(bb.getQureid());
            }
        }

        if (!conditions.isEmpty()) {
            sql.append(" WHERE ").append(String.join(" AND ", conditions));
        }

        sql.append(" GROUP BY qp.qupre, qp.datevalue, qp.acadid, qp.totalquantity, qp.unitprice, " +
                   "qp.totalamount, qp.username, qp.description, qp.status, qp.depid, qp.genitemid, " +
                   "ac.academicyear, d.departmentname, gi.genitem, gi.photo");

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = getConnection();

            ps = con.prepareStatement(sql.toString());

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            rs = ps.executeQuery();

            while (rs.next()) {

                QuotationPreparationBean bean = new QuotationPreparationBean();

                bean.setAcadid(rs.getString("acadid"));
                bean.setDepid(rs.getString("depid"));
                bean.setQupreid(rs.getString("quote_prep_id"));

                bean.setGenitemproperty(rs.getString("item_properties"));
                bean.setDepartmenttype(rs.getString("department_name"));
                bean.setGenitemid(rs.getString("genitemid"));
                bean.setGenitemname(rs.getString("item_name"));
                bean.setAcademicyear(rs.getString("academic_year"));

                bean.setDatevalue(rs.getString("prep_date"));
                bean.setDescription(rs.getString("prep_description"));
                bean.setUsername(rs.getString("prepared_by"));
                bean.setStatus(rs.getString("prep_status"));
                bean.setPhoto(rs.getString("item_photo"));
                bean.setTotalamount(NumberUtil.toRsString(rs.getBigDecimal("line_total")));
                bean.setUnitprice(NumberUtil.toRsString(rs.getBigDecimal("unit_price")));
                bean.setTotalquantity(rs.getString("quantity"));

                list.add(bean);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close(rs);
            close(ps);
            close(con);
        }

        return list;
    }
    
    public List<QuotationPreparationBean> getAllQuotePreparationDetaildlist(QuotationPreparationBean bb) {

        List<QuotationPreparationBean> list = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
        	    "SELECT " +
        	    "qp.qupre AS quote_prep_id, " +
        	    "qp.datevalue AS prep_date, " +
        	    "qp.acadid, " +
        	    "qp.totalquantity AS quantity, " +
        	    "qp.unitprice AS unit_price, " +
        	    "qp.totalamount AS line_total, " +
        	    "qp.username AS prepared_by, " +
        	    "qp.description AS prep_description, " +
        	    "qp.status AS prep_status, " +
        	    "qp.depid, " +
        	    "qp.genitemid, " +

        	    "ac.academicyear AS academic_year, " +
        	    "d.departmentname AS department_name, " +
        	    "gi.genitem AS item_name, " +
        	    "gi.photo AS item_photo, " +

        	    "GROUP_CONCAT(DISTINCT qpp.propvalue SEPARATOR ', ') AS item_properties, " +

        	    "qpl.qplid, " +
        	    "qpl.vdrid, " +
        	    "qpl.mrpvalue, " +
        	    "qpl.discount, " +
        	    "qpl.finalamount, " +
        	    "qpl.techspecs, " +
        	    "qpl.warrentyterms, " +
        	    "qpl.paymentterms, " +
        	    "qpl.status AS quote_status, " +

        	    "vp.businessname, " +
        	    "vp.builogo, " +
        	    "vp.ownername, " +
        	    "vp.contperconta, " +
        	    "vp.contactperson, " +
        	    "vp.gstno, " +
        	    "vp.contactno, " +
        	    "vp.emailid " +

        	    "FROM quotepreparation qp " +

        	    "INNER JOIN academicyear ac " +
        	    "ON qp.acadid = ac.acadid " +

        	    "INNER JOIN departmenttype d " +
        	    "ON qp.depid = d.depid " +

        	    "INNER JOIN genericitem gi " +
        	    "ON qp.genitemid = gi.genitemid " +

        	    "LEFT JOIN quotationregister qr " +
        	    "ON qp.qureid = qr.qureid " +

        	    "LEFT JOIN quoteprepitemprop qpp " +
        	    "ON qp.qupre = qpp.qupre " +

        	    // Fetch only latest qplid for selected vendor
        	    "LEFT JOIN quotepricelist qpl " +
        	    "ON qpl.qplid = ( " +
        	        "SELECT MAX(qpl2.qplid) " +
        	        "FROM quotepricelist qpl2 " +
        	        "WHERE qpl2.qureid = qp.qureid " +
        	        "AND qpl2.vdrid = ? " +
        	    ") " +

        	    "LEFT JOIN vendorprofile vp " +
        	    "ON qpl.vdrid = vp.vdrid "
        	);

        List<String> conditions = new ArrayList<>();
        List<Object> params = new ArrayList<>();

     // for qpl subquery
     params.add(bb.getVdrid());

     if (bb != null) {

         if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
             conditions.add("qp.acadid = ?");
             params.add(bb.getAcadid());
         }

         if (bb.getQupreid() != null && !bb.getQupreid().isEmpty()) {
             conditions.add("qp.qupre = ?");
             params.add(bb.getQupreid());
         }

         if (bb.getDatevalue() != null && !bb.getDatevalue().isEmpty()) {
             conditions.add("qp.datevalue = ?");
             params.add(bb.getDatevalue());
         }

         if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
             conditions.add("qp.depid = ?");
             params.add(bb.getDepid());
         }

         if (bb.getQuotationno() != null && !bb.getQuotationno().isEmpty()) {
             conditions.add("qr.quotationno = ?");
             params.add(bb.getQuotationno());
         }

         if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
             conditions.add("qr.qureid = ?");
             params.add(bb.getQureid());
         }
     }

     if (!conditions.isEmpty()) {
         sql.append(" WHERE ")
            .append(String.join(" AND ", conditions));
     }

     sql.append(
         " GROUP BY " +
         "qp.qupre, " +
         "qp.datevalue, " +
         "qp.acadid, " +
         "qp.depid, " +
         "qp.genitemid, " +
         "ac.academicyear, " +
         "gi.genitem, " +
         "qpl.qplid, " +
         "qpl.vdrid"
     );

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = getConnection();

            ps = con.prepareStatement(sql.toString());

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            rs = ps.executeQuery();

            while (rs.next()) {

                QuotationPreparationBean bean = new QuotationPreparationBean();

                bean.setAcadid(rs.getString("acadid"));
                bean.setDepid(rs.getString("depid"));
                bean.setQupreid(rs.getString("quote_prep_id"));
                bean.setBuilogo(rs.getString("vp.builogo"));
                bean.setGstno(rs.getString("vp.gstno"));
                bean.setContactPersonContactno(rs.getString("vp.contperconta"));
                bean.setGenitemproperty(rs.getString("item_properties"));
                bean.setDepartmenttype(rs.getString("department_name"));
                bean.setGenitemid(rs.getString("genitemid"));
                bean.setGenitemname(rs.getString("item_name"));
                bean.setAcademicyear(rs.getString("academic_year"));
                bean.setBusinessname(rs.getString("vp.businessname"));
                bean.setBuilogo(rs.getString("vp.builogo"));
                bean.setVdrid(rs.getString("qpl.vdrid"));
                bean.setDatevalue(rs.getString("prep_date"));
                bean.setDescription(rs.getString("prep_description"));
                bean.setUsername(rs.getString("prepared_by"));
                bean.setStatus(rs.getString("prep_status"));
                bean.setPhoto(rs.getString("item_photo"));
                bean.setTotalamount(NumberUtil.toRsString(rs.getBigDecimal("line_total")));
                bean.setUnitprice(NumberUtil.toRsString(rs.getBigDecimal("unit_price")));
                bean.setTotalquantity(rs.getString("quantity"));

                list.add(bean);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close(rs);
            close(ps);
            close(con);
        }

        return list;
    }
    
    public List<QuotationPreparationBean> getAllQuotePreparationNumberDetails(QuotationPreparationBean bb) {

        List<QuotationPreparationBean> list = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
            "SELECT qp.qupre AS quote_prep_id, qp.datevalue AS prep_date, qp.acadid, " +
            "qp.totalquantity AS quantity, qp.unitprice AS unit_price, qp.totalamount AS line_total, " +
            "qp.username AS prepared_by, qp.description AS prep_description, qp.status AS prep_status, " +
            "qp.depid, qp.genitemid, ac.academicyear AS academic_year, d.departmentname AS department_name, " +
            "gi.genitem AS item_name, gi.photo AS item_photo, " +
            "GROUP_CONCAT(DISTINCT qpp.propvalue SEPARATOR ', ') AS item_properties " +
            "FROM quotepreparation qp " +
            "INNER JOIN academicyear ac ON qp.acadid = ac.acadid " +
            "INNER JOIN departmenttype d ON qp.depid = d.depid " +
            "INNER JOIN assitemsettodept a ON qp.iadpid = a.iadpid " +
            "INNER JOIN genericitem gi ON qp.genitemid = gi.genitemid " +
            "LEFT JOIN quotationregister qr ON qp.qureid = qr.qureid " +
            "LEFT JOIN quoteprepitemprop qpp ON qp.qupre = qpp.qupre "
        );

        List<String> conditions = new ArrayList<>();
        List<Object> params = new ArrayList<>();

		/*
		 * boolean hasQuotationFilter = bb != null && ((bb.getQuotationno() != null &&
		 * !bb.getQuotationno().isEmpty()) || (bb.getQureid() != null &&
		 * !bb.getQureid().isEmpty()));
		 */
		/*
		 * // default condition if (!hasQuotationFilter) {
		 * conditions.add("qp.qureid IS NULL"); }
		 */

        if (bb != null) {

            if (bb.getQupreid() != null && !bb.getQupreid().isEmpty()) {
                conditions.add("qp.qupre = ?");
                params.add(bb.getQupreid());
            }

            if (bb.getDatevalue() != null && !bb.getDatevalue().isEmpty()) {
                conditions.add("qp.datevalue = ?");
                params.add(bb.getDatevalue());
            }

            if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
                conditions.add("qp.depid = ?");
                params.add(bb.getDepid());
            }

            if (bb.getQuotationno() != null && !bb.getQuotationno().isEmpty()) {
                conditions.add("qr.quotationno = ?");
                params.add(bb.getQuotationno());
            }

            if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
                conditions.add("qr.qureid = ?");
                params.add(bb.getQureid());
            }
        }

        if (!conditions.isEmpty()) {
            sql.append(" WHERE ").append(String.join(" AND ", conditions));
        }

        sql.append(" GROUP BY qp.qupre, qp.datevalue, qp.acadid, qp.totalquantity, qp.unitprice, " +
                   "qp.totalamount, qp.username, qp.description, qp.status, qp.depid, qp.genitemid, " +
                   "ac.academicyear, d.departmentname, gi.genitem, gi.photo");

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = getConnection();

            ps = con.prepareStatement(sql.toString());

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            rs = ps.executeQuery();

            while (rs.next()) {

                QuotationPreparationBean bean = new QuotationPreparationBean();

                bean.setAcadid(rs.getString("acadid"));
                bean.setDepid(rs.getString("depid"));
                bean.setQupreid(rs.getString("quote_prep_id"));

                bean.setGenitemproperty(rs.getString("item_properties"));
                bean.setDepartmenttype(rs.getString("department_name"));
                bean.setGenitemid(rs.getString("genitemid"));
                bean.setGenitemname(rs.getString("item_name"));
                bean.setAcademicyear(rs.getString("academic_year"));

                bean.setDatevalue(rs.getString("prep_date"));
                bean.setDescription(rs.getString("prep_description"));
                bean.setUsername(rs.getString("prepared_by"));
                bean.setStatus(rs.getString("prep_status"));
                bean.setPhoto(rs.getString("item_photo"));
                bean.setTotalamount(NumberUtil.toRsString(rs.getBigDecimal("line_total")));
                bean.setUnitprice(NumberUtil.toRsString(rs.getBigDecimal("unit_price")));
                bean.setTotalquantity(rs.getString("quantity"));

                list.add(bean);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close(rs);
            close(ps);
            close(con);
        }

        return list;
    }
    
    public List<QuotationPreparationBean> getItemBasedQuotePrepPriceDetails(QuotationPreparationBean bb) {

        List<QuotationPreparationBean> list = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
        	    "SELECT " +
        	    "qpl.qplid, " +
        	    "qpl.qupre, " +
        	    "qpl.qureid, " +
        	    "qpl.vdrid, " +
        	    "qpl.datevalue AS quote_date, " +
        	    "qpl.acadid, " +
        	    "qpl.depid, " +
        	    "qpl.mrpvalue, " +
        	    "qpl.totalquantity, " +
        	    "qpl.totalamount, " +
        	    "qpl.discount, " +
        	    "qpl.finalamount, " +
        	    "qpl.techspecs, " +
        	    "qpl.warrentyterms, " +
        	    "qpl.paymentterms, " +
        	    "qpl.attachment, " +
        	    "qpl.checkstatus, " +
        	    "qpl.description AS quote_description, " +
        	    "qpl.createdat, " +
        	    "qpl.comparedby, " +
        	    "qpl.status AS quote_status, " +

        	    "qp.unitprice, " +
        	    "qp.username AS prepared_by, " +
        	    "qp.description AS prep_description, " +
        	    "qp.status AS prep_status, " +

        	    "ac.academicyear AS academic_year, " +
        	    "d.departmentname AS department_name, " +
        	    "gi.genitem AS item_name, " +
        	    "gi.photo AS item_photo, " +

        	    "GROUP_CONCAT(DISTINCT qpp.propvalue SEPARATOR ', ') AS item_properties, " +

        	    "vp.businessname, " +
        	    "vp.builogo, " +
        	    "vp.ownername, " +
        	    "vp.contperconta, " +
        	    "vp.contactperson, " +
        	    "vp.gstno, " +
        	    "vp.contactno, " +
        	    "vp.emailid " +

        	    "FROM quotepricelist qpl " +

        	    "INNER JOIN quotepreparation qp " +
        	    "ON qpl.qupre = qp.qupre " +
        	    "AND qpl.qureid = qp.qureid " +

        	    "INNER JOIN academicyear ac " +
        	    "ON qpl.acadid = ac.acadid " +

        	    "INNER JOIN departmenttype d " +
        	    "ON qpl.depid = d.depid " +

        	    "INNER JOIN genericitem gi " +
        	    "ON qp.genitemid = gi.genitemid " +

        	    "LEFT JOIN quotationregister qr " +
        	    "ON qpl.qureid = qr.qureid " +

        	    "LEFT JOIN quoteprepitemprop qpp " +
        	    "ON qpp.qupre = qpl.qupre " +
        	    "AND qpp.qureid = qpl.qureid " +

        	    "LEFT JOIN vendorprofile vp " +
        	    "ON vp.vdrid = qpl.vdrid "
        	);

        List<String> conditions = new ArrayList<>();
        List<Object> params = new ArrayList<>();

		

        if (bb != null) {

            if (bb.getQupreid() != null && !bb.getQupreid().isEmpty()) {
                conditions.add("qpl.qupre = ?");
                params.add(bb.getQupreid());
            }

            if (bb.getDatevalue() != null && !bb.getDatevalue().isEmpty()) {
                conditions.add("qp.datevalue = ?");
                params.add(bb.getDatevalue());
            }

            if (bb.getDepid() != null && !bb.getDepid().isEmpty()) {
                conditions.add("qpl.depid = ?");
                params.add(bb.getDepid());
            }

            if (bb.getQuotationno() != null && !bb.getQuotationno().isEmpty()) {
                conditions.add("qr.quotationno = ?");
                params.add(bb.getQuotationno());
            }

            if (bb.getQureid() != null && !bb.getQureid().isEmpty()) {
                conditions.add("qpl.qureid = ?");
                params.add(bb.getQureid());
            }
            
            if (bb.getAcadid() != null && !bb.getAcadid().isEmpty()) {
                conditions.add("qpl.acadid = ?");
                params.add(bb.getAcadid());
            }
            if (bb.getVdrid() != null && !bb.getVdrid().isEmpty()) {
                conditions.add("qpl.vdrid = ?");
                params.add(bb.getVdrid());
            }
        }

        if (!conditions.isEmpty()) {
            sql.append(" WHERE ").append(String.join(" AND ", conditions));
        }

        sql.append(
        	    " GROUP BY " +
        	    "qpl.qplid, " +
        	    "qpl.qupre, " +
        	    "qpl.qureid, " +
        	    "qpl.vdrid, " +
        	    "qpl.datevalue, " +
        	    "qpl.acadid, " +
        	    "qpl.depid, " +
        	    "qpl.mrpvalue, " +
        	    "qpl.totalquantity, " +
        	    "qpl.totalamount, " +
        	    "qpl.discount, " +
        	    "qpl.finalamount, " +
        	    "qpl.techspecs, " +
        	    "qpl.warrentyterms, " +
        	    "qpl.paymentterms, " +
        	    "qpl.attachment, " +
        	    "qpl.checkstatus, " +
        	    "qpl.description, " +
        	    "qpl.createdat, " +
        	    "qpl.comparedby, " +
        	    "qpl.status, " +

        	    "qp.unitprice, " +
        	    "qp.username, " +
        	    "qp.description, " +
        	    "qp.status, " +

        	    "ac.academicyear, " +
        	    "d.departmentname, " +
        	    "gi.genitem, " +
        	    "gi.photo, " +

        	    "vp.businessname, " +
        	    "vp.builogo, " +
        	    "vp.ownername, " +
        	    "vp.contperconta, " +
        	    "vp.contactperson, " +
        	    "vp.gstno, " +
        	    "vp.contactno, " +
        	    "vp.emailid"
        	);

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = getConnection();

            ps = con.prepareStatement(sql.toString());

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            rs = ps.executeQuery();

            while (rs.next()) {

                QuotationPreparationBean bean = new QuotationPreparationBean();

                bean.setQplid(rs.getString("qplid"));
                bean.setQupreid(rs.getString("qupre"));
                bean.setQureid(rs.getString("qureid"));
                bean.setVdrid(rs.getString("vdrid"));

                bean.setAcadid(rs.getString("acadid"));
                bean.setDepid(rs.getString("depid"));

                bean.setDatevalue(rs.getString("quote_date"));

                bean.setAcademicyear(rs.getString("academic_year"));
                bean.setDepartmenttype(rs.getString("department_name"));

                bean.setGenitemname(rs.getString("item_name"));
                bean.setPhoto(rs.getString("item_photo"));
                bean.setGenitemproperty(rs.getString("item_properties"));

                bean.setUsername(rs.getString("prepared_by"));
                bean.setDescription(rs.getString("prep_description"));
                bean.setStatus(rs.getString("prep_status"));

                bean.setUnitprice(NumberUtil.toRsString(rs.getBigDecimal("unitprice")));

                bean.setTotalquantity(rs.getString("totalquantity"));
                bean.setTotalamount(NumberUtil.toRsString(rs.getBigDecimal("totalamount")));

                bean.setTechspecs(rs.getString("techspecs"));

                bean.setOldmrp(rs.getString("mrpvalue"));
                bean.setOldtotquan(rs.getString("qpl.totalquantity"));
                bean.setOldtotamt(rs.getString("totalamount"));
                bean.setOlddisc(rs.getString("discount"));
                bean.setOldfinamt(rs.getString("finalamount"));
                bean.setOldwarranty(rs.getString("warrentyterms"));
                bean.setOldpayterms(rs.getString("paymentterms"));

                bean.setBusinessname(rs.getString("businessname"));
                bean.setBuilogo(rs.getString("builogo"));
                bean.setGstno(rs.getString("gstno"));
                bean.setContactPersonContactno(rs.getString("contperconta"));

                list.add(bean);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close(rs);
            close(ps);
            close(con);
        }

        return list;
    }
    
    public boolean movePreparedItemsToQuotation(Connection con,
            List<QuotationPreparationBean> quotationList) {

        PreparedStatement psPrep = null;
        PreparedStatement psProp = null;

        try {

            String updatePreparation =
                    "UPDATE quotepreparation SET qureid=? WHERE qupre=?";

            String updateProperty =
                    "UPDATE quoteprepitemprop SET qureid=? WHERE qupre=?";

            psPrep = con.prepareStatement(updatePreparation);
            psProp = con.prepareStatement(updateProperty);

            for (QuotationPreparationBean bean : quotationList) {

                // Update quotepreparation
                psPrep.setInt(1, Integer.parseInt(bean.getQureid()));
                psPrep.setInt(2, Integer.parseInt(bean.getQupreid()));
                psPrep.addBatch();

                // Update quoteprepitemprop
                psProp.setInt(1, Integer.parseInt(bean.getQureid()));
                psProp.setInt(2, Integer.parseInt(bean.getQupreid()));
                psProp.addBatch();
            }

            psPrep.executeBatch();
            psProp.executeBatch();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;

        } finally {

            close(psPrep);
            close(psProp);
        }
    }
    
    public QuotationPreparationBean getStaffNameValue(
            Connection con,
            QuotationPreparationBean bb) {
        QuotationPreparationBean bean = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        String sql =
                "SELECT staffname from stockuserprofiles "
              + "WHERE username=?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, (bb.getUsername()));
            rs = ps.executeQuery();
            if (rs.next()) {
                bean = new QuotationPreparationBean();
                bean.setStaffname(rs.getString("staffname"));
               
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close(rs);
            close(ps);
        }
        return bean;
    }
    
    public QuotationPreparationBean getQuotationPreparationHeader(
            Connection con,
            QuotationPreparationBean bb) {
    	String staffname=bb.getStaffname();
        QuotationPreparationBean bean = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        String sql =
                "SELECT ac.academicyear, "
              + "d.departmentname,qr.datevalue,"
              + "b.blockname,qr.quotationno, "
              + "f.floorname, "
              + "r.roomnumber, "
              + "qp.username, "
              + "qp.datevalue "
              + "FROM quotepreparation qp "
              + "INNER JOIN academicyear ac ON qp.acadid=ac.acadid "
              + "INNER JOIN departmenttype d ON qp.depid=d.depid "
              + "INNER JOIN quotationregister qr ON qp.qureid=qr.qureid "
              + "INNER JOIN room r ON qr.romid=r.romid "
              + "INNER JOIN floor f ON r.floid=f.floid "
              + "INNER JOIN block b ON r.bloid=b.bloid "
              + "WHERE qp.qureid=? "
              + "LIMIT 1";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(bb.getQureid()));
            rs = ps.executeQuery();
            if (rs.next()) {
                bean = new QuotationPreparationBean();
                bean.setDatevalue(rs.getString("qr.datevalue"));
                bean.setAcademicyear(rs.getString("academicyear"));
                bean.setDepartmenttype(rs.getString("departmentname"));
                bean.setBlockname(rs.getString("blockname"));
                bean.setFloorname(rs.getString("floorname"));
                bean.setRoomnumber(rs.getString("roomnumber"));
                bean.setUsername(rs.getString("username"));
                bean.setStaffname(staffname);
                bean.setDatevalue(rs.getString("datevalue"));
                bean.setQuotationno(rs.getString("qr.quotationno"));            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close(rs);
            close(ps);
        }
        return bean;
    }
    
    public List<QuotationPreparationBean> getQuotationPreparationItems(
            Connection con,
            QuotationPreparationBean bb) {

        List<QuotationPreparationBean> list = new ArrayList<>();

        PreparedStatement ps = null;
        ResultSet rs = null;

        String sql =
                "SELECT "
              + "qp.qupre, "
              + "gi.genitem, "
              + "GROUP_CONCAT(qpp.propvalue ORDER BY qpp.gitpid SEPARATOR ', ') AS item_properties, "
              + "qp.totalquantity, "
              + "qp.unitprice, "
              + "qp.totalamount "
              + "FROM quotepreparation qp "
              + "INNER JOIN genericitem gi ON qp.genitemid=gi.genitemid "
              + "LEFT JOIN quoteprepitemprop qpp ON qp.qupre=qpp.qupre "
              + "WHERE qp.qureid=? "
              + "GROUP BY "
              + "qp.qupre, "
              + "gi.genitem, "
              + "qp.totalquantity, "
              + "qp.unitprice, "
              + "qp.totalamount "
              + "ORDER BY qp.qupre";

        try {

            ps = con.prepareStatement(sql);
           
            ps.setInt(1, Integer.parseInt(bb.getQureid()));

            rs = ps.executeQuery();

            while (rs.next()) {

                
                QuotationPreparationBean bean = new QuotationPreparationBean();

                bean.setQupreid(rs.getString("qupre"));
                bean.setGenitemname(rs.getString("genitem"));
                bean.setGenitemproperty(rs.getString("item_properties"));
                bean.setTotalquantity(rs.getString("totalquantity"));
                bean.setUnitprice(NumberUtil.toRsString(rs.getBigDecimal("unitprice")));
                bean.setTotalamount(NumberUtil.toRsString(rs.getBigDecimal("totalamount")));

                list.add(bean);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {

            close(rs);
            close(ps);
        }

        return list;
    }
    
    public boolean moveAlreadyPreparedItemsToPreparationList(Connection con,
            QuotationPreparationBean beanValue) {

        PreparedStatement psPrep = null;
        PreparedStatement psProp = null;

        try {

            String updatePreparation =
                    "UPDATE quotepreparation SET qureid = NULL WHERE qupre = ?";

            String updateProperty =
                    "UPDATE quoteprepitemprop SET qureid = NULL WHERE qupre = ?";

            psPrep = con.prepareStatement(updatePreparation);
            psProp = con.prepareStatement(updateProperty);

            int qupreid = Integer.parseInt(beanValue.getQupreid());

            // Update quotepreparation
            psPrep.setInt(1, qupreid);
            psPrep.executeUpdate();

            // Update quoteprepitemprop
            psProp.setInt(1, qupreid);
            psProp.executeUpdate();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;

        } finally {
            close(psPrep);
            close(psProp);
        }
    }
    
    public boolean updatePreparedPricelistDetailsVendorBased(Connection con,
            QuotationPreparationBean beanValue) {

        PreparedStatement psPrep = null;
        PreparedStatement psProp = null;

        try {

            String updatePreparation =
                    "UPDATE quotepreparation SET qureid = NULL WHERE qupre = ?";

            String updateProperty =
                    "UPDATE quoteprepitemprop SET qureid = NULL WHERE qupre = ?";

            psPrep = con.prepareStatement(updatePreparation);
            psProp = con.prepareStatement(updateProperty);

            int qupreid = Integer.parseInt(beanValue.getQupreid());

            // Update quotepreparation
            psPrep.setInt(1, qupreid);
            psPrep.executeUpdate();

            // Update quoteprepitemprop
            psProp.setInt(1, qupreid);
            psProp.executeUpdate();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;

        } finally {
            close(psPrep);
            close(psProp);
        }
    }
    public boolean updateQuotePricelistDetails(Connection con,
            QuotationPreparationBean beanValue) {

        PreparedStatement ps = null;

        try {

            String updateQuery = "UPDATE quotepricelist SET "
                    + "datevalue = ?, "
                    + "mrpvalue = ?, "
                    + "totalquantity = ?, "
                    + "totalamount = ?, "
                    + "discount = ?, "
                    + "finalamount = ?, "
                    + "techspecs = ?, "
                    + "warrentyterms = ?, "
                    + "paymentterms = ? "
                    + "WHERE qplid = ?";

            ps = con.prepareStatement(updateQuery);

            ps.setString(1, beanValue.getDatevalue());
            ps.setString(2, beanValue.getMrpvalue());
            ps.setString(3, beanValue.getTotalquantity());
            ps.setString(4, beanValue.getTotalamount());
            ps.setString(5, beanValue.getDiscount());
            ps.setString(6, beanValue.getFinalamount());
            ps.setString(7, beanValue.getTechspecs());
            ps.setString(8, beanValue.getWarrentyterms());
            ps.setString(9, beanValue.getPaymentterms());
            ps.setString(10, beanValue.getQplid());

            int count = ps.executeUpdate();

            if (count > 0) {
                log.info("Quote Pricelist updated successfully. QPLID: {}", beanValue.getQplid());
                return true;
            } else {
                log.warn("No Quote Pricelist found for QPLID: {}", beanValue.getQplid());
                return false;
            }

        } catch (Exception e) {
            log.error("Error updating Quote Pricelist. QPLID: {}", beanValue.getQplid(), e);
            return false;
        } finally {
            close(ps);
        }
    }
        
    public boolean updateQuotePriceGrandTotal(Connection con,
            QuotationPreparationBean beanValue) {
    	
        PreparedStatement ps = null;
        try {
            String updateQuery = "UPDATE quotepricelist SET "
                    + "quotetotamt = ? "
                    + "WHERE acadid = ? and depid = ? and qureid = ? and vdrid = ?";
            ps = con.prepareStatement(updateQuery);
            ps.setString(1, beanValue.getGrandtotalamount());
            ps.setString(2, beanValue.getAcadid());
            ps.setString(3, beanValue.getDepid());
            ps.setString(4, beanValue.getQureid());
            ps.setString(5, beanValue.getVdrid());
            int count = ps.executeUpdate();
            if (count > 0) {
                log.info("Quote Pricelist grand total amount updated successfully", beanValue.getGrandtotalamount());
                return true;
            } else {
                log.warn("No Quote Pricelist grand total amount not updated", beanValue.getGrandtotalamount());
                return false;
            }
        } catch (Exception e) {
            log.error("Error updating Quote Pricelist", beanValue.getGrandtotalamount(), e);
            return false;
        } finally {
            close(ps);
        }
    }  
    
    
    public boolean updateFinaliseVendorPriceList(Connection con,
            QuotationPreparationBean beanValue) {

        PreparedStatement psPrep = null;
        PreparedStatement psProp = null;

        try {

        	 String updateRemaningPriceListStatus =
                     "UPDATE quotepricelist SET status = 'not_recommended' WHERE "
                     + "acadid = ? and depid=? and qureid=? ";
        	
            String updateRecommendedPriceListStatus =
                    "UPDATE quotepricelist SET status = 'recommended' WHERE "
                    + "acadid = ? and depid=? and qureid=? and vdrid=?";
        

            psPrep = con.prepareStatement(updateRemaningPriceListStatus);
            psProp = con.prepareStatement(updateRecommendedPriceListStatus);

            

            // Update remaining price list based on the vendor
            
            psPrep.setString(1, beanValue.getAcadid());
            psPrep.setString(2, beanValue.getDepid());
            psPrep.setString(3, beanValue.getQureid());
            psPrep.executeUpdate();

            // Update recommended price list 
            psProp.setString(1, beanValue.getAcadid());
            psProp.setString(2, beanValue.getDepid());
            psProp.setString(3, beanValue.getQureid());
            psProp.setString(4, beanValue.getVdrid());
            psProp.executeUpdate();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;

        } finally {
            close(psPrep);
            close(psProp);
        }
    }
    
    public boolean updateRevokeVendorPriceList(Connection con,
            QuotationPreparationBean beanValue) {

        PreparedStatement psPrep = null;
        try {
        	 String updateRemaningPriceListStatus =
                     "UPDATE quotepricelist SET status = ? WHERE "
                     + "acadid = ? and depid=? and qureid=? ";
        	psPrep = con.prepareStatement(updateRemaningPriceListStatus);
            
            // Update remaining price list based on the vendor
            psPrep.setString(1, beanValue.getStatus());
            psPrep.setString(2, beanValue.getAcadid());
            psPrep.setString(3, beanValue.getDepid());
            psPrep.setString(4, beanValue.getQureid());
            psPrep.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            close(psPrep);

        }
    }
    
}