package com.mkjcstock.controller.exception.processor;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.exception.DuplicateEntryException;

@WebServlet("/errorProcessor")
public class ErrorProcessor extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(ErrorProcessor.class);

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Capture Client IP Address safely (checking for upstream proxies)
        String clientIp = request.getHeader("X-Forwarded-For");
        if (clientIp == null || clientIp.isEmpty() || "unknown".equalsIgnoreCase(clientIp)) {
            clientIp = request.getRemoteAddr();
        }
        // Split proxy chains if multiple hops exist, keeping the primary origin client IP
        if (clientIp != null && clientIp.contains(",")) {
            clientIp = clientIp.split(",")[0].trim();
        }

        // 2. Extract Tomcat 10.1 context metrics upfront
        Integer statusCode = (Integer) request.getAttribute("jakarta.servlet.error.status_code");
        String requestUri = (String) request.getAttribute("jakarta.servlet.error.request_uri");
        Throwable rootCause = (Throwable) request.getAttribute("jakarta.servlet.error.exception");
        
        String errorType = "SERVER_ERROR"; 
        String explicitMessage = "Something went wrong.";
        boolean isCritical = true;

        // 3. Intercept and isolate HTTP 404 errors safely
        if (statusCode != null && statusCode == 404) {
            errorType = "NOT_FOUND";
            explicitMessage = "The requested resource '" + (requestUri != null ? requestUri : "unknown") + "' was not found.";
            isCritical = false;
        } 
        // 4. Process traditional 500 error / unhandled application exception structures
        else {
            if (rootCause instanceof ServletException && rootCause.getCause() != null) {
                rootCause = rootCause.getCause();
            }
            
            if (rootCause == null) {
                rootCause = new ServletException("Unknown application system failure");
            }

            if (rootCause instanceof DuplicateEntryException) {
                errorType = "DUPLICATE_ENTRY";
                isCritical = false;
                explicitMessage = rootCause.getMessage();
            } else if (rootCause instanceof IllegalArgumentException) {
                errorType = "BAD_REQUEST";
                isCritical = false;
                explicitMessage = rootCause.getMessage();
            } else {
                explicitMessage = rootCause.getMessage() != null ? rootCause.getMessage() : "Internal System Failure.";
            }
        }

        // 5. Generate tracking tokens and log matching output with IP strings included
        String errorTicket = UUID.randomUUID().toString();
        if (isCritical) {
            log.error("System Crash [Ticket: {}] [IP: {}] [Status: {}] - {}", errorTicket, clientIp, statusCode, explicitMessage, rootCause);
        } else {
            log.warn("Validation/Routing Alert [Ticket: {}] [IP: {}] [Status: {}] - {}", errorTicket, clientIp, statusCode, explicitMessage);
        }

        // 6. Enforce anti-caching measures on response window elements
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);

        // 7. Build target redirect url string
        String contextPath = request.getContextPath();
        String redirectUrl = String.format("%s/error.html?ticket=%s&type=%s&message=%s",
                contextPath,
                URLEncoder.encode(errorTicket, StandardCharsets.UTF_8),
                URLEncoder.encode(errorType, StandardCharsets.UTF_8),
                URLEncoder.encode(explicitMessage != null ? explicitMessage : "", StandardCharsets.UTF_8)
        );

        response.sendRedirect(redirectUrl);
    }
}
