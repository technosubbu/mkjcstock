package com.samridhi.controller.export.students.pdf.fees.tuition.vanfee;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/GenerateClassWiseStuVanFeRepo")
public class GenerateClassWiseStuVanFeRepo extends HttpServlet {
    private static final long serialVersionUID = 1L;

  
    public GenerateClassWiseStuVanFeRepo() {
        super();
           }

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response) throws ServletException, IOException {

    final ServletContext servletContext = request.getSession()
            .getServletContext();
    final File tempDirectory = (File) servletContext
            .getAttribute("javax.servlet.context.tempdir");
    String imgpath="/img/antheader.png";
    String signfile="/img/sign.jpg";
    String diskpath=getServletContext().getRealPath(imgpath);
    String signpath=getServletContext().getRealPath(signfile);
    
    final String temperotyFilePath = tempDirectory.getAbsolutePath();
    String dateone = request.getParameter("startdate");
    String datetwo = request.getParameter("enddate");
    	
	String fileName ="All_Class_Van_Fee_details"+System.currentTimeMillis()+".pdf";
    response.setContentType("application/pdf");
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Content-disposition", "attachment; " +
            "filename="+ fileName);

    try {
    	String fullPath = temperotyFilePath + File.separator + fileName;
    	ClassWiseStudentVanFeeReport.createPDF(temperotyFilePath+"\\"+fileName,dateone,datetwo,diskpath,signpath);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
       
        File pdfFile=new File(fullPath);
        
        response.setContentType("application/pdf");
        response.setContentLengthLong(pdfFile.length());
        
        try (FileInputStream fis = new FileInputStream(pdfFile);
                OutputStream os = response.getOutputStream()) {

               byte[] buffer = new byte[8192];
               int count;

               while ((count = fis.read(buffer)) != -1) {
                   os.write(buffer, 0, count);
                   os.flush();   // optional
               }
           }
        
    } 
    catch (org.apache.catalina.connector.ClientAbortException e) {
        System.out.println("Client cancelled download.");
    } 
    catch (Exception e1) {
        e1.printStackTrace();
    }
    }
       		protected void doPost(HttpServletRequest request,HttpServletResponse 
            response) throws ServletException, IOException {        
    }

	/*
	 * private static ByteArrayOutputStream convertPDFToByteArrayOutputStream(String
	 * fileName) {
	 * 
	 * InputStream inputStream = null; ByteArrayOutputStream baos = new
	 * ByteArrayOutputStream(); try {
	 * 
	 * inputStream = new FileInputStream(fileName);
	 * 
	 * byte[] buffer = new byte[1024]; baos = new ByteArrayOutputStream();
	 * 
	 * int bytesRead; while ((bytesRead = inputStream.read(buffer)) != -1) {
	 * baos.write(buffer, 0, bytesRead); }
	 * 
	 * } catch (FileNotFoundException e) { e.printStackTrace(); } catch (IOException
	 * e) { e.printStackTrace(); } finally { if (inputStream != null) { try {
	 * inputStream.close(); } catch (IOException e) { e.printStackTrace(); } } }
	 * return baos; }
	 */
}