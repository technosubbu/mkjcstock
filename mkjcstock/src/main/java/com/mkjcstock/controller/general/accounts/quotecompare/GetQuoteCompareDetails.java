package com.mkjcstock.controller.general.accounts.quotecompare;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.google.gson.Gson;
import com.mkjcstock.bean.pricelist.plcomparison.PLComparisonBean;
import com.mkjcstock.service.pricelistcomparison.QuotePriceListComparisonService;

@WebServlet("/GetQuoteCompareDetails")
public class GetQuoteCompareDetails extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log = LogManager.getLogger(GetQuoteCompareDetails.class);

    public GetQuoteCompareDetails() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        Gson gson = new Gson();
        QuotePriceListComparisonService service = new QuotePriceListComparisonService();

        try {

            String acadid = request.getParameter("getacadid");
            String depid = request.getParameter("getdepid");
            String qureid = request.getParameter("getqureid");
           
            PLComparisonBean bean = new PLComparisonBean();
            
            bean.setAcadid(acadid);
            bean.setDepid(depid);
            bean.setQureid(qureid);
            
            List<PLComparisonBean> list =
                    service.getVdrBasPricLstComparisonDetails(bean);

            String jsonOutput = gson.toJson(list);

            response.getWriter().write(jsonOutput);

            log.info("Vendor Price Comparison Details Returned : {}", list.size());

        } catch (Exception e) {

            log.error("Error while fetching vendor comparison details", e);

            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

            try {
                response.getWriter().write(gson.toJson(
                        "An unexpected error occurred : " + e.getMessage()));
            } catch (IOException ex) {
                log.error(ex.getMessage(), ex);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response) throws IOException {

        doGet(request, response);
    }
}