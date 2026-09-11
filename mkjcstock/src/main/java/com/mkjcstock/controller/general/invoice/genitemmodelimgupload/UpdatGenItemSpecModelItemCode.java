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

@WebServlet("/UpdatGenItemSpecModelItemCode")
public class UpdatGenItemSpecModelItemCode extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log =
            LogManager.getLogger(UpdatGenItemSpecModelItemCode.class);

    public UpdatGenItemSpecModelItemCode() {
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

        String propValue =
                request.getParameter("propvalue");

        log.debug(
                "Controller received item code update request. itmpropmdlimgid: {}, itemcode: {}",
                itmpropmdlimgid, propValue
        );

        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");
        try {
            bean.setItmpropmdlimgid(itmpropmdlimgid);
            bean.setItemcode(propValue);
            String status =
                    invoiceService.updateDiffItemSpecCode(bean);
            log.debug(
                    "Item code update result. itmpropmdlimgid: {}, status: {}",
                    itmpropmdlimgid, status
            );
            response.getWriter().write(status);
        } catch (Exception e) {
            log.error(
                    "Unexpected error while processing item code update. itmpropmdlimgid: {}",
                    itmpropmdlimgid, e
            );
            response.getWriter().write("SYSTEM_ERROR");
        }
    }
}
