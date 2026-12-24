package com.mkjcstock.controller.qualitycheck;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.bean.qualtychck.QualityCheckingBean;
import com.mkjcstock.service.qualitychecking.QualityCheckService;

@WebServlet("/AddQualityCheck")
@MultipartConfig
public class AddQualityCheck extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(AddQualityCheck.class);
	private static final String JSP_PATH = "/WEB-INF/portal/applyqualitycheck.jsp";
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
		HttpSession session = request.getSession();
		String username = session.getAttribute("username") instanceof String
				? (String) session.getAttribute("username") : "unknown";
		try {
			String acadid = requiredParameter(request, "gacadid", "Select proper academic year.");
			String depid = requiredParameter(request, "gdepid", "Select proper Department.");
			String qureid = requiredParameter(request, "gqureid", "Select proper quotation number.");
			String genitemid = requiredParameter(request, "ggenitemid", "Select proper generic item.");
			String qupreid = requiredParameter(request, "gqupreid", "Select the proper generic item.");
			String invoiceno = requiredParameter(request, "ginvoiceno", "Select the proper invoice no.");
			//String invsnid=requiredParameter(request, "ginvsnid", "Select the proper invoice no.");
			String defectproduct=requiredParameter(request, "gdefectproduct", "Enter the defect product count");
			String description=requiredParameter(request, "gdescription", "Enter the description");
			String gtotqty=requiredParameter(request,"gtotqty","Total quantity details is not available");
			QualityCheckingBean bean = new QualityCheckingBean();
			bean.setAcadid(acadid);
			bean.setDepid(depid);
			bean.setQureid(qureid);
			bean.setGenitemid(genitemid);
			bean.setQupreid(qupreid);
			//bean.setInvsnid(invsnid);
			bean.setInvid(invoiceno);
			bean.setUsername(username);
			bean.setStatus("active");
			bean.setDefectproduct(defectproduct);
			bean.setDescription(description);
			bean.setTotalquantity(gtotqty);
			QualityCheckService service = new QualityCheckService();
			QualityCheckingBean result = service.addQualityCheckDetails(bean);
			if (result == null) {
				session.setAttribute("errorMessage", "Quality check could not be saved.");
			} else {
				session.setAttribute("successMessage", "Quality check submitted successfully.");
			}
		} catch (IllegalArgumentException e) {
			log.warn("Invalid quality check data: {}", e.getMessage());
			session.setAttribute("errorMessage", e.getMessage());
		} catch (Exception e) {
			log.error("Unexpected error while adding quality check", e);
			session.setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
		}
		dispatcher.forward(request, response);
	}
	private String requiredParameter(HttpServletRequest request, String name, String message) {
		String value = request.getParameter(name);
		if (value == null || value.trim().isEmpty()) {
			throw new IllegalArgumentException(message);
		}
		return value.trim();
	}
}