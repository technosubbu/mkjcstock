package com.mkjcstock.export.pdf.canteen;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

@WebServlet("/GetCanteenDatewiseReport")
public class GetCanteenDatewiseReport extends HttpServlet {
	private static final long serialVersionUID = 1L;
    public GetCanteenDatewiseReport() {
        super();
    }
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
    	String datevalue=request.getParameter("gcdatevalue");
    	String status=request.getParameter("getstatus");
        final ServletContext servletContext =
                request.getSession().getServletContext();
        File tempDirObj = (File) servletContext.getAttribute("javax.servlet.context.tempdir");
        if (tempDirObj == null) {
            tempDirObj =new File(System.getProperty("java.io.tmpdir"));
        }
        String imgpath = "WEB-INF/assets/img/mkjcheader.png";
        String fileName = "Canteen_Opening_Stock_Report(Opene)_"+ System.currentTimeMillis()
                        + ".pdf";
        String fullPath = tempDirObj.getAbsolutePath()
                        + File.separator
                        + fileName;
        try (InputStream imgStream = getServletContext().getResourceAsStream(imgpath)) {
            if (imgStream == null) {
                throw new RuntimeException("Header image not found : " + imgpath);
            }
            GenCanteenDateWiseOpeningStockPDF.createPDF(
                    fullPath,
                    datevalue,
                    status,
                    imgStream);
            File pdfFile = new File(fullPath);
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition","inline; filename=" + fileName);
            response.setContentLengthLong(pdfFile.length());
            try (FileInputStream fis =
                         new FileInputStream(pdfFile);
                 OutputStream os = response.getOutputStream()) {
                byte[] buffer = new byte[8192];
                int count;
                while ((count = fis.read(buffer)) != -1) {
                    os.write(buffer, 0, count);
                }
                os.flush();
            }
            if (pdfFile.exists()) {
                pdfFile.delete();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {        
		doGet(request, response);
	}
}