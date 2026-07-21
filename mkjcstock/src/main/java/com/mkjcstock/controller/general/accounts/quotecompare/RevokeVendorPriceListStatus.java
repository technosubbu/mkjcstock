package com.mkjcstock.controller.general.accounts.quotecompare;

import java.io.BufferedReader;
import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean;
import com.mkjcstock.service.quotation.quoteprep.itemquotepreparation.QuotationPreparationService;

@WebServlet("/RevokeVendorPriceListStatus")
public class RevokeVendorPriceListStatus extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(RevokeVendorPriceListStatus.class);

	public RevokeVendorPriceListStatus() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for this URL.");
		log.warn("GET request attempted on UpdateQuotePricelist.");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		QuotationPreparationService service = new QuotationPreparationService();
		String jspPath = "/WEB-INF/portal/quotepricelistcompare.jsp";
		RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
		HttpSession session = request.getSession(false);
		String username = session != null ? (String) session.getAttribute("username") : "Unknown User";
		StringBuilder jsonBuffer = new StringBuilder();
		try (BufferedReader reader = request.getReader()) {
			String line;
			while ((line = reader.readLine()) != null) {
				jsonBuffer.append(line);
			}
		} catch (Exception e) {
			log.error("Error reading request payload.", e);
			request.getSession().setAttribute("errorMessage", "Unable to read request.");
			dispatcher.forward(request, response);
			return;
		}
		Gson gson = new Gson();
		JsonObject jsonObject = null;
		try {
			jsonObject = gson.fromJson(jsonBuffer.toString(), JsonObject.class);
		} catch (Exception e) {
			log.error("Invalid JSON payload.", e);
			request.getSession().setAttribute("errorMessage", "Invalid request payload.");
			dispatcher.forward(request, response);
			return;
		}
		if (jsonObject == null) {
			request.getSession().setAttribute("errorMessage", "Request data is missing.");
			dispatcher.forward(request, response);
			return;
		}
		String acadid = jsonObject.has("guacadid") && !jsonObject.get("guacadid").isJsonNull()
				? jsonObject.get("guacadid").getAsString().trim()
				: "";
		String depid = jsonObject.has("gudepid") && !jsonObject.get("gudepid").isJsonNull()
				? jsonObject.get("gudepid").getAsString().trim()
				: "";
		String qureid = jsonObject.has("guqureid") && !jsonObject.get("guqureid").isJsonNull()
				? jsonObject.get("guqureid").getAsString().trim()
				: "";
				
		QuotationPreparationBean bean = new QuotationPreparationBean();
		
		bean.setAcadid(getValue(jsonObject, "guacadid"));
		bean.setDepid(getValue(jsonObject, "gudepid"));
		bean.setQureid(getValue(jsonObject, "guqureid"));
		bean.setStatus(getValue(jsonObject,"prstatus"));
		
		try {

			if (bean.getAcadid().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Select Appropriate Academic Year.");
				dispatcher.forward(request, response);
				return;
			}

			if (bean.getDepid().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Select Appropriate Department id.");
				dispatcher.forward(request, response);
				return;
			}

			if (bean.getQureid().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Select Appropriate Quotation Register");
				dispatcher.forward(request, response);
				return;
			}
			if (bean.getStatus().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Refresh and try again");
				dispatcher.forward(request, response);
				return;
			}
		

			boolean status = service.updateRevokeVendorPriceList(bean);

			if (status) {

				log.info("Vendor's price list updated successfully. ", bean.getGrandtotalamount(), username);

				request.getSession().setAttribute("successMessage", "Quotation Price List updated successfully.");

			} else {

				log.warn("Failed to update Vendor's Pricelist", bean.getGrandtotalamount(), username);

				request.getSession().setAttribute("errorMessage", "Unable to update Quotation Price List.");
			}

		} catch (Exception e) {

			log.error("Unexpected error while updating Vendor's Pricelist. User: {}", username, e);

			request.getSession().setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
		}

		dispatcher.forward(request, response);
	}

	private String getValue(JsonObject jsonObject, String key) {

		return jsonObject.has(key) && !jsonObject.get(key).isJsonNull() ? jsonObject.get(key).getAsString().trim() : "";
	}
}