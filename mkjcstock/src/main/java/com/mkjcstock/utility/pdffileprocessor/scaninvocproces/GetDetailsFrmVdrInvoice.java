package com.mkjcstock.utility.pdffileprocessor.scaninvocproces;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.apache.pdfbox.rendering.ImageType;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import java.awt.image.BufferedImage;

@WebServlet("/GetDetailsFrmVdrInvoice")
@MultipartConfig
public class GetDetailsFrmVdrInvoice extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String UPLOAD_DIR = "/opt/stockerp/invoicecopy/";
	private static final String TESSDATA_PATH = "/usr/share/tesseract-ocr/5/tessdata";

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String gstPercentage = "";
		String cgstPercentage = "0";
		String sgstPercentage = "0";
		String igstPercentage = "0";
		
		//String serialsvalues="";
		// System.out.println("=== GetDetailsFrmVdrInvoice servlet called ===");
		
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");

		// String itemName = request.getParameter("itemName");
		String itemName = request.getParameter("itemName");
		
		if (itemName != null) {
			// Replaces all sequential tab, carriage return, and newline characters with a
			// single space, then trims ends
			itemName = itemName.replaceAll("\\s+", " ").trim();
		}

		String fileName = request.getParameter("fileName");

		if (itemName == null || fileName == null || itemName.trim().isEmpty() || fileName.trim().isEmpty()) {
			response.getWriter().write("{\"found\":false}");
			return;
		}

		File pdfFile = new File(UPLOAD_DIR, fileName);
		if (!pdfFile.exists()) {
			response.getWriter().write("{\"found\":false, \"message\":\"File missing.\"}");
			return;
		}

		/*
		 * StringBuilder extractedText = new StringBuilder(); // Use this loop
		 * architecture inside your GetDetailsFrmInvoice servlet try (PDDocument
		 * document = Loader.loadPDF(pdfFile)) { PDFRenderer pdfRenderer = new
		 * PDFRenderer(document); Tesseract tesseract = new Tesseract();
		 * tesseract.setDatapath("/usr/share/tesseract-ocr/5/tessdata");
		 * tesseract.setLanguage("eng"); tesseract.setPageSegMode(6);
		 * tesseract.setOcrEngineMode(1);
		 * tesseract.setVariable("preserve_interword_spaces", "1");
		 * 
		 * for (int page = 0; page < document.getNumberOfPages(); page++) { //
		 * Processing grayscale reduces native C memory usage instantly BufferedImage
		 * bim = pdfRenderer.renderImageWithDPI(page, 400, ImageType.RGB); String
		 * pageText = null; try { pageText = tesseract.doOCR(bim); } catch
		 * (TesseractException e) { e.printStackTrace(); } // Safe processing finally {
		 * bim.flush(); } extractedText.append(pageText).append("\n"); } }
		 */
		List<String> pageTexts = new ArrayList<>();

		try (PDDocument document = Loader.loadPDF(pdfFile)) {

		    PDFRenderer pdfRenderer = new PDFRenderer(document);

		    Tesseract tesseract = new Tesseract();
		    tesseract.setDatapath(TESSDATA_PATH);
		    tesseract.setLanguage("eng");
		    tesseract.setPageSegMode(6);
		    tesseract.setOcrEngineMode(1);
		    tesseract.setVariable("preserve_interword_spaces", "1");

		    for (int page = 0; page < document.getNumberOfPages(); page++) {

		        BufferedImage bim =
		                pdfRenderer.renderImageWithDPI(
		                        page,
		                        400,
		                        ImageType.RGB);
		        try {
		            String pageText = tesseract.doOCR(bim);

		            if (pageText == null) {
		                pageText = "";
		            }

		            pageTexts.add(pageText);

		           // System.out.println("========== OCR PAGE " + (page + 1) + " ==========");

		           // System.out.println(pageText);

		        } catch (TesseractException e) {

		            e.printStackTrace();
		            pageTexts.add("");

		        } finally {

		            bim.flush();
		        }
		    }
		}

		/*
		 * String fullText = extractedText.toString(); System.out.println(fullText +
		 * " FULL TEXT IS "); String[] lines = fullText.split("\\r?\\n");
		 */
		
		StringBuilder allTextBuilder = new StringBuilder();

		for (String pageText : pageTexts) {
		    allTextBuilder.append(pageText).append("\n");
		}

		String fullText = allTextBuilder.toString();

		//System.out.println(fullText + " FULL TEXT IS ");


		boolean foundItem = false;
		String hsn = "";
		String qty = "";
		String unit = "";
		String rate = "";
		String disc = "";
		String amount = "";
		String serialNos = "";
		
		String target = normalizeOCRText(itemName);

		for (int pageIndex = 0; pageIndex < pageTexts.size(); pageIndex++) {
		    String pageText = pageTexts.get(pageIndex);
		    String[] lines = pageText.split("\\r?\\n");
		   /* System.out.println(
		            "========== PROCESSING PAGE "
		            + (pageIndex + 1)
		            + " ==========");
					*/
		    for (int i = 0; i < lines.length; i++) {
		        /*
		         * Check current line + next 2 lines.
		         * This handles OCR splitting product names.
		         */
		        StringBuilder searchWindow = new StringBuilder();
		        for (int k = i; k < Math.min(lines.length, i + 3); k++) {
		            searchWindow.append(lines[k]).append(" ");
		        }
		        String normalizedOCR =
		                normalizeOCRText(searchWindow.toString());
		        	/*       System.out.println(
		                "PAGE " + (pageIndex + 1)
		                + " LINE " + i
		                + " : " + normalizedOCR);
					*/
		        if (!isItemMatch(normalizedOCR, target)) {
		            continue;
		        	}
		        /*
		        System.out.println(
		                "******** ITEM FOUND ********");
		        System.out.println(
		                "TARGET : " + target);
		        System.out.println(
		                "OCR    : " + normalizedOCR);
		        System.out.println(
		                "PAGE   : " + (pageIndex + 1));
		        System.out.println(
		                "LINE   : " + i);
		        System.out.println(
		                "*****************************");
		        */
		        foundItem = true;

		        /*
		         * IMPORTANT:
		         * Pass the actual page + line where the
		         * product starts.
		         */
		        List<String> serialList =
		                extractSerialNumbers(
		                        pageTexts,
		                        pageIndex,
		                        i);

		        serialNos = String.join(",", serialList);

		        // -----------------------------------
		        // EXISTING BLOCK PROCESSING
		        // -----------------------------------

		        StringBuilder blockBuilder = new StringBuilder();
		        for (int j = i;
		             j < Math.min(lines.length, i + 50);
		             j++) {
		            blockBuilder
		                    .append(lines[j])
		                    .append("\n");
		        }
		        String block = blockBuilder.toString();
		        gstPercentage = extractGST(block);
		        cgstPercentage = extractCGST(block);
		        sgstPercentage = extractSGST(block);
		        if ("0".equals(cgstPercentage)) {
		            cgstPercentage = extractCGST(fullText);
		        }
		        if ("0".equals(sgstPercentage)) {
		            sgstPercentage = extractSGST(fullText);
		        }
		        disc = extractDiscount(block);
		        if ("0".equals(disc)) {
		            disc = extractDiscount(fullText);
		        }
		        Matcher hsnMatcher = Pattern
		                .compile(
		                    "(?:HSN|SAC|HSN/SAC|HSN CODE|HSNCODE)"
		                    + "\\s*:?\\s*(\\d{4,10})",
		                    Pattern.CASE_INSENSITIVE)
		                .matcher(block);
		        if (hsnMatcher.find()) {
		            hsn = hsnMatcher.group(1);
		        }
		        Matcher qtyMatcher = Pattern
		                .compile(
		                    "(\\d+(?:\\.\\d+)?)\\s*"
		                    + "(NO\\.?|NOS\\.?|PCS|KG|LTR|KGS|L|FT|M|G|BOX|MTR|MTRS)",
		                    Pattern.CASE_INSENSITIVE)
		                .matcher(block);
		        if (qtyMatcher.find()) {
		            qty = qtyMatcher.group(1);
		        }
		        Matcher unitMatcher = Pattern
		                .compile(
		                    "\\b(\\d+)\\s*(?:per|\\/)?\\s*"
		                    + "(NOS\\.?|NO\\.?|PCS|KGS|KG|LTR|BOX|MTRS|MTR|L|FT|M|G)\\b",
		                    Pattern.CASE_INSENSITIVE)
		                .matcher(block);
		        if (unitMatcher.find()) {
		            unit = unitMatcher.group(2);
		        }
		        Matcher moneyMatcher =
		                Pattern.compile("([\\d,]+\\.\\d{2})")
		                       .matcher(block);
		        java.util.List<String> values =
		                new java.util.ArrayList<>();
		        while (moneyMatcher.find()) {
		            values.add(moneyMatcher.group(1));
		        }
		        if (values.size() >= 2) {
		            rate = values.get(0);
		            amount = values.get(1);
		        }
		        /*
		         * VERY IMPORTANT:
		         * Do NOT break because another page may contain
		         * information belonging to this item.
		         */
		        break;
		    }
		}
		if (foundItem) {
			String json = String.format(
					"{\"found\":true," + "\"hsn\":\"%s\"," + "\"qty\":\"%s\"," + "\"unit\":\"%s\"," + "\"rate\":\"%s\","
							+ "\"disc\":\"%s\"," + "\"gst\":\"%s\"," + "\"cgst\":\"%s\"," + "\"sgst\":\"%s\","
							+ "\"igst\":\"%s\"," + "\"amount\":\"%s\"," + "\"serialNos\":\"%s\"}",
					hsn.trim(), qty.trim(), unit.trim(), "Rs." + rate.trim(), disc.trim(), gstPercentage.trim(),
					cgstPercentage, sgstPercentage, igstPercentage.trim(), "Rs." + amount.trim(), serialNos);
			response.getWriter().write(json);
			response.getWriter().flush();
			return;
		} else {
			response.getWriter()
					.write("{\"found\":false," + "\"hsn\":\"\"," + "\"qty\":\"\"," + "\"unit\":\"\"," + "\"rate\":\"\","
							+ "\"disc\":\"0\"," + "\"gst\":\"\"," + "\"igst\":\"\"," + "\"cgst\":\"0\","
							+ "\"sgst\":\"0\"," + "\"igst\":\"0\"," + "\"serialNos\":\"\"," + "\"amount\":\"\"}");
			response.getWriter().flush();
			return;
		}
		
		}
		
	private String extractGST(String text) {

		if (text == null)
			return "0";
		String cgst = "";
		String sgst = "";

		// IGST
		Matcher igstMatcher = Pattern.compile("\\bIGST\\b\\s*(?:@|:|=|-)?\\s*(\\d{1,2}(?:\\.\\d+)?)\\s*%",
				Pattern.CASE_INSENSITIVE | Pattern.DOTALL).matcher(text);

		if (igstMatcher.find()) {
			return igstMatcher.group(1);
		}

		// CGST
		Matcher cgstMatcher = Pattern
				.compile("\\bCGST\\b.*?(@\\s*)?(\\d{1,2}(?:\\.\\d+)?)\\s*%", Pattern.CASE_INSENSITIVE | Pattern.DOTALL)
				.matcher(text);

		if (cgstMatcher.find()) {
			cgst = cgstMatcher.group(2);
		}

		// SGST
		Matcher sgstMatcher = Pattern
				.compile("\\bSGST\\b.*?(@\\s*)?(\\d{1,2}(?:\\.\\d+)?)\\s*%", Pattern.CASE_INSENSITIVE | Pattern.DOTALL)
				.matcher(text);

		if (sgstMatcher.find()) {
			sgst = sgstMatcher.group(2);
		}

		// Total GST = CGST + SGST
		if (!cgst.isEmpty() && !sgst.isEmpty()) {
			double total = Double.parseDouble(cgst) + Double.parseDouble(sgst);

			return String.valueOf(total);
		}

		// GST
		Matcher gstMatcher = Pattern
				.compile("\\bGST\\b.*?(@\\s*)?(\\d{1,2}(?:\\.\\d+)?)\\s*%", Pattern.CASE_INSENSITIVE | Pattern.DOTALL)
				.matcher(text);

		if (gstMatcher.find()) {
			return gstMatcher.group(2);
		}

		// OCR fallback
		Matcher percentMatcher = Pattern.compile("\\b(3|5|12|18|28)\\s*%", Pattern.CASE_INSENSITIVE).matcher(text);

		if (percentMatcher.find()) {
			return percentMatcher.group(1);
		}

		return "0";
	}

	private String extractDiscount(String text) {

		if (text == null)
			return "0";

		// Discount percentage
		Matcher percentMatcher = Pattern
				.compile("(?:DISCOUNT|DISC\\.?|TRADE\\s+DISCOUNT)\\s*[:@=-]?\\s*(\\d+(?:\\.\\d+)?)\\s*%",
						Pattern.CASE_INSENSITIVE)
				.matcher(text);

		if (percentMatcher.find()) {
			return percentMatcher.group(1) + "%";
		}

		// Discount amount
		Matcher amountMatcher = Pattern
				.compile("(?:DISCOUNT|DISC\\.?|LESS|TRADE\\s+DISCOUNT)\\s*[:@=-]?\\s*([\\d,]+\\.\\d{2})",
						Pattern.CASE_INSENSITIVE)
				.matcher(text);
		if (amountMatcher.find()) {
			return "Rs." + amountMatcher.group(1);
		}
		return "0";
	}

	private String extractCGST(String text) {

		if (text == null)
			return "0";

		Matcher m = Pattern.compile("CGST\\s*[:@=-]?\\s*(\\d{1,2}(?:\\.\\d+)?)\\s*%", Pattern.CASE_INSENSITIVE)
				.matcher(text);
		return m.find() ? m.group(1) : "0";
	}

	private String extractSGST(String text) {

		if (text == null)
			return "0";
		Matcher m = Pattern.compile("SGST\\s*[:@=-]?\\s*(\\d{1,2}(?:\\.\\d+)?)\\s*%", Pattern.CASE_INSENSITIVE)
				.matcher(text);

		return m.find() ? m.group(1) : "0";
	}

	/*private List<String> extractSerialNumbers(String[] lines, int startIndex) {
	    List<String> serials = new ArrayList<>();
	    Pattern serialPattern = Pattern.compile("\\b(?=[A-Z0-9]{8,20}\\b)(?=[A-Z0-9]*\\d)[A-Z0-9]+\\b");
	    for (int i = startIndex; i < lines.length; i++) {
	        String line = lines[i]
	                .replace("|", " ")
	                //.replace(",", " ")
	                .replace(";", " ")
	                .trim()
	                .toUpperCase();
	        if (line.isEmpty()) {
	            continue;
	        }
	        // Stop when next product description starts
	        if (i > startIndex &&
	            !line.contains("HSN") &&
	            !line.matches(".*[A-Z]{2,4}[A-Z0-9]{6,20}.*") &&
	            !line.matches("^[A-Z0-9 ,]+$")) {
	            break;
	        }
	        Matcher matcher = serialPattern.matcher(line);
	        while (matcher.find()) {
	            String candidate = matcher.group();
	            if (candidate.matches("\\d+"))
	                continue;
	            if (candidate.startsWith("HSN"))
	                continue;
	            serials.add(candidate);
	        }
	    }
	    return serials;
	}*/
	
	/* GET ALL THE SERIAL NO ON THAT FILE
	  
	 private List<String> extractSerialNumbers(String[] lines, int startIndex) {
	 

	    List<String> serials = new ArrayList<>();

	    /*
	     * Alphanumeric serial:
	     *
	     * U6111BW702522
	     * U64K00G302186
	     * T8MOCS07J5436E5
	     * J601E2A
	     *
	     * Numeric serial:
	     *
	     * 700024
	     * 700258
	     * 700435
	     * 702600
	     *
	     * IMPORTANT:
	     * Numeric serials are valid even though they don't contain letters.
	     
	    Pattern serialPattern =
	            Pattern.compile("^[A-Z0-9]{6,20}$");

	    boolean serialSectionStarted = false;

	    for (int i = startIndex; i < lines.length; i++) {

	        String originalLine = lines[i];

	        if (originalLine == null) {
	            continue;
	        }

	        String line = originalLine
	                .replace("|", " ")
	                .replace(";", ",")
	                .replaceAll("\\s+", " ")
	                .trim()
	                .toUpperCase();

	        if (line.isEmpty()) {
	            continue;
	        }

	        /*
	         * Do NOT stop because the font/style/length of this line
	         * differs from the previous serial line.
	         *
	         * Numeric serial lines such as:
	         *
	         * 700024,700258,700435,700195
	         *
	         * must continue to be scanned.
	         

	        String[] tokens = line.split("[,\\s]+");

	        boolean foundSerial = false;

	        for (String token : tokens) {

	            token = token
	                    .replaceAll("^[^A-Z0-9]+", "")
	                    .replaceAll("[^A-Z0-9]+$", "")
	                    .trim();

	            if (token.isEmpty()) {
	                continue;
	            }

	            /*
	             * Ignore known invoice words.
	             
	            if (token.equals("HSN") ||
	                token.equals("SAC") ||
	                token.equals("NO") ||
	                token.equals("NOS") ||
	                token.equals("M/B") ||
	                token.equals("MB")) {
	                continue;
	            }

	            /*
	             * Accept BOTH:
	             *
	             * 700024
	             * J601E2A
	             * U64K00G302186
	             
	            if (!serialPattern.matcher(token).matches()) {
	                continue;
	            }

	            /*
	             * Must contain at least one digit.
	             *
	             * This allows:
	             *
	             * 700024
	             * J601E2A
	             * U64K00G302186
	             
	            if (!token.matches(".*\\d.*")) {
	                continue;
	            }

	            if (!serials.contains(token)) {
	                serials.add(token);
	            }

	            foundSerial = true;
	            serialSectionStarted = true;
	        }

	        /*
	         * VERY IMPORTANT:
	         *
	         * If we found numeric serials, continue scanning.
	         *
	         * Do NOT break just because the line doesn't match
	         * the font/style of the previous line.
	         
	        if (foundSerial) {
	            continue;
	        }

	        /*
	         * Blank/visual/font mismatch is NOT a stop condition.
	         *
	         * Only stop when there is a definite structural boundary.
	         *
	    }

	    return serials;
	}
*/
	
	private String normalizeOCRText(String text) {

	    if (text == null) {
	        return "";
	    }

	    text = text.toUpperCase();

	    // Common OCR substitutions
	    text = text.replace("—", "-")
	               .replace("–", "-")
	               .replace("|", "I");

	    // Remove punctuation
	    text = text.replaceAll("[^A-Z0-9]+", " ");

	    // Normalize spaces
	    text = text.replaceAll("\\s+", " ").trim();

	    return text;
	}


	private boolean isItemMatch(String ocrText, String target) {

	    if (ocrText == null || target == null) {
	        return false;
	    }

	    if (ocrText.isEmpty() || target.isEmpty()) {
	        return false;
	    }

	    /*
	     * Exact match
	     */
	    if (ocrText.contains(target)) {
	        return true;
	    }

	    String[] targetWords = target.split("\\s+");

	    int validWords = 0;
	    int matchedWords = 0;

	    for (String word : targetWords) {

	        if (word.length() < 2) {
	            continue;
	        }

	        validWords++;

	        if (ocrText.contains(word)) {
	            matchedWords++;
	            continue;
	        }

	        /*
	         * OCR commonly changes one character:
	         *
	         * DDR5 -> DDRS
	         * H610 -> H61O
	         */
	        String[] ocrWords = ocrText.split("\\s+");

	        for (String ocrWord : ocrWords) {

	            if (ocrWord.length() < 2) {
	                continue;
	            }

	            if (isSimilarOCRWord(word, ocrWord)) {
	                matchedWords++;
	                break;
	            }
	        }
	    }

	    if (validWords == 0) {
	        return false;
	    }

	    double percentage =
	            (double) matchedWords / validWords;

	    /*
	     * 80% product-name words must match.
	     */
	    return percentage >= 0.80;
	}


	private boolean isSimilarOCRWord(
	        String expected,
	        String actual) {

	    if (expected.equals(actual)) {
	        return true;
	    }

	    /*
	     * Don't fuzzy-match very short words.
	     */
	    if (expected.length() < 4 ||
	        actual.length() < 4) {
	        return false;
	    }

	    /*
	     * Difference of one OCR character.
	     */
	    if (Math.abs(expected.length() - actual.length()) > 1) {
	        return false;
	    }

	    int differences = 0;

	    int min =
	            Math.min(expected.length(), actual.length());

	    for (int i = 0; i < min; i++) {

	        if (expected.charAt(i) != actual.charAt(i)) {
	            differences++;

	            if (differences > 1) {
	                return false;
	            }
	        }
	    }

	    differences +=
	            Math.abs(expected.length() - actual.length());

	    return differences <= 1;
	}

	private List<String> extractSerialNumbers(
	        List<String> pageTexts,
	        int startPage,
	        int startLine) {

	    List<String> serials = new ArrayList<>();

	    Pattern serialPattern =
	            Pattern.compile("^[A-Z0-9]{6,20}$");

	    boolean serialSectionStarted = false;

	    for (int pageIndex = startPage;
	         pageIndex < pageTexts.size();
	         pageIndex++) {

	        String pageText = pageTexts.get(pageIndex);

	        if (pageText == null ||
	            pageText.trim().isEmpty()) {
	            continue;
	        }

	        String[] lines =
	                pageText.split("\\r?\\n");

	        int fromLine =
	                pageIndex == startPage
	                        ? startLine
	                        : 0;

	        System.out.println(
	                "====================================");
	        System.out.println(
	                "SERIAL SCAN PAGE "
	                + (pageIndex + 1));
	        System.out.println(
	                "START LINE = " + fromLine);
	        System.out.println(
	                "====================================");

	        for (int i = fromLine;
	             i < lines.length;
	             i++) {

	            String originalLine = lines[i];

	            if (originalLine == null) {
	                continue;
	            }

	            String line =
	                    originalLine
	                    .replace("|", " ")
	                    .replace(";", ",")
	                    .replaceAll("\\s+", " ")
	                    .trim()
	                    .toUpperCase();

	            if (line.isEmpty()) {
	                continue;
	            }

	           /* System.out.println(
	                    "SERIAL PAGE "
	                    + (pageIndex + 1)
	                    + " LINE "
	                    + i
	                    + " : "
	                    + line);
	            */
	            /*
	             * ====================================
	             * FIND HSN/SAC
	             * ====================================
	             */

	            if (line.matches(
	                    ".*HSN.*SAC.*")
	                ||
	                line.matches(
	                    ".*SAC.*HSN.*")) {

	                serialSectionStarted = true;

	             /*   System.out.println(
	                        "SERIAL SECTION STARTED");
					*/
	                /*
	                 * Do not process HSN itself as a
	                 * serial number.
	                 */
	                continue;
	            }

	            /*
	             * If HSN/SAC hasn't been found yet,
	             * ignore lines.
	             */
	            if (!serialSectionStarted) {
	                continue;
	            }

	            /*
	             * ====================================
	             * HARD STOP
	             * ====================================
	             */

	            if (line.matches(
	                    "^(TOTAL|SUB TOTAL|SUBTOTAL|"
	                    + "GRAND TOTAL|TAXABLE VALUE).*")) {

	                /*System.out.println(
	                        "TOTAL FOUND - STOP");
						*/
	                return serials;
	            }

	            /*
	             * Don't stop on CONTINUED.
	             */
	            if (line.contains("CONTINUED")) {
	                continue;
	            }

	            /*
	             * ====================================
	             * CHECK TOKENS
	             * ====================================
	             */

	            String[] tokens =
	                    line.split("[,\\s]+");

	            boolean foundSerialOnLine = false;

	            for (String token : tokens) {

	                token = token
	                        .replaceAll(
	                                "^[^A-Z0-9]+", "")
	                        .replaceAll(
	                                "[^A-Z0-9]+$", "")
	                        .trim();

	                if (token.isEmpty()) {
	                    continue;
	                }
	                /*
	                 * Ignore normal invoice words.
	                 */
	                if (token.equals("HSN") ||
	                    token.equals("SAC") ||
	                    token.equals("NO") ||
	                    token.equals("NOS") ||
	                    token.equals("QTY") ||
	                    token.equals("RATE") ||
	                    token.equals("AMOUNT") ||
	                    token.equals("M/B") ||
	                    token.equals("MB")) {
	                    continue;
	                }
	                /*
	                 * Serial must be 6-20 chars.
	                 */
	                if (!serialPattern.matcher(token).matches()) {
	                    continue;
	                }
	                /*
	                 * Must contain at least one digit.
	                 */
	                if (!token.matches(".*\\d.*")) {
	                    continue;
	                }
	                if (!serials.contains(token)) {
	                    serials.add(token);
	                    /*
	                    System.out.println(
	                            "**********************");
	                    System.out.println(
	                            "SERIAL FOUND = "
	                            + token);
	                    System.out.println(
	                            "PAGE = "
	                            + (pageIndex + 1));
	                    System.out.println(
	                            "LINE = " + i);
	                    System.out.println(
	                            "**********************");*/
	                }

	                foundSerialOnLine = true;
	            }

	            if (foundSerialOnLine) {
	                continue;
	            }

	            /*
	             * ====================================
	             * NEW PRODUCT DETECTION
	             * ====================================
	             */

	            if (!serials.isEmpty() &&
	                looksLikeNewProductLine(line)) {
	            	/*
	                System.out.println(
	                        "NEW PRODUCT FOUND:");
	                System.out.println(line);
					*/
	                return serials;
	            }
	        }

	        /*
	         * IMPORTANT:
	         *
	         * Do NOT return here.
	         *
	         * Continue scanning page 3.
	         */
	        /*
	        System.out.println(
	                "END PAGE "
	                + (pageIndex + 1)
	                + " - CONTINUING...");  */
	    }

	    return serials;
	}
	private boolean looksLikeNewProductLine(String line) {
	    if (line == null ||
	        line.trim().isEmpty()) {
	        return false;
	    }
	    line = line.trim().toUpperCase();
	    /*
	     * Definitely not a product.
	     */
	    if (line.contains("HSN") ||
	        line.contains("SAC") ||
	        line.contains("CONTINUED") ||
	        line.contains("TOTAL")) {
	        return false;
	    }
	    /*
	     * Serial-list lines normally contain commas.
	     */
	    if (line.contains(",")) {
	        return false;
	    }

	    /*
	     * A pure alphanumeric token is probably
	     * a serial number.
	     */
	    if (line.matches("^[A-Z0-9]+$")) {
	        return false;
	    }

	    String[] words =
	            line.split("\\s+");

	    /*
	     * Product descriptions normally have
	     * multiple words.
	     */
	    if (words.length < 3) {
	        return false;
	    }

	    /*
	     * Count alphabetic words.
	     */
	    int alphabeticWords = 0;
	    for (String word : words) {
	        if (word.matches(".*[A-Z]{2,}.*")) {
	            alphabeticWords++;
	        }
	    }
	    return alphabeticWords >= 2;
	}
		/*
	 * private String extractIGST(String text) {
	 * 
	 * if (text == null) return "0";
	 * 
	 * Matcher m = Pattern.compile(
	 * "IGST\\s*[:@=-]?\\s*(\\d{1,2}(?:\\.\\d+)?)\\s*%", Pattern.CASE_INSENSITIVE)
	 * .matcher(text);
	 * 
	 * return m.find() ? m.group(1) : "0"; }
	 */
}
