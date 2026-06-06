package com.mkjcstock.controller.general.sitesettings.room;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.sitesettings.room.RoomSettingsBean;
import com.mkjcstock.service.general.sitesettings.room.RoomSettingsService;

@WebServlet("/UpdateRoomSettings")
public class UpdateRoomSettings extends HttpServlet {
    private static final long serialVersionUID = 1L;

    final static Logger log = LogManager.getLogger(UpdateRoomSettings.class);

    RoomSettingsBean bb=new RoomSettingsBean();
    RoomSettingsService service=new RoomSettingsService();
    public UpdateRoomSettings() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) {
    	
    	String jspPath = "/WEB-INF/portal/roomsettings.jsp";
    	RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
    	 	try{
    	 		
    	        String description = request.getParameter("description1");
    	        String status = request.getParameter("sta1");
    	 		String romid=request.getParameter("groomid");
    	        System.out.println("romid: "+romid+" description: "+description+" status: "+status);    	       
    	        bb.setDescription(description);
    	        bb.setStatus(status);
    	        bb.setRomid(romid);
            
        boolean updateSuccess= service.updateRoomNumber(bb);

        if (updateSuccess) {
            log.info("Controller: Room Settings details for '" + bb.getRomid() + "' updated successfully.");
            request.getSession().setAttribute("successMessage", "Room Settings details for "
            		+ "(ID: " + bb.getRomid() + ") updated successfully!");
        } else {
            
            log.warn("Controller: Room number details for romid '" + bb.getRomid() + "' could not be updated due "
            		+ "to an unknown reason (service returned false).");
            request.getSession().setAttribute("errorMessage", "Failed to update Room number details. Please try again.");
        }
            dispatcher.forward(request, response);
                               
            } catch (Exception e) {
               
                log.error("Controller: An unexpected error occurred while processing class name update: " + bb.getRomid(), e);
                request.getSession().setAttribute("errorMessage", "An unexpected system error occurred. Please contact support.");
                try {
                	try {
						dispatcher.forward(request, response);
					} catch (ServletException e1) {
					log.error(e1.getMessage());
					}
    			} catch (IOException e1) {
    				
    				log.error(e1.getMessage());
    			}
            }
        }
    }