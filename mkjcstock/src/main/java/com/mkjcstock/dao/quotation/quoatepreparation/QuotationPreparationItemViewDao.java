package com.mkjcstock.dao.quotation.quoatepreparation;

import java.sql.*;
import java.util.*;

import com.mkjcstock.dao.connection.basedao.BaseDAO;
import com.mkjcstock.utility.amount.scitonormal.NumberUtil;
import com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean;



public class QuotationPreparationItemViewDao extends BaseDAO {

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
}