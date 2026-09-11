package com.mkjcstock.controller.general.invoice.genitemmodelimgupload;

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
import com.mkjcstock.bean.general.accounts.settings.IncomExpendSettingsBean;
import com.mkjcstock.service.general.accounts.settings.IncExpenSettngsService;

@WebServlet("/GetDiffItemPhotoDetails")
public class GetDiffItemPhotoDetails extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(GetDiffItemPhotoDetails.class); 
    public GetDiffItemPhotoDetails() {
        super();
          }
    @Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
	{
    	response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        IncExpenSettngsService service=new IncExpenSettngsService();
        Gson gson = new Gson(); 
        try {
        String ngenitemid=request.getParameter("ngenitemid");
		IncomExpendSettingsBean bbean=new IncomExpendSettingsBean();
		bbean.setGenitemid(ngenitemid);
		 List<IncomExpendSettingsBean> listvalue = service.getGenItemModelImagesList(bbean);
         String jsonOutput = gson.toJson(listvalue); 
         response.getWriter().write(jsonOutput);
         log.info("Successfully returned " + listvalue.size() + " stock user as JSON."); // Uncomment if using Log4j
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
