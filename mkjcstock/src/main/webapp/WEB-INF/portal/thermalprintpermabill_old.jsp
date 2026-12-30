<%@page import="com.mkjcstock.bean.canteen.ItemBean"%>
<%@page import="com.mkjcstock.service.canteen.CanteenItemTypeService"%>
<%@page import="java.util.List"%>
<%@page import="java.math.BigDecimal"%>
<%@page import="java.math.RoundingMode"%>
<%String billno = request.getParameter("billno");
ItemBean bill = null;
List<ItemBean> billList = null;
BigDecimal grandTotal = BigDecimal.ZERO;
if (billno != null && !billno.trim().isEmpty()) {
	ItemBean searchBean = new ItemBean();
	searchBean.setBillno(billno);
	CanteenItemTypeService service = new CanteenItemTypeService();
	billList = service.getPermaBillFullEntryDetails(searchBean);
	if (billList != null && !billList.isEmpty()) {
		bill = billList.get(0);
		for (ItemBean item : billList) {
	if (item.getTotalsaleprice() != null) {
		grandTotal = grandTotal.add(new BigDecimal(item.getTotalsaleprice()));
	}
		}
	}
}%>
<!DOCTYPE html>
<html>
<head>
<script>
    function thermalprintBill() {
        window.focus();
        window.print();
    }
</script>
<link rel="stylesheet"
        href="<%=request.getContextPath()%>/assets/css/thermalprint.css">
    <script defer
        src="<%=request.getContextPath()%>/assets/js/printpermabill.js">
    </script>
<meta charset="UTF-8">
<title>MKJC Canteen Bill</title>
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<style>
* {
	box-sizing: border-box;
}
body {
	margin: 0;
	padding: 0;
	background: #eeeeee;
	font-family: Arial, Helvetica, sans-serif;
	color: #000000;
}
.bill-container {
    width: 80mm;
    min-height: auto;
    margin: 5px auto;
    padding: 2mm 3mm;
    background: #ffffff;
    font-size: 11px;
    color: #000000;
}

.institution-header {
    text-align: center;
    border-bottom: 1px dashed #000000;
    padding-bottom: 3px;
}

.institution-name {
    font-size: 14px;
    font-weight: bold;
    margin: 0;
    letter-spacing: 0.5px;
}

.bill-info {
    margin-top: 2px;
    padding-bottom: 2px;
    border-bottom: 1px dashed #000000;
}

.bill-info p {
    margin: 2px 0;
    font-size: 10px;
}

.bill-info h3 {
    font-size: 10px;
    margin: 2px 0;
}

.bill-title {
    text-align: center;
    font-size: 11px;
    font-weight: bold;
    margin: 5px 0;
}

.bill-table {
    width: 100%;
    border-collapse: collapse;
    table-layout: fixed;
}

.bill-table th {
    border-top: 1px dashed #000000;
    border-bottom: 1px dashed #000000;
    padding: 3px 2px;
    font-size: 10px;
}

.bill-table td {
    padding: 3px 2px;
    font-size: 11px;
    vertical-align: top;
    overflow-wrap: anywhere;
}

.amount-section {
    width: 100%;
    border-collapse: collapse;
    margin-top: 4px;
    border-top: 1px dashed #000000;
}

.amount-section td {
    padding: 3px 2px;
    font-size: 10px;
}

.total-row {
    font-size: 12px;
    font-weight: bold;
    border-top: 1px dashed #000000;
    border-bottom: 1px dashed #000000;
}

.total-row td {
    font-size: 12px;
    padding: 4px 2px;
}

.thank-you {
	text-align: center;
	margin-top: 15px;
	padding-top: 8px;
	border-top: 1px dashed #000000;
	font-size: 12px;
}

.thank-you strong {
	font-size: 14px;
}

.thank-you p {
	margin: 5px 0;
}

/* ===============================
       PRINT BUTTON
    =============================== */
.no-print {
	text-align: center;
	margin: 15px;
}

.btn-print {
	background: #198754;
	color: #ffffff;
	border: none;
	padding: 12px 30px;
	font-size: 15px;
	font-weight: bold;
	cursor: pointer;
	border-radius: 4px;
}

.btn-print:hover {
	background: #146c43;
}

/* ===============================
       BILL NOT FOUND
    =============================== */
.not-found {
	text-align: center;
	padding: 20px;
}

/* ===============================
       THERMAL PRINTER SETTINGS
       80MM / 3 INCH
    =============================== */
@page {
	size: 80mm auto;
	margin: 0;
}

/* ===============================
       PRINT MEDIA
    =============================== */
@page {
    size: 80mm auto;
    margin: 0;
}

@media print {

    html, body {
        width: 80mm !important;
        margin: 0 !important;
        padding: 0 !important;
        background: #ffffff !important;
    }

    .bill-container {
        width: 80mm !important;
        min-height: 0 !important;
        height: auto !important;
        margin: 0 !important;
        padding: 2mm 3mm !important;
    }

    .no-print {
        display: none !important;
    }

    .bill-table tr {
        page-break-inside: avoid;
    }



}
</style>
</head>
<body>
	<%
	if (bill != null) {
	%>
	<div class="bill-container">
		<div class="institution-header">
			<h2 class="institution-name">MKJC CAMPUS CAFE</h2>
			</div>
		<div class="bill-info">
			<p><h3>
				<strong>Bill Number:</strong>
				<%=bill.getBillno()%>
				<strong>Bill Date:</strong>
				<%=bill.getDatevalue()%></h3>
			</p>
		</div>
		<!-- BILL TITLE -->
		<div class="bill-title">BILL DETAILS</div>
		<!-- ITEM DETAILS TABLE -->
		<table class="bill-table">
			<thead>
				<tr>
					<th class="sl-column">No</th>
					<th class="item-column">Item</th>
					<th class="qty-column text-right">Qty</th>
					<th class="amount-column text-right">Amount</th>
				</tr>
			</thead>
			<tbody>
				<%
				int sno = 1;
				for (ItemBean item : billList) {%>
				<tr>
					<td class="text-center"><%=sno++%></td>
					<td><%=item.getItemname() != null ? item.getItemname() : "-"%></td>
					<td class="text-right"><%=item.getItemquantity()%></td>
					<td class="text-right"><%=item.getTotalsaleprice() != null ? item.getTotalsaleprice() : "0.00"%></td>
				</tr>
				<%
				}
				%>
			</tbody>
		</table>
		<table class="amount-section">
			<tr>
				<td>Total Number of Items</td>
				<td class="text-right"><%=billList.size()%></td>
			</tr>
			<tr class="total-row">
				<td>GRAND TOTAL</td>
				<td class="text-right">Rs. <%=grandTotal.setScale(2, RoundingMode.HALF_UP)%>
				</td>
			</tr>
		</table>
		<!-- <div class="thank-you">
			<strong> THANK YOU! </strong>
			<p>VISIT AGAIN</p>
			<p>Have a Nice Day!</p>
		</div> -->
	</div>
	<div class="no-print">
    <button type="button" class="btn-print" id="thermalprintBillButton">
        PRINT BILL
    </button>
</div>
	<%	} else {	%>
	<div class="bill-container">
		<h3 class="not-found">Bill details not found.</h3>
	</div>
	<%	}	%>
</body>
</html>