package com.mkjcstock.controller.general.stocksettings.genitemproperty;
	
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

import com.mkjcstock.bean.general.stocksettings.genericitemproperties.GenericItemPropertiesSettingsBean;
import com.mkjcstock.service.general.stocksettings.genitemproperty.GenItemPropertySettingsService;

@WebServlet("/AddGenericItemPropertySettings")
public class AddGenericItemPropertySettings extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(AddGenericItemPropertySettings.class);
    
    public AddGenericItemPropertySettings() {
        super();
    }
    
    // doGet method remains the same - it's good practice to reject GET if not supported
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for this URL.");
        log.warn("GET request attempted on AddAcademicYear, which only supports POST.");
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	
    	GenItemPropertySettingsService propertyService = new GenItemPropertySettingsService();
    	GenericItemPropertiesSettingsBean propertyBean = new GenericItemPropertiesSettingsBean(); 
    	
        String jspPath = "/WEB-INF/portal/genericitemproperties.jsp"; 
        RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);

        // Retrieve parameters early
        String genitemproperty = request.getParameter("genitemproperty");
        String description = request.getParameter("description");
        String status = "active"; // Default status, ensure this is intended
        HttpSession sessionobj=request.getSession(false);
        String settedusername=(sessionobj!=null)?
        		(String)sessionobj.getAttribute("username")
        		:"unknownUser";
        try {
            
            if (genitemproperty == null || genitemproperty.isEmpty()) { // Use .trim() to handle whitespace
                log.warn("Attempt to add Generic Item Property with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Generic Item Property cannot be empty.");
                dispatcher.forward(request, response);
                return; 
            } 
                       
            else if (description == null || description.isEmpty()) {
                log.warn("Attempt to add Generic Item Property description with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Generic Item Property description cannot be empty.");
                dispatcher.forward(request, response);
                return;
            }
           
            propertyBean.setPropertyname(genitemproperty);
            propertyBean.setDescription(description);
            propertyBean.setStatus(status);
            propertyBean.setUsername(settedusername);
            GenericItemPropertiesSettingsBean createdBean = propertyService.createNewGenItmProperty(propertyBean);
            // --- Process Service Response ---
            if (createdBean != null && createdBean.getGitpid() != null) {
                log.info("Successfully added Generic Item Property: " + genitemproperty + " with ID: " + createdBean.getGitpid());
                request.getSession().setAttribute("successMessage", genitemproperty + " "
                		+ "(ID: " + createdBean.getGitpid() + ") added successfully!");
                // No redirect here because you are forwarding to a JSP for display
                dispatcher.forward(request, response);
            } else {
                // This block handles cases where service doesn't throw but fails (e.g., DB insertion failed silently)
                log.error("Failed to create Generic Item Property, service returned null or unpopulated bean for name: " + genitemproperty);
                request.getSession().setAttribute("errorMessage", "Failed to add Generic Item Property "
                		+genitemproperty+" already exists Please try again.");
                dispatcher.forward(request, response);
            }
        } catch (IllegalArgumentException e) {
            // Catches validation errors or other specific business logic errors from the service layer
            log.warn("Validation error during Generic Item Property creation: " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", e.getMessage());
            dispatcher.forward(request, response);
        } catch (SQLException e) { // Explicitly catch SQLException if your service might throw it
            log.error("Database error occurred while adding Generic Item Property '" + genitemproperty + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "A database error occurred. Please try again later or contact support.");
            dispatcher.forward(request, response);
        } catch (Exception e) { // Catch any other unexpected runtime exceptions
            log.error("An unexpected error occurred while adding Generic Item Property'" + genitemproperty + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
            dispatcher.forward(request, response);
        }
        }
}