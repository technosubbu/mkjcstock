package com.mkjcstock.controller.general.accounts.quoteprep;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean;
import com.mkjcstock.service.quotation.quoteprep.itemquotepreparation.QuotationPreparationService;

@WebServlet("/DeleteAlrPrepQuoteItemDetails")
public class DeleteAlrPrepQuoteItemDetails extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log = LogManager.getLogger(DeleteAlrPrepQuoteItemDetails.class);

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        QuotationPreparationService service = new QuotationPreparationService();

        String jspPath = "/WEB-INF/portal/quotepreparation.jsp";
        RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);

        try {

            QuotationPreparationBean bean = new QuotationPreparationBean();
            bean.setQupreid(request.getParameter("qupreid"));

            boolean status = service.moveAlreadyPreparedItemsToPreparationList(bean);

            if (status) {

                log.info("Prepared item removed successfully.");

                request.getSession().setAttribute(
                        "successMessage",
                        "Prepared item removed successfully.");

            } else {

                log.warn("Failed to remove prepared item.");

                request.getSession().setAttribute(
                        "errorMessage",
                        "Failed to remove prepared item.");
            }

            dispatcher.forward(request, response);

        } catch (Exception e) {

            log.error("Unexpected error while removing prepared item.", e);

            request.getSession().setAttribute(
                    "errorMessage",
                    "An unexpected system error occurred. Please contact support.");

            dispatcher.forward(request, response);
        }
    }
}