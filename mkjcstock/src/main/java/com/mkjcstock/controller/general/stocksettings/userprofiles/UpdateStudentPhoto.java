package com.samridhi.controller.students.personaldetails;

import java.io.File;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.file.Paths;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import org.apache.log4j.Logger;

import com.samridhi.bean.students.StudentsBean;
import com.samridhi.service.students.StudentsDetailsService;

@WebServlet("/UpdateStudentPhoto")
@MultipartConfig
public class UpdateStudentPhoto extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private static final Logger log = Logger.getLogger(UpdateStudentPhoto.class);
    private static final String UPLOAD_DIR = "D:/SAMRIDHI/StudentPhotos";
    private static final String JSP_PATH = "/WEB-INF/portal/studentphotoupdationoradding.jsp";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        StudentsDetailsService sds = new StudentsDetailsService();
        StudentsBean studentBean = new StudentsBean();
        RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);

        try {
            String studid = request.getParameter("stuidvalue");
            String rollnoget = request.getParameter("rollno");

            String decoded = URLDecoder.decode(rollnoget, "UTF-8");
            String[] parts = decoded.split("-->");
            String code = parts.length > 0 ? parts[0].trim() : "";
            String name = parts.length > 1 ? parts[1].trim() : "";

            studentBean.setStudid(studid);
            studentBean.setRollno(code);

            String fileName = null;
            Part filePart = request.getPart("file");

            if (filePart != null && filePart.getSize() > 0) {
                // Build filename like GEN1studentphoto.jpg
                String submittedFileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
                String fileExtension = "";
                int dotIndex = submittedFileName.lastIndexOf('.');
                if (dotIndex > 0) {
                    fileExtension = submittedFileName.substring(dotIndex);
                }
                fileName = code.trim() + fileExtension;

                // Student directory
                File studentDir = new File(UPLOAD_DIR, code.trim());
                if (!studentDir.exists()) {
                    studentDir.mkdirs();
                }

                // ===== DELETE OLD STUDENT PHOTO(S) =====
                File[] files = studentDir.listFiles();
                if (files != null) {
                    for (File f : files) {
                        if (f.isFile() && f.getName().startsWith(code.trim() + "studentphoto")) {
                            if (f.delete()) {
                                log.info("Deleted old student photo: " + f.getAbsolutePath());
                            } else {
                                log.warn("Could not delete old student photo: " + f.getAbsolutePath());
                            }
                        }
                    }
                }

                // ===== SAVE NEW STUDENT PHOTO =====
                File saveFile = new File(studentDir, fileName);
                filePart.write(saveFile.getAbsolutePath());
                log.info("New student photo uploaded: " + saveFile.getAbsolutePath());

            } else {
                log.info("File not uploaded.");
                request.getSession().setAttribute("errorMessage", "No file selected for student " + code);
                dispatcher.forward(request, response);
                return;
            }

            // Save filename only in DB
            studentBean.setPhoto(fileName);
            boolean updateSuccess = sds.updateStudentPhoto(studentBean);

            if (updateSuccess) {
                request.getSession().setAttribute("successMessage",
                        "Student photo updated for student " + code + " successfully!");
                dispatcher.forward(request, response);
            } else {
                request.getSession().setAttribute("errorMessage",
                        "Failed to update DB for student " + code);
                dispatcher.forward(request, response);
            }

        } catch (Exception e) {
            log.error("Error while updating student photo", e);
            request.getSession().setAttribute("errorMessage", "Exception: " + e.getMessage());
            dispatcher.forward(request, response);
        }
    }
}
