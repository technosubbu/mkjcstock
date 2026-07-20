package com.mkjcstock.export.excel.vendrprccompare;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.WorkbookUtil;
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

@WebServlet("/VendorPriceListCompareExcel")
public class VendorPriceListCompareExcel extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String qureid = request.getParameter("qureid");
		String acadid = request.getParameter("acadid");
		String depid = request.getParameter("depid");

		String fileName = "Vendor_Price_Comparison_" + System.currentTimeMillis() + ".xlsx";

		response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

		response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

		/*
		 * Fetch data
		 */

		PLComparisonBean filter = new PLComparisonBean();

		filter.setQureid(qureid);
		filter.setAcadid(acadid);
		filter.setDepid(depid);

		QuotePriceListComparisonService service = new QuotePriceListComparisonService();

		List<PLComparisonBean> rawList;

		try {

			rawList = service.getVdrBasPricLstComparisonDetails(filter);

			if (rawList == null) {
				rawList = new ArrayList<>();
			}

		} catch (Exception e) {

			throw new IOException("Unable to fetch quotation comparison data.", e);

		}

		/*
		 * Group records by Item Name
		 */

		Map<String, List<PLComparisonBean>> itemMap = new LinkedHashMap<>();

		for (PLComparisonBean bean : rawList) {

			String itemName = bean.getGenitemname();

			if (itemName == null || itemName.trim().isEmpty()) {
				itemName = "Unknown Item";
			}

			itemMap.computeIfAbsent(itemName, k -> new ArrayList<>()).add(bean);

		}

		try (XSSFWorkbook workbook = new XSSFWorkbook(); ServletOutputStream out = response.getOutputStream()) {

			/*
			 * ========================== Create Styles ==========================
			 */

			XSSFCellStyle titleStyle = createHeaderStyle(workbook, 16, IndexedColors.DARK_BLUE.getIndex(),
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
			recommendedStyle.setAlignment(HorizontalAlignment.CENTER);

			addBorders(recommendedStyle);

			XSSFCellStyle goodStyle = workbook.createCellStyle();

			XSSFFont blueFont = workbook.createFont();

			blueFont.setBold(true);
			blueFont.setColor(IndexedColors.BLUE.getIndex());

			goodStyle.setFont(blueFont);
			goodStyle.setAlignment(HorizontalAlignment.CENTER);

			addBorders(goodStyle);

			XSSFCellStyle averageStyle = workbook.createCellStyle();

			XSSFFont redFont = workbook.createFont();

			redFont.setBold(true);
			redFont.setColor(IndexedColors.RED.getIndex());

			averageStyle.setFont(redFont);
			averageStyle.setAlignment(HorizontalAlignment.CENTER);

			addBorders(averageStyle);

			CellStyle dateStyle = workbook.createCellStyle();

			CreationHelper helper = workbook.getCreationHelper();

			dateStyle.setDataFormat(helper.createDataFormat().getFormat("dd-MM-yyyy hh:mm:ss a"));

			addBorders((XSSFCellStyle) dateStyle);

			/*
			 * Vendor Comparison Headers
			 */

			String[] headers = {

					"SL No",

					"Vendor",

					"Required Qty",

					"Vendor Qty",

					"MRP",

					"Discount",

					"Final Amount",

					"Technical Specification",

					"Warranty",

					"Payment Terms",

					"Vendor Rating",

					"Recommendation"

			};

			/*
			 * Store best vendor of each item for Summary Sheet
			 */

			List<PLComparisonBean> summaryList = new ArrayList<>();

			/*
			 * ================================== Create Individual Item Sheets
			 * ==================================
			 */

			for (Map.Entry<String, List<PLComparisonBean>> entry : itemMap.entrySet()) {

				String itemName = entry.getKey();

				List<PLComparisonBean> vendors = entry.getValue();

				String safeSheetName = WorkbookUtil.createSafeSheetName(itemName);

				XSSFSheet sheet = workbook.createSheet(safeSheetName);

				sheet.setDefaultColumnWidth(18);

				int rowIndex = 0;
				/*
				 * ============================ Item Sheet Title Section
				 * ============================
				 */

				XSSFRow titleRow = sheet.createRow(rowIndex++);

				XSSFCell titleCell = titleRow.createCell(1);

				titleCell.setCellValue("MARUDHAR KESARI JAIN COLLEGE FOR WOMEN");

				titleCell.setCellStyle(titleStyle);

				sheet.addMergedRegion(new CellRangeAddress(0, 0, 1, 12));

				XSSFRow itemRow = sheet.createRow(rowIndex++);

				XSSFCell itemCell = itemRow.createCell(1);

				itemCell.setCellValue("Vendor Price Comparison - " + itemName);

				itemCell.setCellStyle(subTitleStyle);

				sheet.addMergedRegion(new CellRangeAddress(1, 1, 1, 12));

				/*
				 * Item Properties
				 */

				if (!vendors.isEmpty()) {

					XSSFRow propertyRow = sheet.createRow(rowIndex++);

					propertyRow.createCell(1).setCellValue("Item Properties");

					propertyRow.createCell(2).setCellValue(vendors.get(0).getGenitemproperty());

				}

				/*
				 * Generated Date
				 */

				XSSFRow dateRow = sheet.createRow(rowIndex++);

				dateRow.createCell(1).setCellValue("Generated Date");

				Cell dateCell = dateRow.createCell(2);

				dateCell.setCellValue(new Date());

				dateCell.setCellStyle(dateStyle);

				rowIndex++;

				/*
				 * ============================ Header Row ============================
				 */

				XSSFRow headerRow = sheet.createRow(rowIndex++);

				for (int i = 0; i < headers.length; i++) {

					XSSFCell cell = headerRow.createCell(i + 1);

					cell.setCellValue(headers[i]);

					cell.setCellStyle(headerStyle);

				}

				/*
				 * ============================ Vendor Data Rows ============================
				 */

				int slNo = 1;

				PLComparisonBean bestVendor = null;

				double lowestAmount = Double.MAX_VALUE;

				for (PLComparisonBean vendor : vendors) {

					XSSFRow row = sheet.createRow(rowIndex++);

					row.createCell(1).setCellValue(slNo++);

					row.createCell(2).setCellValue(vendor.getBusinessname());

					row.createCell(3).setCellValue(vendor.getQpquantity());

					row.createCell(4).setCellValue(vendor.getVdrtotqty());

					row.createCell(5).setCellValue(vendor.getVdrmrp());

					row.createCell(6).setCellValue(vendor.getVdrdiscount());

					row.createCell(7).setCellValue(vendor.getVdrfinamt());

					row.createCell(8).setCellValue(vendor.getTechspecs());

					row.createCell(9).setCellValue(vendor.getWarrentyterms());

					row.createCell(10).setCellValue(vendor.getPaymentterms());

					row.createCell(11).setCellValue(vendor.getVendorRating());

					XSSFCell recommendationCell = row.createCell(12);

					recommendationCell.setCellValue(vendor.getRecommendation());

					/*
					 * Apply Recommendation Color
					 */

					if ("Recommended".equalsIgnoreCase(vendor.getRecommendation())) {

						recommendationCell.setCellStyle(recommendedStyle);

					} else if ("Good".equalsIgnoreCase(vendor.getRecommendation())) {

						recommendationCell.setCellStyle(goodStyle);

					} else {

						recommendationCell.setCellStyle(averageStyle);

					}

					/*
					 * Normal style for other cells
					 */

					for (int c = 1; c <= 11; c++) {

						row.getCell(c).setCellStyle(normalStyle);

					}

					/*
					 * Find Lowest Final Amount
					 */

					try {

						if (vendor.getVdrfinamt() != null && !vendor.getVdrfinamt().trim().isEmpty()) {

							double amount = Double.parseDouble(vendor.getVdrfinamt());

							if (amount < lowestAmount) {

								lowestAmount = amount;

								bestVendor = vendor;

							}

						}

					} catch (NumberFormatException e) {

						// Ignore invalid amount

					}

				}

				/*
				 * Add Best Vendor for Summary Sheet
				 */

				if (bestVendor != null) {

					bestVendor.setRecommendation("Recommended");

					summaryList.add(bestVendor);

				}

				/*
				 * Sheet Formatting
				 */

				sheet.createFreezePane(0, 5);

				for (int i = 1; i <= 12; i++) {

					sheet.autoSizeColumn(i);

				}

			} // End Item Sheet Loop
			/*
			 * ================================== SUMMARY SHEET
			 * ==================================
			 */

			XSSFSheet summarySheet = workbook.createSheet("Comparison Summary");

			summarySheet.setDefaultColumnWidth(18);

			int summaryRowIndex = 0;

			/*
			 * Summary Title
			 */

			XSSFRow summaryTitleRow = summarySheet.createRow(summaryRowIndex++);

			XSSFCell summaryTitleCell = summaryTitleRow.createCell(1);

			summaryTitleCell.setCellValue("MARUDHAR KESARI JAIN COLLEGE FOR WOMEN");

			summaryTitleCell.setCellStyle(titleStyle);

			summarySheet.addMergedRegion(new CellRangeAddress(0, 0, 1, 7));

			/*
			 * Summary Subtitle
			 */

			XSSFRow summarySubRow = summarySheet.createRow(summaryRowIndex++);

			XSSFCell summarySubCell = summarySubRow.createCell(1);

			summarySubCell.setCellValue("Consolidated Vendor Comparison Summary");

			summarySubCell.setCellStyle(subTitleStyle);

			summarySheet.addMergedRegion(new CellRangeAddress(1, 1, 1, 7));

			summaryRowIndex++;

			/*
			 * Summary Headers
			 */

			String[] summaryHeaders = {

					"SL No",

					"Item Name",

					"Item Properties",

					"Best Vendor",

					"Lowest Final Amount",

					"Vendor Rating",

					"Recommendation"

			};

			XSSFRow summaryHeaderRow = summarySheet.createRow(summaryRowIndex++);

			for (int i = 0; i < summaryHeaders.length; i++) {

				XSSFCell cell = summaryHeaderRow.createCell(i + 1);

				cell.setCellValue(summaryHeaders[i]);

				cell.setCellStyle(headerStyle);

			}

			/*
			 * Summary Data
			 */

			int summarySlNo = 1;

			for (PLComparisonBean bean : summaryList) {

				XSSFRow row = summarySheet.createRow(summaryRowIndex++);

				row.createCell(1).setCellValue(summarySlNo++);

				row.createCell(2).setCellValue(bean.getGenitemname());

				row.createCell(3).setCellValue(bean.getGenitemproperty());

				row.createCell(4).setCellValue(bean.getBusinessname());

				row.createCell(5).setCellValue(bean.getVdrfinamt());

				row.createCell(6).setCellValue(bean.getVendorRating());

				XSSFCell statusCell = row.createCell(7);

				statusCell.setCellValue(bean.getRecommendation());

				if ("Recommended".equalsIgnoreCase(bean.getRecommendation())) {

					statusCell.setCellStyle(recommendedStyle);

				} else {

					statusCell.setCellStyle(normalStyle);

				}

				for (int c = 1; c <= 6; c++) {

					row.getCell(c).setCellStyle(normalStyle);

				}

			}

			summarySheet.createFreezePane(0, 3);

			for (int i = 1; i <= 7; i++) {

				summarySheet.autoSizeColumn(i);

			}

			/*
			 * Write Excel File
			 */

			workbook.write(out);

		} // workbook close

	} // doGet close

	/*
	 * ================================== Create Header Style
	 * ==================================
	 */

	private XSSFCellStyle createHeaderStyle(XSSFWorkbook workbook, int fontSize, short backgroundColor, short fontColor,
			boolean center) {

		XSSFCellStyle style = workbook.createCellStyle();

		XSSFFont font = workbook.createFont();

		font.setBold(true);

		font.setFontHeight(fontSize);

		font.setColor(fontColor);

		style.setFont(font);

		style.setFillForegroundColor(backgroundColor);

		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		if (center) {

			style.setAlignment(HorizontalAlignment.CENTER);

		}

		return style;

	}

	/*
	 * ================================== Add Borders
	 * ==================================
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
