package com.mkjcstock.controller.canteen.token;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/PrintThermalCanteenToken")
public class PrintThermalCanteenToken extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("itemname", request.getParameter("itemname"));
        request.setAttribute("quantity", request.getParameter("quantity"));
        request.setAttribute("amount", request.getParameter("amount"));
        request.setAttribute("tokenCount", request.getParameter("tokenCount"));
        request.setAttribute("tokenNo", request.getParameter("tokenNo"));
        request.setAttribute("tokenDate", request.getParameter("tokenDate"));

        request.getRequestDispatcher(
            "/WEB-INF/portal/thermaltoken.jsp"
        ).forward(request, response);
    }
}

