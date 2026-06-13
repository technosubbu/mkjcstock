<%@page import="com.mkjcstock.bean.general.assigndepartmenttouser.AssignUsertoDeptBean"%>
<%@page import="com.mkjcstock.service.general.stocksettings.assignstafdept.AssignStaffintoDeptService"%>

<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>

<%
String acadIdParam = (String) request.getAttribute("upacaid");
String currentAcayear =  "";
String currentDescription =  "";
String currentStatus = "";
String hiddenAcadId =  "";
AssignUsertoDeptBean academicYear = null;
    
    if (acadIdParam != null && !acadIdParam.isEmpty()) {
        try {
            String asusdeid = acadIdParam;
            AssignStaffintoDeptService academicYearService = new AssignStaffintoDeptService();
            AssignUsertoDeptBean beanvalue=new AssignUsertoDeptBean();
            beanvalue.setAsusdeid(asusdeid);
            List<AssignUsertoDeptBean> ll = academicYearService.getAllAssignStockUserintoDepartment(beanvalue);
            
            Iterator<AssignUsertoDeptBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				AssignUsertoDeptBean cb = (AssignUsertoDeptBean) itr1.next();
				%>
				<div class="modal-body" id="actualModalFormContent">
			    <input type="hidden" name="depid" id="udepid" value="<%= acadIdParam %>"/>
			    
			    <div class="form-group">
			        <label for="udepname">Department Name</label>
			        <input type="text" class="form-control" id="udepname" name="udepname" 
			       title="Enter Department name" readonly value="<%= cb.getDepartmentname() %>">
			    </div>
			    			    
			    <div class="form-group">
    			<label for="uvillageDisplay">Staff Name</label>
    			<div id="villageContainer">
        <!-- Display input field - initially visible -->
        		<input type="text"
               class="form-control village-display"
               id="uvillageDisplay"
               name="uvillageDisplay"
               value="<%= cb.getStaffname() %>"
               readonly
               title="Click to change village">

        <!-- Select dropdown - initially hidden and empty except for "Select Any One" -->
        <select class="form-control village-edit getstafusrphoto"
                id="selectVillageDropdown"
                name="village"
                style="display: none;">
            <option value="">Select Any One</option>
            <!-- Options will be populated dynamically by jQuery via AJAX -->
        </select>

        <!-- Hidden input to hold the actual selected village ID for form submission -->
        <input type="hidden" id="villageIdHidden" name="villid" value="<%= cb.getUserid() %>">
        <!-- Hidden input to store the original village name, useful for reverting changes -->
        <input type="hidden" id="originalVillageName" value="<%= cb.getStaffname() %>">

        <!-- Loading indicator (optional) -->
        <div id="villageLoadingIndicator" style="display: none; margin-top: 5px; color: #666;">Loading Users List...</div>
    </div>
</div>
		<div class="row">
                     <div class="col-6">
                      
    				<div class="card">
        <div class="card-header">
            Staff Photo
        </div>
        <div class="card-body">
            <div id="photoget2">
                				
                <img src=${pageContext.request.contextPath}/StockUserImageDelivery?file=<%=cb.getPhoto() %> 
                alt="Staff Photo" title="Staff Photo" 
                     width="100px" height="100px"> 
                	
            	</div>
        			</div>
    					</div>
							</div>
							<div class="col-6">
                      <div class="form-group">
                      <label for="descriptionvalue">DESCRIPTION <span>**</span></label>
                      <textarea class="form-control" rows="8" id="descriptionvalue" name="descriptionvalue" maxlength="299" 
                      title="Enter stock user assigning description" required><%= cb.getDescription() %></textarea>
                      </div>
							</div>
							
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

