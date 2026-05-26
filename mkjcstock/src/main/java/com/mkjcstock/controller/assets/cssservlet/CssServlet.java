package com.mkjcstock.controller.assets.cssservlet; // <-- Make sure this matches your actual package name

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;

@WebServlet("/assets/css/*")
public class CssServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String filename = request.getPathInfo();
        response.setContentType("text/css");
        
        try (InputStream inputStream = getServletContext().getResourceAsStream("/WEB-INF/assets/css" + filename)) {
            if (inputStream != null) {
                inputStream.transferTo(response.getOutputStream());
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        }
    }
}
