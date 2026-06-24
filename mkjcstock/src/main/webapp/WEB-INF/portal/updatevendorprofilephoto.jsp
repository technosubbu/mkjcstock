<%@page import="com.mkjcstock.bean.general.accounts.vendorprofile.VendorProfileBean"%>
<%@page import="com.mkjcstock.service.general.accounts.vendorprofile.VendorProfileService"%>

<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>

<%
    
String acadIdParam = (String) request.getAttribute("upacaid");
String currentAcayear =  "";
String currentDescription =  "";
String currentStatus = "";
String hiddenAcadId =  "";
VendorProfileBean academicYear = null;
  
    if (acadIdParam != null && !acadIdParam.isEmpty()) {
        try {
            String userid = acadIdParam;
            VendorProfileService academicYearService = new VendorProfileService();
            
            VendorProfileBean bean=new VendorProfileBean();
            bean.setVdrid(userid);
            List<VendorProfileBean> ll = academicYearService.getFilterBasedBusinessNameList(bean);
            Iterator<VendorProfileBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				VendorProfileBean cb = (VendorProfileBean) itr1.next();
				%>
				<div class="modal-body" id="actualModalFormContent">
			    <input type="hidden" name="depid" id="udepid" value="<%= acadIdParam %>"/>
			    
			    <div class="ml-2 col-sm-6 form-group">
							<!--   <div id="msg"></div> -->

							<input type="file" name="img[]" class="imgfile" accept="image/*"
								style="visibility: hidden; position: absolute;">
							<div class="input-group my-3">
								<!--       <input type="text" class="form-control" disabled placeholder="Upload File" id="file"> -->
								<div>
								
								<img src=${pageContext.request.contextPath}/VendorPrfylImgDelivery?file=<%=cb.getBuilogo() %>
                     id=<%=cb.getVdrid()%> alt="Photo Not Available" title="Business Logo" 
                     width="100px" height="100px"> 
								</div>

							</div>
						</div>
			    
			    
			    <div class="form-group">
			        <label for="ustaffname">Business Name</label>
			        <input type="text" class="form-control"
			        readonly value="<%= cb.getBusinessname() %>">
			    </div>
			    
			    <div class="form-group">
			        <label for="upusername">Contact No.</label>
			        <input type="text" class="form-control" readonly value="<%= cb.getContactno()%>">
			    </div>
			    
			    <input type="hidden" class="form-control" id="hpanid" name="hpanid"
			        readonly value="<%= cb.getPancard() %>">
			    
			   <div class="form-group">
  <label for="parentimageadd">Business Logo</label>
  <input type="file" class="form-control" id="parentimageadd"
         name="parentimageadd" accept="image/png, image/jpeg,image/jpg"
         >



  <!-- Preview box -->
  <div class="mt-3 text-center">
    <img id="parentImagePreview" 
         src="/samridhi/assets/img/noimage.png" 
         alt="Staff Photo Preview"
         class="img-thumbnail"
         style="width:150px; height:220px; object-fit:cover;">
    
    <!-- Remove button -->
    <button type="button" id="removeParentImage" 
            class="btn btn-danger btn-sm mt-2">
      <i class="fas fa-times"></i> Remove Photo
    </button>
  </div>
</div>
			    			    
			   
			</div>
			<%
			
			}
			}
         catch (Exception e) { 
            System.err.println("Error fetching update Stock User Page: " + e.getMessage());
        }
    }

    
%>

