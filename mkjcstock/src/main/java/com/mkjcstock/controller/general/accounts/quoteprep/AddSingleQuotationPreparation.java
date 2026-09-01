package com.mkjcstock.controller.general.accounts.quoteprep;

import java.io.BufferedReader;
import java.io.IOException;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.math.RoundingMode;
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
import com.google.gson.JsonObject;
import com.mkjcstock.bean.general.assigndepartmenttouser.AssignUsertoDeptBean;
import com.mkjcstock.bean.general.stocksettings.assignitemtodepartment.AssignGenItemtoDeptBean;
import com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean;
import com.mkjcstock.service.general.stocksettings.assigngenitemtodept.AssignGenItemDeptService;
import com.mkjcstock.service.general.stocksettings.assignstafdept.AssignStaffintoDeptService;
import com.mkjcstock.service.quotation.quoteprep.QuotationPreparationService;

@WebServlet("/AddSingleQuotationPreparation")
public class AddSingleQuotationPreparation extends HttpServlet {
	private static final long serialVersionUID = 1L;
	final static Logger log = LogManager.getLogger(AddSingleQuotationPreparation.class);

	public AddSingleQuotationPreparation() {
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
		AssignGenItemDeptService asItemService = new AssignGenItemDeptService();
		AssignGenItemtoDeptBean asBean = new AssignGenItemtoDeptBean();
		AssignUsertoDeptBean userBean = new AssignUsertoDeptBean();
		AssignStaffintoDeptService userService = new AssignStaffintoDeptService();
		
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

		// --- 3. RETRIEVE UTILITY PARAMETERS ---
		String acadid = dataObject.has("acadid") && !dataObject.get("acadid").isJsonNull() ? dataObject.get("acadid").getAsString().trim() : "";
		String depid = dataObject.has("depid") && !dataObject.get("depid").isJsonNull() ? dataObject.get("depid").getAsString().trim() : "";
		String iadpid = dataObject.has("iadpid") && !dataObject.get("iadpid").isJsonNull() ? dataObject.get("iadpid").getAsString().trim() : "";
		/*
		 * String stockqty = dataObject.has("stockQty") &&
		 * !dataObject.get("stockQty").isJsonNull() ?
		 * dataObject.get("stockQty").getAsString().trim() : ""; String stockunit =
		 * dataObject.has("stockUnit") && !dataObject.get("stockUnit").isJsonNull() ?
		 * dataObject.get("stockUnit").getAsString().trim() : ""; String unitprice =
		 * dataObject.has("unitprice") && !dataObject.get("unitprice").isJsonNull() ?
		 * dataObject.get("unitprice").getAsString().trim() : "";
		 */
		String status = "active";
		String description = "Stock item update validation";

		/*
		 * // --- 4. FORMAT QUANTITY WITH UNIT STRING --- String totalQuantity = ""; if
		 * (!stockqty.isEmpty()) { totalQuantity = !stockunit.isEmpty() ?
		 * String.format("%s %s", stockqty, stockunit) : stockqty; }
		 */

		try {
			// --- 5. FORM FIELD DATA VALIDATION & UNIT-BASED CALCULATION ---
			if (acadid.isEmpty() || "null".equalsIgnoreCase(acadid)) {
				request.getSession().setAttribute("errorMessage", "Select appropriate Academic Year.");
				dispatcher.forward(request, response);
				return;
			}
			if (depid.isEmpty() || "null".equalsIgnoreCase(depid)) {
				request.getSession().setAttribute("errorMessage", "Select the appropriate department.");
				dispatcher.forward(request, response);
				return;
			}
			if (iadpid.isEmpty() || "null".equalsIgnoreCase(iadpid)) {
				request.getSession().setAttribute("errorMessage", "Select or Enter appropriate Item.");
				dispatcher.forward(request, response);
				return;
			}
			/*
			 * if (totalQuantity.isEmpty() || "null".equalsIgnoreCase(totalQuantity)) {
			 * request.getSession().setAttribute("errorMessage",
			 * "Enter the total quantity."); dispatcher.forward(request, response); return;
			 * }
			 */
/*
			// Safe Financial Mathematics Based on Unit Processing
			BigDecimal validatedUnitPrice = BigDecimal.ZERO;
			BigDecimal validatedTotalAmount = BigDecimal.ZERO;

			try {
				BigDecimal rawQty = stockqty.isEmpty() ? BigDecimal.ZERO : new BigDecimal(stockqty);
				BigDecimal basePrice = unitprice.isEmpty() ? BigDecimal.ZERO : new BigDecimal(unitprice);
				
				String unitLower = stockunit.toLowerCase().trim();
				
				switch (unitLower) {
					case "gms":
						// Example Calculation: converts '20 gms' into a multiplier factor of 0.20
						BigDecimal gmsFactor = rawQty.divide(new BigDecimal("1000"), 4, RoundingMode.HALF_UP);
						validatedTotalAmount = gmsFactor.multiply(basePrice);
						break;
						
					case "kgs":
					case "ltr":
					case "nos":
					case "mtr":
					case "ft":
					default:
						// Standard execution strategy: Total = Qty * Price
						validatedTotalAmount = rawQty.multiply(basePrice);
						break;
				}
				
				validatedUnitPrice = basePrice;
				
				// Standard financial scaling strategy (2 decimal places)
				validatedTotalAmount = validatedTotalAmount.setScale(2, RoundingMode.HALF_UP);
				
			} catch (NumberFormatException e) {
				request.getSession().setAttribute("errorMessage", "Provide valid numerical pricing and total amounts.");
				dispatcher.forward(request, response);
				return;
			} catch (ArithmeticException e) {
				log.error("Math compilation exception on unit processor: " + e.getMessage());
				request.getSession().setAttribute("errorMessage", "Calculation anomaly detected. Please review entry inputs.");
				dispatcher.forward(request, response);
				return;
			}*/

			// --- 6. CACHE EXTERNAL DEPENDENCIES (PREVENTS DATABASE FLOODING INSIDE LOOP) ---
			asBean.setIadpid(iadpid);
			List<AssignGenItemtoDeptBean> itemList = asItemService.getAllAssItemtpDept(asBean);
			String genitemid = (itemList != null && !itemList.isEmpty()) ? itemList.get(0).getGenitemid() : "";

			userBean.setUsername(settedusername);
			List<AssignUsertoDeptBean> userList = userService.getAllAssignStockUserintoDepartment(userBean);
			String asusdeid = (userList != null && !userList.isEmpty()) ? userList.get(0).getAsusdeid() : "";

			// --- 7. PROCESS THE PROPERTIES ARRAY ---
			if (dataObject.has("appropriatetyList") && dataObject.get("appropriatetyList").isJsonArray()) {
				JsonArray itemsArray = dataObject.getAsJsonArray("appropriatetyList");

				if (itemsArray.isEmpty()) {
					request.getSession().setAttribute("errorMessage", "The property items table cannot be empty.");
					dispatcher.forward(request, response);
					return;
				}

				List<QuotationPreparationBean> quotationList = new ArrayList<>();

				// Loop through data array safely using cached parameters
				for (int i = 0; i < itemsArray.size(); i++) {
					JsonObject itemObj = itemsArray.get(i).getAsJsonObject();
					String prosid = itemObj.has("prosid") ? itemObj.get("prosid").getAsString().trim() : "";
					String gitpid = itemObj.has("gitpid") ? itemObj.get("gitpid").getAsString().trim() : "";
					String itemValue = itemObj.has("value") ? itemObj.get("value").getAsString().trim() : "";

					if (itemValue.isEmpty() || "null".equalsIgnoreCase(itemValue)) {
						request.getSession().setAttribute("errorMessage", "All property values must be completely filled.");
						dispatcher.forward(request, response);
						return;
					}
					QuotationPreparationBean rowBean = new QuotationPreparationBean();
					rowBean.setAcadid(acadid);
					rowBean.setDepid(depid);
					rowBean.setIadpid(iadpid);
					//rowBean.setTotalquantity(totalQuantity); // Fixed variable syntax typo
					//rowBean.setUnitprice(validatedUnitPrice.setScale(2, RoundingMode.HALF_UP).toPlainString());
					//rowBean.setTotalamount(validatedTotalAmount.toPlainString());
					rowBean.setUsername(settedusername);
					rowBean.setDescription(description);
					rowBean.setStatus(status);
					rowBean.setProsid(prosid);
					rowBean.setGitpid(gitpid);
					rowBean.setPropvalue(itemValue);
					rowBean.setQureid(null);
					rowBean.setAsusdeid(asusdeid);
					rowBean.setGenitemid(genitemid);

					quotationList.add(rowBean);
				}

				// --- 8. EXECUTE TRANSACTION AS A SINGLE BATCH ---
				List<QuotationPreparationBean> savedBeans = quotePrepService.createSinglePreparationBatch(quotationList);

				if (savedBeans != null && !savedBeans.isEmpty()) {
					log.info("Successfully added " + savedBeans.size() + " rows to Quotation Preparation via single transactional execution.");
					request.getSession().setAttribute("successMessage", "Item Prepared successfully!");
					dispatcher.forward(request, response);
				} else {
					request.getSession().setAttribute("errorMessage", "Failed to save the quotation details. Please try again.");
					dispatcher.forward(request, response);
				}

			} else {
				request.getSession().setAttribute("errorMessage", "Missing property configuration parameters.");
				dispatcher.forward(request, response);
			}

		} catch (SQLException e) {
			log.error("Database error occurred while adding Quotation Register: " + e.getMessage(), e);
			request.getSession().setAttribute("errorMessage", "A database error occurred. Your changes were safely rolled back.");
			dispatcher.forward(request, response);
		} catch (Exception e) {
			log.error("An unexpected error occurred: " + e.getMessage(), e);
			request.getSession().setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
			dispatcher.forward(request, response);
		}
	}
}