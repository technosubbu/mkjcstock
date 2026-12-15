<%@ page contentType="text/html;charset=UTF-8" %>

<%
String itemname = (String) request.getAttribute("itemname");
String quantity = (String) request.getAttribute("quantity");
String amount = (String) request.getAttribute("amount");
String tokenCount = (String) request.getAttribute("tokenCount");
String tokenNo = (String) request.getAttribute("tokenNo");
String tokenDate = (String) request.getAttribute("tokenDate");
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>MKJC CAMPUS CAFE TOKEN</title>

<style>

* {
    box-sizing: border-box;
}

@page {
    size: 80mm auto;
    margin: 0;
}

body {
    margin: 0;
    padding: 0;
    font-family: Arial, Helvetica, sans-serif;
    color: #000;
}

.token-container {
    width: 80mm;
    padding: 4mm;
    margin: 0 auto;
    text-align: center;
}

.cafe-title {
    font-size: 21px;
    font-weight: bold;
    margin-bottom: 8px;
}

.token-title {
    font-size: 18px;
    font-weight: bold;
    border-top: 1px dashed #000;
    border-bottom: 1px dashed #000;
    padding: 8px 0;
}

.token-number {
    font-size: 25px;
    font-weight: bold;
    margin: 12px 0;
}

.token-date {
    font-size: 13px;
    margin-bottom: 12px;
}

.item-details {
    width: 100%;
    border-collapse: collapse;
}

.item-details td {
    padding: 7px 2px;
    font-size: 15px;
    border-bottom: 1px dashed #000;
}

.label {
    text-align: left;
    font-weight: bold;
}

.value {
    text-align: right;
    font-weight: bold;
}

.token-count {
    font-size: 20px;
    font-weight: bold;
    margin-top: 15px;
    padding: 5px;
    border-top: 1px dashed #000;
    border-bottom: 1px dashed #000;
}
.institution-header {
	text-align: center;
	border-bottom: 1px dashed #000000;
	padding-bottom: 8px;
}
.institution-name {
	font-size: 16px;
	font-weight: bold;
	margin: 0;
	letter-spacing: 1px;
}
.bill-title {
	text-align: center;
	font-size: 12px;
	font-weight: bold;
	margin: 10px 0;
}

.bill-table {
	width: 100%;
	border-collapse: collapse;
	table-layout: fixed;
}
.bill-table th {
	border-top: 1px dashed #000000;
	border-bottom: 1px dashed #000000;
	padding: 6px 2px;
	font-size: 10px;
}
.bill-table td {
	padding: 3px 2px;
	font-size: 11px;
	vertical-align: top;
	overflow-wrap: anywhere;
}
.bill-info {
	margin-top: 8px;
	padding-bottom: 3px;
	border-bottom: 1px dashed #000000;
}
.bill-info p {
	margin: 4px 0;
	font-size: 12px;
}
@media print {
    html, body {
        width: 80mm;
        margin: 0;
        padding: 0;
    }
    .token-container {
        width: 80mm;
        margin: 0;
    }

}

</style>

</head>

<body>

<div class="token-container">

    <%
int startToken = Integer.parseInt(
    request.getParameter("starttokenvalue")
);

int tokenCount1 = Integer.parseInt(
    request.getParameter("tokencount")
);

for (int i = 0; i < tokenCount1; i++) {
    int currentToken = startToken + i;
%>

    <div class="token-container">
        <div class="institution-header">
			<h2 class="institution-name">MKJC CAMPUS CAFE</h2>
			</div>
			
			<div class="bill-info">
			<p>
				<strong>Token Number:</strong>
				<%=currentToken%> &nbsp;&nbsp;
				<strong>Date:</strong>
				<%=request.getParameter("datevalue")%>
			</p>
		</div>
		
       <div class="bill-title">TOKEN DETAILS</div>
        
      <%--   <p>Item: <%=request.getParameter("itemname")%></p>
        <p>Quantity: <%=request.getParameter("quantity")%></p>
        <p>Amount: Rs. <%=request.getParameter("billamount")%></p>
         --%>
        <table class="bill-table">
			<thead>
				<tr>
					<th class="sl-column">Item:</th>
					<th class="item-column">Quantity</th>
					<th class="amount-column text-right">Amount: Rs.</th>
				</tr>
			</thead>
			<tbody>
				
				<tr>
					<td><%=request.getParameter("itemname")%></td>
					<td class="text-right"><%=request.getParameter("quantity")%></td>
					<td class="text-right"><%=request.getParameter("billamount")%></td>
				</tr>
				
			</tbody>
		</table>
        
        
        
    </div>
    <div class="token-separator"></div>
<%
}
%>
</div>

</body>
</html>
