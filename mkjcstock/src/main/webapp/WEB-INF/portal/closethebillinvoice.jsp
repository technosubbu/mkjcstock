<%@page import="com.mkjcstock.bean.canteen.ItemBean"%>
<%@page import="com.mkjcstock.service.canteen.CanteenItemTypeService"%>
<%@page import="com.google.gson.Gson"%>
<%@page import="java.util.List"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.util.Iterator"%>
<%@page import="jakarta.servlet.http.*"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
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
</style>
</head>

<body>
	<%
	if ((session.getAttribute("username")) != null) {
	%>
	<%
	String user = (String) session.getAttribute("username");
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
						<b>Close the Invoice</b>
					</h3>
					<div class="card-tools">
						<div class="col">
							<button type="reset" id="canteenbilling"
								class="btn btn-dark ml-2">
								<i class="fa fa-backward" aria-hidden="true"></i> &nbsp; BACK
							</button>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
	<div class="row">
		<div class="col-12">
			<div class="card card-info" id="billentrycard">
				<div class="card-header">
					<h3 class="card-title">Invoice Details</h3>
				</div>
				<div class="card-body table-responsive">
					<form autocomplete="off">
						<div class="card">
							<div class="card-body">
								<div class="row g-3 align-items-end">
								<div class="col-auto">
										<div class="form-group mb-0">
											<label for="getdatevalue">Date</label> <input
												class="form-control" type="date" id="getdatevalue"
												name="getdatevalue" value="" />
										</div>
									</div>
									<div class="col-12 col-md-4 col-lg-3">
										<label for="vdrinvoicelist">Invoice List</label> <select
											class="form-control" id="vdrinvoicelist"
											name="vdrinvoicelist" required>
											<option value="">Select Any One</option>
											<option value="" disabled="disabled">Date value -->
												Invoice No</option>
											<%CanteenItemTypeService vdrService = new CanteenItemTypeService();
											ItemBean vBean = new ItemBean();
											List<ItemBean> vdrBean = vdrService.getUniqueCanteenItemInvoiceDetails(vBean);
											Iterator<ItemBean> vdrItrBean = vdrBean.listIterator();
											while (vdrItrBean.hasNext()) {
												ItemBean sbd = new ItemBean();
												sbd = (ItemBean) vdrItrBean.next();
											%>
											<option value="<%=sbd.getCinid()%>">
												<%=sbd.getDatevalue()%> -->
												<%=sbd.getInvoiceno()%>
											</option>
											<%
											}
											%>
										</select>

									</div>

									<!-- Fix Date -->
									<div class="col-12 col-md-4 col-lg-3">
										<div class="form-group mb-0">
											<button type="button" class="btn btn-info w-100"
												onclick="setclosethecinid()">Set the Invoice</button>
										</div>
									</div>

									<!-- Get Date Based -->
									<div class="col-12 col-md-4 col-lg-3">
										<div class="form-group mb-0">
											<button type="button" class="btn btn-light border w-100"
												id="downinvoicedetails">
												<i class="fas fa-file-excel"></i> &nbsp;Get the Invoice
												Details
											</button>
										</div>
									</div>
								</div>
							</div>
						</div>
					</form>
					<div class="row">
						<div class="col-12">
							<div class="card">
								<div class="card-body table-responsive p-0">
									<table id="dataTable"
										class="table table-head-fixed table-hover text-nowrap"
										class="display" style="width: 100%">
										<thead>
											<tr>
												<th width="5%">SI.NO.</th>
												<th width="15%">Item Name</th>
												<th width="9%">Date Value</th>
												<th width="9%">Invoice</th>
												<th width="5%">Qty.</th>
												<th width="5%">Rem. Qty.</th>
												<th width="20%">Purchase Price (Unit / Total)</th>
												<th width="20%">Sale Price (Unit / Total)</th>
												<th width="5%">Status</th>
											</tr>
										</thead>
										<tbody id="tbodyid">
											<%!int x = 1;%>
											<%	int count = 0;		%>
											<%	CanteenItemTypeService service = new CanteenItemTypeService();
											ItemBean bean = new ItemBean();
											String openstatus1 = "opened";
											bean.setStatus(openstatus1);
											List<ItemBean> l = service.getDateBasedInvoiceDetails(bean);
											Iterator<ItemBean> itr = l.listIterator();
											while (itr.hasNext()) {
												if (count % 2 == 0) {
													ItemBean sbean = (ItemBean) itr.next();	%>
											<tr>
												<td><%=x%>.<%x++;%></td>
												<td><%=sbean.getItemname()%></td>
												<td><%=sbean.getDatevalue()%></td>
												<td><%=sbean.getInvoiceno()%></td>
												<td><%=sbean.getItemquantity()%>(<%=sbean.getUnittype()%>)</td>
												<td><%=sbean.getRemitem()%></td>
												<td>Rs. <%=sbean.getTotgstunitprice()%> / Rs.<%=sbean.getTotgstpurchaseprice()%></td>
												<td>Rs. <%=sbean.getSaleprice()%> / Rs.<%=sbean.getTotalsaleprice()%></td>
												<td><h6><span><%=sbean.getStatus()%></span></h6></td>
											</tr>
											<%
											}
											count++;
											%>
											<%
											}
											%>
											<%
											if (count == 0) {
											%>
											<tr class="empty">
												<td colspan="6" style="text-align: center;">No Records
													Found</td>
											</tr>
											<%}%>
										</tbody>
										<%
										x = 1;
										%>
									</table>
								</div>
								<!-- <div class="card-footer justify-content-between">
									<input type="submit" class="btn btn-success ml-8"
										value="Close the Invoice" onclick="closetheinvoicebilone()">
								</div> -->
							</div>
						</div>
					</div>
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