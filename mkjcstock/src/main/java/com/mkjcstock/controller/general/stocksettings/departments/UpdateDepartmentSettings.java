package com.mkjcstock.controller.general.stocksettings.departments;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.stocksettings.departments.DepartmentSettingsBean;
import com.mkjcstock.service.general.stocksettings.departments.DepartmentSettingsService;

@WebServlet("/UpdateDepartmentSettings")
public class UpdateDepartmentSettings extends HttpServlet {
    private static final long serialVersionUID = 1L;

    final static Logger log = LogManager.getLogger(UpdateDepartmentSettings.class);

    public UpdateDepartmentSettings() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) {

    	DepartmentSettingsService bs = new DepartmentSettingsService();
    	DepartmentSettingsBean bb = new DepartmentSettingsBean();
    	String jspPath = "/WEB-INF/portal/departmentsettings.jsp";
    	RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
    	
    	try{
    		
        String a = request.getParameter("gdepid");
        //String f = request.getParameter("depcode");
        String b = request.getParameter("departmentname");
        String d = request.getParameter("description");
        String e = request.getParameter("sta1");

        bb.setDepid(a);
        bb.setDepartmentname(b);
        //bb.setDepcode(f);
        bb.setDescription(d);
        bb.setStatus(e);

        boolean updateSuccess= bs.updateDepartmentName(bb);

        if (updateSuccess) {
            log.info("Controller: Department Name details for '" + bb.getDepid() + "' updated successfully.");
            request.getSession().setAttribute("successMessage", "Department Name details "
            		+ "for " + bb.getDepartmentname() + " (ID: " + bb.getDepid() + ") updated successfully!");
        } else {
            
            log.warn("Controller: Department Name details for depid '" + bb.getDepid() + "' could not be "
            		+ "updated due to an unknown reason (service returned false).");
            request.getSession().setAttribute("errorMessage", "Failed to update Department Name details "
            		+ "for " + bb.getDepartmentname() + ". Please try again.");
        }
            dispatcher.forward(request, response);
                               
            } catch (Exception e) {
               
                log.error("Controller: An unexpected error occurred while processing class name update: " + bb.getDepid(), e);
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