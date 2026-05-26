package com.mkjcstock.exception;

import java.io.IOException;
import java.util.UUID;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@WebFilter("/*") // Intercepts every single request in the app
public class GlobalExceptionFilter implements Filter {
    
    private static final Logger log = LogManager.getLogger(GlobalExceptionFilter.class);

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        try {
            chain.doFilter(request, response);
        } catch (Throwable ex) {
            // 1. Generate a Unique Incident Tracking UUID for production triage
            String errorTicket = UUID.randomUUID().toString();
            
            // 2. Log full stack trace securely to log files (never expose to UI)
            log.error("Enterprise Critical Error [Ticket ID: {}] - Message: {}", errorTicket, ex.getMessage(), ex);
            
            // 3. Gracefully route browser away from broken states
            HttpServletResponse httpResponse = (HttpServletResponse) response;
            
            // Prevent browser caching of the error state
            httpResponse.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
            
            // Redirect to a friendly error page, passing only the tracking ticket ID
            String contextPath = request.getServletContext().getContextPath();
            httpResponse.sendRedirect(contextPath + "/error.html?ticket=" + errorTicket);
        }
    }
}
