package com.mkjcstock.controller.calendar.events;

import java.io.BufferedReader;
import java.io.IOException;
import java.sql.SQLException;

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

@WebServlet("/AddCalendarEvent")
public class AddCalendarEvent extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log =
            LogManager.getLogger(AddCalendarEvent.class);

    private static final String JSP_PATH =
            "/WEB-INF/portal/calendareventaddition.jsp";

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher =
                request.getRequestDispatcher(JSP_PATH);

        HttpSession session = request.getSession();

		String username = "unknown";

		if (session != null && session.getAttribute("username") != null) {

			username = String.valueOf(session.getAttribute("username"));
		}

        // --------------------------------------------------
        // 1. READ JSON PAYLOAD
        // --------------------------------------------------

        StringBuilder jsonBuffer = new StringBuilder();
        String line;

        try (BufferedReader reader = request.getReader()) {

            while ((line = reader.readLine()) != null) {
                jsonBuffer.append(line);
            }

        } catch (Exception e) {

            log.error(
                "Error reading JSON stream: "
                + e.getMessage(),
                e
            );
        }

        // --------------------------------------------------
        // 2. PARSE JSON OBJECT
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
                "Parsing failed. Invalid JSON layout received.",
                e
            );
        }

        if (dataObject == null) {

            request.getSession().setAttribute(
                    "errorMessage",
                    "Invalid payload request received."
            );

            dispatcher.forward(request, response);
            return;
        }

        // --------------------------------------------------
        // 3. READ JSON FIELDS
        // --------------------------------------------------

        String scheduletype =
                dataObject.has("scheduletype")
                && !dataObject.get("scheduletype").isJsonNull()
                ? dataObject.get("scheduletype")
                        .getAsString()
                        .trim()
                : "";
        System.out.println("selected schedule type is "+scheduletype);

        String eventtitle =
                dataObject.has("eventtitle")
                && !dataObject.get("eventtitle").isJsonNull()
                ? dataObject.get("eventtitle")
                        .getAsString()
                        .trim()
                : "";

        String eventplace =
                dataObject.has("eventplace")
                && !dataObject.get("eventplace").isJsonNull()
                ? dataObject.get("eventplace")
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

        String status = "active";

        // --------------------------------------------------
        // 4. VALIDATION
        // --------------------------------------------------

        try {

            if (scheduletype.isEmpty()
                    || "null".equalsIgnoreCase(scheduletype)) {

                request.getSession().setAttribute(
                        "errorMessage",
                        "Enter appropriate Schedule Type."
                );

                dispatcher.forward(request, response);
                return;
            }

            if (eventtitle.isEmpty()
                    || "null".equalsIgnoreCase(eventtitle)) {

                request.getSession().setAttribute(
                        "errorMessage",
                        "Enter appropriate Event Title."
                );

                dispatcher.forward(request, response);
                return;
            }

            if (eventplace.isEmpty()
                    || "null".equalsIgnoreCase(eventplace)) {

                request.getSession().setAttribute(
                        "errorMessage",
                        "Enter appropriate Event Place."
                );

                dispatcher.forward(request, response);
                return;
            }

            if (targetaudi.isEmpty()
                    || "null".equalsIgnoreCase(targetaudi)) {

                request.getSession().setAttribute(
                        "errorMessage",
                        "Enter appropriate Target Audience."
                );

                dispatcher.forward(request, response);
                return;
            }

            if (startdate.isEmpty()
                    || "null".equalsIgnoreCase(startdate)) {

                request.getSession().setAttribute(
                        "errorMessage",
                        "Enter Start Date."
                );

                dispatcher.forward(request, response);
                return;
            }

            if (enddate.isEmpty()
                    || "null".equalsIgnoreCase(enddate)) {

                request.getSession().setAttribute(
                        "errorMessage",
                        "Enter End Date."
                );

                dispatcher.forward(request, response);
                return;
            }

            if (starttime.isEmpty()
                    || "null".equalsIgnoreCase(starttime)) {

                request.getSession().setAttribute(
                        "errorMessage",
                        "Enter Start Time."
                );

                dispatcher.forward(request, response);
                return;
            }

            if (endtime.isEmpty()
                    || "null".equalsIgnoreCase(endtime)) {

                request.getSession().setAttribute(
                        "errorMessage",
                        "Enter End Time."
                );

                dispatcher.forward(request, response);
                return;
            }

            if (description.isEmpty()
                    || "null".equalsIgnoreCase(description)) {

                request.getSession().setAttribute(
                        "errorMessage",
                        "Enter proper description."
                );

                dispatcher.forward(request, response);
                return;
            }

            if (status.isEmpty()
                    || "null".equalsIgnoreCase(status)) {

                request.getSession().setAttribute(
                        "errorMessage",
                        "Refresh and try again."
                );

                dispatcher.forward(request, response);
                return;
            }

            // --------------------------------------------------
            // 5. CREATE BEAN
            // --------------------------------------------------

            CalendarBean bean = new CalendarBean();

            bean.setTypename(scheduletype);
            bean.setTitle(eventtitle);
            bean.setPlace(eventplace);
            bean.setTargetaudi(targetaudi);
            bean.setStartdate(startdate);
            bean.setEnddate(enddate);
            bean.setStarttime(starttime);
            bean.setEndtime(endtime);
            bean.setDescription(description);
            bean.setStatus(status);
            bean.setUsername(username);
            // --------------------------------------------------
            // 6. SERVICE CALL
            // --------------------------------------------------

            CalendarService calendarService =
                    new CalendarService();

            CalendarBean calendarBean =
                    calendarService.addCalendarEventDetails(bean);

            // --------------------------------------------------
            // 7. SERVICE RESPONSE
            // --------------------------------------------------

            if (calendarBean != null
                    && calendarBean.getEventid() != null) {

                log.info(
                    "Successfully added Calendar Event: "
                    + calendarBean.getEventid()
                );

                request.getSession().setAttribute(
                        "successMessage",
                        "Successfully added Calendar Event ("
                        + calendarBean.getEventid()
                        + ") added successfully!"
                );

                dispatcher.forward(request, response);

            } else {

                log.error(
                    "Failed to create Calendar Event. "
                    + "Service returned null or unpopulated bean."
                );

                request.getSession().setAttribute(
                        "errorMessage",
                        "Failed to add Calendar Event. "
                        + "Event already exists. Please try again."
                );

                dispatcher.forward(request, response);
            }

        } catch (IllegalArgumentException e) {

            log.warn(
                "Validation error during Calendar Event creation: "
                + e.getMessage(),
                e
            );

            request.getSession().setAttribute(
                    "errorMessage",
                    e.getMessage()
            );

            dispatcher.forward(request, response);

        } catch (SQLException e) {

            log.error(
                "Database error occurred while adding "
                + "Calendar Event: "
                + e.getMessage(),
                e
            );

            request.getSession().setAttribute(
                    "errorMessage",
                    "A database error occurred. "
                    + "Please try again later or contact support."
            );

            dispatcher.forward(request, response);

        } catch (Exception e) {

            log.error(
                "Unexpected error while adding Calendar Event: "
                + e.getMessage(),
                e
            );

            request.getSession().setAttribute(
                    "errorMessage",
                    "An unexpected error occurred. "
                    + "Please contact support."
            );

            dispatcher.forward(request, response);
        }
    }
}
