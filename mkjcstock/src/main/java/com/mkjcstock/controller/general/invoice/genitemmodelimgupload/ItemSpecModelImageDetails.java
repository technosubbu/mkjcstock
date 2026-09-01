package com.mkjcstock.controller.general.invoice.genitemmodelimgupload;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.google.gson.Gson;
import com.mkjcstock.bean.general.accounts.settings.IncomExpendSettingsBean;
import com.mkjcstock.service.general.accounts.settings.IncExpenSettngsService;

@WebServlet("/ItemSpecModelImageDetails")
public class ItemSpecModelImageDetails extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(ItemSpecModelImageDetails.class); 

    public ItemSpecModelImageDetails() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        IncExpenSettngsService service = new IncExpenSettngsService();
        Gson gson = new Gson(); 
        
        try {
            String getacadeid = request.getParameter("acadid");
            String getdepid = request.getParameter("depid");
            String qureid = request.getParameter("getqureid");
            
            IncomExpendSettingsBean bbean = new IncomExpendSettingsBean();
            bbean.setDepid(getdepid);
            bbean.setAcadid(getacadeid);
            bbean.setQureid(qureid);
                        
            List<IncomExpendSettingsBean> listvalue = service.getGenItemSpecModelImagesList(bbean);
            String jsonOutput = gson.toJson(listvalue); 
            
            response.getWriter().write(jsonOutput);
            log.info("Successfully returned " + listvalue.size() + " records as JSON.");
        } catch (Exception e) {
            log.error("Unexpected error fetching image details: " + e.getMessage(), e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); 
            response.getWriter().write(gson.toJson("An unexpected error occurred: " + e.getMessage()));
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // FIX: Route POST requests to your doGet method handler to prevent crashes
        doGet(request, response);
    }
}
