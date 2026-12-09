package com.mkjcstock.controller.canteen.returns;

import java.io.IOException;
import java.util.List;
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
import com.mkjcstock.dao.canteen.InvoiceOpenResult;
@WebServlet("/AddCanteenItemReturn")
public class AddCanteenItemReturn extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(AddCanteenItemReturn.class);
	private static final String JSP_PATH = "/WEB-INF/portal/returnmessvalue.jsp";
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession();
		try {
			// STEP 1: Get parameters
			String getCinid="";
			String datevalue = request.getParameter("gcdatevalue");
			String vdrid = request.getParameter("gvendorid");
			String ginvoiceno = request.getParameter("ginvoiceno");
			String itemid = request.getParameter("gitemid");
			String retitem = request.getParameter("gretqty");
			String username = session.getAttribute("username") instanceof String
					? (String) session.getAttribute("username")
					: "unknown";
			// STEP 2: Validate input
			if (datevalue == null || datevalue.trim().isEmpty()) {
				throw new IllegalArgumentException("Date value is missing.");
			}
			if (vdrid == null || vdrid.trim().isEmpty()) {
				throw new IllegalArgumentException("Vendor details are missing.");
			}
			if (ginvoiceno == null || ginvoiceno.trim().isEmpty()) {
				throw new IllegalArgumentException("Selected invoice is missing.");
			}
			if (itemid == null || itemid.trim().isEmpty()) {
				throw new IllegalArgumentException("Select the appropriate item.");
			}
			if (retitem == null || retitem.trim().isEmpty()) {
				throw new IllegalArgumentException("Returning quantity is missing.");
			}
			// STEP 3: Validate numeric values
			java.sql.Date.valueOf(datevalue);
			Integer.parseInt(vdrid);
			Integer.parseInt(ginvoiceno);
			Integer.parseInt(itemid);
			double returnQty = Double.parseDouble(retitem);
			if (!Double.isFinite(returnQty) || returnQty <= 0) {
				throw new IllegalArgumentException("Returning quantity must be greater than zero.");
			}
			// STEP 4: Prepare bean
			ItemBean bean = new ItemBean();
			bean.setDatevalue(datevalue);
			bean.setInvoiceno(ginvoiceno);
			bean.setItemid(itemid);
			bean.setVdrid(vdrid);
			bean.setRetitemqty(retitem);
			bean.setStatus("returned");
			bean.setUsername(username);
			CanteenItemTypeService service = new CanteenItemTypeService();
			// Get Cinid number
			ItemBean newbean = new ItemBean();
			newbean.setInvoiceno(ginvoiceno);
			newbean.setItemid(itemid);
			newbean.setVdrid(vdrid);
			List<ItemBean> gCinid = service.getCafeInvoiceDetails(newbean);
			if (gCinid == null || gCinid.isEmpty()) {
			    throw new IllegalArgumentException("Required details not found. Unable to retrieve CIN ID.");
			}
			ItemBean itemBean = gCinid.get(0);
			getCinid = itemBean.getCinid();
			bean.setCinid(getCinid);
			// Check whether item return already exists
			List<ItemBean> returnItemCheck =
			        service.getCanteenReturnItemCheck(bean);
			if (returnItemCheck != null && !returnItemCheck.isEmpty()) {
			    ItemBean newItemBean = returnItemCheck.get(0);
			    String careid = newItemBean.getCareid();
			    if (careid != null && !careid.trim().isEmpty()) {
			        throw new IllegalArgumentException(
			            "This item has already been returned to the vendor."
			        );
			    }
			}
			// If no existing return record, proceed
			InvoiceOpenResult result = service.updateInvoiceReturnItems(bean);
			// STEP 6: Handle result
			switch (result) {
			case RETURNED:
				session.setAttribute("successMessage", "Returned items successfully updated.");
				log.info("Item return successful. cinid: {}, returnQty: {}", getCinid, retitem);
				break;
			case NOT_FOUND:
				session.setAttribute("errorMessage", "Invoice details not found.");
				break;
			case ITEM_NOT_CLOSED_FOR_SALES:
				session.setAttribute("errorMessage", "Invoice is not yet closed for item return. "
						+ "So, first close the Invoice");
				break;
			case ERROR:
				session.setAttribute("errorMessage", "Unable to process item return. Please try again.");
				break;
			default:
				session.setAttribute("errorMessage", "Item return could not be processed.");
				break;
			}
		} catch (IllegalArgumentException e) {
			log.warn("Invalid item return details: {}", e.getMessage());
			session.setAttribute("errorMessage", e.getMessage());
		} catch (Exception e) {
			log.error("Unexpected error while returning canteen items.", e);
			session.setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
		}
		RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
		dispatcher.forward(request, response);
	}
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "POST method required.");
	}

}