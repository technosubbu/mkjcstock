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

@WebServlet("/UpdatInvGenDetails")
public class UpdatInvGenDetails extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(UpdatInvGenDetails.class);

    public UpdatInvGenDetails() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        InvVdrItemSpeciService invoiceService = new InvVdrItemSpeciService();
        InvoiceSerialNoBean bean = new InvoiceSerialNoBean();
        HttpSession session = request.getSession();
        
        String vdrInvIdStr = request.getParameter("vdrinvid");
        log.debug("Controller hit. Processing master header update for target VDRINVID: {}", vdrInvIdStr);

        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");

        try {
           
            bean.setInvid(request.getParameter("invid"));
                  
            bean.setInvoiceno(request.getParameter("invno"));
            bean.setInvdate(request.getParameter("invdate")); 
            bean.setInvgrdqty(request.getParameter("invqty"));
            bean.setInvgrdtotal(request.getParameter("grandtotamt")); 
                       
            String currentSessionUser = (String) session.getAttribute("session_username");
            bean.setUsername(currentSessionUser != null ? currentSessionUser : "SYSTEM_MASTER_AJAX");

            log.trace("Master parameter arguments successfully bound to bean payload properties.");

           
            boolean updateSuccess = invoiceService.updateVendorInvoiceMasterRecords(bean);
            
            if (updateSuccess) {
                log.info("Controller: Master update sequence committed cleanly for VDRINVID: {}", vdrInvIdStr);
                response.getWriter().write("SUCCESS");
            } else {
                log.warn("Controller: Service tracking framework rejected change log modification for VDRINVID: {}", vdrInvIdStr);
                response.getWriter().write("FAILED_TO_MODIFY_RECORDS");
            }
            
        } catch (Exception e) {
            log.error("Controller: Unhandled exception caught while updating invoice master data rows for VDRINVID: {}", vdrInvIdStr, e);
            response.getWriter().write("SYSTEM_RUNTIME_ERROR");
        }
    }
}
