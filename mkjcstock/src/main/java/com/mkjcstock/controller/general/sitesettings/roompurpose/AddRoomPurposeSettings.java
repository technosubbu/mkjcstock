package com.mkjcstock.controller.general.sitesettings.roompurpose;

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

import com.mkjcstock.bean.general.sitesettings.room.RoomSettingsBean;
import com.mkjcstock.service.general.sitesettings.roompurpose.RoomPurposeSettingsService;

@WebServlet("/AddRoomPurposeSettings")
public class AddRoomPurposeSettings extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(AddRoomPurposeSettings.class);
    
    public AddRoomPurposeSettings() {
        super();
    }
    
    // doGet method remains the same - it's good practice to reject GET if not supported
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for this URL.");
        log.warn("GET request attempted on AddAcademicYear, which only supports POST.");
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	
        RoomPurposeSettingsService blockService = new RoomPurposeSettingsService();
        RoomSettingsBean blockNameBean = new RoomSettingsBean(); 
        String jspPath = "/WEB-INF/portal/roompurposesettings.jsp"; 
        RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);

        // Retrieve parameters early
        String roompurpose = request.getParameter("roompurpose");
        String description = request.getParameter("description");
        String status = "active"; // Default status, ensure this is intended

        try {
            
            if (roompurpose == null || roompurpose.isEmpty()) { // Use .trim() to handle whitespace
                log.warn("Attempt to add Room Purpose with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Room Purpose cannot be empty.");
                dispatcher.forward(request, response);
                return; 
            } 
                       
            else if (description == null || description.isEmpty()) {
                log.warn("Attempt to add Room Purpose description with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Room Purpose description cannot be empty.");
                dispatcher.forward(request, response);
                return;
            }
           
            blockNameBean.setRoompurpose(roompurpose);
            blockNameBean.setDescription(description);
            blockNameBean.setStatus(status);
            
            RoomSettingsBean createdBean = blockService.createNewRoomPurpose(blockNameBean);

            // --- Process Service Response ---
            if (createdBean != null && createdBean.getRpid() != null) {
                log.info("Successfully added Room purpose: " + roompurpose + " with ID: " + createdBean.getRpid());
                request.getSession().setAttribute("successMessage", roompurpose + " (ID: " + createdBean.getRpid() + ") added successfully!");
                // No redirect here because you are forwarding to a JSP for display
                dispatcher.forward(request, response);
            } else {
                // This block handles cases where service doesn't throw but fails (e.g., DB insertion failed silently)
                log.error("Failed to create Room Purpose, service returned null or unpopulated bean for name: " + roompurpose);
                request.getSession().setAttribute("errorMessage", "Failed to add Room purpose -  "+roompurpose+" already exists Please try again.");
                dispatcher.forward(request, response);
            }
        } catch (IllegalArgumentException e) {
            // Catches validation errors or other specific business logic errors from the service layer
            log.warn("Validation error during room purpose creation: " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", e.getMessage());
            dispatcher.forward(request, response);
        } catch (SQLException e) { // Explicitly catch SQLException if your service might throw it
            log.error("Database error occurred while adding Room purpose '" + roompurpose + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "A database error occurred. Please try again later or contact support.");
            dispatcher.forward(request, response);
        } catch (Exception e) { // Catch any other unexpected runtime exceptions
            log.error("An unexpected error occurred while adding room purpose '" + roompurpose + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
            dispatcher.forward(request, response);
        }
        }
}