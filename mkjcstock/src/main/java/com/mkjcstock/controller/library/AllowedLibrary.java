package com.mkjcstock.controller.library;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.academicyear.AcademicYearBean;
import com.mkjcstock.service.general.academicyear.AcademicYearService;

@WebServlet("/AllowedLibrary")
public class AllowedLibrary extends HttpServlet {
	private static final long serialVersionUID = 1L;
	final static Logger log = LogManager.getLogger(AllowedLibrary.class);
	String jspPath = "/WEB-INF/portal/academicyear.jsp";

	public AllowedLibrary() {
		super();
	}


	    protected void doGet(HttpServletRequest request,
	                          HttpServletResponse response)
	            throws ServletException, IOException {

	        request.getRequestDispatcher(
	            "/WEB-INF/portal/mkjclibtrack.jsp"
	        ).forward(request, response);
	    }
	}

