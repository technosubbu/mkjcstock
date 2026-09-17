package com.mkjcstock.controller.general.sitesettings.spaceorareas;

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
import com.mkjcstock.service.roomutilization.SpacesorAreasService;

@WebServlet("/DeleteSpaceorAreas")
public class DeleteSpaceorAreas extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = 
            LogManager.getLogger(DeleteSpaceorAreas.class);
    SpacesorAreasService cs = new SpacesorAreasService();
    public DeleteSpaceorAreas() {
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
        log.info("Handling POST request for DeleteSpaceorAreas");
        String jspPath = "/WEB-INF/portal/elementtypesettings.jsp";
        RoomSettingsBean inputBean = new RoomSettingsBean();
        HttpSession session = request.getSession();
        boolean overallDeletionSuccess = false;
        try {
            String spaceid = request.getParameter("getspaceid");
            if (spaceid == null || spaceid.trim().isEmpty()) {
                log.warn("Controller: Space or Areas Detail Reference ID cannot be empty.");
                session.setAttribute("delmessage","Space or Areas Detail Reference ID cannot be empty.");
                request.getRequestDispatcher(jspPath).forward(request, response);
                return;
            }
            inputBean.setSpaceid(spaceid);
            overallDeletionSuccess = cs.deleteSpacesorAreas(inputBean);
            if (overallDeletionSuccess) {
                log.info("Controller: Space or Areas detail entry records deleted successfully. ID: {}",
                		spaceid);
                session.setAttribute("delmessage","Space or Areas line item details deleted successfully.");
            } else {
                log.warn("Controller: Failed to delete Space or Areas detail entry records ID: {}",
                		spaceid);
                session.setAttribute("delmessage","Space or Areas line item details deletion failed.");
            }
        	} catch (Exception e) {
            log.error("Controller: Unexpected error while deleting Space or Areas details.", e);
            session.setAttribute(
                    "delmessage",
                    "Unable to delete Space or Areas line item due to an unexpected error.");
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