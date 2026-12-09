package com.mkjcstock.export.pdf.itemchart;

import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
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
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import com.mkjcstock.bean.canteen.ItemBean;
import com.mkjcstock.export.pdf.settings.font.PdfBoxFont;
import com.mkjcstock.service.canteen.CanteenItemTypeService;

public class GenCanteenItemChartPDF {

	private final static Logger log = LogManager.getLogger(GenCanteenItemChartPDF.class);
	private static final float MARGIN = 40f;
	private static final Color HEADER_BG = new Color(0, 102, 204); // table header cell
	private static final Color ROW_ALT_BG = new Color(245, 245, 245);
	private static final float PAGE_WIDTH = 841.89f;
	private static final float PAGE_HEIGHT = 595.27f;
	private static final PDType1Font HELVETICA_BOLD = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
	private static final PDType1Font COURIER = new PDType1Font(Standard14Fonts.FontName.COURIER);
	private static final PDType1Font COURIER_BOLD = new PDType1Font(Standard14Fonts.FontName.COURIER);
	private static final PDType1Font COURIER_BOLD_OBLIQUE = new PDType1Font(
			Standard14Fonts.FontName.COURIER_BOLD_OBLIQUE);
	// Mimic the iText FontFactory structure
	public static final PdfBoxFont TITLE_FONT = new PdfBoxFont(HELVETICA_BOLD, 16, Color.BLACK);
	public static final PdfBoxFont HEADER_FONT = new PdfBoxFont(HELVETICA_BOLD, 11, Color.WHITE);
	public static final PdfBoxFont CELL_FONT = new PdfBoxFont(COURIER_BOLD, 16, Color.BLACK);
	//public static final PdfBoxFont ANS_FONT = new PdfBoxFont(COURIER_BOLD_OBLIQUE, 14, Color.BLACK);
	//private Image img;
	public static PDDocument createPDF(String fullPathFile, InputStream imgStream) {
		PDDocument document = new PDDocument();
		try {
			// Replicates PageSize.A4.rotate()
			PDRectangle landscapeA4 = new PDRectangle(PDRectangle.A4.getHeight(), PDRectangle.A4.getWidth());
			PDPage page = new PDPage(landscapeA4);
			document.addPage(page);
			float currentY = landscapeA4.getHeight() - MARGIN;
			// Open the content rendering stream
			try (PDPageContentStream contentStream = new PDPageContentStream(document, page,
					PDPageContentStream.AppendMode.APPEND, true)) {
				addMetaData(document);
				// Improved header (logo + title + date-block)
				try {
					// 1. Capture the new coordinate position returned from your image header drawer
					//currentY = addReportHeader(document, contentStream, imgStream, currentY);// header image
					currentY = createTotalDaysBetweenDates(document, contentStream,  currentY);

				} catch (Exception ex) {
					log.warn("Failed loading primary image header, dropping back to title line fallback.", ex);
					//currentY = createTitleLine(contentStream, currentY);
					currentY = createTotalDaysBetweenDates(document, contentStream,  currentY);
				}
				currentY = createEmptyLineBetweenParagraph(currentY, 3); // empty line used
				// Fetch and render core data segments
				// getClassWiseStudentFeeDetails(document, contentStream, fromdate, todate);
				getSummaryDetails(document, contentStream);
				// addSignatureToReport(document, contentStream, signpath);
				finalizeDocumentLayers(document);

			}
			document.save(new File(fullPathFile));
		} catch (IOException e) {
			log.error("Error creating PDF via PDFBox: " + e.getMessage(), e);
		}
		return document;
	}
	private static void addMetaData(PDDocument document) {
		document.getDocumentInformation().setCreator("MKJC");
		document.getDocumentInformation().setTitle("Campus Cafe Stock Report");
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

	private static List<String> wrapText(String text, PDFont font, float fontSize,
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
	
	

	private static float createTotalDaysBetweenDates(PDDocument document, PDPageContentStream contentStream,float currentY) throws IOException {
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
		contentStream.setFont(TITLE_FONT.getFont(), TITLE_FONT.getSize());
		contentStream.setNonStrokingColor(TITLE_FONT.getColor());
		currentY -= 20f; // Drop down to position subtitle line safely
		contentStream.beginText();
		contentStream.newLineAtOffset(40f, currentY);
		//contentStream.showText("Canteen Item Details");
		contentStream.endText();
		// 6. Return the updated layout coordinate safely positioned below this entire
		// block
		return currentY - 15f;
	}
	private static void getSummaryDetails(PDDocument document,PDPageContentStream cs) {
	    CanteenItemTypeService service = new CanteenItemTypeService();
	    try {
	        List<ItemBean> rawList = service.getCanteenItemTypes();
	        float leftMargin = 40f;
	        float topY = 510f;
	        // Configure number of sections
	        int sections = 3;
	        float pageWidth = PAGE_WIDTH - (leftMargin * 2);
	        float sectionWidth = pageWidth / sections;
	        // Each section has Item ID and Item Name
	        float idWidth = 40f;
	        float nameWidth = sectionWidth - idWidth;
	        float rowHeight = 25f;
	        // Title
	        cs.setFont(TITLE_FONT.getFont(), TITLE_FONT.getSize());
	        cs.setNonStrokingColor(Color.BLACK);
	        cs.beginText();
	        cs.newLineAtOffset(leftMargin, topY);
	        cs.showText("MKJC Campus Cafe Item Details");
	        cs.endText();
	        topY -= 30f;
	        // Draw three section headers
	        for (int i = 0; i < sections; i++) {
	            float x = leftMargin + (i * sectionWidth);
	            createHeaderCell(
	                    cs, "ID",
	                    x, topY - rowHeight,
	                    idWidth, rowHeight
	            );
	            createHeaderCell(
	                    cs, "Item Name",
	                    x + idWidth, topY - rowHeight,
	                    nameWidth, rowHeight
	            );
	        }
	        topY -= rowHeight;

	        // Calculate rows per section
	        int totalItems = rawList.size();
	        int rowsPerSection = (int) Math.ceil((double) totalItems / sections);

	        for (int row = 0; row < rowsPerSection; row++) {

	            float currentY = topY - ((row + 1) * rowHeight);

	            for (int section = 0; section < sections; section++) {

	                int index = (section * rowsPerSection) + row;

	                if (index >= totalItems) {
	                    continue;
	                }

	                ItemBean item = rawList.get(index);
	                float x = leftMargin + (section * sectionWidth);
	                String itemId = item.getItemid() == null
	                        ? ""
	                        : item.getItemid().toString();
	                String itemName = item.getItemname() == null
	                        ? ""
	                        : item.getItemname();
	                // Alternate row background
	                if (row % 2 == 0) {
	                    cs.setNonStrokingColor(ROW_ALT_BG);
	                    cs.addRect(x, currentY, sectionWidth, rowHeight);
	                    cs.fill();
	                }

	                drawBodyCell(
	                        cs, itemId,
	                        x, currentY,
	                        idWidth, rowHeight
	                );

	                drawBodyCell(
	                        cs, itemName,
	                        x + idWidth, currentY,
	                        nameWidth, rowHeight
	                );
	            }
	        }

	    } catch (Exception e) {
	        log.error("Error generating multi-column PDF", e);
	    }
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
				// Centered at X=420, Y=300 based on your iText configuration
				float textX = 420f - (stringWidth / 2f);
				float textY = 300f;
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
	private static void addFooter(PDPageContentStream canvas, int pageNumber, int totalPages) throws IOException {
		// Layout alignments configured from your: footer.writeSelectedRows(0, 7, 44,
		// 50, canvas);
		float footerX = 44f;
		float footerY = 50f; // Top-line coordinate boundary anchor
		float footerWidth = 760f; // Exact total width requested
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
