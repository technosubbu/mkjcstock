package com.mkjcstock.controller.general.stocksettings.genitem;
	
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.stocksettings.genericitem.GenericItemSettingsBean;
import com.mkjcstock.controller.cryptTool.CryptUtil;
import com.mkjcstock.service.general.stocksettings.genitem.GenItemSettingsService;


@WebServlet("/AddGenericItemProfilesSettings")
@MultipartConfig()
public class AddGenericItemProfilesSettings extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(AddGenericItemProfilesSettings.class);
    
    public AddGenericItemProfilesSettings() {
        super();
    }
    private static final String UPLOAD_DIR = "/opt/stockerp/stockgenericitemphoto/";
   
   
    // doGet method remains the same - it's good practice to reject GET if not supported
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for this URL.");
        log.warn("GET request attempted on Add User Profiles, which only supports POST.");
    }
    

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	
    	GenItemSettingsService genItemService = new GenItemSettingsService();
    	GenericItemSettingsBean genItemBean = new GenericItemSettingsBean(); 
        String jspPath = "/WEB-INF/portal/genericitem.jsp"; 
        HttpSession sessionobj=request.getSession(false);
        String settedusername=(sessionobj!=null)?
        		(String)sessionobj.getAttribute("username")
        		:"unknownUser";
        
        RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);

        // Retrieve parameters early
        String genitemname = request.getParameter("genericitemname");
        //String photo=request.getParameter("photo");
       
        String description = request.getParameter("description");
        String status = "active"; // Default status, ensure this is intended

        System.out.println("Generic item name: "+genitemname);
        System.out.println("description: "+description);
        
        try {
            
            if (genitemname == null || genitemname.isEmpty()) { // Use .trim() to handle whitespace
                log.warn("Attempt to add Generic Item Name with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Generic Item Name cannot be empty.");
                dispatcher.forward(request, response);
                return; 
            } 
            			
            else if (genitemname == null || genitemname.isEmpty()) { 
                log.warn("Attempt to add User name with an invalid code: " + genitemname); 
                
                request.getSession().setAttribute(
                    "errorMessage", 
                    "Generic Item name must be some alphabets only."
                ); 
                
                dispatcher.forward(request, response); 
                return; 
            }
            
            else if (description == null || description.isEmpty()) {
                log.warn("Attempt to add Generic Item name description with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Generic Item "
                		+ "name description cannot be empty.");
                dispatcher.forward(request, response);
                return;
            }
           
            String finalFileName = null; 
            String absoluteFilePath = null;
            
            try {
                Part filePart = request.getPart("file"); // "file" is the input name
                String submittedFileName = filePart.getSubmittedFileName();
                System.out.println("submitted file name is "+submittedFileName);
                if (submittedFileName != null && !submittedFileName.trim().isEmpty()) {
                    // Get file extension
                    String fileExtension = "";
                    int dotIndex = submittedFileName.lastIndexOf('.');
                    if (dotIndex > 0) {
                        fileExtension = submittedFileName.substring(dotIndex + 1);
                        System.out.println("File extension is: "+fileExtension);
                    }

                    // Allow only JPG files
                    if ( !fileExtension.equals("jpeg")) {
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
                    
                   // Rename file: staffcode.extension
                   // finalFileName = username.trim() + (fileExtension.isEmpty() ? "" : "." + fileExtension);

                    finalFileName = genitemname.trim() + ".jpeg";
                    String input = finalFileName;
                    String result = input.replace(" ", "");
                    
                    // Create base folder if not exists
                    File baseDir = new File(UPLOAD_DIR);
                    if (!baseDir.exists()) {
                        baseDir.mkdirs();
                        log.info("Created base upload directory: " + UPLOAD_DIR);
                    }

                   /* // Create subfolder for this staffcode
                    File studentDir = new File(baseDir, staffcode.trim());
                    
                    if (!studentDir.exists()) {
                        studentDir.mkdirs();
                        log.info("Created student folder: " + studentDir.getAbsolutePath());
                    }*/

                    // Save file inside staffcode folder
                    //File saveFile = new File(studentDir, finalFileName);
                    File saveFile = new File(baseDir, result);
                    absoluteFilePath = saveFile.getAbsolutePath();

                    filePart.write(absoluteFilePath);
                    log.info("Uploaded Generic Item name photo saved to: " + absoluteFilePath);

                    // Set file details in StudentsBean
                    genItemBean.setFilename(result);                 // just the file name
                    genItemBean.setFilepath(baseDir.getAbsolutePath());  // folder path
                    genItemBean.setPhoto(result);
                    
                    System.out.println("final final namme is "+genItemBean.getPhoto());
                    // store filename as photo
                } else {
                    log.warn("No user photo uploaded for :" + genitemname);
                }
            
            } catch (ServletException e) {
                log.error("ServletException during file upload: " + e.getMessage(), e);
                request.getSession().setAttribute("errorMessage", "Failed to upload file due to server error.");
                dispatcher.forward(request, response); 
                return;
            } catch (IOException e) {
                log.error("IOException during file upload: " + e.getMessage(), e);
                request.getSession().setAttribute("errorMessage", "Failed to upload file. Please try again.");
                dispatcher.forward(request, response); 
                return;
            }
            
            genItemBean.setGenitemname(genitemname);
            genItemBean.setDescription(description);
            genItemBean.setStatus(status);
            genItemBean.setUsername(settedusername);
            GenericItemSettingsBean createdBean = genItemService.createNewGenItm(genItemBean);

            // --- Process Service Response ---
            if (createdBean != null && createdBean.getGenitemid() != null) {
                log.info("Successfully added Generic Item Name: " + genitemname + " with ID: " + createdBean.getGenitemid());
                request.getSession().setAttribute("successMessage", genitemname + " (ID: " 
                + createdBean.getGenitemid() + ") added successfully!");
                // No redirect here because you are forwarding to a JSP for display
                dispatcher.forward(request, response);
            } else {
                // This block handles cases where service doesn't throw but fails (e.g., DB insertion failed silently)
                log.error("Failed to create Generic Item name, "
                		+ "service returned null or unpopulated bean for name: " + genitemname);
                request.getSession().setAttribute("errorMessage", "Failed to add Generic Item name"
                		+ genitemname+" already exists Please try again.");
                dispatcher.forward(request, response);
            }
        } catch (IllegalArgumentException e) {
            // Catches validation errors or other specific business logic errors from the service layer
            log.warn("Validation error during Generic Item name creation: " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", e.getMessage());
            dispatcher.forward(request, response);
        } catch (SQLException e) { // Explicitly catch SQLException if your service might throw it
            log.error("Database error occurred while adding Generic Itemname '" + genitemname + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "A database error occurred. "
            		+ "Please try again later or contact support.");
            dispatcher.forward(request, response);
        } catch (Exception e) { // Catch any other unexpected runtime exceptions
            log.error("An unexpected error occurred while adding Generic Item name '" + genitemname + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", 
            		"An unexpected error occurred. Please contact support.");
            dispatcher.forward(request, response);
        }
        }
}