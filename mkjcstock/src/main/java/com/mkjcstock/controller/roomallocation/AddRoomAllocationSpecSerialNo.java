package com.mkjcstock.controller.roomallocation;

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
import com.mkjcstock.bean.qualtychck.QualityCheckingBean;
import com.mkjcstock.bean.roomallocation.RoomAllocationBean;
import com.mkjcstock.service.qualitychecking.QualityCheckService;
import com.mkjcstock.service.roomallocation.RoomAllocationService;

@WebServlet("/AddRoomAllocationSpecSerialNo")
@MultipartConfig
public class AddRoomAllocationSpecSerialNo extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(AddRoomAllocationSpecSerialNo.class);
	private static final String JSP_PATH = "/WEB-INF/portal/specallotitemtoroom.jsp";
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
		HttpSession session = request.getSession();
		String username = session.getAttribute("username") instanceof String ? (String) session.getAttribute("username") : "unknown";
		try {
			String acadid = requiredParameter(request, "gacadid", "Select proper academic year");
			String depid = requiredParameter(request, "gdepid", "Select proper Department");
			String qureid = requiredParameter(request, "gqureid", "Select proper quotation number");
			String genitemid = requiredParameter(request, "ggenitemid", "Select proper generic item");
			String qupreid = requiredParameter(request, "gqupreid", "Select the proper generic item");
			String invid=requiredParameter(request, "ginvoiceno", "Select the proper generic item");
			String invpropsnid=requiredParameter(request, "ginvpropsnid", "Refresh and try again");
			String romid=requiredParameter(request,"gromid","Refresh and try again");
			String itspecinvid=requiredParameter(request,"gitspecinvid","Refresh and try again");
			String utilisedcount="1";
			String description="Description";
			RoomAllocationBean bean = new RoomAllocationBean();
			RoomAllocationService raService=new RoomAllocationService();
				bean.setAcadid(acadid);
				bean.setDepid(depid);
				bean.setQureid(qureid);
				bean.setGenitemid(genitemid);
				bean.setQupreid(qupreid);
				bean.setInvpropsnid(invpropsnid);
				bean.setInvid(invid);
				bean.setRoomid(romid);
				bean.setUsername(username);
				bean.setStatus("active");
				bean.setUtilisedcount(utilisedcount);
				bean.setDescription(description);
				bean.setItspecinvid(itspecinvid);
			QualityCheckingBean qcBean=new QualityCheckingBean();
				qcBean.setAcadid(bean.getAcadid());
				qcBean.setDepid(bean.getDepid());
				qcBean.setQureid(bean.getQureid());
				qcBean.setGenitemid(bean.getGenitemid());
				qcBean.setInvid(bean.getInvid());
			QualityCheckService qcService = new QualityCheckService();
			List<QualityCheckingBean> invoiceDetails = qcService.getInvfaidDetails(qcBean);
			if (invoiceDetails == null || invoiceDetails.isEmpty()) {
				session.setAttribute("errorMessage", "Serial No details not found for this particular "
						+ "generic item or Refresh and try again.");
				dispatcher.forward(request, response);
				return;
				}
			bean.setInvfaid(invoiceDetails.get(0).getInvfaid());
			RoomAllocationBean result = raService.allotSpecSerialnoDtltoRoom(bean);
			if (result == null){
				session.setAttribute("errorMessage", "Particular serial number's item not been allotted on concern room.");
			} else {
				session.setAttribute("successMessage", "Particular serial number's item has been allotted on concern room.");
			}
		} catch (IllegalArgumentException e) {
			log.warn("Invalid item serial number details: {}", e.getMessage());
			session.setAttribute("errorMessage", e.getMessage());
		} catch (Exception e) {
			log.error("Unexpected error while adding quality check", e);
			session.setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
		}
		dispatcher.forward(request, response);
	}
	private String requiredParameter(HttpServletRequest request, String name, String message) {
		String value = request.getParameter(name);
		if (value == null || value.trim().isEmpty()) {
			throw new IllegalArgumentException(message);
		}
		return value.trim();
	}
}