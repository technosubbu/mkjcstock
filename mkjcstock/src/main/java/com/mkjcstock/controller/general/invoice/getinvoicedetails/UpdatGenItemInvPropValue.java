package com.mkjcstock.controller.general.invoice.getinvoicedetails;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.invoice.InvoiceSerialNoBean;
import com.mkjcstock.service.invvdritemspeci.InvVdrItemSpeciService;

@WebServlet("/UpdatGenItemInvPropValue")
public class UpdatGenItemInvPropValue extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(UpdatGenItemInvPropValue.class);

    public UpdatGenItemInvPropValue() {
        super();
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        InvVdrItemSpeciService invoiceService = new InvVdrItemSpeciService();
        InvoiceSerialNoBean bean = new InvoiceSerialNoBean();
        
        // 1. Extract the specific standalone property variables sent from the AJAX call
        String invitPropId = request.getParameter("invitpropid");
        String propValue = request.getParameter("propvalue");

        log.debug("Controller received item specification update request. Property ID: {}", invitPropId);

        // Set response context types for plain text stream delivery to AJAX success handler
        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");

        try {
            // 2. Map row variables directly into the processing bean instance
            // Assuming your InvoiceSerialNoBean handles property columns under these signatures:
            bean.setInvitpropid(invitPropId); 
            bean.setPropvalue(propValue);

            log.trace("Specification row inputs successfully mapped to bean for Prop ID: {}", invitPropId);

            // 3. Execute individual specification property update service method
            // Ensure this method is defined in your InvVdrItemSpeciService layer
            boolean updateSuccess = invoiceService.updateItemSpecification(bean);
            
            if (updateSuccess) {
                log.info("Controller: Specification update transaction completed for Prop ID: {}", invitPropId);
                response.getWriter().write("SUCCESS");
            } else {
                log.warn("Controller: Service layer failed to update item specification for Prop ID: {}", invitPropId);
                response.getWriter().write("FAILED_TO_UPDATE");
            }
           
        } catch (Exception e) {
            log.error("Controller: Unexpected failure processing individual row property update loop.", e);
            response.getWriter().write("SYSTEM_ERROR");
        }
        // Removed dispatcher.forward() to stop streaming whole pages back inside single table row updates
    }
}
