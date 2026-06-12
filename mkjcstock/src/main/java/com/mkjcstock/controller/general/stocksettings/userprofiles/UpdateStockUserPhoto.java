package com.mkjcstock.controller.general.stocksettings.userprofiles;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.userprofilesettings.StockUserProfileBean;
import com.mkjcstock.service.general.stocksettings.userprofiles.StockUserProfilesService;

@WebServlet("/UpdateStockUserPhoto")
@MultipartConfig
public class UpdateStockUserPhoto extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private static final Logger log = LogManager.getLogger(UpdateStockUserPhoto.class);
    private static final String UPLOAD_DIR = "/opt/stockerp/stockusernamephoto/";
    private static final String JSP_PATH = "/WEB-INF/portal/stockusersettings.jsp";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	StockUserProfilesService sds = new StockUserProfilesService();
    	StockUserProfileBean stockUserBean = new StockUserProfileBean();
        RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);

        try {
        	String a = request.getParameter("guserid");
            String username=request.getParameter("username");
         
        	stockUserBean.setUserid(a);
        	stockUserBean.setUsername(username);

            String fileName = null;
            Part filePart = request.getPart("file");
            
            if (filePart != null && filePart.getSize() > 0) {
                // Build filename like GEN1studentphoto.jpg
                String submittedFileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
                                String fileExtension = "";
                
                int dotIndex = submittedFileName.lastIndexOf('.');
                if (dotIndex > 0) {
                    fileExtension = submittedFileName.substring(dotIndex);
                }
                
                // Allow only JPG files
                if ( !fileExtension.equals(".jpeg")) {
                	request.getSession().setAttribute("errorMessage",  "Only JPEG files are allowed.");
                	dispatcher.forward(request, response); 
                    return; // Stop further execution
                }
             // Optional: Check MIME type for extra security
				/*
				 * String contentType = filePart.getContentType(); if
				 * (!"image/jpeg".equalsIgnoreCase(contentType)) {
				 * request.getSession().setAttribute("errorMessage",
				 * "Only JPEG images are allowed."); dispatcher.forward(request, response);
				 * return; }
				 */
                
                //fileName = username.trim() + fileExtension;
                fileName = username.trim() + ".jpeg";
                System.out.println("file name is "+fileName);
                // Student directory
                File studentDir = new File(UPLOAD_DIR);
                if (!studentDir.exists()) {
                    studentDir.mkdirs();
                }

                // ===== DELETE OLD STUDENT PHOTO(S) =====
                File[] files = studentDir.listFiles();
                if (files != null) {
                    for (File f : files) {
                        if (f.isFile() && f.getName().startsWith(username.trim() + "stock user photo")) {
                            if (f.delete()) {
                                log.info("Deleted old stock user photo: " + f.getAbsolutePath());
                            } else {
                                log.warn("Could not delete old stock user photo: " + f.getAbsolutePath());
                            }
                        }
                    }
                }

                // ===== SAVE NEW Stock user PHOTO =====
                File saveFile = new File(studentDir, fileName);
                filePart.write(saveFile.getAbsolutePath());
                log.info("New Stock user photo uploaded: " + saveFile.getAbsolutePath());

            } else {
                log.info("File not uploaded.");
                request.getSession().setAttribute("errorMessage", "No file selected for stock user " + username);
                dispatcher.forward(request, response);
                return;
            }

            // Save filename only in DB
            stockUserBean.setPhoto(fileName);
            boolean updateSuccess = sds.updateStockUserImage(stockUserBean);

            if (updateSuccess) {
                request.getSession().setAttribute("successMessage",
                        "Stock User photo " + username + " updated successfully!");
                dispatcher.forward(request, response);
            } else {
                request.getSession().setAttribute("errorMessage",
                        "Failed to update DB for stock user " + username);
                dispatcher.forward(request, response);
            }

        } catch (Exception e) {
            log.error("Error while updating stock user photo", e);
            request.getSession().setAttribute("errorMessage", "Exception: " + e.getMessage());
            dispatcher.forward(request, response);
        }
    }
}
