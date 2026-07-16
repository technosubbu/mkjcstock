package com.mkjcstock.export.download.accounts.quotationrequirement;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URLDecoder;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/QuotationRequirementFileDelivery")
public class QuotationRequirementFileDelivery extends HttpServlet {

	private static final long serialVersionUID = 1L;

	// private static final String UPLOAD_DIR =
	// "/opt/stockerp/quotationrequirement/";

	private static final String PDF_BASE_DIRECTORY = File.separator + "opt" + File.separator + "stockerp"
			+ File.separator + "quotationrequirement";

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		String requestedFileName = request.getParameter("file");
		String depcode = request.getParameter("depcode");

		System.out.println(
				"depcode " + depcode + " filename " + requestedFileName + " requested file name " + requestedFileName);
		if (depcode == null || depcode.isEmpty() || requestedFileName == null || requestedFileName.isEmpty()
				|| depcode.contains("..") || requestedFileName.contains("..")
				|| !requestedFileName.toLowerCase().endsWith(".pdf")) {

			response.sendError(HttpServletResponse.SC_BAD_REQUEST);
			return;
		}
		if (requestedFileName != null) {
			requestedFileName = URLDecoder.decode(requestedFileName, "UTF-8");
		}

		// Security validation
		if (requestedFileName == null || requestedFileName.isEmpty() || requestedFileName == null
				|| requestedFileName.isEmpty() || depcode.contains("..") || requestedFileName.contains("..")
				|| !requestedFileName.toLowerCase().endsWith(".pdf")) {

			response.sendError(HttpServletResponse.SC_BAD_REQUEST);
			return;
		}

		// Use rollno folder if applicable
		File pdfFile = new File(PDF_BASE_DIRECTORY + File.separator +depcode+File.separator+ requestedFileName);

		if (!pdfFile.exists() || !pdfFile.isFile()) {
			/*
			 * System.out.println("PDF Path: " + pdfFile.getAbsolutePath());
			 * System.out.println("Exists: " + pdfFile.exists());
			 * System.out.println("Is File: " + pdfFile.isFile());
			 */
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

		// THIS IS THE KEY FIX
		response.reset(); // VERY IMPORTANT
		response.setBufferSize(8192);
		response.setContentType("application/pdf");
		response.setContentLengthLong(pdfFile.length());

		response.setHeader("Content-Disposition", "inline; filename=\"" + pdfFile.getName() + "\"");

		// Stream PDF
		try (BufferedInputStream in = new BufferedInputStream(new FileInputStream(pdfFile));
				BufferedOutputStream out = new BufferedOutputStream(response.getOutputStream())) {

			byte[] buffer = new byte[8192];
			int bytesRead;
			while ((bytesRead = in.read(buffer)) != -1) {
				out.write(buffer, 0, bytesRead);
			}
		}
	}
}
