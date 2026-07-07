package com.mkjcstock.controller.general.accounts.quoteprep;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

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
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean;
import com.mkjcstock.service.quotation.quoteprep.itemquotepreparation.QuotationPreparationService;

@WebServlet("/AddPrepItemMovedtoQuote")
public class AddPrepItemMovedtoQuote extends HttpServlet {
	private static final long serialVersionUID = 1L;
	final static Logger log = LogManager.getLogger(AddPrepItemMovedtoQuote.class);

	public AddPrepItemMovedtoQuote() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for this URL.");
		log.warn("GET request attempted on AddQuotationPreparation, which only supports POST.");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		QuotationPreparationService quotePrepService = new QuotationPreparationService();
				
		String jspPath = "/WEB-INF/portal/quotepreparation.jsp";
		RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
		HttpSession sessionobj = request.getSession(false);
		String settedusername = (sessionobj != null) ? (String) sessionobj.getAttribute("username") : "unknownUser";

		// --- 1. READ JSON PAYLOAD ---
		StringBuilder jsonBuffer = new StringBuilder();
		String line;
		try (BufferedReader reader = request.getReader()) {
			while ((line = reader.readLine()) != null) {
				jsonBuffer.append(line);
			}
		} catch (Exception e) {
			log.error("Error reading JSON stream: " + e.getMessage());
		}

		// --- 2. PARSE THE JSON OBJECT ---
		Gson gson = new Gson();
		JsonObject dataObject = null;
		try {
			dataObject = gson.fromJson(jsonBuffer.toString(), JsonObject.class);
		} catch (Exception e) {
			log.error("Parsing failed. Invalid JSON layout received.");
		}

		if (dataObject == null) {
			request.getSession().setAttribute("errorMessage", "Invalid payload request received.");
			dispatcher.forward(request, response);
			return;
		}

		String qureidvalue = dataObject.has("qureidvalue") && !dataObject.get("qureidvalue").isJsonNull() ? dataObject.get("qureidvalue").getAsString().trim() : "";
				try {

		    // Validate Quotation Number
		    if (qureidvalue.isEmpty() || "null".equalsIgnoreCase(qureidvalue)) {
		        request.getSession().setAttribute("errorMessage", "Select appropriate Quotation Number.");
		        dispatcher.forward(request, response);
		        return;
		    }

		    // Validate Selected Items
		    if (!dataObject.has("selectedItems") || !dataObject.get("selectedItems").isJsonArray()) {
		        request.getSession().setAttribute("errorMessage", "Missing selected item details.");
		        dispatcher.forward(request, response);
		        return;
		    }

		    JsonArray itemsArray = dataObject.getAsJsonArray("selectedItems");

		    if (itemsArray.size() == 0) {
		        request.getSession().setAttribute("errorMessage", "Please select which prepared item needs to move.");
		        dispatcher.forward(request, response);
		        return;
		    }
		    
		    // Prepare Bean List
		    List<QuotationPreparationBean> quotationList = new ArrayList<>();
		    for (JsonElement element : itemsArray) {
		        QuotationPreparationBean bean = new QuotationPreparationBean();
		        bean.setQureid(qureidvalue);
		        bean.setQupreid(element.getAsString());
		        quotationList.add(bean);
		    }

		    // Execute Batch Update
		    boolean updated = quotePrepService.movePreparedItemsToQuotation(quotationList);

		    if (updated) {

		        log.info("Successfully moved {} item(s) to quotation {}.",
		                quotationList.size(), qureidvalue);
		        request.getSession().setAttribute("successMessage",
		                "Total -"+quotationList.size() + " - nos Prepared item(s) moved successfully.");
		    } else {
		        request.getSession().setAttribute("errorMessage",
		                "Unable to move the selected prepared item(s). Please try again.");
		    }
		    dispatcher.forward(request, response);
		} catch (Exception e) {
		    log.error("Unexpected error occurred.", e);
		    request.getSession().setAttribute("errorMessage",
		            "An unexpected error occurred. Please contact support.");
		    dispatcher.forward(request, response);
		}
		}
}