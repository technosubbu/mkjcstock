package com.mkjcstock.controller.general.sitesettings.block;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.sitesettings.block.BlockSettingsBean;
import com.mkjcstock.service.general.sitesettings.block.BlockSettingsService;



@WebServlet("/UpdateBlockSettings")
public class UpdateBlockSettings extends HttpServlet {
    private static final long serialVersionUID = 1L;

    final static Logger log = LogManager.getLogger(UpdateBlockSettings.class);

    public UpdateBlockSettings() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) {

    	BlockSettingsService bs = new BlockSettingsService();
    	BlockSettingsBean bb = new BlockSettingsBean();
    	String jspPath = "/WEB-INF/portal/blocksettings.jsp";
    	RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
    	try{
        String a = request.getParameter("gblockid");
        String f = request.getParameter("alias");
        String b = request.getParameter("blockname");
        String d = request.getParameter("description");
        String e = request.getParameter("depstatus");

        bb.setBloid(a);
        bb.setBlockname(b);
        bb.setAlias(f);
        bb.setDescription(d);
        bb.setStatus(e);

        boolean updateSuccess= bs.updateBlockName(bb);

        if (updateSuccess) {
            log.info("Controller: Block Name details for '" + bb.getBloid() + "' updated successfully.");
            request.getSession().setAttribute("successMessage", "Block Name details for " + bb.getBlockname() + " (ID: " + bb.getBloid() + ") updated successfully!");
        } else {
            
            log.warn("Controller: Block Name details for bloid '" + bb.getBloid() + "' could not be updated due to an unknown reason (service returned false).");
            request.getSession().setAttribute("errorMessage", "Failed to update Block Name details for " + bb.getBlockname() + ". Please try again.");
        }
            dispatcher.forward(request, response);
                               
            } catch (Exception e) {
               
                log.error("Controller: An unexpected error occurred while processing class name update: " + bb.getBloid(), e);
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