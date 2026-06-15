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


@WebServlet("/JSPFileHandler")
public class JSPFileHandler extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(JSPFileHandler.class);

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

        // Security check
        if (session == null || session.getAttribute("username") == null) {
            log.warn("Unauthorized access attempt. Session null or uname not set. Request URI: " + request.getRequestURI());
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied. Please log in.");
            return;
        }

        String pageName = request.getParameter("page");
        if (pageName == null || pageName.trim().isEmpty()) {
            log.warn("Missing 'page' parameter in request from user: " + session.getAttribute("username") + ". Request URI: " + request.getRequestURI());
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing 'page' parameter.");
            return;
        }

        // Security: prevent directory traversal
        if (pageName.contains("..") || pageName.contains("/") || pageName.contains("\\")) {
            log.warn("Attempted path traversal or invalid page name: " + pageName + " by user: " + session.getAttribute("username"));
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid page name.");
            return;
        }

        String jspPath = "/WEB-INF/portal/" + pageName + ".jsp";
        log.info("Attempting to forward to page: " + jspPath + " by user: " + session.getAttribute("username"));

        try {
            
            request.getParameterMap().forEach((key, values) -> {
                if (values != null && values.length > 0) {
                    request.setAttribute(key, values[0]); // only first value if multiple
                }
            });

            RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
            dispatcher.forward(request, response);
            log.info("Successfully forwarded to JSP: " + jspPath);

        } catch (ServletException e) {
            log.error("Servlet exception while forwarding to JSP: " + jspPath, e);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "JSP dispatch failed with servlet error.");
        } catch (IOException e) {
            log.error("IO exception while forwarding to JSP: " + jspPath, e);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "JSP dispatch failed due to IO error.");
        } catch (Exception e) {
            log.error("Unexpected error while forwarding to JSP: " + jspPath, e);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "An unexpected error occurred during page dispatch.");
        }
    }

}