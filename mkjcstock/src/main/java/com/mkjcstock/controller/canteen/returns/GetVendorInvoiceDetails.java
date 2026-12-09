package com.mkjcstock.controller.canteen.returns; // Adjust package as needed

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
import com.mkjcstock.bean.canteen.ItemBean;
import com.mkjcstock.service.canteen.CanteenItemTypeService;
@WebServlet("/GetVendorInvoiceDetails")
public class GetVendorInvoiceDetails extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(GetVendorInvoiceDetails.class);
    
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
        throws ServletException, IOException {
    	String vendorid=request.getParameter("gvendorid");
    	String gcinid=request.getParameter("gcinid");
    	String gitemid=request.getParameter("gitemid");
    	String ginvoiceno=request.getParameter("ginvoiceno");
    	response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);
        ItemBean bean=new ItemBean();
        bean.setVdrid(vendorid);
        bean.setCinid(gcinid);
        bean.setItemid(gitemid);
        bean.setInvoiceno(ginvoiceno);
        CanteenItemTypeService cafeService =
                new CanteenItemTypeService();
        Gson gson = new Gson();
        try {
            List<ItemBean> list =cafeService.getCafeInvoiceDetails(bean);
            response.getWriter().write(gson.toJson(list));
            log.info("Returned list size is " + list.size());
        } catch (Exception e) {
            log.error("Error fetching Floor List", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(
                    gson.toJson(new ErrorResponse(
                            "Failed to load Floor List"))
            );
        }
    }

    private static class ErrorResponse {
        String message;
        ErrorResponse(String getmessage) {
            this.message = getmessage;
        }
    }
}
