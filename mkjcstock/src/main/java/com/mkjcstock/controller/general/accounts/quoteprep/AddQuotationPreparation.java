package com.mkjcstock.controller.general.accounts.quoteprep;

import java.io.BufferedReader;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean;
import com.mkjcstock.service.quotation.quoteprep.QuotationPreparationService;

@WebServlet("/AddQuotationPreparation")
public class AddQuotationPreparation extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(AddQuotationPreparation.class);
    
    public AddQuotationPreparation() {
        super();
    }
       
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for this URL.");
        log.warn("GET request attempted on AddQuotationPreparation, which only supports POST.");
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        QuotationPreparationService quotePrepService = new QuotationPreparationService();
        
        String jspPath = "/WEB-INF/portal/quotepreparation.jsp"; 
        RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
        HttpSession sessionobj = request.getSession(false);
        String settedusername = (sessionobj != null) ? (String) sessionobj.getAttribute("username") : "unknownUser";
        
        // --- 1. READ JSON PAYLOAD ---
        StringBuilder jsonBuffer = new StringBuilder();
        String line;
        try (BufferedReader reader = request.getReader()) {
            while ((line = reader.readLine()) != null) {
                jsonBuffer.append(line);
            }
        } catch (Exception e) {
            log.error("Error reading JSON stream: " + e.getMessage());
        }

        // --- 2. PARSE THE JSON OBJECT ---
        Gson gson = new Gson();
        JsonObject dataObject = null;
        try {
            dataObject = gson.fromJson(jsonBuffer.toString(), JsonObject.class);
        } catch (Exception e) {
            log.error("Parsing failed. Invalid JSON layout received.");
        }

        if (dataObject == null) {
            request.setAttribute("errorMessage", "Invalid payload request received.");
            dispatcher.forward(request, response);
            return;
        }

        // --- 3. RETRIEVE UTILITY PARAMETERS ---
        String acadid = dataObject.has("acadid") && !dataObject.get("acadid").isJsonNull() ? dataObject.get("acadid").getAsString().trim() : "";
        String depid = dataObject.has("depid") && !dataObject.get("depid").isJsonNull() ? dataObject.get("depid").getAsString().trim() : "";
        String iadpid = dataObject.has("iadpid") && !dataObject.get("iadpid").isJsonNull() ? dataObject.get("iadpid").getAsString().trim() : "";
        String totquan = dataObject.has("totquan") && !dataObject.get("totquan").isJsonNull() ? dataObject.get("totquan").getAsString().trim() : "";
        String unitprice = dataObject.has("unitprice") && !dataObject.get("unitprice").isJsonNull() ? dataObject.get("unitprice").getAsString().trim() : "";
        String totamt = dataObject.has("totamt") && !dataObject.get("totamt").isJsonNull() ? dataObject.get("totamt").getAsString().trim() : "";
        
        String status = "active"; 
        String description = "Stock item update validation"; 

        try {
            // --- 4. FORM FIELD DATA VALIDATION ---
            if (acadid.isEmpty() || "null".equalsIgnoreCase(acadid)) {
                request.setAttribute("errorMessage", "Select appropriate Academic Year.");
                dispatcher.forward(request, response);
                return; 
            } 
            if (depid.isEmpty() || "null".equalsIgnoreCase(depid)) { 
                request.setAttribute("errorMessage", "Select the appropriate department."); 
                dispatcher.forward(request, response); 
                return; 
            }
            if (iadpid.isEmpty() || "null".equalsIgnoreCase(iadpid)) { 
                request.setAttribute("errorMessage", "Select or Enter appropriate Item."); 
                dispatcher.forward(request, response); 
                return; 
            }
            if (totquan.isEmpty() || "null".equalsIgnoreCase(totquan)) { 
                request.setAttribute("errorMessage", "Enter the total quantity."); 
                dispatcher.forward(request, response); 
                return; 
            }
            if (unitprice.isEmpty() || "null".equalsIgnoreCase(unitprice)) { 
                request.setAttribute("errorMessage", "Enter appropriate unit price."); 
                dispatcher.forward(request, response); 
                return; 
            }
            if (totamt.isEmpty() || "null".equalsIgnoreCase(totamt)) { 
                request.setAttribute("errorMessage", "Check the total quantity and unit price."); 
                dispatcher.forward(request, response); 
                return; 
            }
            
            // --- 5. PROCESS THE PROPERTIES ARRAY ---
            if (dataObject.has("appropriatetyList") && dataObject.get("appropriatetyList").isJsonArray()) {
                JsonArray itemsArray = dataObject.getAsJsonArray("appropriatetyList");
                
                if (itemsArray.isEmpty()) {
                    request.setAttribute("errorMessage", "The property items table cannot be empty.");
                    dispatcher.forward(request, response);
                    return;
                }

                // Create a list to collect all bean items for a single transactional push
                List<QuotationPreparationBean> quotationList = new ArrayList<>();

                // Loop through every property row from the frontend table to build beans
                for (int i = 0; i < itemsArray.size(); i++) {
                    JsonObject itemObj = itemsArray.get(i).getAsJsonObject();
                    
                    String prosid = itemObj.has("prosid") ? itemObj.get("prosid").getAsString().trim() : "";
                    String gitpid = itemObj.has("gitpid") ? itemObj.get("gitpid").getAsString().trim() : "";
                    String itemValue = itemObj.has("value") ? itemObj.get("value").getAsString().trim() : "";
                    
                    if (itemValue.isEmpty() || "null".equalsIgnoreCase(itemValue)) {
                        request.setAttribute("errorMessage", "All property values must be completely filled.");
                        dispatcher.forward(request, response);
                        return;
                    }
                    
                    QuotationPreparationBean rowBean = new QuotationPreparationBean();
                    rowBean.setAcadid(acadid);
                    rowBean.setDepid(depid);
                    rowBean.setIadpid(iadpid);
                    rowBean.setTotalquantity(totquan);
                    rowBean.setUnitprice(unitprice);
                    rowBean.setTotalamount(totamt); 
                    rowBean.setUsername(settedusername);
                    rowBean.setDescription(description);
                    rowBean.setStatus(status);
                    
                    rowBean.setProsid(prosid);
                    rowBean.setGitpid(gitpid);
                    rowBean.setPropvalue(itemValue);
                    
                    rowBean.setQureid(null); 
                    rowBean.setAsusdeid(null);
                    rowBean.setGenitemid(null);

                    quotationList.add(rowBean);
                }

                // --- 6. EXECUTE TRANSACTION AS A SINGLE BATCH ---
                List<QuotationPreparationBean> savedBeans = quotePrepService.createNewPreparationBatch(quotationList);
                
                if (savedBeans != null && !savedBeans.isEmpty()) {
                    log.info("Successfully added all rows to Quotation Preparation via single transaction.");
                    request.setAttribute("successMessage", "Quotation added successfully!");
                    dispatcher.forward(request, response);
                } else {
                    request.setAttribute("errorMessage", "Failed to save the quotation details. Please try again.");
                    dispatcher.forward(request, response);
                }

            } else {
                request.setAttribute("errorMessage", "Missing property configuration parameters.");
                dispatcher.forward(request, response);
            }
            
        } catch (SQLException e) { 
            log.error("Database error occurred while adding Quotation Register: " + e.getMessage(), e);
            request.setAttribute("errorMessage", "A database error occurred. Your changes were safely rolled back.");
            dispatcher.forward(request, response);
        } catch (Exception e) { 
            log.error("An unexpected error occurred: " + e.getMessage(), e);
            request.setAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
            dispatcher.forward(request, response);
        }
    }
}