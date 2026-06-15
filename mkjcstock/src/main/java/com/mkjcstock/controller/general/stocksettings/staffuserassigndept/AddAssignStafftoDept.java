package com.mkjcstock.controller.general.stocksettings.staffuserassigndept;
	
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

import com.mkjcstock.bean.general.assigndepartmenttouser.AssignUsertoDeptBean;
import com.mkjcstock.service.general.stocksettings.assignstafdept.AssignStaffintoDeptService;

@WebServlet("/AddAssignStafftoDept")
public class AddAssignStafftoDept extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(AddAssignStafftoDept.class);
    
    public AddAssignStafftoDept() {
        super();
    }
    
    // doGet method remains the same - it's good practice to reject GET if not supported
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for this URL.");
        log.warn("GET request attempted on AddAcademicYear, which only supports POST.");
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	
    	AssignStaffintoDeptService departmentService = new AssignStaffintoDeptService();
    	AssignUsertoDeptBean departmentBean = new AssignUsertoDeptBean(); 
        String jspPath = "/WEB-INF/portal/stockuserassigning.jsp"; 
        RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);

        // Retrieve parameters early
        String depid = request.getParameter("depid");
        String userid = request.getParameter("userid");
        String description = request.getParameter("description");
        String status = "active"; // Default status, ensure this is intended

        try {
            
            if (depid == null || depid.isEmpty()) { // Use .trim() to handle whitespace
                log.warn("Attempt to assign staff into Department with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Attempt to assign staff into Department Name cannot be empty.");
                dispatcher.forward(request, response);
                return; 
            
            } 
            			
            else if (userid == null || userid.isEmpty()) { 
                log.warn("Attempt to add assign staff into department with an invalid code: " + userid); 
                
                request.getSession().setAttribute(
                    "errorMessage", 
                    "Attempt to assign a staff into department. Select a proper user id."+userid
                ); 
                
                dispatcher.forward(request, response); 
                return; 
            }
            
            else if (description == null || description.isEmpty()) {
                log.warn("Attempt to assign a staff into Department. But, description with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Attempt to assign a staff into Department. "
                		+ "But description cannot be empty.");
                dispatcher.forward(request, response);
                return;
            }
           
            departmentBean.setUserid(userid);
            departmentBean.setDepid(depid);
            departmentBean.setDescription(description);
            departmentBean.setStatus(status);
            
            AssignUsertoDeptBean createdBean = departmentService.createNewService(departmentBean);

            // --- Process Service Response ---
            if (createdBean != null && createdBean.getUserid() != null) {
                log.info("Successfully Assigned user into Department with ID: " + createdBean.getUserid());
                request.getSession().setAttribute("successMessage", depid + " (ID: " + createdBean.getUserid() + ") assigned successfully!");
                // No redirect here because you are forwarding to a JSP for display
                dispatcher.forward(request, response);
            } else {
                // This block handles cases where service doesn't throw but fails (e.g., DB insertion failed silently)
                log.error("Failed to create assigned user into Department name, "
                		+ "service returned null or unpopulated bean for name: " + userid);
                request.getSession().setAttribute("errorMessage", "Failed to add user assigning into department "
                		+ userid+" or Department "+userid+" already assigned. Please try again.");
                dispatcher.forward(request, response);
            }
        } catch (IllegalArgumentException e) {
            // Catches validation errors or other specific business logic errors from the service layer
            log.warn("Validation error during user assigning : " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", e.getMessage());
            dispatcher.forward(request, response);
        } catch (SQLException e) { // Explicitly catch SQLException if your service might throw it
            log.error("Database error occurred while assining user into department " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "A database error occurred. Please try again later or contact support.");
            dispatcher.forward(request, response);
        } catch (Exception e) { // Catch any other unexpected runtime exceptions
            log.error("An unexpected error occurred while adding stock user into department '" + userid + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
            dispatcher.forward(request, response);
        }
        }
}