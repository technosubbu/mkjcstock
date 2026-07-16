package com.mkjcstock.controller.general.accounts.quotepricelist;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.pricelist.plcomparison.PLComparisonBean;
import com.mkjcstock.service.pricelistcomparison.QuotePriceListComparisonService;

@WebServlet("/DelVendorPriceListAttach")
public class DelVendorPriceListAttach extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final Logger log = LogManager.getLogger(DelVendorPriceListAttach.class);

	QuotePriceListComparisonService service = new QuotePriceListComparisonService();

	public DelVendorPriceListAttach() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		
		log.info("Handling AJAX POST request for /DelVendorPriceListAttach");

		response.setContentType("text/plain");
		response.setCharacterEncoding("UTF-8");

		try {

			String[] selectedIds = request.getParameterValues("values");

			if (selectedIds == null || selectedIds.length == 0) {

				log.warn("No Quote Price List ID received for deletion.");

				response.getWriter().write("failed");
				return;
			}

			boolean overallDeletionSuccess = true;

			for (String qplid : selectedIds) {
				PLComparisonBean bean = new PLComparisonBean();
				bean.setQplid(qplid);
				System.out.println("qplid value is "+qplid);
				PLComparisonBean result = service.getCountofQplidDetails(bean);

				int countvalue = Integer.parseInt(result.getQplidcount());

				boolean status = false;

				if (countvalue > 1) {
				    status = service.deleteQuotePriceListDetails(qplid);
				    System.out.println("multi qplid");
				} else if (countvalue == 1) {
				    status = service.deleteQuotePriceRecord(qplid);
				    System.out.println("single qplid");
				} else {
				    log.warn("No record found for qplid : " + qplid);
					response.getWriter().write("failed");
				}

				if (!status) {
				    overallDeletionSuccess = false;
				    log.warn("Failed to delete Quote Price List ID : " + qplid);
				    
				}
			}

			if (overallDeletionSuccess) {

				log.info("Quote Price List deleted successfully.");

				response.getWriter().write("success");

			} else {
				log.warn("Some Quote Price List deletion failed.");
				response.getWriter().write("failed");
			}

		} catch (Exception e) {

			log.error("Error while deleting Quote Price List : " + e.getMessage(), e);

			response.getWriter().write("failed");
		}
	}
}