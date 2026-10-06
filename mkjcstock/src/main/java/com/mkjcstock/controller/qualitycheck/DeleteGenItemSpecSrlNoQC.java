package com.mkjcstock.controller.qualitycheck;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.bean.qualtychck.QualityCheckingBean;
import com.mkjcstock.service.qualitychecking.QualityCheckService;

@WebServlet("/DeleteGenItemSpecSrlNoQC")
public class DeleteGenItemSpecSrlNoQC extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log =
            LogManager.getLogger(DeleteGenItemSpecSrlNoQC.class);
    public DeleteGenItemSpecSrlNoQC() {
        super();
    }
    @Override
    protected void doPost(HttpServletRequest request,HttpServletResponse response)
            throws ServletException, IOException {
    	QualityCheckService qualityCheckService = new QualityCheckService();
        QualityCheckingBean bean = new QualityCheckingBean();
        String qcspseid = request.getParameter("getqcspseid");
        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");
        try {
            bean.setQcspseid(qcspseid);
            log.debug("Delete Quality Check Serial No (Specification) request received. qcspseid: {}",qcspseid);
            String status =	qualityCheckService.deleteGenItemSpecSerialNoQC(bean);
            log.debug("Delete Generic Item Serial Number result - qcspseid",qcspseid,status);
            response.getWriter().write(status);
        } catch (Exception e) {
            log.error("Unexpected error while deleting Generic Item Code qcspseid",qcspseid,e);
            response.getWriter().write("SYSTEM_ERROR");
        }
    }
}