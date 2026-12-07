package com.mkjcstock.controller.exception.processor;

import java.io.IOException; import java.net.URLEncoder; import java.nio.charset.StandardCharsets; import java.util.UUID;

import jakarta.servlet.ServletException; import jakarta.servlet.annotation.WebServlet; import jakarta.servlet.http.HttpServlet; import jakarta.servlet.http.HttpServletRequest; import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager; import org.apache.logging.log4j.Logger;

import com.mkjcstock.exception.DuplicateEntryException;

@WebServlet("/errorProcessor") public class ErrorProcessor extends HttpServlet {

private static final long serialVersionUID = 1L;

private static final Logger log =
        LogManager.getLogger(ErrorProcessor.class);

@Override
protected void service(HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    // STEP 1: Get client IP

    String clientIp = request.getHeader("X-Forwarded-For");

    if (clientIp == null || clientIp.isEmpty()
            || "unknown".equalsIgnoreCase(clientIp)) {

        clientIp = request.getRemoteAddr();
    }

    if (clientIp != null && clientIp.contains(",")) {
        clientIp = clientIp.split(",")[0].trim();
    }

    // STEP 2: Extract error details

    Integer statusCode =
            (Integer) request.getAttribute(
                    "jakarta.servlet.error.status_code");

    String requestUri =
            (String) request.getAttribute(
                    "jakarta.servlet.error.request_uri");

    Throwable rootCause =
            (Throwable) request.getAttribute(
                    "jakarta.servlet.error.exception");

    String errorType = "SERVER_ERROR";

    String explicitMessage = "Something went wrong.";

    boolean isCritical = true;

    // STEP 3: Process HTTP errors

    if (statusCode != null && statusCode == 404) {

        errorType = "NOT_FOUND";

        explicitMessage = "Requested resource was not found: "
                + (requestUri != null ? requestUri : "unknown");

        isCritical = false;

    } else if (statusCode != null && statusCode == 405) {

        errorType = "METHOD_NOT_ALLOWED";

        explicitMessage =
                "The requested HTTP method is not supported.";

        isCritical = false;

    } else {

        if (rootCause instanceof ServletException
                && rootCause.getCause() != null) {

            rootCause = rootCause.getCause();
        }

        if (rootCause == null) {

            rootCause = new ServletException(
                    "Unknown application system failure");
        }

        if (rootCause instanceof DuplicateEntryException) {

            errorType = "DUPLICATE_ENTRY";

            isCritical = false;

            explicitMessage = rootCause.getMessage();

        } else if (rootCause instanceof IllegalArgumentException) {

            errorType = "BAD_REQUEST";

            isCritical = false;

            explicitMessage = rootCause.getMessage();

        } else {

            explicitMessage =
                    rootCause.getMessage() != null
                            ? rootCause.getMessage()
                            : "Internal System Failure.";
        }
    }

    // STEP 4: Generate tracking ID

    String errorTicket = UUID.randomUUID().toString();

    if (isCritical) {

        log.error(
                "System Crash [Ticket: {}] [IP: {}] [Status: {}] - {}",
                errorTicket, clientIp, statusCode,
                explicitMessage, rootCause);

    } else {

        log.warn(
                "Validation/Routing Alert [Ticket: {}] [IP: {}] [Status: {}] - {}",
                errorTicket, clientIp, statusCode,
                explicitMessage);
    }

    // STEP 5: Prevent browser caching

    response.setHeader(
            "Cache-Control",
            "no-cache, no-store, must-revalidate");

    response.setHeader("Pragma", "no-cache");

    response.setDateHeader("Expires", 0);

    // STEP 6: Redirect to error page

    String contextPath = request.getContextPath();

    String redirectUrl = String.format(
            "%s/error.html?ticket=%s&type=%s&message=%s",
            contextPath,
            URLEncoder.encode(errorTicket,
                    StandardCharsets.UTF_8),
            URLEncoder.encode(errorType,
                    StandardCharsets.UTF_8),
            URLEncoder.encode(
                    explicitMessage != null
                            ? explicitMessage : "",
                    StandardCharsets.UTF_8)
    );

    if (!response.isCommitted()) {

        response.sendRedirect(redirectUrl);
    }
}


}