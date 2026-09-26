package com.mkjcstock.controller.general.invoice.getinvoicedetails;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.invoice.InvoiceSerialNoBean;
import com.mkjcstock.service.invvdritemspeci.InvVdrItemSpeciService;

@WebServlet("/DeleteInvDetlInformationsUser")
public class DeleteInvDetlInformationsUser extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log = 
            LogManager.getLogger(DeleteInvDetlInformationsUser.class);

    InvVdrItemSpeciService cs = new InvVdrItemSpeciService();

    public DeleteInvDetlInformationsUser() {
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
        String jspPath = "/WEB-INF/portal/editvdrinvoiceinfosuser.jsp";
        InvoiceSerialNoBean inputBean = new InvoiceSerialNoBean();
        HttpSession session = request.getSession();
        boolean overallDeletionSuccess = false;
        try {
            // Maps directly to the data payload key parameter 'dinvfaid' from your AJAX script
            String qupre = request.getParameter("dinvfaid");
            if (qupre == null || qupre.trim().isEmpty()) {
                log.warn("Controller: Invoice Detail Reference ID cannot be empty.");
                session.setAttribute(
                        "delmessage",
                        "Invoice Detail Reference ID cannot be empty.");
                request.getRequestDispatcher(jspPath)
                       .forward(request, response);
                return;
            }
            inputBean.setInvid(qupre);
         
            // Extract tracking audits into the carrier object metadata
            String currentSessionUser = (String) session.getAttribute("session_username");
            inputBean.setUsername(currentSessionUser != null ? currentSessionUser : "SYSTEM_DEL");

            overallDeletionSuccess = cs.deleteInvoiceLineItemRecord(inputBean);

            if (overallDeletionSuccess) {
                log.info("Controller: Invoice detail entry records deleted successfully. ID: {}",
                        qupre);

                session.setAttribute(
                        "delmessage",
                        "Invoice line item details deleted successfully.");
            } else {
                log.warn("Controller: Failed to delete Invoice detail entry records ID: {}",
                        qupre);

                session.setAttribute(
                        "delmessage",
                        "Invoice line item details deletion failed.");
            }

        } catch (Exception e) {
            log.error("Controller: Unexpected error while deleting Invoice details.", e);

            session.setAttribute(
                    "delmessage",
                    "Unable to delete Invoice line item due to an unexpected error.");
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
