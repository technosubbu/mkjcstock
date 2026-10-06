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
@WebServlet("/UpdatGenItemQualityCheck")
public class UpdatGenItemQualityCheck extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(UpdatGenItemQualityCheck.class);
    public UpdatGenItemQualityCheck() {
        super();
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	QualityCheckService qualityService = new QualityCheckService();
    	QualityCheckingBean bean = new QualityCheckingBean();
        String qcid = request.getParameter("gethidqcid");
        String deftprod = request.getParameter("getdeftproduct");
        String description = request.getParameter("getudescription");
        log.debug("Controller Update the quality check",qcid, deftprod,description);
        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");
        try {
            bean.setQcid(qcid);
            bean.setDefectproduct(deftprod);
            bean.setDescription(description);
            String status = qualityService.updateQualtyCheckDeftProDetl(bean);
            log.debug("Update the quality check ",qcid, status);
            response.getWriter().write(status);
        	} 
        catch (Exception e) {
            log.error("Unexpected error while processing Generic item Quality check. qcid: {}",qcid, e);
            response.getWriter().write("SYSTEM_ERROR");
        }
    }
}