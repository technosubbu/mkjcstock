<%@page import="com.mkjcstock.service.general.stocksettings.userprofiles.StockUserProfilesService"%>
<%@page import="com.mkjcstock.bean.general.userprofilesettings.StockUserProfileBean"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>

<%
    
String acadIdParam = (String) request.getAttribute("upacaid");
String currentAcayear =  "";
String currentDescription =  "";
String currentStatus = "";
String hiddenAcadId =  "";
    StockUserProfileBean academicYear = null;
  
    if (acadIdParam != null && !acadIdParam.isEmpty()) {
        try {
            String userid = acadIdParam;
            StockUserProfilesService academicYearService = new StockUserProfilesService();
            List<StockUserProfileBean> ll = academicYearService.getStockUsernameDetail(userid);
            Iterator<StockUserProfileBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				StockUserProfileBean cb = (StockUserProfileBean) itr1.next();
				%>
				<div class="modal-body" id="actualModalFormContent">
			    <input type="hidden" name="depid" id="udepid" value="<%= acadIdParam %>"/>
			    
			    <div class="ml-2 col-sm-6 form-group">
							<!--   <div id="msg"></div> -->

							<input type="file" name="img[]" class="imgfile" accept="image/*"
								style="visibility: hidden; position: absolute;">
							<div class="input-group my-3">
								<!--       <input type="text" class="form-control" disabled placeholder="Upload File" id="file"> -->
								<div>
								
								<img src=${pageContext.request.contextPath}/StockUserImageDelivery?file=<%=cb.getPhoto() %>
                     id=<%=cb.getUserid()%> alt="Photo Not Available" title="Staff Photo" 
                     width="100px" height="100px"> 
								</div>

							</div>
						</div>
			    
			    
			    <div class="form-group">
			        <label for="ustaffname">Staff Name</label>
			        <input type="text" class="form-control" id="ustaffname" name="ustaffname" maxlength="299" 
			        title="Enter Staff name" required value="<%= cb.getStaffname() %>">
			    </div>
			    
			    <div class="form-group">
			        <label for="uuserEmail">Email ID:</label>
			        <input type="email" class="form-control email-validate" id="uuserEmail" name="uuserEmail" 
			        maxlength="299" title="Enter Email id." value="<%= cb.getEmailid() %>">
			          <small class="errorMessage text-danger" style="display:none;"></small>
			    </div>
			    
			    <div class="form-group">
			        <label for="uusername">User Name:</label>
			        <input type="text" class="form-control" id="uusername" name="uusername" 
			        maxlength="299" title="Enter stock user name" readonly value="<%= cb.getUsername()%>">
			    </div>
			    
			    <div class="form-group">
			        <label for="upassword">Password:</label>
			        <input type="text" class="form-control" id="upassword" name="upassword" 
			        maxlength="299" title="Enter staff user's password" readonly value="<%= cb.getPassword()%>">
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
            System.err.println("Error fetching update Stock User Page: " + e.getMessage());
        }
    }

    
%>

