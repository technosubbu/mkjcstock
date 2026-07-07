package com.mkjcstock.controller.general.accounts.quoteprep;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean;
import com.mkjcstock.service.quotation.quoteprep.QuotationPreparationService;

@WebServlet("/DeleteQuotationPreparationItem")
public class DeleteQuotationPreparationItem extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log =
            LogManager.getLogger(DeleteQuotationPreparationItem.class);

    QuotationPreparationService cs = new QuotationPreparationService();

    public DeleteQuotationPreparationItem() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response) {

        try {

            response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED,
                    "GET method is not supported for this URL.");

        } catch (IOException e) {

            log.error("Error sending method not allowed response.", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        log.info("Handling POST request for DeleteQuotationPreparationItem");

        String jspPath = "/WEB-INF/portal/quotepreparation.jsp";

        QuotationPreparationBean inputBean = new QuotationPreparationBean();

        boolean overallDeletionSuccess = false;

        try {

            String qupre = request.getParameter("qupre");

            if (qupre == null || qupre.trim().isEmpty()) {

                log.warn("Controller: Quotation Preparation ID cannot be empty.");

                request.getSession().setAttribute(
                        "delmessage",
                        "Quotation Preparation ID cannot be empty.");

                request.getRequestDispatcher(jspPath)
                       .forward(request, response);

                return;
            }

            inputBean.setQupreid(qupre);

            overallDeletionSuccess =
                    cs.deleteQuotationPreparation(inputBean);

            if (overallDeletionSuccess) {

                log.info("Controller: Quotation Prepared item deleted successfully. ID: {}",
                        qupre);

                request.getSession().setAttribute(
                        "delmessage",
                        "Quotation Prepared item deleted successfully.");

            } else {

                log.warn("Controller: Failed to delete Quotation Prepared item ID: {}",
                        qupre);

                request.getSession().setAttribute(
                        "delmessage",
                        "Quotation Prepared item deletion failed.");
            }

        } catch (Exception e) {

            log.error("Controller: Unexpected error while deleting Quotation Preparation.",
                    e);

            request.getSession().setAttribute(
                    "delmessage",
                    "Unable to delete Quotation Prepared item due to an error.");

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