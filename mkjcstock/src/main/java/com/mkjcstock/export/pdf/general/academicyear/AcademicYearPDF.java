package com.mkjcstock.export.pdf.general.academicyear;

import java.awt.Color;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import java.net.MalformedURLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

import com.mkjcstock.bean.general.academicyear.AcademicYearBean;
import com.mkjcstock.export.pdf.settings.font.PdfBoxFont;
import com.mkjcstock.service.general.academicyear.AcademicYearService;

/*import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.GrayColor;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfTemplate;
import com.itextpdf.text.pdf.PdfWriter;
*/


public class AcademicYearPDF {

	private final static Logger log = LogManager.getLogger(AcademicYearPDF.class);

	/*
	 * // Visual constants (fonts & colors) private static final Font TITLE_FONT =
	 * FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, BaseColor.BLACK); private
	 * static final Font HEADER_FONT =
	 * FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11, BaseColor.WHITE); private
	 * static final Font CELL_FONT = FontFactory.getFont(FontFactory.COURIER, 12,
	 * Font.NORMAL,BaseColor.BLACK); private static final Font ANS_FONT =
	 * FontFactory.getFont(FontFactory.COURIER, 14,
	 * Font.BOLDITALIC,BaseColor.BLACK); private static final BaseColor HEADER_BG =
	 * new BaseColor(33, 94, 171); // deep blue private static final BaseColor
	 * ROW_ALT_BG = new BaseColor(245, 245, 245); // very light gray private static
	 * Font subtitalfont = new Font(Font.FontFamily.TIMES_ROMAN, 14, Font.BOLD,
	 * BaseColor.BLUE); private static Font TIME_ROMAN_SMALL = new
	 * Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
	 * 
	 * private static final PDType1Font HELVETICA_BOLD = new
	 * PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD); private static final
	 * PDType1Font COURIER_REGULAR = new
	 * PDType1Font(Standard14Fonts.FontName.COURIER); private static final
	 * PDType1Font COURIER_BOLD_OBLIQUE = new
	 * PDType1Font(Standard14Fonts.FontName.COURIER_BOLD_OBLIQUE); private static
	 * final PDType1Font TIMES_BOLD = new
	 * PDType1Font(Standard14Fonts.FontName.TIMES_BOLD);
	 * 
	 * // --- Sizes --- private static final float TITLE_SIZE = 16f; private static
	 * final float HEADER_SIZE = 11f; private static final float CELL_SIZE = 12f;
	 * private static final float ANS_SIZE = 14f; private static final float
	 * SUBTITLE_SIZE = 14f; private static final float TIME_ROMAN_SMALL_SIZE = 12f;
	 * 
	 * // --- Colors (Using java.awt.Color) --- private static final Color
	 * COLOR_BLACK = Color.BLACK; private static final Color COLOR_WHITE =
	 * Color.WHITE; private static final Color COLOR_BLUE = Color.BLUE; private
	 * static final Color HEADER_BG = new Color(33, 94, 171); // Deep Blue private
	 * static final Color ROW_ALT_BG = new Color(245, 245, 245); // Very Light Gray
	 */
	private static final float MARGIN = 40f;
	private static final Color HEADER_BG = new Color(0, 102, 204); // table header cell
	private static final Color ROW_ALT_BG = new Color(245, 245, 245); 
	private static final float PAGE_WIDTH = 841.89f;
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

	public static PDDocument createPDF(
	        String fullPathFile,
	        String fromdate,
	        String todate,
	        java.io.InputStream imgStream
	       ) {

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
					currentY = addReportHeader(document, contentStream, fromdate, imgStream, currentY);
					currentY = createTotalDaysBetweenDates(document, contentStream, fromdate, todate, currentY);
		            
				} catch (Exception ex) {
					log.warn("Failed loading primary image header, dropping back to title line fallback.", ex);
					// FIX: Safely capture and re-assign the updated coordinate tracker to prevent overlapping
					currentY = createTitleLine(contentStream, currentY);
					currentY = createTotalDaysBetweenDates(document, contentStream, fromdate, todate, currentY);
				}
				
				//currentY = createEmptyLineBetweenParagraph(currentY, 3); // empty line used
				

				// Fetch and render core data segments
				// getClassWiseStudentFeeDetails(document, contentStream, fromdate, todate);
				getSummaryDetails(document, contentStream, fromdate, todate);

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
		document.getDocumentInformation().setTitle("Academic Year Summary");
	}
	
	//do add image header method
	
	

	private static float addReportHeader(
	        PDDocument document,
	        PDPageContentStream contentStream,
	        String fromdate,
	        java.io.InputStream imgStream,
	        float currentY) throws IOException {

	    PDImageXObject headerImg = null;

	    float pageWidth = 841.89f;

	    try {

	        if (imgStream != null) {

	            // READ IMAGE STREAM AS BYTES
	            byte[] imageBytes = imgStream.readAllBytes();

	            System.out.println(
	                    "HEADER IMAGE BYTES = "
	                            + imageBytes.length);

	            // CREATE PDFBOX IMAGE DIRECTLY
	            headerImg = PDImageXObject.createFromByteArray(
	                    document,
	                    imageBytes,
	                    "mkjc-header");

	        } else {

	            System.out.println(
	                    "HEADER IMAGE STREAM IS NULL");
	        }

	    } catch (Exception ex) {

	        log.error(
	                "Failed loading image stream",
	                ex);

	        headerImg = null;
	    }

	    // IMAGE SUCCESS
	    if (headerImg != null) {

	        float availableWidth =
	                pageWidth - (MARGIN * 2);

	        float maxHeight = 140f;

	        float imgWidth = headerImg.getWidth();

	        float imgHeight = headerImg.getHeight();

	        float scale = Math.min(
	                availableWidth / imgWidth,
	                maxHeight / imgHeight);

	        float finalWidth = imgWidth * scale;

	        float finalHeight = imgHeight * scale;

	        float imgX =
	                MARGIN
	                        + ((availableWidth - finalWidth) / 2);

	        float imgY =
	                currentY - finalHeight - 10f;

	        // BORDER
	        float padding = 6f;

	        float borderX = imgX - padding;

	        float borderY = imgY - padding;

	        float borderWidth =
	                finalWidth + (padding * 2);

	        float borderHeight =
	                finalHeight + (padding * 2);

	        contentStream.setLineWidth(2f);

	        contentStream.setStrokingColor(Color.BLACK);

	        contentStream.addRect(
	                borderX,
	                borderY,
	                borderWidth,
	                borderHeight);

	        contentStream.stroke();

	        // DRAW IMAGE
	        contentStream.drawImage(
	                headerImg,
	                imgX,
	                imgY,
	                finalWidth,
	                finalHeight);

	        return borderY - 20f;

	    } else {

	        // FALLBACK TEXT
	        String instiName =
	                "MARUDHAR KESARI JAIN COLLEGE FOR WOMEN";

	        contentStream.setFont(
	                TITLE_FONT.getFont(),
	                TITLE_FONT.getSize());

	        contentStream.setNonStrokingColor(
	                TITLE_FONT.getColor());

	        float stringWidth =
	                TITLE_FONT.getFont()
	                        .getStringWidth(instiName)
	                        * TITLE_FONT.getSize()
	                        / 1000f;

	        float textX =
	                (pageWidth - stringWidth) / 2f;

	        float textY =
	                currentY - 30f;

	        contentStream.beginText();

	        contentStream.newLineAtOffset(
	                textX,
	                textY);

	        contentStream.showText(instiName);

	        contentStream.endText();

	        return textY - 20f;
	    }
	}



	
	private static float createTitleLine(PDPageContentStream contentStream, float currentY) throws IOException {
	    String titleText = "STAFFS ATTENDANCE REPORT";
	    float pageWidth = 841.89f; // A4 Landscape Width
	    
	    // Use your custom font configuration rules (Mapping iText Times Roman to standard Serif Bold)
	    contentStream.setFont(ANS_FONT.getFont(), ANS_FONT.getSize()); // Or use your TITLE_FONT

	    // 1. Calculate precise text dimensions to center it horizontally
	    float stringWidth = ANS_FONT.getFont().getStringWidth(titleText) * ANS_FONT.getSize() / 1000f;
	    float textX = (pageWidth - stringWidth) / 2f;
	    float textY = currentY - 25f; // Position text safely below the previous element

	    // 2. Replicate iText Chunk background padding metrics
	    // Background parameters: left, top, right, bottom padding mimics: 1.5f, 1.5f, 1.0f, 1.5f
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
		

	private static void createHeaderCell(PDPageContentStream contentStream, String text, 
			float x, float y, float cellWidth, float cellHeight) throws IOException {

		// 1. Draw and Fill the Cell Background Rectangle
		contentStream.setNonStrokingColor(HEADER_BG);
		contentStream.addRect(x, y, cellWidth, cellHeight);
		contentStream.fill();

		// 2. Draw the White Cell Borders (Replicating iText BorderColor)
		contentStream.setStrokingColor(Color.WHITE);
		contentStream.setLineWidth(1f);
		contentStream.addRect(x, y, cellWidth, cellHeight);
		contentStream.stroke();

		// 3. Configure Your Custom Header Font Properties
		contentStream.setFont(HEADER_FONT.getFont(), HEADER_FONT.getSize());
		contentStream.setNonStrokingColor(HEADER_FONT.getColor()); // Usually white text

		// 4. Calculate Text Centering (Horizontal Alignment)
		float stringWidth = HEADER_FONT.getFont().getStringWidth(text) * HEADER_FONT.getSize() / 1000f;
		// Handle basic text truncation or overflow safety if text is wider than the cell
		if (stringWidth > cellWidth) {
			stringWidth = cellWidth - 4f; 
		}
		float textX = x + ((cellWidth - stringWidth) / 2f);

		// 5. Calculate Vertical Text Alignment (Middle Alignment)
		// Font cap height is roughly 70% of total font size metric points
		float fontHeight = HEADER_FONT.getSize() * 0.7f;
		float textY = y + ((cellHeight - fontHeight) / 2f);

		// 6. Draw the text string onto the cell asset layer
		contentStream.beginText();
		contentStream.newLineAtOffset(textX, textY);
		contentStream.showText(text);
		contentStream.endText();
	}
	private static void drawBodyCell(PDPageContentStream contentStream, String text, 
			float x, float y, float cellWidth, float cellHeight) throws IOException {

		// 1. Replicate null/empty fallback matching your iText rules
		String textToDraw = (text == null || text.trim().isEmpty()) ? "-" : text;

		// 2. Draw the standard cell grid boundaries (Replicating iText cell lines)
		contentStream.setStrokingColor(Color.LIGHT_GRAY); // Clean grid separation
		contentStream.setLineWidth(0.5f);
		contentStream.addRect(x, y, cellWidth, cellHeight);
		contentStream.stroke();

		// 3. Configure cell font properties using your custom CELL_FONT definition
		contentStream.setFont(CELL_FONT.getFont(), CELL_FONT.getSize());
		contentStream.setNonStrokingColor(CELL_FONT.getColor());

		// 4. Calculate layout parameters incorporating padding rules
		float paddingLeft = 4f; 
		float paddingTop = 4f;
		float fontSize = CELL_FONT.getSize();
		float leading = fontSize * 1.2f; // Distance between wrapped text lines

		// Compute internal available area space bounds
		float maxTextWidth = cellWidth - (paddingLeft * 2);

		// 5. Run the string tokenizer to break long sentences into wrapped lines
		List<String> lines = wrapText(textToDraw, CELL_FONT.getFont(), fontSize, maxTextWidth);

		// 6. Loop through and draw each text fragment line item downwards inside the cell
		// PDFBox anchors text elements on their baseline, so we start drawing from the top-left downward
		float currentTextY = y + cellHeight - paddingTop - (fontSize * 0.75f); 

		for (String line : lines) {
			// Stop drawing if text wrapped completely past the boundaries of this row's height
			if (currentTextY < y + 2f) {
				break; 
			}

			contentStream.beginText();
			contentStream.newLineAtOffset(x + paddingLeft, currentTextY);
			contentStream.showText(line);
			contentStream.endText();

			currentTextY -= leading; // Drop cursor down for the wrapped split phrase line
		}
	}

	/**
	 * Text wrapping helper method that splits a string into an array of lines based on the available width constraint.
	 */
	private static List<String> wrapText(String text, org.apache.pdfbox.pdmodel.font.PDFont font, float fontSize, float allowedWidth) throws IOException {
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
					// Singular word is longer than the entire column width constraint: force wrap it anyway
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

	private static void applyAltBackground(PDPageContentStream contentStream, int rowIndex, 
			float x, float y, float cellWidth, float cellHeight) throws IOException {
		// Replicate the iText modulo calculation for even rows (0, 2, 4...)
		if (rowIndex % 2 == 0) {
			contentStream.setNonStrokingColor(ROW_ALT_BG);
			contentStream.addRect(x, y, cellWidth, cellHeight);
			contentStream.fill();
		}
	}

	private static float createTotalDaysBetweenDates(org.apache.pdfbox.pdmodel.PDDocument document, 
			PDPageContentStream contentStream, 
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

		/*// 3. Render line 2: "STARTING DATE: ... END DATE: ..." (Using your ANS_FONT)
		contentStream.setFont(ANS_FONT.getFont(), ANS_FONT.getSize());
		contentStream.setNonStrokingColor(ANS_FONT.getColor());

		currentY -= 20f; // Drop down to create line spacing
		contentStream.beginText();
		contentStream.newLineAtOffset(40f, currentY);
		contentStream.showText("STARTING DATE: " + fromDate + "        END DATE: " + toDate);
		contentStream.endText();*/

		// 4. Replicate the iText 'creteEmptyLineBetweenParagraph(preface, 1)' padding behavior
		//currentY = createEmptyLineBetweenParagraph(currentY, 1); // Lowers cursor by ~12f

		// 5. Render line 3: "Fee Collection details" subtitle section 
		// Assuming 'subtitalfont' maps to your custom TITLE_FONT or a similar layout standard
		contentStream.setFont(TITLE_FONT.getFont(), TITLE_FONT.getSize());
		contentStream.setNonStrokingColor(TITLE_FONT.getColor());

		currentY -= 20f; // Drop down to position subtitle line safely
		contentStream.beginText();
		contentStream.newLineAtOffset(40f, currentY);
		contentStream.showText("Academic Year Details");
		contentStream.endText();

		// 6. Return the updated layout coordinate safely positioned below this entire block
		return currentY - 15f; 
	}

		

		

	private static void getSummaryDetails(PDDocument document, PDPageContentStream contentStream, String fromDate, String toDate) {
	    AcademicYearService service = new AcademicYearService();

	    try {
	        // 1. Fetch academic records using your service
	        List<AcademicYearBean> rawList = service.getAcademicYearList();

	        // 2. Define Section Coordinates & Heights
	        float leftMargin = 40f;
	        float rightMargin = 40f;
	        float tableWidth = PAGE_WIDTH - leftMargin - rightMargin; // 841.89 - 80 = 761.89f

	        // Define exact column fractions based on your configuration proportions (4f, 3f)
	        float totalWeights = 1f + 3f + 3f;

	        float serialWidth =
	                (1f / totalWeights) * tableWidth;

	        float col1Width =
	                (3f / totalWeights) * tableWidth;

	        float col2Width =
	                (3f / totalWeights) * tableWidth;

	        float rowHeight = 25f; // Standard text row spacing height metric
	        
	        // Compute structural starting top Y-anchor baseline dynamically below the main headers
	        float tableTopY = 320f; 

	        // 3. Draw Subtitle Section Heading
	        contentStream.setFont(TITLE_FONT.getFont(), TITLE_FONT.getSize());
	        contentStream.setNonStrokingColor(TITLE_FONT.getColor());
	        
	        contentStream.beginText();
	        contentStream.newLineAtOffset(leftMargin, tableTopY);
	        contentStream.showText("1. Academic Year Summary");
	        contentStream.endText();

	        // Shift anchor cursor downwards past paragraph space boundaries
	        tableTopY -= 20f;

	        // 4. Render Table Header Cells Row
	        createHeaderCell(
	                contentStream,
	                "S.No",
	                leftMargin,
	                tableTopY - rowHeight,
	                serialWidth,
	                rowHeight);

	        createHeaderCell(
	                contentStream,
	                "Academic Year",
	                leftMargin + serialWidth,
	                tableTopY - rowHeight,
	                col1Width,
	                rowHeight);

	        createHeaderCell(
	                contentStream,
	                "Description",
	                leftMargin + serialWidth + col1Width,
	                tableTopY - rowHeight,
	                col2Width,
	                rowHeight);
	        // Update table cursor coordinate anchor past header height bounds
	        tableTopY -= rowHeight;

	        int rowIndex = 0;

	        // 5. Loop over data collections and construct tabular row layout
	        for (AcademicYearBean bean : rawList) {
	            
	            // Check canvas bottom constraints safely to prevent page layout bleed overflows
	            if (tableTopY - rowHeight < MARGIN + 40f) {
	                log.warn("Table content too large for single page landscape layout context. Truncating loop.");
	                break;
	            }

	            // Extract values directly from properties with no conversions or alterations
	            String academicYearText = (bean.getAcademicyear() == null) ? "" : bean.getAcademicyear();
	            String descriptionText = (bean.getDescription() == null) ? "" : bean.getDescription();

	            float currentCellY = tableTopY - rowHeight;

	            // Apply alternating zebra stripe backgrounds
	            String serialNo = String.valueOf(rowIndex + 1);

	            applyAltBackground(
	                    contentStream,
	                    rowIndex,
	                    leftMargin,
	                    currentCellY,
	                    serialWidth,
	                    rowHeight);

	            applyAltBackground(
	                    contentStream,
	                    rowIndex,
	                    leftMargin + serialWidth,
	                    currentCellY,
	                    col1Width,
	                    rowHeight);

	            applyAltBackground(
	                    contentStream,
	                    rowIndex,
	                    leftMargin + serialWidth + col1Width,
	                    currentCellY,
	                    col2Width,
	                    rowHeight);

	            // SERIAL NUMBER
	            drawBodyCell(
	                    contentStream,
	                    serialNo,
	                    leftMargin,
	                    currentCellY,
	                    serialWidth,
	                    rowHeight);

	            // ACADEMIC YEAR
	            drawBodyCell(
	                    contentStream,
	                    academicYearText,
	                    leftMargin + serialWidth,
	                    currentCellY,
	                    col1Width,
	                    rowHeight);

	            // DESCRIPTION
	            drawBodyCell(
	                    contentStream,
	                    descriptionText,
	                    leftMargin + serialWidth + col1Width,
	                    currentCellY,
	                    col2Width,
	                    rowHeight);
	            // Move cursor down one slot row steps
	            tableTopY -= rowHeight;
	            rowIndex++;
	        }

	        // 6. Append Final Summary End Bar Row Block
	        float grandTotalY = tableTopY - rowHeight;
	        String endOfTableStr = "End of Summary";
	        
	        applyAltBackground(
	                contentStream,
	                rowIndex,
	                leftMargin,
	                grandTotalY,
	                tableWidth,
	                rowHeight);

	        drawBodyCell(
	                contentStream,
	                endOfTableStr,
	                leftMargin,
	                grandTotalY,
	                tableWidth,
	                rowHeight);
	    } catch (Exception e) {
	        log.error("Error drawing ClassWiseFeeTypeSummary layout inside PDFBox stream canvas context.", e);
	    }
	}


	
		 public static void finalizeDocumentLayers(PDDocument document) throws IOException {
		        int totalPages = document.getNumberOfPages();
		        
		        for (int i = 0; i < totalPages; i++) {
		            PDPage page = document.getPage(i);
		            int pageNumber = i + 1;

		            // 1. DRAW THE BACKGROUND WATERMARK ("MKJC")
		            try (PDPageContentStream bgStream = new PDPageContentStream(document, page, PDPageContentStream.AppendMode.PREPEND, true, true)) {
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
		            try (PDPageContentStream footerStream = new PDPageContentStream(document, page, PDPageContentStream.AppendMode.APPEND, true, true)) {
		                addFooter(footerStream, pageNumber, totalPages);
		            }
		        }
		    }

		    /**
		     * Replicates your 3-column iText PdfPTable footer layout precisely using pixel coordinates.
		     */
		    private static void addFooter(PDPageContentStream canvas, int pageNumber, int totalPages) throws IOException {
		        // Layout alignments configured from your: footer.writeSelectedRows(0, 7, 44, 50, canvas);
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
		        
		        // Push the X anchor rightward so the text elements flush perfectly with the right margin end
		        float rightTextX = (footerX + footerWidth) - stringWidth;

		        canvas.beginText();
		        canvas.newLineAtOffset(rightTextX, textY);
		        canvas.showText(pageString);
		        canvas.endText();
		    }

		
	}
