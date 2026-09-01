package com.mkjcstock.controller.general.invoice.genitemmodelimgupload;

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

import com.mkjcstock.service.general.accounts.settings.IncExpenSettngsService;

@WebServlet("/DelGenItemSpecModlImg")
public class DelGenItemSpecModlImg extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log =
            LogManager.getLogger(
            		DelGenItemSpecModlImg.class
            );
    private static final String JSP_PATH =
            "/WEB-INF/portal/uploditmspecmdlimg.jsp";

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher =
                request.getRequestDispatcher(JSP_PATH);

        HttpSession session =
                request.getSession(false);

        try {
         String itmpropmdlimgid =
                    request.getParameter("itmpropmdlimgid");

            log.info(
                "Delete Generic Item Model Image request started. " +
                "itmpropmdlimgid={}",
                itmpropmdlimgid
            );

            // --------------------------------------------------
            // Validate ID
            // --------------------------------------------------

            if (itmpropmdlimgid == null ||
            		itmpropmdlimgid.trim().isEmpty()) {

                log.warn(
                    "Generic Item Model Image ID is missing."
                );

                request.getSession().setAttribute(
                    "errorMessage",
                    "Generic Item Model Image ID is missing."
                );

                dispatcher.forward(request, response);
                return;
            }

            // --------------------------------------------------
            // Delete file + DB record
            // --------------------------------------------------

            IncExpenSettngsService service =
                    new IncExpenSettngsService();

            boolean result =
                    service.deleteGenItmSpecMdlImg(
                    		itmpropmdlimgid
                    );

            if (!result) {

                log.warn(
                    "Generic Item Model Image could not be deleted. " +
                    "itmpropmdlimgid={}",
                    itmpropmdlimgid
                );

                request.getSession().setAttribute(
                    "errorMessage",
                    "Generic Item Model Image could not be deleted."
                );

                dispatcher.forward(request, response);
                return;
            }

            // --------------------------------------------------
            // Success
            // --------------------------------------------------

            log.info(
                "Generic Item Model Image deleted successfully. " +
                "itmpropmdlimgid={}",
                itmpropmdlimgid
            );

            request.getSession().setAttribute(
                "successMessage",
                "Generic Item Model Image deleted successfully."
            );

            dispatcher.forward(request, response);

        } catch (IllegalArgumentException e) {

            log.warn(
                "Argument Missing on Generic Item Model Image deletion: "
                + e.getMessage(),
                e
            );

            request.getSession().setAttribute(
                "errorMessage",
                e.getMessage()
            );

            dispatcher.forward(request, response);

        } catch (Exception e) {

            log.error(
                "An unexpected error occurred while deleting " +
                "Generic Item Model Image"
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