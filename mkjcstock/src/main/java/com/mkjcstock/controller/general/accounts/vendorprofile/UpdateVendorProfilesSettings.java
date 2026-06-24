package com.mkjcstock.controller.general.accounts.vendorprofile;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.accounts.vendorprofile.VendorProfileBean;
import com.mkjcstock.service.general.accounts.vendorprofile.VendorProfileService;

@WebServlet("/UpdateVendorProfilesSettings")
public class UpdateVendorProfilesSettings extends HttpServlet {
    private static final long serialVersionUID = 1L;

    final static Logger log = LogManager.getLogger(UpdateVendorProfilesSettings.class);

    public UpdateVendorProfilesSettings() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) {

    	VendorProfileService vendorProfileService = new VendorProfileService();
		VendorProfileBean vendorProfileBean = new VendorProfileBean();
		
    	String jspPath = "/WEB-INF/portal/vendorprofilesettings.jsp";
    	RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
    	
    	try{
    		
        String vdrid = request.getParameter("vdrid");
        String businesname = request.getParameter("businesname");
        String pancard = request.getParameter("pancard");
        String ownername = request.getParameter("ownername");
        String address = request.getParameter("address");
        String gstno = request.getParameter("gstno");
        String contactno = request.getParameter("contactno");
        String conpername = request.getParameter("conpername");
        String contactpercontact = request.getParameter("contactpercontact");
        String emailid = request.getParameter("emailid");
        String udescription = request.getParameter("udescription");
        String status = request.getParameter("usta1");

        vendorProfileBean.setVdrid(vdrid);
        vendorProfileBean.setBusinessname(businesname);
        vendorProfileBean.setPancard(pancard);
        vendorProfileBean.setOwnername(ownername);
        vendorProfileBean.setAddress(address);
        vendorProfileBean.setGstno(gstno);
        vendorProfileBean.setContactno(contactno);
        vendorProfileBean.setContactperson(conpername);
        vendorProfileBean.setContactPersonContactno(contactpercontact);
        vendorProfileBean.setEmailid(emailid);
        vendorProfileBean.setDescription(udescription);
        vendorProfileBean.setStatus(status);
        
        boolean updateSuccess= vendorProfileService.updateBusinessName(vendorProfileBean);

        if (updateSuccess) {
            log.info("Controller: Business Name details for '" + vendorProfileBean.getVdrid() + "' updated successfully.");
            request.getSession().setAttribute("successMessage", "Business Name details "
            		+ "for " + vendorProfileBean.getBusinessname()+ " (ID: " + vendorProfileBean.getVdrid() + ") updated successfully!");
        } else {
            
            log.warn("Controller: Business Name details for userid '" + vendorProfileBean.getVdrid() + "' could not be "
            		+ "updated due to an unknown reason (service returned false).");
            request.getSession().setAttribute("errorMessage", "Failed to update Business Name details "
            		+ "for " + vendorProfileBean.getBusinessname() + ". Please try again.");
        }
            dispatcher.forward(request, response);
                               
            } catch (Exception e) {
               
                log.error("Controller: An unexpected error occurred while processing class "
                		+ "name update: " + vendorProfileBean.getVdrid(), e);
                request.getSession().setAttribute("errorMessage", "An unexpected system error "
                		+ "occurred. Please contact support.");
                try {
                	try {
						dispatcher.forward(request, response);
					} catch (ServletException e1) {
					log.error(e1.getMessage());
					}
    			} catch (IOException e1) {
    				
    				log.error(e1.getMessage());
    			}
            }
        }
    }