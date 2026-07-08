package com.mkjcstock.controller.general.accounts.quoteprep;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.quotation.register.QuotationRegisterBean;
import com.mkjcstock.service.quotation.quotationregister.QuotationRegisterService;

@WebServlet("/GetQuotationRegisterInfoDetails")
public class GetQuotationRegisterInfoDetails extends HttpServlet {

	private static final long serialVersionUID = 1L;
	final static Logger log = LogManager.getLogger(GetQuotationRegisterInfoDetails.class);

	private QuotationRegisterService service = new QuotationRegisterService();

	public GetQuotationRegisterInfoDetails() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		String acadid = request.getParameter("gacadid");
		String depid = request.getParameter("gdepid");
		
		QuotationRegisterBean bean = new QuotationRegisterBean();

		bean.setAcadid(acadid);
		bean.setDepid(depid);

		List<QuotationRegisterBean> list = service.getAllQuotationNumberlist(bean);

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		if (list == null || list.isEmpty()) {
			out.println("<tr><td colspan='5' class='text-center text-danger'>No Records Found</td></tr>");
			return;
		}

		int i = 1;
		for (QuotationRegisterBean sb : list) {
			out.println("<tr>");
			out.println("<td>" + (i++) + "</td>");
			out.println("<td>" + sb.getAcademicyear() + "</td>");
			out.println("<td>" + sb.getDepartment() + "</td>");
			out.println("<td>" + sb.getRoomnumber() +"("+sb.getRoompurpose() + ")</td>");
			out.println("<td>" + sb.getQuotationno() + "</td>");
			out.println("<td><a href='javascript:void(0)' class='view-pdf-btn'"
					+ "style='text-decoration:underline; color:#0d6efd;cursor:pointer;' "
					+ "data-depcode="+sb.getDepcode() +" "+ 
					" data-file="+ sb.getFilename()+">Requirement</a> and "
							+ " <a href='javascript:void(0)' class='btn btn-default'" 
					+"style='text-decoration: underline; color: #0d6efd; cursor: pointer;'"
							+"data-toggle='modal' data-target='#viewquotationprep-modal'"
					+"id="+sb.getQureid()+" "+ "onclick='prevofquoteprep(this.id)' >"
							+ "Preparations </a></td>");
			
			out.println("<td>" + sb.getTotalamount() + "</td>");

			 out.println("<td><button class='btn btn-light' id="+ sb.getQureid()
			 			+ " onclick='downindiquotereg(this.id)'>"+
					 "<i class='fas fa-file-pdf'></i> PDF"+
				"</button></td>");

			out.println("</tr>");
		}
	}
}
