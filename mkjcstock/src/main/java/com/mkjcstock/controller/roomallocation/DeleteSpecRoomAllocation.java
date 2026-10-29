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

@WebServlet("/DeleteSpecRoomAllocation")
public class DeleteSpecRoomAllocation extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log =
            LogManager.getLogger(DeleteSpecRoomAllocation.class);
    public DeleteSpecRoomAllocation() {
        super();
    }
    @Override
    protected void doPost(HttpServletRequest request,HttpServletResponse response)
            throws ServletException, IOException {
    	RoomAllocationService qualityCheckService = new RoomAllocationService();
    	RoomAllocationBean bean = new RoomAllocationBean();
        String aspsrlid = request.getParameter("getaspsrlid");
        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");
        try {
            bean.setAspsrlid(aspsrlid);
            log.debug("Deletion of Already allotted (Custom Build) item to the room request is received. aspsrlid",aspsrlid);
            String status =	qualityCheckService.deleteSpecAllottedItem(bean);
            log.debug("Deletion of Already allotted (Custom Build) item to the room request is received status is",aspsrlid,status);
            response.getWriter().write(status);
        } catch (Exception e) {
            log.error("Unexpected error while deleting Already allotted (Custom Build) aspsrlid",aspsrlid,e);
            response.getWriter().write("SYSTEM_ERROR");
        }
    }
}