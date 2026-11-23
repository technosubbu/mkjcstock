<%@page import="com.mkjcstock.service.canteen.CanteenItemTypeService"%>
<%@page import="com.mkjcstock.bean.canteen.ItemBean"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%String acadIdParam = (String) request.getAttribute("upacaid");
String currentAcayear =  "";
String currentDescription =  "";
String currentStatus = "";
String hiddenAcadId =  "";
ItemBean academicYear = null;
if (acadIdParam != null && !acadIdParam.trim().isEmpty()) {
    try {
        ItemBean searchBean = new ItemBean();
        searchBean.setItemid(acadIdParam.trim());
        CanteenItemTypeService service = new CanteenItemTypeService();
        ItemBean cb = service.getCanteenItemNameBasedonIDDetls(searchBean);
        if (cb != null) { %>
				<div class="modal-body" id="actualModalFormContent">
			    <input type="hidden" name="depid" id="udepid" value="<%=acadIdParam%>"/>
			    <div class="form-group">
			        <label for="utypename">Item Name</label>
			        <input type="text" class="form-control" id="utypename" name="utypename" 
			        value="<%=cb.getItemname()%>">
			    </div>
			  	<div class="form-group">
			        <label for="udescription">Description</label>
			        <textarea class="form-control" rows="3" id="udescription" name="udescription" 
			        maxlength="299" required><%=cb.getDescription()%></textarea>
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
    	} catch (Exception e) {
        application.log("Error fetching canteen item by ID", e);
		%>
        <div class="alert alert-danger">Unable to load canteen item.</div>
			<% } } %>