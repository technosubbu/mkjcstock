package com.mkjcstock.controller.general.accounts.quotationregister;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.sitesettings.room.RoomSettingsBean;
import com.mkjcstock.bean.general.stocksettings.departments.DepartmentSettingsBean;
import com.mkjcstock.bean.quotation.register.QuotationRegisterBean;
import com.mkjcstock.service.general.sitesettings.room.RoomSettingsService;

import com.mkjcstock.service.general.stocksettings.departments.DepartmentSettingsService;
import com.mkjcstock.service.quotation.quotationregister.QuotationRegisterService;

@WebServlet("/AddQuotationRegisterValues")
@MultipartConfig
public class AddQuotationRegisterValues extends HttpServlet {

    private static final long serialVersionUID = 1L;
    final static Logger log = LogManager.getLogger(AddQuotationRegisterValues.class);

    private static final String UPLOAD_DIR = "/opt/stockerp/quotationrequirement/";
    private static final String JSP_PATH = "/WEB-INF/portal/quotationregister.jsp";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
        HttpSession sessionObj = request.getSession(false);
        
        DepartmentSettingsService depService=new DepartmentSettingsService();
        RoomSettingsService roomService=new RoomSettingsService();
        
        String username = (sessionObj != null)
                ? (String) sessionObj.getAttribute("username")
                : "unknown";
        try {
            // ===== GET PARAMETERS =====
           String  acadid = request.getParameter("acadid");
            String depid = request.getParameter("depid");
            String datevalue = request.getParameter("datevalue");
            String quotano = request.getParameter("quotano");
            String romid = request.getParameter("romid");
            String totalamount = request.getParameter("totalamount");
            
            NumberFormat format = NumberFormat.getInstance(new Locale("en", "IN"));
            Number number = format.parse(totalamount);

            double value = number.doubleValue();
            
            String description = request.getParameter("description");
            String status = "submitted";

            if (quotano == null || quotano.trim().isEmpty()) {
                request.getSession().setAttribute("errorMessage", "Requirement Number is missing.");
                dispatcher.forward(request, response);
                return;
            }
    
             QuotationRegisterBean quoteBean = new QuotationRegisterBean();
            
            quoteBean.setAcadid(acadid);
            quoteBean.setDepid(depid);
            quoteBean.setDatevalue(datevalue);
            quoteBean.setQuotationno(quotano);
            quoteBean.setRomid(romid);
            quoteBean.setTotalamount(String.valueOf(value));
                        
            quoteBean.setDescription(description);
            quoteBean.setUsername(username);
            quoteBean.setStatus(status);
            
            //	get Dep code details
            
            List<DepartmentSettingsBean> beanValue = depService.getDepartmentNameDetail(depid);

            String depcode = null;
            if (beanValue != null && !beanValue.isEmpty()) {
                depcode = beanValue.get(0).getDepcode();
            }
                        
            RoomSettingsBean rBean=new RoomSettingsBean();
            rBean.setRomid(romid);
            List<RoomSettingsBean> beanRValue = roomService.getRoomNumberList(rBean);

            String rpid = null;
            if (beanRValue != null && !beanRValue.isEmpty()) {
                rpid = beanRValue.get(0).getRpid();
            }
            quoteBean.setRpid(rpid);
                        
            // ===== FILE UPLOAD =====
            Part filePart = request.getPart("file");

            if (filePart == null || filePart.getSize() == 0) {
                request.getSession().setAttribute("errorMessage", "No file selected.");
                dispatcher.forward(request, response);
                return;
            }

            String submittedFileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
            String fileExtension = "";

            int dotIndex = submittedFileName.lastIndexOf('.');
            if (dotIndex > 0) {
                fileExtension = submittedFileName.substring(dotIndex);
            }

            //String fileName = quotano.trim()+"q" + "_" + System.currentTimeMillis() + fileExtension;
            String fileName = quotano.trim() + "_" + System.currentTimeMillis() + fileExtension;
            File uploadDir = new File(UPLOAD_DIR+depcode);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            File saveFile = new File(uploadDir, fileName);
            filePart.write(saveFile.getAbsolutePath());
            log.info("File uploaded: " + saveFile.getAbsolutePath());
            quoteBean.setFilename(fileName);

            // ===== SAVE TO DB =====
            QuotationRegisterService service = new QuotationRegisterService();
            QuotationRegisterBean result = service.createNewQuotation(quoteBean);
            System.out.println("after saved "+result.getQureid());
            if (result != null && result.getQureid() != null) {
                request.getSession().setAttribute("successMessage",
                        "Requirement has been submitted successfully!");
            } else {
                request.getSession().setAttribute("errorMessage",
                        "Failed to submit a Requirement.");
            }

            dispatcher.forward(request, response);

        } catch (Exception e) {
            log.error("Unexpected error for student:", e);
            request.getSession().setAttribute("errorMessage", "Internal server error.");
            dispatcher.forward(request, response);
        }
    }
}