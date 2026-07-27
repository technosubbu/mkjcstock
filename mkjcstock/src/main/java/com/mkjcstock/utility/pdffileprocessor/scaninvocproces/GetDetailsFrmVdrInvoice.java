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
		//System.out.println("=== GetDetailsFrmVdrInvoice servlet called ===");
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

		StringBuilder extractedText = new StringBuilder();
		// Use this loop architecture inside your GetDetailsFrmInvoice servlet
		try (PDDocument document = Loader.loadPDF(pdfFile)) {
			PDFRenderer pdfRenderer = new PDFRenderer(document);
			Tesseract tesseract = new Tesseract();
			tesseract.setDatapath("/usr/share/tesseract-ocr/5/tessdata");
			tesseract.setLanguage("eng");
			tesseract.setPageSegMode(6);
			tesseract.setOcrEngineMode(1);
			tesseract.setVariable("preserve_interword_spaces", "1");

			for (int page = 0; page < document.getNumberOfPages(); page++) {
				// Processing grayscale reduces native C memory usage instantly
				BufferedImage bim = pdfRenderer.renderImageWithDPI(page, 400, ImageType.RGB);
				String pageText = null;
				try {
					pageText = tesseract.doOCR(bim);
				} catch (TesseractException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} // Safe processing
				finally {
					bim.flush();
				}
				extractedText.append(pageText).append("\n");
			}
		}

		String fullText = extractedText.toString();
//		System.out.println(fullText + " FULL TEXT IS ");
		String[] lines = fullText.split("\\r?\\n");

		boolean foundItem = false;
		String hsn = "";
		String qty = "";
		String unit= "";
		String rate = "";
		String disc = "";
		String amount = "";
		String serialNos="";
		String target = itemName.trim().toLowerCase();

		for (int i = 0; i < lines.length; i++) {

			if (!lines[i].toLowerCase().contains(target))
				continue;
			foundItem = true;
			
			// -------------------------
			// SERIAL NUMBERS
			// -------------------------
			List<String> serialList = extractSerialNumbers(lines, i);
			serialNos = String.join(",", serialList);
			
			// Build a text block around the matched item
			StringBuilder blockBuilder = new StringBuilder();
			for (int j = i; j < Math.min(lines.length, i + 50); j++) {
				blockBuilder.append(lines[j]).append("\n");
			}
			String block = blockBuilder.toString();

		
			
			
//			System.out.println("========= MATCHED BLOCK =========");
//			System.out.println(block);
//			System.out.println("=================================");

			gstPercentage=extractGST(block);
//			System.out.println("The extracted GST is "+gstPercentage);
			cgstPercentage = extractCGST(block);
			sgstPercentage = extractSGST(block);
//			igstPercentage = extractIGST(block);

			if ("0".equals(cgstPercentage))
			    cgstPercentage = extractCGST(fullText);

			if ("0".equals(sgstPercentage))
			    sgstPercentage = extractSGST(fullText);

//			if ("0".equals(igstPercentage))
//			    igstPercentage = extractIGST(fullText);
			
			
			//---------------------------
			//search GST on inside the block
			//----------------------------
			
			// Calculate Total GST
			if (!"0".equals(igstPercentage)) {
			    gstPercentage = igstPercentage;
			}
			else if (!"0".equals(cgstPercentage)
			      && !"0".equals(sgstPercentage)) {
			    gstPercentage = String.valueOf(
			            Double.parseDouble(cgstPercentage)
			          + Double.parseDouble(sgstPercentage));
			}
						
			Matcher igstMatcher = Pattern.compile(
			        "IGST\\s*[:@=-]?\\s*(\\d{1,2}(?:\\.\\d+)?)\\s*%",
			        Pattern.CASE_INSENSITIVE).matcher(block);

			if (igstMatcher.find()) {
			    igstPercentage = igstMatcher.group(1);
			}
		
			//--------------------------
			// DISCOUNT
			//--------------------------
			disc = extractDiscount(block);

			if ("0".equals(disc)) {
			    disc = extractDiscount(fullText);
			}
			
			// -------------------------
			// HSN
			// -------------------------

			Matcher hsnMatcher = Pattern.compile("(?:HSN|SAC|HSN/SAC|HSN CODE|HSNCODE)\\s*:?\\s*(\\d{4,10})", Pattern.CASE_INSENSITIVE)
					.matcher(block);
			if (hsnMatcher.find()) {
				hsn = hsnMatcher.group(1);
			}

			// -------------------------
			// Quantity
			// -------------------------

			Matcher qtyMatcher = Pattern.compile("(\\d+(?:\\.\\d+)?)\\s*(NO\\.?|NOS\\.?|PCS|KG|LTR|KGS|L|FT|M|G|BOX|MTR|MTRS)", Pattern.CASE_INSENSITIVE)
					.matcher(block);
			if (qtyMatcher.find()) {
				qty = qtyMatcher.group(1);
			}
			
			// -------------------------
			// Unit
			// -------------------------

			Matcher unitMatcher = Pattern.compile(
				    "\\b(\\d+)\\s*(?:per|\\/)?\\s*(NOS\\.?|NO\\.?|PCS|KGS|KG|LTR|BOX|MTRS|MTR|L|FT|M|G)\\b", 
				    Pattern.CASE_INSENSITIVE
				).matcher(block);
				if (unitMatcher.find()) {
				    unit = unitMatcher.group(2); // Group 2 still safely extracts just the unit alphabets
				}

			// -------------------------
			// Money values
			// -------------------------
				Matcher moneyMatcher = Pattern.compile("([\\d,]+\\.\\d{2})").matcher(block);
				java.util.List<String> values = new java.util.ArrayList<>();
				while (moneyMatcher.find()) {
					values.add(moneyMatcher.group(1));
				}
				if (values.size() >= 2) {
					rate = values.get(0);
					amount = values.get(1);
				}
				break;
			}
		
		if (foundItem) {
			String json = String.format(
				    "{\"found\":true,"
				    + "\"hsn\":\"%s\","
				    + "\"qty\":\"%s\","
				    + "\"unit\":\"%s\","
				    + "\"rate\":\"%s\","
				    + "\"disc\":\"%s\","
				    + "\"gst\":\"%s\","
				    + "\"cgst\":\"%s\","
				    + "\"sgst\":\"%s\","
				    + "\"igst\":\"%s\","
				    + "\"amount\":\"%s\","
				    + "\"serialNos\":\"%s\"}",
				    hsn.trim(),
				    qty.trim(),
				    unit.trim(),
				    "Rs." + rate.trim(),
				    disc.trim(),
				    gstPercentage.trim(),
				    cgstPercentage,
				    sgstPercentage,
				    igstPercentage.trim(),
				    "Rs." + amount.trim(),
				    serialNos
				);
		    response.getWriter().write(json);
		    response.getWriter().flush();
		    return;
		} else {
			response.getWriter().write(
				    "{\"found\":false,"
				    + "\"hsn\":\"\","
				    + "\"qty\":\"\","
				    + "\"unit\":\"\","
				    + "\"rate\":\"\","
				    + "\"disc\":\"0\","
				    + "\"gst\":\"\","
				    + "\"igst\":\"\","
				    + "\"cgst\":\"0\","
				    + "\"sgst\":\"0\","
				    + "\"igst\":\"0\","
				    + "\"serialNos\":\"\","
				    + "\"amount\":\"\"}"
			);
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
	    Matcher igstMatcher = Pattern.compile(
	            "\\bIGST\\b\\s*(?:@|:|=|-)?\\s*(\\d{1,2}(?:\\.\\d+)?)\\s*%",
	            Pattern.CASE_INSENSITIVE | Pattern.DOTALL).matcher(text);

	    if (igstMatcher.find()) {
	        return igstMatcher.group(1);
	    }

	    // CGST
	    Matcher cgstMatcher = Pattern.compile(
	            "\\bCGST\\b.*?(@\\s*)?(\\d{1,2}(?:\\.\\d+)?)\\s*%",
	            Pattern.CASE_INSENSITIVE | Pattern.DOTALL).matcher(text);

	    if (cgstMatcher.find()) {
	        cgst = cgstMatcher.group(2);
	    }

	    // SGST
	    Matcher sgstMatcher = Pattern.compile(
	            "\\bSGST\\b.*?(@\\s*)?(\\d{1,2}(?:\\.\\d+)?)\\s*%",
	            Pattern.CASE_INSENSITIVE | Pattern.DOTALL).matcher(text);

	    if (sgstMatcher.find()) {
	        sgst = sgstMatcher.group(2);
	    }

	    // Total GST = CGST + SGST
	    if (!cgst.isEmpty() && !sgst.isEmpty()) {
	        double total = Double.parseDouble(cgst) + Double.parseDouble(sgst);
	      
	        return String.valueOf(total);
	    }

	    // GST
	    Matcher gstMatcher = Pattern.compile(
	            "\\bGST\\b.*?(@\\s*)?(\\d{1,2}(?:\\.\\d+)?)\\s*%",
	            Pattern.CASE_INSENSITIVE | Pattern.DOTALL).matcher(text);

	    if (gstMatcher.find()) {
	        return gstMatcher.group(2);
	    }

	    // OCR fallback
	    Matcher percentMatcher = Pattern.compile(
	            "\\b(3|5|12|18|28)\\s*%",
	            Pattern.CASE_INSENSITIVE).matcher(text);

	    if (percentMatcher.find()) {
	        return percentMatcher.group(1);
	    }

	    return "0";
	}
	
	private String extractDiscount(String text) {

	    if (text == null)
	        return "0";

	    // Discount percentage
	    Matcher percentMatcher = Pattern.compile(
	            "(?:DISCOUNT|DISC\\.?|TRADE\\s+DISCOUNT)\\s*[:@=-]?\\s*(\\d+(?:\\.\\d+)?)\\s*%",
	            Pattern.CASE_INSENSITIVE)
	            .matcher(text);

	    if (percentMatcher.find()) {
	        return percentMatcher.group(1) + "%";
	    }

	    // Discount amount
	    Matcher amountMatcher = Pattern.compile(
	            "(?:DISCOUNT|DISC\\.?|LESS|TRADE\\s+DISCOUNT)\\s*[:@=-]?\\s*([\\d,]+\\.\\d{2})",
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

	    Matcher m = Pattern.compile(
	            "CGST\\s*[:@=-]?\\s*(\\d{1,2}(?:\\.\\d+)?)\\s*%",
	            Pattern.CASE_INSENSITIVE)
	            .matcher(text);
	    return m.find() ? m.group(1) : "0";
	}
	private String extractSGST(String text) {

	    if (text == null)
	        return "0";
	    Matcher m = Pattern.compile(
	            "SGST\\s*[:@=-]?\\s*(\\d{1,2}(?:\\.\\d+)?)\\s*%",
	            Pattern.CASE_INSENSITIVE)
	            .matcher(text);

	    return m.find() ? m.group(1) : "0";
	}
	
	private List<String> extractSerialNumbers(String[] lines, int itemIndex) {

	    List<String> serials = new ArrayList<>();
	    boolean collecting = false;

	    Pattern serialPattern =
	            Pattern.compile("^[A-Z0-9][A-Z0-9\\-/]{5,40}$");

	    for (int i = itemIndex + 1; i < lines.length; i++) {

	        String line = lines[i].trim();

	        if (line.isEmpty()) {

	            if (collecting)
	                break;

	            continue;
	        }

	        String upper = line.toUpperCase();

	        // Ignore headings
	        if (upper.contains("HSN")
	                || upper.contains("SAC")
	                || upper.contains("SERIAL")
	                || upper.contains("S.NO")
	                || upper.contains("SL.NO")
	                || upper.contains("SL NO")) {
	            continue;
	        }

	        // Next product reached
	        if (upper.matches(".*NO\\..*")
	                || upper.matches(".*PCS.*")
	                || upper.matches(".*NOS.*")) {

	            if (collecting)
	                break;
	        }

//	        if (collecting &&
//	        	    line.matches("^[A-Za-z].{5,}$") &&
//	        	    !serialPattern.matcher(line).matches()) {
//	        	    break;
//	        	}
	        
	        if (serialPattern.matcher(line).matches()) {
	            serials.add(line);
	            collecting = true;

	        } else if (collecting) {

	            break;
	        }
	    }

	    return serials;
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
/*
 * Generate a complete enterprise-grade GetDetailsFrmVdrInvoice.java(single
 * downloadable Java file) using Jakarta Servlet,PDFBox 3. x,Tess4J, Log4j2.
 * Keep the same servlet
 * 
 * mapping (/GetDetailsFrmVdrInvoice), same request parameters (itemName,
 * fileName), same JSON response (found, hsn, qty, rate, disc, amount), optimize
 * OCR memory usage, improve regex extraction, use helper methods, and keep it
 * fully compatible with my existing jQuery client.
 */