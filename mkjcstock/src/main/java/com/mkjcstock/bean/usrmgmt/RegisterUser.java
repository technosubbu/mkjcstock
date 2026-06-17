package com.mkjcstock.bean.usrmgmt;
	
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

import com.mkjcstock.bean.general.userprofilesettings.StockUserProfileBean;
import com.mkjcstock.controller.cryptTool.CryptUtil;
import com.mkjcstock.service.general.stocksettings.userprofiles.StockUserProfilesService;
	
@WebServlet("/RegisterUser")
public class RegisterUser extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(RegisterUser.class);
    
    public RegisterUser() {
        super();
    }
    
    // doGet method remains the same - it's good practice to reject GET if not supported
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for this URL.");
        log.warn("GET request attempted on Register user, which only supports POST.");
    }
    
    @Override // Good practice to use @Override when overriding methods
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	
    	StockUserProfilesService registerService = new StockUserProfilesService();
    	StockUserProfileBean userBean = new StockUserProfileBean(); 
        String jspPath = "/WEB-INF/portal/signup.jsp"; 
        RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);

        // Retrieve parameters early
        String role=request.getParameter("type");
        String staffname = request.getParameter("mkjcuserstaffname");
        String username=request.getParameter("mkjcuseruser");
        String useremail=request.getParameter("userEmail");
        String password=request.getParameter("userpassword");
        String cpassword=request.getParameter("ccpassword");
        String hashedPassword = CryptUtil.encode(cpassword);
        String description = request.getParameter("description");
        String status = "inactive"; // Default status, ensure this is intended

        try {
            if(role==null || role.isEmpty())
            {
            	log.warn("Attempt to add Register the user with empty role or null.");
                request.getSession().setAttribute("errorMessage", "Role cannot be empty.");
                dispatcher.forward(request, response);
                return; 
            }
        	
        	else if (staffname == null || staffname.isEmpty()) { // Use .trim() to handle whitespace
                log.warn("Attempt to add Register the user with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Staff name cannot be empty.");
                dispatcher.forward(request, response);
                return; 
            } 
            else if (username == null || username.isEmpty()) { // Use .trim() to handle whitespace
                log.warn("Attempt to add Register the user with empty or null name.");
                request.getSession().setAttribute("errorMessage", "User name cannot be empty.");
                dispatcher.forward(request, response);
                return; 
            } 
            else if (useremail == null || useremail.isEmpty()) { // Use .trim() to handle whitespace
                log.warn("Attempt to add Register the user with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Email id cannot be empty.");
                dispatcher.forward(request, response);
                return; 
            } 
            else if (password == null || password.isEmpty()) { // Use .trim() to handle whitespace
                log.warn("Attempt to add Register the user with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Password cannot be empty.");
                dispatcher.forward(request, response);
                return; 
            } 
            else if (!password.equals(cpassword))
            {
                request.getSession().setAttribute(
                    "errorMessage",
                    "Password and Confirm Password do not match.");
                dispatcher.forward(request, response);
                return;
            }
            
            else if(password==cpassword)
            {
            	 log.warn("Attempt to add academic year description with empty or null name.");
                 request.getSession().setAttribute("errorMessage", "Both Password and Confirm Password not matched.");
                 dispatcher.forward(request, response);
                 return;
            }
                      
            userBean.setUsertype(role);
            userBean.setStaffname(staffname);
            userBean.setUsername(username);
            userBean.setPassword(hashedPassword);
            userBean.setEmailid(useremail);

            StockUserProfileBean createdBean = registerService.createNewService(userBean);

            // --- Process Service Response ---
            if (createdBean != null && createdBean.getUserid() != null) {
                log.info("Successfully added Register User Name: " + username + " with ID: " + createdBean.getUserid());
                request.getSession().setAttribute("successMessage", username + " (ID: " 
                + createdBean.getUserid() + ") Register successfully. Please wait for activation.!");
                // No redirect here because you are forwarding to a JSP for display
                dispatcher.forward(request, response);
            } else {
                // This block handles cases where service doesn't throw but fails (e.g., DB insertion failed silently)
                log.error("Failed to create Stock User name, "
                		+ "service returned null or unpopulated bean for name: " + username);
                request.getSession().setAttribute("errorMessage", "Failed to Register user name"
                		+ username+" already exists (or) Please wait for activation.");
                dispatcher.forward(request, response);
            }
        } catch (IllegalArgumentException e) {
            // Catches validation errors or other specific business logic errors from the service layer
            log.warn("Validation error during Register user name creation: " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", e.getMessage());
            dispatcher.forward(request, response);
        } catch (SQLException e) { // Explicitly catch SQLException if your service might throw it
            log.error("Database error occurred while adding Register user name '" + username + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "A database error occurred. "
            		+ "Please try again later or contact support.");
            dispatcher.forward(request, response);
        } catch (Exception e) { // Catch any other unexpected runtime exceptions
            log.error("An unexpected error occurred while Register user name '" + username + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", 
            		"An unexpected error occurred. Please contact support.");
            dispatcher.forward(request, response);
        }
    }
}