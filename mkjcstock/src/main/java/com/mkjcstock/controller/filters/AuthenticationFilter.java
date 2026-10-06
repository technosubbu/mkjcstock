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
    private static final Set<String> WRITE_PROTECTED_PATHS = Collections.newSetFromMap(new ConcurrentHashMap<>());

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Explicitly cover all variations of the public root endpoints
        ALLOWED_PATHS.add("");
        ALLOWED_PATHS.add("/");
        ALLOWED_PATHS.add("/index.html");
        ALLOWED_PATHS.add("/LoginPage");
        ALLOWED_PATHS.add("/SignUpPage"); 
        ALLOWED_PATHS.add("/favicon.ico");
        ALLOWED_PATHS.add("/mkjclibtrack.jsp");
        ALLOWED_PATHS.add("/AllowedLibrary");

        // Action endpoints restricted strictly to 'admin' depcode
       // WRITE_PROTECTED_PATHS.add("/portal/UpdateAcademicFileHandler");
        WRITE_PROTECTED_PATHS.add("/portal/AddAcademicYear");
        WRITE_PROTECTED_PATHS.add("/portal/UpdateAcademicYear");
        WRITE_PROTECTED_PATHS.add("/portal/DeleteAcademicYear");
        WRITE_PROTECTED_PATHS.add("/portal/AddBlockSettings");
        WRITE_PROTECTED_PATHS.add("/portal/UpdateBlockSettings");
        WRITE_PROTECTED_PATHS.add("/portal/DeleteBlockSettings");
        WRITE_PROTECTED_PATHS.add("/portal/AddFloorSettings");
        WRITE_PROTECTED_PATHS.add("/portal/UpdateFloorSettings");
        WRITE_PROTECTED_PATHS.add("/portal/DeleteFloorSettings");
        WRITE_PROTECTED_PATHS.add("/portal/AddRoomPurposeSettings");
        WRITE_PROTECTED_PATHS.add("/portal/UpdateRoomPurposeSettings");
        WRITE_PROTECTED_PATHS.add("/portal/DeleteRoomPurposeSettings");
        WRITE_PROTECTED_PATHS.add("/portal/AddRoomSettings");
        WRITE_PROTECTED_PATHS.add("/portal/UpdateRoomSettings");
        WRITE_PROTECTED_PATHS.add("/portal/DeleteRoomSettings");
        WRITE_PROTECTED_PATHS.add("/portal/AddCabinSettings");
        WRITE_PROTECTED_PATHS.add("/portal/UpdateCabinSettings");
        WRITE_PROTECTED_PATHS.add("/portal/DeleteCabinSettings");
        WRITE_PROTECTED_PATHS.add("/portal/AddDepartmentSettings");
        WRITE_PROTECTED_PATHS.add("/portal/UpdateDepartmentSettings");
        WRITE_PROTECTED_PATHS.add("/portal/DeleteDepartmentSettings");
        WRITE_PROTECTED_PATHS.add("/portal/AddStockUserProfilesSettings");
        WRITE_PROTECTED_PATHS.add("/portal/UpdateStockUserProfilesSettings");
        WRITE_PROTECTED_PATHS.add("/portal/DeleteStockUserProfilesSettings");
        WRITE_PROTECTED_PATHS.add("/portal/AddAssignStafftoDept");
        WRITE_PROTECTED_PATHS.add("/portal/UpdateAssignStafftoDept");
        WRITE_PROTECTED_PATHS.add("/portal/DeleteAssignStafftoDept");
        //for item
       /* WRITE_PROTECTED_PATHS.add("/portal/AddGenItemSettings");
        WRITE_PROTECTED_PATHS.add("/portal/UpdateGenItemSettings");
        WRITE_PROTECTED_PATHS.add("/portal/DeleteGenItemSettings");
        WRITE_PROTECTED_PATHS.add("/portal/AddGenericItemProfilesSettings");
        WRITE_PROTECTED_PATHS.add("/portal/UpdateGenItemPhoto");
        WRITE_PROTECTED_PATHS.add("/portal/AddGenericItemPropertySettings");
        WRITE_PROTECTED_PATHS.add("/portal/UpdateGenItemPropertySettings");
        WRITE_PROTECTED_PATHS.add("/portal/DeleteGenItemPropertySettings");
        WRITE_PROTECTED_PATHS.add("/portal/AddProtoItem");
        WRITE_PROTECTED_PATHS.add("/portal/DeleteAssignGenitemtoDeptSettings");*/
        //end item
        log.info("AuthenticationFilter initialized securely.");
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        
        // 1. Reconstruct clean paths
        String servletPath = req.getServletPath() != null ? req.getServletPath() : "";
        String pathInfo = req.getPathInfo() != null ? req.getPathInfo() : "";
        String cleanRelativePath = servletPath + pathInfo;
        
        applySecurityHeaders(res);

        if (cleanRelativePath.equals("/") || cleanRelativePath.equals("")) {
            cleanRelativePath = "/index.html";
        }

        // 2. Allow verified public landing assets to pass through unchecked
        if (isPublicAsset(cleanRelativePath)) {
            chain.doFilter(request, response);
            return;
        }
        
        // 3. Enforce general Session presence checks
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            redirectToLogin(req, res);
            return;
        }
        
        // 4. Robust Authorization Enforcement Logic (Using endsWith lookup)
        final String finalizedPath = cleanRelativePath;
        boolean isWriteProtected = WRITE_PROTECTED_PATHS.stream().anyMatch(finalizedPath::endsWith);

        if (isWriteProtected) {
            // A. Fetch the secure server-side role tracking variable
            String sessionDepCode = (String) session.getAttribute("depcode");
            
            // B. Extract the client-side 'dep' cookie value safely
            String cookieDepCode = null;
            jakarta.servlet.http.Cookie[] cookies = req.getCookies();
            if (cookies != null) {
                for (jakarta.servlet.http.Cookie cookie : cookies) {
                    if ("dep".equals(cookie.getName())) {
                        cookieDepCode = cookie.getValue();
                        break;
                    }
                }
            }

            // C. ANTI-TAMPERING CHECK: Verify the client cookie hasn't been manipulated in the browser
            if (cookieDepCode == null || !cookieDepCode.equalsIgnoreCase(sessionDepCode)) {
                log.warn("Security Alert: Cookie tampering detected! Cookie value '{}' does not match session value '{}' for user: {}", 
                         cookieDepCode, sessionDepCode, session.getAttribute("username"));
                res.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied: Security validation mismatch.");
                return;
            }

            // D. ROLE CHECK: Ensure the validated value has 'admin' permissions
            if (!"admin".equalsIgnoreCase(sessionDepCode)) {
                log.warn("Unauthorized modification attempt to path: {} dropped for department: {}", 
                         cleanRelativePath, sessionDepCode);
                res.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied: Administrative permissions required.");
                return; // Drops execution instantly
            }
        }

        // 5. Safe Anti-Session-Hijacking Cross-Checks
        String storedUserAgent = (String) session.getAttribute("user_agent");
        String currentUserAgent = req.getHeader("User-Agent");
        
        if (storedUserAgent != null && !storedUserAgent.equals(currentUserAgent)) {
            log.log(Level.WARN, "User browser signature change detected. Terminating session state.");
            session.invalidate();
            redirectToLogin(req, res);
            return;
        }
        
        applyCacheControlHeaders(res);
        chain.doFilter(request, response);
    }

        
    private boolean isPublicAsset(String path) {
        if (ALLOWED_PATHS.contains(path)) {
            return true;
        }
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
        response.sendRedirect(request.getContextPath());
    }

    @Override
    public void destroy() {
        ALLOWED_PATHS.clear();
        WRITE_PROTECTED_PATHS.clear();
    }
}
