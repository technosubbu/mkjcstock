package com.mkjcstock.export.excel.general.prepquotation;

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

import com.mkjcstock.bean.generalbean.GeneralBean;
import com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean;
import com.mkjcstock.service.general.activeservice.GeneralService;
import com.mkjcstock.service.quotation.quoteprep.QuotationPreparationService;

import jakarta.servlet.ServletException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/PrepQuoteExcelUser")
public class PrepQuoteExcelUser extends HttpServlet {
    private static final long serialVersionUID = 1L;
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
   	
    	HttpSession sessionobj=request.getSession(false);
        String settedusername=(sessionobj!=null)?
        		(String)sessionobj.getAttribute("username")
        		:"unknownUser";
       
		GeneralService depservice = new GeneralService();
		GeneralBean dbean = depservice.getActiveDepid(settedusername);
		String depid=dbean.getDepid();	
		   	
        String filename = "Prep_Quotation_Summary" + System.currentTimeMillis() + ".xlsx";
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment;filename=" + filename);

        try (XSSFWorkbook workbook = new XSSFWorkbook();
             ServletOutputStream out = response.getOutputStream()) {
            XSSFSheet sheet = workbook.createSheet("Prepared Quotation summary");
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
            subTitleCell.setCellValue("Prepared Quotation Summary");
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

            rowNum++; // spacing row

            // ===== Table Header =====
            XSSFRow headerRow = sheet.createRow(rowNum++);

            headerRow.createCell(1).setCellValue("SL. No.");
            headerRow.createCell(2).setCellValue("ACADEMIC YEAR");
            headerRow.createCell(3).setCellValue("PREPARED ON");
            headerRow.createCell(4).setCellValue("PREPARED BY");
            headerRow.createCell(5).setCellValue("DEPARTMENT");
            headerRow.createCell(6).setCellValue("BLOCK NAME");
            headerRow.createCell(7).setCellValue("FLOOR NUMBER");
            headerRow.createCell(8).setCellValue("ROOM NUMBER");
            headerRow.createCell(9).setCellValue("QUOTATION NUMBER");
            headerRow.createCell(10).setCellValue("GENERIC ITEM");
            headerRow.createCell(11).setCellValue("SEPCIFICATION");
            headerRow.createCell(12).setCellValue("QUANTITY");
            headerRow.createCell(13).setCellValue("UNIT PRICE");
            headerRow.createCell(14).setCellValue("TOTAL AMOUNT");
            // Apply existing header style
            for (int c = 1; c <= 14; c++) {
                headerRow.getCell(c).setCellStyle(headerStyle);
            }

         // ===== Service Call =====
            QuotationPreparationBean newBean=new QuotationPreparationBean();
            newBean.setDepid(depid);
            QuotationPreparationService service = new QuotationPreparationService();
            List<QuotationPreparationBean> list;
            try {
                list = service.getAllQuotePreparationNumberReportUser(newBean);
            } catch (Exception e) {
                throw new IOException("DB Error: " + e.getMessage(), e);
            }

            int slNo = 1;

            for (QuotationPreparationBean bean : list) {

                XSSFRow row = sheet.createRow(rowNum++);

                XSSFCell cell1 = row.createCell(1);
                cell1.setCellValue(slNo++);
                cell1.setCellStyle(normalStyle);

                XSSFCell cell2 = row.createCell(2);
                cell2.setCellValue(bean.getAcademicyear());
                cell2.setCellStyle(normalStyle);

                XSSFCell cell3 = row.createCell(3);
                cell3.setCellValue(bean.getDatevalue());
                cell3.setCellStyle(normalStyle);
                
                XSSFCell cell4 = row.createCell(4);
                cell4.setCellValue(bean.getUsername());
                cell4.setCellStyle(normalStyle);

                XSSFCell cell5 = row.createCell(5);
                cell5.setCellValue(bean.getDepartmenttype());
                cell5.setCellStyle(normalStyle);
                
                XSSFCell cell6 = row.createCell(6);
                cell6.setCellValue(bean.getBlockname());
                cell6.setCellStyle(normalStyle);

                XSSFCell cell7 = row.createCell(7);
                cell7.setCellValue(bean.getFloorname());
                cell7.setCellStyle(normalStyle);

                XSSFCell cell8 = row.createCell(8);
                cell8.setCellValue(bean.getRoomnumber());
                cell8.setCellStyle(normalStyle);
                
                XSSFCell cell9 = row.createCell(9);
                cell9.setCellValue(bean.getQuotationno());
                cell9.setCellStyle(normalStyle);

                XSSFCell cell10 = row.createCell(10);
                cell10.setCellValue(bean.getGenitemname());
                cell10.setCellStyle(normalStyle);
                
                XSSFCell cell11 = row.createCell(11);
                cell11.setCellValue(bean.getGenitemproperty());
                cell11.setCellStyle(normalStyle);

                XSSFCell cell12 = row.createCell(12);
                cell12.setCellValue(bean.getTotalquantity());
                cell12.setCellStyle(normalStyle);
                
                XSSFCell cell13 = row.createCell(13);
                cell13.setCellValue(bean.getUnitprice());
                cell13.setCellStyle(normalStyle);

                XSSFCell cell14 = row.createCell(14);
                cell14.setCellValue(bean.getTotalamount());
                cell14.setCellStyle(normalStyle);
                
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