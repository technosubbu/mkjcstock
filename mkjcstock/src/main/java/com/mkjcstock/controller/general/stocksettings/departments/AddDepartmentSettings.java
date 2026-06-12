package com.mkjcstock.controller.general.stocksettings.departments;
	
import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.stocksettings.departments.DepartmentSettingsBean;
import com.mkjcstock.service.general.stocksettings.departments.DepartmentSettingsService;

@WebServlet("/AddDepartmentSettings")
public class AddDepartmentSettings extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(AddDepartmentSettings.class);
    
    public AddDepartmentSettings() {
        super();
    }
    
    // doGet method remains the same - it's good practice to reject GET if not supported
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for this URL.");
        log.warn("GET request attempted on AddAcademicYear, which only supports POST.");
    }
    

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	
        DepartmentSettingsService departmentService = new DepartmentSettingsService();
        DepartmentSettingsBean departmentBean = new DepartmentSettingsBean(); 
        String jspPath = "/WEB-INF/portal/departmentsettings.jsp"; 
        RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);

        // Retrieve parameters early
        String departmentname = request.getParameter("departmentname");
        String depcode = request.getParameter("depcode");
        String description = request.getParameter("description");
        String status = "active"; // Default status, ensure this is intended

        try {
            
            if (departmentname == null || departmentname.isEmpty()) { // Use .trim() to handle whitespace
                log.warn("Attempt to add Department Name with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Department Name cannot be empty.");
                dispatcher.forward(request, response);
                return; 
            
            } 
            			
            else if (depcode == null || !depcode.matches("^[A-Z]{4}$")) { 
                log.warn("Attempt to add Department with an invalid code: " + depcode); 
                
                request.getSession().setAttribute(
                    "errorMessage", 
                    "Department code must be exactly 4 capital letters (A-Z) with no spaces or numbers."
                ); 
                
                dispatcher.forward(request, response); 
                return; 
            }
            
            else if (description == null || description.isEmpty()) {
                log.warn("Attempt to add Department Name description with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Department name description cannot be empty.");
                dispatcher.forward(request, response);
                return;
            }
           
            departmentBean.setDepartmentname(departmentname);
            departmentBean.setDepcode(depcode);
            departmentBean.setDescription(description);
            departmentBean.setStatus(status);
            
            DepartmentSettingsBean createdBean = departmentService.createNewService(departmentBean);

            // --- Process Service Response ---
            if (createdBean != null && createdBean.getDepid() != null) {
                log.info("Successfully added Department Name: " + departmentname + " with ID: " + createdBean.getDepid());
                request.getSession().setAttribute("successMessage", departmentname + " (ID: " + createdBean.getDepid() + ") added successfully!");
                // No redirect here because you are forwarding to a JSP for display
                dispatcher.forward(request, response);
            } else {
                // This block handles cases where service doesn't throw but fails (e.g., DB insertion failed silently)
                log.error("Failed to create Department name, service returned null or unpopulated bean for name: " + departmentname);
                request.getSession().setAttribute("errorMessage", "Failed to add department "
                		+ "code "+depcode+" or Department name "+departmentname+" already exists Please try again.");
                dispatcher.forward(request, response);
            }
        } catch (IllegalArgumentException e) {
            // Catches validation errors or other specific business logic errors from the service layer
            log.warn("Validation error during Department name creation: " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", e.getMessage());
            dispatcher.forward(request, response);
        } catch (SQLException e) { // Explicitly catch SQLException if your service might throw it
            log.error("Database error occurred while adding Department name '" + departmentname + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "A database error occurred. Please try again later or contact support.");
            dispatcher.forward(request, response);
        } catch (Exception e) { // Catch any other unexpected runtime exceptions
            log.error("An unexpected error occurred while adding department name '" + departmentname + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
            dispatcher.forward(request, response);
        }
        }
}