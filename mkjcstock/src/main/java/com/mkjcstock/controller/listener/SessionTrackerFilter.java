package com.mkjcstock.controller.listener;


import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/*")
public class SessionTrackerFilter implements Filter {

   
    private final SessionTrackerRepository repository = new SessionTrackerRepository();

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        String uri = httpRequest.getRequestURI();
        String ip = httpRequest.getRemoteAddr();
        HttpSession session = httpRequest.getSession(false);
      
        
        if (uri.endsWith("/LoginPage") && "POST".equalsIgnoreCase(httpRequest.getMethod())) {
            String username = httpRequest.getParameter("username");
            String jsessionId = getOrCreateSessionId(httpRequest);
            String cookieUsername = getCookieValue(httpRequest, "username");
           
            repository.logSessionEvent(jsessionId, cookieUsername, "TRY_LOGIN", ip);
            
            
            chain.doFilter(request, response);
            
          
          
            
            
            if (session != null && (session.getAttribute("username") != null || httpRequest.getRemoteUser() != null)) {
                String postLoginId = session.getId();
                repository.logSessionEvent(postLoginId, cookieUsername, "SUCCESS_LOGIN", ip);
            }
            return;
        }

        // 3. Intercept Logout
        if (uri.endsWith("/LogoutServlet")) {
           // HttpSession session = httpRequest.getSession(false);
            if (session != null) {
                String jsessionId = session.getId();
                
                // Fetch username from session attribute before it gets destroyed
                String username = (String) session.getAttribute("username"); 
                if (username == null) {
                    username = httpRequest.getRemoteUser();
                }
                
                repository.logSessionEvent(jsessionId, username, "LOGOUT", ip);
            }
        }

        chain.doFilter(request, response);
    }

    private String getOrCreateSessionId(HttpServletRequest request) {
        HttpSession session = request.getSession(true); // Forces session creation if missing
        return session.getId();
    }
    // Add it here
    private String getCookieValue(HttpServletRequest request, String cookieName) {
        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookieName.equals(cookie.getName())) {
                    return cookie.getValue();
                }
            }
        }
        return null;
    }
}
