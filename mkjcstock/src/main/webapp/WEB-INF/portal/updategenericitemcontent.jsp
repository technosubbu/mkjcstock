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
            String genitemid = acadIdParam;
            GenItemSettingsService academicYearService = new GenItemSettingsService();
            GenericItemSettingsBean getBean=new GenericItemSettingsBean();
            getBean.setGenitemid(genitemid);
            List<GenericItemSettingsBean> ll = academicYearService.getAllGenericNamelist(getBean);
            Iterator<GenericItemSettingsBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				GenericItemSettingsBean cb = (GenericItemSettingsBean) itr1.next();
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
								
								<img src=${pageContext.request.contextPath}/GenericItemImageDelivery?file=<%=cb.getPhoto() %>
                     id=<%=cb.getGenitemid()%> alt="Photo Not Available" title="Generic Item Photo" 
                     width="150px" height="100px"> 
								</div>

							</div>
						</div>
			    			    
			    <div class="form-group">
			        <label for="ugenitemname">Generic Item Name</label>
			        <input type="text" class="form-control" id="ugenitemname" name="ugenitemname" maxlength="299" 
			        title="Enter Generic Item name" required value="<%= cb.getGenitemname() %>">
			    </div>
			   		   
			    <div class="form-group">
			        <label for="udescription">Description</label>
			        <textarea class="form-control" rows="3" id="udescription" name="udescription" 
			        maxlength="299" required><%= cb.getDescription() %></textarea>
			    </div>
			    			    
			    <div class="form-group">
    <label for="statusField">Status</label>
    <div id="statusContainer">
        <input type="text" class="form-control status-display" id="statusField" name="status"
               value="<%= cb.getStatus() %>" readonly title="Click to change status">

        <select class="form-control status-edit" id="selectStatusDropdown" name="selectedStatus" style="display: none;">
            <option value="">Select Any One</option>
            <option value="active">Active</option>
            <option value="inactive">In-active</option>
        </select>
        <input type="hidden" id="originalStatusValue" value="<%= cb.getStatus() %>">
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

