package com.mkjcstock.controller.general.stocksettings.genitem;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.stocksettings.genericitem.GenericItemSettingsBean;
import com.mkjcstock.service.general.stocksettings.genitem.GenItemSettingsService;

@WebServlet("/UpdateGenItemSettings")
public class UpdateGenItemSettings extends HttpServlet {
    private static final long serialVersionUID = 1L;

    final static Logger log = LogManager.getLogger(UpdateGenItemSettings.class);

    public UpdateGenItemSettings() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) {

    	GenItemSettingsService bs = new GenItemSettingsService();
    	GenericItemSettingsBean bb = new GenericItemSettingsBean();
    	String jspPath = "/WEB-INF/portal/genericitem.jsp";
    	RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
    	
    	try{
    		
        String a = request.getParameter("ggenitemid");
        String b = request.getParameter("geneitemname");
        String d = request.getParameter("udescription");
        String e = request.getParameter("usta1");

        bb.setGenitemid(a);
        bb.setGenitemname(b);
        bb.setDescription(d);
        bb.setStatus(e);

        boolean updateSuccess= bs.updateGenericItem(bb);

        if (updateSuccess) {
            log.info("Controller: Generic Item Name details for '" + bb.getGenitemid() + "' updated successfully.");
            request.getSession().setAttribute("successMessage", "Generic Item Name details "
            		+ "for " + bb.getGenitemname() + " (ID: " + bb.getGenitemid() + ") updated successfully!");
        } else {
            
            log.warn("Controller: Generic Item Name details for Gen. Item id '" + bb.getGenitemid() + "' could not be "
            		+ "updated due to an unknown reason (service returned false).");
            request.getSession().setAttribute("errorMessage", "Failed to update Generic Item Name details "
            		+ "for " + bb.getGenitemname() + ". Please try again.");
        }
            dispatcher.forward(request, response);
                               
            } catch (Exception e) {
               
                log.error("Controller: An unexpected error occurred while processing class name update: " + bb.getGenitemid(), e);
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