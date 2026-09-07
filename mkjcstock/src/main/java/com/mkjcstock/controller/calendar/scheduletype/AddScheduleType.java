package com.mkjcstock.controller.calendar.scheduletype;

import java.io.BufferedReader;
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

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import com.mkjcstock.bean.calendar.CalendarBean;
import com.mkjcstock.service.calendar.CalendarService;

@WebServlet("/AddScheduleType")
public class AddScheduleType extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(AddScheduleType.class);

	private static final String JSP_PATH = "/WEB-INF/portal/scheduletype.jsp";

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
		HttpSession session = request.getSession(false);
		String username = "unknown";
		if (session != null && session.getAttribute("username") != null) {
			username = (String) session.getAttribute("username");
		}
		
		 // --- 1. READ JSON PAYLOAD ---
        StringBuilder jsonBuffer = new StringBuilder();
        String line;
        try (BufferedReader reader = request.getReader()) {
            while ((line = reader.readLine()) != null) {
                jsonBuffer.append(line);
            }
        } catch (Exception e) {
            log.error("Error reading JSON stream: " + e.getMessage());
        }

        // --- 2. PARSE THE JSON OBJECT ---
        Gson gson = new Gson();
        JsonObject dataObject = null;
        try {
            dataObject = gson.fromJson(jsonBuffer.toString(), JsonObject.class);
        } catch (Exception e) {
            log.error("Parsing failed. Invalid JSON layout received.");
        }

        if (dataObject == null) {
            request.getSession().setAttribute("errorMessage", "Invalid payload request received.");
            dispatcher.forward(request, response);
            return;
        }
		
        String scheduletype = dataObject.has("scheduletype")
                && !dataObject.get("scheduletype").isJsonNull()
                ? dataObject.get("scheduletype").getAsString().trim()
                : "";

        String description = dataObject.has("description")
                && !dataObject.get("description").isJsonNull()
                ? dataObject.get("description").getAsString().trim()
                : "";

        String status="active";
	        
		try {
			 // --- 4. FORM FIELD DATA VALIDATION ---
            if (scheduletype.isEmpty() || "null".equalsIgnoreCase(scheduletype)) {
                request.getSession().setAttribute("errorMessage", "Enter appropriate Schedule type.");
                dispatcher.forward(request, response);
                return;
            }
            if (description.isEmpty() || "null".equalsIgnoreCase(description)) {
                request.getSession().setAttribute("errorMessage", "Enter the proper description");
                dispatcher.forward(request, response);
                return;
            }
            if (status.isEmpty() || "null".equalsIgnoreCase(status)) {
                request.getSession().setAttribute("errorMessage", "Refresh and try again.");
                dispatcher.forward(request, response);
                return;
            }
						
            CalendarBean bean = new CalendarBean();
			bean.setTypename(scheduletype);
			bean.setDescription(description);
			bean.setStatus(status);
						
			CalendarService vdrInvService=new CalendarService();
			CalendarBean calendarBean = vdrInvService.addScheduleTypeDetails(bean);
                          
         // --- Process Service Response ---
            if (calendarBean != null && calendarBean.getSchid()!= null) {
                log.info("Successfully added Schedule Type and category informations " + calendarBean.getSchid());
                request.getSession().setAttribute("successMessage","Successfully added Schedule Type "
                		+ "("+calendarBean.getSchid() + ") added successfully!");
                // No redirect here because you are forwarding to a JSP for display
                dispatcher.forward(request, response);
            } else {
                // This block handles cases where service doesn't throw but fails (e.g., DB insertion failed silently)
                log.error("Failed to create Schedule Type informations :, "
                		+ "service returned null or unpopulated bean for name: " );
                request.getSession().setAttribute("errorMessage", "Failed to add Schedule Type informations:"
                		+" already exists Please try again.");
                dispatcher.forward(request, response);
            }
        		} catch (IllegalArgumentException e) {
            // Catches validation errors or other specific business logic errors from the service layer
            log.warn("Validation error during Schedule Type informations: creation: " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", e.getMessage());
            dispatcher.forward(request, response);
        		} catch (SQLException e) { // Explicitly catch SQLException if your service might throw it
            log.error("Database error occurred while adding Schedule Type informations: '"  + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "A database error occurred. "
            		+ "Please try again later or contact support.");
            dispatcher.forward(request, response);
        } catch (Exception e) { // Catch any other unexpected runtime exceptions
            log.error("An unexpected error occurred while adding Schedule Type informations: '" + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", 
            		"An unexpected error occurred. Please contact support.");
            dispatcher.forward(request, response);
        }
        }
}