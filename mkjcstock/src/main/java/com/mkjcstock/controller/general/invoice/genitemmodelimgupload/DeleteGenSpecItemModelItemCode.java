package com.mkjcstock.controller.general.invoice.genitemmodelimgupload;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.accounts.settings.IncomExpendSettingsBean;
import com.mkjcstock.service.general.accounts.settings.IncExpenSettngsService;

@WebServlet("/DeleteGenSpecItemModelItemCode")
public class DeleteGenSpecItemModelItemCode extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log =
            LogManager.getLogger(DeleteGenSpecItemModelItemCode.class);

    public DeleteGenSpecItemModelItemCode() {
        super();
    }
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        IncExpenSettngsService invoiceService =
                new IncExpenSettngsService();

        IncomExpendSettingsBean bean =
                new IncomExpendSettingsBean();

        String itmpropmdlimgid =
                request.getParameter("itmpropmdlimgid");

        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");

        try {

            bean.setItmpropmdlimgid(itmpropmdlimgid);

            log.debug(
                    "Delete item code request received. itmpropmdlimgid: {}",
                    itmpropmdlimgid
            );

            String status =
                    invoiceService.deleteGenItemSpecModelItemCode(bean);

            log.debug(
                    "Delete item code result. itmpropmdlimgid: {}, status: {}",
                    itmpropmdlimgid,
                    status
            );

            response.getWriter().write(status);

        } catch (Exception e) {

            log.error(
                    "Unexpected error while deleting item code. itmmdlimgid: {}",
                    itmpropmdlimgid,
                    e
            );

            response.getWriter().write("SYSTEM_ERROR");
        }
    }
}
