package com.mkjcstock.controller.general.academicyear;
	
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

import com.mkjcstock.bean.general.academicyear.AcademicYearBean;
import com.mkjcstock.service.general.academicyear.AcademicYearService;
	
@WebServlet("/AddAcademicYear")
public class AddAcademicYear extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(AddAcademicYear.class);
    String jspPath = "/WEB-INF/portal/academicyear.jsp"; 
    
    public AddAcademicYear() {
        super();
    }
    
    // doGet method remains the same - it's good practice to reject GET if not supported
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for this URL.");
        log.warn("GET request attempted on AddAcademicYear, which only supports POST.");
    }
    
    @Override // Good practice to use @Override when overriding methods
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
		/*
		 * if (!request.isUserInRole("admin")) {
		 * response.sendError(HttpServletResponse.SC_FORBIDDEN,
		 * "Only admins can add data.");
		 * request.getSession().setAttribute("errorMessage",
		 * "Only admins can add data"); dispatcher.forward(request, response); return;
		 * 
		 * }
		 */
    	
        AcademicYearService academicYearService = new AcademicYearService();
        AcademicYearBean academicYearBean = new AcademicYearBean(); 
       

        // Retrieve parameters early
        String academicyear = request.getParameter("academicyear");
        String description = request.getParameter("description");
        String status = "inactive"; // Default status, ensure this is intended

        try {
            
            if (academicyear == null || academicyear.isEmpty()) { // Use .trim() to handle whitespace
                log.warn("Attempt to add academic year with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Academic year cannot be empty.");
                dispatcher.forward(request, response);
                return; 
            } else if (description == null || description.isEmpty()) {
                log.warn("Attempt to add academic year description with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Academic year description cannot be empty.");
                dispatcher.forward(request, response);
                return;
            }

            
            academicYearBean.setAcademicyear(academicyear);
            academicYearBean.setDescription(description);
            academicYearBean.setStatus(status);

            
            AcademicYearBean createdBean = academicYearService.createNewAcademicYear(academicYearBean);

            // --- Process Service Response ---
            if (createdBean != null && createdBean.getAcadid() != null) {
                log.info("Successfully added Academic Year: " + academicyear + " with ID: " + createdBean.getAcadid());
                request.getSession().setAttribute("successMessage", academicyear + " (ID: " + createdBean.getAcadid() + ") added successfully!");
                // No redirect here because you are forwarding to a JSP for display
                dispatcher.forward(request, response);
            } else {
                // This block handles cases where service doesn't throw but fails (e.g., DB insertion failed silently)
                log.error("Failed to create Academic Year, service returned null or unpopulated bean for name: " + academicyear);
                request.getSession().setAttribute("errorMessage", "Failed to add academic year or Academic Year "+academicyear+" already exists Please try again.");
                dispatcher.forward(request, response);
            }

        } catch (IllegalArgumentException e) {
            // Catches validation errors or other specific business logic errors from the service layer
            log.warn("Validation error during academic year creation: " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", e.getMessage());
            dispatcher.forward(request, response);
        } catch (SQLException e) { // Explicitly catch SQLException if your service might throw it
            log.error("Database error occurred while adding academic year '" + academicyear + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "A database error occurred. Please try again later or contact support.");
            dispatcher.forward(request, response);
        } catch (Exception e) { // Catch any other unexpected runtime exceptions
            log.error("An unexpected error occurred while adding academic year '" + academicyear + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
            dispatcher.forward(request, response);
        }
        }
}