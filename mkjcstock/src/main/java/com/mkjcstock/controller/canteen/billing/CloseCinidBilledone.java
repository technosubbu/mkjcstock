package com.mkjcstock.controller.canteen.billing;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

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

@WebServlet("/CloseCinidBilledone")
public class CloseCinidBilledone extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log =
            LogManager.getLogger(CloseCinidBilledone.class);

    private static final String EDIT_JSP_PATH =
            "/WEB-INF/portal/closethebillinvoice.jsp";

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        String getcinid = request.getParameter("getcinid");

        String datevalue = request.getParameter("datevalue");

        try {

            if (getcinid == null ||
                    !getcinid.matches("[0-9]+") ||
                    "0".equals(getcinid)) {

                session.setAttribute("errorMessage",
                        "Please select a valid invoice.");

                return;
            }

            try {

                LocalDate.parse(datevalue);

            } catch (DateTimeParseException | NullPointerException e) {

                session.setAttribute("errorMessage",
                        "Please select a valid invoice date.");

                return;
            }

            ItemBean bean = new ItemBean();

            bean.setCinid(getcinid);

            bean.setDatevalue(datevalue);

            bean.setStatus("closed");

            CanteenItemTypeService service =
                    new CanteenItemTypeService();

            InvoiceOpenResult result =
                    service.updateOpenInvoiceCloseforOrders(bean);

            switch (result) {

                case CLOSED:

                    log.info("Invoice closed successfully. cinid: {}, date: {}",
                            getcinid, datevalue);

                    session.setAttribute("successMessage",
                            "Invoice closed successfully!");

                    break;

                case ALREADY_CLOSED:

                    session.setAttribute("errorMessage",
                            "This invoice is already closed for the selected date.");

                    break;

                case NOT_OPENED_FOR_DATE:

                    session.setAttribute("errorMessage",
                            "This invoice was not opened for the selected date. Closing is not allowed.");

                    break;

                case NOT_FOUND:

                    session.setAttribute("errorMessage",
                            "Selected invoice was not found.");

                    break;

                case INVALID_STATUS:

                    session.setAttribute("errorMessage",
                            "Only opened invoices can be closed.");

                    break;

                default:

                    session.setAttribute("errorMessage",
                            "Unable to close the invoice. Please try again.");

                    break;
            }

        } catch (Exception e) {

            log.error("Error processing invoice closing. cinid: {}, date: {}",
                    getcinid, datevalue, e);

            session.setAttribute("errorMessage",
                    "A system error occurred. Changes were rolled back.");

        } finally {

            RequestDispatcher dispatcher =
                    request.getRequestDispatcher(EDIT_JSP_PATH);

            dispatcher.forward(request, response);
        }
    }
}
