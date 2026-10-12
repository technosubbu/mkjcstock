package com.mkjcstock.controller.qualitycheck;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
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

@WebServlet("/AddGenItemQCAttachUpload")
@MultipartConfig
public class AddGenItemQCAttachUpload extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log =
            LogManager.getLogger(AddGenItemQCAttachUpload.class);
    private static final String UPLOAD_DIR =
            "/opt/stockerp/genitemqcimgs/";
    private static final String JSP_PATH =
            "/WEB-INF/portal/viewordelqualitycheck.jsp";
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher =
                request.getRequestDispatcher(JSP_PATH);
        HttpSession session =
                request.getSession(false);
        String username = "unknown";
        if (session != null &&
            session.getAttribute("username") != null) {
            username =
                    (String) session.getAttribute("username");
        }
        File saveFile = null;
        QualityCheckingBean result = null;
        QualityCheckService service = new QualityCheckService();
        try {
        	String qcid =
                    request.getParameter("getqcidv");
            
            log.info(
                "Generic Item Photo upload started. " +
                "qcid={}",
                qcid,
               
                username
            );
            if (qcid == null ||
            		qcid.trim().isEmpty()) {
                log.warn(
                    "Details missing. " +
                    "qcid={}",
                    qcid
                );
                request.getSession().setAttribute(
                    "errorMessage",
                    "Academic Year missing."
                );
                dispatcher.forward(request, response);
                return;
            }
          
            Part filePart =
                    request.getPart("itemImage");

            if (filePart == null ||
                filePart.getSize() == 0) {

                log.warn(
                    "Generic Item Image file is missing. " +
                    "qcid={}",
                    qcid
                );

                request.getSession().setAttribute(
                    "errorMessage",
                    "Please attach Generic Item Image file."
                );

                dispatcher.forward(request, response);
                return;
            }

            String submittedFileName =
                    Paths.get(filePart.getSubmittedFileName()
                    ).getFileName().toString();
            String extension = "";
            int index =
                    submittedFileName.lastIndexOf(".");
            if (index > 0) {
                extension =
                        submittedFileName.substring(index);
            }
            String fileName =
                    "IMG"
                    + qcid
                    + "_"
                    + System.currentTimeMillis()
                    + extension;
            File uploadFolder =
                    new File(UPLOAD_DIR);
            if (!uploadFolder.exists()) {
                if (!uploadFolder.mkdirs()) {
                    log.error(
                        "Unable to create upload directory: {}",
                        UPLOAD_DIR
                    );
                    request.getSession().setAttribute(
                        "errorMessage",
                        "Unable to create image upload directory."
                    );
                    dispatcher.forward(request, response);
                    return;
                }
            }
            saveFile =
                    new File(uploadFolder, fileName);
            QualityCheckingBean bean =
                    new QualityCheckingBean();

            bean.setQcid(qcid);
            bean.setFilename(fileName);
            bean.setFilepath(saveFile.getAbsolutePath());
            bean.setUsername(username);
            bean.setStatus("submitted");

           
            result =
                    service.createGenItmMdlImg(bean);

            if (result == null) {

                log.warn(
                    "Generic Item Model Image database record " +
                    "could not be created. " +
                    "acadid={}, depid={}, qureid={}, " +
                    "genitemid={}",
                    qcid
                );

                request.getSession().setAttribute(
                    "errorMessage",
                    "Image exists or could not be saved."
                );

                dispatcher.forward(request, response);
                return;
            }

            log.info(
                "Generic Item Model Image database record " +
                "created successfully. " +
                "itmmdlimgid={}",
                result.getItmmdlimgid()
            );
            try {

                filePart.write(
                    saveFile.getAbsolutePath()
                );

                log.info(
                    "File uploaded successfully: {}",
                    saveFile.getAbsolutePath()
                );

            } catch (Exception fileException) {

                log.error(
                    "Database record was created but image file " +
                    "could not be saved. " +
                    "itmmdlimgid={}, file={}",
                    result.getItmmdlimgid(),
                    saveFile.getAbsolutePath(),
                    fileException
                );
                	try {

                    boolean deleted =
                            service.deleteGenItmMdlImg(
                                result.getItmmdlimgid()
                            );

                    if (deleted) {

                        log.info(
                            "Database record deleted successfully " +
                            "because image file upload failed. " +
                            "itmmdlimgid={}",
                            result.getItmmdlimgid()
                        );

                    } else {

                        log.error(
                            "Database record could not be deleted " +
                            "after image upload failure. " +
                            "itmmdlimgid={}",
                            result.getItmmdlimgid()
                        );
                    }

                } catch (Exception deleteException) {

                    log.error(
                        "Error deleting database record after " +
                        "image upload failure. " +
                        "itmmdlimgid={}",
                        result.getItmmdlimgid(),
                        deleteException
                    );
                }

               if (saveFile.exists()) {

                    try {

                        if (saveFile.delete()) {

                            log.info(
                                "Partially created image file " +
                                "deleted successfully: {}",
                                saveFile.getAbsolutePath()
                            );

                        } else {

                            log.warn(
                                "Unable to delete partially " +
                                "created image file: {}",
                                saveFile.getAbsolutePath()
                            );
                        }

                    } catch (Exception deleteFileException) {

                        log.error(
                            "Error deleting partially created " +
                            "image file: {}",
                            saveFile.getAbsolutePath(),
                            deleteFileException
                        );
                    }
                }

                request.getSession().setAttribute(
                    "errorMessage",
                    "Image could not be uploaded. Database changes were reverted."
                );

                dispatcher.forward(request, response);
                return;
            }

            log.info(
                "Generic Item Photo uploaded successfully. " +
                "itmmdlimgid={}, acadid={}, depid={}, " +
                "qureid={}, genitemid={}",
                result.getItmmdlimgid(),
                qcid
            );

            request.getSession().setAttribute(
                "successMessage",
                "Generic Item Photo uploaded successfully."
            );

            dispatcher.forward(request, response);

        } catch (IllegalArgumentException e) {

            log.warn(
                "Argument Missing on price list data entered: "
                + e.getMessage(),
                e
            );

            request.getSession().setAttribute(
                "errorMessage",
                e.getMessage()
            );

            dispatcher.forward(request, response);

        } catch (Exception e) {

            log.error(
                "An unexpected error occurred while adding " +
                "Generic Item Photo"
                + e.getMessage(),
                e
            );
            if (result != null &&
                result.getItmmdlimgid() != null &&
                !result.getItmmdlimgid().trim().isEmpty()) {

                try {

                    log.warn(
                        "Attempting to delete database record " +
                        "after unexpected error. " +
                        "itmmdlimgid={}",
                        result.getItmmdlimgid()
                    );

                    service.deleteGenItmMdlImg(
                        result.getItmmdlimgid()
                    );

                } catch (Exception deleteException) {

                    log.error(
                        "Unable to delete database record after " +
                        "unexpected error. " +
                        "itmmdlimgid={}",
                        result.getItmmdlimgid(),
                        deleteException
                    );
                }
            }
            if (saveFile != null &&
                saveFile.exists()) {

                try {

                    if (saveFile.delete()) {

                        log.info(
                            "Image file deleted after unexpected error: {}",
                            saveFile.getAbsolutePath()
                        );

                    } else {

                        log.warn(
                            "Unable to delete image file after " +
                            "unexpected error: {}",
                            saveFile.getAbsolutePath()
                        );
                    }

                } catch (Exception deleteFileException) {

                    log.error(
                        "Error deleting image file after " +
                        "unexpected error",
                        deleteFileException
                    );
                }
            }

            request.getSession().setAttribute(
                "errorMessage",
                "An unexpected error occurred. Please contact support."
            );

            dispatcher.forward(request, response);
        }
    }
}