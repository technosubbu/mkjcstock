package com.mkjcstock.controller.assets.jsservlet; // <-- Make sure this matches your actual package name

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;

@WebServlet("/assets/js/*")
public class JsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String filename = request.getPathInfo();
        
        if (filename == null || filename.equals("/")) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        // Use the standard JS content type
        response.setContentType("text/javascript");

        try (InputStream inputStream = getServletContext().getResourceAsStream("/WEB-INF/assets/js" + filename)) {
            if (inputStream != null) {
                inputStream.transferTo(response.getOutputStream());
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        }
    }
}
