package com.mkjcstock.utility.imagehandler.stockuserimages; 

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URLConnection;
import java.net.URLDecoder; // Important for decoding filenames

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/GenericItemImageDelivery") // This is the URL the <img> tag will call
public class GenericItemImageDelivery extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // IMPORTANT: This path MUST be the directory part of what sb3.getStaffphoto() returns.
    // It's the common folder where all staff photos are located.
    // Use platform-independent File.separator or ensure slashes are correct for your OS.
    private static final String IMAGE_BASE_DIRECTORY =
    	    File.separator + "opt" + File.separator + "stockerp" + File.separator + "stockgenericitemphoto";
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String requestedFileName = request.getParameter("file");
        System.out.println("requested file "+ requestedFileName);
        if (requestedFileName != null) {
            // Decode the filename in case it was URL encoded (good practice)
            requestedFileName = URLDecoder.decode(requestedFileName, "UTF-8");
        }

        // Basic security check: prevent path traversal and ensure a filename is provided
        if (requestedFileName == null || requestedFileName.isEmpty() || requestedFileName.contains("..") || requestedFileName.contains(File.separator) || requestedFileName.contains("/")) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid file name specified.");
            return;
        }

        File imageFile = new File(IMAGE_BASE_DIRECTORY, requestedFileName);

        if (!imageFile.exists() || !imageFile.isFile()) {
            // Log this error on the server for debugging
            System.err.println("ImageViewServlet: File not found or is not a file - " + imageFile.getAbsolutePath());
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Image not found: " + requestedFileName);
            return;
        }

        // Determine content type (MIME type)
        String contentType = URLConnection.guessContentTypeFromName(imageFile.getName());
        if (contentType == null) {
            // Fallback if MIME type can't be guessed
            contentType = "application/octet-stream"; // Generic binary
            // You can add more specific checks based on extension if needed
            String lowerName = requestedFileName.toLowerCase();
            if (lowerName.endsWith(".png")) contentType = "image/png";
            else if (lowerName.endsWith(".jpg") || lowerName.endsWith(".jpeg")) contentType = "image/jpeg";
            else if (lowerName.endsWith(".gif")) contentType = "image/gif";
        }
        response.setContentType(contentType);
        response.setContentLengthLong(imageFile.length());
        // Advise browser to display inline, not download
        response.setHeader("Content-Disposition", "inline; filename=\"" + imageFile.getName() + "\"");

        // Stream the file content to the response
        try (BufferedInputStream fileInput = new BufferedInputStream(new FileInputStream(imageFile));
             BufferedOutputStream responseOutput = new BufferedOutputStream(response.getOutputStream())) {

            byte[] buffer = new byte[8192]; // 8KB buffer
            int bytesRead;
            while ((bytesRead = fileInput.read(buffer)) != -1) {
                responseOutput.write(buffer, 0, bytesRead);
            }
        } catch (IOException e) {
            System.err.println("ImageViewServlet: Error streaming file " + requestedFileName + ": " + e.getMessage());
            if (!response.isCommitted()) { // Avoid error if headers already sent
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error serving the image.");
            }
        }
    }
}