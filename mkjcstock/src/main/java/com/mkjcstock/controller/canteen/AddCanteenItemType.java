package com.mkjcstock.controller.canteen;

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

@WebServlet("/AddCanteenItemType")
public class AddCanteenItemType extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(AddCanteenItemType.class);
    private static final String JSP_PATH = "/WEB-INF/portal/addtheitem.jsp";
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
        HttpSession session = request.getSession();
        String itemName = trim(request.getParameter("setitemname"));
        String description = trim(request.getParameter("description"));
        try {
            if (itemName.isEmpty() || "null".equalsIgnoreCase(itemName)) {
                session.setAttribute("errorMessage", "Enter Appropriate Item Name.");
                dispatcher.forward(request, response);
                return;
            }
            if (description.isEmpty() || "null".equalsIgnoreCase(description)) {
                session.setAttribute("errorMessage","Enter proper canteen item description.");
                dispatcher.forward(request, response);
                return;
            }
            ItemBean bean = new ItemBean();
            bean.setItemname(itemName);
            bean.setDescription(description);
            bean.setStatus("active");
            CanteenItemTypeService service = new CanteenItemTypeService();
            ItemBean result = service.addCanteenItemTypeDetails(bean);
            if (result != null && result.getItemid() != null) {
                log.info("Successfully added Canteen Item: {}", result.getItemid());
                session.setAttribute("successMessage","Canteen Item (" + result.getItemid()+ ") added successfully!"
                );
            } else {
                session.setAttribute("errorMessage",
                        "Failed to add Canteen Item. It may already exist."
                );
            }
            dispatcher.forward(request, response);
        } catch (IllegalArgumentException e) {
            log.warn("Validation error while adding Canteen Item: {}",
                    e.getMessage(), e);
            session.setAttribute("errorMessage", e.getMessage());
            dispatcher.forward(request, response);
        } catch (Exception e) {
            log.error("Unexpected error while adding Canteen Item", e);
            session.setAttribute("errorMessage","A database or application error occurred. Please try again later."
            );
            dispatcher.forward(request, response);
        }
    }
    private static String trim(String value) {
        return value == null ? "" : value.trim();
    }
}