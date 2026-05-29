package com.mkjcstock.controller.general.academicyear;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.academicyear.AcademicYearBean;
import com.mkjcstock.service.general.academicyear.AcademicYearService;

@WebServlet("/UpdateAcademicYear")
public class UpdateAcademicYear extends HttpServlet {
    private static final long serialVersionUID = 1L;

    final static Logger log = LogManager.getLogger(UpdateAcademicYear.class);

    public UpdateAcademicYear() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) {

    	AcademicYearService bs = new AcademicYearService();
    	AcademicYearBean bb = new AcademicYearBean();
    	String jspPath = "/WEB-INF/portal/academicyear.jsp";
    	RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
    	try{
        String a = request.getParameter("gacadid");
        String b = request.getParameter("abbrevation");
        String d = request.getParameter("description");
        String e = request.getParameter("depstatus");

        bb.setAcadid(a);
        bb.setAcademicyear(b);
        bb.setDescription(d);
        bb.setStatus(e);

        boolean updateSuccess= bs.updateAcademicYear(bb);

        if (updateSuccess) {
            log.info("Controller: academic Year details for '" + bb.getAcadid() + "' updated successfully.");
            request.getSession().setAttribute("successMessage", "academic Year details for " + bb.getAcademicyear() + " (ID: " + bb.getAcadid() + ") updated successfully!");
        } else {
            
            log.warn("Controller: academic Year details for staffid '" + bb.getAcadid() + "' could not be updated due to an unknown reason (service returned false).");
            request.getSession().setAttribute("errorMessage", "Failed to update academic Year details for " + bb.getAcademicyear() + ". Please try again.");
        }
                             
                dispatcher.forward(request, response);
                               
            } catch (Exception e) {
               
                log.error("Controller: An unexpected error occurred while processing class name update: " + bb.getAcadid(), e);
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