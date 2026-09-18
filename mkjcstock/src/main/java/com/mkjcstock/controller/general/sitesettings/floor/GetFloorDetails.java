package com.mkjcstock.controller.general.sitesettings.floor;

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

@WebServlet("/GetFloorDetails")
public class GetFloorDetails extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log =
            LogManager.getLogger(GetFloorDetails.class);

    private FloorSettingsService floorService;

    @Override
    public void init() throws ServletException {
        floorService = new FloorSettingsService();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                           HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        response.setHeader(
                "Cache-Control",
                "no-cache, no-store, must-revalidate"
        );
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);

        Gson gson = new Gson();

        try {

            String acadid = request.getParameter("acadid");
            String bloid = request.getParameter("bloid");

            log.info(
                "GetFloorDetails request: acadid={}, bloid={}",
                acadid,
                bloid
            );

            /*
             * Academic year is currently not used by the existing
             * getAllFloorNamelist() DAO query.
             *
             * Floors are selected using bloid + status.
             */

            if (bloid == null || bloid.trim().isEmpty()) {

                response.setStatus(
                    HttpServletResponse.SC_BAD_REQUEST
                );

                response.getWriter().write(
                    gson.toJson(
                        new ErrorResponse(
                            "Block ID is required"
                        )
                    )
                );

                return;
            }

            FloorSettingsBean bean =
                    new FloorSettingsBean();

            bean.setBloid(bloid.trim());
            bean.setStatus("active");

            List<FloorSettingsBean> list =
                    floorService.getFilterBasedFloorNameListDetails(bean);

            if (list == null) {
                list = new java.util.ArrayList<>();
            }

            log.info(
                "GetFloorDetails returned {} floors for block {}",
                list.size(),
                bloid
            );

            response.setStatus(
                HttpServletResponse.SC_OK
            );

            response.getWriter().write(
                gson.toJson(list)
            );

        } catch (Exception e) {

            log.error(
                "Error fetching floor details",
                e
            );

            response.setStatus(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );

            response.getWriter().write(
                gson.toJson(
                    new ErrorResponse(
                        "Failed to load floor details"
                    )
                )
            );
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        doPost(request, response);
    }

    private static class ErrorResponse {

        private final String message;

        ErrorResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }
    }
}