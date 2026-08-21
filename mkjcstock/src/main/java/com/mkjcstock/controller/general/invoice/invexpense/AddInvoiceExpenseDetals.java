package com.mkjcstock.controller.general.invoice.invexpense;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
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

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import com.mkjcstock.bean.general.accounts.settings.IncomExpendSettingsBean;
import com.mkjcstock.service.general.accounts.settings.IncExpenSettngsService;

@WebServlet("/AddInvoiceExpenseDetals")
@MultipartConfig(fileSizeThreshold = 1024 * 1024, // 1 MB
		maxFileSize = 10 * 1024 * 1024, // 10 MB
		maxRequestSize = 20 * 1024 * 1024 // 20 MB
)
public class AddInvoiceExpenseDetals extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final Logger log = LogManager.getLogger(AddInvoiceExpenseDetals.class);

	private static final String UPLOAD_DIR = "/opt/stockerp/invoiceexpenses/";

	private static final String TEMP_DIR = "/opt/stockerp/invoiceexpenses/temp/";

	private static final String JSP_PATH = "/WEB-INF/portal/enterexpenditureterms.jsp";

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);

		HttpSession session = request.getSession();

		String username = "unknown";

		if (session != null && session.getAttribute("username") != null) {

			username = String.valueOf(session.getAttribute("username"));
		}

		File tempFile = null;

		try {

			// =========================================================
			// 1. GET JSON DATA FROM MULTIPART REQUEST
			// =========================================================

			Part dataPart = request.getPart("data");

			if (dataPart == null) {

				log.error("JSON data part 'data' was not received.");

				session.setAttribute("errorMessage", "Invalid request. Data was not received.");

				dispatcher.forward(request, response);
				return;
			}

			String jsonString = new String(dataPart.getInputStream().readAllBytes(),
					java.nio.charset.StandardCharsets.UTF_8);

			log.debug("Received JSON: {}", jsonString);

			Gson gson = new Gson();

			JsonObject dataObject;

			try {

				dataObject = gson.fromJson(jsonString, JsonObject.class);

			} catch (Exception e) {

				log.error("Invalid JSON received: {}", e.getMessage(), e);

				session.setAttribute("errorMessage", "Invalid JSON payload received.");

				dispatcher.forward(request, response);
				return;
			}

			if (dataObject == null) {

				session.setAttribute("errorMessage", "Invalid payload request received.");

				dispatcher.forward(request, response);
				return;
			}

			// =========================================================
			// 2. READ JSON VALUES SAFELY
			// =========================================================

			String acadid = getJsonValue(dataObject, "acadid");

			String depid = getJsonValue(dataObject, "depid");

			String qureid = getJsonValue(dataObject, "qureid");

			String expensecate = getJsonValue(dataObject, "inexid");
			String selexcategory = getJsonValue(dataObject, "selexcategory");
			String exvehicletype = getJsonValue(dataObject, "exvehicletype");
			String exunit = getJsonValue(dataObject, "exunit");
			String exquantity = getJsonValue(dataObject, "exquantity");
			String exweight = getJsonValue(dataObject, "exweight");
			String exgst = getJsonValue(dataObject, "exgst");
			String exgrandtotamt = getJsonValue(dataObject, "exgrandtotamt");
			String description = getJsonValue(dataObject, "description");
			String status = getJsonValue(dataObject, "accsetstatus");

			// =========================================================
			// 3. VALIDATION
			// =========================================================

			if (isEmpty(acadid)) {
				session.setAttribute("errorMessage", "Select appropriate Academic Year.");
				dispatcher.forward(request, response);
				return;
			}
			if (isEmpty(depid)) {
				session.setAttribute("errorMessage", "Select appropriate Department.");
				dispatcher.forward(request, response);
				return;
			}

			if (isEmpty(qureid)) {

				session.setAttribute("errorMessage", "Select appropriate Quotation.");

				dispatcher.forward(request, response);
				return;
			}

			if (isEmpty(expensecate)) {
				session.setAttribute("errorMessage", "Select appropriate Expense Category.");
				dispatcher.forward(request, response);
				return;
			}
			if (isEmpty(selexcategory)) {
				session.setAttribute("errorMessage", "Empty category values or refresh and try again.");
				dispatcher.forward(request, response);
				return;
			}
			if (isEmpty(exvehicletype)) {
				session.setAttribute("errorMessage", "Enter appropriate vehicle type");
				dispatcher.forward(request, response);
				return;
			}
			if (isEmpty(exunit)) {
				session.setAttribute("errorMessage", "Enter appropriate expense unit");
				dispatcher.forward(request, response);
				return;
			}
			if (isEmpty(exquantity)) {
				session.setAttribute("errorMessage", "Enter appropriate expense quantity");
				dispatcher.forward(request, response);
				return;
			}
			if (isEmpty(exweight)) {
				session.setAttribute("errorMessage", "Enter appropriate expense weight");
				dispatcher.forward(request, response);
				return;
			}
			if (isEmpty(exgst)) {
				session.setAttribute("errorMessage", "Enter appropriate expense gst");
				dispatcher.forward(request, response);
				return;
			}
			if (isEmpty(exgrandtotamt)) {
				session.setAttribute("errorMessage", "Enter appropriate expense grand total amount");
				dispatcher.forward(request, response);
				return;
			}
			if (isEmpty(description)) {
				session.setAttribute("errorMessage", "Enter the proper description.");
				dispatcher.forward(request, response);
				return;
			}
			if (isEmpty(status)) {
				session.setAttribute("errorMessage", "Refresh and try again.");
				dispatcher.forward(request, response);
				return;
			}
			// =========================================================
			// 4. GET FILE
			// =========================================================

			Part filePart = request.getPart("file");
			if (filePart == null || filePart.getSize() == 0) {
				session.setAttribute("errorMessage", "No file selected.");
				dispatcher.forward(request, response);
				return;
			}
			// =========================================================
			// GET ORIGINAL FILE NAME
			// =========================================================
			String submittedFileName = filePart.getSubmittedFileName();
			if (submittedFileName == null || submittedFileName.trim().isEmpty()) {
				session.setAttribute("errorMessage", "Invalid file name.");
				dispatcher.forward(request, response);
				return;
			}
			submittedFileName = Paths.get(submittedFileName).getFileName().toString();
			// =========================================================
			// GET FILE EXTENSION
			// =========================================================
			String fileExtension = "";
			int dotIndex = submittedFileName.lastIndexOf('.');
			if (dotIndex > 0) {
				fileExtension = submittedFileName.substring(dotIndex);
			}
			// =========================================================
			// OLD FILE NAME FORMAT
			// =========================================================
			String fileName = expensecate.trim() + "_" + System.currentTimeMillis() + fileExtension;
			log.info("Generated file name: {}", fileName);

			// =========================================================
			// 8. CREATE TEMP DIRECTORY
			// =========================================================

			File tempDirectory = new File(TEMP_DIR);
			if (!tempDirectory.exists()) {
				if (!tempDirectory.mkdirs()) {
					throw new IOException("Unable to create temporary upload directory: " + TEMP_DIR);
				}
			}

			// =========================================================
			// 9. SAVE FILE TEMPORARILY
			// =========================================================

			tempFile = File.createTempFile(expensecate + "_"+ System.currentTimeMillis(), fileExtension, tempDirectory);
			filePart.write(tempFile.getAbsolutePath());
			log.info("File temporarily stored at: {}", tempFile.getAbsolutePath());

			// =========================================================
			// 10. CREATE BEAN
			// =========================================================

			IncomExpendSettingsBean bean = new IncomExpendSettingsBean();

			bean.setAcadid(acadid);
			bean.setDepid(depid);
			bean.setQureid(qureid);
			bean.setInexid(expensecate);
			bean.setExpensecategory(selexcategory);
			bean.setVehicletype(exvehicletype);
			bean.setUnit(exunit);
			bean.setQuantity(exquantity);
			bean.setWeight(exweight);
			bean.setGst(exgst);
			bean.setGrandtotalamount(exgrandtotamt);
			bean.setDescription(description);
			bean.setStatus(status);
			bean.setUsername(username);

			// Store the FINAL filename in bean
			bean.setFilename(fileName);

			// =========================================================
			// 11. CALL SERVICE / DATABASE
			// =========================================================

			IncExpenSettngsService vdrInvService = new IncExpenSettngsService();

			IncomExpendSettingsBean invoiceBean = vdrInvService.addInvoiceExpenseDetails(bean);

			// =========================================================
			// 12. CHECK DATABASE CONFIRMATION
			// =========================================================

			if (invoiceBean != null && invoiceBean.getInvexid() != null && !invoiceBean.getInvexid().trim().isEmpty()) {

				log.info("Database confirmation received. Invoice Expense ID: {}", invoiceBean.getInvexid());

				// =====================================================
				// 13. DATABASE SUCCESS
				// NOW STORE FILE IN FINAL LOCATION
				// =====================================================

				// File uploadDir = new File(UPLOAD_DIR + File.separator + expensecate);
				File uploadDir = new File(UPLOAD_DIR);
				if (!uploadDir.exists()) {
					if (!uploadDir.mkdirs()) {
						log.error("Unable to create final upload directory: {}", uploadDir.getAbsolutePath());

						// Database already succeeded.
						// Delete temporary file.
						deleteFile(tempFile);

						session.setAttribute("errorMessage",
								"Expense was saved, but file directory could not be created.");

						dispatcher.forward(request, response);

						return;
					}
				}

				// =====================================================
				// 14. FINAL FILE LOCATION
				// =====================================================

				File finalFile = new File(uploadDir, fileName);

				Path source = tempFile.toPath();

				Path destination = finalFile.toPath();

				// =====================================================
				// 15. MOVE TEMP FILE TO FINAL LOCATION
				// =====================================================

				Files.move(source, destination, StandardCopyOption.REPLACE_EXISTING);

				log.info("File successfully stored at final location: {}", finalFile.getAbsolutePath());

				// =====================================================
				// 16. SUCCESS MESSAGE
				// =====================================================

				session.setAttribute("successMessage", "Expense " + invoiceBean.getInvexid() + " added successfully!");

				dispatcher.forward(request, response);

			} else {

				// =====================================================
				// 17. DATABASE FAILED
				// DELETE TEMPORARY FILE
				// =====================================================

				log.error("Database insertion failed. Service returned null or invalid invoiceBean.");

				deleteFile(tempFile);

				session.setAttribute("errorMessage", "Failed to add expense. It may already exist. Please try again.");

				dispatcher.forward(request, response);
			}

		} catch (IllegalArgumentException e) {

			// =========================================================
			// BUSINESS / VALIDATION ERROR
			// =========================================================

			log.warn("Validation error while adding invoice expense: {}", e.getMessage(), e);

			deleteFile(tempFile);

			session.setAttribute("errorMessage", e.getMessage());

			dispatcher.forward(request, response);

		} catch (SQLException e) {

			// =========================================================
			// DATABASE ERROR
			// =========================================================

			log.error("Database error while adding invoice expense: {}", e.getMessage(), e);

			deleteFile(tempFile);

			session.setAttribute("errorMessage",
					"A database error occurred. Please try again later or contact support.");

			dispatcher.forward(request, response);

		} catch (ServletException e) {

			// =========================================================
			// MULTIPART / SERVLET ERROR
			// =========================================================

			log.error("Servlet error while processing invoice expense: {}", e.getMessage(), e);

			deleteFile(tempFile);

			session.setAttribute("errorMessage", "Unable to process the uploaded file.");

			dispatcher.forward(request, response);

		} catch (Exception e) {

			// =========================================================
			// UNEXPECTED ERROR
			// =========================================================

			log.error("Unexpected error while adding invoice expense: {}", e.getMessage(), e);

			deleteFile(tempFile);

			session.setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");

			dispatcher.forward(request, response);
		}
	}

	// =============================================================
	// GET JSON VALUE SAFELY
	// =============================================================

	private String getJsonValue(JsonObject object, String key) {

		if (object == null || !object.has(key) || object.get(key).isJsonNull()) {

			return "";
		}

		return object.get(key).getAsString().trim();
	}

	// =============================================================
	// CHECK EMPTY / NULL STRING
	// =============================================================

	private boolean isEmpty(String value) {

		return value == null || value.trim().isEmpty() || "null".equalsIgnoreCase(value.trim());
	}

	// =============================================================
	// DELETE TEMPORARY FILE
	// =============================================================

	private void deleteFile(File file) {

		if (file == null) {
			return;
		}

		try {

			if (file.exists()) {
				boolean deleted = file.delete();
				if (deleted) {
					log.info("Temporary file deleted: {}", file.getAbsolutePath());
				} else {
					log.warn("Unable to delete temporary file: {}", file.getAbsolutePath());
				}
			}
		} catch (Exception e) {

			log.error("Error deleting temporary file: {}", file.getAbsolutePath(), e);
		}
	}
}