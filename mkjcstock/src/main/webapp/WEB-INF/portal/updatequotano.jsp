<%@page import="com.mkjcstock.bean.quotation.register.QuotationRegisterBean"%>
<%@page import="com.mkjcstock.service.quotation.quotationregister.QuotationRegisterService"%>

<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>

<%
    
String acadIdParam = (String) request.getAttribute("upacaid");
String currentAcayear =  "";
String currentDescription =  "";
String currentStatus = "";
String hiddenAcadId =  "";
QuotationRegisterBean academicYear = null;
  
    if (acadIdParam != null && !acadIdParam.isEmpty()) {
        try {
            String qureid = acadIdParam;
            QuotationRegisterService quoteNoService = new QuotationRegisterService();
            QuotationRegisterBean getBean=new QuotationRegisterBean();
            getBean.setQureid(qureid);
            List<QuotationRegisterBean> ll = quoteNoService.getAllQuotationNumberlist(getBean);
            Iterator<QuotationRegisterBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				QuotationRegisterBean cb = (QuotationRegisterBean) itr1.next();
				%>
				<div class="modal-body" id="actualModalFormContent">
			    <input type="hidden" name="depid" id="udepid" value="<%= acadIdParam %>"/>
			    
			  
			   
			   <div class="form-group">
			        <label for="uacayear">ACADEMIC YEAR</label>
			        <input type="text" class="form-control" id="uacayear" name="uacayear" 
			        readonly value="<%= cb.getAcademicyear()%>">
			    </div>
			    
			    <div class="form-group">
			        <label for="udepartment">DEPARTMENT</label>
			        <input type="text" class="form-control" id="udepartment" name="udepartment" 
			         readonly value="<%= cb.getDepartment()%>">
			    </div>
			    
			   	<div class="form-group">
			        <label for="uroomno">ROOM NUMBER</label>
			        <input type="text" class="form-control" id="uroomno" name="uroomno" 
			         readonly value="<%= cb.getRoomnumber()%>">
			    </div>
			    
			   	 <div class="form-group">
			        <label for="uaddress">PURPOSE OF ROOM</label>
			         <input type="text" class="form-control" id="uaddress" name="uaddress" 
			         readonly value="<%= cb.getRoompurpose()%>">
			    </div>
			    
			   	<div class="form-group">
			        <label for="udatevalue">DATE</label>
			        <input type="text" class="form-control" id="udatevalue" name="udatevalue" 
			        title="Enter Date of quotation submitted" required value="<%= cb.getDatevalue()%>">
			    </div>
			    
			   	<div class="form-group">
			        <label for="uquotenov">QUOTATION NO.</label>
			        <input type="text" class="form-control" id="uquotenov" name="uquotenov"
			         readonly value="<%= cb.getQuotationno()%>">
			    </div>
			    
			   	<div class="form-group">
			        <label for="utotamtv">TOTAL AMOUNT</label>
			        <input type="text" class="form-control user-amount" id="utotamtv" name="utotamtv" 
			        title="Enter Business Contact Person" required value="<%= cb.getTotalamount()%>"
			        style="font-weight: bold; color: #333333; font-size: 22px;" >
			    </div>
			    
			   			   		   
			    <div class="form-group">
			        <label for="udescription">Description</label>
			        <textarea class="form-control" rows="3" id="udescription" name="udescription" 
			        maxlength="299" required><%= cb.getDescription() %></textarea>
			    </div>
			    			    
			    <div class="form-group">
    	<label for="ustatus">Status</label>
    <input type="text" class="form-control" id="ustatus" name="ustatus"
			         readonly value="<%= cb.getStatus()%>">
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

