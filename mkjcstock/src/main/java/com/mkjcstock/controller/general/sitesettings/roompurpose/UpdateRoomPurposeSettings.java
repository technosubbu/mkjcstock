package com.mkjcstock.controller.general.sitesettings.roompurpose;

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
import com.mkjcstock.service.general.sitesettings.roompurpose.RoomPurposeSettingsService;

@WebServlet("/UpdateRoomPurposeSettings")
public class UpdateRoomPurposeSettings extends HttpServlet {
    private static final long serialVersionUID = 1L;

    final static Logger log = LogManager.getLogger(UpdateRoomPurposeSettings.class);

    RoomSettingsBean bb=new RoomSettingsBean();
    RoomPurposeSettingsService service=new RoomPurposeSettingsService();
    public UpdateRoomPurposeSettings() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) {
    	
    	String jspPath = "/WEB-INF/portal/roompurposesettings.jsp";
    	RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
    	 	try{
        String a = request.getParameter("grpid");
        String b = request.getParameter("roompurose");
        String c = request.getParameter("description");
        String d = request.getParameter("sta1");
                
        bb.setRpid(a);
        bb.setRoompurpose(b);
        bb.setDescription(c);
        bb.setStatus(d);
        
        boolean updateSuccess= service.updateRoomPurpose(bb);

        if (updateSuccess) {
            log.info("Controller: Room Purpose details for '" + bb.getRpid() + "' updated successfully.");
            request.getSession().setAttribute("successMessage", "Room Purpose details for " + bb.getRoompurpose() + " (ID: " + bb.getRpid() + ") updated successfully!");
        } else {
            
            log.warn("Controller: Room purpose details for bloid '" + bb.getRpid() + "' could not be updated due to an unknown reason (service returned false).");
            request.getSession().setAttribute("errorMessage", "Failed to update Room purpose details for " + bb.getRoompurpose() + ". Please try again.");
        }
            dispatcher.forward(request, response);
                               
            } catch (Exception e) {
               
                log.error("Controller: An unexpected error occurred while processing class name update: " + bb.getRpid(), e);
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