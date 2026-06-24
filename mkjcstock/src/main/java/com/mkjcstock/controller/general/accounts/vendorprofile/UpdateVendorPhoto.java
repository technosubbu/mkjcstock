package com.mkjcstock.controller.general.accounts.vendorprofile;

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

import com.mkjcstock.service.general.accounts.vendorprofile.VendorProfileService;
import com.mkjcstock.bean.general.accounts.vendorprofile.VendorProfileBean;

@WebServlet("/UpdateVendorPhoto")
@MultipartConfig
public class UpdateVendorPhoto extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private static final Logger log = LogManager.getLogger(UpdateVendorPhoto.class);
    private static final String UPLOAD_DIR = "/opt/stockerp/vendorprofile/";
    private static final String JSP_PATH = "/WEB-INF/portal/vendorprofilesettings.jsp";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	VendorProfileService sds = new VendorProfileService();
    	VendorProfileBean vendorBean = new VendorProfileBean();
        RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);

        try {
        	String vdrid = request.getParameter("gvdrid");
            String panno=request.getParameter("panno");
         
            vendorBean.setVdrid(vdrid);
            vendorBean.setPancard(panno);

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
                fileName = panno.trim() + ".jpeg";
                
                // Student directory
                File studentDir = new File(UPLOAD_DIR);
                if (!studentDir.exists()) {
                    studentDir.mkdirs();
                }

                // ===== DELETE OLD STUDENT PHOTO(S) =====
                File[] files = studentDir.listFiles();
                if (files != null) {
                    for (File f : files) {
                        if (f.isFile() && f.getName().startsWith(panno.trim() + "business logo")) {
                            if (f.delete()) {
                                log.info("Deleted old Business Logo: " + f.getAbsolutePath());
                            } else {
                                log.warn("Could not delete old Business Logo: " + f.getAbsolutePath());
                            }
                        }
                    }
                }

                // ===== SAVE NEW Stock user PHOTO =====
                File saveFile = new File(studentDir, fileName);
                filePart.write(saveFile.getAbsolutePath());
                log.info("New Business Logo uploaded: " + saveFile.getAbsolutePath());

            } else {
                log.info("File not uploaded.");
                request.getSession().setAttribute("errorMessage", "No file selected for Business Logo " + panno);
                dispatcher.forward(request, response);
                return;
            }

            // Save filename only in DB
            vendorBean.setBuilogo(fileName);
            boolean updateSuccess = sds.updBusinessNameLogo(vendorBean);

            if (updateSuccess) {
                request.getSession().setAttribute("successMessage",
                        "Business logo updated successfully!");
                dispatcher.forward(request, response);
            } else {
                request.getSession().setAttribute("errorMessage",
                        "Failed to update DB for Business logo " + panno);
                dispatcher.forward(request, response);
            }

        } catch (Exception e) {
            log.error("Error while updating Business logo", e);
            request.getSession().setAttribute("errorMessage", "Exception: " + e.getMessage());
            dispatcher.forward(request, response);
        }
    }
}