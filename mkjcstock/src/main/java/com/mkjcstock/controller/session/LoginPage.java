package com.mkjcstock.controller.session;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.mkjcstock.bean.authentication.authtable.AuthTable;
import com.mkjcstock.bean.usrmgmt.LoginBean;
import com.mkjcstock.controller.cryptTool.CryptUtil;
import com.mkjcstock.service.usermgmt.UserMgmt;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@WebServlet("/LoginPage")
public class LoginPage extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(LoginPage.class);

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        // --- Date value for AuthTable (Purpose still unclear for multi-login prevention) ---
        
    	String formatdate = "yyyy/MM/dd";
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern(formatdate);
        LocalDateTime now = LocalDateTime.now();
        String datevalue = dtf.format(now);

        UserMgmt um = new UserMgmt();
        LoginBean lb = new LoginBean();

        AuthTable authTableRecord = um.getAuthList(); 
        int authIdValue = 0;
        
        if (authTableRecord != null && authTableRecord.getAuthid() != null) {
            try {
                authIdValue = Integer.parseInt(authTableRecord.getAuthid());
            } catch (NumberFormatException e) {
                log.error("Error parsing authid: {}", authTableRecord.getAuthid(), e);
            }
        }

        boolean allowLoginBasedOnAuthTable = (authTableRecord == null || authIdValue <= 90);

        if (!allowLoginBasedOnAuthTable) {
            sendErrorAlertAndRedirect(request, response, "System configuration failure contact Admin.");
            return; 
        }
        
        AuthTable newAuthEntry = new AuthTable();
        newAuthEntry.setDatevalue(datevalue);
        um.createNewAuthentication(newAuthEntry); 

        String user = request.getParameter("uname");
        String password = request.getParameter("pass");
        String type = request.getParameter("type");

        
        String hashedPassword = CryptUtil.encode(password);
        
        lb.setUsername(user);
        lb.setPassword(hashedPassword);
        lb.setType(type);

        LoginBean authenticatedUser = um.getUserDetail(lb);
        

        if (authenticatedUser == null) {
        	
        	// 1. Get or create a session to hold the error temporarily
            HttpSession session = request.getSession(true);
            session.setAttribute("loginError", "Invalid Username or Password. Please try again.");
            
           
            session.removeAttribute("USER_PRINCIPAL");
            
            
            
            
            response.sendRedirect(request.getContextPath() + "/?error=1");
            
            return; 
        }
        
        String userRole = authenticatedUser.getType(); 
       
        
        String actualUsername = authenticatedUser.getUsername(); 
        

     // 1. Fetch any existing unauthenticated session
        HttpSession oldSession = request.getSession(false);
        if (oldSession != null) {
            oldSession.invalidate(); // Destroys the pre-login session ID
        }
        
        // Session Management
        HttpSession session = request.getSession(true); 
     
        session.setAttribute("USER_PRINCIPAL", authenticatedUser); 
        session.setAttribute("USER_AGENT", request.getHeader("User-Agent"));
        
        
        session.setAttribute("uname", user); 
        session.setAttribute("username", actualUsername); 

        session.setMaxInactiveInterval(30 * 60); // 30 minutes default

        // Secure Cookie Allocation
        Cookie userNameCookie = new Cookie("cookiename", actualUsername);
        userNameCookie.setMaxAge(15 * 60); 
        userNameCookie.setHttpOnly(true); 
        
        // Java 21 Pattern: Check for HTTPS context to set secure flags automatically
        if (request.isSecure()) {
            userNameCookie.setSecure(true);
        }
        response.addCookie(userNameCookie);

        // Role-Based Forwarding Strategy
        String redirectPath;
        // Java 21 Enhanced Pattern Matching Switch
        switch (userRole) {
            case "mkjcerp" -> {
                session.setMaxInactiveInterval(12 * 60 * 60); // 12 hours (Better than unlimited -1)
                redirectPath = "/WEB-INF/portal/home.jsp";
            }
            case "siteincharge" -> redirectPath = "/WEB-INF/portal/siteuserincharge.jsp";
            case "inventory" -> redirectPath = "/WEB-INF/portal/invhome.jsp";
            case "stock" -> redirectPath = "/WEB-INF/portal/stockhome.jsp";
            default -> {
                sendErrorAlertAndRedirect(request, response, "Unknown user role. Contact administrator.");
                
                return;
            }
        }
        
        RequestDispatcher rd = request.getRequestDispatcher(redirectPath); 
        rd.forward(request, response);
    }

    private void sendErrorAlertAndRedirect(HttpServletRequest request, HttpServletResponse response, String message) 
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");
        
        try (PrintWriter out = response.getWriter()) {
            out.println("<script>");
            // Prevent JavaScript injection issues safely
            String escapedMessage = message.replace("'", "\\'");
            out.println("alert('" + escapedMessage + "');");
            out.println("window.location.href='" + request.getContextPath());
            out.println("</script>");
        }
    }
}
    	
    	
    	