package com.mkjcstock.controller.portalcontroller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/PortalController")
public class PortalController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Security Check: Block users who are not logged in
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("USER_PRINCIPAL") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        // 2. Read the page requested from the URL parameter
        String page = request.getParameter("page");
        String targetJsp;

        if (page == null) {
            page = "home";
        }

        // 3. Map clean names to the secure WEB-INF paths
        switch (page) {
            case "home" -> targetJsp = "/WEB-INF/portal/home.jsp";
            case "page1" -> targetJsp = "/WEB-INF/portal/page1.jsp";
            case "page2" -> targetJsp = "/WEB-INF/portal/page2.jsp";
            case "page3" -> targetJsp = "/WEB-INF/portal/page3.jsp";
            default -> {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
        }

        // 4. Safely forward internally to the protected JSP
        request.getRequestDispatcher(targetJsp).forward(request, response);
    }
}
