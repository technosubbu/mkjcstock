package com.mkjcstock.controller.canteen.returns;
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
@WebServlet("/DeleteCanteenReturnItem")
public class DeleteCanteenReturnItem extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = 
            LogManager.getLogger(DeleteCanteenReturnItem.class);
    CanteenItemTypeService cs = new CanteenItemTypeService();
    public DeleteCanteenReturnItem() {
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
        log.info("Handling POST request for Delete Canteen Return Item");
        String jspPath = "/WEB-INF/portal/editreturnpage.jsp";
        ItemBean inputBean = new ItemBean();
        HttpSession session = request.getSession();
        boolean overallDeletionSuccess = false;
        try {
            String delcareid = request.getParameter("delitemid");
            if (delcareid == null || delcareid.trim().isEmpty()) {
                log.warn("Controller: Canteen Return Item Details cannot be empty.");
                session.setAttribute(
                        "delmessage",
                        "Canteen Return Item Details cannot be empty.");
                request.getRequestDispatcher(jspPath)
                       .forward(request, response);
                return;
            }
            inputBean.setCareid(delcareid);
            overallDeletionSuccess = cs.deleteCanteenReturnItemDetails(inputBean);
            if (overallDeletionSuccess) {
                log.info("Controller: Canteen Return Item records deleted successfully.",
                		delcareid);
                session.setAttribute(
                        "delmessage",
                        "Canteen Return Item Details deleted successfully.");
            } else {
                log.warn("Controller: Failed to delete Canteen Return Item Entry Records",
                		delcareid);
                session.setAttribute(
                        "delmessage",
                        "Canteen Return Item Details deletion failed.");
            }
        } catch (Exception e) {
            log.error("Controller: Unexpected error while deleting Canteen Return Item Details Entry details.", e);
            session.setAttribute(
                    "delmessage",
                    "Unable to delete Canteen Return Item Details due to an unexpected error.");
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