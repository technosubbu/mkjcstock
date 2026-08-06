package com.mkjcstock.controller.general.invoice.invexpense;

import java.io.BufferedReader;
import java.io.IOException;
import java.sql.SQLException;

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

import com.mkjcstock.bean.general.accounts.settings.IncomExpendSettingsBean;
import com.mkjcstock.service.general.accounts.settings.IncExpenSettngsService;

@WebServlet("/AddInvoiceExpenseDetals")

public class AddInvoiceExpenseDetals extends HttpServlet {

	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(AddInvoiceExpenseDetals.class);
	private static final String JSP_PATH = "/WEB-INF/portal/enterexpenditureterms.jsp";

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
		HttpSession session = request.getSession(false);
		
		String username = "unknown";
		if (session != null && session.getAttribute("username") != null) {
			username = (String) session.getAttribute("username");
		}
		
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
		
        String acadid = dataObject.get("acadid").getAsString();
        String depid = dataObject.get("depid").getAsString();
        String qureid= dataObject.get("qureid").getAsString();
        String expensecate = dataObject.get("inexid").getAsString();
        String selexcategory=dataObject.get("selexcategory").getAsString();
        String expnamt = dataObject.get("expnamt").getAsString();
        String description = dataObject.get("description").getAsString();
        String status = dataObject.get("accsetstatus").getAsString();
	        
		try {
			if (acadid.isEmpty() || "null".equalsIgnoreCase(acadid)) {
                request.getSession().setAttribute("errorMessage", "Select appropriate Academic Year.");
                dispatcher.forward(request, response);
                return;
            }
            if (depid.isEmpty() || "null".equalsIgnoreCase(depid)) {
                request.getSession().setAttribute("errorMessage", "Select appropriate Department.");
                dispatcher.forward(request, response);
                return;
            }
            if (qureid.isEmpty() || "null".equalsIgnoreCase(qureid)) {
                request.getSession().setAttribute("errorMessage", "Select appropriate Quotation.");
                dispatcher.forward(request, response);
                return;
            }
            if (expensecate.isEmpty() || "null".equalsIgnoreCase(expensecate)) {
                request.getSession().setAttribute("errorMessage", "Select appropriate Expense Category.");
                dispatcher.forward(request, response);
                return;
            }
            if (selexcategory.isEmpty() || "null".equalsIgnoreCase(selexcategory)) {
                request.getSession().setAttribute("errorMessage", "Empty category values or Refresh and try again.");
                dispatcher.forward(request, response);
                return;
            }
            if (expnamt.isEmpty() || "null".equalsIgnoreCase(expnamt)) {
                request.getSession().setAttribute("errorMessage", "Enter appropriate expense amount.");
                dispatcher.forward(request, response);
                return;
            }
            if (description.isEmpty() || "null".equalsIgnoreCase(description)) {
                request.getSession().setAttribute("errorMessage", "Enter the proper description");
                dispatcher.forward(request, response);
                return;
            }
            if (status.isEmpty() || "null".equalsIgnoreCase(status)) {
                request.getSession().setAttribute("errorMessage", "Refresh and try again.");
                dispatcher.forward(request, response);
                return;
            }
						
			IncomExpendSettingsBean bean = new IncomExpendSettingsBean();
			
			bean.setAcadid(acadid);
			bean.setDepid(depid);
			bean.setQureid(qureid);
			bean.setInexid(expensecate);
			bean.setExpensecategory(selexcategory);
			bean.setExpenseamt(expnamt);
			bean.setDescription(description);
			bean.setStatus(status);
			bean.setUsername(username);
			
			IncExpenSettngsService vdrInvService=new IncExpenSettngsService();
			IncomExpendSettingsBean invoiceBean = vdrInvService.addInvoiceExpenseDetails(bean);
                          
         // --- Process Service Response ---
            if (invoiceBean != null && invoiceBean.getInvexid()!= null) {
                log.info("Successfully added Accounting Type and category informations " + invoiceBean.getInvexid());
                request.getSession().setAttribute("successMessage","Successfully added Accounting Type and category ("+invoiceBean.getInvexid() + ") added successfully!");
                // No redirect here because you are forwarding to a JSP for display
                dispatcher.forward(request, response);
            } else {
                // This block handles cases where service doesn't throw but fails (e.g., DB insertion failed silently)
                log.error("Failed to create Accounting Type and category informations :, "
                		+ "service returned null or unpopulated bean for name: " );
                request.getSession().setAttribute("errorMessage", "Failed to add Accounting Type and category informations:"
                		+" already exists Please try again.");
                dispatcher.forward(request, response);
            }
        		} catch (IllegalArgumentException e) {
            // Catches validation errors or other specific business logic errors from the service layer
            log.warn("Validation error during Accounting Type and category informations: creation: " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", e.getMessage());
            dispatcher.forward(request, response);
        		} catch (SQLException e) { // Explicitly catch SQLException if your service might throw it
            log.error("Database error occurred while adding Accounting Type and category informations: '"  + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "A database error occurred. "
            		+ "Please try again later or contact support.");
            dispatcher.forward(request, response);
        } catch (Exception e) { // Catch any other unexpected runtime exceptions
            log.error("An unexpected error occurred while adding Accounting Type and category informations: '" + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", 
            		"An unexpected error occurred. Please contact support.");
            dispatcher.forward(request, response);
        }
        }
}