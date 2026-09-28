package com.mkjcstock.controller.general.stocksettings.genitem;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.bean.general.stocksettings.genericitem.GenericItemSettingsBean;
import com.mkjcstock.service.general.stocksettings.genitem.GenItemSettingsService;

@WebServlet("/AddGenitemCodeUser")
public class AddGenitemCodeUser extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(AddGenitemCodeUser.class);
    private GenItemSettingsService service = new GenItemSettingsService();
    private static final String JSP_PATH = "/WEB-INF/portal/gencodegeneratoruser.jsp";
    public AddGenitemCodeUser() {
        super();
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
        HttpSession sessionobj=request.getSession(false);
        String settedusername=(sessionobj!=null)?
        		(String)sessionobj.getAttribute("username")
        		:"unknownUser";
        String genitemname = request.getParameter("genitemname"); 
        String genitemcode   = request.getParameter("genitemcode");
        genitemcode="GI"+genitemcode.toUpperCase();
        try {
            if (genitemname == null || genitemname.trim().isEmpty()) {
                request.getSession().setAttribute(
                    "errorMessage", "Please select at least one Generic Item."
                );
                dispatcher.forward(request, response);
                return;
            }
            if (genitemcode == null || genitemcode.trim().isEmpty()) {
                request.getSession().setAttribute(
                    "errorMessage", "Please enter proper generic item code"
                );
                dispatcher.forward(request, response);
                return;
            }
            GenericItemSettingsBean bean = new GenericItemSettingsBean();
            bean.setGenitemid(genitemname);          
            bean.setGenitemcode(genitemcode);
            boolean result = service.createNewGenItmCode(bean);
             if (result) {
                log.info("Added successfully by user: " + settedusername);
                request.getSession().setAttribute(
                    "successMessage", "Generic Item code entered successfully."
                );
            } else {
                log.warn("Property assigned failed (possibly duplicate)");
                request.getSession().setAttribute(
                    "errorMessage",
                    "Generic Item code already exists please give alter code."
                );
            }
        } 
        catch (IllegalArgumentException e) {
            log.warn("Validation error: " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", e.getMessage());
        } catch (Exception e) {
            log.error("Unexpected error while creating generic item code", e);
            request.getSession().setAttribute(
                "errorMessage", "Unexpected error occurred. Please contact support."
            );
        } finally {
            try {
                dispatcher.forward(request, response);
                return;
            } catch (IOException | ServletException e) {
                log.fatal("Failed to forward add generic item code ", e);
            }
        }
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        try {
            response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED,
                    "Not supported for this URL.");
        }
        catch (IOException e) {log.error("Error sending method not allowed response", e);
        }
    }
}