<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.*" %>
<%@ page import="com.mkjcstock.bean.quotation.quoteprep.QuotationPreparationBean" %>

<%
QuotationPreparationBean headerBean =
    (QuotationPreparationBean)request.getAttribute("headerBean");

List<QuotationPreparationBean> itemList =
    (List<QuotationPreparationBean>)request.getAttribute("itemList");
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Quotation Preparation View</title>

<link rel="stylesheet"
href="plugins/bootstrap/css/bootstrap.min.css">

<link rel="stylesheet"
href="dist/css/adminlte.min.css">

<style>

.info-table th{
    width:170px;
    white-space:nowrap;
}

.table td,
.table th{
    vertical-align:top;
}

.specification{
    line-height:22px;
    font-size:14px;
}

</style>

</head>

<body class="hold-transition">

<div class="container-fluid mt-3">

<div class="card card-primary card-outline">

<div class="card-header">

<h3 class="card-title">

Quotation Preparation Details

</h3>

</div>

<div class="card-body">

<!-- Header Information -->

<table class="table table-bordered table-sm info-table">

<tr>

<th>Academic Year</th>

<td><%=headerBean.getAcademicyear()%></td>

<th>Date</th>

<td><%=headerBean.getDatevalue()%></td>

</tr>

<tr>

<th>Department</th>

<td><%=headerBean.getDepartmenttype()%></td>

<th>Prepared By</th>

<td><%=headerBean.getUsername()%></td>

</tr>

<tr>

<th>Block</th>

<td><%=headerBean.getBlockname()%></td>

<th>Floor</th>

<td><%=headerBean.getFloorname()%></td>

</tr>

<tr>

<th>Room</th>

<td><%=headerBean.getRoomnumber()%></td>

<th></th>

<td></td>

</tr>

</table>

<hr>

<table class="table table-bordered table-hover table-sm">

<thead class="bg-primary text-white">

<tr>

<th width="5%">SI.No</th>

<th width="20%">Generic Item</th>

<th width="40%">Specifications</th>

<th width="10%">Quantity</th>

<th width="12%">Unit Price</th>

<th width="13%">Amount</th>

</tr>

</thead>

<tbody>

<%

double grandTotal = 0;

int i=1;

if(itemList!=null){

for(QuotationPreparationBean bean : itemList){

try{

grandTotal += Double.parseDouble(bean.getTotalamount().replace(",", "").replace("₹",""));

}catch(Exception e){}

%>

<tr>

<td class="text-center">

<%=i++%>

</td>

<td>

<b><%=bean.getGenitemname()%></b>

</td>

<td class="specification">

<%=bean.getGenitemproperty().replace(",", "<br>")%>

</td>

<td class="text-center">

<%=bean.getTotalquantity()%>

</td>

<td class="text-right">

<%=bean.getUnitprice()%>

</td>

<td class="text-right">

<%=bean.getTotalamount()%>

</td>

</tr>

<%

}

}

%>

</tbody>

<tfoot>

<tr>

<th colspan="5" class="text-right">

Grand Total

</th>

<th class="text-right">

₹ <%=String.format("%,.2f",grandTotal)%>

</th>

</tr>

</tfoot>

</table>

</div>

</div>

</div>

<script src="plugins/jquery/jquery.min.js"></script>

<script src="plugins/bootstrap/js/bootstrap.bundle.min.js"></script>

<script src="dist/js/adminlte.min.js"></script>

</body>

</html>