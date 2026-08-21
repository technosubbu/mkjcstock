package com.mkjcstock.controller.general.stocksettings.genitemproperty;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.stocksettings.genericitemproperties.GenericItemPropertiesSettingsBean;
import com.mkjcstock.service.general.stocksettings.genitemproperty.GenItemPropertySettingsService;

@WebServlet("/UpdateGenItemPropertySettings")
public class UpdateGenItemPropertySettings extends HttpServlet {
    private static final long serialVersionUID = 1L;

    final static Logger log = LogManager.getLogger(UpdateGenItemPropertySettings.class);

    public UpdateGenItemPropertySettings() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) {
    	GenItemPropertySettingsService propertyService=new GenItemPropertySettingsService();
    	GenericItemPropertiesSettingsBean bean=new GenericItemPropertiesSettingsBean();
    	
    	String jspPath = "/WEB-INF/portal/genericitemproperties.jsp";
    	RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
    	
    	try{
    		
        String a = request.getParameter("gitpid");
        String b = request.getParameter("appropriatetyname");
        String d = request.getParameter("udescription");
        String e = request.getParameter("usta1");

        bean.setGitpid(a);
        bean.setPropertyname(b);
        bean.setDescription(d);
        bean.setStatus(e);
        
        boolean updateSuccess= propertyService.updateGenericItemProperty(bean);

        if (updateSuccess) {
            log.info("Controller: Generic Item property details for '" + bean.getGitpid() + "' updated successfully.");
            request.getSession().setAttribute("successMessage", "Generic Item property details "
            		+ "for " + bean.getPropertyname() + " (ID: " + bean.getGitpid() + ") updated successfully!");
        } else {
            
            log.warn("Controller: Generic Item property details for id '" + bean.getGitpid() + "' could not be "
            		+ "updated due to an unknown reason (service returned false).");
            request.getSession().setAttribute("errorMessage", "Failed to update Generic Item Property details "
            		+ "for " + bean.getPropertyname() + ". Please try again.");
        }
            dispatcher.forward(request, response);
                               
            } catch (Exception e) {
               
                log.error("Controller: An unexpected error occurred "
                		+ "while processing class name update: " + bean.getGitpid(), e);
                request.getSession().setAttribute("errorMessage", "An "
                		+ "unexpected system error occurred. Please contact support.");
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