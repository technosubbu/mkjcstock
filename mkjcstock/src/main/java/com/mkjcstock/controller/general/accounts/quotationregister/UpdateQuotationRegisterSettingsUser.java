package com.mkjcstock.controller.general.accounts.quotationregister;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.bean.quotation.register.QuotationRegisterBean;
import com.mkjcstock.service.quotation.quotationregister.QuotationRegisterService;

@WebServlet("/UpdateQuotationRegisterSettingsUser")
public class UpdateQuotationRegisterSettingsUser extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(UpdateQuotationRegisterSettingsUser.class);
    public UpdateQuotationRegisterSettingsUser() {
        super();
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
    	QuotationRegisterService bs = new QuotationRegisterService();
    	QuotationRegisterBean bb = new QuotationRegisterBean();
    	String jspPath = "/WEB-INF/portal/quotationregisteruser.jsp";
    	RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
    	try{
    	String a = request.getParameter("vqureid");
        String b = request.getParameter("datevalue");
        String c = request.getParameter("totalamount");
        NumberFormat format = NumberFormat.getInstance(new Locale("en", "IN"));
        Number number = format.parse(c);
        double value = number.doubleValue();
        String d = request.getParameter("description");
        bb.setQureid(a);
        bb.setDatevalue(b);
        bb.setTotalamount(String.valueOf(value));
        bb.setDescription(d);
        boolean updateSuccess= bs.updateQuotationDetails(bb);
        if (updateSuccess) {
            log.info("Controller: Quotation Number details for '" + bb.getQureid() + "' updated successfully.");
            request.getSession().setAttribute("successMessage", "Quotation Number Name details "
            		+ "for " + bb.getQureid() + " (ID: " + bb.getQureid() + ") updated successfully!");
        } else {
            log.warn("Controller: Quotation Number details for quoteid '" + bb.getQureid() + "' could not be "
            		+ "updated due to an unknown reason (service returned false).");
            request.getSession().setAttribute("errorMessage", "Failed to update Quotation Number details "
            		+ "for " + bb.getQureid() + ". Please try again.");
        		}
            dispatcher.forward(request, response);
            } catch (Exception e) {
            log.error("Controller: An unexpected error occurred while processing class "
                		+ "name update: " + bb.getQureid(), e);
            request.getSession().setAttribute("errorMessage", "An unexpected system error "
                		+ "occurred. Please contact support.");
          try{
			dispatcher.forward(request, response);
			 } 
          	catch (ServletException e1) {
			e1.printStackTrace();
				}
				}
            }
        }