package com.mkjcstock.controller.general.sitesettings.room;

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
import com.mkjcstock.service.general.sitesettings.room.RoomSettingsService;

@WebServlet("/AddRoomSettings")
public class AddRoomSettings extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(AddRoomSettings.class);
    
    public AddRoomSettings() {
        super();
    }
    
    // doGet method remains the same - it's good practice to reject GET if not supported
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for this URL.");
        log.warn("GET request attempted on AddRoom, which only supports POST.");
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	
        RoomSettingsService blockService = new RoomSettingsService();
        RoomSettingsBean blockNameBean = new RoomSettingsBean(); 
        
        String jspPath = "/WEB-INF/portal/roomsettings.jsp"; 
        RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
        
        // Retrieve parameters early
        String blockname = request.getParameter("blockname");
        String floorname = request.getParameter("floorname");
        String roompurpose = request.getParameter("roompurpose");
        String roomnumber = request.getParameter("roomnumber");
        String description = request.getParameter("description");
        String status = "active"; // Default status, ensure this is intended

        try {
            
        	 if (blockname == null || blockname.isEmpty()) { // Use .trim() to handle whitespace
                 log.warn("Attempt to add Room number but block name value with empty or null name.");
                 request.getSession().setAttribute("errorMessage", "Block Name cannot be empty.");
                 dispatcher.forward(request, response);
                 return; 
             } 
        	
        	 else if (floorname == null || floorname.isEmpty()) { // Use .trim() to handle whitespace
                 log.warn("Attempt to add Room number but floor name value with empty or null name.");
                 request.getSession().setAttribute("errorMessage", "Floor Name cannot be empty.");
                 dispatcher.forward(request, response);
                 return; 
             }
        	 
        	 else if (roompurpose == null || roompurpose.isEmpty()) { // Use .trim() to handle whitespace
                 log.warn("Attempt to add Room number but room purpose value with empty or null name.");
                 request.getSession().setAttribute("errorMessage", "Purpose of Room cannot be empty.");
                 dispatcher.forward(request, response);
                 return; 
             }
        	 
        	 else if (roomnumber == null || roomnumber.isEmpty()) { // Use .trim() to handle whitespace
                log.warn("Attempt to add Room number and its value with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Room number cannot be empty.");
                dispatcher.forward(request, response);
                return; 
            } 
                       
             else if (description == null || description.isEmpty()) {
                log.warn("Attempt to add Room number's description with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Room Number's description cannot be empty.");
                dispatcher.forward(request, response);
                return;
            }
        	 
        	blockNameBean.setBloid(blockname);
        	blockNameBean.setFloid(floorname);
        	blockNameBean.setRpid(roompurpose);
            blockNameBean.setRoomnumber(roomnumber);
            blockNameBean.setDescription(description);
            blockNameBean.setStatus(status);
            
            System.out.println("Bloid: "+blockname+" floorname: "+floorname+""
            		+ " roompurpose: "+roompurpose+" Room Number: "+roomnumber
            		+" Description: "+description+" status: "+status);
            RoomSettingsBean createdBean = blockService.createNewRoom(blockNameBean);

            // --- Process Service Response ---
            if (createdBean != null && createdBean.getRomid() != null) {
                log.info("Successfully added Room Number: " + roomnumber + " with ID: " + createdBean.getRomid());
                request.getSession().setAttribute("successMessage", roomnumber + " (ID: " + createdBean.getRomid() + ") added successfully!");
                // No redirect here because you are forwarding to a JSP for display
                dispatcher.forward(request, response);
            } else {
                // This block handles cases where service doesn't throw but fails (e.g., DB insertion failed silently)
                log.error("Failed to create Room Number, service returned null or unpopulated bean for name: " + roomnumber);
                request.getSession().setAttribute("errorMessage", "Failed to add Room number -  "+roomnumber+" already exists Please try again.");
                dispatcher.forward(request, response);
            }
        } catch (IllegalArgumentException e) {
            // Catches validation errors or other specific business logic errors from the service layer
            log.warn("Validation error during room number creation: " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", e.getMessage());
            dispatcher.forward(request, response);
        } catch (SQLException e) { // Explicitly catch SQLException if your service might throw it
            log.error("Database error occurred while adding Room number '" + roomnumber + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "A database error occurred. Please try again later or contact support.");
            dispatcher.forward(request, response);
        } catch (Exception e) { // Catch any other unexpected runtime exceptions
            log.error("An unexpected error occurred while adding room number '" + roomnumber + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
            dispatcher.forward(request, response);
        }
        }
}