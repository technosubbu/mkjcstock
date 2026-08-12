package com.mkjcstock.controller.general.invoice.warrantyterm;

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

import com.mkjcstock.service.invoice.warranty.InvoiceWarrantyService;

@WebServlet("/DeleteGenItemWarInfos")
public class DeleteGenItemWarInfos extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log =
            LogManager.getLogger(
                DeleteGenItemWarInfos.class
            );
    private static final String JSP_PATH =
            "/WEB-INF/portal/viewinvwarterms.jsp";
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher =
                request.getRequestDispatcher(JSP_PATH);
        HttpSession session =request.getSession(false);
        try {
            String invwaid =request.getParameter("diinvwaid");
            log.info(
                "Delete Generic Item Warranty informations request started. " +
                "invwaid={}",
                invwaid
            );

            // --------------------------------------------------
            // Validate ID
            // --------------------------------------------------

            if (invwaid == null ||
            		invwaid.trim().isEmpty()) {
                log.warn(
                    "Generic Item Warranty Information ID is missing."
                );
                request.getSession().setAttribute(
                    "errorMessage",
                    "Generic Item Warranty Information ID is missing."
                );
                dispatcher.forward(request, response);
                return;
            }

            // --------------------------------------------------
            // Delete file + DB record
            // --------------------------------------------------

            InvoiceWarrantyService service = new InvoiceWarrantyService();

            boolean result =
                    service.deleteGenItemWarInfos(
                    		invwaid
                    );

            if (!result) {
                log.warn(
                    "Generic Item Warranty information could not be deleted. " +
                    "invwaid={}",
                    invwaid
                );
                request.getSession().setAttribute(
                    "errorMessage",
                    "Generic Item Warranty information could not be deleted."
                );
                dispatcher.forward(request, response);
                return;
            }
            // --------------------------------------------------
            // Success
            // --------------------------------------------------
            log.info(
                "Generic Item Warranty information deleted successfully. " +
                "invwaid={}",
                invwaid
            );
            request.getSession().setAttribute(
                "successMessage",
                "Generic Item Warranty information deleted successfully."
            );
            dispatcher.forward(request, response);
        } catch (IllegalArgumentException e) {
            log.warn(
                "Argument Missing on Generic Item Warranty information deletion: "
                + e.getMessage(),e);
            request.getSession().setAttribute(
                "errorMessage",
                e.getMessage()
            );
            dispatcher.forward(request, response);
        } catch (Exception e) {
            log.error(
                "An unexpected error occurred while deleting " +
                "Generic Item Warranty information"
                + e.getMessage(),
                e
            );
            request.getSession().setAttribute(
                "errorMessage",
                "An unexpected error occurred. Please contact support."
            );
            dispatcher.forward(request, response);
        }
    }
}