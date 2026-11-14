package com.mkjcstock.controller.roomshifting;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.bean.roomshifting.RoomShiftingBean;
import com.mkjcstock.service.roomshifting.RoomShiftingService;

@WebServlet("/AddSpecRoomShifting")
@MultipartConfig
public class AddSpecRoomShifting extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log =
            LogManager.getLogger(AddSpecRoomShifting.class);

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response) throws IOException {
        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");
        try {
            RoomShiftingService service = new RoomShiftingService();
            HttpSession session = request.getSession();
            String username = session.getAttribute("username") instanceof String
                    ? (String) session.getAttribute("username")
                    : "unknown";
            String getaspsrlid = requiredParameter(
                    request, "ggetaspsrlid", "Refresh and try again.");
            String fromRoomId = requiredParameter(
                    request, "ggromid", "Refresh and try again.");
            String shiftCount = requiredParameter(
                    request, "ggshftcount", "Enter the quantity to shift.");
            String dateValue = requiredParameter(
                    request, "ggdatevalue", "Select a date.");
            String toRoomId = requiredParameter(
                    request, "ggnewromid", "Select the destination room.");

            RoomShiftingBean bean = new RoomShiftingBean();
            bean.setAspsrlid(getaspsrlid);
            bean.setDatevalue(dateValue);
            bean.setFromromid(fromRoomId);
            bean.setToromid(toRoomId);
            bean.setStatus("current");
            bean.setDescription("Description value");
            bean.setUsername(username);
            List<RoomShiftingBean> allocationDetails =
                service.getAspsrlidBasedDetails(bean);
            if (allocationDetails == null || allocationDetails.isEmpty()) {
                throw new IllegalArgumentException("The allocation details was not found. Refresh and try again.");
            }
            RoomShiftingBean allocation = allocationDetails.get(0);
            bean.setAcadid(allocation.getAcadid());
            bean.setDepid(allocation.getDepid());
            bean.setQureid(allocation.getQureid());
            bean.setGenitem(allocation.getGenitem());
            bean.setInvid(allocation.getInvid());
            bean.setShiftcount(shiftCount);
            bean.setAllotedqty(allocation.getAllotedqty());
            bean.setInvfaid(allocation.getInvfaid());
            bean.setItspecinvid(allocation.getItspecinvid());
            service.addRoomSpecShiftingDetails(bean);
            response.getWriter().write("SUCCESS");
        } catch (java.sql.SQLException e) {
            log.warn("Room shifting could not be completed: {}", e.getMessage());

            if (e.getMessage() != null &&
                    e.getMessage().startsWith("Allocation not found, already fully shifted")) {
                response.setStatus(HttpServletResponse.SC_CONFLICT);
                response.getWriter().write(
                    "The quantity to shift exceeds the remaining allocation, " +
                    "or this allocation has already been fully shifted."
                );
            } else {
                log.error("Database error while adding Room Shifting", e);
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().write(
                    "A database error occurred while saving the room shift."
                );
            }
        } catch (Exception e) {
            log.error("Error while adding Room Shifting", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(
                "Could not save the room shift. Please try again."
            );
        }
    }
    private String requiredParameter(
            HttpServletRequest request, String name, String message) {
        String value = request.getParameter(name);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(message);
        }
        return value;
    }
}