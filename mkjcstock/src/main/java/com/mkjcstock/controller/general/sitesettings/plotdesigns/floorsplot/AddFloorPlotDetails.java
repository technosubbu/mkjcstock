package com.mkjcstock.controller.general.sitesettings.plotdesigns.floorsplot;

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

@WebServlet("/AddFloorPlotDetails")
public class AddFloorPlotDetails extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log =
            LogManager.getLogger(AddFloorPlotDetails.class);

    public AddFloorPlotDetails() {
        super();
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");
        SpacesorAreasService floorElementService =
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
        // READ JSON REQUEST BODY
        // =====================================================

        StringBuilder jsonBuffer =
                new StringBuilder();

        try (BufferedReader reader = request.getReader()) {

            String line;

            while ((line = reader.readLine()) != null) {
                jsonBuffer.append(line);
            }

        } catch (Exception e) {

            log.error(
                    "Error reading Add Floor Map Details JSON request.",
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
                    "Invalid JSON received for Add Floor Map Details.",
                    e
            );

            response.getWriter().write("INVALID_JSON");
            return;
        }

        if (dataObject == null) {

            log.error(
                    "Empty JSON payload received for Add Floor Map Details."
            );

            response.getWriter().write("INVALID_JSON");
            return;
        }

        // =====================================================
        // GET ACADEMIC YEAR
        // =====================================================

        String pracayr =
                getString(dataObject, "pracayr");

        // =====================================================
        // GET BLOCK
        // =====================================================

        String blockname =
                getString(dataObject, "blockname");

        // =====================================================
        // GET FLOOR
        // =====================================================

        String floorname =
                getString(dataObject, "floorname");

        // =====================================================
        // GET ELEMENT TYPE
        // =====================================================

        String elementtype =
                getString(dataObject, "elementtype");

        // =====================================================
        // GET ELEMENT NAME
        // =====================================================

        String elementname =
                getString(dataObject, "elementname");

        // =====================================================
        // GET SHAPE TYPE
        // =====================================================

        String shapetype =
                getString(dataObject, "shapetype");

        // =====================================================
        // GET POSITION
        // =====================================================

        String posx =
                getString(dataObject, "posx");

        String posy =
                getString(dataObject, "posy");

        // =====================================================
        // GET DIMENSIONS
        // =====================================================

        String width =
                getString(dataObject, "width");

        String height =
                getString(dataObject, "height");

        // =====================================================
        // GET ROTATION / Z INDEX
        // =====================================================

        String rotation =
                getString(dataObject, "rotation");

        String zindex =
                getString(dataObject, "zindex");

        // =====================================================
        // GET COLORS
        // =====================================================

        String fillcolor =
                getString(dataObject, "fillcolor");

        String strokecolor =
                getString(dataObject, "strokecolor");

        // =====================================================
        // GET LABEL COORDINATES
        // =====================================================

        String labelx =
                getString(dataObject, "labelx");

        String labely =
                getString(dataObject, "labely");

        // =====================================================
        // GET SHAPE POINTS
        // =====================================================

        String points =
                getString(dataObject, "points");


        log.debug(
                "Add Floor Map Details request received. " +
                "pracayr={}, blockname={}, floorname={}, " +
                "elementtype={}, elementname={}, shapetype={}",
                pracayr,
                blockname,
                floorname,
                elementtype,
                elementname,
                shapetype
        );


        // =====================================================
        // VALIDATION
        // =====================================================

        if (pracayr.isEmpty()
                || "0".equalsIgnoreCase(pracayr)
                || "null".equalsIgnoreCase(pracayr)) {

            response.getWriter().write("INVALID_ACADEMIC_YEAR");
            return;
        }


        if (blockname.isEmpty()
                || "0".equalsIgnoreCase(blockname)
                || "null".equalsIgnoreCase(blockname)) {

            response.getWriter().write("INVALID_BLOCK");
            return;
        }


        if (floorname.isEmpty()
                || "0".equalsIgnoreCase(floorname)
                || "null".equalsIgnoreCase(floorname)) {

            response.getWriter().write("INVALID_FLOOR");
            return;
        }


        if (elementtype.isEmpty()
                || "0".equalsIgnoreCase(elementtype)
                || "null".equalsIgnoreCase(elementtype)) {

            response.getWriter().write("INVALID_ELEMENT_TYPE");
            return;
        }


        if (elementname.isEmpty()
                || "0".equalsIgnoreCase(elementname)
                || "null".equalsIgnoreCase(elementname)) {

            response.getWriter().write("INVALID_ELEMENT_NAME");
            return;
        }


        if (shapetype.isEmpty()
                || "0".equalsIgnoreCase(shapetype)
                || "null".equalsIgnoreCase(shapetype)) {

            response.getWriter().write("INVALID_SHAPE_TYPE");
            return;
        }
        if (("polygon".equalsIgnoreCase(shapetype)
                || "custom".equalsIgnoreCase(shapetype))
                && points.isEmpty()) {

            response.getWriter().write("INVALID_POINTS");
            return;
        }

        if (!isNumeric(posx)
                || !isNumeric(posy)
                || !isNumeric(width)
                || !isNumeric(height)
                || !isNumeric(rotation)
                || !isNumeric(zindex)
                || !isNumeric(labelx)
                || !isNumeric(labely)) {

            log.warn(
                    "Invalid numeric value received for Floor Map Details."
            );

            response.getWriter().write("VALIDATION_ERROR");
            return;
        }


        // =====================================================
        // SET BEAN
        // =====================================================

        bean.setAcadid(pracayr);
        bean.setBlockname(blockname);
        bean.setFloorname(floorname);

        bean.setSpaceorarea(elementtype);
        bean.setElementname(elementname);
        bean.setShapetype(shapetype);

        bean.setPosx(posx);
        bean.setPosy(posy);

        bean.setWidth(width);
        bean.setHeight(height);

        bean.setRotation(rotation);
        bean.setZindex(zindex);

        bean.setFillcolor(fillcolor);
        bean.setStrokecolor(strokecolor);

        bean.setLabelx(labelx);
        bean.setLabely(labely);

        bean.setPoints(points);

        bean.setUsername(settedusername);
        bean.setStatus("active");


        // =====================================================
        // SAVE
        // =====================================================

        try {

        	RoomSettingsBean savedBean =
                    floorElementService.addFloorMapDetails(bean);


            // =================================================
            // SUCCESS
            // =================================================

            if (savedBean != null
                    && savedBean.getFloorelementid() != null
                    && !savedBean.getFloorelementid()
                            .trim()
                            .isEmpty()) {

                String floorElementId =
                        savedBean.getFloorelementid().trim();

                log.info(
                        "Floor element added successfully. " +
                        "floorelementid={}, elementname={}, username={}",
                        floorElementId,
                        elementname,
                        settedusername
                );

                response.getWriter()
                        .write(floorElementId);

            } else {

                log.error(
                        "Failed to add Floor Element. " +
                        "Service returned null or empty ID."
                );

                response.getWriter().write("FAILED");
            }


        } catch (IllegalArgumentException e) {

            log.warn(
                    "Validation error while adding Floor Element: {}",
                    e.getMessage(),
                    e
            );

            response.getWriter().write("VALIDATION_ERROR");


        } catch (Exception e) {

            log.error(
                    "Unexpected error while adding Floor Element. " +
                    "elementname={}, shapetype={}",
                    elementname,
                    shapetype,
                    e
            );

            response.getWriter().write("SYSTEM_ERROR");
        }
    }


    // =========================================================
    // HELPER : GET STRING FROM JSON
    // =========================================================

    private String getString(
            JsonObject object,
            String property) {

        try {

            if (object.has(property)
                    && !object.get(property).isJsonNull()) {

                return object.get(property)
                        .getAsString()
                        .trim();
            }

        } catch (Exception e) {

            log.warn(
                    "Unable to read JSON property: {}",
                    property,
                    e
            );
        }

        return "";
    }


    // =========================================================
    // HELPER : NUMERIC VALIDATION
    // =========================================================

    private boolean isNumeric(String value) {

        if (value == null || value.trim().isEmpty()) {
            return false;
        }

        try {

            Double.parseDouble(value.trim());

            return true;

        } catch (NumberFormatException e) {

            return false;
        }
    }
}