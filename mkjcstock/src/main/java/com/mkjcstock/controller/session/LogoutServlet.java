package com.mkjcstock.controller.session;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(LogoutServlet.class);

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        processLogout(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        processLogout(request, response);
    }

    private void processLogout(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        // 1. Invalidate the session safely
        HttpSession session = request.getSession(false);
        if (session != null) {
            String username = (String) session.getAttribute("username");
            log.info("User logged out: {}", username != null ? username : "Unknown");
            
            session.removeAttribute("USER_PRINCIPAL");
            session.removeAttribute("USER_AGENT");
            session.removeAttribute("username");
            
            session.invalidate(); 
        }

        // 2. Clear and expire the tracking cookies ('username' and 'JSESSIONID')
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                String name = cookie.getName();
                // Match the exact cookie names found in your browser storage
                if ("username".equals(name) || "JSESSIONID".equals(name) || "cookiename".equals(name)|| "dep".equals(name)) {
                    Cookie overwriteCookie = new Cookie(name, "");
                    overwriteCookie.setMaxAge(0); // Immediately delete cookie on the browser
                    overwriteCookie.setHttpOnly(true);
                    
                    // Set the context path explicitly to match your app path (/mkjcstock)
                    String contextPath = request.getContextPath();
                    overwriteCookie.setPath(contextPath != null && !contextPath.isEmpty() ? contextPath : "/");
                    
                    if (request.isSecure()) {
                        overwriteCookie.setSecure(true);
                    }
                    response.addCookie(overwriteCookie);
                }
            }
        }

        // 3. Clear cache headers to prevent back-button access to cached pages
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);

        // 4. Clean redirect back to the home/login page
        response.sendRedirect(request.getContextPath());
    }
}
