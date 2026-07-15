<%@page import="com.mkjcstock.service.pricelistcomparison.QuotePriceListComparisonService"%>
<%@page import="com.mkjcstock.bean.pricelist.plcomparison.PLComparisonBean"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>

<%
String acadIdParam = (String) request.getAttribute("upacaid");
String currentAcayear =  "";
String currentDescription =  "";
String currentStatus = "";
String hiddenAcadId =  "";
PLComparisonBean academicYear = null;
  
    if (acadIdParam != null && !acadIdParam.isEmpty()) {
        try {
            String qplfid = acadIdParam;
            QuotePriceListComparisonService quoateService = new QuotePriceListComparisonService();
            
            PLComparisonBean bean=new PLComparisonBean();
            bean.setQplfid(qplfid);
            List<PLComparisonBean> ll = quoateService.getPriceListbasedFileAttachment(bean);
            Iterator<PLComparisonBean> itr1 = ll.listIterator();
			while (itr1.hasNext()) {
				PLComparisonBean cb = (PLComparisonBean) itr1.next();
				%>
				
				<div class="modal-body" id="actualModalFormContent">
			    <input type="hidden" name="depid" id="udepid" value="<%= acadIdParam %>"/>
			    
			     <div class="form-group">
			        <label for="udatevalue">Date</label>
			        <input type="text" class="form-control"
			        readonly value="<%= cb.getDatevalue() %>">
			    </div>
			    <div class="row">	
			    <div class="col-6">
			     <div class="form-group">
			        <label for="uquoteno">Quotation No</label>
			        <input type="text" class="form-control"
			        readonly value="<%= cb.getQuotationno() %>">
			    </div>
			    </div>
			   <div class="col-6">
			   <div class="form-group">
			        <label for="uvdrname">Vendor Name</label>
			        <input type="text" class="form-control"
			        readonly value="<%= cb.getBusinessname() %>">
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
			        <label for="uvdrname">Contact No. (Contact Person)</label>
			        <input type="text" class="form-control"
			        readonly value="<%= cb.getContperconta()%>">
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

