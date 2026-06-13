package com.mkjcstock.controller.general.stocksettings.userprofiles; // Adjust package as needed

import java.io.IOException;
import java.util.List;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.google.gson.Gson; 
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.userprofilesettings.StockUserProfileBean;
import com.mkjcstock.service.general.stocksettings.userprofiles.StockUserProfilesService;

@WebServlet("/GetStockUsersList")
public class GetStockUsersList extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(GetStockUsersList.class); 

    public GetStockUsersList() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response){
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        StockUserProfilesService stoUsrService = new StockUserProfilesService();
        Gson gson = new Gson(); 

        try {
        	String status="active";
        	
        	StockUserProfileBean bean=new StockUserProfileBean();
        	bean.setStatus(status);
            List<StockUserProfileBean> listvalue = stoUsrService.getFilterBasedStockUserNameList(bean);
            String jsonOutput = gson.toJson(listvalue); // Convert list to JSON
            response.getWriter().write(jsonOutput);
             log.info("Successfully returned " + listvalue.size() + " blocks as JSON."); // Uncomment if using Log4j

        }  catch (Exception e) {
             log.error("Unexpected error fetching blocks for AJAX: " + e.getMessage(), e); // Uncomment if using Log4j
            System.err.println("Unexpected error fetching blocks for AJAX: " + e.getMessage());
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); // Set 500 status
            try {
				response.getWriter().write(gson.toJson(new ErrorResponse("An unexpected error "
						+ "occurred: " + e.getMessage())));
			} catch (IOException e1) {
				log.error(e1.getMessage());
			}
        }
    }

    // Simple helper class for error responses
    private static class ErrorResponse {
        String message;
        public ErrorResponse(String message) {
            this.message = message;
        }
    }
}