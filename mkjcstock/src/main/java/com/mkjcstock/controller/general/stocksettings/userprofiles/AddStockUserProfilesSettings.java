package com.mkjcstock.controller.general.stocksettings.userprofiles;
	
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
import jakarta.servlet.http.Part;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.userprofilesettings.StockUserProfileBean;
import com.mkjcstock.controller.cryptTool.CryptUtil;
import com.mkjcstock.service.general.stocksettings.userprofiles.StockUserProfilesService;

@WebServlet("/AddStockUserProfilesSettings")
@MultipartConfig()
public class AddStockUserProfilesSettings extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(AddStockUserProfilesSettings.class);
    
    public AddStockUserProfilesSettings() {
        super();
    }
    private static final String UPLOAD_DIR = "/opt/stockerp/stockusernamephoto/";
   
   
    // doGet method remains the same - it's good practice to reject GET if not supported
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for this URL.");
        log.warn("GET request attempted on Add User Profiles, which only supports POST.");
    }
    

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	
        StockUserProfilesService stockUserService = new StockUserProfilesService();
        StockUserProfileBean stockUserNameBean = new StockUserProfileBean(); 
        String jspPath = "/WEB-INF/portal/stockusersettings.jsp"; 
        
        RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);

        // Retrieve parameters early
        String staffname = request.getParameter("staffname");
        //String photo=request.getParameter("photo");
        String username=request.getParameter("username");
        String usertype=request.getParameter("usertype");
        String password=request.getParameter("password");
        String hashedPassword = CryptUtil.encode(password);
        String emailid = request.getParameter("emailid");
        String description = request.getParameter("description");
        String status = "active"; // Default status, ensure this is intended

        try {
            
            if (staffname == null || staffname.isEmpty()) { // Use .trim() to handle whitespace
                log.warn("Attempt to add Stock user Name with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Stock user Name cannot be empty.");
                dispatcher.forward(request, response);
                return; 
            } 
            			
            else if (username == null || username.isEmpty()) { 
                log.warn("Attempt to add User name with an invalid code: " + username); 
                
                request.getSession().setAttribute(
                    "errorMessage", 
                    "Stock user name must be some alphabets only."
                ); 
                
                dispatcher.forward(request, response); 
                return; 
            }
            
            else if (emailid == null || emailid.isEmpty()) { 
                log.warn("Attempt to add User name with an invalid code: " + emailid); 
                
                request.getSession().setAttribute(
                    "errorMessage", 
                    "Stock user emailid must be email format only."
                ); 
                
                dispatcher.forward(request, response); 
                return; 
            }
            
            else if (usertype == null || usertype.isEmpty()) { 
                log.warn("Attempt to add User type with an invalid code: " + usertype); 
                
                request.getSession().setAttribute(
                    "errorMessage", 
                    "Stock user type must be a any one type."
                ); 
                
                dispatcher.forward(request, response); 
                return; 
            }
            else if (password == null || password.isEmpty()) { 
                log.warn("Attempt to add User name with an invalid code: " + password); 
                
                request.getSession().setAttribute(
                    "errorMessage", 
                    "Stock user password must be some value."
                ); 
                
                dispatcher.forward(request, response); 
                return; 
            }
            
            else if (description == null || description.isEmpty()) {
                log.warn("Attempt to add stock user name description with empty or null name.");
                request.getSession().setAttribute("errorMessage", "Stock user "
                		+ "name description cannot be empty.");
                dispatcher.forward(request, response);
                return;
            }
           
            String finalFileName = null; 
            String absoluteFilePath = null;
            
            try {
                Part filePart = request.getPart("file"); // "file" is the input name
                String submittedFileName = filePart.getSubmittedFileName();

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

                    finalFileName = username.trim() + ".jpeg";
                    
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
                    File saveFile = new File(baseDir, finalFileName);
                    absoluteFilePath = saveFile.getAbsolutePath();

                    filePart.write(absoluteFilePath);
                    log.info("Uploaded Stock User name photo saved to: " + absoluteFilePath);

                    // Set file details in StudentsBean
                    stockUserNameBean.setFilename(finalFileName);                 // just the file name
                    stockUserNameBean.setFilepath(baseDir.getAbsolutePath());  // folder path
                    stockUserNameBean.setPhoto(finalFileName);   
                    // store filename as photo
                } else {
                    log.warn("No user photo uploaded for :" + username);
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
            
            stockUserNameBean.setStaffname(staffname);
            stockUserNameBean.setUsername(username);
            stockUserNameBean.setEmailid(emailid);
            stockUserNameBean.setPassword(hashedPassword);
            stockUserNameBean.setUsertype(usertype);
            stockUserNameBean.setDescription(description);
            stockUserNameBean.setStatus(status);
            
            StockUserProfileBean createdBean = stockUserService.createNewService(stockUserNameBean);

            // --- Process Service Response ---
            if (createdBean != null && createdBean.getUserid() != null) {
                log.info("Successfully added Stock User Name: " + username + " with ID: " + createdBean.getUserid());
                request.getSession().setAttribute("successMessage", username + " (ID: " 
                + createdBean.getUserid() + ") added successfully!");
                // No redirect here because you are forwarding to a JSP for display
                dispatcher.forward(request, response);
            } else {
                // This block handles cases where service doesn't throw but fails (e.g., DB insertion failed silently)
                log.error("Failed to create Stock User name, "
                		+ "service returned null or unpopulated bean for name: " + username);
                request.getSession().setAttribute("errorMessage", "Failed to add user name"
                		+ username+" already exists Please try again.");
                dispatcher.forward(request, response);
            }
        } catch (IllegalArgumentException e) {
            // Catches validation errors or other specific business logic errors from the service layer
            log.warn("Validation error during stock user name creation: " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", e.getMessage());
            dispatcher.forward(request, response);
        } catch (SQLException e) { // Explicitly catch SQLException if your service might throw it
            log.error("Database error occurred while adding stock user name '" + username + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "A database error occurred. "
            		+ "Please try again later or contact support.");
            dispatcher.forward(request, response);
        } catch (Exception e) { // Catch any other unexpected runtime exceptions
            log.error("An unexpected error occurred while adding stock user name '" + username + "': " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", 
            		"An unexpected error occurred. Please contact support.");
            dispatcher.forward(request, response);
        }
        }
}