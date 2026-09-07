package com.mkjcstock.controller.calendar.scheduletype;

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

import com.mkjcstock.bean.calendar.CalendarBean;
import com.mkjcstock.service.calendar.CalendarService;

@WebServlet("/UpdateScheduleType")
public class UpdateScheduleType extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(UpdateScheduleType.class);
    private static final String EDIT_JSP_PATH = "/WEB-INF/portal/scheduletype.jsp";

    public UpdateScheduleType() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        CalendarService inexService = new CalendarService();
    	CalendarBean bean = new CalendarBean();
        HttpSession session = request.getSession();

        String schid = request.getParameter("inexid");
        log.debug("Controller received schedule type update request. Parameter schid: {}", schid);
        try {
            // 1. Map identity keys and text metadata fields
            bean.setSchid(schid);
            bean.setTypename(request.getParameter("utype"));
            bean.setDescription(request.getParameter("udescription"));
            bean.setStatus(request.getParameter("ustatus"));
          
            log.trace("Form parameters successfully parsed into bean instance for schid: {}", schid);
        
            boolean updateSuccess = inexService.updateCalenderDetails(bean);
            if (updateSuccess) {
                log.info("Controller: Schedule type transaction committed successfully for Schid: {}", schid);
                session.setAttribute("successMessage", "Schedule Type details updated successfully!");
            } else {
                log.warn("Controller: Service layer failed to update invoice or rolled back for Schid: {}", schid);
                session.setAttribute("errorMessage", "Failed to update Schedule Type details. Please verify your inputs.");
            }
        } catch (Exception e) {
            log.error("Controller: Unexpected failure processing invoice update runtime loop for Schid: {}", schid, e);
            session.setAttribute("errorMessage", "A system error occurred. Changes were safely discarded.");
        } finally {
            log.trace("Controller routing output redirect context execution back to target JSP.");
            RequestDispatcher dispatcher = request.getRequestDispatcher(EDIT_JSP_PATH);
            dispatcher.forward(request, response);
        }
    }
}