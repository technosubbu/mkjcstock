package com.mkjcstock.controller.general.filehandler;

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



@WebServlet("/UpdateAcademicFileHandler")
public class UpdateAcademicFileHandler extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(UpdateAcademicFileHandler.class);

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        handleRequest(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        handleRequest(request, response);
    }

    private void handleRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Security check: Ensure user is logged in
        if (session == null || session.getAttribute("uname") == null) {
            log.warn("Unauthorized access attempt. Session null or uname not set. Request URI: " + request.getRequestURI());
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied. Please log in.");
            return;
        }

        String pageName = request.getParameter("page");
        String acadid=request.getParameter("upacaid");
        request.setAttribute("upacaid", acadid); 
        if (pageName == null || pageName.trim().isEmpty()) {
            log.warn("Missing 'page' parameter in request from user: " + session.getAttribute("uname") + ". Request URI: " + request.getRequestURI());
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing 'page' parameter.");
            return;
        }

        
        if (pageName.contains("..") || pageName.contains("/") || pageName.contains("\\")) {
            log.warn("Attempted path traversal or invalid page name: " + pageName + " by user: " + session.getAttribute("uname"));
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid page name.");
            return;
        }

        String jspPath = "/WEB-INF/portal/" + pageName + ".jsp";
        log.info("Attempting to forward to JSP: " + jspPath + " by user: " + session.getAttribute("uname"));

        try {
            RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
            // Always forward to the JSP, as there's no special partial content logic anymore
            dispatcher.forward(request, response);
            log.info("Successfully forwarded to JSP: " + jspPath);

        } catch (ServletException e) {
            log.error("Servlet exception while forwarding to JSP: " + jspPath, e);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "JSP dispatch failed with servlet error.");
        } catch (IOException e) {
            log.error("IO exception while forwarding to JSP: " + jspPath, e);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "JSP dispatch failed due to IO error.");
        } catch (Exception e) { // Catch any other unexpected exceptions
            log.error("Unexpected error while forwarding to JSP: " + jspPath, e);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "An unexpected error occurred during page dispatch.");
        }
    }
}