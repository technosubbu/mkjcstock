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

@WebServlet("/DeleteGenItemSrlNoQC")
public class DeleteGenItemSrlNoQC extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log =
            LogManager.getLogger(DeleteGenItemSrlNoQC.class);
    public DeleteGenItemSrlNoQC() {
        super();
    }
    @Override
    protected void doPost(HttpServletRequest request,HttpServletResponse response)
            throws ServletException, IOException {
    	QualityCheckService qualityCheckService = new QualityCheckService();
        QualityCheckingBean bean = new QualityCheckingBean();
        String qcseid = request.getParameter("getqcseid");
        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");
        try {
            bean.setQcseid(qcseid);
            log.debug("Delete Quality Check Serial No request received. qcseid: {}",qcseid);
            String status =	qualityCheckService.deleteGenItemSerialNoQC(bean);
            log.debug("Delete Generic Item Serial Number result - qcseid",qcseid,status);
            response.getWriter().write(status);
        } catch (Exception e) {
            log.error("Unexpected error while deleting Generic Item Code qcseid",qcseid,e);
            response.getWriter().write("SYSTEM_ERROR");
        }
    }
}