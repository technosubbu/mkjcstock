<%@page import="com.mkjcstock.service.general.stocksettings.userprofiles.StockUserProfilesService"%>
<%@page import="com.mkjcstock.bean.general.userprofilesettings.StockUserProfileBean"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>

<%
    
String acadIdParam = (String) request.getAttribute("upacaid");
String currentAcayear =  "";
String currentDescription =  "";
String currentStatus = "";
String hiddenAcadId =  "";
    StockUserProfileBean academicYear = null;
  
    if (acadIdParam != null && !acadIdParam.isEmpty()) {
        try {
            String userid = acadIdParam;
            StockUserProfilesService academicYearService = new StockUserProfilesService();
            List<StockUserProfileBean> ll = academicYearService.getStockUsernameDetail(userid);
            Iterator<StockUserProfileBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				StockUserProfileBean cb = (StockUserProfileBean) itr1.next();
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
								
								<img src=${pageContext.request.contextPath}/StockUserImageDelivery?file=<%=cb.getPhoto() %>
                     id=<%=cb.getUserid()%> alt="Photo Not Available" title="Staff Photo" 
                     width="100px" height="100px"> 
								</div>

							</div>
						</div>
			    
			    
			    <div class="form-group">
			        <label for="ustaffname">Staff Name</label>
			        <input type="text" class="form-control" id="ustaffname" name="ustaffname" maxlength="299" 
			        title="Enter Staff name" readonly value="<%= cb.getStaffname() %>">
			    </div>
			    
			    <div class="form-group">
			        <label for="upusername">User Name</label>
			        <input type="text" class="form-control" id="upusername" name="upusername" maxlength="299" 
			        title="Enter Staff name" readonly value="<%= cb.getUsername() %>">
			    </div>
			    
			   <div class="form-group">
  <label for="parentimageadd">Staff Photo</label>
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

