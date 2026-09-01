package com.mkjcstock.controller.general.invoice.genitemmodelimgupload;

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

import com.mkjcstock.bean.general.accounts.settings.IncomExpendSettingsBean;
import com.mkjcstock.bean.invoice.InvoiceBean;
import com.mkjcstock.service.general.accounts.settings.IncExpenSettngsService;
import com.mkjcstock.service.invoice.InvoiceService;

@WebServlet("/AddGenItemSpecPhotoUpload")
@MultipartConfig
public class AddGenItemSpecPhotoUpload extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log =
            LogManager.getLogger(AddGenItemSpecPhotoUpload.class);

    private static final String UPLOAD_DIR =
            "/opt/stockerp/genitemspecmodelimg/";

    private static final String JSP_PATH =
            "/WEB-INF/portal/uploditmspecmdlimg.jsp";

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

        IncomExpendSettingsBean result = null;
        IncExpenSettngsService service =new IncExpenSettngsService();
        try {
        	String acadid =request.getParameter("acadid");
            String depid =request.getParameter("depid");
            String qureid = request.getParameter("qureid");
            String genitemid = request.getParameter("genitemid");
            String invitpropid=request.getParameter("getinvitpropid");
            String qupripid=request.getParameter("getqupripid");
            String gitpid=request.getParameter("getgitpid");
            
            log.info(
                "Generic Item Photo upload started. " +
                "acadid={}, depid={}, qureid={}, " +
                "genitemid={}, username={}",
                acadid,
                depid,
                qureid,
                genitemid,
                username,invitpropid,qupripid,gitpid
            );

            if (acadid == null || acadid.trim().isEmpty()) {

                log.warn(
                    "Academic Year missing. " +
                    "qureid={}, genitemid={}",
                    qureid,
                    genitemid
                );
                request.getSession().setAttribute("errorMessage","Academic Year missing.");
                dispatcher.forward(request, response);
                return;
            }
            if (depid == null ||depid.trim().isEmpty()) {

                log.warn("Department details missing.qureid={}, genitemid={}",
                    qureid,genitemid);

                request.getSession().setAttribute(
                    "errorMessage",
                    "Department details missing."
                );

                dispatcher.forward(request, response);
                return;
            }

            if (qureid == null ||qureid.trim().isEmpty()) {
                log.warn(
                    "Quotation Number is Missing. " +
                    "acadid={}, depid={}, genitemid={}",
                    acadid,
                    depid,
                    genitemid
                );
                request.getSession().setAttribute("errorMessage","Quotation Number is Missing");
                dispatcher.forward(request, response);
                return;
            }

            if (genitemid == null ||genitemid.trim().isEmpty()) {

                log.warn(
                    "Generic Item Details is Missing. " +
                    "acadid={}, depid={}, qureid={}",
                    acadid,
                    depid,
                    qureid
                );
                request.getSession().setAttribute("errorMessage","Generic Item Details is Missing");
                dispatcher.forward(request, response);
                return;
            }
            
            if (invitpropid == null ||invitpropid.trim().isEmpty()) {

                log.warn(
                    "Generic Item Details is Missing. " +
                    "acadid={}, depid={}, qureid={}",
                    acadid,
                    depid,
                    qureid
                );
                request.getSession().setAttribute("errorMessage","Refresh and try again");
                dispatcher.forward(request, response);
                return;
            }
            
            if (qupripid == null ||qupripid.trim().isEmpty()) {

                log.warn(
                    "Generic Item Details is Missing. " +
                    "acadid={}, depid={}, qureid={}",
                    acadid,
                    depid,
                    qureid
                );
                request.getSession().setAttribute("errorMessage","Refresh and try again");
                dispatcher.forward(request, response);
                return;
            }
            
            if (gitpid == null ||gitpid.trim().isEmpty()) {

                log.warn(
                    "Generic Item Details is Missing. " +
                    "acadid={}, depid={}, qureid={}",
                    acadid,
                    depid,
                    qureid
                );
                request.getSession().setAttribute("errorMessage","Select the proper Generic Item Specification");
                dispatcher.forward(request, response);
                return;
            }
            
            Part filePart = request.getPart("itemImage");

            if (filePart == null ||
                filePart.getSize() == 0) {

                log.warn(
                    "Generic Item Image file is missing. " +
                    "acadid={}, depid={}, qureid={}, " +
                    "genitemid={}",
                    acadid,
                    depid,
                    qureid,
                    genitemid
                );

                request.getSession().setAttribute(
                    "errorMessage",
                    "Please attach Item Specification Image file."
                );

                dispatcher.forward(request, response);
                return;
            }
            String submittedFileName =Paths.get(filePart.getSubmittedFileName()
                    ).getFileName().toString();

            String extension = "";

            int index = submittedFileName.lastIndexOf(".");
            if (index > 0) {

                extension =
                        submittedFileName.substring(index);
            }
            String fileName =
                    "IMG"
                    + genitemid
                    + gitpid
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
            saveFile = new File(uploadFolder, fileName);
            IncomExpendSettingsBean bean = new IncomExpendSettingsBean();

            bean.setAcadid(acadid);
            bean.setDepid(depid);
            bean.setQureid(qureid);
            bean.setGenitemid(genitemid);
            bean.setFilename(fileName);
            bean.setFilepath(saveFile.getAbsolutePath());
            bean.setUsername(username);
            bean.setStatus("submitted");
            bean.setGitpid(gitpid);
            bean.setQupripid(qupripid);
            bean.setInvitpropid(invitpropid);
                       
            InvoiceBean newValue=new InvoiceBean();
            
            newValue.setAcadid(acadid);
            newValue.setDepid(depid);
            newValue.setQureid(qureid);
            newValue.setGenitemid(genitemid);
            newValue.setGitpid(gitpid);
            newValue.setQupripid(qupripid);
            newValue.setInvitpropid(invitpropid);
            
            InvoiceService is=new InvoiceService();
            InvoiceBean newBeanvalue=new InvoiceBean();
            newBeanvalue = is.getDetildItemSpecInvDetlsInfo(newValue);

			if (newBeanvalue == null || newBeanvalue.getItspecinvid()==null) {
			    request.getSession().setAttribute(
			            "errorMessage",
			            "First attach the Invoice Details.");
			    dispatcher.forward(request, response);
			    return;
			}
			String itspecinvid=newBeanvalue.getItspecinvid();
			bean.setItspecinvid(itspecinvid);	
						
			newBeanvalue=is.getInvoiceIdDetails(newValue);
			String invid=newBeanvalue.getInvid();
			
			newBeanvalue=is.getProsIdDetails(newValue);
			String prosid=newBeanvalue.getProsid();
			
			bean.setInvid(invid);
			bean.setProsid(prosid);
			
			result =service.createGenItmSpecAssembledMdlImg(bean);//start here
            if (result == null) {
            log.warn(
                    "Generic Item Model Image database record " +
                    "could not be created. " +
                    "acadid={}, depid={}, qureid={}, " +
                    "genitemid={}",
                    acadid,
                    depid,
                    qureid,
                    genitemid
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
                filePart.write(saveFile.getAbsolutePath());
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
                acadid,
                depid,
                qureid,
                genitemid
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