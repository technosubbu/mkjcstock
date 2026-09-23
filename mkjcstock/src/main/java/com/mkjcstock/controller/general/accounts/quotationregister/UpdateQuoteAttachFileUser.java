package com.mkjcstock.controller.general.accounts.quotationregister;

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

import com.mkjcstock.bean.quotation.register.QuotationRegisterBean;
import com.mkjcstock.service.quotation.quotationregister.QuotationRegisterService;

@WebServlet("/UpdateQuoteAttachFileUser")
@MultipartConfig
public class UpdateQuoteAttachFileUser extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(UpdateQuoteAttachFileUser.class);

    private static final String UPLOAD_DIR = "/opt/stockerp/quotationrequirement/";
    private static final String JSP_PATH = "/WEB-INF/portal/quotationregisteruser.jsp";

    // Reusable service instance (Fixes performance/resource leaks)
    private final QuotationRegisterService service = new QuotationRegisterService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
        HttpSession sessionObj = request.getSession(false);
        
        try {
            // ===== 1. VALIDATE PARAMETERS =====
            String qureid = request.getParameter("qureid");
            if (qureid == null || qureid.trim().isEmpty()) {
                request.getSession().setAttribute("errorMessage", "Refresh the page and try again");
                dispatcher.forward(request, response);
                return;
            }
    
            QuotationRegisterBean quoteBean = new QuotationRegisterBean();
            quoteBean.setQureid(qureid);
                       
            // ===== 2. FETCH DEPT & QUOTE DETAILS =====
            List<QuotationRegisterBean> beanValue = service.getAllQuotationNumberlist(quoteBean);
            
            // CRITICAL FIX: Block file upload if database records are missing
            if (beanValue == null || beanValue.isEmpty() || beanValue.get(0) == null) {
                request.getSession().setAttribute("errorMessage", "Requirement details not found.");
                dispatcher.forward(request, response);
                return;
            }

            QuotationRegisterBean identityBean = beanValue.get(0);
            String depcode = identityBean.getDepcode();
            String quotationNo = identityBean.getQuotationno();
            System.out.println("depcode "+depcode+" quotationNo "+quotationNo);
            // Additional safety validation
            if (depcode == null || quotationNo == null) {
                request.getSession().setAttribute("errorMessage", "Invalid department or Requirement reference.");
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
            String fileName = quotationNo.trim() + "_" + System.currentTimeMillis() + fileExtension;
            File uploadDir = new File(UPLOAD_DIR + depcode.trim());
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            File saveFile = new File(uploadDir, fileName);
            filePart.write(saveFile.getAbsolutePath());
            log.info("File uploaded successfully: {}", saveFile.getAbsolutePath());

            // ===== 4. SAVE TO DB =====
            quoteBean.setFilename(fileName);
            QuotationRegisterBean result = service.updateQuotationAttachment(quoteBean);
            
            if (result != null && result.getQureid() != null) {
                request.getSession().setAttribute("successMessage", "Requirement file has been updated successfully!");
            } else {
                request.getSession().setAttribute("errorMessage", "Failed to update the requirement file in database.");
            }

        } catch (Exception e) {
            log.error("Unexpected error in UpdateQuoteAttachFile servlet: ", e);
            request.getSession().setAttribute("errorMessage", "Internal server error.");
        }
        dispatcher.forward(request, response);
    }
}
