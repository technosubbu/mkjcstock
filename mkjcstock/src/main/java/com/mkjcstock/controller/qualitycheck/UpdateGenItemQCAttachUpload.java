package com.mkjcstock.controller.qualitycheck;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Locale;
import java.util.UUID;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.qualtychck.QualityCheckingBean;
import com.mkjcstock.service.qualitychecking.QualityCheckService;

@WebServlet("/UpdateGenItemQCAttachUpload")
@MultipartConfig
public class UpdateGenItemQCAttachUpload extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private static final Logger log =
            LogManager.getLogger(UpdateGenItemQCAttachUpload.class);

    private static final Path UPLOAD_DIR =
            Paths.get("/opt/stockerp/genitemqcimgs")
                    .toAbsolutePath()
                    .normalize();

    private static final String JSP_PATH =
            "/WEB-INF/portal/viewordelqualitycheck.jsp";

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String qcid = request.getParameter("getqcidv");
        String username = getUsername(session);

        File newFile = null;
        Path oldFile = null;
        Path backupFile = null;
        boolean databaseUpdated = false;
        String errorMessage = null;

        try {
            validateQcid(qcid);
            QualityCheckService service = new QualityCheckService();
            Part filePart = request.getPart("itemImage");
            validatePdf(filePart);

            Files.createDirectories(UPLOAD_DIR);
            if (!Files.isDirectory(UPLOAD_DIR) || !Files.isWritable(UPLOAD_DIR)) {
                throw new IOException("The upload directory is not writable.");
            }

            // Generate a unique server-side filename; do not use the submitted name.
            String fileName = System.currentTimeMillis() + ".pdf";
            newFile = UPLOAD_DIR.resolve(fileName).toFile();

            filePart.write(newFile.getAbsolutePath());
            if (!newFile.isFile() || newFile.length() == 0) {
                throw new IOException("The uploaded PDF was not saved.");
            }

            // Get the existing filename before changing the database.
            String oldFileName = service.getGenItemDefectFilename(qcid.trim());

            if (oldFileName != null && !oldFileName.trim().isEmpty()) {
                oldFileName = oldFileName.trim();

                // Only allow a filename, never a path from the database.
                if (!new File(oldFileName).getName().equals(oldFileName)) {
                    throw new IOException("The existing filename is invalid.");
                }

                oldFile = UPLOAD_DIR.resolve(oldFileName).normalize();
                if (!UPLOAD_DIR.equals(oldFile.getParent())) {
                    throw new IOException("The existing file path is invalid.");
                }

                if (Files.exists(oldFile)) {
                    backupFile = UPLOAD_DIR.resolve(
                            oldFileName + ".backup-" + UUID.randomUUID());

                    // Quarantine the old file. It can be restored if the DB update fails.
                    Files.move(oldFile, backupFile,
                            StandardCopyOption.REPLACE_EXISTING);
                }
            }

            QualityCheckingBean bean = new QualityCheckingBean();
            bean.setQcid(qcid.trim());
            bean.setFilename(fileName);
            bean.setFilepath(newFile.getAbsolutePath());
            bean.setUsername(username);
            bean.setStatus("submitted");

            QualityCheckingBean result = service.uploaddefectGenitemDetails(bean);
            if (result == null) {
                throw new IOException("The database record was not updated.");
            }

            databaseUpdated = true;

            // DB update succeeded, so the old file can now be permanently deleted.
            if (backupFile != null) {
                try {
                    Files.deleteIfExists(backupFile);
                } catch (IOException cleanupException) {
                    // The DB update is committed; log cleanup for later retry.
                    log.error("Could not delete old PDF backup: {}", backupFile,
                            cleanupException);
                }
            }

            log.info("Defect PDF updated. qcid={}, username={}",
                    qcid, username);
            session.setAttribute(
                    "successMessage", "Defected item PDF uploaded successfully.");

        } catch (IllegalArgumentException e) {
            log.warn("Invalid PDF upload. qcid={}, reason={}", qcid, e.getMessage());
            errorMessage = e.getMessage();

        } catch (Exception e) {
            log.error("Could not update defect PDF. qcid={}", qcid, e);
            errorMessage = "The PDF could not be uploaded and saved. Please try again.";

        } finally {
            if (!databaseUpdated) {
                restoreOldFile(backupFile, oldFile);
                deleteNewFile(newFile);
            }
        }

        if (errorMessage != null) {
            session.setAttribute("errorMessage", errorMessage);
        }

        RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
        dispatcher.forward(request, response);
    }

    private String getUsername(HttpSession session) {
        Object value = session.getAttribute("username");
        return value instanceof String ? (String) value : "unknown";
    }

    private void validateQcid(String qcid) {
        if (qcid == null || qcid.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "The quality-check record is missing. Refresh and try again.");
        }
    }

    private void validatePdf(Part filePart) throws IOException {
        if (filePart == null || filePart.getSize() <= 0) {
            throw new IllegalArgumentException("Please select a PDF file.");
        }

        String submittedName = filePart.getSubmittedFileName();
        if (submittedName == null || submittedName.trim().isEmpty()) {
            throw new IllegalArgumentException("The selected file has no filename.");
        }

        String baseName = Paths.get(
                submittedName.replace('\\', '/')).getFileName().toString();
        int dot = baseName.lastIndexOf('.');
        String extension = dot >= 0
                ? baseName.substring(dot).toLowerCase(Locale.ROOT)
                : "";

        if (!".pdf".equals(extension)) {
            throw new IllegalArgumentException("Only PDF files are allowed.");
        }

        if (filePart.getSize() > 5L * 1024 * 1024) {
            throw new IllegalArgumentException("Maximum PDF size is 5 MB.");
        }
    }

    private void restoreOldFile(Path backupFile, Path oldFile) {
        if (backupFile == null || oldFile == null || !Files.exists(backupFile)) {
            return;
        }

        try {
            Files.move(backupFile, oldFile, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            log.error("Could not restore old PDF from {} to {}",
                    backupFile, oldFile, e);
        }
    }

    private void deleteNewFile(File newFile) {
        if (newFile == null || !newFile.exists()) {
            return;
        }

        try {
            Files.deleteIfExists(newFile.toPath());
        } catch (IOException e) {
            log.error("Could not remove newly uploaded PDF: {}",
                    newFile.getAbsolutePath(), e);
        }
    }
}