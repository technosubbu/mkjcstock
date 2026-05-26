package com.mkjcstock.controller.assets.fontservlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;

@WebServlet("/assets/webfonts/*") // Maps to the path Font Awesome expects
public class FontServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String filename = request.getPathInfo();
        
        if (filename == null || filename.equals("/")) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        // Set the correct font MIME type for the browser
        if (filename.endsWith(".woff2")) {
            response.setContentType("font/woff2");
        } else if (filename.endsWith(".woff")) {
            response.setContentType("font/woff");
        } else if (filename.endsWith(".ttf")) {
            response.setContentType("font/ttf");
        } else {
            response.setContentType("application/octet-stream");
        }

        // Adjust this string path if your font folder is inside /css/
        String resourcePath = "/WEB-INF/assets/webfonts" + filename;

        try (InputStream inputStream = getServletContext().getResourceAsStream(resourcePath)) {
            if (inputStream != null) {
                inputStream.transferTo(response.getOutputStream());
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        }
    }
}
