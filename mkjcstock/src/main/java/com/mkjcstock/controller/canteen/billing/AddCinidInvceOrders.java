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

@WebServlet("/AddCinidInvceOrders")
public class AddCinidInvceOrders extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log =
            LogManager.getLogger(AddCinidInvceOrders.class);

    private static final String EDIT_JSP_PATH =
            "/WEB-INF/portal/opencaninvoiceorder.jsp";

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        String getcinid = request.getParameter("getcinid");
        String datevalue = request.getParameter("datevalue");

        try {
            if (getcinid == null || !getcinid.matches("[0-9]+")
                    || "0".equals(getcinid)) {
                session.setAttribute("errorMessage",
                        "Please select a valid invoice.");
                return;
            }
            if (datevalue == null ||
                    !datevalue.matches("\\d{4}-\\d{2}-\\d{2}")) {
                session.setAttribute("errorMessage",
                        "Please select a valid date.");
                return;
            }
            ItemBean bean = new ItemBean();
            bean.setCinid(getcinid);
            bean.setDatevalue(datevalue);
            bean.setStatus("opened");
            CanteenItemTypeService service =
                    new CanteenItemTypeService();
            InvoiceOpenResult result =
                    service.updateCinidOpenforOrders(bean);

            switch (result) {

                case OPENED:
                    session.setAttribute("successMessage",
                            "Invoice opened successfully for orders!");
                    break;
                case ALREADY_OPENED:
                    session.setAttribute("errorMessage",
                            "This invoice is already opened for the selected date.");
                    break;
                case CLOSED:
                    session.setAttribute("errorMessage",
                            "This invoice is closed and cannot be opened.");
                    break;

                case NOT_FOUND:

                    session.setAttribute("errorMessage",
                            "Selected invoice was not found.");

                    break;

                case INVALID_STATUS:
                    session.setAttribute("errorMessage",
                            "This invoice has an invalid status.");
                    break;
                case SOLD_OUT:
                	 session.setAttribute("errorMessage","Sold out all the items.");
                    break;

                default:

                    session.setAttribute("errorMessage",
                            "Unable to open the invoice. Please try again.");

                    break;
            }

        } catch (Exception e) {

            log.error(
                    "Unexpected error opening invoice: {}",
                    getcinid,
                    e);

            session.setAttribute("errorMessage",
                    "A system error occurred. Changes were rolled back.");

        } finally {

            RequestDispatcher dispatcher =
                    request.getRequestDispatcher(EDIT_JSP_PATH);

            dispatcher.forward(request, response);

        }
    }
}
