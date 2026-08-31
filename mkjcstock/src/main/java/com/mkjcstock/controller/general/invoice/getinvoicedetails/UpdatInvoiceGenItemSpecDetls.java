package com.mkjcstock.controller.general.invoice.getinvoicedetails;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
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

@WebServlet("/UpdatInvoiceGenItemSpecDetls")
public class UpdatInvoiceGenItemSpecDetls extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(UpdatInvoiceGenItemSpecDetls.class);
    private static final String EDIT_JSP_PATH = "/WEB-INF/portal/editvdrinvoiceinfos.jsp";

    public UpdatInvoiceGenItemSpecDetls() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
    	InvVdrItemSpeciService invoiceService = new InvVdrItemSpeciService();
    	InvoiceSerialNoBean bean = new InvoiceSerialNoBean();
        HttpSession session = request.getSession();
        
        String invIdStr = request.getParameter("invid");
       // String invfaIdStr = request.getParameter("invfaid");

        log.debug("Controller received invoice update request. Parameter INVID: {}, INVFAID: {}", invIdStr);

        try {
            // 1. Map identity keys and text metadata fields
            //bean.setInvid(invIdStr);
            bean.setInvunit(request.getParameter("unit"));
            // 2. Map structural foreign key relational IDs
            bean.setAcadid(request.getParameter("acadid"));
            bean.setDepid(request.getParameter("depid"));
            bean.setQureid(request.getParameter("qureid"));
            bean.setGenitemid(request.getParameter("genitemid"));
            bean.setHsncode(request.getParameter("hsnid"));
            // 3. Map precise monetary metrics via BigDecimal
            bean.setInvrate(request.getParameter("rate"));
            bean.setInvqty(request.getParameter("quantity"));
            bean.setInvdiscount(request.getParameter("discount"));
            bean.setGstpercentage(request.getParameter("gstrate"));
            bean.setIgstpercentage(request.getParameter("igst"));
            bean.setTotalamount(request.getParameter("totalamount"));
            bean.setItspecinvid(request.getParameter("itspecinvid"));
            
            log.trace("Form parameters successfully parsed into bean instance: {}", invIdStr);

            // Execute the transactional business logic layer
            boolean updateSuccess = invoiceService.updateGenItemSpecDetails(bean);

            if (updateSuccess) {
                log.info("Controller: Invoice update transaction committed successfully for INVID: {}", invIdStr);
                session.setAttribute("successMessage", "Invoice details updated successfully!");
            } else {
                log.warn("Controller: Service layer failed to update invoice or rolled back for INVID: {}", invIdStr);
                session.setAttribute("errorMessage", "Failed to update invoice details. Please verify your inputs.");
            }
           
        } catch (NumberFormatException nfe) {
            log.error("Controller: Parameter conversion failure for INVID: {} due to invalid numeric format.", invIdStr, nfe);
            session.setAttribute("errorMessage", "Invalid numeric value entered. Please verify numeric input fields.");
            
        } catch (Exception e) {
            log.error("Controller: Unexpected failure processing invoice update runtime loop for INVID: {}", invIdStr, e);
            session.setAttribute("errorMessage", "A system error occurred. Changes were safely discarded.");
            
        } finally {
            log.trace("Controller routing output redirect context execution back to target JSP.");
            RequestDispatcher dispatcher = request.getRequestDispatcher(EDIT_JSP_PATH);
            dispatcher.forward(request, response);
        }
    }


}
