
<%@page import="com.mkjcstock.service.general.accounts.settings.IncExpenSettngsService"%>
<%@page import="com.mkjcstock.bean.general.accounts.settings.IncomExpendSettingsBean"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>

<%
    
String acadIdParam = (String) request.getAttribute("upacaid");
String currentAcayear =  "";
String currentDescription =  "";
String currentStatus = "";
String hiddenAcadId =  "";
IncomExpendSettingsBean academicYear = null;
  
    if (acadIdParam != null && !acadIdParam.isEmpty()) {
        try {
            String inexid = acadIdParam;
            IncExpenSettngsService invoexpenService = new IncExpenSettngsService();
            IncomExpendSettingsBean getBean=new IncomExpendSettingsBean();
            getBean.setInexid(inexid);
            List<IncomExpendSettingsBean> ll = invoexpenService.getAllAccountTypeList(getBean);
            Iterator<IncomExpendSettingsBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				IncomExpendSettingsBean cb = (IncomExpendSettingsBean) itr1.next();
				%>
				<div class="modal-body" id="actualModalFormContent">
			    <input type="hidden" name="depid" id="udepid" value="<%= acadIdParam %>"/>
			    
			   		   
			   <div class="form-group">
			        <label for="utype">TYPE</label>
			        <input type="text" class="form-control" id="ubusiname" name="ubusiname" readonly 
			        value="<%= cb.getType()%>">
			    </div>
			    
			    <div class="form-group">
			        <label for="ucategory">CATEGORY</label>
			        <input type="text" class="form-control" id="ucategory" name="ucategory" maxlength="290" 
			         required value="<%= cb.getCategory()%>">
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
            System.err.println("Error fetching update Business profile Page: " + e.getMessage());
        }
    }

    
%>

