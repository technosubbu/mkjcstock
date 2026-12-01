package com.mkjcstock.controller.general.invoice.invfileattach;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.bean.invoice.InvoiceBean;
import com.mkjcstock.service.invoice.InvoiceService;

@WebServlet("/DeleteCanteenIndiVdrInvoiceFile")
@MultipartConfig
public class DeleteCanteenIndiVdrInvoiceFile extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(DeleteCanteenIndiVdrInvoiceFile.class);
    private static final String UPLOAD_DIR = "/opt/stockerp/invoicecopy/";
    private static final String JSP_PATH = "/WEB-INF/portal/canteenvendrinvcview.jsp";
    private final InvoiceService service = new InvoiceService();
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);

        try {

            // ===============================
            // 1. Validate Request Parameter
            // ===============================
            String invfaid = request.getParameter("dinvfaid");

            if (invfaid == null || invfaid.trim().isEmpty()) {
                request.getSession().setAttribute("errorMessage",
                        "Refresh the page and try again.");
                dispatcher.forward(request, response);
                return;
            }

            InvoiceBean invoiceBean = new InvoiceBean();
            invoiceBean.setInvfaid(invfaid);

            // ===============================
            // 2. Fetch Existing File Details
            // ===============================
            List<InvoiceBean> beanValue = service.getInvoiceFileDetilwithDescription(invoiceBean);

            if (beanValue == null || beanValue.isEmpty() || beanValue.get(0) == null) {
                request.getSession().setAttribute("errorMessage",
                        "Invoice details not found. Please refresh and try again.");
                dispatcher.forward(request, response);
                return;
            }

            InvoiceBean identityBean = beanValue.get(0);
            String oldFileName = identityBean.getFilename();

            log.info("File name from DB : {}", oldFileName);

            invoiceBean.setFilename(oldFileName);

            // ===============================
            // 3. Update Database
            // ===============================
            boolean status = service.updateNullInvoiceDetails(invoiceBean);
            if (status) {
                // ===============================
                // 4. Delete Physical File
                // ===============================
                if (oldFileName != null && !oldFileName.trim().isEmpty()) {

                    Path filePath = Paths.get(UPLOAD_DIR, oldFileName);

                    log.info("Deleting file : {}", filePath.toAbsolutePath());
                    log.info("File exists : {}", Files.exists(filePath));

                    try {
                        if (Files.deleteIfExists(filePath)) {
                            log.info("File deleted successfully : {}", filePath);
                        } else {
                            log.warn("File not found : {}", filePath);
                        }
                    } catch (IOException e) {
                        log.error("Unable to delete file : {}", filePath, e);
                    }
                }

                request.getSession().setAttribute("successMessage",
                        "Vendor Invoice file has been deleted successfully.");

            } else {

                request.getSession().setAttribute("errorMessage",
                        "Vendor Invoice file could not be deleted.");
            }
        } catch (Exception e) {
            log.error("Unexpected error while deleting vendor invoice file.", e);
            request.getSession().setAttribute("errorMessage",
                    "Internal server error.");
        }
        dispatcher.forward(request, response);
    }
}