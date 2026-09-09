package com.mkjcstock.controller.general.stocksettings.genitem;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.stocksettings.genericitem.GenericItemSettingsBean;
import com.mkjcstock.service.general.stocksettings.genitem.GenItemSettingsService;

import com.google.gson.Gson;

@WebServlet("/GetGenItemDetailsItmId")
public class GetGenItemDetailsItmId extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
    private static final Logger log = LogManager.getLogger(GetGenItemDetailsItmId.class); 

    public GetGenItemDetailsItmId() {
        super();
          }
    @Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
	{
    	response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        GenItemSettingsService service=new GenItemSettingsService();
        Gson gson = new Gson(); 
        try {
		String genitemid=request.getParameter("getgenitemid");
		GenericItemSettingsBean bbean=new GenericItemSettingsBean();
		bbean.setGenitemid(genitemid);
		 List<GenericItemSettingsBean> listvalue = service.getAllGenericNamelist(bbean);
         String jsonOutput = gson.toJson(listvalue); // Convert list to JSON
         response.getWriter().write(jsonOutput);
          log.info("Successfully returned " + listvalue.size() + " stock user as JSON."); // Uncomment if using Log4j

     }  catch (Exception e) {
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
