<%@page import="com.mkjcstock.bean.general.stocksettings.genericitem.GenericItemSettingsBean"%>
<%@page import="com.mkjcstock.service.general.stocksettings.genitem.GenItemSettingsService"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>

<%
    
String acadIdParam = (String) request.getAttribute("upacaid");
String currentAcayear =  "";
String currentDescription =  "";
String currentStatus = "";
String hiddenAcadId =  "";
    GenericItemSettingsBean academicYear = null;
  
    if (acadIdParam != null && !acadIdParam.isEmpty()) {
        try {
            GenItemSettingsService academicYearService = new GenItemSettingsService();
            GenericItemSettingsBean bbean=new GenericItemSettingsBean();
            bbean.setGenitemid(acadIdParam);
            List<GenericItemSettingsBean> ll = academicYearService.getAllGenericNamelist(bbean);
            Iterator<GenericItemSettingsBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				GenericItemSettingsBean cb = (GenericItemSettingsBean) itr1.next();
				%>
				<div class="modal-body" id="actualModalFormContent">
			    <input type="hidden" name="depid" id="undepid" value="<%= acadIdParam %>"/>
			    
			    <div class="ml-2 col-sm-6 form-group">
							<!--   <div id="msg"></div> -->

							<input type="file" name="img[]" class="imgfile" accept="image/*"
								style="visibility: hidden; position: absolute;">
							<div class="input-group my-3">
								<!--       <input type="text" class="form-control" disabled placeholder="Upload File" id="file"> -->
								<div>
								
								<img src=${pageContext.request.contextPath}/GenericItemImageDelivery?file=<%=cb.getPhoto() %>
                     id=<%=cb.getGenitemid()%> alt="Photo Not Available" title="Generic Item Photo" 
                     width="100px" height="100px"> 
								</div>

							</div>
						</div>
			    
			    
			    <div class="form-group">
			        <label for="ungenitemname">Generic Item Name</label>
			        <input type="text" class="form-control" id="ungenitemname" name="ungenitemname" readonly="readonly" 
			        title="Enter Generic Item name" required value="<%= cb.getGenitemname() %>">
			    
			    
			    
			   <div class="form-group">
  <label for="parentimageadd">Photo</label>
  <input type="file" class="form-control" id="parentimageadd"
         name="parentimageadd" accept="image/png, image/jpeg,image/jpg"
         >



  <!-- Preview box -->
  <div class="mt-3 text-center">
    <img id="parentImagePreview" 
         src="/samridhi/assets/img/noimage.png" 
         alt="Item Photo Preview"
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
			</div>
			<%
			
			}
			}
         catch (Exception e) { 
            System.err.println("Error fetching update Stock User Page: " + e.getMessage());
        }
    }

    
%>

