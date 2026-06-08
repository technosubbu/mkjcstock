

<%@page import="com.mkjcstock.service.general.sitesettings.cabin.CabinSettingsService"%>
<%@page import="com.mkjcstock.bean.general.sitesettings.cabin.CabinSettingsBean"%>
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
CabinSettingsBean academicYear = null;
    
    if (acadIdParam != null && !acadIdParam.isEmpty()) {
        try {
            String cabid = acadIdParam;
            CabinSettingsService academicYearService = new CabinSettingsService();
            List<CabinSettingsBean> ll = academicYearService.getCabinnameDetail(cabid);
            Iterator<CabinSettingsBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				CabinSettingsBean cb = (CabinSettingsBean) itr1.next();
				%>
				<div class="modal-body" id="actualModalFormContent">
			    <input type="hidden" name="depid" id="udepid" value="<%= acadIdParam %>"/>
			    	
			    <div class="form-group">
			        <label for="ublock">Block</label>
			        <input type="text" class="form-control" id="ublock" name="ublock" 
			        readonly="readonly" value="<%= cb.getBlockname()%>">
			    </div>	
			    	
			    	<div class="form-group">
			        <label for="ufloor">Floor</label>
			        <input type="text" class="form-control" id="ufloor" name="ufloor" 
			        readonly="readonly" value="<%= cb.getFloorname()%>">
			    </div>	
			    			 
				<div class="form-group">
			        <label for="urompurpose">Room Purpose</label>
			        <input type="text" class="form-control" id="urompurpose" name="urompurpose" 
			        maxlength="299" title="Enter Room Purpose" readonly="readonly" 
			        value="<%= cb.getRoompurpose()%>">
			    </div>
			    <div class="form-group">
			        <label for="uroom">Room</label>
			        <input type="text" class="form-control" id="uroom" name="uroom" 
			        readonly="readonly" value="<%= cb.getRoomnumber()%>">
			    </div>	
			    
			    <div class="form-group">
			        <label for="ucabin">Cabin</label>
			        <input type="text" class="form-control" id="ucabin" name="ucabin" 
			        required maxlength="198" value="<%= cb.getCabinname()%>">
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

