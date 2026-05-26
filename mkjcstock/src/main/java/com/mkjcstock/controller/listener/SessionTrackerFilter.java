package com.mkjcstock.controller.listener;


import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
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

        
        if (uri.endsWith("/LoginPage") && "POST".equalsIgnoreCase(httpRequest.getMethod())) {
            String username = httpRequest.getParameter("uname");
            String jsessionId = getOrCreateSessionId(httpRequest);
            
           
            repository.logSessionEvent(jsessionId, username, "TRY_LOGIN", ip);
            
            
            chain.doFilter(request, response);
            
            // 2. Intercept Post-Login Success (Evaluated AFTER the servlet executes)
            HttpSession session = httpRequest.getSession(false);
            
            
            if (session != null && (session.getAttribute("uname") != null || httpRequest.getRemoteUser() != null)) {
                String postLoginId = session.getId();
                repository.logSessionEvent(postLoginId, username, "SUCCESS_LOGIN", ip);
            }
            return;
        }

        // 3. Intercept Logout
        if (uri.endsWith("/LogoutServlet")) {
            HttpSession session = httpRequest.getSession(false);
            if (session != null) {
                String jsessionId = session.getId();
                
                // Fetch username from session attribute before it gets destroyed
                String username = (String) session.getAttribute("uname"); 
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
}
