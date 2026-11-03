package com.mkjcstock.export.excel.roomallocation;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Workbook;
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
import com.mkjcstock.bean.roomallocation.RoomAllocationBean;
import com.mkjcstock.service.roomallocation.RoomAllocationService;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.ss.usermodel.Workbook;

@WebServlet("/RoomAllocationSpecDetlsReportExcel")
public class RoomAllocationSpecDetlsReportExcel extends HttpServlet {
    private static final long serialVersionUID = 1L;
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	RoomAllocationBean beanValue=new RoomAllocationBean();
    	
    	String qureid = request.getParameter("qureid");
		String acadid = request.getParameter("acadid");
		String depid = request.getParameter("depid");
		String vdrid = request.getParameter("vdrid");
		String startdate=request.getParameter("startdate");
		String enddate=request.getParameter("enddate");
		
		beanValue.setQureid(qureid);
		beanValue.setAcadid(acadid);
		beanValue.setDepid(depid);
		beanValue.setVdrid(vdrid);
		beanValue.setStartdate(startdate);
		beanValue.setEnddate(enddate);
		
        String filename = "Room_Allocation_Custom_Goods_Item_Report_Summary" + System.currentTimeMillis() + ".xlsx";
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment;filename=" + filename);

        try (XSSFWorkbook workbook = new XSSFWorkbook();
             ServletOutputStream out = response.getOutputStream()) {
        XSSFSheet sheet = workbook.createSheet("Custom Build Item Room Allocation - Summary");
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
            subTitleCell.setCellValue("Custom Build Item - Room Allocation (Summary)");
            subTitleCell.setCellStyle(subTitleStyle);
            sheet.addMergedRegion(new CellRangeAddress(1, 1, 1, 10));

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
            headerRow.createCell(4).setCellValue("Block Name");
            headerRow.createCell(5).setCellValue("Floor Number");
            headerRow.createCell(6).setCellValue("Room Number (Room Purpose)");
            
            headerRow.createCell(7).setCellValue("Photo");
            headerRow.getCell(7).setCellStyle(headerStyle);
            sheet.setColumnWidth(7, 18 * 256);
            
            headerRow.createCell(8).setCellValue("Generic Item");
            headerRow.createCell(9).setCellValue("Properties");
            headerRow.createCell(10).setCellValue("Item Code");
            headerRow.createCell(11).setCellValue("Model Item Code");
            headerRow.createCell(12).setCellValue("Vendor Name");
            headerRow.createCell(13).setCellValue("Invoice Date");
            headerRow.createCell(14).setCellValue("MKJC Invoice Number");
            headerRow.createCell(15).setCellValue("Vendor Invoice Number");
            headerRow.createCell(16).setCellValue("Quantity");
            headerRow.createCell(17).setCellValue("Unit");
            headerRow.createCell(18).setCellValue("Total Amount");
            headerRow.createCell(19).setCellValue("Allotted Date");
            headerRow.createCell(20).setCellValue("Allocation Count");
            headerRow.createCell(21).setCellValue("Allotted by");
            headerRow.createCell(22).setCellValue("Created At");
            for (int c = 1; c <= 22; c++) {
                headerRow.getCell(c).setCellStyle(headerStyle);
            }
            // ===== Service Call =====
            RoomAllocationService service = new RoomAllocationService();
            List<RoomAllocationBean> list;
            try {
                list = service.getSpecItemRoomAllocationDetails(beanValue);
            } catch (Exception e) {
                throw new IOException("DB Error: " + e.getMessage(), e);
            }
            int slNo = 1;
            Drawing<?> drawing = sheet.createDrawingPatriarch();
            for (RoomAllocationBean bean : list) {
                XSSFRow row = sheet.createRow(rowNum++);
                XSSFCell cell1 = row.createCell(1);
                cell1.setCellValue(slNo++);
                cell1.setCellStyle(normalStyle);

                XSSFCell cell2 = row.createCell(2);
                cell2.setCellValue(bean.getAcademicyear());
                cell2.setCellStyle(normalStyle);

                XSSFCell cell3 = row.createCell(3);
                cell3.setCellValue(bean.getDepartmentname());
                cell3.setCellStyle(normalStyle);
                
                XSSFCell cell4 = row.createCell(4);
                cell4.setCellValue(bean.getBlockname());
                cell4.setCellStyle(normalStyle);
                
                XSSFCell cell5 = row.createCell(5);
                cell5.setCellValue(bean.getFloorname());
                cell5.setCellStyle(normalStyle);
                
                XSSFCell cell6 = row.createCell(6);
                cell6.setCellValue(bean.getRoomnumber()+"("+bean.getRoompurpose()+")");
                cell6.setCellStyle(normalStyle);
                
              //photo starts here 
                row.setHeightInPoints(60);
                String specfilename = bean.getSpecfilename(); // Use the actual getter name in your bean
                if (specfilename != null && !specfilename.isBlank()
                        && !specfilename.contains("..")
                        && !specfilename.contains("/")
                        && !specfilename.contains("\\")) {
                    Path imagePath = Paths.get(
                            File.separator, "opt", "stockerp", "genitemspecmodelimg", specfilename);
                    if (Files.isRegularFile(imagePath)) {
                        byte[] imageBytes = Files.readAllBytes(imagePath);
                        int pictureType = specfilename.toLowerCase().endsWith(".png")
                                ? Workbook.PICTURE_TYPE_PNG
                                : Workbook.PICTURE_TYPE_JPEG;
                        int pictureIndex = workbook.addPicture(imageBytes, pictureType);
                        ClientAnchor anchor = workbook.getCreationHelper().createClientAnchor();
                        anchor.setCol1(7);
                        anchor.setCol2(8);
                        anchor.setRow1(row.getRowNum());
                        anchor.setRow2(row.getRowNum() + 1);
                        drawing.createPicture(anchor, pictureIndex);
                    }
                }
                 //photo ends here
                
                XSSFCell cell8 = row.createCell(8);
                cell8.setCellValue(bean.getGenericitemname());
                cell8.setCellStyle(normalStyle);
                
                XSSFCell cell9 = row.createCell(9);
                cell9.setCellValue(bean.getItemproperties());
                cell9.setCellStyle(normalStyle);
                
                XSSFCell cell10 = row.createCell(10);
                cell10.setCellValue(bean.getGenitemcode());
                cell10.setCellStyle(normalStyle);
                                
                XSSFCell cell11 = row.createCell(11);
                cell11.setCellValue(bean.getGenitemmodelcode());
                cell11.setCellStyle(normalStyle);
                                
                XSSFCell cell12 = row.createCell(12);
                cell12.setCellValue(bean.getBusinessname());
                cell12.setCellStyle(normalStyle);
                
                XSSFCell cell13 = row.createCell(13);
                cell13.setCellValue(bean.getInvoicedate());
                cell13.setCellStyle(normalStyle);
                
                XSSFCell cell14 = row.createCell(14);
                cell14.setCellValue(bean.getInstituteinvoicenumber());
                cell14.setCellStyle(normalStyle);
                
                XSSFCell cell15 = row.createCell(15);
                cell15.setCellValue(bean.getVendorinvoicenumber());
                cell15.setCellStyle(normalStyle);
                
                XSSFCell cell16 = row.createCell(16);
                cell16.setCellValue(bean.getQuantity());
                cell16.setCellStyle(normalStyle);
                
                XSSFCell cell17 = row.createCell(17);
                cell17.setCellValue(bean.getUnit());
                cell17.setCellStyle(normalStyle);
                
                XSSFCell cell18 = row.createCell(18);
                cell18.setCellValue(bean.getTotalamount());
                cell18.setCellStyle(normalStyle);
                
                XSSFCell cell19 = row.createCell(19);
                cell19.setCellValue(bean.getDatevalue());
                cell19.setCellStyle(normalStyle);
                                
                XSSFCell cell20 = row.createCell(20);
                cell20.setCellValue(bean.getAllotedqty());
                cell20.setCellStyle(normalStyle);
                                
                XSSFCell cell21 = row.createCell(21);
                cell21.setCellValue(bean.getUsername());
                cell21.setCellStyle(normalStyle);
                
                XSSFCell cell22 = row.createCell(22);
                cell22.setCellValue(bean.getCreatedat());
                cell22.setCellStyle(normalStyle);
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