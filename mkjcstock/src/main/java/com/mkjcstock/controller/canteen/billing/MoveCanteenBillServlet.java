package com.mkjcstock.controller.canteen.billing;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.google.gson.Gson;
import com.mkjcstock.bean.canteen.ItemBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.service.canteen.CanteenItemTypeService;
@WebServlet("/MoveCanteenBillServlet")
public class MoveCanteenBillServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

    	ItemBean value=new ItemBean();
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
       
        Gson gson = new Gson();
        HttpSession session1 = request.getSession();
		String username = session1.getAttribute("username") instanceof String
				? (String) session1.getAttribute("username") : "unknown";
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write(
                gson.toJson(new Response(false, 0, "Session expired. Please login again."))
            );
            return;
        }
        Connection con = null;
        try {
            con = new DBConnection().getconnection();
            value.setUsername(username);
            // Call only Service layer
            CanteenItemTypeService service = new CanteenItemTypeService();

            int billno = service.moveTempBillToPermanent(con,value);

            if (billno > 0) {

                response.getWriter().write(
                    gson.toJson(new Response(
                        true,
                        billno,
                        "Bill moved successfully."
                    ))
                );

            } else {

                response.getWriter().write(
                    gson.toJson(new Response(
                        false,
                        0,
                        "No temporary bill entries found."
                    ))
                );
            }

        } catch (SQLException e) {

            e.printStackTrace();

            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

            response.getWriter().write(
                gson.toJson(new Response(
                    false,
                    0,
                    "Database error while moving bill."
                ))
            );

        } catch (Exception e) {

            e.printStackTrace();

            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

            response.getWriter().write(
                gson.toJson(new Response(
                    false,
                    0,
                    "Unable to move bill."
                ))
            );

        } finally {

            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}