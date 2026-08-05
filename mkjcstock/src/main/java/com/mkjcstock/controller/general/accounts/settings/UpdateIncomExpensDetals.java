package com.mkjcstock.controller.general.accounts.settings;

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

import com.mkjcstock.bean.general.accounts.settings.IncomExpendSettingsBean;
import com.mkjcstock.service.general.accounts.settings.IncExpenSettngsService;

@WebServlet("/UpdateIncomExpensDetals")
public class UpdateIncomExpensDetals extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(UpdateIncomExpensDetals.class);
    private static final String EDIT_JSP_PATH = "/WEB-INF/portal/incomexpendisetngs.jsp";

    public UpdateIncomExpensDetals() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
    	IncExpenSettngsService inexService = new IncExpenSettngsService();
    	IncomExpendSettingsBean bean = new IncomExpendSettingsBean();
        HttpSession session = request.getSession();
        
        String inexid = request.getParameter("inexid");
        log.debug("Controller received invoice update request. Parameter INEXID: {}", inexid);

        try {
            // 1. Map identity keys and text metadata fields
            bean.setInexid(inexid);
            bean.setType(request.getParameter("utype"));
            bean.setCategory(request.getParameter("ucategory"));
            bean.setDescription(request.getParameter("udescription"));
            bean.setStatus(request.getParameter("ustatus"));
          
            log.trace("Form parameters successfully parsed into bean instance for INEXID: {}", inexid);

           
            boolean updateSuccess = inexService.updateIncomandExpenseDetails(bean);

            if (updateSuccess) {
                log.info("Controller: Account Income and expense transaction committed successfully for INEXID: {}", inexid);
                session.setAttribute("successMessage", "Account Income and expense details updated successfully!");
            } else {
                log.warn("Controller: Service layer failed to update invoice or rolled back for INEXID: {}", inexid);
                session.setAttribute("errorMessage", "Failed to update Account Income and expense details. Please verify your inputs.");
            }
           
        } catch (Exception e) {
            log.error("Controller: Unexpected failure processing invoice update runtime loop for INEXID: {}", inexid, e);
            session.setAttribute("errorMessage", "A system error occurred. Changes were safely discarded.");
            
        } finally {
            log.trace("Controller routing output redirect context execution back to target JSP.");
            RequestDispatcher dispatcher = request.getRequestDispatcher(EDIT_JSP_PATH);
            dispatcher.forward(request, response);
        }
    }


}
