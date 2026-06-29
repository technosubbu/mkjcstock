package com.mkjcstock.controller.general.accounts.quotationregister;

import java.io.File;
import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.stocksettings.departments.DepartmentSettingsBean;
import com.mkjcstock.service.general.stocksettings.departments.DepartmentSettingsService;
import com.mkjcstock.service.quotation.quotationregister.QuotationRegisterService;

@WebServlet("/DeleteQuotationFile")
public class DeleteQuotationFile extends HttpServlet {

    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(DeleteQuotationFile.class);

    private static final String UPLOAD_DIR = "/opt/stockerp/quotationrequirement/";
    private static final String JSP_PATH = "/WEB-INF/portal/quotationregister.jsp";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
        DepartmentSettingsService depService = new DepartmentSettingsService();
        QuotationRegisterService service = new QuotationRegisterService();

        try {
            // ===== GET PARAMETERS =====
            String qureid = request.getParameter("qureid"); // Primary key to update DB
            String depid = request.getParameter("depid");   // To locate the correct directory
            String filename = request.getParameter("filename"); // The specific file to delete

            if (filename == null || filename.trim().isEmpty() || depid == null || depid.trim().isEmpty()) {
                request.getSession().setAttribute("errorMessage", "Missing required information to delete the file.");
                dispatcher.forward(request, response);
                return;
            }

            // 1. Get Dep code details to reconstruct the folder path
            List<DepartmentSettingsBean> beanValue = depService.getDepartmentNameDetail(depid);
            String depcode = null;
            if (beanValue != null && !beanValue.isEmpty()) {
                depcode = beanValue.get(0).getDepcode();
            }

            if (depcode == null) {
                request.getSession().setAttribute("errorMessage", "Department code not found.");
                dispatcher.forward(request, response);
                return;
            }

            // 2. Locate and Delete the File from Disk
            File fileToDelete = new File(UPLOAD_DIR + depcode + File.separator + filename);
            boolean isDeleted = false;

            if (fileToDelete.exists()) {
                isDeleted = fileToDelete.delete();
                if (isDeleted) {
                    log.info("File deleted successfully from disk: " + fileToDelete.getAbsolutePath());
                } else {
                    log.error("Failed to delete file from disk: " + fileToDelete.getAbsolutePath());
                }
            } else {
                log.warn("File not found on disk, proceeding to update database anyway: " + fileToDelete.getAbsolutePath());
                isDeleted = true; // Set to true if it's already missing to allow DB cleanup
            }

            // 3. Update DB tracking if disk deletion was successful
            if (isDeleted) {
                // Assuming your service has a method to remove the filename from the record
                boolean dbUpdated = service.deleteQuotationFileRecord(qureid); 

                if (dbUpdated) {
                    request.getSession().setAttribute("successMessage", "File deleted successfully!");
                } else {
                    request.getSession().setAttribute("errorMessage", "File deleted from disk, but failed to update database.");
                }
            } else {
                request.getSession().setAttribute("errorMessage", "Failed to delete the physical file from the server.");
            }

            dispatcher.forward(request, response);

        } catch (Exception e) {
            log.error("Unexpected error during file deletion:", e);
            request.getSession().setAttribute("errorMessage", "Internal server error during deletion.");
            dispatcher.forward(request, response);
        }
    }
}