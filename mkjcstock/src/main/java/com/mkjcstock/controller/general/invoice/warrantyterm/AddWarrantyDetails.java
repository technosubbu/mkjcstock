package com.mkjcstock.controller.general.invoice.warrantyterm;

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

import com.mkjcstock.bean.invoice.warranty.WarrantyTermsBean;
import com.mkjcstock.service.invoice.warranty.InvoiceWarrantyService;

@WebServlet("/AddWarrantyDetails")
@MultipartConfig
public class AddWarrantyDetails extends HttpServlet {

	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(AddWarrantyDetails.class);
	private static final String JSP_PATH = "/WEB-INF/portal/enterwarrantyterms.jsp";
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
		HttpSession session = request.getSession(false);
		String username = "unknown";
		if (session != null && session.getAttribute("username") != null) {
			username = (String) session.getAttribute("username");
		}
		try {
			String acadid=request.getParameter("waacadid");
			String depid=request.getParameter("wadepid");
			String qureid=request.getParameter("wagtqureid");
			String genitemid=request.getParameter("wagenitemid");
			String qupreid=request.getParameter("wagqupreid");
			String invoicedate=request.getParameter("wadatedetl");
			String instldate = request.getParameter("wainstldate");
			String duraterm = request.getParameter("wadurationterm");
			String durano = request.getParameter("wadurationno");
			String wardate = request.getParameter("wawartydate");
			String descrpton=request.getParameter("wadescription");
			
			if (acadid == null || acadid.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Select appropriate academic year.");
				dispatcher.forward(request, response);
				return;
			}	
			if (depid == null || depid.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Select appropriate Department.");
				dispatcher.forward(request, response);
				return;
			}	
			if (qureid == null || qureid.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Select appropriate quotation number.");
				dispatcher.forward(request, response);
				return;
			}	
			if (genitemid == null || genitemid.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Select appropriate generic item.");
				dispatcher.forward(request, response);
				return;
			}
			if (qupreid == null || qupreid.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Select appropriate generic item or "
						+ " Refresh and try again");
				dispatcher.forward(request, response);
				return;
			}
			if (invoicedate == null || invoicedate.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Invoice date is missing or "
						+ "Refresh and try again");
				dispatcher.forward(request, response);
				return;
			}
			if (instldate == null || instldate.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Installation date is missing");
				dispatcher.forward(request, response);
				return;
			}
			if (duraterm == null || duraterm.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Duration term is missing");
				dispatcher.forward(request, response);
				return;
			}			
			if (durano == null || durano.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Duration no. is missing");
				dispatcher.forward(request, response);
				return;
			}
			if (wardate == null || wardate.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Warranty date is missing");
				dispatcher.forward(request, response);
				return;
			}
			if (descrpton == null || descrpton.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Enter proper Item description");
				dispatcher.forward(request, response);
				return;
			}
			WarrantyTermsBean bean = new WarrantyTermsBean();
			bean.setAcadid(acadid);
			bean.setDepid(depid);
			bean.setQureid(qureid);
			bean.setGenitemid(genitemid);
			bean.setQupreid(qupreid);
			bean.setInstallationdate(instldate);
			bean.setDurationterm(duraterm);
			bean.setDurationno(durano);
			bean.setWarrantydate(wardate);
			bean.setDescription(descrpton);
			bean.setUsername(username);
			bean.setStatus("active");
					
				InvoiceWarrantyService service = new InvoiceWarrantyService();
				
			    WarrantyTermsBean result = service.addDetailedInvoiceDetails(bean);
			    if (result == null) {
			        request.getSession().setAttribute(
			                "errorMessage",
			                "Warranty terms already exists or could not be saved.");
			        dispatcher.forward(request, response);
			        return;
			    }
			    request.getSession().setAttribute(
			            "successMessage",
			            "Warranty terms submitted successfully.");
			    dispatcher.forward(request, response);
			    return;
			
			
		}catch (IllegalArgumentException e) {
			log.warn("Argument Missing on Warranty terms data entered: " + e.getMessage(), e);
			request.getSession().setAttribute("errorMessage", e.getMessage());
			dispatcher.forward(request, response);
		} catch (Exception e) { // Catch any other unexpected runtime exceptions
			log.error(
					"An unexpected error occurred while adding Warranty terms " + e.getMessage(),
					e);
			request.getSession().setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
			dispatcher.forward(request, response);
		}
	}
}
