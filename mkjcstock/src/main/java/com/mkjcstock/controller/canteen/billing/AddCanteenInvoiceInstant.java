package com.mkjcstock.controller.canteen.billing;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.bean.canteen.ItemBean;
import com.mkjcstock.service.canteen.CanteenItemTypeService;

@WebServlet("/AddCanteenInvoiceInstant")
public class AddCanteenInvoiceInstant extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(AddCanteenInvoiceInstant.class);
	private static final String JSP_PATH = "/WEB-INF/portal/mkjcbillingsoinstant.jsp";
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
		HttpSession session = request.getSession();
		String username = session.getAttribute("username") instanceof String
				? (String) session.getAttribute("username") : "unknown";
		try {
			String datevalue = request.getParameter("datevalue");
			String itemid = request.getParameter("itemid");
			String qtyvalue = request.getParameter("qtyvalue");
			String purchasevalue = request.getParameter("purchasevalue");
			String remitemvalue=request.getParameter("remitemvalue");
			String cinid=request.getParameter("getcinid");
			String invoiceno=request.getParameter("ginvoiceno");
			String status="active";
			if (datevalue == null || datevalue.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Date value is missing...");
				dispatcher.forward(request, response);
				return;
			}
			if (itemid == null || itemid.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Selected value is missing...");
				dispatcher.forward(request, response);
				return;
			}
			if (qtyvalue == null || qtyvalue.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Quantity value is missing...");
				dispatcher.forward(request, response);
				return;
			}
			if (purchasevalue == null || purchasevalue.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Purchase Value is missing...");
				dispatcher.forward(request, response);
				return;
			}
			if (remitemvalue == null || remitemvalue.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Remaining Item value is missing");
				dispatcher.forward(request, response);
				return;
			}
			if (cinid == null || cinid.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Refresh and try again");
				dispatcher.forward(request, response);
				return;
			}
			
			if (invoiceno == null || invoiceno.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Invoice Number not received or Refresh and try again");
				dispatcher.forward(request, response);
				return;
			}
			ItemBean bean = new ItemBean();
			bean.setDatevalue(datevalue);
			bean.setItemid(itemid);
			bean.setItemquantity(qtyvalue);
			bean.setTotalamount(purchasevalue);
			bean.setRemitem(remitemvalue);
			bean.setStatus(status);
			bean.setUsername(username);
			bean.setCinid(cinid);
			bean.setInvoiceno(invoiceno);
			CanteenItemTypeService service = new CanteenItemTypeService();
			ItemBean result = service.createInvoiceBillingDetails(bean);
			if (result == null) {
			request.getSession().setAttribute("errorMessage","Quotation price list already exists or could not be saved.");
			    dispatcher.forward(request, response);
			    return;
			}
			request.getSession().setAttribute("successMessage","Item Added to the bill");
			dispatcher.forward(request, response);
		} catch (IllegalArgumentException e) {
			log.warn("Argument Missing on price list data entered: " + e.getMessage(), e);
			request.getSession().setAttribute("errorMessage", e.getMessage());
			dispatcher.forward(request, response);
		} catch (Exception e) { 
			log.error(
					"An unexpected error occurred while adding vendor price list " + e.getMessage(),
					e);
			request.getSession().setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
			dispatcher.forward(request, response);
		}
	}
}