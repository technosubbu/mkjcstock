<%@page import="com.mkjcstock.service.general.sitesettings.room.RoomSettingsService"%>
<%@page import="com.mkjcstock.bean.general.sitesettings.room.RoomSettingsBean"%>

<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>

<%
String acadIdParam = (String) request.getAttribute("upacaid");
System.out.println("Id is: "+acadIdParam);
String currentAcayear =  "";
String currentDescription =  "";
String currentStatus = "";
String hiddenAcadId =  "";
RoomSettingsBean academicYear = null;
    
    if (acadIdParam != null && !acadIdParam.isEmpty()) {
        try {
            String roomid = acadIdParam;
            RoomSettingsService academicYearService = new RoomSettingsService();
            RoomSettingsBean bbean=new RoomSettingsBean();
            bbean.setRomid(roomid);
            List<RoomSettingsBean> ll = academicYearService.getRoomNumberList(bbean);
            Iterator<RoomSettingsBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				RoomSettingsBean cb = (RoomSettingsBean) itr1.next();
				%>
				<div class="modal-body" id="actualModalFormContent">
				
			    <input type="hidden" name="depid" id="udepid" value="<%= acadIdParam %>"/>
			    		
			    <div class="form-group">
			        <label for="ublock">Blocks</label>
			        <input type="text" class="form-control" id="ublock" name="ublock" 
			        maxlength="299" title="Enter Blocks" required readonly value="<%= cb.getBlockname()%>">
			    </div>
			    
			    <div class="form-group">
			        <label for="ufloor">Floor</label>
			        <input type="text" class="form-control" id="ufloor" name="ufloor" 
			        maxlength="299" title="Enter Floor" required readonly value="<%= cb.getFloorname()%>">
			    </div>		
			    			 
				<div class="form-group">
			        <label for="urompur">Room Purpose</label>
			        <input type="text" class="form-control" id="urompur" name="urompur" 
			        maxlength="299" title="Enter Room Purpose" required readonly value="<%= cb.getRoompurpose()%>">
			    </div>
			    			
			    <div class="form-group">
			        <label for="uromnumr">Room Number</label>
			        <input type="text" class="form-control" id="uromnumr" name="uromnumr" 
			        maxlength="299" title="Enter Room Number" required readonly value="<%= cb.getRoomnumber()%>">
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
            System.err.println("Error fetching Room Number update: " + e.getMessage());
        }
    }    
%>

