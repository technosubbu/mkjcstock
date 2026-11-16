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
            session.removeAttribute("username");
            session.removeAttribute("USER_PRINCIPAL");
            response.sendRedirect(request.getContextPath() + "/?error=1");
            return; 
        }
        
        String depCode = um.getDepartmentCode(authenticatedUser.getUserid());
       
        log.info("the actual depcode is "+depCode);
        String actualUsername = authenticatedUser.getUsername(); 
        String depcode=authenticatedUser.getType();

     // 1. Fetch any existing unauthenticated session
        HttpSession oldSession = request.getSession(false);

        if (oldSession != null) {
            oldSession.removeAttribute("username");
            oldSession.removeAttribute("USER_PRINCIPAL");
            oldSession.invalidate();
        }
       
        // Session Management
        HttpSession session = request.getSession(true); 
     
        //session.setAttribute("USER_PRINCIPAL", authenticatedUser);
        session.setAttribute("depcode", depCode);
        session.setAttribute("username", authenticatedUser.getUsername());
        session.setAttribute("user_agent", request.getHeader("User-Agent")); 
        session.setMaxInactiveInterval(30 * 60); // 30 minutes default

        // Secure Cookie Allocation
        Cookie userNameCookie = new Cookie("cookiename", actualUsername);
        Cookie customCookie = new Cookie("username", actualUsername);
        Cookie customdepcode = new Cookie("dep", depcode);
        userNameCookie.setMaxAge(15 * 60); 
        userNameCookie.setHttpOnly(true); 
        
        customCookie.setMaxAge(15 * 60); 
        customCookie.setHttpOnly(true); 
        customdepcode.setMaxAge(15*60);
        customdepcode.setHttpOnly(true);
        // Java 21 Pattern: Check for HTTPS context to set secure flags automatically
        if (request.isSecure()) {
            userNameCookie.setSecure(true);
            customCookie.setSecure(true);
            customdepcode.setSecure(true);
        }
        response.addCookie(userNameCookie);
        response.addCookie(customCookie);
        response.addCookie(customdepcode);
       
        // --- 1. Fetch department metrics securely ---
        String depCode1 = um.getDepartmentCode(authenticatedUser.getUserid());
        log.info("Evaluating destination mapping for department code: {}", depCode1);

        if (depCode1 == null) {
        	log.info(depCode1 +" this is final and empty code");
            response.sendRedirect(request.getContextPath() + "/index.html");
            return;
        }

        // --- 2. Java 21 Expression Assignment Block ---
        // Added "COHD" to match your production database environment variables cleanly
        String redirectPath = switch (depCode1.trim()) {
            case "admin" -> "/WEB-INF/portal/home.jsp";

            case "COHD", "CSHD", "ELPL", "TRPT", "HOKM", "INFR", "SCLB", "MESS", "ACCT", "STMD" -> 
                "/WEB-INF/portal/computerhardwareuser.jsp";
                
            case "CALE"-> "/WEB-INF/portal/calendaruser.jsp"; 
            case "CANT" -> "/WEB-INF/portal/canteenuser.jsp"; 

            default -> "REDIRECT_TO_INDEX"; 
        }; 

        // --- 3. Execute Post-Switch Control Logic ---
        if ("REDIRECT_TO_INDEX".equals(redirectPath)) {
            log.warn("Unknown department code context: '{}'. Redirecting to index.", depCode);
            response.sendRedirect(request.getContextPath() + "/index.html");
            return;
        }

        // --- 4. Request Dispatch Forwarding Pipeline ---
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
    	
    	
    	