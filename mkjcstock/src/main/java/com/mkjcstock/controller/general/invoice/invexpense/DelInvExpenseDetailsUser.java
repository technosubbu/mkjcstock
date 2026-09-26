package com.mkjcstock.controller.general.invoice.invexpense;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.accounts.settings.IncomExpendSettingsBean;
import com.mkjcstock.service.general.accounts.settings.IncExpenSettngsService;
@WebServlet("/DelInvExpenseDetailsUser")
public class DelInvExpenseDetailsUser extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = 
    LogManager.getLogger(DelInvExpenseDetailsUser.class);
    IncExpenSettngsService cs = new IncExpenSettngsService();
    public DelInvExpenseDetailsUser() {
        super();
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        try {
            response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED,
                    "GET method is not supported for this URL.");
        } catch (IOException e) {
            log.error("Error sending method not allowed response.", e);
        }
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        log.info("Handling POST request for DelInvExpenseDetailsUser");
        String jspPath = "/WEB-INF/portal/enterexpendituretermsuser.jsp";
        IncomExpendSettingsBean inputBean = new IncomExpendSettingsBean();
        HttpSession session = request.getSession();
        boolean overallDeletionSuccess = false;
        try {
            String invexid = request.getParameter("dinvfaid");
            if (invexid == null || invexid.trim().isEmpty()) {
                log.warn("Controller: Invoice expense Detail Reference ID cannot be empty.");
                session.setAttribute(
                        "delmessage",
                        "Invoice expense Detail Reference ID cannot be empty.");
                request.getRequestDispatcher(jspPath)
                       .forward(request, response);
                return;
            }
            inputBean.setInvexid(invexid);
            // Extract tracking audits into the carrier object metadata
            String currentSessionUser = (String) session.getAttribute("session_username");
            inputBean.setUsername(currentSessionUser != null ? currentSessionUser : "SYSTEM_DEL");
            overallDeletionSuccess = cs.deleteInvExpenseDetl(inputBean);
            if (overallDeletionSuccess) {
                log.info("Controller: Invoice expense detail entry records deleted successfully. ID: {}",
                		invexid);
                session.setAttribute(
                        "delmessage",
                        "Invoice Invoice expense details deleted successfully.");
            } else {
                log.warn("Controller: Failed to delete Invoice expense entry records ID: {}",
                		invexid);

                session.setAttribute(
                        "delmessage",
                        "Invoice expense details deletion failed.");
            }
        } catch (Exception e) {
            log.error("Controller: Unexpected error while deleting Invoice expense details.", e);

            session.setAttribute(
                    "delmessage",
                    "Unable to delete Invoice expense details due to an unexpected error.");
        } finally {
            try {
                request.getRequestDispatcher(jspPath)
                       .forward(request, response);
            } catch (ServletException | IOException e) {
                log.fatal("Failed to forward to JSP after deletion.", e);
            }
        }
    }
}
