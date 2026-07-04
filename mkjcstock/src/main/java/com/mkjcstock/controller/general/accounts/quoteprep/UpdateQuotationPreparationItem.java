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

@WebServlet("/UpdateQuotationPreparationItem")
public class UpdateQuotationPreparationItem extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log = LogManager.getLogger(UpdateQuotationPreparationItem.class);

    public UpdateQuotationPreparationItem() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        QuotationPreparationService service = new QuotationPreparationService();
        QuotationPreparationBean bean = new QuotationPreparationBean();

        String jspPath = "/WEB-INF/portal/quotepreparation.jsp";
        RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);

        try {

            bean.setQupreid(request.getParameter("qupre"));
            bean.setTotalquantity(request.getParameter("totalquantity"));
            bean.setUnitprice(request.getParameter("unitprice"));
            bean.setTotalamount(request.getParameter("totalamount"));

            boolean updateSuccess = service.updateQuotationPreparationItem(bean);

            if (updateSuccess) {

                log.info("Controller: Quotation Preparation item updated successfully. Item ID: "
                        + bean.getQupreid());

                request.getSession().setAttribute(
                        "successMessage",
                        "Quotation Preparation item updated successfully.");

            } else {

                log.warn("Controller: Unable to update Quotation Preparation item. Item ID: "
                        + bean.getQupreid());

                request.getSession().setAttribute(
                        "errorMessage",
                        "Failed to update Quotation Preparation item. Please try again.");

            }

            dispatcher.forward(request, response);

        } catch (Exception e) {

            log.error("Controller: Unexpected error while updating Quotation Preparation item. Item ID: "
                    + bean.getQupreid(), e);

            request.getSession().setAttribute(
                    "errorMessage",
                    "An unexpected system error occurred. Please contact support.");

            dispatcher.forward(request, response);
        }
    }
}