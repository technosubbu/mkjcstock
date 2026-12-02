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
import com.mkjcstock.dao.canteen.InvoiceOpenResult;
import com.mkjcstock.service.canteen.CanteenItemTypeService;

@WebServlet("/CloseInvoicesBilledone")
public class CloseInvoicesBilledone extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(CloseInvoicesBilledone.class);
	private static final String EDIT_JSP_PATH = "/WEB-INF/portal/closethebillinvoice.jsp";
	public CloseInvoicesBilledone() {
		super();
	}
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		CanteenItemTypeService inexService = new CanteenItemTypeService();
		ItemBean bean = new ItemBean();
		HttpSession session = request.getSession();
		String getcinid = request.getParameter("getcinid");
		String orderstatus = "closed";
		log.debug("Controller received Invoice Open for orders", getcinid);
		try {
			bean.setCinid(getcinid);
			bean.setStatus(orderstatus);
			log.trace("Form parameters successfully parsed into bean instance for cinid: {}", getcinid);
			InvoiceOpenResult result = inexService.updateOpenInvoiceCloseforOrders(bean);
			switch (result) {
			case CLOSED:
				log.info("Invoice closed successfully. cinid: {}", getcinid);
				session.setAttribute("successMessage", "Invoice closed successfully!");
				break;
			case ALREADY_CLOSED:
				log.warn("Invoice already closed. cinid: {}", getcinid);
				session.setAttribute("errorMessage", "This invoice is already closed.");
				break;
			case OPENED:
				session.setAttribute("errorMessage", "Invoice is currently opened. Unable to close.");
				break;
			case NOT_FOUND:
				session.setAttribute("errorMessage", "Selected invoice was not found.");
				break;
			case INVALID_STATUS:
				session.setAttribute("errorMessage", "Only opened invoices can be closed.");
				break;
			default:
				session.setAttribute("errorMessage", "Unable to close the invoice. Please try again.");
				break;
			}
		} catch (Exception e) {
			log.error("Controller: Unexpected failure processing Invoice open for orders: {}", getcinid, e);
			session.setAttribute("errorMessage", "A system error occurred. Changes were safely discarded.");
		} finally {
			log.trace("Controller routing output redirect context execution back to target JSP.");
			RequestDispatcher dispatcher = request.getRequestDispatcher(EDIT_JSP_PATH);
			dispatcher.forward(request, response);
		}
	}
}