package com.mkjcstock.controller.general.sitesettings.cabin;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.sitesettings.cabin.CabinSettingsBean;
import com.mkjcstock.service.general.sitesettings.cabin.CabinSettingsService;

@WebServlet("/UpdateCabinSettings")
public class UpdateCabinSettings extends HttpServlet {
    private static final long serialVersionUID = 1L;

    final static Logger log = LogManager.getLogger(UpdateCabinSettings.class);

    CabinSettingsBean bb=new CabinSettingsBean();
    CabinSettingsService service=new CabinSettingsService();
    public UpdateCabinSettings() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) {
    	
    	String jspPath = "/WEB-INF/portal/cabinsettings.jsp";
    	RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
    	 	try{
    	 		
    	        String description = request.getParameter("description1");
    	        String status = request.getParameter("sta1");
    	 		String cabid=request.getParameter("gcabid");
    	        String cabinnumber=request.getParameter("cabinnumber");
    	 		
    	        bb.setDescription(description);
    	        bb.setStatus(status);
    	        bb.setCabid(cabid);
    	        bb.setCabinname(cabinnumber);
            
        boolean updateSuccess= service.updateCabinName(bb);

        if (updateSuccess) {
            log.info("Controller: Cabin Settings details for '" + bb.getCabid() + "' updated successfully.");
            request.getSession().setAttribute("successMessage", "Cabin Settings details for "
            		+ "(ID: " + bb.getCabid() + ") updated successfully!");
        } else {
            
            log.warn("Controller: Cabin name details for cabid '" + bb.getCabid() + "' could not be updated due "
            		+ "to an unknown reason (service returned false).");
            request.getSession().setAttribute("errorMessage", "Failed to update Cabin name details. Please try again.");
        }
            dispatcher.forward(request, response);
                               
            } catch (Exception e) {
               
                log.error("Controller: An unexpected error occurred while processing class name update: " + bb.getCabid(), e);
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