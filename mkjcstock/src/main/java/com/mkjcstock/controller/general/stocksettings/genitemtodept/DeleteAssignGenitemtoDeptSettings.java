package com.mkjcstock.controller.general.stocksettings.genitemtodept;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.stocksettings.assignitemtodepartment.AssignGenItemtoDeptBean;
import com.mkjcstock.service.general.stocksettings.assigngenitemtodept.AssignGenItemDeptService;

@WebServlet("/DeleteAssignGenitemtoDeptSettings")
public class DeleteAssignGenitemtoDeptSettings extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(DeleteAssignGenitemtoDeptSettings.class);
    AssignGenItemDeptService cs = new AssignGenItemDeptService();

    public DeleteAssignGenitemtoDeptSettings() {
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
        log.info("Handling POST request for /geneitemdeptassign");
        String jspPath = "/WEB-INF/portal/geneitemdeptassign.jsp"; // Path to your JSP for forwarding
        
        AssignGenItemtoDeptBean inputBean = new AssignGenItemtoDeptBean();
        boolean overallDeletionSuccess = false; // Flag to store the result from service

        try {
            // Get the array of selected IDs (e.g., from checkboxes)
            String[] selectedIds = request.getParameterValues("values");

            // Basic validation: Check if any IDs were selected
            if (selectedIds == null || selectedIds.length == 0) {
                log.warn("Controller: No Assign Generic Item to department are selected for deletion.");
                request.getSession().setAttribute("delmessage", "Assign Generic Item to department cannot be empty.");
                // Forward immediately and return
                request.getRequestDispatcher(jspPath).forward(request, response);
                return;
            }

            // Join the array of IDs into a single comma-separated string
            String idsToProcess = String.join(",", selectedIds);
            log.debug("Controller: IDs received for deletion: " + idsToProcess);

            // Prepare the bean for the service call
            inputBean.setIadpid(idsToProcess);

            // Call the service layer method, which now returns a boolean
            overallDeletionSuccess = cs.deleteAssignedItemintoDept(inputBean);

            // Determine message based on the service result
            if (overallDeletionSuccess) {
                log.info("Controller: Generic Item to department deleted "
                		+ "successfully. IDs: " + idsToProcess);
                request.getSession().setAttribute("delmessage", "Generic Item to department "
                		+ "deleted successfully.");
            } else {
                log.warn("Controller: Some or all Generic Item to department failed "
                		+ "to delete. IDs: " + idsToProcess);
                request.getSession().setAttribute("delmessage", "Generic Item to "
                		+ "department deletion failed.");
            }

        } catch (Exception e) { // Catch any unexpected runtime exceptions
            log.error("Controller: An unexpected error occurred during Generic "
            		+ "Item to department deletion: " + e.getMessage(), e);
            request.getSession().setAttribute("delmessage", "Generic Item "
            		+ " to department unable to delete due to an error.");
        } finally {
            // Always perform the forward here, and only here
            // This ensures that regardless of success or failure, the page is displayed
            try {
                request.getRequestDispatcher(jspPath).forward(request, response);
            } catch (ServletException | IOException e) {
                // Log this as a critical error, as the user won't get a proper response
                log.fatal("FATAL ERROR: Failed to forward to JSP after "
                		+ "Generic Item to department processing: " + e.getMessage(), e);
            }
        }
    }
}