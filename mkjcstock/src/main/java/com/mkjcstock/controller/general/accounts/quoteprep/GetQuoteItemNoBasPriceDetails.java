package com.mkjcstock.controller.general.accounts.quoteprep;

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

import com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean;
import com.mkjcstock.service.quotation.quoteprep.itemquotepreparation.QuotationPreparationService;

@WebServlet("/GetQuoteItemNoBasPriceDetails")
public class GetQuoteItemNoBasPriceDetails extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
    private static final Logger log = LogManager.getLogger(GetQuoteItemNoBasPriceDetails.class); 

    public GetQuoteItemNoBasPriceDetails() {
        super();
          }
    @Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
	{
    	response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        QuotationPreparationService service=new QuotationPreparationService();
        Gson gson = new Gson(); 
      
        try {
		
        	String qupreid = request.getParameter("getqupreid");
        	String qureid = request.getParameter("getqureid");
        	String acadid = request.getParameter("acadid");
        	String depid = request.getParameter("depid");
        	String vdrid = request.getParameter("vdrid");
		
		System.out.println("the qupreid is "+qupreid);
		QuotationPreparationBean bbean=new QuotationPreparationBean();
		
		bbean.setQupreid(qupreid);
		bbean.setQureid(qureid);
		bbean.setAcadid(acadid);
		bbean.setDepid(depid);
		bbean.setVdrid(vdrid);
		
		 List<QuotationPreparationBean> listvalue = service.getItemBasedQuotePrepPriceDetails(bbean);
         String jsonOutput = gson.toJson(listvalue); // Convert list to JSON
         response.getWriter().write(jsonOutput);
         log.info("Successfully returned " + listvalue.size() + " generic item details as JSON."); // Uncomment if using Log4j
        	}
        catch (Exception e) {
         log.error("Unexpected error fetching stock user for AJAX: " + e.getMessage(), e); // Uncomment if using Log4j
         System.err.println("Unexpected error fetching stock user for AJAX: " + e.getMessage());
         response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); // Set 500 status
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
