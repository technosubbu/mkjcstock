<%@page import="com.mkjcstock.bean.general.accounts.vendorprofile.VendorProfileBean"%>
<%@page import="com.mkjcstock.service.general.accounts.vendorprofile.VendorProfileService"%>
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
<title>Vendor Invoice Upload</title>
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
	String datevalue = (String) (request.getAttribute("udatevalue") != null
			? request.getAttribute("udatevalue")
			: request.getSession().getAttribute("default_datevalue"));
	String ucusdetails = (String) (request.getAttribute("ucusdetails") != null
			? request.getAttribute("ucusdetails")
			: request.getSession().getAttribute("default_custid"));
	String ucusdetailsname = (String) (request.getAttribute("ucusdetailsname") != null
			? request.getAttribute("ucusdetailsname")
			: request.getSession().getAttribute("default_custname"));
	String gstbillno = (String) (request.getAttribute("gstbillno") != null
			? request.getAttribute("gstbillno")
			: request.getSession().getAttribute("default_billno"));
	String cgst = (String) (request.getAttribute("cgst") != null
			? request.getAttribute("cgst")
			: request.getSession().getAttribute("default_cgst"));
	String sgst = (String) (request.getAttribute("sgst") != null
			? request.getAttribute("sgst")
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
						<b>MKJC CAMPUS CAFE - Report</b>
					</h3>
				</div>
			</div>
		</div>

	</div>
	<div class="row">
		<div class="col-12">
			<div class="card card-primary">
				<div class="card-header">
					<h3 class="card-title">Vendor Invoice Details</h3>
				</div>
				<div class="card-body table-responsive">
					<form autocomplete="off">
						<div class="card col-12">
							<div class="card-body">
								<div class="row">
									<div class="col-3 col-md-3 col-lg-3">
										<div class="form-group">
											<label for="getdatevalue">Date</label> <input type="date"
												class="form-control" id="getdatevalue" name="getdatevalue"
												autocomplete="off" required>
										</div>
									</div>

										<div class="col-4 col-md-4 col-lg-4">
										<label for="vdrinvoicelist">Invoice List</label> <select
											class="form-control" id="vdrinvoicelist"
											name="vdrinvoicelist" required>
											<option value="">Select Any One</option>
											<option value="" disabled="disabled">Invoice No</option>
											<%CanteenItemTypeService vdrService = new CanteenItemTypeService();
												ItemBean vBean = new ItemBean();
											List<ItemBean> vdrBean = vdrService.getUniqueCanteenItemInvoiceDetails(vBean);
											Iterator<ItemBean> vdrItrBean = vdrBean.listIterator();
											while (vdrItrBean.hasNext()) {
												ItemBean sbd = new ItemBean();
												sbd = (ItemBean) vdrItrBean.next();%>
											<option value="<%=sbd.getInvoiceno()%>">
											<%=sbd.getInvoiceno()%>
											</option>
											<% 		}	%>
										</select>

									</div>

									<div class="col-5 col-md-5 col-lg-5">
										<label for="prllvendorlist">Vendor List</label> <select
											class="form-control" id="prllvendorlist"
											name="prllvendorlist" required>
											<option value="">Select Any One</option>
											<%
											VendorProfileService vdrService1 = new VendorProfileService();
											VendorProfileBean vBean1 = new VendorProfileBean();
											List<VendorProfileBean> vdrBean1 = vdrService1.getFilterBasedBusinessNameList(vBean1);
											Iterator<VendorProfileBean> vdrItrBean1 = vdrBean1.listIterator();
											while (vdrItrBean1.hasNext()) {
												VendorProfileBean sbd1 = new VendorProfileBean();
												sbd1 = (VendorProfileBean) vdrItrBean1.next();
											%>
											<option value="<%=sbd1.getVdrid()%>">
												<%=sbd1.getBusinessname()%>
											</option>
											<%
											}
											%>
										</select>
									</div>

								</div>
							</div>
						</div>
					</form>
				</div>
			</div>
		</div>
	</div>

	<div class="row">
		<div class="col-12">
			<div class="card card-default">
				<div class="card-header">
					<b>Purchase Order Details</b>
				</div>
				<div class="card-body">
					<div class="row">
						<div class="col-3">
							<button type="button" class="btn btn-light"
								id="mkjcdatewisereport">
								<i class="fas fa-file-excel"></i>&nbsp; Date Wise
							</button>
						</div>
						<div class="col-3">
							<button type="button" class="btn btn-light"
								id="mkjcinvoicewisereport">
								<i class="fas fa-file-excel"></i>&nbsp;Invoice Wise
							</button>
						</div>
						<div class="col-3">
							<button type="button" class="btn btn-light"
								id="mkjcvendorwisereport">
								<i class="fas fa-file-excel"></i>&nbsp;Vendor Wise
							</button>
						</div>
						
					</div>


				</div>

			</div>
		</div>
	</div>

	<div class="row">
		<div class="col-12">
			<div class="card card-default">
				<div class="card-header">
					<b>Sales Details</b>
				</div>
				<div class="card-body">
					<div class="row">
						<div class="col-3">
							<button type="button" class="btn btn-light"
								id="mkjcsalesdatewisereport">
								<i class="fas fa-file-excel"></i>&nbsp; Date Wise
							</button>
						</div>
						<div class="col-3">
							<button type="button" class="btn btn-light"
								id="mkjcsaleinvoicewisereport">
								<i class="fas fa-file-excel"></i>&nbsp;Invoice Wise
							</button>
						</div>
						<div class="col-3">
							<button type="button" class="btn btn-light"
								id="mkjcsalevendorwisereport">
								<i class="fas fa-file-excel"></i>&nbsp;Vendor Wise
							</button>
						</div>
						</div>
				 </div>
			</div>
		</div>
	</div>
	
	<!-- <div class="row">
		<div class="col-12">
			<div class="card card-default">
				<div class="card-header">
					<b>Accounts (Report)</b>
				</div>
				<div class="card-body">
					<div class="row">
						<div class="col-3">
							<button type="button" class="btn btn-light"
								id="invcwirprtprofdloss">
								<i class="fas fa-file-excel"></i>&nbsp; Profit &amp; Loss (Invoice)
							</button>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div> -->
	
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
<script>
	var contextPathValue = "${pageContext.request.contextPath}";
</script>

</html>