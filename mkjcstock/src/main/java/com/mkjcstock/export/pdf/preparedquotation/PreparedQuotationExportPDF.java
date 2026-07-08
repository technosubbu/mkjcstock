package com.mkjcstock.export.pdf.preparedquotation;

import java.awt.Color;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

import com.mkjcstock.export.pdf.settings.font.PdfBoxFont;
import com.mkjcstock.service.quotation.quoteprep.itemquotepreparation.QuotationPreparationService;
import com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean;

public class PreparedQuotationExportPDF {

	private final static Logger log = LogManager.getLogger(PreparedQuotationExportPDF.class);

	private static final float MARGIN = 40f;
	private static final Color HEADER_BG = new Color(0, 102, 204); // table header cell
	private static final Color ROW_ALT_BG = new Color(245, 245, 245);
	//private static final float PAGE_WIDTH = 841.89f;//landscape
	private static final float PAGE_WIDTH = 595.28f;//portrait
	private static final float PAGE_HEIGHT = 595.27f;

	private static final PDType1Font HELVETICA_BOLD = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
	private static final PDType1Font COURIER = new PDType1Font(Standard14Fonts.FontName.COURIER);
	private static final PDType1Font COURIER_BOLD_OBLIQUE = new PDType1Font(
			Standard14Fonts.FontName.COURIER_BOLD_OBLIQUE);

	// Mimic the iText FontFactory structure
	public static final PdfBoxFont TITLE_FONT = new PdfBoxFont(HELVETICA_BOLD, 16, Color.BLACK);
	public static final PdfBoxFont HEADER_FONT = new PdfBoxFont(HELVETICA_BOLD, 11, Color.WHITE);
	public static final PdfBoxFont CELL_FONT = new PdfBoxFont(COURIER, 12, Color.BLACK);
	public static final PdfBoxFont ANS_FONT = new PdfBoxFont(COURIER_BOLD_OBLIQUE, 14, Color.BLACK);

	private Image img;

	public static PDDocument createPDF(String fullPathFile, String fromdate, String todate,
			java.io.InputStream imgStream,String qureid) {

		PDDocument document = new PDDocument();

		try {
			
			/*
			 * PDRectangle landscapeA4 = new PDRectangle(PDRectangle.A4.getHeight(),
			 * PDRectangle.A4.getWidth()); PDPage page = new PDPage(landscapeA4);
			 */
			PDRectangle portraitA4 = new PDRectangle(PDRectangle.A4.getWidth(), PDRectangle.A4.getHeight());
			PDPage page = new PDPage(portraitA4);

			document.addPage(page);
			float currentY = portraitA4.getHeight() - MARGIN;

			// Open the content rendering stream
			try (PDPageContentStream contentStream = new PDPageContentStream(document, page,
					PDPageContentStream.AppendMode.APPEND, true)) {

				addMetaData(document);

				// Improved header (logo + title + date-block)
				try {
					// 1. Capture the new coordinate position returned from your image header drawer
					currentY = addReportHeader(document, contentStream, fromdate, imgStream, currentY);
					currentY = createTotalDaysBetweenDates(document, contentStream, fromdate, todate, currentY);

				} catch (Exception ex) {
					log.warn("Failed loading primary image header, dropping back to title line fallback.", ex);
					// FIX: Safely capture and re-assign the updated coordinate tracker to prevent
					// overlapping
					currentY = createTitleLine(contentStream, currentY);
					currentY = createTotalDaysBetweenDates(document, contentStream, fromdate, todate, currentY);
				}

				// currentY = createEmptyLineBetweenParagraph(currentY, 3); // empty line used

				// Fetch and render core data segments
				// getClassWiseStudentFeeDetails(document, contentStream, fromdate, todate);
				getQuotationHeaderDetails(document, contentStream, qureid);

				
				getSummaryDetails(document, contentStream, fromdate, todate,qureid);
				addSignatureSection(document);

				
				// Optional paths can pass signpath variable here if required
				// addSignatureToReport(document, contentStream, signpath);
				finalizeDocumentLayers(document);

			}
			document.save(new File(fullPathFile));
		} catch (IOException e) {
			log.error("Error creating PDF via PDFBox: " + e.getMessage(), e);
		}

		// Return document open so servlet can pipe it to client, servlet will close it!
		return document;
	}

	private static void addMetaData(PDDocument document) {
		document.getDocumentInformation().setCreator("MKJC");
		document.getDocumentInformation().setTitle("Quotation Summary");
	}

	// do add image header method

	private static float addReportHeader(PDDocument document, PDPageContentStream contentStream, String fromdate,
			java.io.InputStream imgStream, float currentY) throws IOException {

		PDImageXObject headerImg = null;

		//float pageWidth = 841.89f;// landscape
		float pageWidth =595.28f; // portrait
		try {

			if (imgStream != null) {

				// READ IMAGE STREAM AS BYTES
				byte[] imageBytes = imgStream.readAllBytes();

				System.out.println("HEADER IMAGE BYTES = " + imageBytes.length);

				// CREATE PDFBOX IMAGE DIRECTLY
				headerImg = PDImageXObject.createFromByteArray(document, imageBytes, "mkjc-header");

			} else {

				System.out.println("HEADER IMAGE STREAM IS NULL");
			}

		} catch (Exception ex) {

			log.error("Failed loading image stream", ex);

			headerImg = null;
		}

		// IMAGE SUCCESS
		if (headerImg != null) {

			float availableWidth = pageWidth - (MARGIN * 2);

			float maxHeight = 140f;

			float imgWidth = headerImg.getWidth();

			float imgHeight = headerImg.getHeight();

			float scale = Math.min(availableWidth / imgWidth, maxHeight / imgHeight);

			float finalWidth = imgWidth * scale;

			float finalHeight = imgHeight * scale;

			float imgX = MARGIN + ((availableWidth - finalWidth) / 2);

			float imgY = currentY - finalHeight - 10f;

			// BORDER
			float padding = 6f;

			float borderX = imgX - padding;

			float borderY = imgY - padding;

			float borderWidth = finalWidth + (padding * 2);

			float borderHeight = finalHeight + (padding * 2);

			contentStream.setLineWidth(2f);

			contentStream.setStrokingColor(Color.BLACK);

			contentStream.addRect(borderX, borderY, borderWidth, borderHeight);

			contentStream.stroke();

			// DRAW IMAGE
			contentStream.drawImage(headerImg, imgX, imgY, finalWidth, finalHeight);

			return borderY - 20f;

		} else {

			// FALLBACK TEXT
			String instiName = "MARUDHAR KESARI JAIN COLLEGE FOR WOMEN";

			contentStream.setFont(TITLE_FONT.getFont(), TITLE_FONT.getSize());

			contentStream.setNonStrokingColor(TITLE_FONT.getColor());

			float stringWidth = TITLE_FONT.getFont().getStringWidth(instiName) * TITLE_FONT.getSize() / 1000f;

			float textX = (pageWidth - stringWidth) / 2f;

			float textY = currentY - 30f;

			contentStream.beginText();

			contentStream.newLineAtOffset(textX, textY);

			contentStream.showText(instiName);

			contentStream.endText();

			return textY - 20f;
		}
	}

	private static float createTitleLine(PDPageContentStream contentStream, float currentY) throws IOException {
		String titleText = "Quotation Report";
		float pageWidth = 841.89f; // A4 Landscape Width

		// Use your custom font configuration rules (Mapping iText Times Roman to
		// standard Serif Bold)
		contentStream.setFont(ANS_FONT.getFont(), ANS_FONT.getSize()); // Or use your TITLE_FONT

		// 1. Calculate precise text dimensions to center it horizontally
		float stringWidth = ANS_FONT.getFont().getStringWidth(titleText) * ANS_FONT.getSize() / 1000f;
		float textX = (pageWidth - stringWidth) / 2f;
		float textY = currentY - 25f; // Position text safely below the previous element

		// 2. Replicate iText Chunk background padding metrics
		// Background parameters: left, top, right, bottom padding mimics: 1.5f, 1.5f,
		// 1.0f, 1.5f
		float padLeft = 1.5f;
		float padRight = 1.0f;
		float padTop = 1.5f;
		float padBottom = 1.5f;

		// Font height approximation (Cap height is roughly 70% of font size)
		float fontHeight = ANS_FONT.getSize() * 0.7f;

		float boxX = textX - padLeft;
		float boxY = textY - padBottom;
		float boxWidth = stringWidth + padLeft + padRight;
		float boxHeight = fontHeight + padTop + padBottom;

		// 3. Draw the background box FIRST (Underneath the text)
		contentStream.setNonStrokingColor(Color.LIGHT_GRAY);
		contentStream.addRect(boxX, boxY, boxWidth, boxHeight);
		contentStream.fill();

		// 4. Draw the text string SECOND (On top of the background)
		contentStream.setNonStrokingColor(ANS_FONT.getColor()); // Reset to text color (Black)
		contentStream.beginText();
		contentStream.newLineAtOffset(textX, textY);
		contentStream.showText(titleText);
		contentStream.endText();

		// 5. Return the updated cursor position including baseline padding
		return textY - 30f;
	}

	private static float createEmptyLineBetweenParagraph(float currentY, int number) {
		// 12 points is a standard font size baseline height for basic lines
		float standardLineHeight = 12f;

		// Move the cursor down by the number of empty rows requested
		float updatedY = currentY - (number * standardLineHeight);

		return updatedY;
	}

	private static void createHeaderCell(PDPageContentStream contentStream, String text, float x, float y,
			float cellWidth, float cellHeight) throws IOException {

		// 1. Draw Header Background
		contentStream.setNonStrokingColor(HEADER_BG);
		contentStream.addRect(x, y, cellWidth, cellHeight);
		contentStream.fill();

		// 2. Draw Border
		contentStream.setStrokingColor(Color.WHITE);
		contentStream.setLineWidth(1f);
		contentStream.addRect(x, y, cellWidth, cellHeight);
		contentStream.stroke();

		// 3. Font Settings
		contentStream.setFont(HEADER_FONT.getFont(), HEADER_FONT.getSize());

		contentStream.setNonStrokingColor(HEADER_FONT.getColor());

		// 4. Wrap Header Text
		float padding = 4f;

		float maxTextWidth = cellWidth - (padding * 2);

		List<String> lines = wrapText(text, HEADER_FONT.getFont(), HEADER_FONT.getSize(), maxTextWidth);

		float fontSize = HEADER_FONT.getSize();

		float lineHeight = fontSize * 1.2f;

		float totalTextHeight = lines.size() * lineHeight;

		// 5. Vertical Center
		float startY = y + ((cellHeight - totalTextHeight) / 2f) + totalTextHeight - lineHeight;

		// 6. Draw Each Wrapped Line
		for (String line : lines) {

			float textWidth = HEADER_FONT.getFont().getStringWidth(line) * fontSize / 1000f;

			float textX = x + ((cellWidth - textWidth) / 2f);

			contentStream.beginText();
			contentStream.newLineAtOffset(textX, startY);
			contentStream.showText(line);
			contentStream.endText();

			startY -= lineHeight;
		}
	}

	private static void drawBodyCell(PDPageContentStream contentStream, String text, float x, float y, float cellWidth,
			float cellHeight) throws IOException {

		// 1. Null Handling
		String textToDraw = (text == null || text.trim().isEmpty()) ? "-" : text.trim();

		// 2. Draw Border
		contentStream.setStrokingColor(Color.LIGHT_GRAY);
		contentStream.setLineWidth(0.5f);
		contentStream.addRect(x, y, cellWidth, cellHeight);
		contentStream.stroke();

		// 3. Font Settings
		contentStream.setFont(CELL_FONT.getFont(), CELL_FONT.getSize());

		contentStream.setNonStrokingColor(CELL_FONT.getColor());

		// 4. Wrapping Configuration
		float padding = 4f;

		float fontSize = CELL_FONT.getSize();

		float lineHeight = fontSize * 1.2f;

		float maxTextWidth = cellWidth - (padding * 2);

		// 5. Wrap Text
		List<String> lines = wrapText(textToDraw, CELL_FONT.getFont(), fontSize, maxTextWidth);

		// 6. Vertical Centering
		float totalTextHeight = lines.size() * lineHeight;

		float startY = y + ((cellHeight - totalTextHeight) / 2f) + totalTextHeight - lineHeight;

		// 7. Draw Wrapped Lines
		for (String line : lines) {

			if (startY < y + 2f) {
				break;
			}
			contentStream.beginText();
			contentStream.newLineAtOffset(x + padding, startY);
			contentStream.showText(line);
			contentStream.endText();
			startY -= lineHeight;
		}
	}

	/**
	 * Text wrapping helper method that splits a string into an array of lines based
	 * on the available width constraint.
	 */
	private static List<String> wrapText(String text, org.apache.pdfbox.pdmodel.font.PDFont font, float fontSize,
			float allowedWidth) throws IOException {
		List<String> result = new ArrayList<>();
		String[] words = text.split(" ");
		StringBuilder currentLine = new StringBuilder();

		for (String word : words) {
			String testLine = currentLine.length() == 0 ? word : currentLine.toString() + " " + word;
			float lineWidth = font.getStringWidth(testLine) * fontSize / 1000f;

			if (lineWidth > allowedWidth) {
				if (currentLine.length() > 0) {
					result.add(currentLine.toString());
					currentLine = new StringBuilder(word);
				} else {
					// Singular word is longer than the entire column width constraint: force wrap
					// it anyway
					result.add(testLine);
					currentLine = new StringBuilder();
				}
			} else {
				currentLine.append(currentLine.length() == 0 ? word : " " + word);
			}
		}
		if (currentLine.length() > 0) {
			result.add(currentLine.toString());
		}
		return result;
	}

	private static float calculateRowHeight(String[] values, float[] widths) throws IOException {

		float fontSize = CELL_FONT.getSize();
		float lineHeight = fontSize * 1.2f;
		int maxLines = 1;
		for (int i = 0; i < values.length; i++) {
			String value = values[i] == null ? "" : values[i];
			List<String> lines = wrapText(value, CELL_FONT.getFont(), fontSize, widths[i] - 8f);
			maxLines = Math.max(maxLines, lines.size());
		}
		return Math.max(25f, (maxLines * lineHeight) + 8f);
	}

	private static void applyAltBackground(PDPageContentStream contentStream, int rowIndex, float x, float y,
			float cellWidth, float cellHeight) throws IOException {
		// Replicate the iText modulo calculation for even rows (0, 2, 4...)
		if (rowIndex % 2 == 0) {
			contentStream.setNonStrokingColor(ROW_ALT_BG);
			contentStream.addRect(x, y, cellWidth, cellHeight);
			contentStream.fill();
		}
	}

	private static float createTotalDaysBetweenDates(PDDocument document, PDPageContentStream contentStream,
			String fromDate, String toDate, float currentY) throws IOException {

		// 1. Format the current live system timestamp matching your pattern
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy h:mm:ss a");
		String formattedDate = LocalDateTime.now().format(formatter);

		// 2. Render line 1: "Report Generated on: ..." (Using your CELL_FONT)
		contentStream.setFont(CELL_FONT.getFont(), CELL_FONT.getSize());
		contentStream.setNonStrokingColor(CELL_FONT.getColor());

		currentY -= 15f; // Drop down slightly from the previous section
		contentStream.beginText();
		contentStream.newLineAtOffset(40f, currentY); // 40f is your standard Left Margin
		contentStream.showText("Report Generated on: " + formattedDate);
		contentStream.endText();
		
		
		/*
		 * QuotationPreparationService service = new QuotationPreparationService();
		 * QuotationPreparationBean bean = new QuotationPreparationBean(); String
		 * qureidvalue=qureid; bean.setQureid(qureidvalue);
		 * getQuotationPreparationHeader
		 */
		
		/*
		 * // 3. Render line 2: "STARTING DATE: ... END DATE: ..." (Using your ANS_FONT)
		 * contentStream.setFont(ANS_FONT.getFont(), ANS_FONT.getSize());
		 * contentStream.setNonStrokingColor(ANS_FONT.getColor());
		 * 
		 * currentY -= 20f; // Drop down to create line spacing
		 * contentStream.beginText(); contentStream.newLineAtOffset(40f, currentY);
		 * contentStream.showText("STARTING DATE: " + fromDate + "        END DATE: " +
		 * toDate); contentStream.endText();
		 */

		// 4. Replicate the iText 'creteEmptyLineBetweenParagraph(preface, 1)' padding
		// behavior
		// currentY = createEmptyLineBetweenParagraph(currentY, 1); // Lowers cursor by
		// ~12f

		// 5. Render line 3: "Fee Collection details" subtitle section
		// Assuming 'subtitalfont' maps to your custom TITLE_FONT or a similar layout
		// standard
		contentStream.setFont(TITLE_FONT.getFont(), TITLE_FONT.getSize());
		contentStream.setNonStrokingColor(TITLE_FONT.getColor());

		currentY -= 20f; // Drop down to position subtitle line safely
		contentStream.beginText();
		contentStream.newLineAtOffset(40f, currentY);
		
		contentStream.showText("Quotation");
		contentStream.endText();
		
		

		// 6. Return the updated layout coordinate safely positioned below this entire
		// block
		return currentY - 15f;
	}

	private static void getQuotationHeaderDetails(PDDocument document,
	        PDPageContentStream initialContentStream,
	        String qureid) {

		
		
		
	    QuotationPreparationService service = new QuotationPreparationService();
	    QuotationPreparationBean bean = new QuotationPreparationBean();
	    bean.setQureid(qureid);

	    try {

	        QuotationPreparationBean headerBean = service.getQuotationPreparationHeader(bean);

	        QuotationPreparationBean StaffBean = new QuotationPreparationBean();
	        String username=headerBean.getUsername();
	        StaffBean.setUsername(username);
	        QuotationPreparationService serviceValue=new QuotationPreparationService();
	        
	        QuotationPreparationBean staffBean=serviceValue.getStaffNameValue(StaffBean);
	                   String staffname= staffBean.getStaffname();
	        
	        float leftMargin = 40f;
	        float rightMargin = 40f;
	        float rowHeight = 30f;

	        float tableWidth = PAGE_WIDTH - leftMargin - rightMargin;

	        float[] widths = calculateColumnWidths(tableWidth,
	                new float[] {1.2f, 2.5f, 1.2f, 2.3f});

	        float y = 630f;

	        PDPageContentStream cs = initialContentStream;

	        String[][] rows = {

	            { "Academic Year",
	                    headerBean.getAcademicyear() == null ? "" : headerBean.getAcademicyear(),
	                    "Date",
	                    headerBean.getDatevalue() == null ? "" : headerBean.getDatevalue() },

	            { "Department",
	                    headerBean.getDepartmenttype() == null ? "" : headerBean.getDepartmenttype(),
	                    "Prepared By",
	                    headerBean.getUsername() == null ? "" : staffname},

	            { "Block Name",
	                    headerBean.getBlockname() == null ? "" : headerBean.getBlockname(),
	                    "Floor Number",
	                    headerBean.getFloorname() == null ? "" : headerBean.getFloorname() },

	            { "Room Number",
	                    headerBean.getRoomnumber() == null ? "" : headerBean.getRoomnumber(),
	                    "Quote. No.",
	                    headerBean.getQuotationno() == null ? "" : headerBean.getQuotationno() }

	        };

	        drawHeaderInformationTable(cs, leftMargin, y, rowHeight, widths, rows);

	    } catch (Exception e) {
	        log.error("Error drawing quotation header", e);
	    }
	}
	private static void drawHeaderInformationTable(PDPageContentStream cs,
	        float leftMargin,
	        float startY,
	        float rowHeight,
	        float[] widths,
	        String[][] rows) throws IOException {

	    float y = startY;

	    for (String[] row : rows) {

	        float x = leftMargin;

	        for (int i = 0; i < row.length; i++) {

	            drawHeaderInfoCell(cs,
	                    row[i],
	                    x,
	                    y - rowHeight,
	                    widths[i],
	                    rowHeight,
	                    (i == 0 || i == 2));

	            x += widths[i];
	        }

	        y -= rowHeight;
	    }
	}
	
	private static void drawHeaderInfoCell(PDPageContentStream cs,
	        String text,
	        float x,
	        float y,
	        float width,
	        float height,
	        boolean label) throws IOException {

	    // White background
	    cs.setNonStrokingColor(Color.WHITE);
	    cs.addRect(x, y, width, height);
	    cs.fill();

	    // Border
	    cs.setStrokingColor(Color.LIGHT_GRAY);
	    cs.setLineWidth(0.5f);
	    cs.addRect(x, y, width, height);
	    cs.stroke();

	    // Font
	    if (label) {
	        cs.setFont(HELVETICA_BOLD, 10);
	    } else {
	        cs.setFont(COURIER, 10);
	    }

	    cs.setNonStrokingColor(Color.BLACK);

	    float padding = 5f;

	    List<String> lines = wrapText(
	            text == null ? "" : text,
	            label ? HELVETICA_BOLD : COURIER,
	            10,
	            width - 10);

	    float lineHeight = 12f;

	    float textY = y + height - 18f;

	    for (String line : lines) {

	        cs.beginText();
	        cs.newLineAtOffset(x + padding, textY);
	        cs.showText(line);
	        cs.endText();

	        textY -= lineHeight;
	    }
	}
	private static void getSummaryDetails(PDDocument document, PDPageContentStream initialContentStream,
			String fromDate, String toDate,String qureid) {
		QuotationPreparationService service = new QuotationPreparationService();
		QuotationPreparationBean bean = new QuotationPreparationBean();
		String qureidvalue=qureid;
		bean.setQureid(qureidvalue);
		try {

			List<QuotationPreparationBean> rawList = service.getQuotationPreparationItems(bean);

			float leftMargin = 40f;
			float rightMargin = 40f;
			float rowHeight = 40f;

			float tableWidth = PAGE_WIDTH - leftMargin - rightMargin;

			float[] widths = calculateColumnWidths(tableWidth, new float[] { 0.8f, 3f, 1.3f, 2.5f, 2.2f });

			//float[] yHolder = new float[] { 620f };//landscape
			float[] yHolder = new float[] { 500f };//portrait

			PDPageContentStream cs = initialContentStream;

			// Title

			cs.setFont(TITLE_FONT.getFont(), TITLE_FONT.getSize());

			cs.setNonStrokingColor(TITLE_FONT.getColor());

			//cs.beginText();
			//cs.newLineAtOffset(leftMargin, yHolder[0]);
			//cs.showText("1. Prepared Quotation Details");
			//cs.endText();

			yHolder[0] -= 20f;

			drawDepartmentTableHeader(cs, leftMargin, yHolder[0] - rowHeight, rowHeight, widths);

			yHolder[0] -= rowHeight;

			int rowIndex = 0;

			for (QuotationPreparationBean quoateBean : rawList) {

				String[] values = {

						String.valueOf(rowIndex + 1),

						quoateBean.getGenitemname() == null ? "" : quoateBean.getGenitemname()+" (Specifications: "+quoateBean.getGenitemproperty()+" )",
						quoateBean.getTotalquantity() == null ? "" : quoateBean.getTotalquantity(),
						quoateBean.getUnitprice() == null ? "" : quoateBean.getUnitprice(),
						quoateBean.getTotalamount() == null ? "" : quoateBean.getTotalamount()};

				float actualRowHeight = calculateRowHeight(values, widths);

				if (yHolder[0] - actualRowHeight < MARGIN + 40f) {

					cs.close();

					cs = createLandscapePage(document);

					yHolder[0] = 520f;

					drawDepartmentTableHeader(cs, leftMargin, yHolder[0] - rowHeight, rowHeight, widths);

					yHolder[0] -= rowHeight;
				}

				float currentCellY = yHolder[0] - actualRowHeight;

				drawRowBackground(cs, rowIndex, leftMargin, currentCellY, actualRowHeight, widths);

				drawDepartmentRow(cs, leftMargin, currentCellY, actualRowHeight, widths, values);

				yHolder[0] -= actualRowHeight;

				rowIndex++;
			}

			float endY = yHolder[0] - rowHeight;

			applyAltBackground(cs, rowIndex, leftMargin, endY, tableWidth, rowHeight);

			drawBodyCell(cs, "End of Summary", leftMargin, endY, tableWidth, rowHeight);

			cs.close();

		} catch (Exception e) {

			log.error("Error drawing Prepared Quotation Summary table in PDF", e);
		}
	}

	private static PDPageContentStream createLandscapePage(PDDocument document) throws IOException {

		PDPage page = new PDPage(new PDRectangle(PDRectangle.A4.getWidth(), PDRectangle.A4.getHeight()));
		document.addPage(page);

		return new PDPageContentStream(document, page, PDPageContentStream.AppendMode.APPEND, true, true);
	}

	private static void drawDepartmentRow(PDPageContentStream cs, float leftMargin, float currentY, float rowHeight,
			float[] widths, String[] values) throws IOException {

		float x = leftMargin;

		for (int i = 0; i < values.length; i++) {

			drawBodyCell(cs, values[i], x, currentY, widths[i], rowHeight);

			x += widths[i];
		}
	}

	private static void drawRowBackground(PDPageContentStream cs, int rowIndex, float leftMargin, float currentY,
			float rowHeight, float[] widths) throws IOException {

		float x = leftMargin;

		for (float width : widths) {

			applyAltBackground(cs, rowIndex, x, currentY, width, rowHeight);

			x += width;
		}
	}

	private static void drawDepartmentTableHeader(PDPageContentStream cs, float leftMargin, float y, float rowHeight,
			float[] widths) throws IOException {

		String[] headers = { "S.No", "Generic Item", "Quantity", "Unit Price", "Total Amount" };

		float x = leftMargin;

		for (int i = 0; i < headers.length; i++) {

			createHeaderCell(cs, headers[i], x, y, widths[i], rowHeight);

			x += widths[i];
		}
	}

	private static float[] calculateColumnWidths(float tableWidth, float[] weights) {

		float totalWeight = 0f;

		for (float weight : weights) {
			totalWeight += weight;
		}

		float[] widths = new float[weights.length];

		for (int i = 0; i < weights.length; i++) {
			widths[i] = (weights[i] / totalWeight) * tableWidth;
		}

		return widths;
	}

	public static void finalizeDocumentLayers(PDDocument document) throws IOException {
		int totalPages = document.getNumberOfPages();

		for (int i = 0; i < totalPages; i++) {
			PDPage page = document.getPage(i);
			int pageNumber = i + 1;

			// 1. DRAW THE BACKGROUND WATERMARK ("MKJC")
			try (PDPageContentStream bgStream = new PDPageContentStream(document, page,
					PDPageContentStream.AppendMode.PREPEND, true, true)) {
				PDType1Font watermarkFont = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
				float fontSize = 52f;
				bgStream.setFont(watermarkFont, fontSize);
				bgStream.setNonStrokingColor(new Color(217, 217, 217)); // 85% GrayColor equivalent

				String watermarkText = "MKJC";
				float stringWidth = watermarkFont.getStringWidth(watermarkText) * fontSize / 1000f;

				/*
				 * // Centered at X=420, Y=300 based on your iText configuration float textX =
				 * 420f - (stringWidth / 2f); float textY = 300f;
				 */
				// Centers text horizontally based on portrait width (595f)
				float textX = (595f / 2f) - (stringWidth / 2f); 

				// Positions text vertically (300f from the bottom-left origin)
				float textY = 200f; 

				bgStream.beginText();
				bgStream.newLineAtOffset(textX, textY);
				bgStream.showText(watermarkText);
				bgStream.endText();
			}

			// 2. DRAW THE FOREGROUND FOOTER
			try (PDPageContentStream footerStream = new PDPageContentStream(document, page,
					PDPageContentStream.AppendMode.APPEND, true, true)) {
				addFooter(footerStream, pageNumber, totalPages);
			}
		}
	}
	private static void addSignatureSection(PDDocument document) throws IOException {

	    PDPage lastPage = document.getPage(document.getNumberOfPages() - 1);

	    try (PDPageContentStream cs = new PDPageContentStream(
	            document,
	            lastPage,
	            PDPageContentStream.AppendMode.APPEND,
	            true,
	            true)) {

	        float pageWidth = lastPage.getMediaBox().getWidth();

	        // Position above footer
	        float y = 70f;

	        float x1 = 70f;
	        float x2 = pageWidth / 2f - 45f;
	        float x3 = pageWidth - 150f;

	        cs.setFont(HELVETICA_BOLD, 10);
	        cs.setNonStrokingColor(Color.BLACK);

	        // First line
	        cs.beginText();
	        cs.newLineAtOffset(x1, y);
	        cs.showText("Prepared By");
	        cs.endText();

	        cs.beginText();
	        cs.newLineAtOffset(x2, y);
	        cs.showText("Verified By");
	        cs.endText();

	        cs.beginText();
	        cs.newLineAtOffset(x3, y);
	        cs.showText("Principal");
	        cs.endText();

	        // Second line
	        cs.setFont(COURIER, 9);

	        cs.beginText();
	        cs.newLineAtOffset(x1, y - 18);
	        cs.showText("Sign & Seal");
	        cs.endText();

	        cs.beginText();
	        cs.newLineAtOffset(x2, y - 18);
	        cs.showText("Sign & Seal");
	        cs.endText();

	        cs.beginText();
	        cs.newLineAtOffset(x3, y - 18);
	        cs.showText("Sign & Seal");
	        cs.endText();
	    }
	}
	
	private static void drawSignature(PDPageContentStream cs,
	        float x,
	        float y,
	        float width,
	        String heading) throws IOException {

	    // Signature line
	    cs.moveTo(x, y);
	    cs.lineTo(x + width, y);
	    cs.stroke();

	    // Heading
	    cs.beginText();
	    cs.newLineAtOffset(x + 15, y - 15);
	    cs.showText(heading);
	    cs.endText();

	    // Sign & Seal
	    cs.beginText();
	    cs.newLineAtOffset(x + 20, y - 30);
	    cs.showText("Sign & Seal");
	    cs.endText();
	}
	/**
	 * PdfPTable footer layout precisely using pixel coordinates.
	 */
	private static void addFooter(PDPageContentStream canvas, int pageNumber, int totalPages) throws IOException {
	
		/*
		 * float footerX = 44f; float footerY = 50f; // Top-line coordinate boundary
		 * anchor float footerWidth = 760f; // Exact total width requested
		 */
		// 44f margin on both sides: 595f (total width) - 44f (left) - 44f (right) = 507f
	    float footerX = 44f;
	    float footerY = 50f; 
	    float footerWidth = 507f; // Exact total width for portrait margins
	    
		// 1. Draw the top bounding border line across the footer space
		canvas.setStrokingColor(Color.LIGHT_GRAY);
		canvas.setLineWidth(1f);
		canvas.moveTo(footerX, footerY);
		canvas.lineTo(footerX + footerWidth, footerY);
		canvas.stroke();

		// Baseline text coordinates placed cleanly below the drawn border line
		float textY = footerY - 20f;

		// 2. Draw Column 1: Copyright text (Left Aligned)
		PDType1Font boldFont = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
		canvas.setFont(boldFont, 12f);
		canvas.setNonStrokingColor(Color.BLACK);

		canvas.beginText();
		canvas.newLineAtOffset(footerX, textY);
		canvas.showText("\u00A9 MARUDHAR KESARI JAIN COLLEGE FOR WOMEN");
		canvas.endText();

		// 3. Draw Column 2 & 3 combined: Page Numbering (Right Aligned)
		PDType1Font regularFont = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
		canvas.setFont(regularFont, 8f);

		String pageString = String.format("Page %d of %d", pageNumber, totalPages);
		float stringWidth = regularFont.getStringWidth(pageString) * 8f / 1000f;

		// Push the X anchor rightward so the text elements flush perfectly with the
		// right margin end
		float rightTextX = (footerX + footerWidth) - stringWidth;

		canvas.beginText();
		canvas.newLineAtOffset(rightTextX, textY);
		canvas.showText(pageString);
		canvas.endText();
	}

}
