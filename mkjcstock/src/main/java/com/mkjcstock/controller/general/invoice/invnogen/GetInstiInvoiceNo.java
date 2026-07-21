package com.mkjcstock.controller.general.invoice.invnogen;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.google.gson.Gson;
import com.mkjcstock.bean.invoice.InvoiceBean;
import com.mkjcstock.service.invoice.InvoiceService;

@WebServlet("/GetInstiInvoiceNo")
public class GetInstiInvoiceNo extends HttpServlet {
	private static final long serialVersionUID = 1L;
	final static Logger log = LogManager.getLogger(GetInstiInvoiceNo.class);
    
    public GetInstiInvoiceNo() {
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
    
    InvoiceBean bean=new InvoiceBean();
    bean.setDepid(deptid);
     
    InvoiceService roomService =
            new InvoiceService();
    Gson gson = new Gson();

    try {
        InvoiceBean value=
        		roomService.getInvoiceIncreNo(bean);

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