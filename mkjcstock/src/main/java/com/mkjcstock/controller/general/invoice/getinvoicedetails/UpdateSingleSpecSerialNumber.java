package com.mkjcstock.controller.general.invoice.getinvoicedetails;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.invoice.InvoiceSerialNoBean;
import com.mkjcstock.service.invvdritemspeci.InvVdrItemSpeciService;

@WebServlet("/UpdateSingleSpecSerialNumber")
public class UpdateSingleSpecSerialNumber extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(UpdateSingleSpecSerialNumber.class);

    public UpdateSingleSpecSerialNumber() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        InvVdrItemSpeciService invoiceService = new InvVdrItemSpeciService();
        InvoiceSerialNoBean bean = new InvoiceSerialNoBean();
        HttpSession session = request.getSession();
        
        String invSnIdStr = request.getParameter("invpropsnid");
        String serialNo = request.getParameter("serialno");

        log.debug("Controller received serial number update request. Parameters -> INVSNID: {}, SERIALNO: {}", invSnIdStr, serialNo);

        // Configure plain-text responses for AJAX success evaluation
        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");

        try {
            // Bind variables to bean properties
            
        	bean.setInvpropsnid(invSnIdStr); // Handled as String inside bean, parsed to Long in DAO
            bean.setSerialno(serialNo);
            
            // Extract logged-in username context from application session
            String currentSessionUser = (String) session.getAttribute("session_username");
            bean.setUsername(currentSessionUser != null ? currentSessionUser : "SYSTEM_SERIAL_AJAX");

            log.trace("Serial number tracking attributes successfully bound to bean payload properties.");

            // Forward execution thread context downstream
            boolean updateSuccess = invoiceService.updateItemSpecSerialNumber(bean);
            
            if (updateSuccess) {
                log.info("Controller: Serial number entry update committed successfully for INVSNID: {}", invSnIdStr);
                response.getWriter().write("SUCCESS");
            } else {
                log.warn("Controller: Service layer failed to update record row data or rolled back for INVSNID: {}", invSnIdStr);
                response.getWriter().write("FAILED_TO_MODIFY_RECORDS");
            }
            
        } catch (Exception e) {
            log.error("Controller: Unexpected error processing single serial number row update loop for INVSNID: {}", invSnIdStr, e);
            response.getWriter().write("SYSTEM_RUNTIME_ERROR");
        }
    }
}
