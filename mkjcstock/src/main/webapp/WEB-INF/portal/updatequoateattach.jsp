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
            QuotationRegisterService quoateService = new QuotationRegisterService();
            
            QuotationRegisterBean bean=new QuotationRegisterBean();
            bean.setQureid(qureid);
            List<QuotationRegisterBean> ll = quoateService.getAllQuotationNumberlist(bean);
            Iterator<QuotationRegisterBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				QuotationRegisterBean cb = (QuotationRegisterBean) itr1.next();
				%>
				
				<div class="modal-body" id="actualModalFormContent">
			    <input type="hidden" name="depid" id="udepid" value="<%= acadIdParam %>"/>
			    
			     <div class="form-group">
			        <label for="udatevalue">Date</label>
			        <input type="text" class="form-control"
			        readonly value="<%= cb.getDatevalue() %>">
			    </div>
			    			    
			    <div class="form-group">
			        <label for="udeparement">Department Name</label>
			        <input type="text" class="form-control"
			        readonly value="<%= cb.getDepartment() %>">
			    </div>
			    
			    <div class="form-group">
			        <label for="uquotationno">Quotation No.</label>
			        <input type="text" class="form-control"
			        readonly value="<%= cb.getQuotationno() %>">
			    </div>
			    
			    <div class="form-group">
			        <label for="utotamt">Total Amount</label>
			        <input type="text" class="form-control" readonly value="<%= cb.getTotalamount()%>">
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
			    
			    <input type="hidden" class="form-control" id="hdepcode" name="hdepcode"
			        readonly value="<%= cb.getDepcode() %>">
			  
			</div>
			<%
			
			}
			}
         catch (Exception e) { 
            System.err.println("Error fetching update Stock User Page: " + e.getMessage());
        }
    }
   
%>

