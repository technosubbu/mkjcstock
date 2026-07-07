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
import com.mkjcstock.service.quotation.quoteprep.QuotationPreparationService;

@WebServlet("/UpdateQuotationPreparationItemProp")
public class UpdateQuotationPreparationItemProp extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log = LogManager.getLogger(UpdateQuotationPreparationItemProp.class);

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        QuotationPreparationService service = new QuotationPreparationService();

        String jspPath = "/WEB-INF/portal/quotepreparation.jsp";
        RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);

        try {
            //String[] qupripid = request.getParameterValues("qupripid");
           // String[] propvalue = request.getParameterValues("propvalue");

            QuotationPreparationBean bean = new QuotationPreparationBean();

            bean.setQupripidvalues(request.getParameterValues("qupripid"));
            bean.setPropvaluevalues(request.getParameterValues("propvalue"));

            boolean updateSuccess = service.updateQuotationPreparationItemProp(bean);

            if (updateSuccess) {

                log.info("Quotation Preparation Item Properties updated successfully.");

                request.getSession().setAttribute(
                        "successMessage",
                        "Quotation Preparation Item Properties updated successfully.");

            } else {

                log.warn("Unable to update Quotation Preparation Item Properties.");

                request.getSession().setAttribute(
                        "errorMessage",
                        "Failed to update Quotation Preparation Item Properties.");

            }

            dispatcher.forward(request, response);

        } catch (Exception e) {

            log.error("Unexpected error while updating Quotation Preparation Item Properties.", e);

            request.getSession().setAttribute(
                    "errorMessage",
                    "An unexpected system error occurred. Please contact support.");

            dispatcher.forward(request, response);
        }
    }
}