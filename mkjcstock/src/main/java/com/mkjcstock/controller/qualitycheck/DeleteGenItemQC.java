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

@WebServlet("/DeleteGenItemQC")
public class DeleteGenItemQC extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log =
        LogManager.getLogger(DeleteGenItemQC.class);
    public DeleteGenItemQC() {
        super();
    }
    @Override
    protected void doPost(HttpServletRequest request,HttpServletResponse response)
            throws ServletException, IOException {
    	QualityCheckService qualityCheckService = new QualityCheckService();
        QualityCheckingBean bean = new QualityCheckingBean();
        String getqcid = request.getParameter("getqcid");
        System.out.println("This is quality checking id: "+getqcid);
        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");
        try {
            bean.setQcid(getqcid);
            log.debug("Delete Generic Item Quality check request received. qcid: {}",getqcid);
            String status =	qualityCheckService.deleteGenItemQC(bean);
            log.debug("Delete Generic Item Quality check result - qcid",getqcid,status);
            response.getWriter().write(status);
        } catch (Exception e) {
            log.error("Unexpected error while deleting Generic Item Quality check qcid",getqcid,e);
            response.getWriter().write("SYSTEM_ERROR");
        }
    }
}