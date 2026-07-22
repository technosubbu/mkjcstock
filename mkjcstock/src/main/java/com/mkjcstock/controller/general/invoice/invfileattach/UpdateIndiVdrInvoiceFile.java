package com.mkjcstock.controller.general.invoice.invfileattach;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;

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

@WebServlet("/UpdateIndiVdrInvoiceFile")
@MultipartConfig
public class UpdateIndiVdrInvoiceFile extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(UpdateIndiVdrInvoiceFile.class);

    private static final String UPLOAD_DIR = "/opt/stockerp/invoicecopy/";
    private static final String JSP_PATH = "/WEB-INF/portal/vendrinvcview.jsp";

    // Reusable service instance (Fixes performance/resource leaks)
    private final InvoiceService service = new InvoiceService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
        HttpSession sessionObj = request.getSession(false);
        
        try {
            // ===== 1. VALIDATE PARAMETERS =====
            String invfaid = request.getParameter("uinvfaid");
            if (invfaid == null || invfaid.trim().isEmpty()) {
                request.getSession().setAttribute("errorMessage", "Refresh the page and try again");
                dispatcher.forward(request, response);
                return;
            }
            InvoiceBean invoiceBean = new InvoiceBean();
            invoiceBean.setInvfaid(invfaid);
                       
            // ===== 2. FETCH DEPT & QUOTE DETAILS =====
            List<InvoiceBean> beanValue = service.getInvoiceFileDetilwithDescription(invoiceBean);
            
            // CRITICAL FIX: Block file upload if database records are missing
            if (beanValue == null || beanValue.isEmpty() || beanValue.get(0) == null) {
                request.getSession().setAttribute("errorMessage", "Invoice Details not found so refresh and try again");
                dispatcher.forward(request, response);
                return;
            }

            InvoiceBean identityBean = beanValue.get(0);

            String getinvoiceno = identityBean.getInvoiceno();
            String oldFileName = identityBean.getFilename();

            
          
            if (getinvoiceno == null) {
                request.getSession().setAttribute("errorMessage", "Invalid Invoice reference refresh and try again.");
                dispatcher.forward(request, response);
                return;
            }
            
            // ===== 3. FILE UPLOAD =====
            Part filePart = request.getPart("file");
            if (filePart == null || filePart.getSize() == 0) {
                request.getSession().setAttribute("errorMessage", "No file selected.");
                dispatcher.forward(request, response);
                return;
            }

            String submittedFileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
            String fileExtension = "";
            int dotIndex = submittedFileName.lastIndexOf('.');
            if (dotIndex > 0) {
                fileExtension = submittedFileName.substring(dotIndex);
            }

            // Safe from NullPointerException now
            String fileName = getinvoiceno.trim() + "_" + System.currentTimeMillis() + fileExtension;
            File uploadDir = new File(UPLOAD_DIR);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            File saveFile = new File(uploadDir, fileName);
            filePart.write(saveFile.getAbsolutePath());
            log.info("File uploaded successfully: {}", saveFile.getAbsolutePath());

            // ===== 4. SAVE TO DB =====
         // ===== 4. SAVE TO DB =====
            invoiceBean.setFilename(fileName);

            try {
                boolean status = service.updateInvoiceDetails(invoiceBean);

                if (status) {

                    // Delete old file only after successful DB update
                    if (oldFileName != null && !oldFileName.trim().isEmpty()) {
                        File oldFile = new File(UPLOAD_DIR, oldFileName);

                        if (oldFile.exists()) {
                            if (oldFile.delete()) {
                                log.info("Old file deleted successfully: {}", oldFile.getAbsolutePath());
                            } else {
                                log.warn("Failed to delete old file: {}", oldFile.getAbsolutePath());
                            }
                        }
                    }

                    request.getSession().setAttribute(
                            "successMessage",
                            "Requirement file has been updated successfully!");

                } else {

                    // DB update failed, remove newly uploaded file
                    if (saveFile.exists()) {
                        if (saveFile.delete()) {
                            log.info("Rolled back uploaded file: {}", saveFile.getAbsolutePath());
                        } else {
                            log.warn("Failed to delete uploaded file after DB failure: {}", saveFile.getAbsolutePath());
                        }
                    }

                    request.getSession().setAttribute(
                            "errorMessage",
                            "Failed to update the requirement file in database.");
                }

            } catch (Exception e) {

                // Exception occurred, remove newly uploaded file
                if (saveFile.exists()) {
                    if (saveFile.delete()) {
                        log.info("Rolled back uploaded file due to exception: {}", saveFile.getAbsolutePath());
                    } else {
                        log.warn("Failed to delete uploaded file after exception: {}", saveFile.getAbsolutePath());
                    }
                }

                log.error("Unexpected error in Update Vendor's invoice Attach File servlet: ", e);
                request.getSession().setAttribute("errorMessage", "Internal server error.");
            }

            dispatcher.forward(request, response);
        } catch (Exception e) {
            log.error("Unexpected error in Vendor's invoice Attach file servlet: ", e);
            request.getSession().setAttribute("errorMessage", "Internal server error.");
        }
        dispatcher.forward(request, response);
    }
}
