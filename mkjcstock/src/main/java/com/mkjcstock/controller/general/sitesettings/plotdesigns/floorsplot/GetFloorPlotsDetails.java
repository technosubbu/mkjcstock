package com.mkjcstock.controller.general.sitesettings.plotdesigns.floorsplot;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.google.gson.Gson;
import com.mkjcstock.bean.general.sitesettings.room.RoomSettingsBean;
import com.mkjcstock.service.roomutilization.SpacesorAreasService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/GetFloorPlotsDetails")
public class GetFloorPlotsDetails extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private SpacesorAreasService service;

    @Override
    public void init() throws ServletException {

        service = new SpacesorAreasService();

        log("GetFloorElements : Controller initialized");
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        log("GetFloorElements : POST request started");

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();

        try {

            /*
             * =====================================================
             * GET PARAMETERS
             * =====================================================
             */

            String acadid = request.getParameter("acadid");
            String bloid = request.getParameter("bloid");
            String floid = request.getParameter("floid");


            log("GetFloorElements : acadid=" + acadid
                    + ", bloid=" + bloid
                    + ", floid=" + floid);


            /*
             * =====================================================
             * VALIDATION
             * =====================================================
             */

            if (acadid == null || acadid.trim().isEmpty()
                    || bloid == null || bloid.trim().isEmpty()
                    || floid == null || floid.trim().isEmpty()) {

                response.setStatus(
                    HttpServletResponse.SC_BAD_REQUEST
                );

                out.print(
                    "{\"status\":\"error\","
                    + "\"message\":\"Academic Year, Block and Floor are required\"}"
                );

                out.flush();

                return;
            }


            /*
             * =====================================================
             * CREATE BEAN
             * =====================================================
             */

            RoomSettingsBean bean =
                    new RoomSettingsBean();

            bean.setAcadid(
                acadid.trim()
            );

            bean.setBloid(
                bloid.trim()
            );

            bean.setFloid(
                floid.trim()
            );

            bean.setStatus(
                "active"
            );


            /*
             * =====================================================
             * CALL SERVICE
             * =====================================================
             */

            List<RoomSettingsBean> list =
                    service.getAllFloorElementsonQuery(
                        bean
                    );


            /*
             * =====================================================
             * CHECK RESULT
             * =====================================================
             */

            if (list == null) {

                response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
                );

                out.print(
                    "{\"status\":\"error\","
                    + "\"message\":\"Unable to retrieve floor map details\"}"
                );

                out.flush();

                return;
            }


            /*
             * =====================================================
             * CONVERT TO JSON
             * =====================================================
             */

            Gson gson = new Gson();

            String json =
                    gson.toJson(list);


            /*
             * =====================================================
             * SEND JSON
             * =====================================================
             */

            out.print(json);

            out.flush();


            log("GetFloorElements : Floor elements returned. count="
                    + list.size());


        } catch (Exception e) {

            log(
                "GetFloorElements : Exception while getting floor elements",
                e
            );

            response.setStatus(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );

            out.print(
                "{\"status\":\"error\","
                + "\"message\":\"Error while loading floor map\"}"
            );

            out.flush();

        } finally {

            log("GetFloorElements : POST request completed");
        }
    }


    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doPost(request, response);
    }
}