package com.mkjcstock.controller.general.invoice.getinvoicedetails;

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

import com.mkjcstock.bean.invoice.InvoiceSerialNoBean;
import com.mkjcstock.service.invvdritemspeci.InvVdrItemSpeciService;

@WebServlet("/VdrInvcItemSpecAmountDetails")
public class VdrInvcItemSpecAmountDetails extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(VdrInvcItemSpecAmountDetails.class); 
	public VdrInvcItemSpecAmountDetails() {
        super();
          }
    @Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
	{
    	response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        InvVdrItemSpeciService service=new InvVdrItemSpeciService();
        Gson gson = new Gson();
        
        try {
        
		String acadid=request.getParameter("getacadid");
		String depid=request.getParameter("getdepid");
		String qureid=request.getParameter("getqureid");
		String genitemid=request.getParameter("getgenitemid");
		String gitpid=request.getParameter("getgitpid");
		String qupripid=request.getParameter("getqupripid");
		String getinvitpropid=request.getParameter("getinvitpropid");
		
		System.out.println("acadid=" + acadid
			    + ", depid=" + depid
			    + ", qureid=" + qureid
			    + ", genitemid=" + genitemid
			    + ", gitpid=" + gitpid
			    + ", qupripid=" + qupripid
			    + ", getinvitpropid=" + getinvitpropid);

				
		InvoiceSerialNoBean bbean=new InvoiceSerialNoBean();
		
		bbean.setAcadid(acadid);
		bbean.setDepid(depid);
		bbean.setQureid(qureid);
		bbean.setGenitemid(genitemid);
		bbean.setGitpid(gitpid);
		bbean.setQupripid(qupripid);
		bbean.setInvitpropid(getinvitpropid);
		
		List<InvoiceSerialNoBean> listvalue = service.getInvoiceItemSpecPriceDetails(bbean);
        String jsonOutput = gson.toJson(listvalue); 
        response.getWriter().write(jsonOutput);
        log.info("Successfully returned " + listvalue.size() + "stock user as JSON"); 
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