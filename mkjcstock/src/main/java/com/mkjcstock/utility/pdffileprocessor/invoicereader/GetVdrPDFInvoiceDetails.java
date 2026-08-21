package com.mkjcstock.utility.pdffileprocessor.invoicereader;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.imageio.ImageIO;

import com.google.gson.Gson;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.ImageType;
import org.apache.pdfbox.rendering.PDFRenderer;

import ai.djl.inference.Predictor;
import ai.djl.modality.cv.Image;
import ai.djl.modality.cv.ImageFactory;
import ai.djl.modality.cv.output.BoundingBox;
import ai.djl.modality.cv.output.DetectedObjects;
import ai.djl.modality.cv.output.Rectangle;
import ai.djl.paddlepaddle.zoo.cv.objectdetection.PpWordDetectionTranslator;
import ai.djl.paddlepaddle.zoo.cv.wordrecognition.PpWordRecognitionTranslator;
import ai.djl.repository.zoo.Criteria;
import ai.djl.repository.zoo.ZooModel;

@WebServlet("/GetVdrPDFInvoiceDetails")
@MultipartConfig
public class GetVdrPDFInvoiceDetails extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final String UPLOAD_DIR = "/opt/stockerp/invoicecopy/";

	//private static final String DJL_CACHE_DIR = System.getProperty("djl.cache.dir", "/var/cache/djl");

	private static final String DJL_CACHE_DIR =
	        "/var/cache/djl-tomcat";

	
	private static final String DETECTION_MODEL_PATH =
	        "/opt/stockerp/paddleocr/det_db";

	private static final String RECOGNITION_MODEL_PATH =
	        "/opt/stockerp/paddleocr/rec_crnn";


	private ZooModel<Image, DetectedObjects> detectionModel;

	private ZooModel<Image, String> recognitionModel;

	private final Gson gson = new Gson();

	// ---------------------------------------------------------------------
	// Servlet initialization
	// ---------------------------------------------------------------------

	@Override
	public void init() throws ServletException {

	    System.setProperty("DJL_CACHE_DIR", DJL_CACHE_DIR);

	    System.setProperty(
	        "ai.djl.default_engine",
	        "PaddlePaddle"
	    );

	    System.setProperty(
	        "ai.djl.paddlepaddle.num_threads",
	        "1"
	    );

	    try {

	        log("=================================================");
	        log("Initializing PaddleOCR...");
	        log("Detection model: " + DETECTION_MODEL_PATH);
	        log("Recognition model: " + RECOGNITION_MODEL_PATH);
	        log("=================================================");

	        loadDetectionModel();

	        loadRecognitionModel();

	        log("=================================================");
	        log("PaddleOCR successfully initialized.");
	        log("=================================================");

	    } catch (Exception e) {

	        log("PaddleOCR initialization FAILED.", e);

	        throw new ServletException(
	            "Failed to initialize PaddleOCR models.",
	            e
	        );
	    }
	}


	// ---------------------------------------------------------------------
	// Load detection model
	// ---------------------------------------------------------------------

	private boolean isItemMatch(String selectedItem, String ocrText) {

	    if (selectedItem == null || ocrText == null) {
	        return false;
	    }

	    String selected = normalizeItemName(selectedItem);
	    String invoice = normalizeItemName(ocrText);

	    if (selected.isEmpty() || invoice.isEmpty()) {
	        return false;
	    }

	    // Exact match
	    if (selected.equals(invoice)) {
	        return true;
	    }

	    /*
	     * Example:
	     *
	     * Selected dropdown:
	     * PROJECTOR
	     *
	     * OCR:
	     * BENQ PROJECTOR MX560N
	     *
	     * Result:
	     * true
	     */
	    if (invoice.contains(selected)) {
	        return true;
	    }

	    /*
	     * For multiple-word selected item names.
	     *
	     * Example:
	     *
	     * Selected:
	     * BENQ PROJECTOR
	     *
	     * OCR:
	     * BENQ PROJECTOR MX560N
	     *
	     * Result:
	     * true
	     */
	    String[] selectedWords = selected.split("\\s+");

	    for (String word : selectedWords) {

	        if (word.length() < 2) {
	            continue;
	        }

	        if (!invoice.contains(word)) {
	            return false;
	        }
	    }

	    return true;
	}

	private String normalizeItemName(String value) {

	    if (value == null) {
	        return "";
	    }

	    return value
	            .toUpperCase()
	            .replaceAll("[^A-Z0-9]+", " ")
	            .replaceAll("\\s+", " ")
	            .trim();
	}


	
	private void loadDetectionModel() throws Exception {

	    log("Loading PaddleOCR detection model...");
	    log("Detection model path: " + DETECTION_MODEL_PATH);

	    Path modelPath = Paths.get(DETECTION_MODEL_PATH);

	    if (!modelPath.toFile().isDirectory()) {
	        throw new IOException(
	            "Detection model directory does not exist: "
	            + DETECTION_MODEL_PATH
	        );
	    }

	    Criteria<Image, DetectedObjects> criteria =
	            Criteria.builder()
	                    .optEngine("PaddlePaddle")
	                    .setTypes(Image.class, DetectedObjects.class)
	                    .optModelPath(modelPath)
	                    .optTranslator(
	                        new PpWordDetectionTranslator(
	                            new ConcurrentHashMap<String, String>()
	                        )
	                    )
	                    .build();

	    detectionModel = criteria.loadModel();

	    log("PaddleOCR detection model loaded successfully.");
	}


	// ---------------------------------------------------------------------
	// Load recognition model
	// ---------------------------------------------------------------------

	private void loadRecognitionModel() throws Exception {

	    log("Loading PaddleOCR recognition model...");
	    log("Recognition model path: " + RECOGNITION_MODEL_PATH);

	    Path modelPath = Paths.get(RECOGNITION_MODEL_PATH);

	    if (!modelPath.toFile().isDirectory()) {
	        throw new IOException(
	            "Recognition model directory does not exist: "
	            + RECOGNITION_MODEL_PATH
	        );
	    }

	    Criteria<Image, String> criteria =
	            Criteria.builder()
	                    .optEngine("PaddlePaddle")
	                    .setTypes(Image.class, String.class)
	                    .optModelPath(modelPath)
	                    .optTranslator(
	                        new PpWordRecognitionTranslator()
	                    )
	                    .build();

	    recognitionModel = criteria.loadModel();

	    log("PaddleOCR recognition model loaded successfully.");
	}


	// ---------------------------------------------------------------------
	// GET
	// ---------------------------------------------------------------------

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("application/json");

		response.setCharacterEncoding("UTF-8");

		String itemName = normalize(request.getParameter("itemName"));

		String fileName = normalize(request.getParameter("fileName"));

		if (itemName.isEmpty() || fileName.isEmpty()) {

			writeNotFound(response);

			return;
		}

		/*
		 * Prevent:
		 *
		 * ../../some-other-file.pdf
		 */
		File pdfFile = resolveSafePdfFile(fileName);

		if (pdfFile == null || !pdfFile.isFile()) {

			writeJson(response, Map.of("found", false, "message", "File missing."));

			return;
		}

		try {

			InvoiceResult result = processInvoice(pdfFile, itemName);

			writeJson(response, result.toMap());

		} catch (Exception e) {

			log("Error processing invoice: " + pdfFile.getAbsolutePath(), e);

			/*
			 * Do not expose internal exception details to client.
			 */
			writeJson(response, Map.of("found", false, "message", "Unable to process invoice."));
		}
	}

	// ---------------------------------------------------------------------
	// Main invoice processing
	// ---------------------------------------------------------------------

	private InvoiceResult processInvoice(File pdfFile, String itemName) throws Exception {

		InvoiceResult result = new InvoiceResult();

		StringBuilder extractedText = new StringBuilder();

		

		try (PDDocument document = Loader.loadPDF(pdfFile);

				Predictor<Image, DetectedObjects> detector = detectionModel.newPredictor();

				Predictor<Image, String> recognizer = recognitionModel.newPredictor()) {

			PDFRenderer renderer = new PDFRenderer(document);

			for (int page = 0; page < document.getNumberOfPages(); page++) {

				log("OCR page " + (page + 1) + "/" + document.getNumberOfPages());

				BufferedImage bufferedImage = null;

				try {

					/*
					 * 300 DPI is good for invoices.
					 */
					bufferedImage = renderer.renderImageWithDPI(page, 300, ImageType.RGB);

					Image djlImage = convertToDjlImage(bufferedImage);

					String pageText = performOcr(djlImage, detector, recognizer);

					extractedText.append(pageText).append("\n");

				} catch (Exception e) {

					log("OCR failed on page " + (page + 1), e);

				} finally {

					if (bufferedImage != null) {
						bufferedImage.flush();
					}
				}
			}
		}

		String fullText = extractedText.toString();

		log("========== OCR TEXT ==========\n" + fullText + "\n========== END OCR TEXT ==========");

		/*
		 * Find the requested item.
		 */
		String[] lines = fullText.split("\\r?\\n");

		for (int i = 0; i < lines.length; i++) {

		    String line = normalize(lines[i]);

		    if (line.isEmpty()) {
		        continue;
		    }

		    /*
		     * Match selected dropdown item with invoice OCR text.
		     */
		    if (!isItemMatch(itemName, line)) {
		        continue;
		    }

		    log("=================================================");
		    log("ITEM MATCH FOUND");
		    log("Selected item : " + itemName);
		    log("Invoice line  : " + line);
		    log("=================================================");

		    result.found = true;

		    /*
		     * Extract a reasonable block around the item.
		     */
		    String block = buildItemBlock(lines, i);

		    List<String> serialList = extractSerialNumbers(lines, i);

		    result.serialNos = String.join(",", serialList);

		    result.igst = extractIGST(block);
		    result.cgst = extractCGST(block);
		    result.sgst = extractSGST(block);

		    if ("0".equals(result.cgst)) {
		        result.cgst = extractCGST(fullText);
		    }

		    if ("0".equals(result.sgst)) {
		        result.sgst = extractSGST(fullText);
		    }

		    if ("0".equals(result.igst)) {
		        result.igst = extractIGST(fullText);
		    }

		    result.gst = calculateGST(
		        result.cgst,
		        result.sgst,
		        result.igst,
		        block
		    );

		    result.disc = extractDiscount(block);

		    if ("0".equals(result.disc)) {
		        result.disc = extractDiscount(fullText);
		    }

		    result.hsn = extractHSN(block);

		    if (result.hsn.isEmpty()) {
		        result.hsn = extractHSN(fullText);
		    }

		    // quantity
		    Matcher qtyMatcher = Pattern
		            .compile(
		                "(\\d+(?:\\.\\d+)?)\\s*" +
		                "(NO\\.?|NOS\\.?|PCS|KG|LTR|KGS|L|FT|M|G|BOX|MTR|MTRS)",
		                Pattern.CASE_INSENSITIVE
		            )
		            .matcher(block);

		    if (qtyMatcher.find()) {

		        result.qty = qtyMatcher.group(1);
		        result.unit = qtyMatcher.group(2);
		    }

		    if (result.unit.isEmpty()) {

		        Matcher unitMatcher = Pattern.compile(
		                "\\b(\\d+)\\s*" +
		                "(?:per|\\/)?\\s*" +
		                "(NOS\\.?|NO\\.?|PCS|KGS|KG|LTR|BOX|MTRS|MTR|L|FT|M|G)\\b",
		                Pattern.CASE_INSENSITIVE
		            )
		            .matcher(block);

		        if (unitMatcher.find()) {
		            result.unit = unitMatcher.group(2);
		        }
		    }

		    // Rate / Amount
		    Matcher moneyMatcher =
		            Pattern.compile("(\\d[\\d,]*\\.\\d{2})")
		                   .matcher(block);

		    List<String> moneyValues = new ArrayList<>();

		    while (moneyMatcher.find()) {
		        moneyValues.add(moneyMatcher.group(1));
		    }

		    if (moneyValues.size() >= 2) {

		        result.rate =
		                moneyValues.get(0);

		        result.amount =
		                moneyValues.get(moneyValues.size() - 1);
		    }

		    /*
		     * Stop after first matching item.
		     */
		    break;
		}


		return result;
	}

	// ---------------------------------------------------------------------
	// OCR
	// ---------------------------------------------------------------------

	private String performOcr(Image image, Predictor<Image, DetectedObjects> detector,
			Predictor<Image, String> recognizer) throws Exception {

		DetectedObjects detected = detector.predict(image);

		if (detected == null || detected.items().isEmpty()) {

			return "";
		}

		/*
		 * Sort text boxes:
		 *
		 * top -> bottom left -> right
		 *
		 * This is very important for invoice OCR.
		 */
		List<DetectedObjects.DetectedObject> boxes = new ArrayList<>(detected.items());

		boxes.sort(Comparator.comparingDouble((DetectedObjects.DetectedObject obj) -> getY(obj))
				.thenComparingDouble(obj -> getX(obj)));

		StringBuilder pageText = new StringBuilder();

		for (DetectedObjects.DetectedObject box : boxes) {

			try {

				BoundingBox boundingBox = box.getBoundingBox();

				Image cropped = cropImage(image, boundingBox);

				if (cropped == null) {
					continue;
				}

				String text = recognizer.predict(cropped);

				if (text == null) {
					continue;
				}

				text = normalize(text);

				if (!text.isEmpty()) {

					pageText.append(text).append("\n");
				}

			} catch (Exception e) {

				log("Failed to recognize OCR text box.", e);
			}
		}

		return pageText.toString();
	}

	// ---------------------------------------------------------------------
	// Bounding box helpers
	// ---------------------------------------------------------------------

	private double getX(DetectedObjects.DetectedObject object) {

		BoundingBox boundingBox = object.getBoundingBox();

		Rectangle rectangle = boundingBox.getBounds();

		return rectangle.getX();
	}

	private double getY(DetectedObjects.DetectedObject object) {

		BoundingBox boundingBox = object.getBoundingBox();

		Rectangle rectangle = boundingBox.getBounds();

		return rectangle.getY();
	}

	// ---------------------------------------------------------------------
	// Crop OCR region
	// ---------------------------------------------------------------------

	private Image cropImage(Image image, BoundingBox boundingBox) {

		Rectangle rect = boundingBox.getBounds();

		int imageWidth = image.getWidth();

		int imageHeight = image.getHeight();

		/*
		 * BoundingBox values are normalized:
		 *
		 * x 0..1 y 0..1 width 0..1 height 0..1
		 */

		int x = (int) (rect.getX() * imageWidth);

		int y = (int) (rect.getY() * imageHeight);

		int width = (int) (rect.getWidth() * imageWidth);

		int height = (int) (rect.getHeight() * imageHeight);

		/*
		 * Add a small padding around OCR boxes.
		 *
		 * This helps recognition when the detector cuts too close to characters.
		 */
		int paddingX = Math.max(3, width / 20);

		int paddingY = Math.max(3, height / 5);

		x -= paddingX;
		y -= paddingY;

		width += paddingX * 2;

		height += paddingY * 2;

		/*
		 * Clamp coordinates.
		 */
		if (x < 0) {
			x = 0;
		}

		if (y < 0) {
			y = 0;
		}

		if (x >= imageWidth || y >= imageHeight) {

			return null;
		}

		if (x + width > imageWidth) {
			width = imageWidth - x;
		}

		if (y + height > imageHeight) {
			height = imageHeight - y;
		}

		if (width <= 2 || height <= 2) {

			return null;
		}

		return image.getSubImage(x, y, width, height);
	}

	// ---------------------------------------------------------------------
	// Convert BufferedImage -> DJL Image
	// ---------------------------------------------------------------------

	private Image convertToDjlImage(BufferedImage bufferedImage) throws IOException {

		ByteArrayOutputStream output = new ByteArrayOutputStream();

		ImageIO.write(bufferedImage, "png", output);

		return ImageFactory.getInstance().fromInputStream(new ByteArrayInputStream(output.toByteArray()));
	}

	// ---------------------------------------------------------------------
	// Build item block
	// ---------------------------------------------------------------------

	private String buildItemBlock(String[] lines, int startIndex) {

		StringBuilder builder = new StringBuilder();

		int end = Math.min(lines.length, startIndex + 50);

		for (int i = startIndex; i < end; i++) {

			builder.append(lines[i]).append("\n");
		}

		return builder.toString();
	}

	// ---------------------------------------------------------------------
	// HSN
	// ---------------------------------------------------------------------

	private String extractHSN(String text) {

		if (text == null) {
			return "";
		}

		Matcher matcher = Pattern.compile("(?:HSN\\s*/\\s*SAC" + "|HSN\\s*CODE" + "|HSNCODE" + "|HSN" + "|SAC)"
				+ "\\s*[:#=-]?\\s*" + "(\\d{4,10})", Pattern.CASE_INSENSITIVE).matcher(text);

		return matcher.find() ? matcher.group(1) : "";
	}

	// ---------------------------------------------------------------------
	// GST
	// ---------------------------------------------------------------------

	private String calculateGST(String cgst, String sgst, String igst, String text) {

		if (!"0".equals(igst)) {
			return igst;
		}

		if (!"0".equals(cgst) && !"0".equals(sgst)) {

			try {

				double total = Double.parseDouble(cgst) + Double.parseDouble(sgst);

				return formatNumber(total);

			} catch (NumberFormatException ignored) {
			}
		}

		return extractGST(text);
	}

	private String extractGST(String text) {

		if (text == null || text.trim().isEmpty()) {

			return "0";
		}

		String igst = extractIGST(text);

		if (!"0".equals(igst)) {
			return igst;
		}

		String cgst = extractCGST(text);

		String sgst = extractSGST(text);

		if (!"0".equals(cgst) && !"0".equals(sgst)) {

			try {

				double total = Double.parseDouble(cgst) + Double.parseDouble(sgst);

				return formatNumber(total);

			} catch (NumberFormatException ignored) {
			}
		}

		Matcher gstMatcher = Pattern
				.compile("\\bGST\\b\\s*" + "[:@=-]?\\s*" + "(\\d{1,2}(?:\\.\\d+)?)" + "\\s*%", Pattern.CASE_INSENSITIVE)
				.matcher(text);

		if (gstMatcher.find()) {
			return gstMatcher.group(1);
		}

		/*
		 * OCR fallback.
		 */
		Matcher percentMatcher = Pattern.compile("\\b(3|5|12|18|28)\\s*%").matcher(text);

		if (percentMatcher.find()) {
			return percentMatcher.group(1);
		}

		return "0";
	}

	private String extractIGST(String text) {

		if (text == null) {
			return "0";
		}

		Matcher matcher = Pattern.compile("\\bIGST\\b\\s*" + "[:@=-]?\\s*" + "(\\d{1,2}(?:\\.\\d+)?)" + "\\s*%",
				Pattern.CASE_INSENSITIVE).matcher(text);

		return matcher.find() ? matcher.group(1) : "0";
	}

	private String extractCGST(String text) {

		if (text == null) {
			return "0";
		}

		Matcher matcher = Pattern.compile("\\bCGST\\b\\s*" + "[:@=-]?\\s*" + "(\\d{1,2}(?:\\.\\d+)?)" + "\\s*%",
				Pattern.CASE_INSENSITIVE).matcher(text);

		return matcher.find() ? matcher.group(1) : "0";
	}

	private String extractSGST(String text) {

		if (text == null) {
			return "0";
		}

		Matcher matcher = Pattern.compile("\\bSGST\\b\\s*" + "[:@=-]?\\s*" + "(\\d{1,2}(?:\\.\\d+)?)" + "\\s*%",
				Pattern.CASE_INSENSITIVE).matcher(text);

		return matcher.find() ? matcher.group(1) : "0";
	}

	// ---------------------------------------------------------------------
	// Discount
	// ---------------------------------------------------------------------

	private String extractDiscount(String text) {

		if (text == null) {
			return "0";
		}

		Matcher percentageMatcher = Pattern.compile("(?:DISCOUNT" + "|DISC\\.?" + "|TRADE\\s+DISCOUNT)"
				+ "\\s*[:@=-]?\\s*" + "(\\d+(?:\\.\\d+)?)" + "\\s*%", Pattern.CASE_INSENSITIVE).matcher(text);

		if (percentageMatcher.find()) {

			return percentageMatcher.group(1) + "%";
		}

		Matcher amountMatcher = Pattern.compile("(?:DISCOUNT" + "|DISC\\.?" + "|LESS" + "|TRADE\\s+DISCOUNT)"
				+ "\\s*[:@=-]?\\s*" + "([\\d,]+\\.\\d{2})", Pattern.CASE_INSENSITIVE).matcher(text);

		if (amountMatcher.find()) {

			return "Rs." + amountMatcher.group(1);
		}

		return "0";
	}

	// ---------------------------------------------------------------------
	// Serial numbers
	// ---------------------------------------------------------------------

	private List<String> extractSerialNumbers(String[] lines, int startIndex) {

		List<String> serials = new ArrayList<>();

		Pattern serialPattern = Pattern.compile("\\b(?=[A-Z0-9]{8,20}\\b)" + "(?=[A-Z0-9]*\\d)" + "[A-Z0-9]+\\b");

		/*
		 * Don't scan the entire remaining document.
		 *
		 * Otherwise invoice numbers, GST numbers, HSN numbers, dates, etc. can become
		 * serials.
		 */
		int end = Math.min(lines.length, startIndex + 50);

		for (int i = startIndex; i < end; i++) {

			String line = lines[i].replace("|", " ").replace(";", " ").trim().toUpperCase();

			if (line.isEmpty()) {
				continue;
			}

			Matcher matcher = serialPattern.matcher(line);

			while (matcher.find()) {

				String candidate = matcher.group();

				/*
				 * Ignore pure numbers.
				 */
				if (candidate.matches("\\d+")) {
					continue;
				}

				/*
				 * Ignore obvious labels.
				 */
				if (candidate.startsWith("HSN") || candidate.startsWith("GST") || candidate.startsWith("CGST")
						|| candidate.startsWith("SGST") || candidate.startsWith("IGST")) {

					continue;
				}

				if (!serials.contains(candidate)) {
					serials.add(candidate);
				}
			}
		}

		return serials;
	}

	// ---------------------------------------------------------------------
	// Safe file resolution
	// ---------------------------------------------------------------------

	private File resolveSafePdfFile(String fileName) {

		try {

			Path basePath = Paths.get(UPLOAD_DIR).toAbsolutePath().normalize();

			Path requestedPath = basePath.resolve(fileName).normalize();

			if (!requestedPath.startsWith(basePath)) {

				log("Blocked unsafe file path: " + fileName);

				return null;
			}

			return requestedPath.toFile();

		} catch (Exception e) {

			log("Invalid invoice filename: " + fileName, e);

			return null;
		}
	}

	// ---------------------------------------------------------------------
	// Utility
	// ---------------------------------------------------------------------

	private String normalize(String value) {

		if (value == null) {
			return "";
		}

		return value.replaceAll("\\s+", " ").trim();
	}

	private String formatNumber(double value) {

		if (value == Math.floor(value)) {

			return String.valueOf((int) value);
		}

		return String.valueOf(value);
	}

	// ---------------------------------------------------------------------
	// JSON response
	// ---------------------------------------------------------------------

	private void writeJson(HttpServletResponse response, Object object) throws IOException {

		response.getWriter().write(gson.toJson(object));

		response.getWriter().flush();
	}

	private void writeNotFound(HttpServletResponse response) throws IOException {

		Map<String, Object> result = new LinkedHashMap<>();

		result.put("found", false);

		result.put("hsn", "");

		result.put("qty", "");

		result.put("unit", "");

		result.put("rate", "");

		result.put("disc", "0");

		result.put("gst", "");

		result.put("cgst", "0");

		result.put("sgst", "0");

		result.put("igst", "0");

		result.put("amount", "");

		result.put("serialNos", "");

		writeJson(response, result);
	}

	// ---------------------------------------------------------------------
	// Result object
	// ---------------------------------------------------------------------

	private static class InvoiceResult {

		boolean found = false;

		String hsn = "";
		String qty = "";
		String unit = "";
		String rate = "";
		String disc = "0";

		String gst = "";
		String cgst = "0";
		String sgst = "0";
		String igst = "0";

		String amount = "";
		String serialNos = "";

		Map<String, Object> toMap() {

			Map<String, Object> result = new LinkedHashMap<>();

			result.put("found", found);

			result.put("hsn", hsn);

			result.put("qty", qty);

			result.put("unit", unit);

			result.put("rate", rate.isEmpty() ? "" : "Rs." + rate);

			result.put("disc", disc);

			result.put("gst", gst);

			result.put("cgst", cgst);

			result.put("sgst", sgst);

			result.put("igst", igst);

			result.put("amount", amount.isEmpty() ? "" : "Rs." + amount);

			result.put("serialNos", serialNos);

			return result;
		}
	}

	// ---------------------------------------------------------------------
	// Destroy
	// ---------------------------------------------------------------------

	@Override
	public void destroy() {

		log("Shutting down PaddleOCR models...");

		try {

			if (detectionModel != null) {
				detectionModel.close();
			}

		} catch (Exception e) {

			log("Error closing detection model.", e);
		}

		try {

			if (recognitionModel != null) {
				recognitionModel.close();
			}

		} catch (Exception e) {

			log("Error closing recognition model.", e);
		}

		log("PaddleOCR models closed.");

		super.destroy();
	}
}
