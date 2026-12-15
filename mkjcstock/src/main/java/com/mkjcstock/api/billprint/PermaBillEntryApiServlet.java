package com.mkjcstock.api.billprint;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.mkjcstock.bean.canteen.ItemBean;
import com.mkjcstock.service.canteen.CanteenItemTypeService;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class PermaBillEntryApiServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private Gson gson;
    private CanteenItemTypeService service;
    @Override
    public void init() {

        gson = new Gson();
        service = new CanteenItemTypeService();
    }
    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {

            String datevalue = request.getParameter("datevalue");
            String itemid = request.getParameter("itemid");
            String status = request.getParameter("status");
            String billno = request.getParameter("billno");
            String username = request.getParameter("username");

            ItemBean bean = new ItemBean();

            bean.setDatevalue(datevalue);
            bean.setItemid(itemid);
            bean.setStatus(status);
            bean.setBillno(billno);
            bean.setUsername(username);

            List<ItemBean> list =
                    service.getPermaBillEntryDetailsforAdmin(bean);

            if (list == null) {

                response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

                response.getWriter().write(
                    gson.toJson(Map.of(
                        "success", false,
                        "message", "Unable to retrieve bill details"
                    ))
                );

                return;
            }

            response.setStatus(HttpServletResponse.SC_OK);

            response.getWriter().write(
                gson.toJson(Map.of(
                    "success", true,
                    "count", list.size(),
                    "data", list
                ))
            );

        } catch (Exception e) {

            getServletContext().log(
                "Permanent bill API error", e);

            response.setStatus(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

            response.getWriter().write(
                gson.toJson(Map.of(
                    "success", false,
                    "message", "Internal server error"
                ))
            );
        }
    }
}
