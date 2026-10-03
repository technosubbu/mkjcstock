package com.mkjcstock.controller.qualitycheck;

import java.io.IOException;
import java.util.List;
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

@WebServlet("/AddQualitySpecSerialNo")
@MultipartConfig
public class AddQualitySpecSerialNo extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(AddQualitySpecSerialNo.class);
	private static final String JSP_PATH = "/WEB-INF/portal/applyqualitycheck.jsp";
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
		HttpSession session = request.getSession();
		String username = session.getAttribute("username") instanceof String ? (String) session.getAttribute("username") : "unknown";
		try {
			String acadid = requiredParameter(request, "gacadid", "Select proper academic year");
			String depid = requiredParameter(request, "gdepid", "Select proper Department");
			String qureid = requiredParameter(request, "gqureid", "Select proper quotation number");
			String genitemid = requiredParameter(request, "ggenitemid", "Select proper generic item");
			String qupreid = requiredParameter(request, "gqupreid", "Select the proper generic item");
			String invid=requiredParameter(request, "ginvoiceno", "Select the proper generic item");
			//String invsnid=requiredParameter(request, "ginvsnid", "Refresh and try again");
			String invpropsnid=requiredParameter(request, "ggetinvpropsnid", "Refresh and try again");
			String defectproduct="1";
		QualityCheckingBean bean = new QualityCheckingBean();
			bean.setAcadid(acadid);
			bean.setDepid(depid);
			bean.setQureid(qureid);
			bean.setGenitemid(genitemid);
			bean.setQupreid(qupreid);
			//bean.setInvsnid(invsnid);
			bean.setInvid(invid);
			bean.setUsername(username);
			bean.setStatus("active");
			bean.setDefectproduct(defectproduct);
			bean.setInvpropsnid(invpropsnid);
		QualityCheckService service = new QualityCheckService();
			List<QualityCheckingBean> invoiceDetails = service.getInvfaidDetails(bean);
			if (invoiceDetails == null || invoiceDetails.isEmpty()) {
				session.setAttribute("errorMessage", "Quality Check details not found.");
				dispatcher.forward(request, response);
				return;
			}
			bean.setInvfaid(invoiceDetails.get(0).getInvfaid());
			QualityCheckingBean result = service.addQualityCheckSpecDetailsSiNo(bean);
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