package com.mkjcstock.controller.general.sitesettings.spaceorareas;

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
import com.mkjcstock.service.roomutilization.SpacesorAreasService;

@WebServlet("/UpdateSpaceorAreas")
public class UpdateSpaceorAreas extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log =
            LogManager.getLogger(UpdateSpaceorAreas.class);
    private static final String EDIT_JSP_PATH =
            "/WEB-INF/portal/elementtypesettings.jsp";
    public UpdateSpaceorAreas() {
        super();
    }
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
    	SpacesorAreasService inexService =
                new SpacesorAreasService();
    	RoomSettingsBean bean =
                new RoomSettingsBean();
        HttpSession session =
                request.getSession();
        RequestDispatcher dispatcher =
                request.getRequestDispatcher(EDIT_JSP_PATH);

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
                "Invalid JSON received for Space or Areas update.",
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
        String spaceid =
                dataObject.has("spaceid")
                && !dataObject.get("spaceid").isJsonNull()
                ? dataObject.get("spaceid")
                        .getAsString()
                        .trim()
                : "";
        String utype =
                dataObject.has("utype")
                && !dataObject.get("utype").isJsonNull()
                ? dataObject.get("utype")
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
        try {
            if (spaceid.isEmpty()
                    || "null".equalsIgnoreCase(spaceid)) {
                session.setAttribute(
                    "errorMessage",
                    "Refresh the page and try again."
                );
                dispatcher.forward(request, response);
                return;
            }
            if (utype.isEmpty()
                    || "null".equalsIgnoreCase(utype)) {
                session.setAttribute(
                    "errorMessage",
                    "Enter appropriate Spaces or Areas."
                );
                dispatcher.forward(request, response);
                return;
            }
            if (udescription.isEmpty()
                    || "null".equalsIgnoreCase(udescription)) {
                session.setAttribute(
                    "errorMessage",
                    "Enter appropriate Description."
                );
                dispatcher.forward(request, response);
                return;
            }
            if (status.isEmpty()|| "null".equalsIgnoreCase(status)) {
                session.setAttribute(
                    "errorMessage",
                    "Select appropriate status."
                );
                dispatcher.forward(request, response);
                return;
            }
            System.out.println("space id "+spaceid+ "utype= "+utype+" description= "+udescription+" status= "+status );
            bean.setSpaceid(spaceid);
            bean.setType(utype);
            bean.setDescription(udescription);
            bean.setStatus(status);
            boolean updateSuccess =
                    inexService.updateSpacesorAreas(bean);
            if (updateSuccess) {
                log.info(
                    "Space or Area updated successfully. "
                    + "Space or Area ID: {}",
                    spaceid
                );
                session.setAttribute("successMessage",
                    "Space or Area details updated successfully!");
            	} else {
                log.warn(
                    "Space or Area update failed. "
                    + "Space or Area ID: {}",
                    spaceid
                );
               session.setAttribute(
                    "errorMessage",
                    "Failed to update Space or Area details. "
                    + "Please verify your inputs."
                );
            }
        } catch (IllegalArgumentException e) {
            log.warn("Validation error while updating Space or Area "
                + "with Space or Area ID: {}",spaceid,e);
            session.setAttribute("errorMessage",e.getMessage());
        } catch (Exception e) {
            log.error("Unexpected error while updating Space or Area ID: {}",
            		spaceid,e);
            session.setAttribute("errorMessage","A system error occurred. Changes were safely discarded."
            );
        }
        log.trace("Forwarding Space or Area update response to JSP.");
        dispatcher.forward(request, response);
    }
}