package com.mkjcstock.controller.general.accounts.quotationregister;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.google.gson.Gson;
import com.mkjcstock.bean.quotation.register.QuotationRegisterBean;
import com.mkjcstock.service.quotation.quotationregister.QuotationRegisterService;


@WebServlet("/GetQuoteNo")
public class GetQuoteNo extends HttpServlet {
	private static final long serialVersionUID = 1L;
	final static Logger log = LogManager.getLogger(GetQuoteNo.class);
    
    public GetQuoteNo() {
        super();
          }
    
    @Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
	{
		try {
			doPost(request, response);
		} catch (IOException e) {
			log.error(e);
		}
    }
		
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
    	
    	String deptid=request.getParameter("deptid");
    		
    	response.setContentType("application/json");
    	response.setCharacterEncoding("UTF-8");
    	response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    	response.setHeader("Pragma", "no-cache");
    	response.setDateHeader("Expires", 0);
    
    QuotationRegisterBean bean=new QuotationRegisterBean();
    bean.setDepid(deptid);
     
    QuotationRegisterService roomService =
            new QuotationRegisterService();
    Gson gson = new Gson();

    try {
        QuotationRegisterBean value=
        		roomService.getQuoteIncre(bean);

        response.getWriter().write(gson.toJson(value));
        log.info("Returned " + value.getDepid()+ " Quoate No size ");

    } catch (Exception e) {
        log.error("Error fetching Quoate No", e);

        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        response.getWriter().write(
                gson.toJson(new ErrorResponse(
                        "Failed to load Quotation No"))
        );
    }
    }
    private static class ErrorResponse {
        String message;
        ErrorResponse(String message) {
            this.message = message;
        }
    }
}