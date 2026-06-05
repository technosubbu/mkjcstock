package com.mkjcstock.controller.general.sitesettings.roompurpose;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.sitesettings.room.RoomSettingsBean;
import com.mkjcstock.service.general.sitesettings.roompurpose.RoomPurposeSettingsService;

@WebServlet("/DeleteRoomPurposeSettings")
public class DeleteRoomPurposeSettings extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(DeleteRoomPurposeSettings.class);
    RoomPurposeSettingsService cs = new RoomPurposeSettingsService();

    public DeleteRoomPurposeSettings() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        try {
            response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, 
            		"GET method is not supported for this URL.");
        } catch (IOException e) {
            log.error("Error sending method not allowed response in doGet: " + e.getMessage(), e);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        log.info("Handling POST request for /roompurposesettings");
        String jspPath = "/WEB-INF/portal/roompurposesettings.jsp"; // Path to your JSP for forwarding
        // RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath); // No need to initialize here
        RoomSettingsBean inputBean = new RoomSettingsBean();
        boolean overallDeletionSuccess = false; // Flag to store the result from service

        try {
            // Get the array of selected IDs (e.g., from checkboxes)
            String[] selectedIds = request.getParameterValues("values");

            // Basic validation: Check if any IDs were selected
            if (selectedIds == null || selectedIds.length == 0) {
                log.warn("Controller: No Room purpose are selected for deletion.");
                request.getSession().setAttribute("delmessage", "Room purpose cannot be empty.");
                // Forward immediately and return
                request.getRequestDispatcher(jspPath).forward(request, response);
                return;
            }

            // Join the array of IDs into a single comma-separated string
            String idsToProcess = String.join(",", selectedIds);
            log.debug("Controller: IDs received for deletion: " + idsToProcess);

            // Prepare the bean for the service call
            inputBean.setRpid(idsToProcess);

            // Call the service layer method, which now returns a boolean
            overallDeletionSuccess = cs.deleteRoomPurpose(inputBean);

            // Determine message based on the service result
            if (overallDeletionSuccess) {
                log.info("Controller: Room purpose deleted successfully. IDs: " + idsToProcess);
                request.getSession().setAttribute("delmessage", "Room purpose deleted successfully.");
            } else {
                log.warn("Controller: Some or all Room purpose failed to delete. IDs: " + idsToProcess);
                request.getSession().setAttribute("delmessage", "Room purpose deletion failed.");
            }

        } catch (Exception e) { // Catch any unexpected runtime exceptions
            log.error("Controller: An unexpected error occurred during Room purpose deletion: " + e.getMessage(), e);
            request.getSession().setAttribute("delmessage", "Room purpose unable to delete due to an error.");
        } finally {
            // Always perform the forward here, and only here
            // This ensures that regardless of success or failure, the page is displayed
            try {
                request.getRequestDispatcher(jspPath).forward(request, response);
            } catch (ServletException | IOException e) {
                // Log this as a critical error, as the user won't get a proper response
                log.fatal("FATAL ERROR: Failed to forward to JSP after Room purpose processing: " + e.getMessage(), e);
            }
        }
    }
}