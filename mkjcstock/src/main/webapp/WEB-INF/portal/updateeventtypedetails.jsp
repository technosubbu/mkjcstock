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
            getBean.setEventid(schid);
            List<CalendarBean> ll = invoexpenService.getAllEventsDetailsBasedonQuery(getBean);
            Iterator<CalendarBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				CalendarBean cb = (CalendarBean) itr1.next();
				%>
				<div class="modal-body" id="actualModalFormContent">
			    <input type="hidden" name="depid" id="udepid" value="<%= acadIdParam %>"/>
			    
			   		   
			   <div class="form-group">
			        <label for="utypename">Schedule TYPE</label>
			        <input type="text" class="form-control" id="utypename" name="utypename" 
			         readonly value="<%= cb.getTypename()%>">
			    </div>
			  	 <div class="form-group">
			        <label for="utitle">Title</label>
			        <input type="text" class="form-control" id="utitle" name="utitle" 
			         value="<%= cb.getTitle()%>">
			    </div>
			  	 <div class="form-group">
			        <label for="uplace">Place</label>
			        <input type="text" class="form-control" id="uplace" name="uplace" 
			         value="<%= cb.getPlace()%>">
			    </div>
			  	 <div class="form-group">
			        <label for="utargetaudi">Target Audience</label>
			        <input type="text" class="form-control" id="utargetaudi" name="utargetaudi" 
			         value="<%= cb.getTargetaudi()%>">
			    </div>
			  	 <div class="form-group">
			        <label for="ustartdate">Start Date</label>
			        <input type="date" class="form-control" id="ustartdate" name="ustartdate" 
			          value="<%= cb.getStartdate()%>">
			    </div>
			  	 <div class="form-group">
			        <label for="uenddate">End Date</label>
			        <input type="date" class="form-control" id="uenddate" name="uenddate" 
			          value="<%= cb.getEnddate()%>">
			    </div>
			  	 <div class="form-group">
			        <label for="ustarttime">Start Time</label>
			        <input type="time" class="form-control" id="ustarttime" name="ustarttime" step="2"
			          value="<%= cb.getStarttime()%>">
			    </div>
			  	 <div class="form-group">
			        <label for="uendtime">End Time</label>
			        <input type="time" class="form-control" id="uendtime" name="uendtime" 
			          value="<%= cb.getEndtime()%>">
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

