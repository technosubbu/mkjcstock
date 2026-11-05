package com.mkjcstock.controller.roomshifting;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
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

@WebServlet("/AddRoomShifting")
@MultipartConfig
public class AddRoomShifting extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(AddRoomShifting.class);
	private static final String JSP_PATH = "/WEB-INF/portal/roomshifting.jsp";
	String acadid;
	String invid;
	String depid;
	String qureid;
	String genitemid;
	String alotedqty;
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    RoomShiftingService service = new RoomShiftingService();
	    HttpSession session = request.getSession();

	    String username = session.getAttribute("username") instanceof String
	            ? (String) session.getAttribute("username")
	            : "unknown";

	    try {
	        String grialid = requiredParameter(
	                request, "ggetgrialid", "Refresh and try again.");
	        String fromRoomId = requiredParameter(
	                request, "ggromid", "Refresh and try again.");
	        String shiftCount = requiredParameter(
	                request, "ggshftcount", "Enter the quantity to shift.");
	        String dateValue = requiredParameter(
	                request, "ggdatevalue", "Select a date.");
	        String toRoomId = requiredParameter(
	                request, "ggnewromid", "Select the destination room.");

	        RoomShiftingBean bean = new RoomShiftingBean();
	        bean.setGrialid(grialid);
	        bean.setShiftcount(shiftCount);
	        bean.setDatevalue(dateValue);
	        bean.setFromromid(fromRoomId);
	        bean.setToromid(toRoomId);
	        bean.setStatus("current");
	        bean.setDescription("Description value");
	        bean.setUsername(username);

	        List<RoomShiftingBean> allocationDetails =
	                service.getGrialidBasedDetails(bean);

	        if (allocationDetails == null || allocationDetails.isEmpty()) {
	            throw new IllegalArgumentException(
	                    "The allocation was not found. Refresh and try again.");
	        }

	        RoomShiftingBean allocation = allocationDetails.get(0);
	        bean.setAcadid(allocation.getAcadid());
	        bean.setDepid(allocation.getDepid());
	        bean.setQureid(allocation.getQureid());
	        bean.setGenitemid(allocation.getGenitem());
	        bean.setInvid(allocation.getInvid());
	        bean.setAllotedqty(allocation.getAllotedqty());

	        service.addRoomShiftingDetails(bean);

	        request.setAttribute(
	                "successMessage", "Room shifting submitted successfully.");

	    } catch (IllegalArgumentException | IllegalStateException e) {
	        log.warn("Room shifting rejected: {}", e.getMessage());
	        request.setAttribute("errorMessage", e.getMessage());

	    } catch (Exception e) {
	        log.error("Error while adding Room Shifting", e);
	        request.setAttribute(
	                "errorMessage", "Could not save the room shift. Please try again.");
	    }

	    request.getRequestDispatcher(JSP_PATH).forward(request, response);
	}
			
		private String requiredParameter(HttpServletRequest request, String name, String message) {
					String value = request.getParameter(name);
					if (value == null || value.trim().isEmpty()) {
						throw new IllegalArgumentException(message);
						}
					return value.trim();
				}
			}