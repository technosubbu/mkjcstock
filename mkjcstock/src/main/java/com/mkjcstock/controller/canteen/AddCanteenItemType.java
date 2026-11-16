package com.mkjcstock.controller.canteen;

import java.io.BufferedReader;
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
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.mkjcstock.bean.canteen.ItemBean;
import com.mkjcstock.service.canteen.CanteenItemTypeService;

@WebServlet("/AddCanteenItemType")
public class AddCanteenItemType extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LogManager.getLogger(AddCanteenItemType.class);
	private static final String JSP_PATH = "/WEB-INF/portal/canteenuser.jsp";
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
		HttpSession session = request.getSession();
		try {
			StringBuilder jsonBuffer = new StringBuilder();
			try (BufferedReader reader = request.getReader()) {
				String line;
				while ((line = reader.readLine()) != null) {
					jsonBuffer.append(line);
				}
			}
			Gson gson = new Gson();
			JsonObject dataObject;
			try {
				dataObject = gson.fromJson(jsonBuffer.toString(), JsonObject.class);
			} catch (Exception e) {
				log.error("Invalid JSON payload received", e);
				session.setAttribute("errorMessage", "Invalid payload request received.");
				dispatcher.forward(request, response);
				return;
			}
			if (dataObject == null) {
				session.setAttribute("errorMessage", "Invalid payload request received.");

				dispatcher.forward(request, response);
				return;
			}
			String setitemname = dataObject.has("setitemname") && !dataObject.get("setitemname").isJsonNull()
					? dataObject.get("setitemname").getAsString().trim()
					: "";
			String description = dataObject.has("description") && !dataObject.get("description").isJsonNull()
					? dataObject.get("description").getAsString().trim()
					: "";
			String status = "active";
			if (setitemname.isEmpty() || "null".equalsIgnoreCase(setitemname)) {
				session.setAttribute("errorMessage", "Enter Appropriate Item Name.");
				dispatcher.forward(request, response);
				return;
			}
			if (description.isEmpty() || "null".equalsIgnoreCase(description)) {
				session.setAttribute("errorMessage", "Enter the proper description.");
				dispatcher.forward(request, response);
				return;
			}
			ItemBean bean = new ItemBean();
			bean.setItemname(setitemname);
			bean.setDescription(description);
			bean.setStatus(status);
			CanteenItemTypeService service = new CanteenItemTypeService();
			ItemBean result = service.addCanteenItemTypeDetails(bean);
			if (result != null && result.getItemid() != null) {
				log.info("Successfully added Canteen Item: {}", result.getItemid());
				session.setAttribute("successMessage", "Canteen Item (" + result.getItemid() + ") added successfully!");
			} else {
				session.setAttribute("errorMessage", "Failed to add Canteen Item. Please try again.");
			}
			dispatcher.forward(request, response);
			return;
		} catch (IllegalArgumentException e) {
			log.warn("Validation error while adding Canteen Item: {}", e.getMessage(), e);
			session.setAttribute("errorMessage", e.getMessage());
			dispatcher.forward(request, response);
			return;
		} catch (Exception e) {
			log.error("Unexpected error while adding Canteen Item", e);
			session.setAttribute("errorMessage",
					"A database or application error occurred. " + "Please try again later.");
			dispatcher.forward(request, response);
			return;
		}
	}
}