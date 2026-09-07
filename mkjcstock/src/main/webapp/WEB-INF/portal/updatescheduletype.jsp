<%@page import="com.mkjcstock.service.calendar.CalendarService"%>
<%@page import="com.mkjcstock.bean.calendar.CalendarBean"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%
String acadIdParam = (String) request.getAttribute("upacaid");
String currentAcayear =  "";
String currentDescription =  "";
String currentStatus = "";
String hiddenAcadId =  "";
CalendarBean academicYear = null;
  
    if (acadIdParam != null && !acadIdParam.isEmpty()) {
        try {
            String schid = acadIdParam;
            CalendarService invoexpenService = new CalendarService();
            CalendarBean getBean=new CalendarBean();
            getBean.setSchid(schid);
            List<CalendarBean> ll = invoexpenService.getAllScheduleTypeList(getBean);
            Iterator<CalendarBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				CalendarBean cb = (CalendarBean) itr1.next();
				%>
				<div class="modal-body" id="actualModalFormContent">
			    <input type="hidden" name="depid" id="udepid" value="<%= acadIdParam %>"/>
			    
			   		   
			   <div class="form-group">
			        <label for="utypename">Schedule TYPE</label>
			        <input type="text" class="form-control" id="utypename" name="utypename" 
			        value="<%= cb.getTypename()%>">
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

