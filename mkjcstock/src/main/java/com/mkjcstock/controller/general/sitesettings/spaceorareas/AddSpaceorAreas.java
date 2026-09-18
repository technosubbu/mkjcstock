package com.mkjcstock.controller.general.sitesettings.spaceorareas;

import java.io.BufferedReader;
import java.io.IOException;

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

@WebServlet("/AddSpaceorAreas")
public class AddSpaceorAreas extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log =
            LogManager.getLogger(AddSpaceorAreas.class);

    public AddSpaceorAreas() {
        super();
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");

        SpacesorAreasService roomUtilService =
                new SpacesorAreasService();

        RoomSettingsBean bean =
                new RoomSettingsBean();

        // =====================================================
        // SESSION
        // =====================================================

        HttpSession sessionobj =
                request.getSession(false);

        String settedusername =
                (sessionobj != null)
                        ? (String) sessionobj.getAttribute("username")
                        : "unknownUser";

        // =====================================================
        // READ REQUEST BODY
        // =====================================================

        StringBuilder jsonBuffer = new StringBuilder();

        try (BufferedReader reader = request.getReader()) {

            String line;

            while ((line = reader.readLine()) != null) {
                jsonBuffer.append(line);
            }

        } catch (Exception e) {

            log.error(
                    "Error reading Add Space or Areas JSON request.",
                    e
            );

            response.getWriter().write("SYSTEM_ERROR");
            return;
        }

        // =====================================================
        // PARSE JSON
        // =====================================================

        JsonObject dataObject;

        try {

            Gson gson = new Gson();

            dataObject = gson.fromJson(
                    jsonBuffer.toString(),
                    JsonObject.class
            );

        } catch (Exception e) {

            log.error(
                    "Invalid JSON received for Add Space or Areas.",
                    e
            );

            response.getWriter().write("INVALID_JSON");
            return;
        }

        if (dataObject == null) {

            log.error(
                    "Empty JSON payload received for Add Space or Areas."
            );

            response.getWriter().write("INVALID_JSON");
            return;
        }

        // =====================================================
        // GET TYPE
        // =====================================================

        String type =
                dataObject.has("typeofspace")
                && !dataObject.get("typeofspace").isJsonNull()
                ? dataObject.get("typeofspace")
                        .getAsString()
                        .trim()
                : "";

        // =====================================================
        // GET DESCRIPTION
        // =====================================================

        String description =
                dataObject.has("description")
                && !dataObject.get("description").isJsonNull()
                ? dataObject.get("description")
                        .getAsString()
                        .trim()
                : "";

        log.debug(
                "Add Space or Areas request received. type={}, description={}",
                type,
                description
        );

        // =====================================================
        // VALIDATE TYPE
        // =====================================================

        if (type.isEmpty()
                || "0".equalsIgnoreCase(type)
                || "null".equalsIgnoreCase(type)) {

            response.getWriter().write("INVALID_TYPE");
            return;
        }

        // =====================================================
        // VALIDATE DESCRIPTION
        // =====================================================

        if (description.isEmpty()
                || "0".equalsIgnoreCase(description)
                || "null".equalsIgnoreCase(description)) {

            response.getWriter().write("VALIDATION_ERROR");
            return;
        }

        // =====================================================
        // SET BEAN
        // =====================================================

        bean.setType(type);
        bean.setDescription(description);
        bean.setUsername(settedusername);
        bean.setStatus("active");

        // =====================================================
        // SAVE
        // =====================================================

        try {

            RoomSettingsBean roomSettingsBean =
                    roomUtilService.addSpacesorAreas(bean);

            // =================================================
            // SUCCESS
            // =================================================

            if (roomSettingsBean != null
                    && roomSettingsBean.getSpaceid() != null
                    && !roomSettingsBean.getSpaceid().trim().isEmpty()) {

                String spaceId =
                        roomSettingsBean.getSpaceid().trim();

                log.info(
                        "Space or Area added successfully. spaceid={}, type={}, username={}",
                        spaceId,
                        type,
                        settedusername
                );

                response.getWriter().write(spaceId);

            } else {

                log.error(
                        "Failed to add Space or Area. Service returned null or empty spaceid."
                );

                response.getWriter().write("FAILED");
            }

        } catch (IllegalArgumentException e) {

            log.warn(
                    "Validation error while adding Space or Areas: {}",
                    e.getMessage(),
                    e
            );

            response.getWriter().write("VALIDATION_ERROR");

        } catch (Exception e) {

            log.error(
                    "Unexpected error while adding Spaces or Areas. type={}, description={}",
                    type,
                    description,
                    e
            );

            response.getWriter().write("SYSTEM_ERROR");
        }
    }
}
