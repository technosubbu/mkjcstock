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
import com.mkjcstock.bean.roomallocation.RoomAllocationBean;
import com.mkjcstock.service.roomallocation.RoomAllocationService;

@WebServlet("/AddSpecGenItemRoomAllocation")
@MultipartConfig
public class AddSpecGenItemRoomAllocation extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(AddSpecGenItemRoomAllocation.class);
	private static final String JSP_PATH = "/WEB-INF/portal/specallotitemtoroom.jsp";
	String invfaid;
	String invid;
	String itspecinvid;
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		RoomAllocationBean bean = new RoomAllocationBean();
		RoomAllocationService service = new RoomAllocationService();
		RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
		HttpSession session = request.getSession();
		String username = session.getAttribute("username") instanceof String
				? (String) session.getAttribute("username") : "unknown";
		try {
			String acadid = requiredParameter(request, "gacadid", "Select proper academic year.");
			String depid = requiredParameter(request, "gdepid", "Select proper Department.");
			String qureid = requiredParameter(request, "gqureid", "Select proper quotation number.");
			String genitemid = requiredParameter(request, "ggenitemid", "Select proper generic item.");
			String roomid = requiredParameter(request, "groomid", "Select the proper generic item.");
			String alotqty = requiredParameter(request, "gallotedqty", "Select the proper invoice no.");
			String ginvcno=requiredParameter(request,"gmkjcinvoiceno","Select the mkjcinvoiceno");
			String datevalue=requiredParameter(request, "gdatevalue", "Select the proper invoice no.");
			String defectproduct=requiredParameter(request, "gdefectproduct", "Enter the defect product count");
			String description=requiredParameter(request, "gdescription", "Enter the description");
			String invidvalue=requiredParameter(request,"ginvidvalue","Refresh and try again");
			String invpropid=requiredParameter(request,"ginvitpropid","Refresh and try again");
			String qupripid=requiredParameter(request,"gqupripid","Refresh and try again");
			String ggitpid=requiredParameter(request,"ggitpid","Refresh and try again");
			String status="active";
			System.out.println("allotted quantity is "+alotqty);
			
			bean.setAcadid(acadid);
			bean.setDepid(depid);
			bean.setQureid(qureid);
			bean.setGenitemid(genitemid);
			bean.setRoomid(roomid);
			bean.setAllotedqty(alotqty);
			bean.setDatevalue(datevalue);
			bean.setDefectproduct(defectproduct);
			bean.setUsername(username);
			bean.setDescription(description);
			bean.setInvoiceno(ginvcno);
			bean.setInvid(invidvalue);
			bean.setInvpropid(invpropid);
			bean.setQupripid(qupripid);
			bean.setGitpid(ggitpid);
			bean.setStatus(status);
			List<RoomAllocationBean> invidBean=service.getInvidDetails(bean);
			for (RoomAllocationBean item : invidBean) {
			    invfaid=item.getInvfaid();
			    System.out.println("This is controller and the invfaid is "+invfaid);
			    //invid=item.getInvid(); 
			}
			//bean.setInvid(invid);
			bean.setInvfaid(invfaid);
			List<RoomAllocationBean> itmSpecInvidBean=service.getItemSpecInvoiceIdDetails(bean);
			for (RoomAllocationBean item2 : itmSpecInvidBean) {
				itspecinvid=item2.getItspecinvid();;
				System.out.println("This is controller and the itspecinvid is "+itspecinvid);
			}
			bean.setItspecinvid(itspecinvid);
			RoomAllocationBean result = service.addSpecificationRoomAllocationDetails(bean);
			if (result == null){
				session.setAttribute("errorMessage", "Room Allocation Generic Item Assembled System could not be saved.");
				} 
			else{
				session.setAttribute("successMessage", "Room Allocation Generic Item Assembled System submitted successfully.");
				}
			} catch (IllegalArgumentException e){
				log.warn("Invalid Room Allocation Generic Item Assembled System data: {}", e.getMessage());
				session.setAttribute("errorMessage", e.getMessage());
			} catch (Exception e) {
				log.error("Unexpected error while adding Room Allocation Generic Item Assembled System ", e);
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