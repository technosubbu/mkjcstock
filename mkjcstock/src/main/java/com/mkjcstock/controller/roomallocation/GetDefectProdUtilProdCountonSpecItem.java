package com.mkjcstock.controller.roomallocation;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.google.gson.Gson;
import com.mkjcstock.bean.roomallocation.RoomAllocationBean;
import com.mkjcstock.service.roomallocation.RoomAllocationService;

@WebServlet("/GetDefectProdUtilProdCountonSpecItem")
public class GetDefectProdUtilProdCountonSpecItem extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(GetDefectProdUtilProdCountonSpecItem.class); 
	public GetDefectProdUtilProdCountonSpecItem() {
        super();
          }
    @Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
	{
    	response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        RoomAllocationService service=new RoomAllocationService();
        Gson gson = new Gson();
        try {
        String acadid=request.getParameter("getacadid");
		String depid=request.getParameter("getdepid");
		String qureid=request.getParameter("getqureid");
		String genitemid=request.getParameter("getgenitemid");
		String getinvitpropid=request.getParameter("getinvitpropid");
		String getinvid=request.getParameter("getinvidvalue");
		
		System.out.println("acadid: " + acadid);
		System.out.println("depid: " + depid);
		System.out.println("qureid: " + qureid);
		System.out.println("genitemid: " + genitemid);
		System.out.println("getinvitpropid: " + getinvitpropid);
		System.out.println("getinvid: " + getinvid);
		
		RoomAllocationBean bbean=new RoomAllocationBean();
		bbean.setAcadid(acadid);
		bbean.setDepid(depid);
		bbean.setQureid(qureid);
		bbean.setGenitemid(genitemid);
		bbean.setInvitpropid(getinvitpropid);
		bbean.setInvid(getinvid);
		List<RoomAllocationBean> listvalue = service.getInvcGenItmSpecCountDtls(bbean);
        String jsonOutput = gson.toJson(listvalue); 
        response.getWriter().write(jsonOutput);
        log.info("Successfully returned " + listvalue.size() + " stock user as JSON"); 
        }
        catch (Exception e) {
        log.error("Unexpected error fetching stock user for AJAX: " + e.getMessage(), e); 
        System.err.println("Unexpected error fetching stock user for AJAX: " + e.getMessage());
        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); 
        try {
			response.getWriter().write(gson.toJson("An unexpected error occurred: " + e.getMessage()));
			} catch (IOException e1) {
				log.error(e1.getMessage());
			}
        }
	}
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doHead(request, response);
	}
}