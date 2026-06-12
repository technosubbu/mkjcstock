
<%@page import="com.mkjcstock.service.general.stocksettings.departments.DepartmentSettingsService"%>
<%@page import="com.mkjcstock.bean.general.stocksettings.departments.DepartmentSettingsBean"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>

<%
    
String acadIdParam = (String) request.getAttribute("upacaid");
String currentAcayear =  "";
String currentDescription =  "";
String currentStatus = "";
String hiddenAcadId =  "";
    DepartmentSettingsBean academicYear = null;
  
    if (acadIdParam != null && !acadIdParam.isEmpty()) {
        try {
            String depid = acadIdParam;
            DepartmentSettingsService academicYearService = new DepartmentSettingsService();
            
            List<DepartmentSettingsBean> ll = academicYearService.getDepartmentNameDetail(depid);
            Iterator<DepartmentSettingsBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				DepartmentSettingsBean cb = (DepartmentSettingsBean) itr1.next();
				%>
				<div class="modal-body" id="actualModalFormContent">
			    <input type="hidden" name="depid" id="udepid" value="<%= acadIdParam %>"/>
			    <div class="form-group">
			        <label for="uabbre">Department Name</label>
			        <input type="text" class="form-control" id="uabbre" name="abbre" maxlength="299" 
			        title="Enter Block name" required value="<%= cb.getDepartmentname() %>">
			    </div>
			    
			    <div class="form-group">
			        <label for="udepcode">Dep. Code</label>
			        <input type="text" class="form-control" id="udepcode" name="udepcode" 
			        maxlength="299" title="Enter Dep. code" readonly value="<%= cb.getDepcode() %>">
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
            System.err.println("Error fetching BLOCK PAGE UPDATE: " + e.getMessage());
        }
    }

    
%>

