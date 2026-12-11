<%@page import="com.mkjcstock.bean.canteen.ItemBean"%>
<%@page import="com.mkjcstock.service.canteen.CanteenItemTypeService"%>
<%@page import="com.google.gson.Gson"%>
<%@page import="java.util.List"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.util.Iterator"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>MKJC Billing</title>
<link rel="stylesheet" href="assets/css/dataTables.bootstrap4.min.css">
<link rel="stylesheet" href="assets/css/responsive.bootstrap4.min.css">
<link rel="stylesheet" href="assets/css/sansuriya.css">
<style>
.autocomplete-item {
	padding: 6px;
	cursor: pointer;
}

.autocomplete-item:hover, .autocomplete-item.active {
	background: #efefef;
}

table {
	width: 100% !important;
	table-layout: fixed;
	font-size: 12px;
}

.btn-xxs {
	padding: 1px 4px;
	font-size: 10px;
	line-height: 1;
	border-radius: 2px;
}

.table td {
	padding: .15rem .3rem !important;
}
/* Header */
.table-head-fixed thead th {
	position: sticky;
	top: 0;
	z-index: 20;
	font-size: 12px;
	font-weight: 600;
	text-transform: uppercase;
}
/* Hover */
.table-hover tbody tr:hover {
	background: #fff3cd;
}
/* Item Name */
.item-name {
	color: #0d6efd;
	font-weight: 600;
}
/* Quantity */
.qty {
	color: #6c757d;
}

/* Price */
.price {
	color: #17a2b8;
}

/* Amount */
.amount {
	color: #28a745;
	font-weight: bold;
}

/* Specifications box */
.spec-box {
	background: #f4f6f9;
	border-left: 4px solid #17a2b8;
	border-radius: 4px;
	padding: 6px 10px;
	font-size: 14px;
}

.spec-box strong {
	color: #343a40;
}

/* Edit button */
.btn-edit {
	background: #17a2b8;
	border-color: #17a2b8;
}

/* Delete button */
.btn-delete {
	background: #dc3545;
	border-color: #dc3545;
}

.table-head-fixed thead th {
	background: #fff;
	color: #000 !important;
}

#specification .badge {
	white-space: normal;
	word-break: break-word;
	line-height: 2;
}

.table-responsive {
	width: 100%;
	overflow-x: auto;
	-webkit-overflow-scrolling: touch;
}

.table th, .table td {
	vertical-align: middle;
	white-space: nowrap;
}

@media ( max-width : 576px) {
	.table th, .table td {
		font-size: 12px;
		padding: 6px;
	}
	.table .btn {
		font-size: 11px;
		padding: 4px 7px;
	}
}

#getdatevalue {
	display: block;
	width: 100%;
	min-height: 45px;
	padding: 8px 12px;
	font-size: 16px;
	position: relative;
	z-index: 5;
	pointer-events: auto;
	cursor: pointer;
	-webkit-appearance: auto;
	appearance: auto;
}

#getdatevalue::-webkit-calendar-picker-indicator {
	cursor: pointer;
	opacity: 1;
}

@media screen and (max-width: 767px) {
	#getdatevalue {
		min-height: 48px;
		font-size: 16px;
	}
}

#orderidlist {
	position: absolute;
	top: 100%;
	left: 0;
	width: 100%;
	max-height: 250px;
	overflow-y: auto;
	overflow-x: hidden;
	z-index: 9999;
	background: #fff;
	display: none;
	-webkit-overflow-scrolling: touch;
}

#orderidlist .list-group-item {
	padding: 12px 15px;
	font-size: 15px;
	cursor: pointer;
	white-space: normal;
	word-wrap: break-word;
}

#orderidlist .list-group-item:active {
	background-color: #e9ecef;
}

.orderid-wrapper {
	position: relative;
	width: 100%;
}

@media ( max-width : 768px) {
	#orderidlist {
		max-height: 200px;
		font-size: 14px;
	}
	#orderidlist .list-group-item {
		padding: 14px 12px;
		font-size: 14px;
	}
}
</style>
</head>

<body>
	<%
	if ((session.getAttribute("username")) != null) {
	%>
	<%
	String user = (String) session.getAttribute("username");
	/* out.println(user); */
	String userName = null;
	String sessionID = null;
	Cookie[] cookies = request.getCookies();
	if (cookies != null) {
		for (Cookie cookie : cookies) {
			if (cookie.getName().equals("username"))
		userName = cookie.getValue();
			if (cookie.getName().equals("JSESSIONID"))
		sessionID = cookie.getValue();
		}
	}
	%>
	<%
	String datevalue = (String) (request.getAttribute("udatevalue") != null ? request.getAttribute("udatevalue")
			: request.getSession().getAttribute("default_datevalue"));
	String ucusdetails = (String) (request.getAttribute("ucusdetails") != null ? request.getAttribute("ucusdetails")
			: request.getSession().getAttribute("default_custid"));
	String ucusdetailsname = (String) (request.getAttribute("ucusdetailsname") != null
			? request.getAttribute("ucusdetailsname")
			: request.getSession().getAttribute("default_custname"));
	String gstbillno = (String) (request.getAttribute("gstbillno") != null ? request.getAttribute("gstbillno")
			: request.getSession().getAttribute("default_billno"));
	String cgst = (String) (request.getAttribute("cgst") != null ? request.getAttribute("cgst")
			: request.getSession().getAttribute("default_cgst"));
	String sgst = (String) (request.getAttribute("sgst") != null ? request.getAttribute("sgst")
			: request.getSession().getAttribute("default_sgst"));

	String getdatevalue = (datevalue == null) ? "not set" : datevalue;
	String getucusdetails = (ucusdetails == null) ? "not set" : ucusdetails;
	String getucusdetailsname = (ucusdetailsname == null) ? "not set" : ucusdetailsname;
	String getgstbillno = (gstbillno == null) ? "not set" : gstbillno;
	String getcgst = (cgst == null) ? "not set" : cgst;
	String getsgst = (sgst == null) ? "not set" : sgst;
	String message = "";
	String errormessage = "";
	String umessage = "";
	String delmessage = "";
	String successMessage = "";
	String errorMessage = "";
	String getdelmessage = "";
	String geterror = request.getParameter("error");
	String getmessage = request.getParameter("message");
	String updatemessage = request.getParameter("updatemess");

	successMessage = (String) session.getAttribute("successMessage");
	errorMessage = (String) session.getAttribute("errorMessage");
	getdelmessage = (String) session.getAttribute("delmessage");

	if (successMessage != null) {
		message = successMessage;
		session.removeAttribute("successMessage");
	}
	if (errorMessage != null) {
		errormessage = errorMessage;
		session.removeAttribute("errorMessage");
	}

	if (getdelmessage != null) {
		delmessage = getdelmessage;
		session.removeAttribute("delmessage");
	}
	%>
	<%
	if (message != "") {
	%>
	<div class="alert alert-success" id="success-alert">
		<button type="button" class="close" data-dismiss="alert">x</button>
		<strong>Success! </strong>
		<%=message%>
	</div>
	<%
	}
	%>

	<%
	if (errormessage != "") {
	%>
	<div class="alert alert-warning" id="warning-alert">
		<button type="button" class="close" data-dismiss="alert">x</button>
		<strong>Warning! </strong>
		<%=errormessage%>
	</div>
	<%
	}
	%>

	<%
	if (umessage != "") {
	%>
	<div class="alert alert-info" id="info-alert">
		<button type="button" class="close" data-dismiss="alert">x</button>
		<strong>Info! </strong>
		<%=umessage%>
	</div>
	<%
	}
	%>

	<%
	if (delmessage != "") {
	%>
	<div class="alert alert-danger" id="danger-alert">
		<button type="button" class="close" data-dismiss="alert">x</button>
		<strong>Info! </strong>
		<%=delmessage%>
	</div>
	<%
	}
	%>
	<div class="row">
		<div class="col-12">
			<div class="card">
				<div class="card-header">
					<h3 class="card-title">
						<b>CAFE ORDERS</b>
					</h3>
				</div>
			</div>
		</div>
	</div>

	<div class="row">
		<div class="col-12">
			<div class="card card-info" id="billentrycard">
				<div class="card-header">
					<h3 class="card-title">Order page</h3>
				</div>
				<div class="card-body">
					<form autocomplete="off">
						<div class="card col-12">
							<div class="card-body">
								<div class="row">
									<div class="col-12 col-md-12">
										<div class="form-group">
											<label for="ggetdatevalue">Date</label> <input type="date"
												class="form-control" id="ggetdatevalue" name="ggetdatevalue"
												autocomplete="off" required>
										</div>
									</div>
									</div>
									<div class="row">
										<div class="col-6 col-md-6">
											<div class="form-group">
												<label for="canteenitem">Canteen Item</label> <select
													class="form-control" id="canteenitem" name="canteenitem"
													required>
													<option value="">Select Any One</option>
													<option value="" disabled="disabled">Item Code -
														Item Name - Remaining Item</option>
													<%CanteenItemTypeService depService = new CanteenItemTypeService();
													ItemBean dBean = new ItemBean();
													String billstatus = "opened";
													dBean.setStatus(billstatus);
													List<ItemBean> dListBean = depService.getDateBasedInvoiceDetails(dBean);
													Iterator<ItemBean> dItrBean = dListBean.listIterator();
													while (dItrBean.hasNext()) {
														ItemBean sbd = new ItemBean();
														sbd = (ItemBean) dItrBean.next();%>
													<option value="<%=sbd.getItemcode()%>"
														data-cinid="<%=sbd.getCinid()%>">
														<%=sbd.getItemcode()%> --
														<%=sbd.getItemname()%> -- (<%=sbd.getRemitem()%> - Nos.)
													</option>
													<%
													}
													%>
												</select>
											</div>
										</div>
										
										</div>


										<div class="row">
											<div class="col-6 col-md-6">
												<div id="stockField" class="form-group">
													<label for="qtyvalue">Quantity</label> <input type="number"
														class="form-control" id="qtyvalue" name="qtyvalue" min="0"
														onkeyup="gettotalqtyvalue(this.value)"
														placeholder="Enter Quantity" maxlength="13"
														autocomplete="off" required
														style="color: green; font-size: 15px; font-weight: bold;">
												</div>
											</div>
										</div>
										
										<div class="row">
											<div class="col-6 col-md-6">
												<div class="form-group">
													<label for="purvalue">Total Price</label> <input
														type="number" class="form-control" id="purvalue"
														name="purvalue" readonly
														style="color: blue; font-size: 15px; font-weight: bold;">
												</div>
											</div>
											<div class="col-6 col-md-6">
												<div class="form-group">
													<label for="remitem">Remaining Item</label> <input
														type="text" class="form-control" id="remitem"
														name="remitem" readonly
														style="color: blue; font-size: 15px; font-weight: bold;">
												</div>
											</div>
										</div>
									</div>
								</div>
							</form>
						</div>
				<div class="card-footer justify-content-between">
					<input type="submit" class="btn btn-success ml-8"
						id="addbuttonnotavails" value="Add to Cart"
						onclick="addcanteenbill()">
				</div>
			</div>
		</div>
	</div>

	<div class="row">
		<div class="col-12">
			<div class="card card-info">
				<div class="card-header">
					<h3 class="card-title">History</h3>
				</div>
				<div class="card-body p-0">
					<table class="table table-head-fixed table-hover text-nowrap"
						style="width: 100%">
						<thead>
							<tr>
								<th>Si. No.</th>
								<th>Item Name</th>
								<th>Quantity</th>
								<th>Bill Amount</th>
								<th>ACTION</th>
							</tr>
						</thead>
						<tbody id="tbodyid">
							<%!int x1 = 1;%>
							<%int count1 = 0;%>
							<%
							CanteenItemTypeService service1 = new CanteenItemTypeService();
							ItemBean bean1 = new ItemBean();
							bean1.setUsername(user);
							List<ItemBean> l1 = service1.getTempBillEntryDetails(bean1);
							Iterator<ItemBean> itr1 = l1.iterator();

							while (itr1.hasNext()) {
								ItemBean sbean1 = itr1.next();
							%>

							<tr>
								<td><%=x1%>.<%x1++;%></td>
								<td><%=sbean1.getItemname()%></td>
								<td><%=sbean1.getItemquantity()%></td>
								<td><%=sbean1.getTotalsaleprice()%></td>
								<td>
									<button class="btn btn-warning" id="<%=sbean1.getTbeid()%>"
										onclick="delcanteeninvoiceitemtype(this.id)">
										<i class="fas fa-times"></i> delete
									</button>
								</td>
							</tr>
							<%
							count1++;
							}
							%>

							<%
							if (count1 == 0) {
							%>
							<tr class="empty">
								<td colspan="5" class="text-center">No Records Found</td>
							</tr>
							<%}%>
						</tbody>
						<%x1 = 1;%>
					</table>
				</div>

				<div class="card-footer justify-content-between">
					<button type="button" class="btn btn-success" id="moveBill"
						onclick="movetempbill()">ORDER CONFIRMATION</button>
				</div>
			</div>
		</div>
	</div>

	<div class="row">
		<div class="col-12">
			<div class="card card-info" id="billentrycard">
				<div class="card-header">
					<h3 class="card-title">Order History</h3>
					<div class="card-tools">
						<div class="col">
							<button type="reset" id="refreshbillsso" class="btn btn-info ml-2">
								<i class="fas fa-undo" aria-hidden="true"></i> &nbsp; Refresh
							</button>
						</div>
					</div>
				</div>
				<div class="card-body">
					<table id="dataTable"
						class="table table-head-fixed table-hover text-nowrap"
						style="width: 100%">
						<thead>
							<tr>
								<th width="5%">Si. No.</th>
								<th width="10%">Bill No.</th>
								<th width="10%">Date</th>
								<th width="10%">Qty.</th>
								<th width="10%">Amount</th>
								<th width="20%">Username</th>
								<th width="35%">ACTION</th>
							</tr>
						</thead>
						<tbody id="orderhistory">
							<%!int x = 1;%>
							<%int count = 0;%>
							<%
							CanteenItemTypeService service = new CanteenItemTypeService();
							ItemBean bean = new ItemBean();
							String astatus = "active";
							//bean.setUsername(user);
							bean.setStatus(astatus);
							List<ItemBean> l = service.getPermaBillEntryDetails(bean);
							Iterator<ItemBean> itr = l.listIterator();
							while (itr.hasNext()) {
								if (count % 2 == 0) {
									ItemBean sbean = (ItemBean) itr.next();
							%>
							<tr>
								<td><%=x%>.<%x++;%></td>
								<td><%=sbean.getBillno()%></td>
								<td><%=sbean.getDatevalue()%></td>
								<td><%=sbean.getItemquantity()%></td>
								<td>Rs.<%=sbean.getTotalsaleprice()%></td>
								<td><%=sbean.getUsername()%></td>
								<td>
								<button type="button" title="Instant Print Bill"
										class="btn btn-success btn-sm"
										onclick="instantPrintBill('<%=sbean.getBillno()%>')">
										<i class="fas fa-print"></i> <b>Instant Print</b>
								</button> <%-- <button type="button" id="<%=sbean.getBillno()%>"
								title="Print the Bill"
    						class="btn btn-primary btn-sm"
    						onclick="thermalprintBill(this.id)">
						    <i class="fas fa-print"></i> <b>Thermal</b>
						</button>
						
						<button type="button" id="<%=sbean.getBillno()%>"
								title="Print the Bill"
    						class="btn btn-primary btn-sm"
    						onclick="printBill(this.id)">
						    <i class="fas fa-print"></i> <b>A4</b>
						</button> --%>
									<button class="btn btn-warning" id="<%=sbean.getBillno()%>"
										onclick="delcanitemdetailsindi(this.id)">
										<i class="fas fa-times"></i> delete
									</button> <%-- <button class="btn btn-info" id="<%=sbean.getBillno()%>"
								title="Collect the cash"
								data-toggle="modal" data-target="#updateacademicyear-modal"
								onclick="collectcash(this.id)"><i class="fas fa-wallet"></i></button> --%>
								</td>
							</tr>
							<%
							}
							count++;
							%>
							<%
							}
							%>
						</tbody>
						<%
						x = 1;
						%>
					</table>
				</div>
			</div>
		</div>
	</div>
	<%
	} else {
	HttpSession session1 = request.getSession();
	session1.removeAttribute("username");
	session1.invalidate();
	response.sendRedirect(request.getContextPath() + "/index.html");
	}
	%>
</body>
<script
	src="<%=request.getContextPath()%>/assets/js/jquery.dataTables.min.js"></script>
<script
	src="<%=request.getContextPath()%>/assets/js/dataTables.bootstrap4.min.js"></script>
<script
	src="<%=request.getContextPath()%>/assets/js/dataTables.responsive.min.js"></script>
<script
	src="<%=request.getContextPath()%>/assets/js/responsive.bootstrap4.min.js"></script>
<script
	src="<%=request.getContextPath()%>/assets/js/jquery-validation/jquery.validate.js"
	type="text/javascript"></script>
<script
	src="<%=request.getContextPath()%>/assets/js/jquery-validation/jquery.validate.min.js"
	type="text/javascript"></script>
<script
	src="<%=request.getContextPath()%>/assets/js/jquery-validation/additional-methods.js"
	type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/assets/js/client.js"
	type="text/javascript"></script>


</html>