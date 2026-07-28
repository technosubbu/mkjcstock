package com.mkjcstock.controller.general.invoice.invfileprop;

import java.io.BufferedReader;
import java.io.IOException;
import java.sql.SQLException;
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
import com.mkjcstock.bean.invoice.InvoiceSerialNoBean;
import com.mkjcstock.service.invvdritemspeci.InvVdrItemSpeciService;

@WebServlet("/AddVdrInvProperties")
public class AddVdrInvProperties extends HttpServlet {
	private static final long serialVersionUID = 1L;
	final static Logger log = LogManager.getLogger(AddVdrInvProperties.class);

	public AddVdrInvProperties() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for this URL.");
		log.warn("GET request attempted on AddQuotationPreparation, which only supports POST.");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		InvVdrItemSpeciService invVdrItemService = new InvVdrItemSpeciService();

		
		String jspPath = "/WEB-INF/portal/vdrinvoicefilereader.jsp";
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
		String acadid = dataObject.has("giacadid") && !dataObject.get("giacadid").isJsonNull() ? dataObject.get("giacadid").getAsString().trim() : "";
		String depid = dataObject.has("gidepid") && !dataObject.get("gidepid").isJsonNull() ? dataObject.get("gidepid").getAsString().trim() : "";
		String qureid = dataObject.has("giqureid") && !dataObject.get("giqureid").isJsonNull() ? dataObject.get("giqureid").getAsString().trim() : "";
		String genitemid = dataObject.has("gigenitemid") && !dataObject.get("gigenitemid").isJsonNull() ? dataObject.get("gigenitemid").getAsString().trim() : "";
		String qupreid = dataObject.has("giqupreid") && !dataObject.get("giqupreid").isJsonNull() ? dataObject.get("giqupreid").getAsString().trim() : "";
		
		String status = "active";
		String description = "Generic Item Specification";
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
			if (qureid.isEmpty() || "null".equalsIgnoreCase(qureid)) {
				request.getSession().setAttribute("errorMessage", "Select appropriate Quotation Number.");
				dispatcher.forward(request, response);
				return;
			}
			if (genitemid.isEmpty() || "null".equalsIgnoreCase(genitemid)) {
				request.getSession().setAttribute("errorMessage", "Select appropriate Generic Item Name.");
				dispatcher.forward(request, response);
				return;
			}
			if (qupreid.isEmpty() || "null".equalsIgnoreCase(qupreid)) {
				request.getSession().setAttribute("errorMessage", "Refresh and try again.");
				dispatcher.forward(request, response);
				return;
			}

			// --- 7. PROCESS THE PROPERTIES ARRAY ---
			if (dataObject.has("appropriatetyList") && dataObject.get("appropriatetyList").isJsonArray()) {
				JsonArray itemsArray = dataObject.getAsJsonArray("appropriatetyList");

				if (itemsArray.isEmpty()) {
					request.getSession().setAttribute("errorMessage", "The Item Specification table cannot be empty.");
					dispatcher.forward(request, response);
					return;
				}

				List<InvoiceSerialNoBean> itemPropList = new ArrayList<>();

				// Loop through data array safely using cached parameters
				for (int i = 0; i < itemsArray.size(); i++) {
					JsonObject itemObj = itemsArray.get(i).getAsJsonObject();
					String qupripid = itemObj.has("qupripid") ? itemObj.get("qupripid").getAsString().trim() : "";
					String gitpid = itemObj.has("gitpid") ? itemObj.get("gitpid").getAsString().trim() : "";
					String itemValue = itemObj.has("value") ? itemObj.get("value").getAsString().trim() : "";

					if (itemValue.isEmpty() || "null".equalsIgnoreCase(itemValue)) {
						request.getSession().setAttribute("errorMessage", "All property values must be completely filled.");
						dispatcher.forward(request, response);
						return;
					}
					InvoiceSerialNoBean rowBean = new InvoiceSerialNoBean();
					rowBean.setAcadid(acadid);
					rowBean.setDepid(depid);
					rowBean.setQureid(qureid);
					rowBean.setGenitemid(genitemid); // Fixed variable syntax typo
					rowBean.setQupripid(qupripid);
					rowBean.setGitpid(gitpid);
					rowBean.setPropvalue(itemValue);
					rowBean.setUsername(settedusername);
					rowBean.setDescription(description);
					rowBean.setStatus(status);
					itemPropList.add(rowBean);
				}

				// --- 8. EXECUTE TRANSACTION AS A SINGLE BATCH ---
				List<InvoiceSerialNoBean> savedBeans = invVdrItemService.createVdrInvoicePreparationBatch(itemPropList);

				if(savedBeans!=null && !savedBeans.isEmpty()) {

				    InvoiceSerialNoBean summary = savedBeans.get(0);

				    String message = summary.getDescription();

				    request.getSession().setAttribute(
				            "successMessage",
				            "Invoice Properties Saved Successfully.<br>" + message);

				    dispatcher.forward(request,response);
				}else {
					request.getSession().setAttribute("errorMessage", "Failed to save the Item Specification details. Please try again.");
					dispatcher.forward(request, response);
				}
			} else {
				request.getSession().setAttribute("errorMessage", "Missing property configuration parameters.");
				dispatcher.forward(request, response);
			}
		} catch (SQLException e) {
			log.error("Database error occurred while saving Item Specification: " + e.getMessage(), e);
			request.getSession().setAttribute("errorMessage", "A database error occurred. Your changes were safely rolled back.");
			dispatcher.forward(request, response);
		} catch (Exception e) {
			log.error("An unexpected error occurred: " + e.getMessage(), e);
			request.getSession().setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
			dispatcher.forward(request, response);
		}
	}
}