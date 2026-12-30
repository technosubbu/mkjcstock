package com.mkjcstock.controller.grievance.raiseticket;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.grievance.GrievanceBean;
import com.mkjcstock.service.grievance.GrievanceService;

@WebServlet("/AddGrievanceDetails")
@MultipartConfig
public class AddGrievanceDetails extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log =
            LogManager.getLogger(AddGrievanceDetails.class);
    @Override
    protected void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException {
        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");
        try {
        	GrievanceService service = new GrievanceService();
            HttpSession session = request.getSession();
            String username = session.getAttribute("username") instanceof String
                    ? (String) session.getAttribute("username")
                    : "unknown";
            String ugrialid = requiredParameter(request, "ugrialid", "Refresh and try again. ");
            String repaireditemcount=requiredParameter(request,"gdefitem","Repaired Item Count. ");
            String description = requiredParameter(request, "gdescription", "Refresh and try again. ");
            GrievanceBean bean = new GrievanceBean();
            bean.setGrialid(ugrialid);
            bean.setRepritmcnt(repaireditemcount);
            bean.setStatus("logged");
            bean.setDescription(description);
            bean.setUsername(username);
            List<GrievanceBean> getdetails = service.getGrialidDetails(bean);
         // No previous grievance: allow first ticket.
         if (getdetails == null || getdetails.isEmpty()) {
             service.raiseNewTicket(bean);
             response.getWriter().write("SUCCESS");
             return;
         }
         // Previous grievance exists: check latest status.
         String lastStatus = getdetails.get(0).getStatus();
         if (lastStatus == null ||
                 !lastStatus.equalsIgnoreCase("resolved")) {
             response.getWriter().write("Already ticket raised.");
             return;
         }
         // Previous grievance resolved: allow new ticket.
         service.raiseNewTicket(bean);
         response.getWriter().write("SUCCESS");
        } catch (SQLException e) {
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
            response.getWriter().write("Could not save the room shift. Please try again.");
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