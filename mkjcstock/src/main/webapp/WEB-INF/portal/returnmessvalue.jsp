<%@page
	import="com.mkjcstock.bean.general.accounts.vendorprofile.VendorProfileBean"%>
<%@page
	import="com.mkjcstock.service.general.accounts.vendorprofile.VendorProfileService"%>
<%@page import="com.mkjcstock.bean.canteen.ItemBean"%>
<%@page import="com.mkjcstock.service.canteen.CanteenItemTypeService"%>

<%@page import="com.google.gson.Gson"%>
<%@page import="java.util.List"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.util.Iterator"%>
<%@page import="jakarta.servlet.*"%>
<%@page import="jakarta.servlet.http.*"%>
<%@page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Quotation Preparation</title>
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
	
	<%String message = "";
	String errormessage = "";
	String umessage = "";
	String delmessage = "";
	String successMessage = "";
	String errorMessage = "";
	String getdelmessage = "";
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
	<%if (message != "") {	%>
	<div class="alert alert-success" id="success-alert">
		<button type="button" class="close" data-dismiss="alert">x</button>
		<strong>Success! </strong>
		<%=message%>
	</div>
	<% 	}	%>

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
						<b>Return Page</b>
					</h3>
					<div class="card-tools">
						<div class="col">
							<button type="button" class="btn btn-default"
								onclick="editreturnitemdtls()">
								<i class="fa fa-id-badge" aria-hidden="true"></i> &nbsp; <b>Edit Returned Item Details</b>
							</button>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>

	<div class="row">
		<div class="col-12">
			<div class="card card-info">
				<div class="card-header">
					<h3 class="card-title">Items Return</h3>
				</div>
				<div class="card-body">
					<form autocomplete="off">
						<div class="card col-12">
							<div class="card-body">
								<div class="row">
									<div class="col-xs-12 col-sm-6 col-md-3">
										<div class="form-group">
											<label for="getdatevalue">Date</label> <input
												class="form-control" type="date" id="getdatevalue"
												name="getdatevalue" value="" />
										</div>
									</div>
									<div class="col-xs-12 col-sm-6 col-md-6">
										<label for="prllvendorlist">Vendor List</label> 
										<select class="form-control getinvcnodetls"  id="prllvendorlist"
											name="prllvendorlist" required>
											<option value="">Select Any One</option>
											<%VendorProfileService vdrService = new VendorProfileService();
											VendorProfileBean vBean = new VendorProfileBean();
											List<VendorProfileBean> vdrBean = vdrService.getFilterBasedBusinessNameList(vBean);
											Iterator<VendorProfileBean> vdrItrBean = vdrBean.listIterator();
											while (vdrItrBean.hasNext()) {
												VendorProfileBean sbd = new VendorProfileBean();
												sbd = (VendorProfileBean) vdrItrBean.next();%>
											<option value="<%=sbd.getVdrid()%>">
												<%=sbd.getBusinessname()%>
											</option>
											<%	}	%>
										</select>
									</div>
									
									<div class="col-xs-12 col-sm-6 col-md-3">
										<div class="form-group">
											<label for="cainvno">Invoice No.</label> 
											<select class="form-control getinvcnoinfo" id="cainvno" name="cainvno" required>
											<option value="">Select Any One</option>
											</select>
										</div>
									</div>
									</div>
									
									<div class="row">
									<div class="col-xs-12 col-sm-6 col-md-3">
										<div class="form-group">
											<label for="caitemname">Item Name</label> 
											<select class="form-control getitmnameinfo" id="caitemname" name="caitemname" required>
											<option value="">Select Any One</option>
											
											</select>
										</div>
									</div>
									<div class="col-xs-12 col-sm-6 col-md-3">
										<div class="form-group">
											<label for="gtotqty">Total Quantity</label> <input
												class="form-control" type="text" id="gtotqty" readonly
												style="color:red;font-weight: bold;font-size:18px;"
												name="gtotqty" value="" />
										</div>
									</div>
									<div class="col-xs-12 col-sm-6 col-md-3">
										<div class="form-group">
											<label for="gremitem">Remaining Item</label> <input
												class="form-control" type="text" id="gremitem" readonly
												style="color:red;font-weight: bold;font-size:18px;"
												name="gremitem" value="" />
										</div>
									</div>
									<div class="col-xs-12 col-sm-6 col-md-3">
										<div class="form-group">
											<label for="gretqty">Return Quantity</label> <input
												class="form-control" type="text" id="gretqty" onkeyup="chkretqty(this.value)"
												style="color:red;font-weight: bold;font-size:18px;"
												name="gretqty" value="" />
										</div>
									</div>
									</div>
									
								</div>
							<div class="card-footer justify-content-between">
								<input type="button" class="btn btn-success ml-8" value="Add"
									onclick="addreturnvalues()">
							</div>
						</div>
					</form>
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
<script src="<%=request.getContextPath()%>/assets/js/jquery.dataTables.min.js"></script>
<script	src="<%=request.getContextPath()%>/assets/js/dataTables.bootstrap4.min.js"></script>
<script src="<%=request.getContextPath()%>/assets/js/dataTables.responsive.min.js"></script>
<script src="<%=request.getContextPath()%>/assets/js/responsive.bootstrap4.min.js"></script>
<script src="<%=request.getContextPath()%>/assets/js/jquery-validation/jquery.validate.js"
	type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/assets/js/jquery-validation/jquery.validate.min.js"
	type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/assets/js/jquery-validation/additional-methods.js"
	type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/assets/js/client.js"
	type="text/javascript"></script>
</html>