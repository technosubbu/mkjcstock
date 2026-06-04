
<%@page import="com.mkjcstock.bean.general.sitesettings.floor.FloorSettingsBean"%>
<%@page import="com.mkjcstock.service.general.sitesettings.floor.FloorSettingsService"%>
<%@page import="com.mkjcstock.service.general.sitesettings.block.BlockSettingsService"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>

<%
String acadIdParam = (String) request.getAttribute("upacaid");
System.out.println("id is: "+acadIdParam);
String currentAcayear =  "";
String currentDescription =  "";
String currentStatus = "";
String hiddenAcadId =  "";
FloorSettingsBean academicYear = null;
    
    if (acadIdParam != null && !acadIdParam.isEmpty()) {
        try {
            String bloid = acadIdParam;
            FloorSettingsService academicYearService = new FloorSettingsService();
            List<FloorSettingsBean> ll = academicYearService.getFloorNameDetail(bloid);
            System.out.println("List size = " + ll.size());
            Iterator<FloorSettingsBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				FloorSettingsBean cb = (FloorSettingsBean) itr1.next();
				%>
				<div class="modal-body" id="actualModalFormContent">
			    <input type="hidden" name="depid" id="udepid" value="<%= acadIdParam %>"/>
			    
			    <div class="form-group">
    			<label for="uvillageDisplay">Block</label>
    			<div id="villageContainer">
        <!-- Display input field - initially visible -->
        		<input type="text"
               class="form-control village-display"
               id="uvillageDisplay"
               name="uvillageDisplay"
               value="<%= cb.getBlockname() %>"
               readonly
               title="Click to change village">

        <!-- Select dropdown - initially hidden and empty except for "Select Any One" -->
        <select class="form-control village-edit"
                id="selectVillageDropdown"
                name="village"
                style="display: none;">
            <option value="">Select Any One</option>
            <!-- Options will be populated dynamically by jQuery via AJAX -->
        </select>

        <!-- Hidden input to hold the actual selected village ID for form submission -->
        <input type="hidden" id="villageIdHidden" name="villid" value="<%= cb.getBloid() %>">
        <!-- Hidden input to store the original village name, useful for reverting changes -->
        <input type="hidden" id="originalVillageName" value="<%= cb.getBlockname() %>">

        <!-- Loading indicator (optional) -->
        <div id="villageLoadingIndicator" style="display: none; margin-top: 5px; color: #666;">Loading Blocks...</div>
    </div>
</div>
		<div class="form-group">
			        <label for="uabbre">Floor Name</label>
			        <input type="text" class="form-control" id="uabbre" name="abbre" 
			        maxlength="299" title="Enter Block name" required value="<%= cb.getFloorname() %>">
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
            System.err.println("Error fetching Floor page update: " + e.getMessage());
        }
    }    
%>

