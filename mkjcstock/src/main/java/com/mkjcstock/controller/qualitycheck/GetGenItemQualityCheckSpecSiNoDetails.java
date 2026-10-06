package com.mkjcstock.controller.qualitycheck;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.google.gson.Gson;
import com.mkjcstock.bean.qualtychck.QualityCheckingBean;
import com.mkjcstock.service.qualitychecking.QualityCheckService;

@WebServlet("/GetGenItemQualityCheckSpecSiNoDetails")
public class GetGenItemQualityCheckSpecSiNoDetails extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(GetGenItemQualityCheckSpecSiNoDetails.class); 
	    public GetGenItemQualityCheckSpecSiNoDetails() {
        super();
          }
    @Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
	{
    	response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        QualityCheckService service=new QualityCheckService();
        Gson gson = new Gson(); 
        try {
        String qureid=request.getParameter("getgtqureid");
		String acadid=request.getParameter("getacadid");
		String depid=request.getParameter("getdepid");
		String qupreid=request.getParameter("getqupreid");
		String genitemid=request.getParameter("getgenitemid");
		QualityCheckingBean bbean=new QualityCheckingBean();
		bbean.setQureid(qureid);
		bbean.setAcadid(acadid);
		bbean.setDepid(depid);
		bbean.setQupreid(qupreid);
		bbean.setGenitemid(genitemid);
		List<QualityCheckingBean> listvalue = service.getQuaityControlItemwiseSpecSerialNoDetl(bbean);
        String jsonOutput = gson.toJson(listvalue); 
        response.getWriter().write(jsonOutput);
        log.info("Successfully returned " + listvalue.size() + " stock user as JSON."); 
        	}
        catch (Exception e) {
        log.error("Unexpected error fetching stock user for AJAX: " + e.getMessage(), e); 
        System.err.println("Unexpected error fetching stock user for AJAX: " + e.getMessage());
        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); 
        try {
			response.getWriter().write(gson.toJson("An unexpected error occurred: " + e.getMessage()));
			} catch (IOException e1) {
				log.error(e1.getMessage());
				}
        	}
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doHead(request, response);
		}
}