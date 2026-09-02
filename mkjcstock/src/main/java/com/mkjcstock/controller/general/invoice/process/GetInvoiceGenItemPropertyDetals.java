package com.mkjcstock.controller.general.invoice.process;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.google.gson.Gson;

import com.mkjcstock.bean.general.stocksettings.assignprotoitem.PropertiesAssigningtoItemBean;
import com.mkjcstock.service.general.stocksettings.assignprotoitem.AssignPro2itemService;

@WebServlet("/GetInvoiceGenItemPropertyDetals")
public class GetInvoiceGenItemPropertyDetals extends HttpServlet {
	private static final long serialVersionUID = 1L;
	final static Logger log = LogManager.getLogger(GetInvoiceGenItemPropertyDetals.class);

	public GetInvoiceGenItemPropertyDetals() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) {
		try {
			doPost(request, response);
		} catch (IOException e) {
			log.error(e);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

		String deptid = request.getParameter("depid");
		String genitemid = request.getParameter("genitemidvalue");
		String qupreid=request.getParameter("getvqupreid");
		//System.out.println("this is controller genitem id "+genitemid);

		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
		response.setHeader("Pragma", "no-cache");
		response.setDateHeader("Expires", 0);

		PropertiesAssigningtoItemBean bean = new PropertiesAssigningtoItemBean();
		bean.setDepid(deptid);
		bean.setGenitemid(genitemid);
		bean.setQupreid(qupreid);
		//System.out.println("selected Generic item value is "+genitemid);
		AssignPro2itemService service = new AssignPro2itemService();
		Gson gson = new Gson();

		try {
			List<PropertiesAssigningtoItemBean> values = service.getInvioceIndiGenItemProperties(bean);
			/*
			 * for (PropertiesAssigningtoItemBean value : values) {
			 * System.out.println(value.getPropertyname());
			 * System.out.println(value.getProsid()); }
			 */
			response.getWriter().write(gson.toJson(values));
			log.info("Returned {} records", values.size());
		} catch (Exception e) {
			log.error("Error fetching properties", e);
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			response.getWriter().write(gson.toJson(new ErrorResponse("Failed to load properties")));
		}
	}

	private static class ErrorResponse {
		String message;
		ErrorResponse(String message) {
			this.message = message;
		}
	}
}

/*
 * user click to save var propertyList = [];
 * 
 * $(".propertyValue").each(function () {
 * 
 * propertyList.push({ prosid: $(this).data("prosid"), gitpid:
 * $(this).data("gitpid"), value: $(this).val() });
 * 
 * });
 * 
 * console.log(propertyList);
 */

