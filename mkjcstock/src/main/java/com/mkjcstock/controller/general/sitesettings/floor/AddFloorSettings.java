package com.mkjcstock.controller.general.sitesettings.floor;
	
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

import com.mkjcstock.bean.general.sitesettings.floor.FloorSettingsBean;
import com.mkjcstock.service.general.sitesettings.floor.FloorSettingsService;

@WebServlet("/AddFloorSettings")
public class AddFloorSettings extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(AddFloorSettings.class);
    
    public AddFloorSettings() {
        super();
    }
    
    // doGet method remains the same - it's good practice to reject GET if not supported
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for this URL.");
        log.warn("GET request attempted on AddAcademicYear, which only supports POST.");
    }
    

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	
        FloorSettingsService blockService = new FloorSettingsService();
        FloorSettingsBean blockNameBean = new FloorSettingsBean(); 
        String jspPath = "/WEB-INF/portal/floorsettings.jsp"; 
        RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);

        // Retrieve parameters early
        String floorname = request.getParameter("floorname");
        String bloid = request.getParameter("bloid");
        String description = request.getParameter("description");
        String status = "active"; // Default status, ensure this is intended

        try {
            
            if (floorname == null || floorname.isEmpty()) { // Use .trim() to handle whitespace
                log.warn("Attempt to add Floor Name with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Floor Name cannot be empty.");
                dispatcher.forward(request, response);
                return; 
                
            } 
            else if (bloid == null || bloid.isEmpty()) {
                log.warn("Attempt to add another name of floor name with empty or null name.");
                request.getSession().setAttribute("errorMessage", "select any one block.");
                dispatcher.forward(request, response);
                return;
            }
            
            else if (description == null || description.isEmpty()) {
                log.warn("Attempt to add Floor Name description with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Floor name description cannot be empty.");
                dispatcher.forward(request, response);
                return;
            }
           
            blockNameBean.setFloorname(floorname);
            blockNameBean.setBloid(bloid);
            blockNameBean.setDescription(description);
            blockNameBean.setStatus(status);
            
            FloorSettingsBean createdBean = blockService.createNewFloorName(blockNameBean);

            // --- Process Service Response ---
            if (createdBean != null && createdBean.getBloid() != null) {
                log.info("Successfully added Floor Name: " + floorname + " with ID: " + createdBean.getBloid());
                request.getSession().setAttribute("successMessage", floorname + " (ID: " + createdBean.getBloid() + ") added successfully!");
                // No redirect here because you are forwarding to a JSP for display
                dispatcher.forward(request, response);
            } else {
                // This block handles cases where service doesn't throw but fails (e.g., DB insertion failed silently)
                log.error("Failed to create Floor name, service returned null or unpopulated bean for name: " + floorname);
                request.getSession().setAttribute("errorMessage", "Failed to add Floor or Block name "+floorname+" already exists Please try again.");
                dispatcher.forward(request, response);
            }
        } catch (IllegalArgumentException e) {
            // Catches validation errors or other specific business logic errors from the service layer
            log.warn("Validation error during floor name creation: " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", e.getMessage());
            dispatcher.forward(request, response);
        } catch (SQLException e) { // Explicitly catch SQLException if your service might throw it
            log.error("Database error occurred while adding floor name '" + floorname + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "A database error occurred. Please try again later or contact support.");
            dispatcher.forward(request, response);
        } catch (Exception e) { // Catch any other unexpected runtime exceptions
            log.error("An unexpected error occurred while adding floor name '" + floorname + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
            dispatcher.forward(request, response);
        }
        }
}