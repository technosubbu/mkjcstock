package com.mkjcstock.controller.assets.imgservlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;

@WebServlet("/assets/img/*") // 1. Map to your image URL path
public class ImgServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String filename = request.getPathInfo();
        
        if (filename == null || filename.equals("/")) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        // 2. Look up the image format dynamically
        String mimeType = getServletContext().getMimeType(filename);
        if (mimeType == null) {
            // Default fallback if type cannot be determined
            mimeType = "application/octet-stream"; 
        }
        response.setContentType(mimeType);

        // 3. Load from the images folder inside WEB-INF
        try (InputStream inputStream = getServletContext().getResourceAsStream("/WEB-INF/assets/img" + filename)) {
            if (inputStream != null) {
                inputStream.transferTo(response.getOutputStream());
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        }
    }
}
