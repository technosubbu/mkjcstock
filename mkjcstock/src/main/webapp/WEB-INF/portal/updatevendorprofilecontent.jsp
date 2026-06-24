<%@page import="com.mkjcstock.service.general.accounts.vendorprofile.VendorProfileService"%>
<%@page import="com.mkjcstock.bean.general.accounts.vendorprofile.VendorProfileBean"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>

<%
    
String acadIdParam = (String) request.getAttribute("upacaid");
String currentAcayear =  "";
String currentDescription =  "";
String currentStatus = "";
String hiddenAcadId =  "";
VendorProfileBean academicYear = null;
  
    if (acadIdParam != null && !acadIdParam.isEmpty()) {
        try {
            String getvdrid = acadIdParam;
            VendorProfileService vendorService = new VendorProfileService();
            VendorProfileBean getBean=new VendorProfileBean();
            getBean.setVdrid(getvdrid);
            List<VendorProfileBean> ll = vendorService.getFilterBasedBusinessNameList(getBean);
            Iterator<VendorProfileBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				VendorProfileBean cb = (VendorProfileBean) itr1.next();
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
								
								<img src=${pageContext.request.contextPath}/VendorPrfylImgDelivery?file=<%=cb.getBuilogo() %>
                     id=<%=cb.getVdrid()%> alt="Photo Not Available" title="Staff Photo" 
                     width="100px" height="100px"> 
								</div>

							</div>
						</div>
			   
			   <div class="form-group">
			        <label for="ubusiname">Business Name</label>
			        <input type="text" class="form-control" id="ubusiname" name="ubusiname" maxlength="299" 
			        title="Enter Business name" required value="<%= cb.getBusinessname()%>">
			    </div>
			    
			    <div class="form-group">
			        <label for="upancard">PAN CARD</label>
			        <input type="text" class="form-control" id="upancard" name="upancard" maxlength="10" 
			        title="Enter Business Pan Card" required value="<%= cb.getPancard()%>">
			    </div>
			    
			   	<div class="form-group">
			        <label for="uownername">OWNER NAME</label>
			        <input type="text" class="form-control" id="uownername" name="uownername" maxlength="299" 
			        title="Enter Business owner name" required value="<%= cb.getOwnername()%>">
			    </div>
			    
			   	 <div class="form-group">
			        <label for="uaddress">ADDRESS</label>
			        <textarea class="form-control" rows="3" id="uaddress" name="uaddress" 
			        maxlength="299" required><%= cb.getAddress() %></textarea>
			    </div>
			    
			   	<div class="form-group">
			        <label for="ugstno">GST NO.</label>
			        <input type="text" class="form-control" id="ugstno" name="ugstno" maxlength="299" 
			        title="Enter Business's GST No." required value="<%= cb.getGstno()%>">
			    </div>
			    
			   	<div class="form-group">
			        <label for="ucontactno">CONTACT NO.</label>
			        <input type="text" class="form-control" id="ucontactno" name="ucontactno" maxlength="299" 
			        title="Enter Business Contact No" required value="<%= cb.getContactno()%>">
			    </div>
			    
			   	<div class="form-group">
			        <label for="ucontactperson">CONTACT PERSON</label>
			        <input type="text" class="form-control" id="ucontactperson" name="ucontactperson" maxlength="299" 
			        title="Enter Business Contact Person" required value="<%= cb.getContactperson()%>">
			    </div>
			    
			   	<div class="form-group">
			        <label for="ucontperconno">CONTACT PERSON'S CONTACT NO.</label>
			        <input type="text" class="form-control" id="ucontperconno" name="ucontperconno" maxlength="299" 
			        title="Enter Business Contact person's Contact No." required value="<%= cb.getContactPersonContactno()%>">
			    </div>
			    
			   	<div class="form-group">
			        <label for="uemailid">EMAIL ID.</label>
			        <input type="text" class="form-control" id="uemailid" name="uemailid" maxlength="299" 
			        title="Enter Business Email Id." required value="<%= cb.getEmailid()%>">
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

