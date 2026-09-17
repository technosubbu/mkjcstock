package com.mkjcstock.controller.general.sitesettings.roomutilization;

import java.io.BufferedReader;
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

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import com.mkjcstock.bean.general.sitesettings.room.RoomSettingsBean;
import com.mkjcstock.service.roomutilization.RoomUtilizationService;

@WebServlet("/AddRoomUtilization")
public class AddRoomUtilization extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final Logger log =
            LogManager.getLogger(AddRoomUtilization.class);
    public AddRoomUtilization() {
        super();
    }
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

    	RoomUtilizationService roomUtilService =
                new RoomUtilizationService();

    	RoomSettingsBean bean =
                new RoomSettingsBean();
    	response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");
        HttpSession sessionobj=request.getSession(false);
        String settedusername=(sessionobj!=null)?
        		(String)sessionobj.getAttribute("username")
        		:"unknownUser";
        
      
        StringBuilder jsonBuffer = new StringBuilder();
        String line;

        try (BufferedReader reader = request.getReader()) {

            while ((line = reader.readLine()) != null) {
                jsonBuffer.append(line);
            }
        } catch (Exception e) {
            log.error("Error reading AddRoomUtilization JSON request.",e);
            response.getWriter().write("SYSTEM_ERROR");
            return;
        }
      
        JsonObject dataObject;
        try {
            Gson gson = new Gson();
            dataObject = gson.fromJson(jsonBuffer.toString(),
                    JsonObject.class);
        } catch (Exception e) {

            log.error(
                    "Invalid JSON received for AddRoomUtilization.",
                    e
            );

            response.getWriter().write("INVALID_JSON");
            return;
        }

        if (dataObject == null) {

            log.error(
                    "Empty JSON payload received for AddRoomUtilization."
            );

            response.getWriter().write("INVALID_JSON");
            return;
        }

        /*
         * GET JSON VALUES
         */
        String acadid =
                dataObject.has("acadid")
                && !dataObject.get("acadid").isJsonNull()
                ? dataObject.get("acadid").getAsString().trim()
                : "";

        String blockid =
                dataObject.has("blockid")
                && !dataObject.get("blockid").isJsonNull()
                ? dataObject.get("blockid").getAsString().trim()
                : "";

        String floid =
                dataObject.has("floid")
                && !dataObject.get("floid").isJsonNull()
                ? dataObject.get("floid").getAsString().trim()
                : "";

        String rpid =
                dataObject.has("rpid")
                && !dataObject.get("rpid").isJsonNull()
                ? dataObject.get("rpid").getAsString().trim()
                : "";

        String romid =
                dataObject.has("romid")
                && !dataObject.get("romid").isJsonNull()
                ? dataObject.get("romid").getAsString().trim()
                : "";

        String romutili =
                dataObject.has("romutili")
                && !dataObject.get("romutili").isJsonNull()
                ? dataObject.get("romutili").getAsString().trim()
                : "";
        String status="active";
        String description =
                dataObject.has("description")
                && !dataObject.get("description").isJsonNull()
                ? dataObject.get("description").getAsString().trim()
                : "";

        try {

            if (acadid.isEmpty()
                    || "0".equalsIgnoreCase(acadid)
                    || "null".equalsIgnoreCase(acadid)) {

                response.getWriter().write("INVALID_ACADEMIC_YEAR");
                return;
            }

            if (blockid.isEmpty()
                    || "0".equalsIgnoreCase(blockid)
                    || "null".equalsIgnoreCase(blockid)) {

                response.getWriter().write("INVALID_BLOCK");
                return;
            }

            if (floid.isEmpty()
                    || "0".equalsIgnoreCase(floid)
                    || "null".equalsIgnoreCase(floid)) {

                response.getWriter().write("INVALID_FLOOR");
                return;
            }
            if (rpid.isEmpty()
                    || "0".equalsIgnoreCase(rpid)
                    || "null".equalsIgnoreCase(rpid)) {

                response.getWriter().write("INVALID_ROOM_PURPOSE");
                return;
            }

            if (romid.isEmpty()
                    || "0".equalsIgnoreCase(romid)
                    || "null".equalsIgnoreCase(romid)) {

                response.getWriter().write("INVALID_ROOM_NUMBER");
                return;
            }

            if (romutili.isEmpty()
                    || "0".equalsIgnoreCase(romutili)
                    || "null".equalsIgnoreCase(romutili)) {

                response.getWriter().write("INVALID_ROOM_UTILIZATION");
                return;
            }

            bean.setAcadid(acadid);
            bean.setBloid(blockid);
            bean.setFloid(floid);
            bean.setRpid(rpid);
            bean.setRomid(romid);
            bean.setRomutili(romutili);
            bean.setDescription(description);
            bean.setUsername(settedusername);
            bean.setStatus(status);
            log.debug(
                    "Add room utilization request received. " +
                    "acadid: {}, blockid: {}, floid: {}, rpid: {}, " +
                    "romid: {}, romutili: {}, description: {}",
                    acadid,
                    blockid,
                    floid,
                    rpid,
                    romid,
                    romutili,
                    description
            );

            /*
             * SERVICE CALL
             *
             * Change this method name if your actual
             * CalendarService method has a different name.
             */
            RoomSettingsBean roomSettingsBean =
                    roomUtilService.addRoomUtilization(bean);

            /*
             * SERVICE RESPONSE
             */
            if (roomSettingsBean != null
                    && roomSettingsBean.getRomutid() != null) {

                log.debug(
                        "Add room utilization successful. " +
                        "schid: {}, acadid: {}, blockid: {}, " +
                        "floid: {}, rpid: {}, romid: {}",
                        roomSettingsBean.getRomutid(),
                        acadid,
                        blockid,
                        floid,
                        rpid,
                        romid
                );

                response.getWriter().write(
                		roomSettingsBean.getRomutid()
                );

            } else {

                log.error(
                        "Failed to add room utilization. " +
                        "Service returned null or unpopulated bean."
                );

                response.getWriter().write("FAILED");
            }

        } catch (IllegalArgumentException e) {
            log.warn(
                    "Validation error while adding room utilization: {}",
                    e.getMessage(),
                    e
            );
            response.getWriter().write("VALIDATION_ERROR");
        } catch (Exception e) {
            log.error(
                    "Unexpected error while adding room utilization. " +
                    "acadid: {}, blockid: {}, floid: {}, rpid: {}, " +
                    "romid: {}",
                    acadid,
                    blockid,
                    floid,
                    rpid,
                    romid,
                    e
            );
            response.getWriter().write("SYSTEM_ERROR");
        }
    }
}
