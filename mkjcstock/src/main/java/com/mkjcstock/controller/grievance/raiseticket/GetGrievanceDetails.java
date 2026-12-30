package com.mkjcstock.controller.grievance.raiseticket;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.bean.grievance.GrievanceBean;
import com.mkjcstock.service.grievance.GrievanceService;

@WebServlet("/GetGrievanceDetails")
public class GetGrievanceDetails extends HttpServlet {
	private static final long serialVersionUID = 1L;
	final static Logger log = LogManager.getLogger(GetGrievanceDetails.class);
	private GrievanceService service = new GrievanceService();
	public GetGrievanceDetails() {
		super();
	}
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
		String datevalue = request.getParameter("getdatedetails");
		GrievanceBean bean = new GrievanceBean();
		bean.setDatevalue(datevalue);
		List<GrievanceBean> list = service.getRaisedTicketDetails(bean);
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		if (list == null || list.isEmpty()) {
			out.println("<tr><td colspan='5' class='text-center text-danger'>No Records Found</td></tr>");
			return;
		}
		int i = 1;
		for (GrievanceBean sb : list) {
			out.println("<tr>");
			out.println("<td>" + (i++) + "</td>");
			
			out.println("<td title="+sb.getBlockname()+" and floorname is"+sb.getFloorname()+">" + sb.getRoomno() +"("+sb.getRoompurpose()+")"+ "</td>");
			out.println("<td>" + sb.getItemname() + "</td>");
			out.println("<td><a href='javascript:void(0)' class='view-pdf-btn'"
					+ "style='text-decoration:underline; color:#0d6efd;cursor:pointer;' data-depcode="+sb.getDepcode() 
					+" "+"data-file="+ sb.getFilename()+">"
					+ sb.getQuotationno()+"</a></td>");
			out.println("<td>" + sb.getTotalamount() + "</td>");
			out.println("<td><button class='btn btn-info' id="+ sb.getQureid()+
					 "data-toggle='modal' data-target='#updateacademicyear-modal'"+
					"onclick='updatequotano(this.id)'>"+
					"<i class='fas fa-edit'></i> update</button>"+
				
				"<button class='btn btn-warning' id="+sb.getQureid()+
					"onclick='delquoregstr(this.id)'>"+
					"<i class='fas fa-times'></i> delete"+
				"</button> <button class='btn btn-info' id="+sb.getQureid()+
					"data-toggle='modal' data-target='#updatestaffphoto-modal'"+
					"onclick='updatquoteattach(this.id)'>"+
					"<i class='fas fa-edit'></i> update attachment"+
				"</button></td>");

			out.println("</tr>");
		}
	}
}