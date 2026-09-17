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

@WebServlet("/UpdateRoomUtilization")
public class UpdateRoomUtilization extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log =
            LogManager.getLogger(UpdateRoomUtilization.class);
    private static final String EDIT_JSP_PATH =
            "/WEB-INF/portal/roomlayoutsettings.jsp";
    public UpdateRoomUtilization() {
        super();
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

    	RoomUtilizationService inexService =
                new RoomUtilizationService();
    	RoomSettingsBean bean =
                new RoomSettingsBean();
        HttpSession session =
                request.getSession();
        RequestDispatcher dispatcher =
                request.getRequestDispatcher(EDIT_JSP_PATH);

        // --------------------------------------------------
        // 1. READ JSON PAYLOAD
        // --------------------------------------------------

        StringBuilder jsonBuffer =
                new StringBuilder();

        String line;

        try (BufferedReader reader =
                request.getReader()) {

            while ((line = reader.readLine()) != null) {
                jsonBuffer.append(line);
            }

        } catch (Exception e) {

            log.error(
                "Error reading JSON request body: "
                + e.getMessage(),
                e
            );

            session.setAttribute(
                "errorMessage",
                "Unable to read request data."
            );

            dispatcher.forward(request, response);
            return;
        }

        log.debug(
            "Update Calendar Event JSON received: {}",
            jsonBuffer.toString()
        );

        // --------------------------------------------------
        // 2. PARSE JSON
        // --------------------------------------------------
        Gson gson = new Gson();
        JsonObject dataObject = null;
        try {
            dataObject = gson.fromJson(
                    jsonBuffer.toString(),
                    JsonObject.class
            );
        } catch (Exception e) {
            log.error(
                "Invalid JSON received for Calendar Event update.",
                e
            );

            session.setAttribute(
                "errorMessage",
                "Invalid request data received."
            );

            dispatcher.forward(request, response);
            return;
        }

        if (dataObject == null) {

            session.setAttribute(
                "errorMessage",
                "Invalid payload request received."
            );

            dispatcher.forward(request, response);
            return;
        }

        // --------------------------------------------------
        // 3. READ JSON VALUES
        // --------------------------------------------------

        String romutid =
                dataObject.has("romutid")
                && !dataObject.get("romutid").isJsonNull()
                ? dataObject.get("romutid")
                        .getAsString()
                        .trim()
                : "";

        

        String uromuti =
                dataObject.has("uromuti")
                && !dataObject.get("uromuti").isJsonNull()
                ? dataObject.get("uromuti")
                        .getAsString()
                        .trim()
                : "";

        String udescription =
                dataObject.has("udescription")
                && !dataObject.get("udescription").isJsonNull()
                ? dataObject.get("udescription")
                        .getAsString()
                        .trim()
                : "";

        String status =
                dataObject.has("status")
                && !dataObject.get("status").isJsonNull()
                ? dataObject.get("status")
                        .getAsString()
                        .trim()
                : "";

       
        // --------------------------------------------------
        // 4. VALIDATION
        // --------------------------------------------------

        try {
            if (romutid.isEmpty()
                    || "null".equalsIgnoreCase(romutid)) {
                session.setAttribute(
                    "errorMessage",
                    "Refresh the page and try again."
                );
                dispatcher.forward(request, response);
                return;
            }
            if (uromuti.isEmpty()
                    || "null".equalsIgnoreCase(uromuti)) {
                session.setAttribute(
                    "errorMessage",
                    "Enter appropriate Event Title."
                );
                dispatcher.forward(request, response);
                return;
            }
            if (udescription.isEmpty()
                    || "null".equalsIgnoreCase(udescription)) {
                session.setAttribute(
                    "errorMessage",
                    "Enter appropriate Event Place."
                );
                dispatcher.forward(request, response);
                return;
            }
            if (status.isEmpty()|| "null".equalsIgnoreCase(status)) {
                session.setAttribute(
                    "errorMessage",
                    "Select appropriate Target Audience."
                );
                dispatcher.forward(request, response);
                return;
            }
            bean.setRomutid(romutid);
            bean.setRomutili(uromuti);
            bean.setDescription(udescription);
            bean.setStatus(status);
            boolean updateSuccess =
                    inexService.updateRoomUtilization(bean);
            if (updateSuccess) {
                log.info(
                    "Room Utilization updated successfully. "
                    + "Room Utilization ID: {}",
                    romutid
                );
                session.setAttribute("successMessage",
                    "Room Utilization details updated successfully!");
            	} else {
                log.warn(
                    "Room Utilization update failed. "
                    + "Room Utilization ID: {}",
                    romutid
                );
               session.setAttribute(
                    "errorMessage",
                    "Failed to update Room Utilization details. "
                    + "Please verify your inputs."
                );
            }
        } catch (IllegalArgumentException e) {
            log.warn("Validation error while updating Room Utilization "
                + "with Room Utilization ID: {}",romutid,e);
            session.setAttribute("errorMessage",e.getMessage());
        } catch (Exception e) {
            log.error("Unexpected error while updating Room Utilization Event with Room Utilization ID: {}",
                romutid,e);
            session.setAttribute("errorMessage","A system error occurred. Changes were safely discarded."
            );
        }
        log.trace("Forwarding Room Utilization update response to JSP.");
        dispatcher.forward(request, response);
    }
}
