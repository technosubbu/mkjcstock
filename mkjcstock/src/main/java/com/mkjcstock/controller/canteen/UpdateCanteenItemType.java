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

@WebServlet("/UpdateCanteenItemType")
public class UpdateCanteenItemType extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(UpdateCanteenItemType.class);
    private static final String EDIT_JSP_PATH = "/WEB-INF/portal/scheduletype.jsp";

    public UpdateCanteenItemType() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
    	CanteenItemTypeService inexService = new CanteenItemTypeService();
        ItemBean bean = new ItemBean();
        HttpSession session = request.getSession();

        String gitemid = request.getParameter("gitemid");
        log.debug("Controller received item name update request. Parameter item id: {}", gitemid);
        try {
            // 1. Map identity keys and text metadata fields
            bean.setItemid(gitemid);
            bean.setItemname(request.getParameter("gitemname"));
            bean.setDescription(request.getParameter("udescription"));
            bean.setStatus(request.getParameter("ustatus"));
            log.trace("Form parameters successfully parsed into bean instance for item id: {}", gitemid);
        boolean updateSuccess = inexService.updateCanteenItemType(bean);
            if (updateSuccess) {
                log.info("Controller: Schedule type transaction committed successfully for item id: {}", gitemid);
                session.setAttribute("successMessage", " item name details updated successfully!");
            } else {
                log.warn("Controller: Service layer failed to update invoice or rolled back for item id: {}", gitemid);
                session.setAttribute("errorMessage", "Failed to update item name details. Please verify your inputs.");
            }
        } catch (Exception e) {
            log.error("Controller: Unexpected failure processing invoice update runtime loop for item id: {}", gitemid, e);
            session.setAttribute("errorMessage", "A system error occurred. Changes were safely discarded.");
        } finally {
            log.trace("Controller routing output redirect context execution back to target JSP.");
            RequestDispatcher dispatcher = request.getRequestDispatcher(EDIT_JSP_PATH);
            dispatcher.forward(request, response);
        }
    }
}