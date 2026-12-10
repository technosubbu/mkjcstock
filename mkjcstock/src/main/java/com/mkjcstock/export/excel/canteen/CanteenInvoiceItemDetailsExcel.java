package com.mkjcstock.export.excel.canteen;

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
@WebServlet("/CanteenInvoiceItemDetailsExcel")
public class CanteenInvoiceItemDetailsExcel extends HttpServlet {
    private static final long serialVersionUID = 1L;
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	ItemBean beanValue=new ItemBean();
    	String datevalue = request.getParameter("datevalue");
    	String invoiceno=request.getParameter("ginvoiceno");
    	String cinid=request.getParameter("cinid");
    	String vendorid=request.getParameter("vendorid");
		beanValue.setDatevalue(datevalue);
		beanValue.setCinid(cinid);
		beanValue.setInvoiceno(invoiceno);
		beanValue.setVdrid(vendorid);
		String filename = "Campus_Cafe_Item_Invoice_"+System.currentTimeMillis()+".xlsx";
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
            subTitleCell.setCellValue("Campus Cafe Invoice - Summary");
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
            headerRow.createCell(1).setCellValue("Si. No.");
            headerRow.createCell(2).setCellValue("Date Value");
            headerRow.createCell(3).setCellValue("Invoice Number");
            headerRow.createCell(4).setCellValue("Vendor (Business) Name");
            headerRow.createCell(5).setCellValue("Item Code");
            headerRow.createCell(6).setCellValue("Item Name");
            headerRow.createCell(7).setCellValue("Unit");
            headerRow.createCell(8).setCellValue("Total Quantity");
            headerRow.createCell(9).setCellValue("GST Percentage");
            headerRow.createCell(10).setCellValue("Unit Purchase Price (Exclu. GST)");
            headerRow.createCell(11).setCellValue("Total Purchase Price (Exclu. GST)");
            headerRow.createCell(12).setCellValue("Unit Purchase Amount (Inclu. GST)");
            headerRow.createCell(13).setCellValue("Total Purchase Amount (Incl. GST)");
            headerRow.createCell(14).setCellValue("Unit Sale Price (Incl. GST)");
            headerRow.createCell(15).setCellValue("Total Sale Price (Incl. GST)");
            headerRow.createCell(16).setCellValue("User Name");
            headerRow.createCell(17).setCellValue("Status");
            headerRow.createCell(18).setCellValue("Created At");
            for (int c = 1; c <= 18; c++) {
                headerRow.getCell(c).setCellStyle(headerStyle);
            }
            // ===== Service Call =====
            CanteenItemTypeService service = new CanteenItemTypeService();
            List<ItemBean> list;
            try {
                list = service.getInvoiceBasedDetails(beanValue);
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
                cell5.setCellValue(bean.getItemcode());
                cell5.setCellStyle(normalStyle);
                
                XSSFCell cell6 = row.createCell(6);
                cell6.setCellValue(bean.getItemname());
                cell6.setCellStyle(normalStyle);
                
                XSSFCell cell7 = row.createCell(7);
                cell7.setCellValue(bean.getUnittype());
                cell7.setCellStyle(normalStyle);
                
                XSSFCell cell8 = row.createCell(8);
                cell8.setCellValue(bean.getItemquantity());
                cell8.setCellStyle(normalStyle);
                
                XSSFCell cell9 = row.createCell(9);
                cell9.setCellValue(bean.getGstrate());
                cell9.setCellStyle(normalStyle);
                
                XSSFCell cell10 = row.createCell(10);
                cell10.setCellValue(bean.getPurchasevalue());
                cell10.setCellStyle(normalStyle);
                
                XSSFCell cell11 = row.createCell(11);
                cell11.setCellValue(bean.getTotalamount());
                cell11.setCellStyle(normalStyle);
                
                XSSFCell cell12 = row.createCell(12);
                cell12.setCellValue(bean.getTotgstunitprice());
                cell12.setCellStyle(normalStyle);
                
                XSSFCell cell13 = row.createCell(13);
                cell13.setCellValue(bean.getTotgstpurchaseprice());
                cell13.setCellStyle(normalStyle);
           
                XSSFCell cell14 = row.createCell(14);
                cell14.setCellValue(bean.getSaleprice());
                cell14.setCellStyle(normalStyle);
                
                XSSFCell cell15 = row.createCell(15);
                cell15.setCellValue(bean.getTotalsaleprice());
                cell15.setCellStyle(normalStyle);
                
                XSSFCell cell16 = row.createCell(16);
                cell16.setCellValue(bean.getUsername());
                cell16.setCellStyle(normalStyle);
                
                XSSFCell cell17 = row.createCell(17);
                cell17.setCellValue(bean.getStatus());
                cell17.setCellStyle(normalStyle);
                
                XSSFCell cell18 = row.createCell(18);
                cell18.setCellValue(bean.getCreatedat());
                cell18.setCellStyle(normalStyle);
                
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