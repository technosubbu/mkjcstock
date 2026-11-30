package com.mkjcstock.controller.canteen.invoiceentry;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.bean.canteen.ItemBean;
import com.mkjcstock.service.canteen.CanteenItemTypeService;
@WebServlet("/DeleteCanteenInvoiceDetails")
public class DeleteCanteenInvoiceDetails extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = 
            LogManager.getLogger(DeleteCanteenInvoiceDetails.class);
    CanteenItemTypeService cs = new CanteenItemTypeService();
    public DeleteCanteenInvoiceDetails() {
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
        String jspPath = "/WEB-INF/portal/editinvoiceentry.jsp";
        ItemBean inputBean = new ItemBean();
        HttpSession session = request.getSession();
        boolean overallDeletionSuccess = false;
        try {
            String delitemid = request.getParameter("delitemid");
            if (delitemid == null || delitemid.trim().isEmpty()) {
                log.warn("Controller: Canteen Item Invoice Entry cannot be empty.");
                session.setAttribute(
                        "delmessage",
                        "Canteen Item Invoice Entry Reference ID cannot be empty.");
                request.getRequestDispatcher(jspPath)
                       .forward(request, response);
                return;
            }
            inputBean.setCinid(delitemid);
            overallDeletionSuccess = cs.deleteCanteenInvoiceEntry(inputBean);
            if (overallDeletionSuccess) {
                log.info("Controller: Canteen Item Invoice Entry records deleted successfully.",
                		delitemid);
                session.setAttribute(
                        "delmessage",
                        "Canteen Item Invoice Entry deleted successfully.");
            } else {
                log.warn("Controller: Failed to delete Canteen Item Invoice Entry Records",
                		delitemid);
                session.setAttribute(
                        "delmessage",
                        "Canteen Item Invoice Entry details deletion failed.");
            }
        } catch (Exception e) {
            log.error("Controller: Unexpected error while deleting Canteen Item Invoice Entry details.", e);
            session.setAttribute(
                    "delmessage",
                    "Unable to delete Canteen Item Invoice Entry due to an unexpected error.");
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