<%@page
	import="com.mkjcstock.service.quotation.quoteprep.QuotationPreparationService"%>
<%@page
	import="com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean"%>

<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%
    
String acadIdParam = (String) request.getAttribute("upacaid");
String currentAcayear =  "";
String currentDescription =  "";
String currentStatus = "";
String hiddenAcadId =  "";
QuotationPreparationBean academicYear = null;
  

        	if (acadIdParam != null && !acadIdParam.trim().isEmpty()) {

        	    try {

        	        QuotationPreparationService service = new QuotationPreparationService();

        	        List<QuotationPreparationBean> propertyList =
        	                service.getQuotationItemProperties(acadIdParam);

        	        if (propertyList != null && !propertyList.isEmpty()) {

        	            QuotationPreparationBean first = propertyList.get(0);
        	%>

        	<div class="modal-body" id="actualModalFormContent">

        	    <input type="hidden" name="depid" id="udepid"
        	           value="<%= acadIdParam %>" />

        	    <div class="card card-primary card-outline">

    <div class="card-header">
        <h3 class="card-title">
            <i class="fas fa-cogs"></i>
            Update Item Properties
        </h3>
    </div>

    <div class="card-body">

        <div class="row">
<div class="col-md-3 text-center">
    <img
        src=${pageContext.request.contextPath}/GenericItemImageDelivery?file=<%= first.getGenitemphoto() %>
        class="img-fluid img-thumbnail elevation-2"
        alt="Item Image"
        style="width:170px;height:170px;object-fit:contain;padding:8px;background:#fff;">

</div>
            <div class="col-md-4">
                <strong>Department</strong><br>
                <span class="text-primary"><%= first.getDepartmenttype() %></span>
            </div>

            <div class="col-md-4">
                <strong>Department Code</strong><br>
                <span class="text-primary"><%= first.getDepcode() %></span>
            </div>

            <div class="col-md-4">
                <strong>Item Name</strong><br>
                <span class="text-primary"><%= first.getGenitemname() %></span>
            </div>

        </div>

        <hr>

        	    <table class="table table-bordered table-hover table-sm">
<colgroup>
        <col style="width:10%;">
        <col style="width:40%;">
        <col style="width:50%;">
    </colgroup>
   <thead style="position: sticky; top: 0; z-index: 1020;">
    <tr>
        <th class="bg-info text-center">SI</th>
        <th class="bg-info text-center">Property</th>
        <th class="bg-info text-center">Value</th>
    </tr>
</thead>

    <tbody>

<%
int i=1;
for(QuotationPreparationBean bean : propertyList){
%>

<tr>

    <td class="text-center">
        <%= i++ %>

        <input type="hidden"
               name="qupripid"
               value="<%= bean.getQupripid() %>">
    </td>

    <td>
        <strong><%= bean.getGenitemproperty() %></strong>
    </td>

    <td>

        <input
            type="text"
            class="form-control form-control-sm"
            name="propvalue"
            value="<%= bean.getPropvalue() %>"
            maxlength="300">

    </td>

</tr>

<%
}
%>
    </tbody>

</table>
</div>
</div>
        	</div>

        	<%
        	        } else {
        	%>

        	<div class="alert alert-warning text-center">
        	    No property details found.
        	</div>

        	<%
        	        }

        	    } catch (Exception e) {
        	        e.printStackTrace();
        	    }

        	} else {
        	%>

        	<div class="alert alert-danger text-center">
        	    Invalid Quotation ID.
        	</div>

        	<%
        	}
        	%>


