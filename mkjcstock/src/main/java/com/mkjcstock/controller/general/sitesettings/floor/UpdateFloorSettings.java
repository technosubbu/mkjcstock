package com.mkjcstock.controller.general.sitesettings.floor;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.sitesettings.floor.FloorSettingsBean;
import com.mkjcstock.service.general.sitesettings.floor.FloorSettingsService;



@WebServlet("/UpdateFloorSettings")
public class UpdateFloorSettings extends HttpServlet {
    private static final long serialVersionUID = 1L;

    final static Logger log = LogManager.getLogger(UpdateFloorSettings.class);

    public UpdateFloorSettings() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) {

    	FloorSettingsService bs = new FloorSettingsService();
    	FloorSettingsBean bb = new FloorSettingsBean();
    	String jspPath = "/WEB-INF/portal/floorsettings.jsp";
    	RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
    	
    	try{
        String a = request.getParameter("gbloid");
        String b = request.getParameter("floorname");
        String c = request.getParameter("description");
        String d = request.getParameter("depstatus");
        String e = request.getParameter("floid");
        
        bb.setBloid(a);
        bb.setFloorname(b);
        bb.setDescription(c);
        bb.setStatus(d);
        bb.setFloid(e);

        boolean updateSuccess= bs.updateFloorName(bb);

        if (updateSuccess) {
            log.info("Controller: Floor Name details for '" + bb.getFloid() + "' updated successfully.");
            request.getSession().setAttribute("successMessage", "Floor Name details for " + bb.getFloorname() + " (ID: " + bb.getFloid() + ") updated successfully!");
        } else {
            
            log.warn("Controller: Floor Name details for bloid '" + bb.getFloid() + "' could not be updated due to an unknown reason (service returned false).");
            request.getSession().setAttribute("errorMessage", "Failed to update Floor Name details for " + bb.getFloorname() + ". Please try again.");
        }
            dispatcher.forward(request, response);
                               
            } catch (Exception e) {
               
                log.error("Controller: An unexpected error occurred while processing class name update: " + bb.getFloid(), e);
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