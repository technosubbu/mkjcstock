package com.mkjcstock.controller.canteen;

import java.io.File;
import java.io.IOException;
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
import com.mkjcstock.bean.canteen.ItemBean;
import com.mkjcstock.service.canteen.CanteenItemTypeService;

@WebServlet("/AddCafeItemImage")
@MultipartConfig
public class AddCafeItemImage extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(AddCafeItemImage.class);
	private static final String UPLOAD_DIR = "/opt/stockerp/cafeitmimg";
	private static final String JSP_PATH = "/WEB-INF/portal/addtheitem.jsp";
	public AddCafeItemImage() {
		super();
	}
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for this URL.");
		log.warn("GET request attempted on AddCafeItemImage.");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		CanteenItemTypeService genItemService = new CanteenItemTypeService();
		ItemBean genItemBean = new ItemBean();
		RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
		HttpSession session = request.getSession();
		String canitemid = request.getParameter("canitemid");
		String finalFileName = null;
		File saveFile = null;
		try {
			// Validate Item ID
			if (canitemid == null || canitemid.trim().isEmpty()) {
				log.warn("Attempt to update Cafe Item photo with empty Item ID.");
				session.setAttribute("errorMessage", "Cafe Item ID cannot be empty.");
				dispatcher.forward(request, response);
				return;
			}
			canitemid = canitemid.trim();
			// Retrieve uploaded file
			Part filePart = request.getPart("file");
			if (filePart == null || filePart.getSize() == 0) {
				log.warn("No photo uploaded for Cafe Item ID: " + canitemid);
				session.setAttribute("errorMessage", "Please select a JPEG image.");
				dispatcher.forward(request, response);
				return;
			}
			// Retrieve original filename
			String submittedFileName = filePart.getSubmittedFileName();
			if (submittedFileName == null || submittedFileName.trim().isEmpty()) {
				log.warn("Invalid uploaded filename for Item ID: " + canitemid);
				session.setAttribute("errorMessage", "Please select a valid image.");
				dispatcher.forward(request, response);
				return;
			}
			// Validate file extension
			String fileExtension = "";
			int dotIndex = submittedFileName.lastIndexOf('.');
			if (dotIndex > 0) {
				fileExtension = submittedFileName.substring(dotIndex + 1);
			}
			if (!"jpeg".equalsIgnoreCase(fileExtension) && !"jpg".equalsIgnoreCase(fileExtension)) {
				log.warn("Invalid image format uploaded for Item ID: " + canitemid);
				session.setAttribute("errorMessage", "Only JPEG files are allowed.");
				dispatcher.forward(request, response);
				return;
			}
			// Generate unique filename
			finalFileName = System.currentTimeMillis() + ".jpeg";
			// Create upload directory
			File baseDir = new File(UPLOAD_DIR);
			if (!baseDir.exists() && !baseDir.mkdirs()) {
				log.error("Unable to create upload directory: " + UPLOAD_DIR);
				session.setAttribute("errorMessage", "Unable to create image upload directory.");
				dispatcher.forward(request, response);
				return;
			}
			// Save uploaded image
			saveFile = new File(baseDir, finalFileName);
			filePart.write(saveFile.getAbsolutePath());
			log.info("Cafe Item image uploaded successfully: " + saveFile.getAbsolutePath());
			// Set ItemBean details
			genItemBean.setItemid(canitemid);
			genItemBean.setFilename(finalFileName);
			genItemBean.setFilepath(baseDir.getAbsolutePath());
			genItemBean.setPhoto(finalFileName);
			// Call service layer
			boolean updateResult = genItemService.updateCafeItemPhoto(genItemBean);
			// Process service response
			if (updateResult) {
				log.info("Successfully updated Cafe Item photo for Item ID: " + canitemid);
				session.setAttribute("successMessage",
						"Cafe Item photo updated successfully for Item ID: " + canitemid);
			} else {
				log.warn("Failed to update Cafe Item photo for Item ID: " + canitemid);
				// Delete uploaded file if database update fails
				if (saveFile.exists() && saveFile.delete()) {
					log.info("Removed unused uploaded image: " + finalFileName);
				}
				session.setAttribute("errorMessage", "Failed to update Cafe Item photo. Item ID: " + canitemid
						+ " was not found or could not be updated.");
			}
			dispatcher.forward(request, response);
		} catch (IllegalArgumentException e) {
			log.warn("Validation error while updating Cafe Item photo for Item ID: " + canitemid, e);
			session.setAttribute("errorMessage", e.getMessage());
			dispatcher.forward(request, response);
		} catch (ServletException e) {
			log.error("Servlet error while uploading Cafe Item photo for Item ID: " + canitemid, e);
			session.setAttribute("errorMessage", "Failed to upload image due to a server error.");
			dispatcher.forward(request, response);
		} catch (IOException e) {
			log.error("File upload error for Cafe Item ID: " + canitemid, e);
			session.setAttribute("errorMessage", "Failed to upload image. Please try again.");
			dispatcher.forward(request, response);
		} catch (Exception e) {
			log.error("Unexpected error while updating Cafe Item photo for Item ID: " + canitemid, e);
			session.setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
			dispatcher.forward(request, response);
		}
	}
}