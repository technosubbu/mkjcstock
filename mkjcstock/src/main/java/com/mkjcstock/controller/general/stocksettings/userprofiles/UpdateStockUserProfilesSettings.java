package com.mkjcstock.controller.general.stocksettings.userprofiles;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.userprofilesettings.StockUserProfileBean;
import com.mkjcstock.service.general.stocksettings.userprofiles.StockUserProfilesService;

@WebServlet("/UpdateStockUserProfilesSettings")
public class UpdateStockUserProfilesSettings extends HttpServlet {
    private static final long serialVersionUID = 1L;

    final static Logger log = LogManager.getLogger(UpdateStockUserProfilesSettings.class);

    public UpdateStockUserProfilesSettings() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) {

    	StockUserProfilesService bs = new StockUserProfilesService();
    	StockUserProfileBean bb = new StockUserProfileBean();
    	String jspPath = "/WEB-INF/portal/stockusersettings.jsp";
    	RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
    	
    	try{
    		
        String a = request.getParameter("guserid");
        String b = request.getParameter("ustaffname");
        String c = request.getParameter("uemailid");
        String d = request.getParameter("udescription");
        String e = request.getParameter("usta1");

        bb.setUserid(a);
        bb.setStaffname(b);
        bb.setEmailid(c);;
        bb.setDescription(d);
        bb.setStatus(e);

        boolean updateSuccess= bs.updateStockUsername(bb);

        if (updateSuccess) {
            log.info("Controller: Stock User Name details for '" + bb.getUserid() + "' updated successfully.");
            request.getSession().setAttribute("successMessage", "Stock User Name details "
            		+ "for " + bb.getStaffname() + " (ID: " + bb.getUserid() + ") updated successfully!");
        } else {
            
            log.warn("Controller: Stock User Name details for userid '" + bb.getUserid() + "' could not be "
            		+ "updated due to an unknown reason (service returned false).");
            request.getSession().setAttribute("errorMessage", "Failed to update Stock User Name details "
            		+ "for " + bb.getStaffname() + ". Please try again.");
        }
            dispatcher.forward(request, response);
                               
            } catch (Exception e) {
               
                log.error("Controller: An unexpected error occurred while processing class "
                		+ "name update: " + bb.getUserid(), e);
                request.getSession().setAttribute("errorMessage", "An unexpected system error "
                		+ "occurred. Please contact support.");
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