package com.mkjcstock.export.excel.vendrprccompare;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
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

import com.mkjcstock.bean.pricelist.plcomparison.PLComparisonBean;
import com.mkjcstock.service.pricelistcomparison.QuotePriceListComparisonService;

import jakarta.servlet.ServletException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/VendorPriceListCompareUsrDefinedExcel")
public class VendorPriceListCompareUsrDefinedExcel extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		/*
		 * =============================== Request Parameters
		 * ===============================
		 */

		String acadid = request.getParameter("acadid");

		String depid = request.getParameter("depid");

		String qureid = request.getParameter("qureid");

		String status = request.getParameter("status");

		/*
		 * =============================== File Name ===============================
		 */

		String filename;

		if ("recommended".equalsIgnoreCase(status)) {

			filename = "Vendor_Price_Recommended_" + System.currentTimeMillis() + ".xlsx";

		} else {

			filename = "Vendor_Price_Not_Recommended_" + System.currentTimeMillis() + ".xlsx";

		}

		response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

		response.setHeader("Content-Disposition", "attachment;filename=" + filename);

		/*
		 * =============================== Service Input Bean
		 * ===============================
		 */

		PLComparisonBean filterBean = new PLComparisonBean();

		filterBean.setAcadid(acadid);

		filterBean.setDepid(depid);

		filterBean.setQureid(qureid);

		filterBean.setStatus(status);

		/*
		 * =============================== Fetch Data ===============================
		 */

		QuotePriceListComparisonService service = new QuotePriceListComparisonService();

		List<PLComparisonBean> rawList;

		try {

			rawList = service.getVdrBasPricLstComparisonDetails(filterBean);

			if (rawList == null) {

				rawList = new ArrayList<>();

			}

		} catch (Exception e) {

			throw new IOException("Unable to fetch vendor comparison data", e);

		}

		/*
		 * =============================== Group By Item Name
		 * ===============================
		 */

		Map<String, List<PLComparisonBean>> itemMap = new LinkedHashMap<>();

		for (PLComparisonBean bean : rawList) {

			String itemName = bean.getGenitemname();

			if (itemName == null || itemName.trim().isEmpty()) {

				itemName = "Unknown Item";

			}

			itemMap.computeIfAbsent(itemName, k -> new ArrayList<>()).add(bean);

		}

		/*
		 * =============================== Workbook ===============================
		 */

		try (XSSFWorkbook workbook = new XSSFWorkbook();

				ServletOutputStream out = response.getOutputStream()) {

			/*
			 * =============================== Styles ===============================
			 */

			XSSFCellStyle titleStyle = createHeaderStyle(workbook, 16, IndexedColors.BLACK.getIndex(),
					IndexedColors.WHITE.getIndex(), true);

			XSSFCellStyle subTitleStyle = workbook.createCellStyle();

			XSSFFont subFont = workbook.createFont();

			subFont.setBold(true);

			subFont.setFontHeight(12);

			subTitleStyle.setFont(subFont);

			subTitleStyle.setAlignment(HorizontalAlignment.CENTER);

			XSSFCellStyle headerStyle = createHeaderStyle(workbook, 11, IndexedColors.GREY_25_PERCENT.getIndex(),
					IndexedColors.BLACK.getIndex(), true);

			addBorders(headerStyle);

			XSSFCellStyle normalStyle = workbook.createCellStyle();

			normalStyle.setAlignment(HorizontalAlignment.CENTER);

			addBorders(normalStyle);

			XSSFCellStyle recommendedStyle = workbook.createCellStyle();

			XSSFFont greenFont = workbook.createFont();

			greenFont.setBold(true);

			greenFont.setColor(IndexedColors.GREEN.getIndex());

			recommendedStyle.setFont(greenFont);

			addBorders(recommendedStyle);

			XSSFCellStyle notRecommendedStyle = workbook.createCellStyle();

			XSSFFont redFont = workbook.createFont();

			redFont.setBold(true);

			redFont.setColor(IndexedColors.RED.getIndex());

			notRecommendedStyle.setFont(redFont);

			addBorders(notRecommendedStyle);

			/*
			 * Headers
			 */

			String[] headers = {

					"SL No",

					"Vendor Business Name",

					"Required Qty",

					"Vendor Qty",

					"MRP",

					"Discount",

					"Final Amount",

					"Quote Total Amount",

					"Technical Specification",

					"Warranty Terms",

					"Payment Terms",

					"Vendor Rating",

					"Status"

			};

			/*
			 * Part 2 continues here...
			 */
			/*
			 * ===================================== Generate Individual Item Sheets
			 * =====================================
			 */

			for (Map.Entry<String, List<PLComparisonBean>> entry : itemMap.entrySet()) {

				String itemName = entry.getKey();

				List<PLComparisonBean> itemList = entry.getValue();

				String sheetName = itemName;

				if ("recommended".equalsIgnoreCase(status)) {

					sheetName = "REC_" + sheetName;

				} else {

					sheetName = "NOT_REC_" + sheetName;

				}

				// Excel sheet max length = 31

				if (sheetName.length() > 31) {

					sheetName = sheetName.substring(0, 31);

				}

				// Remove invalid Excel characters

				sheetName = sheetName.replaceAll("[\\\\/?*\\[\\]:]", "");

				XSSFSheet sheet = workbook.createSheet(sheetName);

				sheet.setDefaultColumnWidth(18);

				int rowIndex = 0;

				/*
				 * Title
				 */

				XSSFRow titleRow = sheet.createRow(rowIndex++);

				XSSFCell titleCell = titleRow.createCell(1);

				titleCell.setCellValue("MARUDHAR KESARI JAIN COLLEGE FOR WOMEN");

				titleCell.setCellStyle(titleStyle);

				sheet.addMergedRegion(new CellRangeAddress(0, 0, 1, 13));

				/*
				 * Item Name
				 */

				XSSFRow itemRow = sheet.createRow(rowIndex++);

				itemRow.createCell(1).setCellValue("Vendor Price Comparison : " + itemName);

				itemRow.getCell(1).setCellStyle(subTitleStyle);

				sheet.addMergedRegion(new CellRangeAddress(1, 1, 1, 13));

				/*
				 * Item Properties
				 */

				if (!itemList.isEmpty()) {

					XSSFRow propRow = sheet.createRow(rowIndex++);

					propRow.createCell(1).setCellValue("Item Properties");

					propRow.createCell(2).setCellValue(itemList.get(0).getGenitemproperty());

				}

				rowIndex++;

				/*
				 * Header Row
				 */

				XSSFRow headerRow = sheet.createRow(rowIndex++);

				for (int i = 0; i < headers.length; i++) {

					XSSFCell cell = headerRow.createCell(i + 1);

					cell.setCellValue(headers[i]);

					cell.setCellStyle(headerStyle);

				}

				/*
				 * Vendor Details
				 */

				int slNo = 1;

				for (PLComparisonBean bean : itemList) {

					XSSFRow row = sheet.createRow(rowIndex++);

					row.createCell(1).setCellValue(slNo++);

					row.createCell(2).setCellValue(bean.getBusinessname());

					row.createCell(3).setCellValue(bean.getQpquantity());

					row.createCell(4).setCellValue(bean.getVdrtotqty());

					row.createCell(5).setCellValue(bean.getVdrmrp());

					row.createCell(6).setCellValue(bean.getVdrdiscount());

					row.createCell(7).setCellValue(bean.getVdrfinamt());

					row.createCell(8).setCellValue(bean.getGrandtotalamount());

					row.createCell(9).setCellValue(bean.getTechspecs());

					row.createCell(10).setCellValue(bean.getWarrentyterms());

					row.createCell(11).setCellValue(bean.getPaymentterms());

					row.createCell(12).setCellValue(bean.getVendorRating());

					XSSFCell statusCell = row.createCell(13);

					statusCell.setCellValue(bean.getStatus());

					/*
					 * Status Color
					 */

					if ("recommended".equalsIgnoreCase(bean.getStatus())) {

						statusCell.setCellStyle(recommendedStyle);

					} else {

						statusCell.setCellStyle(notRecommendedStyle);

					}

					/*
					 * Normal cells
					 */

					for (int c = 1; c <= 12; c++) {

						if (row.getCell(c) != null) {

							row.getCell(c).setCellStyle(normalStyle);

						}

					}

				}

				sheet.createFreezePane(0, 5);

				/*
				 * Auto size columns
				 */

				for (int i = 1; i <= 13; i++) {

					sheet.autoSizeColumn(i);

				}

			}

			/*
			 * ===================================== Part 3 will add Summary Sheet and
			 * workbook.write(out) =====================================
			 */
			/*
			 * ===================================== Comparison Summary Sheet
			 * =====================================
			 */

			XSSFSheet summarySheet = workbook.createSheet("Comparison Summary");

			summarySheet.setDefaultColumnWidth(18);

			int summaryRow = 0;

			/*
			 * Summary Title
			 */

			XSSFRow summaryTitleRow = summarySheet.createRow(summaryRow++);

			XSSFCell summaryTitleCell = summaryTitleRow.createCell(1);

			summaryTitleCell.setCellValue("MARUDHAR KESARI JAIN COLLEGE FOR WOMEN");

			summaryTitleCell.setCellStyle(titleStyle);

			summarySheet.addMergedRegion(new CellRangeAddress(0, 0, 1, 8));

			/*
			 * Summary Subtitle
			 */

			XSSFRow summarySubRow = summarySheet.createRow(summaryRow++);

			XSSFCell summarySubCell = summarySubRow.createCell(1);

			summarySubCell.setCellValue("Vendor Price Comparison Summary");

			summarySubCell.setCellStyle(subTitleStyle);

			summarySheet.addMergedRegion(new CellRangeAddress(1, 1, 1, 8));

			summaryRow++;

			/*
			 * Summary Header
			 */

			String[] summaryHeaders = {

					"SL No",

					"Item Name",

					"Item Properties",

					"Best Vendor",

					"Lowest Final Amount",

					"Quote Total Amount",

					"Vendor Rating",

					"Status"

			};

			XSSFRow summaryHeaderRow = summarySheet.createRow(summaryRow++);

			for (int i = 0; i < summaryHeaders.length; i++) {

				XSSFCell cell = summaryHeaderRow.createCell(i + 1);

				cell.setCellValue(summaryHeaders[i]);

				cell.setCellStyle(headerStyle);

			}

			/*
			 * Find Best Vendor Per Item
			 */

			int summarySl = 1;

			for (Map.Entry<String, List<PLComparisonBean>> entry : itemMap.entrySet()) {

				PLComparisonBean bestVendor = null;

				double lowestAmount = Double.MAX_VALUE;

				for (PLComparisonBean bean : entry.getValue()) {

					try {

						double amount = Double.parseDouble(bean.getVdrfinamt());

						if (amount < lowestAmount) {

							lowestAmount = amount;

							bestVendor = bean;

						}

					} catch (Exception e) {

						// ignore invalid amount

					}

				}

				if (bestVendor != null) {

					XSSFRow row = summarySheet.createRow(summaryRow++);

					row.createCell(1).setCellValue(summarySl++);

					row.createCell(2).setCellValue(entry.getKey());

					row.createCell(3).setCellValue(bestVendor.getGenitemproperty());

					row.createCell(4).setCellValue(bestVendor.getBusinessname());

					row.createCell(5).setCellValue(bestVendor.getVdrfinamt());

					row.createCell(6).setCellValue(bestVendor.getGrandtotalamount());

					row.createCell(7).setCellValue(bestVendor.getVendorRating());

					XSSFCell statusCell = row.createCell(8);

					statusCell.setCellValue(bestVendor.getStatus());

					if ("recommended".equalsIgnoreCase(bestVendor.getStatus())) {

						statusCell.setCellStyle(recommendedStyle);

					} else {

						statusCell.setCellStyle(notRecommendedStyle);

					}

					for (int c = 1; c <= 7; c++) {

						row.getCell(c).setCellStyle(normalStyle);

					}

				}

			}

			summarySheet.createFreezePane(0, 3);

			for (int i = 1; i <= 8; i++) {

				summarySheet.autoSizeColumn(i);

			}

			/*
			 * Write Excel Response
			 */

			workbook.write(out);

		} // try workbook close

	} // doGet close

	/*
	 * ===================================== Create Header Style
	 * =====================================
	 */

	private XSSFCellStyle createHeaderStyle(XSSFWorkbook workbook, int size, short bgColor, short fontColor,
			boolean center) {

		XSSFCellStyle style = workbook.createCellStyle();

		XSSFFont font = workbook.createFont();

		font.setBold(true);

		font.setFontHeight(size);

		font.setColor(fontColor);

		style.setFont(font);

		style.setFillForegroundColor(bgColor);

		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		if (center) {

			style.setAlignment(HorizontalAlignment.CENTER);

		}

		return style;

	}

	/*
	 * ===================================== Border Style
	 * =====================================
	 */

	private void addBorders(XSSFCellStyle style) {

		style.setBorderTop(BorderStyle.THIN);

		style.setBorderBottom(BorderStyle.THIN);

		style.setBorderLeft(BorderStyle.THIN);

		style.setBorderRight(BorderStyle.THIN);

		style.setTopBorderColor(IndexedColors.BLACK.getIndex());

		style.setBottomBorderColor(IndexedColors.BLACK.getIndex());

		style.setLeftBorderColor(IndexedColors.BLACK.getIndex());

		style.setRightBorderColor(IndexedColors.BLACK.getIndex());

	}

}
