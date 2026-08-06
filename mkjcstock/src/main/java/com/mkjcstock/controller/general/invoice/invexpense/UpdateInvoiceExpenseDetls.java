package com.mkjcstock.controller.general.invoice.invexpense;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.accounts.settings.IncomExpendSettingsBean;
import com.mkjcstock.service.general.accounts.settings.IncExpenSettngsService;

@WebServlet("/UpdateInvoiceExpenseDetls")
public class UpdateInvoiceExpenseDetls extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(UpdateInvoiceExpenseDetls.class);

    public UpdateInvoiceExpenseDetls() {
        super();
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
       
    	IncExpenSettngsService invoiceService = new IncExpenSettngsService();
        IncomExpendSettingsBean bean = new IncomExpendSettingsBean();
        String invexid = request.getParameter("invexid");
        String expenseamt = request.getParameter("expenseamt");
        log.debug("Controller received invoice expense update request.", invexid);
        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");
        try {
           
            bean.setInvexid(invexid); 
            bean.setExpenseamt(expenseamt);
            log.trace("Specification row inputs successfully mapped to bean for Invoice Expense: {}", invexid);
            boolean updateSuccess = invoiceService.updateInvoiceExpense(bean);
            if (updateSuccess) {
                log.info("Controller: Specification update transaction completed for Invoice ID: {}", invexid);
                response.getWriter().write("SUCCESS");
            } else {
                log.warn("Controller: Service layer failed to update Invoice Expense ", invexid);
                response.getWriter().write("FAILED_TO_UPDATE");
            }
       } catch (Exception e) {
            log.error("Controller: Unexpected failure processing individual Invoice Expense update loop.", e);
            response.getWriter().write("SYSTEM_ERROR");
        }
    }
}
