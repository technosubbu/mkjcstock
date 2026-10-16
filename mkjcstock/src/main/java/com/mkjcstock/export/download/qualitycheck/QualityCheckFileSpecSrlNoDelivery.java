package com.mkjcstock.export.download.qualitycheck;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URLDecoder;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.service.qualitychecking.QualityCheckService;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/QualityCheckFileSpecSrlNoDelivery")
public class QualityCheckFileSpecSrlNoDelivery extends HttpServlet {
	private static final Logger log = LogManager.getLogger(QualityCheckFileSpecSrlNoDelivery.class);
	private static final long serialVersionUID = 1L;
	String requestedFileName;
	private static final String PDF_BASE_DIRECTORY = File.separator + "opt" + File.separator + "stockerp"
			+ File.separator + "genitemqcimgs";
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
		QualityCheckService qcservice=new QualityCheckService();
		String qcidvalue=request.getParameter("getfqcidspecsrlnovalue");
		System.out.println("The getted value is "+qcidvalue);
		try {
			requestedFileName = qcservice.getGenItemDefectSpecSerialNoFilename(qcidvalue);
		if (requestedFileName == null || requestedFileName.isEmpty()
				|| requestedFileName.contains("..")
				|| !requestedFileName.toLowerCase().endsWith(".pdf")) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST);
			return;
		}
		if (requestedFileName != null) {
			requestedFileName = URLDecoder.decode(requestedFileName, "UTF-8");
		}
		// Security validation
		if (requestedFileName == null || requestedFileName.isEmpty() || requestedFileName == null
				|| requestedFileName.isEmpty() || requestedFileName.contains("..")
				|| !requestedFileName.toLowerCase().endsWith(".pdf")) {

			response.sendError(HttpServletResponse.SC_BAD_REQUEST);
			return;
		}
		} catch (Exception e) {
			log.error("Error download the defect product details", e);
		}
		// Use rollno folder if applicable
		File pdfFile = new File(PDF_BASE_DIRECTORY + File.separator + requestedFileName);
		if (!pdfFile.exists() || !pdfFile.isFile()) {
			System.out.println("PDF Path: " + pdfFile.getAbsolutePath());
			System.out.println("Exists: " + pdfFile.exists());
			System.out.println("Is File: " + pdfFile.isFile());
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}
		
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
