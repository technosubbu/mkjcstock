package com.mkjcstock.controller.general.stocksettings.genitemtodept;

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

import com.mkjcstock.bean.general.stocksettings.assignitemtodepartment.AssignGenItemtoDeptBean;
import com.mkjcstock.service.general.stocksettings.assigngenitemtodept.AssignGenItemDeptService;

@WebServlet("/AddGenitemtoDept")
public class AddGenitemtoDept extends HttpServlet {

    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(AddGenitemtoDept.class);

    private AssignGenItemDeptService service = new AssignGenItemDeptService();

    private static final String JSP_PATH = "/WEB-INF/portal/geneitemdeptassign.jsp";

    public AddGenitemtoDept() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);

        HttpSession sessionobj=request.getSession(false);
        String settedusername=(sessionobj!=null)?
        		(String)sessionobj.getAttribute("username")
        		:"unknownUser";

        //  SINGLE STRING (comma separated)
        String genitemids = request.getParameter("genitemids"); // "1,3,5"
        String depid   = request.getParameter("depid");
      
        try {

            /* ---------- VALIDATION ---------- */

            if (genitemids == null || genitemids.trim().isEmpty()) {
                request.getSession().setAttribute(
                    "errorMessage", "Please select at least one Generic Item to Department."
                );
                dispatcher.forward(request, response);
                return;
            }

            if (depid == null || depid.trim().isEmpty()) {
                request.getSession().setAttribute(
                    "errorMessage", "Please select proper Department Name."
                );
                dispatcher.forward(request, response);
                return;
            }
                   /* ---------- SERVICE CALL ---------- */

            AssignGenItemtoDeptBean bean = new AssignGenItemtoDeptBean();
            bean.setGenitemid(genitemids);          
            bean.setDepid(depid);
            bean.setDescription("DESCRIPTION");
            bean.setUsername(settedusername);
            bean.setStatus("active");

            boolean result = service.createGenItemtoDept(bean);

            if (result) {
                log.info("Added successfully by user: " + settedusername);
                request.getSession().setAttribute(
                    "successMessage", "Property assigned to Generic Item successfully."
                );
            } else {
                log.warn("Property assigned failed (possibly duplicate)");
                request.getSession().setAttribute(
                    "errorMessage",
                    "Property already assigned to Generic Item for selected Property and Generic Item."
                );
            }
        } 
        catch (IllegalArgumentException e) {
            log.warn("Validation error: " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", e.getMessage());

        } catch (SQLException e) {
            log.error("Database error while assigning property to item", e);
            if (e.getMessage() != null && e.getMessage().contains("Duplicate entry")) {
                request.getSession().setAttribute(
                    "errorMessage", "Property already exists for the selected Generic item."
                );
            } else {
                request.getSession().setAttribute(
                    "errorMessage", "Database error occurred while assigning property."
                );
            }

        } catch (Exception e) {
            log.error("Unexpected error while assigning property", e);
            request.getSession().setAttribute(
                "errorMessage", "Unexpected error occurred. Please contact support."
            );

        } finally {
            try {
                dispatcher.forward(request, response);
                return;
            } catch (IOException | ServletException e) {
                log.fatal("Failed to forward add property assigning", e);
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        try {
            response.sendError(
                    HttpServletResponse.SC_METHOD_NOT_ALLOWED,
                    "Not supported for this URL."
            );
        } catch (IOException e) {
            log.error("Error sending method not allowed response", e);
        }
    }
}
