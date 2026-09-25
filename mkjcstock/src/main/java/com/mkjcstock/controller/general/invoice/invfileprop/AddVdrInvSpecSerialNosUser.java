package com.mkjcstock.controller.general.invoice.invfileprop;

import java.io.BufferedReader;
import java.io.IOException;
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
import com.google.gson.JsonObject;
import com.mkjcstock.bean.invoice.InvoiceSerialNoBean;
import com.mkjcstock.service.invvdritemspeci.InvVdrItemSpeciService;

@WebServlet("/AddVdrInvSpecSerialNosUser")
public class AddVdrInvSpecSerialNosUser extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(AddVdrInvSpecSerialNosUser.class);

    public AddVdrInvSpecSerialNosUser() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for this URL.");
        log.warn("GET request attempted on AddVdrInvSerialNos, which only supports POST.");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        InvVdrItemSpeciService invVdrItemService = new InvVdrItemSpeciService();
        
        String jspPath = "/WEB-INF/portal/vdrinvoicefilereaderuser.jsp";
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
            request.getSession().setAttribute("errorMessage", "Invalid payload request received.");
            dispatcher.forward(request, response);
            return;
        }

        // --- 3. RETRIEVE UTILITY PARAMETERS ---
        String acadid = dataObject.has("giacadid") && !dataObject.get("giacadid").isJsonNull() ? dataObject.get("giacadid").getAsString().trim() : "";
        String depid = dataObject.has("gidepid") && !dataObject.get("gidepid").isJsonNull() ? dataObject.get("gidepid").getAsString().trim() : "";
        String qureid = dataObject.has("giqureid") && !dataObject.get("giqureid").isJsonNull() ? dataObject.get("giqureid").getAsString().trim() : "";
        String genitemid = dataObject.has("gigenitemid") && !dataObject.get("gigenitemid").isJsonNull() ? dataObject.get("gigenitemid").getAsString().trim() : "";
        String qupreid = dataObject.has("giqupreid") && !dataObject.get("giqupreid").isJsonNull() ? dataObject.get("giqupreid").getAsString().trim() : "";
        String rawSerialNos = dataObject.has("rawSerialNos") && !dataObject.get("rawSerialNos").isJsonNull() ? dataObject.get("rawSerialNos").getAsString().trim() : "";
        String qupripid=dataObject.has("qupripid") && !dataObject.get("qupripid").isJsonNull() ? dataObject.get("qupripid").getAsString().trim():"";
        String gitpid=dataObject.has("gitpid") && !dataObject.get("gitpid").isJsonNull() ? dataObject.get("gitpid").getAsString().trim():"";
        String invitpropid=dataObject.has("invitpropid") && !dataObject.get("invitpropid").isJsonNull() ? dataObject.get("invitpropid").getAsString().trim():"";
        
        
        String status = "active";
        String description = "Generic Item Specification";

        try {
            // --- 4. FORM FIELD DATA VALIDATION ---
            if (acadid.isEmpty() || "null".equalsIgnoreCase(acadid)) {
                request.getSession().setAttribute("errorMessage", "Select appropriate Academic Year.");
                dispatcher.forward(request, response);
                return;
            }
            if (depid.isEmpty() || "null".equalsIgnoreCase(depid)) {
                request.getSession().setAttribute("errorMessage", "Select the appropriate department.");
                dispatcher.forward(request, response);
                return;
            }
            if (qureid.isEmpty() || "null".equalsIgnoreCase(qureid)) {
                request.getSession().setAttribute("errorMessage", "Select appropriate Quotation Number.");
                dispatcher.forward(request, response);
                return;
            }
            if (genitemid.isEmpty() || "null".equalsIgnoreCase(genitemid)) {
                request.getSession().setAttribute("errorMessage", "Select appropriate Generic Item Name.");
                dispatcher.forward(request, response);
                return;
            }
            if (qupreid.isEmpty() || "null".equalsIgnoreCase(qupreid)) {
                request.getSession().setAttribute("errorMessage", "Refresh and try again.");
                dispatcher.forward(request, response);
                return;
            }
            if (rawSerialNos.isEmpty() || "null".equalsIgnoreCase(rawSerialNos)) {
                request.getSession().setAttribute("errorMessage", "Serial Numbers cannot be empty.");
                dispatcher.forward(request, response);
                return;
            }
            
            if (qupripid.isEmpty() || "null".equalsIgnoreCase(qupripid)) {
                request.getSession().setAttribute("errorMessage", "Select the appropriate Generic Item Specification.");
                dispatcher.forward(request, response);
                return;
            }
            if (gitpid.isEmpty() || "null".equalsIgnoreCase(gitpid)) {
                request.getSession().setAttribute("errorMessage", "Select the appropriate Generic Item Specification.");
                dispatcher.forward(request, response);
                return;
            }
            
            if (invitpropid.isEmpty() || "null".equalsIgnoreCase(invitpropid)) {
                request.getSession().setAttribute("errorMessage", "Select the appropriate Generic Item Specification.");
                dispatcher.forward(request, response);
                return;
            }

            // --- 5. PARSE & PROCESS COMMA/LINE-SEPARATED SERIAL NUMBERS ---
            String[] serialTokens = rawSerialNos.split("[,\\r\\n]+");
            List<InvoiceSerialNoBean> itemPropList = new ArrayList<>();

            for (String token : serialTokens) {
                String cleanSerial = token.trim();
                if (!cleanSerial.isEmpty()) {
                    InvoiceSerialNoBean rowBean = new InvoiceSerialNoBean();
                    
                    rowBean.setAcadid(acadid);
                    rowBean.setDepid(depid);
                    rowBean.setQureid(qureid);
                    rowBean.setGenitemid(genitemid);
                    rowBean.setQupreid(qupreid); // Passed down to safely evaluate parent matching
                    rowBean.setQupripid(qupripid);
                    rowBean.setGitpid(gitpid);
                    rowBean.setSerialno(cleanSerial); 
                    rowBean.setStatus(status);
                    rowBean.setDescription(description);
                    rowBean.setUsername(settedusername);
                    rowBean.setInvitpropid(invitpropid);
                    
                    itemPropList.add(rowBean);
                }
            }

            if (itemPropList.isEmpty()) {
                request.getSession().setAttribute("errorMessage", "No valid serial numbers found to parse.");
                dispatcher.forward(request, response);
                return;
            }

            // --- 6. EXECUTE TRANSACTION SERVICE BLOCK ---
         // --- Inside your Servlet's doPost try block ---
            List<InvoiceSerialNoBean> resultList = invVdrItemService.createVdrInvGenItemPropSerialnoBatch(itemPropList);

            if (resultList != null && !resultList.isEmpty()) {
                InvoiceSerialNoBean summaryBean = resultList.get(0);
                String summaryMetrics = summaryBean.getDescription();
                
                log.info("Batch Action Completed. Metrics Report: " + summaryMetrics);
                
                String formattedMessage = "Serial numbers processed successfully! (" + summaryMetrics + ")";
                
                // Set this explicitly to the request context
                request.getSession().setAttribute("successMessage", formattedMessage);
            } else {
                request.getSession().setAttribute("errorMessage", "Failed to save data records to backend database.");
            }


        } catch (Exception e) {
            log.error("General Exception error caught within controller stream: " + e.getMessage(), e);
            request.getSession().setAttribute("errorMessage", "Error: " + e.getMessage());
        }

        dispatcher.forward(request, response);
    }
}
