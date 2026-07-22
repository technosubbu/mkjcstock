<%@page import="com.mkjcstock.bean.invoice.InvoiceBean"%>
<%@page import="com.mkjcstock.service.invoice.InvoiceService"%>

<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; 
charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>

<%
String acadIdParam = (String) request.getAttribute("upacaid");
String currentAcayear =  "";
String currentDescription =  "";
String currentStatus = "";
String hiddenAcadId =  "";
InvoiceBean academicYear = null;
  
    if (acadIdParam != null && !acadIdParam.isEmpty()) {
        try {
            String invfaid = acadIdParam;
            InvoiceService quoateService = new InvoiceService();
            InvoiceBean bean=new InvoiceBean();
            bean.setInvfaid(invfaid);
            List<InvoiceBean> ll = quoateService.getInvoiceFileDetilwithDescription(bean);
            Iterator<InvoiceBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				InvoiceBean cb = (InvoiceBean) itr1.next();
				%>
				
				<div class="modal-body" id="actualModalFormContent">
			    <input type="hidden" name="depid" id="udepid" value="<%= acadIdParam %>"/>
			    
			    <div class="row">	
			    <div class="col-6">
			     <div class="form-group">
			        <label for="invno">MKJC Invoice No.</label>
			        <input type="text" class="form-control"
			        readonly value="<%= cb.getInvoiceno() %>">
			    </div>
			    </div>
			    <div class="col-6">
			     <div class="form-group">
			        <label for="acayer">Academic Year</label>
			        <input type="text" class="form-control"
			        readonly value="<%= cb.getAcademicyear() %>">
			    </div>
			    </div>
			    </div>
			    
			    <div class="row">	
			    <div class="col-6">
			     <div class="form-group">
			        <label for="depnam">Department Name</label>
			        <input type="text" class="form-control"
			        readonly value="<%= cb.getDepartmenttype() %>">
			    </div>
			    </div>
			   <div class="col-6">
			   <div class="form-group">
			        <label for="depcod">Department Code</label>
			        <input type="text" class="form-control"
			        readonly value="<%= cb.getDepcode() %>">
			    </div>
			    </div>
			    </div>
			    
			     <div class="row">	
			     <div class="col-6">
			     <div class="form-group">
			        <img src="VendorPrfylImgDelivery?file=<%= cb.getBuilogo() %>"
					 class="business-logo"
					alt="business-logo" style="width:120px;height:120px;">
			     </div>
			     </div>
			   <div class="col-6">
			   <div class="form-group">
			        <label for="uvdrname">Quotation Number</label>
			        <input type="text" class="form-control"
			        readonly value="<%= cb.getQuotationno()%>">
			    </div>
			    </div>
			    </div>
			    
			    <div class="form-group">
							<label for="qattach1">UPLOAD DOCUMENT (PDF Only)<span>**</span></label>
							<div class="input-group">
								<!-- accept=".pdf" filters out non-PDF files in the file explorer window -->
								<input type="file" class="form-control pdf-only-input"
									id="qattach1" name="qattach1" accept=".pdf" required>
							</div>
							<!-- Error message container -->
							<div class="pdf-error-msg"
								style="color: red; font-size: 14px; font-weight: bold; margin-top: 5px; display: none;">
								Invalid file type! Please select a PDF file only.</div>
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

