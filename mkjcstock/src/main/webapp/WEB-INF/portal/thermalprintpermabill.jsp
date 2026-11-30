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
	min-height: 100mm;
	margin: 15px auto;
	padding: 4mm;
	background: #ffffff;
	font-size: 12px;
	color: #000000;
}
.institution-header {
	text-align: center;
	border-bottom: 1px dashed #000000;
	padding-bottom: 8px;
}
.institution-name {
	font-size: 23px;
	font-weight: bold;
	margin: 0;
	letter-spacing: 1px;
}
.institution-subtitle {
	font-size: 15px;
	font-weight: bold;
	margin: 4px 0 0;
}
/* ===============================
       BILL INFORMATION
    =============================== */
.bill-info {
	margin-top: 8px;
	padding-bottom: 6px;
	border-bottom: 1px dashed #000000;
}
.bill-info p {
	margin: 4px 0;
	font-size: 12px;
}
/* ===============================
       BILL TITLE
    =============================== */
.bill-title {
	text-align: center;
	font-size: 13px;
	font-weight: bold;
	margin: 10px 0;
}
/* ===============================
       ITEM TABLE
    =============================== */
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
	padding: 6px 2px;
	font-size: 11px;
	vertical-align: top;
	overflow-wrap: anywhere;
}
.sl-column {
	width: 10%;
}
.item-column {
	width: 40%;
}

.qty-column {
	width: 17%;
}

.amount-column {
	width: 33%;
}

.text-center {
	text-align: center;
}

.text-right {
	text-align: right;
}
.amount-section {
	width: 100%;
	border-collapse: collapse;
	margin-top: 8px;
	border-top: 1px dashed #000000;
}

.amount-section td {
	padding: 6px 2px;
	font-size: 12px;
}

.total-row {
	font-size: 14px;
	font-weight: bold;
	border-top: 1px dashed #000000;
	border-bottom: 1px dashed #000000;
}

.total-row td {
	font-size: 14px;
	padding: 9px 2px;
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
        margin: 0 !important;
        padding: 3mm 4mm !important;
    }

    .no-print {
        display: none !important;
    }

}
</style>

</head>
<body>
	<%
	if (bill != null) {
	%>
	<!-- ================================= BILL CONTAINER ================================= -->
	<div class="bill-container">
		<div class="institution-header">
			<h2 class="institution-name">MKJC CANTEEN BILL</h2>
			</div>
		<div class="bill-info">
			<p>
				<strong>Bill Number:</strong>
				<%=bill.getBillno()%>
				<strong>Bill Date:</strong>
				<%=bill.getDatevalue()%>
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