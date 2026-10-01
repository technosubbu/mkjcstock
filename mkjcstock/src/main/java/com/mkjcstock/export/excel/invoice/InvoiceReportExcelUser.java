package com.mkjcstock.export.excel.invoice;

import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import com.mkjcstock.bean.invoice.InvoiceBean;
import com.mkjcstock.service.invoice.InvoiceService;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/InvoiceReportExcelUser")
public class InvoiceReportExcelUser extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	InvoiceBean beanValue=new InvoiceBean();
    	String qureid = request.getParameter("qureid");
		String acadid = request.getParameter("acadid");
		String depid = request.getParameter("depid");
		String vdrid = request.getParameter("vdrid");
		String startdate=request.getParameter("startdate");
		String enddate=request.getParameter("enddate");
		HttpSession sessionobj = request.getSession(false);
		String settedusername = (sessionobj != null) ? (String) sessionobj.getAttribute("username") : "unknownUser";
		beanValue.setQureid(qureid);
		beanValue.setAcadid(acadid);
		beanValue.setDepid(depid);
		beanValue.setVdrid(vdrid);
		beanValue.setStartdate(startdate);
		beanValue.setEnddate(enddate);
		beanValue.setUsername(settedusername);
		String filename = "Vendor_Invoice_Report_Summary" + System.currentTimeMillis() + ".xlsx";
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment;filename=" + filename);
        try (XSSFWorkbook workbook = new XSSFWorkbook();
             ServletOutputStream out = response.getOutputStream()) {
            XSSFSheet sheet = workbook.createSheet("Vendor Invoice Summary");
            sheet.setDefaultColumnWidth(10);
            // ===== Styles =====
            XSSFCellStyle titleStyle = workbook.createCellStyle();
            XSSFFont titleFont = workbook.createFont();
            titleFont.setBold(true);
            titleFont.setFontHeight(16);
            titleFont.setColor(IndexedColors.WHITE.getIndex());
            titleStyle.setFont(titleFont);
            titleStyle.setAlignment(HorizontalAlignment.CENTER);
            titleStyle.setFillForegroundColor(IndexedColors.BLACK.getIndex());
            titleStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            XSSFCellStyle subTitleStyle = workbook.createCellStyle();
            XSSFFont subFont = workbook.createFont();
            subFont.setBold(true);
            subFont.setFontHeight(12);
            subTitleStyle.setFont(subFont);
            subTitleStyle.setAlignment(HorizontalAlignment.CENTER);

            XSSFCellStyle headerStyle = workbook.createCellStyle();
            XSSFFont headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerStyle.setFont(headerFont);
            headerStyle.setAlignment(HorizontalAlignment.CENTER);
            headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            addBorders(headerStyle);

            XSSFCellStyle abStyle = workbook.createCellStyle();
            XSSFFont redFont = workbook.createFont();
            redFont.setColor(IndexedColors.RED.getIndex());
            redFont.setBold(true);
            abStyle.setFont(redFont);
            abStyle.setAlignment(HorizontalAlignment.CENTER);
            addBorders(abStyle);

            XSSFCellStyle otStyle = workbook.createCellStyle();
            XSSFFont greenFont = workbook.createFont();
            greenFont.setColor(IndexedColors.GREEN.getIndex());
            greenFont.setBold(true);
            otStyle.setFont(greenFont);
            otStyle.setAlignment(HorizontalAlignment.CENTER);
            addBorders(otStyle);

            XSSFCellStyle normalStyle = workbook.createCellStyle();
            normalStyle.setAlignment(HorizontalAlignment.CENTER);
            addBorders(normalStyle);

            int rowNum = 0;

            // ===== Title =====
            XSSFRow titleRow = sheet.createRow(rowNum++);
            XSSFCell titleCell = titleRow.createCell(1);
            titleCell.setCellValue("MARUDHAR KESARI JAIN COLLEGE FOR WOMEN");
            titleCell.setCellStyle(titleStyle);
            sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(0, 0, 1, 10));

            // ===== Subtitle =====
            XSSFRow subTitleRow = sheet.createRow(rowNum++);
            XSSFCell subTitleCell = subTitleRow.createCell(1);
            subTitleCell.setCellValue("Vendor Invoice Summary");
            subTitleCell.setCellStyle(subTitleStyle);
            sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(1, 1, 1, 10));

            // ===== Dates =====
            CellStyle dateCellStyle = workbook.createCellStyle();
            CreationHelper createHelper = workbook.getCreationHelper();
            dateCellStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd-MM-yyyy h:mm:ss AM/PM"));
            
            XSSFRow dateRow = sheet.createRow(rowNum++);
            dateRow.createCell(2).setCellValue("Date");

            // Cell with actual date
            Cell dateCell = dateRow.createCell(3);
            dateCell.setCellValue(new java.util.Date());  
            dateCell.setCellStyle(dateCellStyle);
    	    
			/*
			 * XSSFRow startDateRow = sheet.createRow(rowNum++);
			 * startDateRow.createCell(2).setCellValue("Start Date");
			 * startDateRow.createCell(3).setCellValue(fromDate.toString());
			 * 
			 * XSSFRow endDateRow = sheet.createRow(rowNum++);
			 * endDateRow.createCell(2).setCellValue("End Date");
			 * endDateRow.createCell(3).setCellValue(toDate.toString());
			 */

            rowNum++;
            XSSFRow headerRow = sheet.createRow(rowNum++);
            headerRow.createCell(1).setCellValue("SL. No.");
            headerRow.createCell(2).setCellValue("Academic Year");
            headerRow.createCell(3).setCellValue("Department");
            headerRow.createCell(4).setCellValue("Quotation Date");
            headerRow.createCell(5).setCellValue("Quotation No.");
            headerRow.createCell(6).setCellValue("MKJC Invoice No.");
            headerRow.createCell(7).setCellValue("Invoice Date");
            headerRow.createCell(8).setCellValue("Vendor Invoice No.");
            headerRow.createCell(9).setCellValue("Vendor Name");
            headerRow.createCell(10).setCellValue("Gst No.");
            headerRow.createCell(11).setCellValue("Contact No.");
            headerRow.createCell(12).setCellValue("Total Quantity");
            headerRow.createCell(13).setCellValue("Grand Total Amount");
            headerRow.createCell(14).setCellValue("Quotation Status");
            headerRow.createCell(15).setCellValue("Prepared By");
            // Apply existing header style
            for (int c = 1; c <= 14; c++) {
                headerRow.getCell(c).setCellStyle(headerStyle);
            }

            // ===== Service Call =====
            InvoiceService service = new InvoiceService();

            List<InvoiceBean> list;

            try {
                list = service.getVendorInvoiceDetailsUser(beanValue);
            } catch (Exception e) {
                throw new IOException("DB Error: " + e.getMessage(), e);
            }

            int slNo = 1;

            for (InvoiceBean bean : list) {

                XSSFRow row = sheet.createRow(rowNum++);

                XSSFCell cell1 = row.createCell(1);
                cell1.setCellValue(slNo++);
                cell1.setCellStyle(normalStyle);

                XSSFCell cell2 = row.createCell(2);
                cell2.setCellValue(bean.getAcademicyear());
                cell2.setCellStyle(normalStyle);

                XSSFCell cell3 = row.createCell(3);
                cell3.setCellValue(bean.getDepartmenttype());
                cell3.setCellStyle(normalStyle);
                
                XSSFCell cell4 = row.createCell(4);
                cell4.setCellValue(bean.getQuotationdate());
                cell4.setCellStyle(normalStyle);
                
                XSSFCell cell5 = row.createCell(5);
                cell5.setCellValue(bean.getQuotationno());
                cell5.setCellStyle(normalStyle);
                
                XSSFCell cell6 = row.createCell(6);
                cell6.setCellValue(bean.getMkjcinvoiceno());
                cell6.setCellStyle(normalStyle);
                
                XSSFCell cell7 = row.createCell(7);
                cell7.setCellValue(bean.getInvoicedate());
                cell7.setCellStyle(normalStyle);
                
                XSSFCell cell8 = row.createCell(8);
                cell8.setCellValue(bean.getInvoiceno());
                cell8.setCellStyle(normalStyle);
                
                XSSFCell cell9 = row.createCell(9);
                cell9.setCellValue(bean.getBusinessname());
                cell9.setCellStyle(normalStyle);
                
                XSSFCell cell10 = row.createCell(10);
                cell10.setCellValue(bean.getGstno());
                cell10.setCellStyle(normalStyle);
                
                XSSFCell cell11 = row.createCell(11);
                cell11.setCellValue(bean.getContactno());
                cell11.setCellStyle(normalStyle);
                
                XSSFCell cell12 = row.createCell(12);
                cell12.setCellValue(bean.getQuantity()+" "+bean.getUnit());
                cell12.setCellStyle(normalStyle);
                
                XSSFCell cell13 = row.createCell(13);
                cell13.setCellValue(bean.getGrdtotalamt());
                cell13.setCellStyle(normalStyle);
                
                XSSFCell cell14 = row.createCell(14);
                cell14.setCellValue(bean.getQuotationstatus());
                cell14.setCellStyle(normalStyle);
                
                XSSFCell cell15 = row.createCell(15);
                cell15.setCellValue(bean.getStaffname());
                cell15.setCellStyle(normalStyle);
            }
            // Freeze header
            sheet.createFreezePane(1, 7);

            workbook.write(out);
        }
    }

    // Add thin borders
    private void addBorders(XSSFCellStyle style) {
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
    }
}