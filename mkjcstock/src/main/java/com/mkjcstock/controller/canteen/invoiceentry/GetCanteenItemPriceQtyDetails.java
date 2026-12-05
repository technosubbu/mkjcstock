package com.mkjcstock.controller.canteen.invoiceentry;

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

@WebServlet("/GetCanteenItemPriceQtyDetails")
public class GetCanteenItemPriceQtyDetails extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(GetCanteenItemPriceQtyDetails.class); 
    public GetCanteenItemPriceQtyDetails() {
        super();
          }
    @Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
	{
    	response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        CanteenItemTypeService service=new CanteenItemTypeService();
        Gson gson = new Gson(); 
        try {
        String typedqty=request.getParameter("newgetvalue");
        String getcinid=request.getParameter("gcinid");
        String getitemid=request.getParameter("gitemid");
        System.out.println("typed quantity is: "+typedqty+" getcinid- "+getcinid+" getitemid: "+getitemid);
        
		ItemBean bbean=new ItemBean();
		bbean.setItemquantity(typedqty);
		bbean.setCinid(getcinid);
		bbean.setItemid(getitemid);
		List<ItemBean> listvalue = service.getDateBasedInvoiceDetails(bbean);
        String jsonOutput = gson.toJson(listvalue); // Convert list to JSON
        response.getWriter().write(jsonOutput);
        log.info("Successfully returned " + listvalue.size() + " stock user as JSON."); // Uncomment if using Log4j
        }
        catch (Exception e) {
        log.error("Unexpected error fetching stock user for AJAX: " + e.getMessage(), e); // Uncomment if using Log4j
        System.err.println("Unexpected error fetching stock user for AJAX: " + e.getMessage());
        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); // Set 500 status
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
