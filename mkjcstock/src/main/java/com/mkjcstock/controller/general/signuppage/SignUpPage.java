package com.mkjcstock.controller.general.signuppage;
	

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@WebServlet("/SignUpPage")
public class SignUpPage extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(SignUpPage.class);
    
    public SignUpPage() {
        super();
    }
   
    // doGet method remains the same - it's good practice to reject GET if not supported
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher(
            "/WEB-INF/portal/signup.jsp"
        ).forward(request, response);
    }

}