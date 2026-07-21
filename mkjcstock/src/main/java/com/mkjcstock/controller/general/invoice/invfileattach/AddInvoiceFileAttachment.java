package com.mkjcstock.controller.general.invoice.invfileattach;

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

import com.mkjcstock.bean.invoice.InvoiceBean;
import com.mkjcstock.service.invoice.InvoiceService;

@WebServlet("/AddInvoiceFileAttachment")
@MultipartConfig
public class AddInvoiceFileAttachment extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final Logger log = LogManager.getLogger(AddInvoiceFileAttachment.class);

	private static final String UPLOAD_DIR = "/opt/stockerp/invoicecopy/";
	private static final String JSP_PATH = "/WEB-INF/portal/vdrinvoiceupload.jsp";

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
			String vdrid = request.getParameter("vdrid");
			String invno=request.getParameter("invno");
			
			if (acadid == null || acadid.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Academic Year Missing.");
				dispatcher.forward(request, response);
				return;
			}
			if (depid == null || depid.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Department Missing.");
				dispatcher.forward(request, response);
				return;
			}
			if (qureid == null || qureid.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Quotation Number Missing");
				dispatcher.forward(request, response);
				return;
			}
			if (vdrid == null || vdrid.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Vendor missing");
				dispatcher.forward(request, response);
				return;
			}
			if (invno == null || invno.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Invoice Number missing");
				dispatcher.forward(request, response);
				return;
			}
			Part filePart = request.getPart("file");
			if (filePart == null || filePart.getSize() == 0) {
				request.getSession().setAttribute("errorMessage", "Please attach Invoice file.");
				dispatcher.forward(request, response);
				return;
			}
			String submittedFileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
			String extension = "";
			int index = submittedFileName.lastIndexOf(".");
			if (index > 0) {
				extension = submittedFileName.substring(index);
			}
			String fileName = invno + "_" + System.currentTimeMillis() + extension;
			File uploadFolder = new File(UPLOAD_DIR);
			if (!uploadFolder.exists()) {
				uploadFolder.mkdirs();
			}

			File saveFile = new File(uploadFolder, fileName);
			filePart.write(saveFile.getAbsolutePath());
			log.info("File uploaded : " + saveFile.getAbsolutePath());
			InvoiceBean bean = new InvoiceBean();
			bean.setAcadid(acadid);
			bean.setDepid(depid);
			bean.setQureid(qureid);
			bean.setVdrid(vdrid);
			bean.setFilename(fileName);
			bean.setInvoiceno(invno);
			bean.setFilepath(saveFile.getAbsolutePath());
			bean.setUsername(username);
			bean.setStatus("active");
			InvoiceService service = new InvoiceService();
			InvoiceBean result = service.createInvoiceDetails(bean);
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