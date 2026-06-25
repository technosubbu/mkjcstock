package com.mkjcstock.controller.general.accounts.quotationregister;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.google.gson.Gson;
import com.mkjcstock.bean.general.sitesettings.room.RoomSettingsBean;
import com.mkjcstock.bean.quotation.register.QuotationRegisterBean;

import com.mkjcstock.service.general.sitesettings.room.RoomSettingsService;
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
		doPost(request, response);
    }
		
    protected void doPost(HttpServletRequest request, HttpServletResponse response) {
    	
    	String bloid=request.getParameter("blockid");
    	String floorid=request.getParameter("floid");
	
    response.setContentType("application/json");
    response.setCharacterEncoding("UTF-8");
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);
    
    RoomSettingsBean bean=new RoomSettingsBean();
    bean.setBloid(bloid);
    bean.setFloid(floorid);
    
    RoomSettingsService roomService =
            new RoomSettingsService();
    Gson gson = new Gson();

    try {
        List<RoomSettingsBean> list =
        		roomService.getRoomNumberList(bean);

        response.getWriter().write(gson.toJson(list));
        log.info("Returned " + list.size() + " Rooms list ");

    } catch (Exception e) {
        log.error("Error fetching Floor List", e);

        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        response.getWriter().write(
                gson.toJson(new ErrorResponse(
                        "Failed to load Rooms List"))
        );
    }}
}