package com.mkjcstock.controller.general.invoice.invfileprop;

import java.io.BufferedReader;
import java.io.IOException;
import java.sql.SQLException;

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
import com.mkjcstock.utility.amount.getamtnumbers.GetNumbersFrmtParser;

@WebServlet("/AddVdrInvoiceInformation")
public class AddVdrInvoiceInformation extends HttpServlet {
    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(AddVdrInvoiceInformation.class);

    public AddVdrInvoiceInformation() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for this URL.");
        log.warn("GET request attempted on AddVdrInvSerialNos, which only supports POST.");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String jspPath = "/WEB-INF/portal/vdrinvoicefilereader.jsp";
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
      
        String qupreid = dataObject.has("giqupreid") && !dataObject.get("giqupreid").isJsonNull() ? dataObject.get("giqupreid").getAsString().trim() : "";
        String invoiceno = dataObject.has("giinvoiceno") && !dataObject.get("giinvoiceno").isJsonNull() ? dataObject.get("giinvoiceno").getAsString().trim() : "";
        String invoicedate = dataObject.has("giinvoicedate") && !dataObject.get("giinvoicedate").isJsonNull() ? dataObject.get("giinvoicedate").getAsString().trim() : "";
        String invqty = dataObject.has("giinvqty") && !dataObject.get("giinvqty").isJsonNull() ? dataObject.get("giinvqty").getAsString().trim() : "";
        String grdtotal = dataObject.has("gigrdtotal") && !dataObject.get("gigrdtotal").isJsonNull() ? dataObject.get("gigrdtotal").getAsString().trim() : "";
        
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
            if (qupreid.isEmpty() || "null".equalsIgnoreCase(qupreid)) {
                request.getSession().setAttribute("errorMessage", "Refresh and try again.");
                dispatcher.forward(request, response);
                return;
            }
            if (invoiceno.isEmpty() || "null".equalsIgnoreCase(invoiceno)) {
                request.getSession().setAttribute("errorMessage", "Vendor Invoice's Number cannot be empty.");
                dispatcher.forward(request, response);
                return;
            }
            if (invoicedate.isEmpty() || "null".equalsIgnoreCase(invoicedate)) {
                request.getSession().setAttribute("errorMessage", "Vendor Invoice's Date cannot be empty.");
                dispatcher.forward(request, response);
                return;
            }
            if (invqty.isEmpty() || "null".equalsIgnoreCase(invqty)) {
                request.getSession().setAttribute("errorMessage", "Vendor Invoice's Quantity cannot be empty.");
                dispatcher.forward(request, response);
                return;
            }
            if (grdtotal.isEmpty() || "null".equalsIgnoreCase(grdtotal)) {
                request.getSession().setAttribute("errorMessage", "Vendor Invoice's grand total cannot be empty.");
                dispatcher.forward(request, response);
                return;
            }
                    InvoiceSerialNoBean rowBean = new InvoiceSerialNoBean();
                    rowBean.setAcadid(acadid);
                    rowBean.setDepid(depid);
                    rowBean.setQureid(qureid);
                    rowBean.setQupreid(qupreid); 
                    rowBean.setInvoiceno(invoiceno);
                    rowBean.setInvdate(invoicedate);
                    rowBean.setInvqty(invqty);
                    rowBean.setInvgrdtotal(GetNumbersFrmtParser.extractAndParseAmount(grdtotal));
                    rowBean.setStatus(status);
                    rowBean.setDescription(description);
                    rowBean.setUsername(settedusername);
                    
                    InvVdrItemSpeciService vdrInvService=new InvVdrItemSpeciService();
                    InvoiceSerialNoBean invoiceBean = vdrInvService.addVendorInvoiceInformationDetails(rowBean);
                                  
                 // --- Process Service Response ---
                    if (invoiceBean != null && invoiceBean.getVdrinvid() != null) {
                        log.info("Successfully added Vendor Invoice informations " + invoiceBean.getVdrinvid());
                        request.getSession().setAttribute("successMessage","Invoice Information ("+invoiceBean.getVdrinvid() + ") added successfully!");
                        // No redirect here because you are forwarding to a JSP for display
                        dispatcher.forward(request, response);
                    } else {
                        // This block handles cases where service doesn't throw but fails (e.g., DB insertion failed silently)
                        log.error("Failed to create Vendor Invoice informations :, "
                        		+ "service returned null or unpopulated bean for name: " + invoiceno);
                        request.getSession().setAttribute("errorMessage", "Failed to add Vendor Invoice informations:"
                        		+ invoiceno+" already exists Please try again.");
                        dispatcher.forward(request, response);
                    }
                } catch (IllegalArgumentException e) {
                    // Catches validation errors or other specific business logic errors from the service layer
                    log.warn("Validation error during Vendor Invoice informations: creation: " + e.getMessage(), e);
                    request.getSession().setAttribute("errorMessage", e.getMessage());
                    dispatcher.forward(request, response);
                } catch (SQLException e) { // Explicitly catch SQLException if your service might throw it
                    log.error("Database error occurred while adding Vendor Invoice informations: '" + invoiceno + "': " + e.getMessage(), e);
                    request.getSession().setAttribute("errorMessage", "A database error occurred. "
                    		+ "Please try again later or contact support.");
                    dispatcher.forward(request, response);
                } catch (Exception e) { // Catch any other unexpected runtime exceptions
                    log.error("An unexpected error occurred while adding Vendor Invoice informations: '" + invoiceno + "': " + e.getMessage(), e);
                    request.getSession().setAttribute("errorMessage", 
                    		"An unexpected error occurred. Please contact support.");
                    dispatcher.forward(request, response);
                }
                }
}