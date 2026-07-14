package com.mkjcstock.controller.general.accounts.quotepricelist;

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
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.pricelist.plcomparison.PLComparisonBean;
import com.mkjcstock.service.pricelistcomparison.QuotePriceListComparisonService;

@WebServlet("/AddQuotationPriceListAttachment")
@MultipartConfig
public class AddQuotationPriceListAttachment extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final Logger log = LogManager.getLogger(AddQuotationPriceListAttachment.class);

	private static final String UPLOAD_DIR = "/opt/stockerp/quotepricelist/";
	private static final String JSP_PATH = "/WEB-INF/portal/quotepricelistupload.jsp";

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);

		HttpSession session = request.getSession(false);

		String username = "unknown";

		if (session != null && session.getAttribute("username") != null) {
			username = (String) session.getAttribute("username");
		}

		try {

			String acadid = request.getParameter("acadid");
			String depid = request.getParameter("depid");
			String qureid = request.getParameter("qureid");
			String qplid = request.getParameter("qplid");

			if (qureid == null || qureid.trim().isEmpty()) {

				request.getSession().setAttribute("errorMessage", "Quotation reference missing.");

				dispatcher.forward(request, response);
				return;
			}

			if (qplid == null || qplid.trim().isEmpty()) {

				request.getSession().setAttribute("errorMessage", "Refresh and try again.");

				dispatcher.forward(request, response);
				return;
			}

			Part filePart = request.getPart("file");

			if (filePart == null || filePart.getSize() == 0) {

				request.getSession().setAttribute("errorMessage", "Please attach quotation file.");

				dispatcher.forward(request, response);
				return;
			}
			String submittedFileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

			String extension = "";

			int index = submittedFileName.lastIndexOf(".");
			if (index > 0) {
				extension = submittedFileName.substring(index);
			}

			String fileName = qureid + "_" + System.currentTimeMillis() + extension;

			File uploadFolder = new File(UPLOAD_DIR);

			if (!uploadFolder.exists()) {
				uploadFolder.mkdirs();
			}

			File saveFile = new File(uploadFolder, fileName);

			filePart.write(saveFile.getAbsolutePath());

			log.info("File uploaded : " + saveFile.getAbsolutePath());

			PLComparisonBean bean = new PLComparisonBean();

			bean.setAcadid(acadid);

			bean.setDepid(depid);

			bean.setQureid(qureid);

			bean.setQplid(qplid);

			bean.setFilename(fileName);

			bean.setFilepath(saveFile.getAbsolutePath());

			bean.setUsername(username);

			bean.setStatus("submitted");

			QuotePriceListComparisonService service = new QuotePriceListComparisonService();

			PLComparisonBean result = service.createPLComFileAttach(bean);

			if (result == null) {

			    request.getSession().setAttribute(
			            "errorMessage",
			            "Quotation price list already exists or could not be saved.");

			    dispatcher.forward(request, response);
			    return;
			}
		

			request.getSession().setAttribute(
			        "successMessage",
			        "Price list submitted successfully.");

			dispatcher.forward(request, response);

		} catch (IllegalArgumentException e) {
			
			log.warn("Argument Missing on price list data entered: " + e.getMessage(), e);
			request.getSession().setAttribute("errorMessage", e.getMessage());
			dispatcher.forward(request, response);
		} catch (Exception e) { // Catch any other unexpected runtime exceptions
			log.error(
					"An unexpected error occurred while adding vendor price list " + e.getMessage(),
					e);
			request.getSession().setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
			dispatcher.forward(request, response);
		}

	}

}