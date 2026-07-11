package com.mkjcstock.service.pricelistcomparison;

import java.sql.Connection;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;

import com.mkjcstock.dao.pricelist.comparison.PriceListComparisonDao;
import com.mkjcstock.bean.pricelist.plcomparison.PLComparisonBean;

public class QuotePriceListComparisonService {
	private static final Logger log = LogManager.getLogger(QuotePriceListComparisonService.class);
	private DBConnection db = new DBConnection();
	private PriceListComparisonDao dao = new PriceListComparisonDao();

	public PLComparisonBean createPLComparison(PLComparisonBean bb) {

		Connection con = null;

		try {

			log.info("PLComparisonService : createPLComparison started");

			if (bb == null) {

				log.error("PLComparisonBean is null");

				return null;
			}

			log.info("Saving Price List for QUREID : " + bb.getQureid());

			con = db.getconnection();

			TransactionManager.begin(con);

			PLComparisonBean result = dao.create(bb);

			if (result != null) {

				TransactionManager.commit(con);

				log.info("Price List created successfully. QPLID : " + result.getQplid());

			} else {

				TransactionManager.rollback(con);

				log.error("Price List creation failed");

			}

			return result;

		} catch (Exception e) {

			log.error("Exception in PLComparisonService.createPLComparison()", e);

			TransactionManager.rollback(con);

			return null;

		} finally {

			TransactionManager.end(con);

			db.closeConnection(con);

			log.info("PLComparisonService : createPLComparison completed");

		}

	}

}
