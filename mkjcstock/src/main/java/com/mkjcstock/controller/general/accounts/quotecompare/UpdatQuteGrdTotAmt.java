package com.mkjcstock.controller.general.accounts.quotecompare;

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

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

@WebServlet("/UpdatQuteGrdTotAmt")
public class UpdatQuteGrdTotAmt extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(UpdatQuteGrdTotAmt.class);

	public UpdatQuteGrdTotAmt() {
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
		String jspPath = "/WEB-INF/portal/qutegrandtotamtenter.jsp";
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
		String acadid = jsonObject.has("getacadid") && !jsonObject.get("getacadid").isJsonNull()
				? jsonObject.get("getacadid").getAsString().trim()
				: "";
		String depid = jsonObject.has("getdepid") && !jsonObject.get("getdepid").isJsonNull()
				? jsonObject.get("getdepid").getAsString().trim()
				: "";
		String qureid = jsonObject.has("getqureid") && !jsonObject.get("getqureid").isJsonNull()
				? jsonObject.get("getqureid").getAsString().trim()
				: "";
		String vdrid = jsonObject.has("getvdrid") && !jsonObject.get("getvdrid").isJsonNull()
				? jsonObject.get("getvdrid").getAsString().trim()
				: "";
		String grandtotal = jsonObject.has("getgrandtotamt") && !jsonObject.get("getgrandtotamt").isJsonNull()
				? jsonObject.get("getgrandtotamt").getAsString().trim()
				: "";
		QuotationPreparationBean bean = new QuotationPreparationBean();
		bean.setAcadid(getValue(jsonObject, "getacadid"));
		bean.setDepid(getValue(jsonObject, "getdepid"));
		bean.setQureid(getValue(jsonObject, "getqureid"));
		bean.setVdrid(getValue(jsonObject, "getvdrid"));
		NumberFormat format = NumberFormat.getInstance(new Locale("en", "IN"));
		Number number;
		try {
			number = format.parse(grandtotal);
		} catch (ParseException e) {
			request.getSession().setAttribute("errorMessage", "Enter Grand total amount of Vendor's price list.");
			dispatcher.forward(request, response);
			return;
		}
		double value = number.doubleValue();
		bean.setGrandtotalamount(String.valueOf(value));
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

			if (bean.getVdrid().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Select Appropriate Vendor");
				dispatcher.forward(request, response);
				return;
			}

			if (bean.getGrandtotalamount().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Enter Grand total amount of Vendor's price list.");
				dispatcher.forward(request, response);
				return;
			}

			boolean status = service.updateQuotePriceGrandTotal(bean);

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