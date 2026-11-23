package com.mkjcstock.controller.canteen;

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
@WebServlet("/DeleteCanteenItemTypeDetls")
public class DeleteCanteenItemTypeDetls extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = 
            LogManager.getLogger(DeleteCanteenItemTypeDetls.class);
    CanteenItemTypeService cs = new CanteenItemTypeService();
    public DeleteCanteenItemTypeDetls() {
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
        String jspPath = "/WEB-INF/portal/addtheitem.jsp";
        ItemBean inputBean = new ItemBean();
        HttpSession session = request.getSession();
        boolean overallDeletionSuccess = false;
        try {
            String delitemid = request.getParameter("delitemid");
            if (delitemid == null || delitemid.trim().isEmpty()) {
                log.warn("Controller: Canteen Item Reference ID cannot be empty.");
                session.setAttribute(
                        "delmessage",
                        "Canteen Item Detail Reference ID cannot be empty.");
                request.getRequestDispatcher(jspPath)
                       .forward(request, response);
                return;
            }
            inputBean.setItemid(delitemid);
            overallDeletionSuccess = cs.deleteCanteenItemNameTypeValue(inputBean);
            if (overallDeletionSuccess) {
                log.info("Controller: Canteen Item detail entry records deleted successfully. ID: {}",
                		delitemid);
                session.setAttribute(
                        "delmessage",
                        "Canteen Item line item details deleted successfully.");
            } else {
                log.warn("Controller: Failed to delete Canteen Item detail entry records ID: {}",
                		delitemid);
                session.setAttribute(
                        "delmessage",
                        "Canteen Item line item details deletion failed.");
            }
        } catch (Exception e) {
            log.error("Controller: Unexpected error while deleting Canteen Item details.", e);
            session.setAttribute(
                    "delmessage",
                    "Unable to delete Canteen Item line item due to an unexpected error.");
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