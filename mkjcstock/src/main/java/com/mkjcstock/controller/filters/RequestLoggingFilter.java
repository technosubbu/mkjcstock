package com.mkjcstock.controller.filters;

import java.io.IOException;
import java.util.Collections;

import java.util.List;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;

import jakarta.servlet.http.HttpSession;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@WebFilter("/samridhi/*")
public class RequestLoggingFilter implements Filter {
	final static Logger log = LogManager.getLogger(RequestLoggingFilter.class);
	private static final List<String> SENSITIVE_KEYS = List.of("username","password", "creditcardnumber", "cvv", "secret");
		
	private ServletContext context;
	
	 @Override
	    public void init(FilterConfig fConfig) {
	        this.context = fConfig.getServletContext();
	        this.context.log("RequestLoggingFilter initialized successfully.");
	    }
	
	 @Override
	    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)  
	            throws IOException, ServletException {
	        
	        HttpServletRequest req = (HttpServletRequest) request;
	        String remoteAddr = req.getRemoteAddr();
	        String requestURI = req.getRequestURI();
	        
	        // 1. --- Log JSESSIONID and Login Name ---
	        HttpSession session = req.getSession(false); 
	        String sessionId = "N/A";
	        String loginName = "N/A";

	        if (session != null) {
	            sessionId = session.getId();
	            Object usernameAttr = session.getAttribute("username");
	            if (usernameAttr != null) {
	                loginName = usernameAttr.toString();
	            }
	        }

	        if (!"N/A".equals(loginName) || !"N/A".equals(sessionId)) {
	            log.info("Request from User: {} (Session ID: {}) for URI: {}", loginName, sessionId, requestURI);
	        } else {
	            log.info("Request from Unauthenticated User (No Session/Login) for URI: {}", requestURI);
	        }
	        
	        // 2. --- Log Request Parameters Safely ---
	        List<String> paramNames = Collections.list(req.getParameterNames());
	        for (String name : paramNames) {
	            String value = request.getParameter(name);
	            
	            if (SENSITIVE_KEYS.contains(name.toLowerCase())) {
	                log.info("Request Params from {}: {{{}=***** (masked)}}", remoteAddr, name);
	            } else {
	                log.info("Request Params from {}: {{{}={}}}", remoteAddr, name, value);
	            }
	        }
	        
	     // 3. --- Log Cookies Safely ---
	        Cookie[] cookies = req.getCookies();
	        if (cookies != null) {
	            for (Cookie cookie : cookies) {
	                String cookieName = cookie.getName();
	                
	                if ("JSESSIONID".equalsIgnoreCase(cookieName) || SENSITIVE_KEYS.contains(cookieName.toLowerCase())) {
	                    log.info("Cookie from {}: {{{}=***** (masked)}}", remoteAddr, cookieName);
	                } else {
	                    log.info("Cookie from {}: {{{}={}}}", remoteAddr, cookieName, cookie.getValue());
	                }
	            }
	        }
		
	     // 4. --- Execution & Exception Propagation ---
	        try {
	            chain.doFilter(request, response);
	        } catch (IOException | ServletException e) {
	            log.error("Exception occurred processing request pipeline for URI: {}", requestURI, e);
	            throw e; 
	        }
	    }

	    @Override
	    public void destroy() {
	        // Log the shutdown sequence inside the container log context
	        if (this.context != null) {
	            this.context.log("RequestLoggingFilter is being destroyed by the web container.");
	        }
	        
	        log.info("Cleaning up RequestLoggingFilter resources...");
	        
	        // Explicitly clear references to prevent ClassLoader memory leaks on hot redeployments
	        this.context = null;
	        
	        log.info("RequestLoggingFilter destroyed cleanly.");
	    }
	}

