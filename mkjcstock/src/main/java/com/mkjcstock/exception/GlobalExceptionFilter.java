package com.mkjcstock.exception;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@WebFilter("/*")
public class GlobalExceptionFilter implements Filter {
    
    private static final Logger log = LogManager.getLogger(GlobalExceptionFilter.class);

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        try {
            chain.doFilter(request, response);
        } catch (Throwable ex) {
            // Unpack root exceptions nested inside Jakarta wrapper frameworks
            Throwable rootCause = (ex instanceof ServletException && ex.getCause() != null) ? ex.getCause() : ex;
            
            // 1. Map target validation codes
            String errorType = "SERVER_ERROR"; 
            boolean isCritical = true;

            if (rootCause instanceof DuplicateEntryException) {
                errorType = "DUPLICATE_ENTRY";
                isCritical = false;
            } else if (rootCause instanceof IllegalArgumentException) {
                errorType = "BAD_REQUEST";
                isCritical = false;
            }

            // 2. Generate and output system tracing tickets
            String errorTicket = UUID.randomUUID().toString();
            if (isCritical) {
                log.error("System Crash [Ticket: {}] - {}", errorTicket, rootCause.getMessage(), rootCause);
            } else {
                log.warn("Validation Failure [Ticket: {}] - {}", errorTicket, rootCause.getMessage());
            }

            // 3. Fallback guard condition
            if (httpResponse.isCommitted()) {
                log.error("Response already committed. Cannot redirect for Ticket: {}", errorTicket);
                return; 
            }

            // 4. Wipe buffers and disable downstream caching states
            httpResponse.resetBuffer();
            httpResponse.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");

            // 5. Construct secure parameters explicitly exposed to the client URL window
            String contextPath = httpRequest.getContextPath();
            String redirectUrl = String.format("%s/error.html?ticket=%s&type=%s",
                    contextPath,
                    URLEncoder.encode(errorTicket, StandardCharsets.UTF_8),
                    URLEncoder.encode(errorType, StandardCharsets.UTF_8)
            );

            // 6. Issue an explicit Client-Side redirect state
            httpResponse.sendRedirect(redirectUrl);
        }
    }
}
