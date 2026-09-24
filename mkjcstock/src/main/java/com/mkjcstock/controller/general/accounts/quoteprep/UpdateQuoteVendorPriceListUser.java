package com.mkjcstock.controller.general.accounts.quoteprep;

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;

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
import com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean;
import com.mkjcstock.service.quotation.quoteprep.itemquotepreparation.QuotationPreparationService;

@WebServlet("/UpdateQuoteVendorPriceListUser")
public class UpdateQuoteVendorPriceListUser extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(UpdateQuoteVendorPriceListUser.class);
    public UpdateQuoteVendorPriceListUser() {
        super();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED,
                "GET method is not supported for this URL.");
        log.warn("GET request attempted on UpdateQuotePricelist.");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        QuotationPreparationService service = new QuotationPreparationService();

        String jspPath = "/WEB-INF/portal/editquotepricelistprepuser.jsp";
        RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);

        HttpSession session = request.getSession(false);
        String username = session != null
                ? (String) session.getAttribute("username")
                : "Unknown User";

        StringBuilder jsonBuffer = new StringBuilder();
        try (BufferedReader reader = request.getReader()) {
            String line;
            while ((line = reader.readLine()) != null) {
                jsonBuffer.append(line);
            }
        } catch (Exception e) {
            log.error("Error reading request payload.", e);
            request.getSession().setAttribute("errorMessage",
                    "Unable to read request.");
            dispatcher.forward(request, response);
            return;
        }
        Gson gson = new Gson();
        JsonObject jsonObject = null;
        try {
            jsonObject = gson.fromJson(jsonBuffer.toString(), JsonObject.class);
        } catch (Exception e) {
            log.error("Invalid JSON payload.", e);
            request.getSession().setAttribute("errorMessage",
                    "Invalid request payload.");
            dispatcher.forward(request, response);
            return;
        }
        if (jsonObject == null) {

            request.getSession().setAttribute("errorMessage",
                    "Request data is missing.");

            dispatcher.forward(request, response);

            return;
        }

        String stockqty = jsonObject.has("stockQty") && !jsonObject.get("stockQty").isJsonNull() ? jsonObject.get("stockQty").getAsString().trim() : "";
		String stockunit = jsonObject.has("stockUnit") && !jsonObject.get("stockUnit").isJsonNull() ? jsonObject.get("stockUnit").getAsString().trim() : "";
		String unitprice = jsonObject.has("mrpvalue") && !jsonObject.get("mrpvalue").isJsonNull() ? jsonObject.get("mrpvalue").getAsString().trim() : "";
        
		  
    	// Safe Financial Mathematics Based on Unit Processing
		BigDecimal validatedUnitPrice = BigDecimal.ZERO;
		BigDecimal validatedTotalAmount = BigDecimal.ZERO;

		try {
			BigDecimal rawQty = stockqty.isEmpty() ? BigDecimal.ZERO : new BigDecimal(stockqty);
			BigDecimal basePrice = unitprice.isEmpty() ? BigDecimal.ZERO : new BigDecimal(unitprice);
			
			String unitLower = stockunit.toLowerCase().trim();
			
			switch (unitLower) {
				case "gms":
					// Example Calculation: converts '20 gms' into a multiplier factor of 0.20
					BigDecimal gmsFactor = rawQty.divide(new BigDecimal("1000"), 4, RoundingMode.HALF_UP);
					validatedTotalAmount = gmsFactor.multiply(basePrice);
					break;
					
				case "kgs":
				case "ltr":
				case "nos":
				case "mtr":
				case "ft":
				default:
					// Standard execution strategy: Total = Qty * Price
					validatedTotalAmount = rawQty.multiply(basePrice);
					break;
			}
			
			validatedUnitPrice = basePrice;
			
			// Standard financial scaling strategy (2 decimal places)
			validatedTotalAmount = validatedTotalAmount.setScale(2, RoundingMode.HALF_UP);
			
		} catch (NumberFormatException e) {
			request.getSession().setAttribute("errorMessage", "Provide valid numerical pricing and total amounts.");
			dispatcher.forward(request, response);
			return;
		} catch (ArithmeticException e) {
			log.error("Math compilation exception on unit processor: " + e.getMessage());
			request.getSession().setAttribute("errorMessage", "Calculation anomaly detected. Please review entry inputs.");
			dispatcher.forward(request, response);
			return;
		}
		
		
        QuotationPreparationBean bean = new QuotationPreparationBean();

        bean.setQplid(getValue(jsonObject, "qplid"));
        bean.setDatevalue(getValue(jsonObject, "datevalue"));
        bean.setMrpvalue(getValue(jsonObject, "mrpvalue"));
        bean.setTotalquantity(getValue(jsonObject, "totalquantity"));
        //bean.setTotalamount(getValue(jsonObject, "totalamount"));
        bean.setTotalamount(validatedTotalAmount.toPlainString());
        bean.setDiscount(getValue(jsonObject, "discount"));
        bean.setFinalamount(getValue(jsonObject, "finalamount"));
        bean.setTechspecs(getValue(jsonObject, "techspecs"));
        bean.setWarrentyterms(getValue(jsonObject, "warrentyterms"));
        bean.setPaymentterms(getValue(jsonObject, "paymentterms"));

        try {

            if (bean.getQplid().isEmpty()) {

                request.getSession().setAttribute("errorMessage",
                        "Invalid Price List selected.");

                dispatcher.forward(request, response);

                return;
            }

            if (bean.getDatevalue().isEmpty()) {

                request.getSession().setAttribute("errorMessage",
                        "Date is required.");

                dispatcher.forward(request, response);

                return;
            }

            if (bean.getMrpvalue().isEmpty()) {

                request.getSession().setAttribute("errorMessage",
                        "MRP Value is required.");

                dispatcher.forward(request, response);

                return;
            }

            if (bean.getTotalquantity().isEmpty()) {

                request.getSession().setAttribute("errorMessage",
                        "Total Quantity is required.");

                dispatcher.forward(request, response);

                return;
            }

            if (bean.getTotalamount().isEmpty()) {

                request.getSession().setAttribute("errorMessage",
                        "Total Amount is required.");

                dispatcher.forward(request, response);

                return;
            }

            if (bean.getDiscount().isEmpty()) {

                request.getSession().setAttribute("errorMessage",
                        "Discount is required.");

                dispatcher.forward(request, response);

                return;
            }

            if (bean.getFinalamount().isEmpty()) {

                request.getSession().setAttribute("errorMessage",
                        "Final Amount is required.");

                dispatcher.forward(request, response);

                return;
            }

            if (bean.getTechspecs().isEmpty()) {

                request.getSession().setAttribute("errorMessage",
                        "Technical Specifications are required.");

                dispatcher.forward(request, response);

                return;
            }

            if (bean.getWarrentyterms().isEmpty()) {

                request.getSession().setAttribute("errorMessage",
                        "Warranty Terms are required.");

                dispatcher.forward(request, response);

                return;
            }

            if (bean.getPaymentterms().isEmpty()) {

                request.getSession().setAttribute("errorMessage",
                        "Payment Terms are required.");

                dispatcher.forward(request, response);

                return;
            }
          


            boolean status = service.updateQuotePricelistDetails(bean);

            if (status) {

                log.info("Quote Pricelist updated successfully. QPLID: {}, Updated By: {}",
                        bean.getQplid(), username);

                request.getSession().setAttribute("successMessage",
                        "Quotation Price List updated successfully.");

            } else {

                log.warn("Failed to update Quote Pricelist. QPLID: {}, User: {}",
                        bean.getQplid(), username);

                request.getSession().setAttribute("errorMessage",
                        "Unable to update Quotation Price List.");
            }

        } catch (Exception e) {

            log.error("Unexpected error while updating Quote Pricelist. User: {}",
                    username, e);

            request.getSession().setAttribute("errorMessage",
                    "An unexpected error occurred. Please contact support.");
        }

        dispatcher.forward(request, response);
    }

    private String getValue(JsonObject jsonObject, String key) {

        return jsonObject.has(key)
                && !jsonObject.get(key).isJsonNull()
                        ? jsonObject.get(key).getAsString().trim()
                        : "";
    }
}