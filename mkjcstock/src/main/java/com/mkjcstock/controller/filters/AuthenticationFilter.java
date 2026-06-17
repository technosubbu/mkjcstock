package com.mkjcstock.controller.filters;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.IOException;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import jakarta.servlet.DispatcherType;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebFilter(
	    filterName = "AuthenticationFilter", 
	    urlPatterns = {"/*"},
	    dispatcherTypes = {DispatcherType.REQUEST, DispatcherType.FORWARD, DispatcherType.INCLUDE}
	)

public class AuthenticationFilter implements Filter {
	
	 private static final Logger log = LogManager.getLogger(AuthenticationFilter.class.getName());
	 private static final Set<String> ALLOWED_PATHS = Collections.newSetFromMap(new ConcurrentHashMap<>());
	
	@Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Paths relative to the root of your context (/mkjcstock)
        ALLOWED_PATHS.add("/login.html");
        ALLOWED_PATHS.add("/login");
        ALLOWED_PATHS.add("/SignUpPage"); 
        ALLOWED_PATHS.add("/WEB-INF/portal/signup.jsp");
        ALLOWED_PATHS.add("/favicon.ico");
        log.info("AuthenticationFilter initialized for /mkjcstock context.");
    }
	
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)  {

		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse res = (HttpServletResponse) response;
		
		 String contextPath = req.getContextPath(); 
	     String requestURI = req.getRequestURI();
		
	     String relativePath = requestURI.substring(contextPath.length());
	        
	     applySecurityHeaders(res);
	  // Allow public pages and assets to pass through
	        if (isPublicAsset(relativePath)) {
	            try {
					chain.doFilter(request, response);
				} catch (IOException e) {
					System.out.print("session filter entry ");
					 log.info("Error handling: Session filter io exception {0}\", resquest");
				} catch (ServletException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	            return;
	        }
	        
	        HttpSession session = req.getSession(false);
	        
	     // Session and user check
	        try {
	            if (session == null || session.getAttribute("username") == null) {
	                try {
						redirectToLogin(req, res);
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
	                return;
	            }
	        } catch (IllegalStateException e) {
	            log.error("Session already invalidated", e);
	            try {
					redirectToLogin(req, res);
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            return;
	        }
	        
	     // Anti-hijacking check
	        String storedUserAgent = (String) session.getAttribute("username");
	        String currentUserAgent = req.getHeader("User-Agent");
	        
	        if (storedUserAgent == null || !storedUserAgent.equals(currentUserAgent)) {
	            log.log(Level.WARN, "Session anomaly on /mkjcstock context. Invalidating.");
	            session.invalidate();
	            try {
					redirectToLogin(req, res);
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	            return;
	        }
	        
	        applyCacheControlHeaders(res);
	        try {
				chain.doFilter(request, response);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (ServletException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }
	        
	private boolean isPublicAsset(String path) {
        if (ALLOWED_PATHS.contains(path)) {
            return true;
        }
        // Handles your static assets located under /mkjcstock/css/, /mkjcstock/js/, etc.
        return path.startsWith("/css/") || path.startsWith("/js/") || path.startsWith("/images/");
    }
	
	private void applySecurityHeaders(HttpServletResponse response) {
        response.setHeader("X-Frame-Options", "DENY");
        response.setHeader("X-Content-Type-Options", "nosniff");
        response.setHeader("X-XSS-Protection", "1; mode=block");
        response.setHeader("Content-Security-Policy", "default-src 'self';");
    }
	
	 private void applyCacheControlHeaders(HttpServletResponse response) {
	        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
	        response.setHeader("Pragma", "no-cache");
	        response.setDateHeader("Expires", 0);
	    }
	 
	 private void redirectToLogin(HttpServletRequest request, HttpServletResponse response) throws IOException {
	        // Dynamically resolves to: http://localhost:8080/mkjcstock/login.jsp
	        response.sendRedirect(request.getContextPath() + "/login.html");
	    }
	 @Override
	    public void destroy() {
	        ALLOWED_PATHS.clear();
	    }
}
	        