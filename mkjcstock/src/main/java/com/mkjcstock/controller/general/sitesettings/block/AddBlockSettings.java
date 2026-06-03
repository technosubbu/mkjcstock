package com.mkjcstock.controller.general.sitesettings.block;
	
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

import com.mkjcstock.bean.general.sitesettings.block.BlockSettingsBean;
import com.mkjcstock.service.general.sitesettings.block.BlockSettingsService;

@WebServlet("/AddBlockSettings")
public class AddBlockSettings extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(AddBlockSettings.class);
    
    public AddBlockSettings() {
        super();
    }
    
    // doGet method remains the same - it's good practice to reject GET if not supported
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for this URL.");
        log.warn("GET request attempted on AddAcademicYear, which only supports POST.");
    }
    

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	
        BlockSettingsService blockService = new BlockSettingsService();
        BlockSettingsBean blockNameBean = new BlockSettingsBean(); 
        String jspPath = "/WEB-INF/portal/blocksettings.jsp"; 
        RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);

        // Retrieve parameters early
        String blockname = request.getParameter("blockname");
        String alias = request.getParameter("alias");
        String description = request.getParameter("description");
        String status = "inactive"; // Default status, ensure this is intended

        try {
            
            if (blockname == null || blockname.isEmpty()) { // Use .trim() to handle whitespace
                log.warn("Attempt to add Block Name with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Block Name cannot be empty.");
                dispatcher.forward(request, response);
                return; 
                
            } 
            else if (alias == null || alias.isEmpty()) {
                log.warn("Attempt to add another name of block name with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Alias cannot be empty.");
                dispatcher.forward(request, response);
                return;
            }
            
            else if (description == null || description.isEmpty()) {
                log.warn("Attempt to add Block Name description with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Block name description cannot be empty.");
                dispatcher.forward(request, response);
                return;
            }
           
            blockNameBean.setBlockname(blockname);
            blockNameBean.setAlias(alias);
            blockNameBean.setDescription(description);
            blockNameBean.setStatus(status);
            
            BlockSettingsBean createdBean = blockService.createNewBlockName(blockNameBean);

            // --- Process Service Response ---
            if (createdBean != null && createdBean.getBloid() != null) {
                log.info("Successfully added Block Name: " + blockname + " with ID: " + createdBean.getBloid());
                request.getSession().setAttribute("successMessage", blockname + " (ID: " + createdBean.getBloid() + ") added successfully!");
                // No redirect here because you are forwarding to a JSP for display
                dispatcher.forward(request, response);
            } else {
                // This block handles cases where service doesn't throw but fails (e.g., DB insertion failed silently)
                log.error("Failed to create Block name, service returned null or unpopulated bean for name: " + blockname);
                request.getSession().setAttribute("errorMessage", "Failed to add academic year or Block name "+blockname+" already exists Please try again.");
                dispatcher.forward(request, response);
            }
        } catch (IllegalArgumentException e) {
            // Catches validation errors or other specific business logic errors from the service layer
            log.warn("Validation error during block name creation: " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", e.getMessage());
            dispatcher.forward(request, response);
        } catch (SQLException e) { // Explicitly catch SQLException if your service might throw it
            log.error("Database error occurred while adding block name '" + blockname + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "A database error occurred. Please try again later or contact support.");
            dispatcher.forward(request, response);
        } catch (Exception e) { // Catch any other unexpected runtime exceptions
            log.error("An unexpected error occurred while adding block name '" + blockname + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
            dispatcher.forward(request, response);
        }
        }
}