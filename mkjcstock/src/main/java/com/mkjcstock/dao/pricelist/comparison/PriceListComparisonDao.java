package com.mkjcstock.dao.pricelist.comparison;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.bean.pricelist.plcomparison.PLComparisonBean;

import com.mkjcstock.dao.connection.basedao.BaseDAO;
import com.mkjcstock.service.pricelistcomparison.QuotePriceListComparisonService;
import com.mkjcstock.utility.amount.scitonormal.NumberUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PriceListComparisonDao extends BaseDAO {
	private static final Logger log = LogManager.getLogger(PriceListComparisonDao.class);

	public PLComparisonBean create(PLComparisonBean bb) {

		PLComparisonBean createdBean = null;

		String sql = "insert into quotepricelist("
				+ "qupre,qureid,datevalue,acadid,depid,mrpvalue,totalquantity,totalamount,"
				+ "discount,finalamount,techspecs,warrentyterms,paymentterms,attachment,"
				+ "checkstatus,description,createdat,comparedby,status,vdrid)"
				+ " values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, ?,now(),?,?,?)";

		Connection con = null;

		PreparedStatement ps = null;

		ResultSet rs = null;

		try {

			log.info("PLComparisonDao : Insert started");

			log.info("Quotation ID : " + bb.getQureid());

			log.info("Preparation ID : " + bb.getQupre());

			con = getConnection();

			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

			ps.setString(1, bb.getQupre());
			ps.setString(2, bb.getQureid());
			ps.setString(3, bb.getDatevalue());
			ps.setString(4, bb.getAcadid());
			ps.setString(5, bb.getDepid());
			ps.setString(6, bb.getMrpvalue());
			ps.setString(7, bb.getTotalquantity());
			ps.setString(8, bb.getTotalamount());
			ps.setString(9, bb.getDiscount());
			ps.setString(10, bb.getFinalamount());
			ps.setString(11, bb.getTechspecs());
			ps.setString(12, bb.getWarrentyterms());
			ps.setString(13, bb.getPaymentterms());
			ps.setString(14, bb.getFilename());
			ps.setString(15, bb.getCheckstatus());
			ps.setString(16, bb.getDescription());
			ps.setString(17, bb.getComparedby());
			ps.setString(18, bb.getStatus());
			ps.setString(19, bb.getVdrid());
			int affectedRows = ps.executeUpdate();

			log.info("Inserted Rows : " + affectedRows);

			if (affectedRows > 0) {

				createdBean = bb;

				rs = ps.getGeneratedKeys();

				if (rs.next()) {
					createdBean.setQplid(rs.getString(1));
					log.info("Generated QPLID : " + createdBean.getQplid());
				}
			} else {
				log.error("Insert failed - No rows affected");
			}
		} catch (Exception e) {
			log.error("Exception in PLComparisonDao.create()", e);
		} finally {
			close(rs);
			close(ps);
			close(con);
			log.info("PLComparisonDao : Insert completed");
		}
		return createdBean;
	}
}
