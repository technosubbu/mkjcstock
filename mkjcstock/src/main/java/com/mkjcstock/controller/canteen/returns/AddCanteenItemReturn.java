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
import com.mkjcstock.dao.canteen.InvoiceOpenResult;

@WebServlet("/AddCanteenItemReturn") 
public class AddCanteenItemReturn extends HttpServlet {

private static final long serialVersionUID = 1L;

private static final Logger log =
        LogManager.getLogger(AddCanteenItemReturn.class);

private static final String JSP_PATH =
        "/WEB-INF/portal/returnmessvalue.jsp";

@Override
protected void doPost(HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    HttpSession session = request.getSession();

    try {

        // STEP 1: Get parameters

        String datevalue = request.getParameter("gcdatevalue");
        String cinid = request.getParameter("gcinid");
        String itemid = request.getParameter("gitemid");
        String vdrid = request.getParameter("gvendorid");
        String retitem = request.getParameter("gretqty");

        String username =
                session.getAttribute("username") instanceof String
                        ? (String) session.getAttribute("username")
                        : "unknown";

        // STEP 2: Validate input

        if (datevalue == null || datevalue.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Date value is missing.");
        }

        if (cinid == null || cinid.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Selected invoice is missing.");
        }

        if (itemid == null || itemid.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Select the appropriate item.");
        }

        if (vdrid == null || vdrid.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Vendor details are missing.");
        }

        if (retitem == null || retitem.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Returning quantity is missing.");
        }

        // STEP 3: Validate numeric values

        java.sql.Date.valueOf(datevalue);

        Integer.parseInt(cinid);
        Integer.parseInt(itemid);
        Integer.parseInt(vdrid);

        double returnQty = Double.parseDouble(retitem);

        if (!Double.isFinite(returnQty) || returnQty <= 0) {
            throw new IllegalArgumentException(
                    "Returning quantity must be greater than zero.");
        }

        // STEP 4: Prepare bean

        ItemBean bean = new ItemBean();

        bean.setDatevalue(datevalue);
        bean.setCinid(cinid);
        bean.setItemid(itemid);
        bean.setVdrid(vdrid);
        bean.setRetitemqty(retitem);
        bean.setStatus("returned");
        bean.setUsername(username);

        // STEP 5: Call service

        CanteenItemTypeService service =
                new CanteenItemTypeService();

        InvoiceOpenResult result =
                service.updateInvoiceReturnItems(bean);

        // STEP 6: Handle result

        switch (result) {

            case RETURNED:

                request.setAttribute(
                        "successMessage",
                        "Returned items successfully updated.");

                log.info(
                        "Item return successful. cinid: {}, returnQty: {}",
                        cinid, retitem);

                break;

            case NOT_FOUND:

                request.setAttribute(
                        "errorMessage",
                        "Invoice details not found.");

                break;

            case INVALID_STATUS:

                request.setAttribute(
                        "errorMessage",
                        "Invoice is not available for item return.");

                break;

            case ERROR:

                request.setAttribute(
                        "errorMessage",
                        "Unable to process item return. Please try again.");

                break;

            default:

                request.setAttribute(
                        "errorMessage",
                        "Item return could not be processed.");

                break;
        }

    } catch (IllegalArgumentException e) {

        log.warn(
                "Invalid item return details: {}",
                e.getMessage(), e);

        request.setAttribute(
                "errorMessage",
                e.getMessage());

    } catch (Exception e) {

        log.error(
                "Unexpected error while returning canteen items.",
                e);

        request.setAttribute(
                "errorMessage",
                "An unexpected error occurred. Please contact support.");
    }

    // STEP 7: Forward to JSP

    if (!response.isCommitted()) {

        request.getRequestDispatcher(JSP_PATH)
                .forward(request, response);
    }
}


}