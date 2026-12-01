package com.mkjcstock.controller.canteen.invoiceentry;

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
@WebServlet("/AddCanteenInvoiceEntry")
public class AddCanteenInvoiceEntry extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(AddCanteenInvoiceEntry.class);
    private static final String JSP_PATH = "/WEB-INF/portal/canteenbilling.jsp";
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
        HttpSession session = request.getSession();
        String datevalue=requiredParameter(request, "getdatevalue", "Select the proper invoice no.");
        String gitemid = trim(request.getParameter("gitemid"));
        String gunit = trim(request.getParameter("gstockUnit"));
        String gstockvalue = trim(request.getParameter("gstockvalue"));
        String ggstrate = trim(request.getParameter("ggstrate"));
        String gpurchasevalue = trim(request.getParameter("gpurchasevalue"));
        String gfinalunitvalue=trim(request.getParameter("gptotalAmount"));
        String gpurchasetotalamount=trim(request.getParameter("gpurchasetotalamount"));
        String gsaleprice=trim(request.getParameter("gsaleprice"));
        String gtotsaleprice=trim(request.getParameter("gtotsaleprice"));
        String ggsttotalpurvalue=trim(request.getParameter("gptotalAmount"));
        String ggstunitvalue=trim(request.getParameter("ggstunitvalue"));
        String vendorid=trim(request.getParameter("gvdrid"));
        String statusvalue="active";
        String username = "unknown";
        String invoiceno=trim(request.getParameter("ginvoiceno"));
        String gvendorname=trim(request.getParameter("gvendorname"));
        
		if (session != null && session.getAttribute("username") != null) {
			username = (String) session.getAttribute("username");
		}
		try {
            ItemBean bean = new ItemBean();
            bean.setItemid(gitemid);
            bean.setDatevalue(datevalue);
            bean.setUnittype(gunit);
            bean.setStockvalue(gstockvalue);
            bean.setGstrate(ggstrate);
            bean.setPurchasevalue(gpurchasevalue);
            bean.setTotalamount(gpurchasetotalamount);
            bean.setSaleprice(gsaleprice);
            bean.setTotalsaleprice(gtotsaleprice);
            bean.setTotgstpurchaseprice(ggsttotalpurvalue);
            bean.setTotgstunitprice(ggstunitvalue);
            bean.setUsername(username);
            bean.setStatus(statusvalue);
            bean.setVdrid(vendorid);
            bean.setInvoiceno(invoiceno);
            bean.setVendorname(gvendorname);
            CanteenItemTypeService service = new CanteenItemTypeService();
            ItemBean result = service.addCanteenInvoiceItemTypeDetails(bean);
            if (result != null && result.getItemid() != null) {
                log.info("Successfully added Canteen Item: {}", result.getItemid());
                session.setAttribute("successMessage",
                        "Canteen Item (" + result.getItemid() + ") added successfully!");
            } else {
                session.setAttribute("errorMessage",
                        "Failed to add Canteen Item. It may already exist.");
            }
            request.setAttribute("svdrid", vendorid);
            request.setAttribute("sinvoiceno", invoiceno);
            request.setAttribute("svendorname", gvendorname);
            request.setAttribute("sdatevalue", datevalue);
            dispatcher.forward(request, response);
            } catch (IllegalArgumentException e) {
                log.warn("Validation error while adding Canteen Item: {}",
                        e.getMessage(), e);
                session.setAttribute("errorMessage", e.getMessage());
                request.setAttribute("svdrid", vendorid);
                request.setAttribute("sinvoiceno", invoiceno);
                request.setAttribute("svendorname", gvendorname);
                request.setAttribute("sdatevalue", datevalue);
                dispatcher.forward(request, response);
            } catch (Exception e) {
                log.error("Unexpected error while adding Canteen Item", e);
                session.setAttribute("errorMessage",
                        "A database or application error occurred. Please try again later.");
                request.setAttribute("svdrid", vendorid);
                request.setAttribute("sinvoiceno", invoiceno);
                request.setAttribute("svendorname", gvendorname);
                request.setAttribute("sdatevalue", datevalue);
                dispatcher.forward(request, response);
            }
    }
    private static String trim(String value) {
        return value == null ? "" : value.trim();
    }
    private String requiredParameter(HttpServletRequest request, String name, String message) {
		String value = request.getParameter(name);
		if (value == null || value.trim().isEmpty()) {
			throw new IllegalArgumentException(message);
			}
		return value.trim();
	}
}