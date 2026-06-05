<%@page import="com.mkjcstock.service.general.sitesettings.roompurpose.RoomPurposeSettingsService"%>
<%@page import="com.mkjcstock.bean.general.sitesettings.room.RoomSettingsBean"%>

<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>

<%
String acadIdParam = (String) request.getAttribute("upacaid");
//System.out.println("id is: "+acadIdParam);
String currentAcayear =  "";
String currentDescription =  "";
String currentStatus = "";
String hiddenAcadId =  "";
RoomSettingsBean academicYear = null;
    
    if (acadIdParam != null && !acadIdParam.isEmpty()) {
        try {
            String rpid = acadIdParam;
            RoomPurposeSettingsService academicYearService = new RoomPurposeSettingsService();
            List<RoomSettingsBean> ll = academicYearService.getRoomPurposeDetail(rpid);
            Iterator<RoomSettingsBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				RoomSettingsBean cb = (RoomSettingsBean) itr1.next();
				%>
				<div class="modal-body" id="actualModalFormContent">
			    <input type="hidden" name="depid" id="udepid" value="<%= acadIdParam %>"/>
			    			 
				<div class="form-group">
			        <label for="uabbre">Room Purpose</label>
			        <input type="text" class="form-control" id="uabbre" name="abbre" 
			        maxlength="299" title="Enter Room Purpose" required value="<%= cb.getRoompurpose()%>">
			    </div>
			    			    
			    <div class="form-group">
			        <label for="udescription">Description</label>
			        <textarea class="form-control" rows="3" id="udescription" name="description" 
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
            System.err.println("Error fetching Floor page update: " + e.getMessage());
        }
    }    
%>

