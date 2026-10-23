package com.mkjcstock.controller.roomallocation;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.bean.roomallocation.RoomAllocationBean;
import com.mkjcstock.service.roomallocation.RoomAllocationService;

@WebServlet("/DeleteRoomAllocation")
public class DeleteRoomAllocation extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log =
            LogManager.getLogger(DeleteRoomAllocation.class);
    public DeleteRoomAllocation() {
        super();
    }
    @Override
    protected void doPost(HttpServletRequest request,HttpServletResponse response)
            throws ServletException, IOException {
    	RoomAllocationService qualityCheckService = new RoomAllocationService();
    	RoomAllocationBean bean = new RoomAllocationBean();
        String grialid = request.getParameter("getgrialid");
        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");
        try {
            bean.setGrialid(grialid);
            log.debug("Deletion of Already allotted item to the room request is received. grialid: {}",grialid);
            String status =	qualityCheckService.deleteAllottedItem(bean);
            log.debug("Deletion of Already allotted item to the room request is received statu is",grialid,status);
            response.getWriter().write(status);
        } catch (Exception e) {
            log.error("Unexpected error while deleting Already allotted grialid",grialid,e);
            response.getWriter().write("SYSTEM_ERROR");
        }
    }
}