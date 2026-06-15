package com.mkjcstock.controller.general.stocksettings.genitem;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.stocksettings.genericitem.GenericItemSettingsBean;
import com.mkjcstock.service.general.stocksettings.genitem.GenItemSettingsService;

@WebServlet("/DeleteGenItemSettings")
public class DeleteGenItemSettings extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(DeleteGenItemSettings.class);
    GenItemSettingsService cs = new GenItemSettingsService();

    public DeleteGenItemSettings() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        try {
            response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET "
            		+ "method is not supported for this URL.");
        } catch (IOException e) {
            log.error("Error sending method not allowed response in doGet: " + e.getMessage(), e);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        log.info("Handling POST request for /genericitem");
        String jspPath = "/WEB-INF/portal/genericitem.jsp"; // Path to your JSP for forwarding
        // RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath); // No need to initialize here
        GenericItemSettingsBean inputBean = new GenericItemSettingsBean();
        boolean overallDeletionSuccess = false; // Flag to store the result from service

        try {
            // Get the array of selected IDs (e.g., from checkboxes)
            String[] selectedIds = request.getParameterValues("values");

            // Basic validation: Check if any IDs were selected
            if (selectedIds == null || selectedIds.length == 0) {
                log.warn("Controller: No Generic Item name are selected for deletion.");
                request.getSession().setAttribute("delmessage", "Generic Item Name cannot be empty.");
                // Forward immediately and return
                request.getRequestDispatcher(jspPath).forward(request, response);
                return;
            }

            // Join the array of IDs into a single comma-separated string
            String idsToProcess = String.join(",", selectedIds);
            log.debug("Controller: IDs received for deletion: " + idsToProcess);

            // Prepare the bean for the service call
            inputBean.setGenitemid(idsToProcess);

            // Call the service layer method, which now returns a boolean
            overallDeletionSuccess = cs.deleteGenericItemName(inputBean);

            // Determine message based on the service result
            if (overallDeletionSuccess) {
                log.info("Controller: Generic Item Name deleted successfully. IDs: " + idsToProcess);
                request.getSession().setAttribute("delmessage", "Generic Item Name deleted successfully.");
            } else {
                log.warn("Controller: Some or all Generic Item Name failed to delete. IDs: " + idsToProcess);
                request.getSession().setAttribute("delmessage", "Generic Item Name deletion failed.");
            }

        } catch (Exception e) { // Catch any unexpected runtime exceptions
            log.error("Controller: An unexpected error occurred during Generic Item Name deletion: " + e.getMessage(), e);
            request.getSession().setAttribute("delmessage", "Generic Item "
            		+ " Name unable to delete due to an error.");
        } finally {
            // Always perform the forward here, and only here
            // This ensures that regardless of success or failure, the page is displayed
            try {
                request.getRequestDispatcher(jspPath).forward(request, response);
            } catch (ServletException | IOException e) {
                // Log this as a critical error, as the user won't get a proper response
                log.fatal("FATAL ERROR: Failed to forward to JSP after "
                		+ "Generic Item Name processing: " + e.getMessage(), e);
            }
        }
    }
}