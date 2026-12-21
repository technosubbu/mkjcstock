package com.mkjcstock.export.excel.invoiceaccounts;

import java.io.IOException;
import java.util.List;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.mkjcstock.bean.canteen.ItemBean;
import com.mkjcstock.service.canteen.CanteenItemTypeService;
@WebServlet("/CantenInvcAcctsDetailsExcel")
public class CantenInvcAcctsDetailsExcel extends HttpServlet {
    private static final long serialVersionUID = 1L;
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	ItemBean beanValue=new ItemBean();
    	String invoiceno=request.getParameter("vdrinvoice");
    	beanValue.setInvoiceno(invoiceno);
		String filename = "Cafe_Profit_Loss_Invc_"+System.currentTimeMillis()+".xlsx";
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment;filename=" + filename);
        try (XSSFWorkbook workbook = new XSSFWorkbook();
             ServletOutputStream out = response.getOutputStream()) {
        XSSFSheet sheet = workbook.createSheet("Campus Cafe Item Invoice");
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
            sheet.addMergedRegion(new CellRangeAddress(0, 0, 1, 10));
            // ===== Subtitle =====
            XSSFRow subTitleRow = sheet.createRow(rowNum++);
            XSSFCell subTitleCell = subTitleRow.createCell(1);
            subTitleCell.setCellValue("Campus Cafe Profit and Loss - Summary");
            subTitleCell.setCellStyle(subTitleStyle);
            sheet.addMergedRegion(new CellRangeAddress(1, 1, 1, 10));

            CellStyle dateCellStyle = workbook.createCellStyle();
            CreationHelper createHelper = workbook.getCreationHelper();
            dateCellStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd-MM-yyyy h:mm:ss AM/PM"));
            
            XSSFRow dateRow = sheet.createRow(rowNum++);
            dateRow.createCell(2).setCellValue("Date");

            // Cell with actual date
            Cell dateCell = dateRow.createCell(3);
            dateCell.setCellValue(new java.util.Date());  
            dateCell.setCellStyle(dateCellStyle);
    	    rowNum++;
            XSSFRow headerRow = sheet.createRow(rowNum++);
            headerRow.createCell(1).setCellValue("Sl. No.");
            headerRow.createCell(2).setCellValue("Date Value");
            headerRow.createCell(3).setCellValue("Vendor Invoice Number");
            headerRow.createCell(4).setCellValue("Vendor (Business) Name");
            headerRow.createCell(5).setCellValue("Sold Quantity");
            headerRow.createCell(6).setCellValue("Total Sales (Rs.)");
            headerRow.createCell(7).setCellValue("Total Purchase (Rs.)");
            headerRow.createCell(8).setCellValue("Amount Difference");
            headerRow.createCell(9).setCellValue("Result");
            for (int c = 1; c <= 9; c++) {
                headerRow.getCell(c).setCellStyle(headerStyle);
            }
            // ===== Service Call =====
            CanteenItemTypeService service = new CanteenItemTypeService();
            List<ItemBean> list;
            try {
                list = service.getInvPrftdLossDetails(beanValue);
            } catch (Exception e) {
                throw new IOException("DB Error: " + e.getMessage(), e);
            }
            int slNo = 1;
            for (ItemBean bean : list) {
                XSSFRow row = sheet.createRow(rowNum++);
                
                XSSFCell cell1 = row.createCell(1);
                cell1.setCellValue(slNo++);
                cell1.setCellStyle(normalStyle);
                
                XSSFCell cell2 = row.createCell(2);
                cell2.setCellValue(bean.getDatevalue());
                cell2.setCellStyle(normalStyle);

                XSSFCell cell3 = row.createCell(3);
                cell3.setCellValue(bean.getInvoiceno());
                cell3.setCellStyle(normalStyle);
                
                XSSFCell cell4 = row.createCell(4);
                cell4.setCellValue(bean.getVendorname());
                cell4.setCellStyle(normalStyle);
                
                XSSFCell cell5 = row.createCell(5);
                cell5.setCellValue(bean.getTotsaleqty());
                cell5.setCellStyle(normalStyle);
                
                XSSFCell cell6 = row.createCell(6);
                cell6.setCellValue(bean.getTotalsaleprice());
                cell6.setCellStyle(normalStyle);
                
                XSSFCell cell7 = row.createCell(7);
                cell7.setCellValue(bean.getTotalpurprice());
                cell7.setCellStyle(normalStyle);
                
                XSSFCell cell8 = row.createCell(8);
                cell8.setCellValue(bean.getAmtdifference());
                cell8.setCellStyle(normalStyle);
                
                XSSFCell cell9 = row.createCell(9);
                cell9.setCellValue(bean.getResult());
                cell9.setCellStyle(normalStyle);
                }
            sheet.createFreezePane(1, 5);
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