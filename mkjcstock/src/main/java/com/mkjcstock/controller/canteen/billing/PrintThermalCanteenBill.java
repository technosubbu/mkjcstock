package com.mkjcstock.controller.canteen.billing;

import java.io.IOException;
import java.util.List;
import com.mkjcstock.bean.canteen.ItemBean;
import com.mkjcstock.service.canteen.CanteenItemTypeService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/PrintThermalCanteenBill")
public class PrintThermalCanteenBill extends HttpServlet {
    private static final long serialVersionUID = 1L;
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String billno = request.getParameter("billno");
            System.out.println("Print Bill Number: " + billno);
            if (billno == null || billno.trim().isEmpty()) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Bill number is required");
                return;
            }
            ItemBean searchBean = new ItemBean();
            searchBean.setBillno(billno.trim());
            CanteenItemTypeService service =
                    new CanteenItemTypeService();
            List<ItemBean> billList =
                    service.getPermaBillEntryDetails(searchBean);
            if (billList != null && !billList.isEmpty()) {
                request.setAttribute("billDetails", billList.get(0));
                request.getRequestDispatcher(
                    "/WEB-INF/portal/thermalprintpermabill.jsp"
                ).forward(request, response);
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "Bill details not found");
            }
        } catch (Exception e) {

            getServletContext().log(
                    "Error printing permanent bill", e);

            throw new ServletException(e);
        }
    }
}
