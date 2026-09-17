<%@page import="com.mkjcstock.service.roomutilization.RoomUtilizationService"%>
<%@page import="com.mkjcstock.bean.general.sitesettings.room.RoomSettingsBean"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%
String acadIdParam = (String) request.getAttribute("upacaid");
String currentAcayear =  "";
String currentDescription =  "";
String currentStatus = "";
String hiddenAcadId =  "";
RoomSettingsBean academicYear = null;
  
    if (acadIdParam != null && !acadIdParam.isEmpty()) {
        try {
            String romutid = acadIdParam;
            RoomUtilizationService invoexpenService = new RoomUtilizationService();
            RoomSettingsBean getBean=new RoomSettingsBean();
            getBean.setRomutid(romutid);
            List<RoomSettingsBean> ll = invoexpenService.getAllRoomUtilizationonQuery(getBean);
            Iterator<RoomSettingsBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				RoomSettingsBean cb = (RoomSettingsBean) itr1.next();
				%>
				<div class="modal-body" id="actualModalFormContent">
			    <input type="hidden" name="udepid" id="udepid" value="<%= acadIdParam %>"/>
			    
			    <div class="form-group">
			        <label for="uacadid">Academic Year</label>
			        <input type="text" class="form-control" id="uacadid" name="uacadid" 
			         value="<%= cb.getAcademicyear()%>" readonly>
			    </div>
			  	 <div class="form-group">
			        <label for="ublock">Block Name</label>
			        <input type="text" class="form-control" id="ublock" name="ublock" 
			         value="<%= cb.getBlockname()%>" readonly>
			    </div>
			    <div class="form-group">
			        <label for="ufloor">Floor Name</label>
			        <input type="text" class="form-control" id="ufloor" name="ufloor" 
			         value="<%= cb.getFloorname()%>" readonly>
			    </div>
			  	 <div class="form-group">
			        <label for="uromno">Room Number</label>
			        <input type="text" class="form-control" id="uromno" name="uromno" 
			         value="<%= cb.getRoomnumber()%>" readonly>
			    </div>
			   	<div class="form-group">
			        <label for="urompur">Room Purpose</label>
			        <input type="text" class="form-control" id="urompur" name="urompur" 
			         value="<%= cb.getRoompurpose()%>" readonly>
			    </div>
			  	<div class="form-group">
			        <label for="uromuti">Room Utilization</label>
			        <input type="text" class="form-control" id="uromuti" name="uromuti" 
			         value="<%= cb.getRomutili()%>">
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
            System.err.println("Error fetching update Page: " + e.getMessage());
        }
    }
%>