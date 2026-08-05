package com.mkjcstock.controller.general.accounts.settings;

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



@WebServlet("/DeleteIncomandExpenseDetls")
public class DeleteIncomandExpenseDetls extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = 
            LogManager.getLogger(DeleteIncomandExpenseDetls.class);
    IncExpenSettngsService cs = new IncExpenSettngsService();
    public DeleteIncomandExpenseDetls() {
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
        log.info("Handling POST request for DeleteInvDetlInformations");
        // Assuming your edit/view panel layout path maps here
        String jspPath = "/WEB-INF/portal/incomexpendisetngs.jsp";
        IncomExpendSettingsBean inputBean = new IncomExpendSettingsBean();
        HttpSession session = request.getSession();
        boolean overallDeletionSuccess = false;
        try {
            // Maps directly to the data payload key parameter 'dinvfaid' from your AJAX script
            String qupre = request.getParameter("diinexid");
            if (qupre == null || qupre.trim().isEmpty()) {
                log.warn("Controller: Account Income and expense Detail Reference ID cannot be empty.");
                session.setAttribute(
                        "delmessage",
                        "Account Income and expense Detail Reference ID cannot be empty.");
                request.getRequestDispatcher(jspPath)
                       .forward(request, response);
                return;
            }
            inputBean.setInexid(qupre);
            // Extract tracking audits into the carrier object metadata
            String currentSessionUser = (String) session.getAttribute("username");
            inputBean.setUsername(currentSessionUser != null ? currentSessionUser : "SYSTEM_DEL");
            overallDeletionSuccess = cs.deleteIncomExpenseDetl(inputBean);
            if (overallDeletionSuccess) {
                log.info("Controller: Account Income and expense detail entry records deleted successfully. ID: {}",
                        qupre);
                session.setAttribute(
                        "delmessage",
                        "Account Income and expense line item details deleted successfully.");
            } else {
                log.warn("Controller: Failed to delete Account Income and expense detail entry records ID: {}",
                        qupre);
                session.setAttribute(
                        "delmessage",
                        "Account Income and expense line item details deletion failed.");
            }
        } catch (Exception e) {
            log.error("Controller: Unexpected error while deleting Account Income and expense details.", e);
            session.setAttribute(
                    "delmessage",
                    "Unable to delete Account Income and expense line item due to an unexpected error.");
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