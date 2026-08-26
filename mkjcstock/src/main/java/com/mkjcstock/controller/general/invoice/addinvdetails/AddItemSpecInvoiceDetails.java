package com.mkjcstock.controller.general.invoice.addinvdetails;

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

import com.mkjcstock.bean.invoice.InvoiceBean;
import com.mkjcstock.service.invoice.InvoiceService;
import com.mkjcstock.utility.amount.getamtnumbers.GetNumbersFrmtParser;

@WebServlet("/AddItemSpecInvoiceDetails")
@MultipartConfig
public class AddItemSpecInvoiceDetails extends HttpServlet {

	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(AddInvoiceDetails.class);
//	private static final String UPLOAD_DIR = "/opt/stockerp/invoicecopy/";
	private static final String JSP_PATH = "/WEB-INF/portal/vdrinvoicefilereader.jsp";

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
		HttpSession session = request.getSession(false);
		String username = "unknown";
		if (session != null && session.getAttribute("username") != null) {
			username = (String) session.getAttribute("username");
		}
		try {
			String acadid=request.getParameter("gacadid");
			String depid=request.getParameter("gdepid");
			String qureid=request.getParameter("gqureid");
			String genitemid=request.getParameter("ggenitemid");
			String qupreid=request.getParameter("gqupreid");
			String invoiceno=request.getParameter("ginvoiceno");
			String invhsn = request.getParameter("ginvhsn");
			String invqty = request.getParameter("ginvqty");
			String invunit = request.getParameter("ginvunit");
			String ginvrate = request.getParameter("ginvrate");
			String ginvdiscount=request.getParameter("ginvdiscount");
			String ginvtotal=request.getParameter("ginvtotal");
			String gstpercentage=request.getParameter("ginvgst");
			String igstpercentage=request.getParameter("ginvigst");
			
			String gqupripid=request.getParameter("gqupripid");
			String ggitpid=request.getParameter("ggitpid");
			String ginvitpropid=request.getParameter("ginvitpropid");
			
			if (acadid == null || acadid.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Select proper academic year.");
				dispatcher.forward(request, response);
				return;
			}	
			
			if (depid == null || depid.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Select proper Department.");
				dispatcher.forward(request, response);
				return;
			}	
			
			if (qureid == null || qureid.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Select proper quotation number.");
				dispatcher.forward(request, response);
				return;
			}	
			
			if (genitemid == null || genitemid.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Select proper generic item.");
				dispatcher.forward(request, response);
				return;
			}
			
			if (invoiceno == null || invoiceno.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Refresh and try again.");
				dispatcher.forward(request, response);
				return;
			}
			
			if (invhsn == null || invhsn.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Invoice HSN Not found try again .");
				dispatcher.forward(request, response);
				return;
			}
			if (invqty == null || invqty.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Invoice QUaantity missing and try again");
				dispatcher.forward(request, response);
				return;
			}
			if (invunit == null || invunit.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Invoice unit missing and try again");
				dispatcher.forward(request, response);
				return;
			}
			if (ginvrate == null || ginvrate.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Invoice rate missing on individual item and try again");
				dispatcher.forward(request, response);
				return;
			}
			if (ginvdiscount == null || ginvdiscount.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Invoice discount missing and try again");
				dispatcher.forward(request, response);
				return;
			}
			if (ginvtotal == null || ginvtotal.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Invoice Total missing and try again");
				dispatcher.forward(request, response);
				return;
			}
			
			if (gstpercentage == null || gstpercentage.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "GST is missing and try again");
				dispatcher.forward(request, response);
				return;
			}
			
			if (igstpercentage == null || igstpercentage.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "I-GST is missing and try again");
				dispatcher.forward(request, response);
				return;
			}
			
			if (gqupripid == null || gqupripid.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Select Item Specification");
				dispatcher.forward(request, response);
				return;
			}
			
			if (ggitpid == null || ggitpid.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Select Item Specification");
				dispatcher.forward(request, response);
				return;
			}
			
			if (ginvitpropid == null || ginvitpropid.trim().isEmpty()) {
				request.getSession().setAttribute("errorMessage", "Select Item Specification");
				dispatcher.forward(request, response);
				return;
			}
			
			InvoiceBean bean = new InvoiceBean();
			bean.setAcadid(acadid);
			bean.setDepid(depid);
			bean.setQureid(qureid);
			bean.setGenitemid(genitemid);
			bean.setGitpid(ggitpid);
			bean.setQupripid(gqupripid);
			bean.setInvitpropid(ginvitpropid);
			bean.setQupreid(qupreid);
			bean.setInvoiceno(invoiceno);
			bean.setInvhsn(invhsn);
			bean.setInvqty(invqty);
			bean.setInvunit(invunit);
			bean.setGstpercentage(gstpercentage);
			bean.setIgstpercentage(igstpercentage);
			bean.setInvrate(GetNumbersFrmtParser.extractAndParseAmount(ginvrate));
			bean.setInvdiscount(GetNumbersFrmtParser.extractAndParseAmount(ginvdiscount));
			bean.setInvamount(GetNumbersFrmtParser.extractAndParseAmount(ginvtotal));
			bean.setUsername(username);
			bean.setStatus("active");
			
			InvoiceService is=new InvoiceService();
			List<InvoiceBean> invoiceBean = is.getInvoiceFileDetilQureidBased(bean);

			if (invoiceBean == null || invoiceBean.isEmpty()) {
			    request.getSession().setAttribute(
			            "errorMessage",
			            "Invoice details not found.");
			    dispatcher.forward(request, response);
			    return;
			}

			InvoiceBean invoice = invoiceBean.get(0);

			bean.setInvfaid(invoice.getInvfaid());
			bean.setVdrid(invoice.getVdrid());
			
			/*
			// Add HSN Details
			InvoiceService serviceHSN = new InvoiceService();
			InvoiceBean hsnResult = serviceHSN.addHSNDetailedInvoiceDetails(bean);
			//String control=hsnResult.getHsnid();
						
			if (hsnResult == null || hsnResult.getHsnid() == null || hsnResult.getHsnid().trim().isEmpty()) {
			    request.getSession().setAttribute("errorMessage", "HSN Details not saved.");
			    dispatcher.forward(request, response);
			    return;
			}

			bean.setHsnid(hsnResult.getHsnid());
*/
			// Add GST Details
			InvoiceService serviceGSTRate = new InvoiceService();
			InvoiceBean gstResult = serviceGSTRate.addGSTRateDetailedInvoiceDetails(bean);

			if (gstResult == null || gstResult.getGstid() == null || gstResult.getGstid().trim().isEmpty()) {
			    request.getSession().setAttribute("errorMessage", "GST Rate Details not saved.");
			    dispatcher.forward(request, response);
			    return;
			}

			bean.setGstid(gstResult.getGstid());

			// Proceed only if both IDs are available
			if (bean.getGstid() != null && !bean.getGstid().trim().isEmpty()) {

			    InvoiceService service = new InvoiceService();
			    InvoiceBean result = service.addDetailedItemSpecInvoiceDetails(bean);

			    if (result == null) {
			        request.getSession().setAttribute(
			                "errorMessage",
			                "Price list already exists or could not be saved.");
			        dispatcher.forward(request, response);
			        return;
			    }
			    request.getSession().setAttribute(
			            "successMessage",
			            "Price list submitted successfully.");
			    dispatcher.forward(request, response);
			    return;
			}
			// Safety check
			request.getSession().setAttribute(
			        "errorMessage",
			        "Unable to save invoice. HSN ID or GST ID was not generated.");
			dispatcher.forward(request, response);
		}catch (IllegalArgumentException e) {
			log.warn("Argument Missing on price list data entered: " + e.getMessage(), e);
			request.getSession().setAttribute("errorMessage", e.getMessage());
			dispatcher.forward(request, response);
		} catch (Exception e) { // Catch any other unexpected runtime exceptions
			log.error(
					"An unexpected error occurred while adding vendor price list " + e.getMessage(),
					e);
			request.getSession().setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
			dispatcher.forward(request, response);
		}
	}
}