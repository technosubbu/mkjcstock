package com.mkjcstock.controller.general.accounts.quotationregister;
	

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

import com.mkjcstock.bean.quotation.register.QuotationRegisterBean;
import com.mkjcstock.service.quotation.quotationregister.QuotationRegisterService;

@WebServlet("/AddQuotationRegisterSettings")
public class AddQuotationRegisterSettings extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(AddQuotationRegisterSettings.class);
    
    public AddQuotationRegisterSettings() {
        super();
    }
       
    // doGet method remains the same - it's good practice to reject GET if not supported
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for this URL.");
        log.warn("GET request attempted on Add User Profiles, which only supports POST.");
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	
    	QuotationRegisterService quoteNoService = new QuotationRegisterService();
    	QuotationRegisterBean quoteNoBean = new QuotationRegisterBean(); 
        String jspPath = "/WEB-INF/portal/quoteregsettings.jsp"; 
        
        RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
        HttpSession sessionobj=request.getSession(false);
        String settedusername=(sessionobj!=null)?
        		(String)sessionobj.getAttribute("username")
        		:"unknownUser";
        
        // Retrieve parameters early
        String acadid = request.getParameter("acadid");
        String depid=request.getParameter("depid");
        String romid=request.getParameter("romid");
        String rpid=request.getParameter("rpid");
        String quoteno=request.getParameter("quoteno");
        String totamt = request.getParameter("totalamount");
        String description = request.getParameter("description");
        String status = "active"; 
        
        try {
            
            if (acadid == null || acadid.isEmpty()) { // Use .trim() to handle whitespace
                log.warn("Attempt to add Quotation with empty details acadid.");
                request.getSession().setAttribute("errorMessage", "Select which academic year or value cannot be empty.");
                dispatcher.forward(request, response);
                return; 
            } 
            			
            else if (depid == null || depid.isEmpty()) { 
                log.warn("Attempt to add Department Id with an invalid code: " + depid); 
                
                request.getSession().setAttribute(
                    "errorMessage", 
                    "select the concern department."
                ); 
                
                dispatcher.forward(request, response); 
                return; 
            }
            
            else if (romid == null || romid.isEmpty()) { 
                log.warn("Attempt to add Quotation Register with an invalid code: " + romid); 
                
                request.getSession().setAttribute(
                    "errorMessage", 
                    "Quotation Register's room must be a valid value."
                ); 
                
                dispatcher.forward(request, response); 
                return; 
            }
            
            else if (rpid == null || rpid.isEmpty()) { 
                log.warn("Attempt to add Room Purpose with an invalid code: " + rpid); 
                
                request.getSession().setAttribute(
                    "errorMessage", 
                    "Quotation Register's room purpose must be a any one value."
                ); 
                
                dispatcher.forward(request, response); 
                return; 
            }
            else if (quoteno == null || quoteno.isEmpty()) { 
                log.warn("Attempt to add Quotation Number with an invalid code: " + quoteno); 
                
                request.getSession().setAttribute(
                    "errorMessage", 
                    "Quotation Number must be some value."
                ); 
                
                dispatcher.forward(request, response); 
                return; 
            }
            
            else if (totamt == null || totamt.isEmpty()) { 
                log.warn("Attempt to add Quotation Number with an invalid code: " + totamt); 
                
                request.getSession().setAttribute(
                    "errorMessage", 
                    "Quotation Register with invalid total amount must be some value."
                ); 
                
                dispatcher.forward(request, response); 
                return; 
            }
            
            else if (description == null || description.isEmpty()) {
                log.warn("Attempt to add Quotation description with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Quotation register  "
                		+ "description cannot be empty.");
                dispatcher.forward(request, response);
                return;
            }
                    
            
            quoteNoBean.setAcadid(acadid);
            quoteNoBean.setDepid(depid);
            quoteNoBean.setRomid(romid);
            quoteNoBean.setRpid(rpid);
            quoteNoBean.setQuotationno(quoteno);
            quoteNoBean.setTotalamount(totamt);
            
            quoteNoBean.setUsername(settedusername);
            quoteNoBean.setDescription(description);
            quoteNoBean.setStatus(status);
            
            QuotationRegisterBean createdBean = quoteNoService.createNewQuotation(quoteNoBean);

            // --- Process Service Response ---
            if (createdBean != null && createdBean.getQureid() != null) {
                log.info("Successfully added Quotation Register: " + quoteno + " with ID: " + createdBean.getQureid());
                request.getSession().setAttribute("successMessage", quoteno + " (ID: " 
                + createdBean.getQureid() + ") added successfully!");
                // No redirect here because you are forwarding to a JSP for display
                dispatcher.forward(request, response);
            } else {
                // This block handles cases where service doesn't throw but fails (e.g., DB insertion failed silently)
                log.error("Failed to create Quotation Register:, "
                		+ "service returned null or unpopulated bean for name: " + quoteno);
                request.getSession().setAttribute("errorMessage", "Failed to add Quotation Register:"
                		+ quoteno+" already exists Please try again.");
                dispatcher.forward(request, response);
            }
        } catch (IllegalArgumentException e) {
            // Catches validation errors or other specific business logic errors from the service layer
            log.warn("Validation error during Quotation Register: creation: " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", e.getMessage());
            dispatcher.forward(request, response);
        } catch (SQLException e) { // Explicitly catch SQLException if your service might throw it
            log.error("Database error occurred while adding Quotation Register: '" + quoteno + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "A database error occurred. "
            		+ "Please try again later or contact support.");
            dispatcher.forward(request, response);
        } catch (Exception e) { // Catch any other unexpected runtime exceptions
            log.error("An unexpected error occurred while adding Quotation Register: '" + quoteno + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", 
            		"An unexpected error occurred. Please contact support.");
            dispatcher.forward(request, response);
        }
        }
}