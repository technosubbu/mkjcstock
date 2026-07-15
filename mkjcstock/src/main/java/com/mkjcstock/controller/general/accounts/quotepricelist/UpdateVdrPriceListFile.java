package com.mkjcstock.controller.general.accounts.quotepricelist;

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

import com.mkjcstock.bean.pricelist.plcomparison.PLComparisonBean;
import com.mkjcstock.service.pricelistcomparison.QuotePriceListComparisonService;

@WebServlet("/UpdateVdrPriceListFile")
@MultipartConfig
public class UpdateVdrPriceListFile extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(UpdateVdrPriceListFile.class);

    private static final String UPLOAD_DIR = "/opt/stockerp/quotepricelist/";
    private static final String JSP_PATH = "/WEB-INF/portal/quotepricelistupload.jsp";

    // Reusable service instance (Fixes performance/resource leaks)
    private final QuotePriceListComparisonService service = new QuotePriceListComparisonService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
        HttpSession sessionObj = request.getSession(false);
        
        try {
            // ===== 1. VALIDATE PARAMETERS =====
            String qplfid = request.getParameter("uqplfid");
            if (qplfid == null || qplfid.trim().isEmpty()) {
                request.getSession().setAttribute("errorMessage", "Refresh the page and try again");
                dispatcher.forward(request, response);
                return;
            }
    
            PLComparisonBean quoteBean = new PLComparisonBean();
            quoteBean.setQplfid(qplfid);
                       
            // ===== 2. FETCH DEPT & QUOTE DETAILS =====
            List<PLComparisonBean> beanValue = service.getPriceListbasedFileAttachment(quoteBean);
            
            // CRITICAL FIX: Block file upload if database records are missing
            if (beanValue == null || beanValue.isEmpty() || beanValue.get(0) == null) {
                request.getSession().setAttribute("errorMessage", "Quotation Details not found so refresh and try again");
                dispatcher.forward(request, response);
                return;
            }

            PLComparisonBean identityBean = beanValue.get(0);
            String qureid = identityBean.getQureid();
          
            if (qureid == null) {
                request.getSession().setAttribute("errorMessage", "Invalid quotation reference refresh and try again.");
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
            String fileName = qureid.trim() + "_" + System.currentTimeMillis() + fileExtension;
            File uploadDir = new File(UPLOAD_DIR);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            File saveFile = new File(uploadDir, fileName);
            filePart.write(saveFile.getAbsolutePath());
            log.info("File uploaded successfully: {}", saveFile.getAbsolutePath());

            // ===== 4. SAVE TO DB =====
            quoteBean.setFilename(fileName);
            try {
                boolean status = service.updateQuotePricelistFileAttachmentDetails(quoteBean);

                if (status) {
                    request.getSession().setAttribute("successMessage",
                            "Requirement file has been updated successfully!");
                } else {
                    request.getSession().setAttribute("errorMessage",
                            "Failed to update the requirement file in database.");
                }

            } catch (Exception e) {
                log.error("Unexpected error in UpdateQuoteAttachFile servlet: ", e);
                request.getSession().setAttribute("errorMessage", "Internal server error.");
            }

            dispatcher.forward(request, response);

        } catch (Exception e) {
            log.error("Unexpected error in UpdateQuoteAttachFile servlet: ", e);
            request.getSession().setAttribute("errorMessage", "Internal server error.");
        }
        dispatcher.forward(request, response);
    }
}
