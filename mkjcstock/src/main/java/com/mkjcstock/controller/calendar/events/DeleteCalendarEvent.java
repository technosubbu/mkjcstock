package com.mkjcstock.controller.calendar.events;

import java.io.IOException;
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

@WebServlet("/DeleteCalendarEvent")
public class DeleteCalendarEvent extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = 
            LogManager.getLogger(DeleteCalendarEvent.class);
    CalendarService cs = new CalendarService();
    public DeleteCalendarEvent() {
        super();
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        try {
            response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED,
                    "GET method is not supported for this URL.");
        } catch (IOException e) {
            log.error("Error sending method not allowed response.", e);
        }
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        log.info("Handling POST request for DeleteInvDetlInformations");
       
        String jspPath = "/WEB-INF/portal/calendareventaddition.jsp";
        CalendarBean inputBean = new CalendarBean();
        HttpSession session = request.getSession();
        boolean overallDeletionSuccess = false;
        try {
            String qupre = request.getParameter("diinexid");
            if (qupre == null || qupre.trim().isEmpty()) {
                log.warn("Controller: Events Detail Reference ID cannot be empty.");
                session.setAttribute(
                        "delmessage",
                        "Events Detail Reference ID cannot be empty.");
                request.getRequestDispatcher(jspPath)
                       .forward(request, response);
                return;
            }
            inputBean.setEventid(qupre);
          
            overallDeletionSuccess = cs.deleteCalendarEventsValue(inputBean);
            if (overallDeletionSuccess) {
                log.info("Controller: Events detail entry records deleted successfully. ID: {}",
                        qupre);
                session.setAttribute(
                        "delmessage",
                        "Events line item details deleted successfully.");
            } else {
                log.warn("Controller: Failed to delete Events detail entry records ID: {}",
                        qupre);
                session.setAttribute(
                        "delmessage",
                        "Events line item details deletion failed.");
            }
        } catch (Exception e) {
            log.error("Controller: Unexpected error while deleting Events details.", e);
            session.setAttribute(
                    "delmessage",
                    "Unable to delete Events line item due to an unexpected error.");
        } finally {
            try {
                request.getRequestDispatcher(jspPath)
                       .forward(request, response);
            } catch (ServletException | IOException e) {
                log.fatal("Failed to forward to page after deletion.", e);
            }
        }
    }
}