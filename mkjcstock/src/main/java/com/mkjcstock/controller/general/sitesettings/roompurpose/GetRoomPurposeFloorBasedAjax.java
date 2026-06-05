package com.mkjcstock.controller.general.sitesettings.roompurpose; // Adjust package as needed

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.google.gson.Gson;

import com.mkjcstock.bean.general.sitesettings.floor.FloorSettingsBean;
import com.mkjcstock.service.general.sitesettings.floor.FloorSettingsService;


@WebServlet("/GetRoomPurposeFloorBasedAjax")
public class GetRoomPurposeFloorBasedAjax extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final static Logger log = LogManager.getLogger(GetRoomPurposeFloorBasedAjax.class);
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
    	
    	String floid=request.getParameter("floid");
    	String status=request.getParameter("statusvalue");
    	
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);
        FloorSettingsBean bean=new FloorSettingsBean();
       
        bean.setStatus(status);
        bean.setFloid(floid);
        
        FloorSettingsService floorService =
                new FloorSettingsService();
        Gson gson = new Gson();

        try {
            List<FloorSettingsBean> list =
            		floorService.getFilterBasedFloorNameList(bean);

            response.getWriter().write(gson.toJson(list));
            log.info("Returned " + list.size() + " Room Purpose list ");

        } catch (Exception e) {
            log.error("Error fetching Room Purpose List", e);

            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(
                    gson.toJson(new ErrorResponse(
                            "Failed to load Floor List"))
            );
        }
    }

    private static class ErrorResponse {
        String message;
        ErrorResponse(String message) {
            this.message = message;
        }
    }
}
