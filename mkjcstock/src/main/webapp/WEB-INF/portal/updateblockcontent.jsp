<%@page import="com.mkjcstock.service.general.sitesettings.block.BlockSettingsService"%>
<%@page import="com.mkjcstock.bean.general.sitesettings.block.BlockSettingsBean"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>

<%
    
String acadIdParam = (String) request.getAttribute("upacaid");
String currentAcayear =  "";
String currentDescription =  "";
String currentStatus = "";
String hiddenAcadId =  "";
    BlockSettingsBean academicYear = null;

    
    if (acadIdParam != null && !acadIdParam.isEmpty()) {
        try {
            String bloid = acadIdParam;
            BlockSettingsService academicYearService = new BlockSettingsService();
            
            List<BlockSettingsBean> ll = academicYearService.getBlockNameDetail(bloid);
            Iterator<BlockSettingsBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				BlockSettingsBean cb = (BlockSettingsBean) itr1.next();
				%>
				<div class="modal-body" id="actualModalFormContent">
			    <input type="hidden" name="depid" id="udepid" value="<%= acadIdParam %>"/>
			    <div class="form-group">
			        <label for="uabbre">Block Name</label>
			        <input type="text" class="form-control" id="uabbre" name="abbre" maxlength="299" title="Enter Block name" required value="<%= cb.getBlockname() %>">
			    </div>
			    
			    <div class="form-group">
			        <label for="ualias">Alias</label>
			        <input type="text" class="form-control" id="ualias" name="ualias" maxlength="299" title="Enter Alias name" required value="<%= cb.getAlias() %>">
			    </div>
			    
			    <div class="form-group">
			        <label for="udescription">Description</label>
			        <textarea class="form-control" rows="3" id="udescription" name="description" maxlength="299" required><%= cb.getDescription() %></textarea>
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
            System.err.println("Error fetching BLOCK PAGE UPDATE: " + e.getMessage());
        }
    }

    
%>

