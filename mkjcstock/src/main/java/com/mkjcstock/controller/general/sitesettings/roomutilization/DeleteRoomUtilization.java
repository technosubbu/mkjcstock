package com.mkjcstock.controller.general.sitesettings.roomutilization;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.sitesettings.room.RoomSettingsBean;
import com.mkjcstock.service.roomutilization.RoomUtilizationService;
@WebServlet("/DeleteRoomUtilization")
public class DeleteRoomUtilization extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = 
            LogManager.getLogger(DeleteRoomUtilization.class);
    RoomUtilizationService cs = new RoomUtilizationService();
    public DeleteRoomUtilization() {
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
        log.info("Handling POST request for DeleteRoomUtilization");
        String jspPath = "/WEB-INF/portal/roomlayoutsettings.jsp";
        RoomSettingsBean inputBean = new RoomSettingsBean();
        HttpSession session = request.getSession();
        boolean overallDeletionSuccess = false;
        try {
            String romutid = request.getParameter("romutid");
            if (romutid == null || romutid.trim().isEmpty()) {
                log.warn("Controller: Room Utilization Detail Reference ID cannot be empty.");
                session.setAttribute("delmessage","Room Utilization Detail Reference ID cannot be empty.");
                request.getRequestDispatcher(jspPath).forward(request, response);
                return;
            }
            inputBean.setRomutid(romutid);
            overallDeletionSuccess = cs.deleteRoomUtilization(inputBean);
            if (overallDeletionSuccess) {
                log.info("Controller: Room Utilization detail entry records deleted successfully. ID: {}",
                		romutid);
                session.setAttribute("delmessage","Room Utilization line item details deleted successfully.");
            } else {
                log.warn("Controller: Failed to delete Room Utilization detail entry records ID: {}",
                		romutid);
                session.setAttribute("delmessage","Room Utilization line item details deletion failed.");
            }
        } catch (Exception e) {
            log.error("Controller: Unexpected error while deleting Room Utilization details.", e);
            session.setAttribute(
                    "delmessage",
                    "Unable to delete Room Utilization line item due to an unexpected error.");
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