package com.mkjcstock.controller.calendar.events;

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

import com.mkjcstock.bean.calendar.CalendarBean;
import com.mkjcstock.service.calendar.CalendarService;

@WebServlet("/UpdateCalendarEvent")
public class UpdateCalendarEvent extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log =
            LogManager.getLogger(UpdateCalendarEvent.class);

    private static final String EDIT_JSP_PATH =
            "/WEB-INF/portal/calendareventaddition.jsp";

    public UpdateCalendarEvent() {
        super();
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        CalendarService inexService =
                new CalendarService();

        CalendarBean bean =
                new CalendarBean();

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

        String eventid =
                dataObject.has("eventid")
                && !dataObject.get("eventid").isJsonNull()
                ? dataObject.get("eventid")
                        .getAsString()
                        .trim()
                : "";

        

        String title =
                dataObject.has("title")
                && !dataObject.get("title").isJsonNull()
                ? dataObject.get("title")
                        .getAsString()
                        .trim()
                : "";

        String place =
                dataObject.has("place")
                && !dataObject.get("place").isJsonNull()
                ? dataObject.get("place")
                        .getAsString()
                        .trim()
                : "";

        String targetaudi =
                dataObject.has("targetaudi")
                && !dataObject.get("targetaudi").isJsonNull()
                ? dataObject.get("targetaudi")
                        .getAsString()
                        .trim()
                : "";

        String startdate =
                dataObject.has("startdate")
                && !dataObject.get("startdate").isJsonNull()
                ? dataObject.get("startdate")
                        .getAsString()
                        .trim()
                : "";

        String enddate =
                dataObject.has("enddate")
                && !dataObject.get("enddate").isJsonNull()
                ? dataObject.get("enddate")
                        .getAsString()
                        .trim()
                : "";

        String starttime =
                dataObject.has("starttime")
                && !dataObject.get("starttime").isJsonNull()
                ? dataObject.get("starttime")
                        .getAsString()
                        .trim()
                : "";

        String endtime =
                dataObject.has("endtime")
                && !dataObject.get("endtime").isJsonNull()
                ? dataObject.get("endtime")
                        .getAsString()
                        .trim()
                : "";

        String description =
                dataObject.has("description")
                && !dataObject.get("description").isJsonNull()
                ? dataObject.get("description")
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

            if (eventid.isEmpty()
                    || "null".equalsIgnoreCase(eventid)) {

                session.setAttribute(
                    "errorMessage",
                    "Refresh the page and try again."
                );

                dispatcher.forward(request, response);
                return;
            }

            if (title.isEmpty()
                    || "null".equalsIgnoreCase(title)) {

                session.setAttribute(
                    "errorMessage",
                    "Enter appropriate Event Title."
                );

                dispatcher.forward(request, response);
                return;
            }

            if (place.isEmpty()
                    || "null".equalsIgnoreCase(place)) {

                session.setAttribute(
                    "errorMessage",
                    "Enter appropriate Event Place."
                );

                dispatcher.forward(request, response);
                return;
            }

            if (targetaudi.isEmpty()
                    || "null".equalsIgnoreCase(targetaudi)) {

                session.setAttribute(
                    "errorMessage",
                    "Select appropriate Target Audience."
                );

                dispatcher.forward(request, response);
                return;
            }

            if (startdate.isEmpty()
                    || "null".equalsIgnoreCase(startdate)) {

                session.setAttribute(
                    "errorMessage",
                    "Enter Start Date."
                );

                dispatcher.forward(request, response);
                return;
            }

            if (enddate.isEmpty()
                    || "null".equalsIgnoreCase(enddate)) {

                session.setAttribute(
                    "errorMessage",
                    "Enter End Date."
                );

                dispatcher.forward(request, response);
                return;
            }

            if (starttime.isEmpty()
                    || "null".equalsIgnoreCase(starttime)) {

                session.setAttribute(
                    "errorMessage",
                    "Enter Start Time."
                );

                dispatcher.forward(request, response);
                return;
            }

            if (endtime.isEmpty()
                    || "null".equalsIgnoreCase(endtime)) {

                session.setAttribute(
                    "errorMessage",
                    "Enter End Time."
                );

                dispatcher.forward(request, response);
                return;
            }

            if (description.isEmpty()
                    || "null".equalsIgnoreCase(description)) {

                session.setAttribute(
                    "errorMessage",
                    "Enter proper description."
                );

                dispatcher.forward(request, response);
                return;
            }

            if (status.isEmpty()
                    || "null".equalsIgnoreCase(status)) {

                session.setAttribute(
                    "errorMessage",
                    "Select appropriate Status."
                );

                dispatcher.forward(request, response);
                return;
            }

            // --------------------------------------------------
            // 5. SET BEAN VALUES
            // --------------------------------------------------

            bean.setEventid(eventid);
            bean.setTitle(title);
            bean.setPlace(place);
            bean.setTargetaudi(targetaudi);
            bean.setStartdate(startdate);
            bean.setEnddate(enddate);
            bean.setStarttime(starttime);
            bean.setEndtime(endtime);
            bean.setDescription(description);
            bean.setStatus(status);

            log.debug(
                "Calendar Event bean populated successfully. "
                + "Event ID: {}",
                eventid
            );

            // --------------------------------------------------
            // 6. SERVICE CALL
            // --------------------------------------------------

            boolean updateSuccess =
                    inexService.updateEventDetails(bean);

            // --------------------------------------------------
            // 7. PROCESS SERVICE RESPONSE
            // --------------------------------------------------

            if (updateSuccess) {

                log.info(
                    "Calendar Event updated successfully. "
                    + "Event ID: {}",
                    eventid
                );

                session.setAttribute(
                    "successMessage",
                    "Calendar Event details updated successfully!"
                );

            } else {

                log.warn(
                    "Calendar Event update failed. "
                    + "Event ID: {}",
                    eventid
                );

                session.setAttribute(
                    "errorMessage",
                    "Failed to update Calendar Event details. "
                    + "Please verify your inputs."
                );
            }

        } catch (IllegalArgumentException e) {

            log.warn(
                "Validation error while updating Calendar Event "
                + "with Event ID: {}",
                eventid,
                e
            );

            session.setAttribute(
                "errorMessage",
                e.getMessage()
            );

        } catch (Exception e) {

            log.error(
                "Unexpected error while updating Calendar Event "
                + "with Event ID: {}",
                eventid,
                e
            );

            session.setAttribute(
                "errorMessage",
                "A system error occurred. "
                + "Changes were safely discarded."
            );
        }

        // --------------------------------------------------
        // 8. FORWARD TO JSP
        // --------------------------------------------------

        log.trace(
            "Forwarding Calendar Event update response to JSP."
        );

        dispatcher.forward(request, response);
    }
}
