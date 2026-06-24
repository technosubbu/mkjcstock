package com.mkjcstock.controller.general.accounts.vendorprofile;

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

import com.mkjcstock.service.general.accounts.vendorprofile.VendorProfileService;
import com.mkjcstock.bean.general.accounts.vendorprofile.VendorProfileBean;

@WebServlet("/AddVendorProfilesSettings")
@MultipartConfig()
public class AddVendorProfilesSettings extends HttpServlet {
	private static final long serialVersionUID = 1L;
	final static Logger log = LogManager.getLogger(AddVendorProfilesSettings.class);

	public AddVendorProfilesSettings() {
		super();
	}

	private static final String UPLOAD_DIR = "/opt/stockerp/vendorprofile/";

	// doGet method remains the same - it's good practice to reject GET if not
	// supported
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for this URL.");
		log.warn("GET request attempted on Add User Profiles, which only supports POST.");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		VendorProfileService vendorProfileService = new VendorProfileService();
		VendorProfileBean vendorProfileBean = new VendorProfileBean();

		String jspPath = "/WEB-INF/portal/vendorprofilesettings.jsp";
		RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);

		HttpSession sessionobj=request.getSession(false);
        String settedusername=(sessionobj!=null)?
        		(String)sessionobj.getAttribute("username")
        		:"unknownUser";
		
		// Retrieve parameters early
		String businame = request.getParameter("businame");
		String pancard = request.getParameter("pancard");
		String ownername = request.getParameter("ownername");
		String address = request.getParameter("address");
		String gstno = request.getParameter("gstno");
		String contactno = request.getParameter("contactno");
		String conpernam = request.getParameter("conpernam");
		String conperconno = request.getParameter("conperconno");
		String emailid = request.getParameter("emailid");
		String description = request.getParameter("description");
		String status = "active"; // Default status, ensure this is intended

		try {

			if (businame == null || businame.isEmpty()) { // Use .trim() to handle whitespace
				log.warn("Attempt to add Business Name with empty or null name.");
				request.getSession().setAttribute("errorMessage", "Business Name cannot be empty.");
				dispatcher.forward(request, response);
				return;
			}

			else if (pancard == null || pancard.isEmpty()) {
				log.warn("Attempt to add Business Name with an invalid code: " + pancard);
				request.getSession().setAttribute("errorMessage", "Business's PAN Details must be a valid details.");
				dispatcher.forward(request, response);
				return;
			}

			else if (emailid == null || emailid.isEmpty()) {
				log.warn("Attempt to add Business Name with an invalid code: " + emailid);

				request.getSession().setAttribute("errorMessage", "Business's emailid must be valid format only.");

				dispatcher.forward(request, response);
				return;
			}

			else if (ownername == null || ownername.isEmpty()) {
				log.warn("Attempt to add Business Name with an invalid code: " + ownername);

				request.getSession().setAttribute("errorMessage", "Business's owner name must not be a proper value.");

				dispatcher.forward(request, response);
				return;
			}

			else if (address == null || address.isEmpty()) {
				log.warn("Attempt to add Business Name with an invalid code: " + address);

				request.getSession().setAttribute("errorMessage", "Business's address must be valid format only.");

				dispatcher.forward(request, response);
				return;
			}

			else if (gstno == null || gstno.isEmpty()) {
				log.warn("Attempt to add Business Name with an invalid code: " + gstno);

				request.getSession().setAttribute("errorMessage", "Business's gstno must be valid format only.");

				dispatcher.forward(request, response);
				return;
			}

			else if (contactno == null || contactno.isEmpty()) {
				log.warn("Attempt to add Business name with an invalid code: " + contactno);

				request.getSession().setAttribute("errorMessage", "Business's contact no must be a valid format only.");

				dispatcher.forward(request, response);
				return;
			}

			else if (conpernam == null || conpernam.isEmpty()) {
				log.warn("Attempt to add Business name with an invalid code: " + conpernam);

				request.getSession().setAttribute("errorMessage",
						"Business's contact person name must be a valid details.");

				dispatcher.forward(request, response);
				return;
			}

			else if (conperconno == null || conperconno.isEmpty()) {
				log.warn("Attempt to add Business name with an invalid code: " + conperconno);

				request.getSession().setAttribute("errorMessage",
						"Business Contact person's contact details must be a valid details.");

				dispatcher.forward(request, response);
				return;
			} else if (description == null || description.isEmpty()) {
				log.warn("Attempt to add Business's description with empty or null value.");
				request.getSession().setAttribute("errorMessage", "Business's description cannot be empty.");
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
						System.out.println("File extension is: " + fileExtension);
					}

					// Allow only JPG files
					if (!fileExtension.equals("jpeg")) {
						request.getSession().setAttribute("errorMessage", "Only JPEG files are allowed.");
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
					// finalFileName = username.trim() + (fileExtension.isEmpty() ? "" : "." +
					// fileExtension);

					finalFileName = pancard.trim() + ".jpeg";

					// Create base folder if not exists
					File baseDir = new File(UPLOAD_DIR);
					if (!baseDir.exists()) {
						baseDir.mkdirs();
						log.info("Created base upload directory: " + UPLOAD_DIR);
					}

					/*
					 * // Create subfolder for this staffcode File studentDir = new File(baseDir,
					 * staffcode.trim());
					 * 
					 * if (!studentDir.exists()) { studentDir.mkdirs();
					 * log.info("Created student folder: " + studentDir.getAbsolutePath()); }
					 */

					// Save file inside staffcode folder
					// File saveFile = new File(studentDir, finalFileName);
					File saveFile = new File(baseDir, finalFileName);
					absoluteFilePath = saveFile.getAbsolutePath();

					filePart.write(absoluteFilePath);
					log.info("Uploaded Business's name photo saved to: " + absoluteFilePath);

					// Set file details in StudentsBean
					vendorProfileBean.setFilename(finalFileName); // just the file name
					vendorProfileBean.setFilepath(baseDir.getAbsolutePath()); // folder path
					vendorProfileBean.setBuilogo(finalFileName);
					// store filename as photo
				} else {
					log.warn("No Business's photo uploaded for :" + pancard);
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
					
			vendorProfileBean.setBusinessname(businame);
			vendorProfileBean.setPancard(pancard);
			vendorProfileBean.setOwnername(ownername);
			vendorProfileBean.setAddress(address);
			vendorProfileBean.setGstno(gstno);
			vendorProfileBean.setContactno(contactno);
			vendorProfileBean.setContactperson(conpernam);
			vendorProfileBean.setContactPersonContactno(conperconno);
			vendorProfileBean.setEmailid(emailid);
			vendorProfileBean.setDescription(description);
			vendorProfileBean.setStatus(status);
			vendorProfileBean.setUsername(settedusername);
			VendorProfileBean createdBean = vendorProfileService.createVedorProfile(vendorProfileBean);

			// --- Process Service Response ---
			if (createdBean != null && createdBean.getVdrid() != null) {
				log.info("Successfully added Business Details: " + businame + " with ID: " + createdBean.getVdrid());
				request.getSession().setAttribute("successMessage",
						businame + " (ID: " + createdBean.getVdrid() + ") added successfully!");
				// No redirect here because you are forwarding to a JSP for display
				dispatcher.forward(request, response);
			} else {
				// This block handles cases where service doesn't throw but fails (e.g., DB
				// insertion failed silently)
				log.error("Failed to create Business Details, " + "service returned null or unpopulated bean for name: "
						+ businame);
				request.getSession().setAttribute("errorMessage",
						"Failed to add Business Details" + businame + " already exists Please try again.");
				dispatcher.forward(request, response);
			}
		} catch (IllegalArgumentException e) {
			// Catches validation errors or other specific business logic errors from the
			// service layer
			log.warn("Validation error during Business Details creation: " + e.getMessage(), e);
			request.getSession().setAttribute("errorMessage", e.getMessage());
			dispatcher.forward(request, response);
		} catch (SQLException e) { // Explicitly catch SQLException if your service might throw it
			log.error("Database error occurred while adding Business Details '" + businame + "': " + e.getMessage(), e);
			request.getSession().setAttribute("errorMessage",
					"A database error occurred. " + "Please try again later or contact support.");
			dispatcher.forward(request, response);
		} catch (Exception e) { // Catch any other unexpected runtime exceptions
			log.error("An unexpected error occurred while adding Business Details '" + businame + "': " + e.getMessage(),
					e);
			request.getSession().setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
			dispatcher.forward(request, response);
		}
	}
}