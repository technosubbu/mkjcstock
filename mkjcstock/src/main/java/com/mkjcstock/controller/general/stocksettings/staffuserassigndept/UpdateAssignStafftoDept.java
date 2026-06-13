package com.mkjcstock.controller.general.stocksettings.staffuserassigndept;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.assigndepartmenttouser.AssignUsertoDeptBean;
import com.mkjcstock.service.general.stocksettings.assignstafdept.AssignStaffintoDeptService;

@WebServlet("/UpdateAssignStafftoDept")
public class UpdateAssignStafftoDept extends HttpServlet {
    private static final long serialVersionUID = 1L;

    final static Logger log = LogManager.getLogger(UpdateAssignStafftoDept.class);

    public UpdateAssignStafftoDept() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) {

    	AssignStaffintoDeptService bs = new AssignStaffintoDeptService();
    	AssignUsertoDeptBean bb = new AssignUsertoDeptBean();
    	String jspPath = "/WEB-INF/portal/stockuserassigning.jsp";
    	RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
    	
    	try{
    		
        String a = request.getParameter("gasusdeid");
        String b = request.getParameter("userid");
        
        String d = request.getParameter("description");
        String e = request.getParameter("statusfield");
        System.out.println("asusdeid id: "+a+" userid: "+b+" description: "+d+" &status: "+e);
        bb.setAsusdeid(a);
        bb.setUserid(b);
        bb.setDescription(d);
        bb.setStatus(e);

        boolean updateSuccess= bs.updateAssignStockUserName(bb);

        if (updateSuccess) {
            log.info("Controller: update Assigning a stock user into Department details "
            		+ "for '" + bb.getDepid() + "' updated successfully.");
            request.getSession().setAttribute("successMessage", "Assign a staff user into Department details "
            		+ "for " + bb.getUserid()+ " (ID: " + bb.getDepid() + ") updated successfully!");
        } else {
            log.warn("Controller: Stock user Name details for depid '" + bb.getDepid() + "' could not be "
            		+ "updated due to an unknown reason (service returned false).");
            request.getSession().setAttribute("errorMessage", "Failed to update assigning staff into Department details "
            		+ "for " + bb.getDepid() + ". Please try again.");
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