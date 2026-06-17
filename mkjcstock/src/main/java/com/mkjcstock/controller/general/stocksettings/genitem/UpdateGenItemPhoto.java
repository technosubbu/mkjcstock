package com.mkjcstock.controller.general.stocksettings.genitem;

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

import com.mkjcstock.bean.general.stocksettings.genericitem.GenericItemSettingsBean;
import com.mkjcstock.service.general.stocksettings.genitem.GenItemSettingsService;

@WebServlet("/UpdateGenItemPhoto")
@MultipartConfig
public class UpdateGenItemPhoto extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private static final Logger log = LogManager.getLogger(UpdateGenItemPhoto.class);
    private static final String UPLOAD_DIR = "/opt/stockerp/stockgenericitemphoto/";
    private static final String JSP_PATH = "/WEB-INF/portal/genericitem.jsp";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	GenItemSettingsService sds = new GenItemSettingsService();
    	GenericItemSettingsBean stockUserBean = new GenericItemSettingsBean();
        RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);

        try {
        	String a = request.getParameter("ugenitemid");
            String itemname=request.getParameter("itemname");
         String result=""; 
        	stockUserBean.setGenitemid(a);
        	stockUserBean.setGenitemname(itemname);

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
                
                fileName = itemname.trim() + ".jpeg";
                String input = fileName;
                result = input.replace(" ", "");
                // Student directory
                File studentDir = new File(UPLOAD_DIR);
                if (!studentDir.exists()) {
                    studentDir.mkdirs();
                }

                // ===== DELETE OLD STUDENT PHOTO(S) =====
                File[] files = studentDir.listFiles();
                if (files != null) {
                    for (File f : files) {
                        if (f.isFile() && f.getName().startsWith(itemname.trim() + "Generic Item photo")) {
                            if (f.delete()) {
                                log.info("Deleted old Generic Item photo: " + f.getAbsolutePath());
                            } else {
                                log.warn("Could not delete old Generic Itemphoto: " + f.getAbsolutePath());
                            }
                        }
                    }
                }

                // ===== SAVE NEW Stock user PHOTO =====
                File saveFile = new File(studentDir, result);
                filePart.write(saveFile.getAbsolutePath());
                log.info("New Generic Item photo uploaded: " + saveFile.getAbsolutePath());

            } else {
                log.info("File not uploaded.");
                request.getSession().setAttribute("errorMessage", "No file selected for Generic Item" + itemname);
                dispatcher.forward(request, response);
                return;
            }

            // Save filename only in DB
            stockUserBean.setPhoto(result);
            boolean updateSuccess = sds.updateGenItemImage(stockUserBean);

            if (updateSuccess) {
                request.getSession().setAttribute("successMessage",
                        "Generic Item photo " + itemname + " updated successfully!");
                dispatcher.forward(request, response);
            } else {
                request.getSession().setAttribute("errorMessage",
                        "Failed to update DB for Generic Item photo " + itemname);
                dispatcher.forward(request, response);
            }

        } catch (Exception e) {
            log.error("Error while updating Generic Item photo", e);
            request.getSession().setAttribute("errorMessage", "Exception: " + e.getMessage());
            dispatcher.forward(request, response);
        }
    }
}
