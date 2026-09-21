package com.mkjcstock.controller.general.sitesettings.floor;

import java.io.IOException;
import java.util.ArrayList;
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
import com.mkjcstock.service.general.sitesettings.floor.RoomLayoutService;

@WebServlet("/GetRoomLayoutDetails")
public class GetRoomLayoutDetails extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log =
            LogManager.getLogger(
                GetRoomLayoutDetails.class
            );

    private RoomLayoutService service;

    @Override
    public void init() throws ServletException {

        log.info("======================================");
        log.info("GetRoomLayoutDetails INITIALIZED");
        log.info("======================================");

        service = new RoomLayoutService();
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
    	log.info("======================================");
    	log.info("GetRoomLayoutDetails DOPOST CALLED");
    	log.info("======================================");

        response.setContentType(
            "application/json"
        );

        response.setCharacterEncoding(
            "UTF-8"
        );

        response.setHeader(
            "Cache-Control",
            "no-cache, no-store, must-revalidate"
        );

        response.setHeader(
            "Pragma",
            "no-cache"
        );

        response.setDateHeader(
            "Expires",
            0
        );

        Gson gson = new Gson();

        try {

            String acadid =
                request.getParameter("acadid");

            String bloid =
                request.getParameter("bloid");

            String floid =
                request.getParameter("floid");

            log.info(
                "GetRoomLayoutDetails: acadid={}, bloid={}, floid={}",
                acadid,
                bloid,
                floid
            );

            if (bloid == null ||
                bloid.trim().isEmpty()) {

                sendError(
                    response,
                    gson,
                    "Block ID is required",
                    HttpServletResponse.SC_BAD_REQUEST
                );

                return;
            }

            if (floid == null ||
                floid.trim().isEmpty()) {

                sendError(
                    response,
                    gson,
                    "Floor ID is required",
                    HttpServletResponse.SC_BAD_REQUEST
                );

                return;
            }

            List<FloorSettingsBean> list =
                service.getRoomLayouts(
                    bloid.trim(),
                    floid.trim(),
                    "active"
                );

            if (list == null) {
                list = new ArrayList<>();
            }

            log.info(
                "Room layouts returned: {}",
                list.size()
            );

            response.setStatus(
                HttpServletResponse.SC_OK
            );

            response.getWriter().write(
                gson.toJson(list)
            );

        } catch (Exception e) {

            log.error(
                "GetRoomLayoutDetails failed",
                e
            );

            sendError(
                response,
                gson,
                "Failed to load room layouts",
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doPost(request, response);
    }

    private void sendError(
            HttpServletResponse response,
            Gson gson,
            String message,
            int status)
            throws IOException {

        response.setStatus(status);

        response.getWriter().write(
            gson.toJson(
                new ErrorResponse(message)
            )
        );
    }

    private static class ErrorResponse {

        private final String message;

        public ErrorResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }
    }
}