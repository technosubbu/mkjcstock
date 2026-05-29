

<%@page import="com.mkjcstock.service.general.academicyear.AcademicYearService"%>
<%@page import="com.mkjcstock.bean.general.academicyear.AcademicYearBean"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>

<%
    
String acadIdParam = (String) request.getAttribute("upacaid");
String currentAcayear =  "";
String currentDescription =  "";
String currentStatus = "";
String hiddenAcadId =  "";
    AcademicYearBean academicYear = null;

    
    if (acadIdParam != null && !acadIdParam.isEmpty()) {
        try {
            String acadId = acadIdParam;
            AcademicYearService academicYearService = new AcademicYearService();
            
            List<AcademicYearBean> ll = academicYearService.getAcademicYearDetail(acadId);
            Iterator<AcademicYearBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				AcademicYearBean cb = (AcademicYearBean) itr1.next();
				%>
				<div class="modal-body" id="actualModalFormContent">
			    <input type="hidden" name="depid" id="udepid" value="<%= acadIdParam %>"/>
			    <div class="form-group">
			        <label for="uabbre">Academic Year</label>
			        <input type="text" class="form-control" id="uabbre" name="abbre" maxlength="50" title="Enter Academic year name" required value="<%= cb.getAcademicyear() %>">
			    </div>
			    <div class="form-group">
			        <label for="udescription">Description</label>
			        <textarea class="form-control" rows="3" id="udescription" name="description" maxlength="29" required><%= cb.getDescription() %></textarea>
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
            System.err.println("Error fetching academic year: " + e.getMessage());
        }
    }

    
%>

