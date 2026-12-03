package com.mkjcstock.controller.canteen.billing;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.bean.canteen.ItemBean;
import com.mkjcstock.dao.canteen.InvoiceOpenResult;
import com.mkjcstock.service.canteen.CanteenItemTypeService;

@WebServlet("/AddInvoiceforOrders")
public class AddInvoiceforOrders extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(AddInvoiceforOrders.class);
    private static final String EDIT_JSP_PATH = "/WEB-INF/portal/opencaninvoiceorder.jsp";
    public AddInvoiceforOrders() {
        super();
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
    	CanteenItemTypeService inexService = new CanteenItemTypeService();
        ItemBean bean = new ItemBean();
        HttpSession session = request.getSession();
        String getinvoiceno = request.getParameter("getinvoiceno");
        String orderstatus="opened";
        log.debug("Controller received Invoice Open for orders", getinvoiceno);
        try {
            bean.setInvoiceno(getinvoiceno);
            bean.setStatus(orderstatus);
            log.trace("Form parameters successfully parsed into bean instance for cinid: {}", getinvoiceno);
            InvoiceOpenResult result = inexService.updateInvoiceOpenforOrders(bean);
            switch (result) {
                case OPENED:
                    log.info("Invoice opened successfully for orders. cinid: {}", getinvoiceno);
                    session.setAttribute("successMessage",
                            "Invoice opened successfully for orders!");
                    break;
                case ALREADY_OPENED:
                    log.warn("Invoice is already opened. cinid: {}", getinvoiceno);
                    session.setAttribute("errorMessage",
                            "This invoice is already open for orders.");
                    break;
                case CLOSED:
                    log.warn("Closed invoice cannot be opened. cinid: {}", getinvoiceno);
                    session.setAttribute("errorMessage",
                            "This invoice is closed and cannot be opened for orders.");
                    break;
                case NOT_FOUND:
                    session.setAttribute("errorMessage",
                            "Selected invoice was not found. Please select a valid invoice.");
                    break;
                case INVALID_STATUS:
                    session.setAttribute("errorMessage",
                            "This invoice cannot be opened because its status is invalid.");
                    break;
                default:
                    session.setAttribute("errorMessage",
                            "Unable to open the invoice. Please try again.");
                    break;
            }
        } catch (Exception e) {
            log.error("Controller: Unexpected failure processing Invoice open for orders: {}", getinvoiceno, e);
            session.setAttribute("errorMessage", "A system error occurred. Changes were safely discarded.");
        } finally {
            log.trace("Controller routing output redirect context execution back to target JSP.");
            RequestDispatcher dispatcher = request.getRequestDispatcher(EDIT_JSP_PATH);
            dispatcher.forward(request, response);
        }
    }
}