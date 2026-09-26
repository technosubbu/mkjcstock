<%@page import="com.mkjcstock.bean.generalbean.GeneralBean"%>
<%@page import="com.mkjcstock.service.general.activeservice.GeneralService"%>
<%@page
	import="com.mkjcstock.bean.general.stocksettings.departments.DepartmentSettingsBean"%>
<%@page
	import="com.mkjcstock.service.general.stocksettings.departments.DepartmentSettingsService"%>
<%@page
	import="com.mkjcstock.bean.general.academicyear.AcademicYearBean"%>
<%@page
	import="com.mkjcstock.service.general.academicyear.AcademicYearService"%>
<%@page import="com.google.gson.Gson"%>
<%@page import="java.util.List"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.util.Iterator"%>
<%@page import="jakarta.servlet.*"%>
<%@page import="jakarta.servlet.http.*"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Warranty terms</title>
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
						<b>Warranty Terms</b>
					</h3>
					
					<div class="card-tools">
						<div class="col">
							<button type="reset" id="invoicuploduser" class="btn btn-dark ml-2">
								<i class="fa fa-backward" aria-hidden="true"></i> &nbsp; BACK
							</button>
						</div>
					</div>
					
					<div class="card-tools">
						<div class="col">
							<button type="button" class="btn btn-info"
								onclick="viewinvwarinfouser()">
								<i class="fa fa-id-badge" aria-hidden="true"></i> &nbsp; <b> View Details</b>
							</button>
						</div>
					</div>
					
				</div>

			</div>
		</div>

	</div>
	<div class="row">
		<div class="col-8">
			<!--    <div class="col-md-6 mx-auto"> -->
			<div class="card card-primary">
				<div class="card-header">
					<h3 class="card-title">Vendor Invoice Details</h3>
					<!-- /.modal-content -->
				</div>
				<!-- /.card-header -->
				<div class="card-body table-responsive">
					<form autocomplete="off">

						<div class="card col-12">
							<div class="card-body">
								<div class="row">

									<div class="col-3">
										<div class="form-group">
											<label for="pracayr">Academic Year<span>**</span></label> <select
												class="form-control" id="pracayr" name="pracayr">
												<option value="">Select Any One</option>
												<%
												AcademicYearService acaYearService = new AcademicYearService();
												AcademicYearBean rbean = new AcademicYearBean();
												String activestatus = "active";
												List<AcademicYearBean> rlistBean = acaYearService.getStatusBasedAcademicYearList(activestatus);
												Iterator<AcademicYearBean> racairb = rlistBean.listIterator();
												while (racairb.hasNext()) {
													AcademicYearBean sbd = new AcademicYearBean();
													sbd = (AcademicYearBean) racairb.next();
												%>
												<option value="<%=sbd.getAcadid()%>"><%=sbd.getAcademicyear()%></option>
												<%
												}
												%>
											</select>
										</div>
									</div>

									<div class="col-6">
										<div class="form-group">
											<label for="prltgetdept">Departments</label> <select
												class="form-control getdepquotpricltuplduser" id="prltgetdept"
												name="prltgetdept" required>
												<option value="">Select Any One</option>
												<%String sessionUser = (String) session.getAttribute("username");
									if (sessionUser != null && !sessionUser.trim().isEmpty()) {
									GeneralService depservice = new GeneralService();
									GeneralBean dbean = depservice.getActiveDepid(sessionUser);
									if (dbean != null && dbean.getDepid() != null) {%>
								<option value="<%=dbean.getDepid()%>">
									<%=dbean.getDepartmentname()%>
								</option>
								<%
								} else {
								%>
								<option value="">No active department found</option>
								<%
								}
								} else {
								%>
								<option value="">Session expired. Please log in again.</option>
								<%}%>
								</select>
										</div>
									</div>

									<div class="col-3">
										<div class="form-group">
											<label for="pllqouteno">Quotation No.</label> <select
												class="form-control getwarindiitemdetailsuser" id="pllqouteno"
												name="pllqouteno" required>
												<option value="">Select Any One</option>
											</select>
										</div>
									</div>
									
								</div>
							</div>
						</div>
					</form>
				</div>
			</div>
		</div>

		<div class="col-4">
			<div class="card card-primary">
				<div class="card-header">
					<h3 class="card-title">Item Details are</h3>
				</div>
				<div class="card-body table-responsive">
					<div class="col-12">
						<label for="plgenitemva">Generic Item Name</label> <select
							class="form-control getinvexpnslstuser" id="plgenitemva"
							name="plgenitemva" required>
							<option value="">Select Any One</option>
						</select>
					</div>
				</div>
			</div>
		</div>
	</div>
	
	<div class="row">
		<div class="col-12">
			<div class="card card-default">
				<div class="card-header">
					<div class="card-title">
						<b>Vendor Invoice's Details</b>
					</div>
				</div>
				<div class="card-body">
					<div class="row">
						<div class="col-3">
							<div class="form-group">
								<label for="imkjcinvno">MKJC Inv. No. </label> 
								<input class="form-control" type="text" name="imkjcinvno" 
									style="color:#4169E1;font-weight: bold;font-size:20px;" readonly
									id="imkjcinvno" value="">
							</div>
						</div>
						
						<div class="col-7">
							<div class="form-group">
								<label for="ivdrbusname">Business Name (Vendor)</label> 
								<input class="form-control" type="text" name="ivdrbusname"
									style="color:#4169E1;font-weight: bold;font-size:20px;" readonly
									id="ivdrbusname" value="">
							</div>
						</div>
						
						<div class="col-2">
							<div class="form-group">
								<label for="iinvdate">Purchase Date</label> 
								<input class="form-control" type="text" name="iinvdate" 
									style="color:#4169E1;font-weight: bold;font-size:20px;"
									 readonly
									id="iinvdate" value="">
							</div>
						</div>
						</div>
						<div class="row">
						<div class="col-4">
							<div class="form-group">
								<label for="ivdrinvno">Vendor Invoice No. </label> 
								<input class="form-control" type="text" name="ivdrinvno" 
									style="color:#4169E1;font-weight: bold;font-size:20px;" readonly
									id="ivdrinvno" value="">
							</div>
						</div>
						<div class="col-4">
							<div class="form-group">
								<label for="ivdrtotamt">Grand Total Amount</label> 
								<input class="form-control" type="text" name="ivdrtotamt" 
									style="color:#4169E1;font-weight: bold;font-size:20px;"
									readonly
									id="ivdrtotamt" value="">
							</div>
						</div>
						<div class="col-4">
							<div class="form-group">
								<label for="ivdrtotqty">Invoice Total Quantity</label> 
								<input class="form-control" type="text" name="ivdrtotqty" 
									style="color:#4169E1;font-weight: bold;font-size:20px;"
									 readonly
									id="ivdrtotqty" value="">
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
	
	<div class="row" id="invoiceindividualitem">
		<div class="col-12">
			<div class="card card-info">
				<div class="card-header">
					<div class="card-title">
						<b>Vendor Invoice's Informations (Individual Item)</b>
					</div>
				</div>
				<div class="card-body">
					<div class="row">
						<div class="col-12">
							<div class="form-group">
								<label class="font-weight-bold"><i>Warranty Information</i></label>
								<div id="invoicePriceCardWrapper">
									<div class="card card-outline card-info mb-0">
									<div class="card-body p-2">
									<input type="hidden" id="hiddeninvid" name="hiddeninvid" val="">
										<div class="row">
											<div class="col-3">
												<div class="form-group">
													<label for="viinstaldate" class="mr-3 mb-2">Installation Date</label> <input
														class="form-control" type="date" name="viinstaldate" id="viinstaldate"
														value="">
												</div>
											</div>

											<div class="col-3">
												<div class="form-group">
													<label for="duraterm">Duration Term</label><small > (days / months / years)</small> 
												<select class="form-control calcexpirdate" id="duraterm"
												name="duraterm" required>
												<option value="">Select Any One</option>
												<option value="days">DAYS</option>
												<option value="months">MONTHS</option>
												<option value="years">YEARS</option>
												</select>
												</div>
											</div>

											<div class="col-3">
												<div class="form-group">
													<label for="durationno" class="mr-3 mb-2">Duration</label> <input
														class="form-control" type="number" name="durationno" min="0"
														id="durationno" value="">
												</div>
											</div>

											<div class="col-3">
												<div class="form-group">
													<label for="viexpirdate" class="mr-3 mb-2">Warranty Expiry Date</label> <input
														class="form-control" type="text" name="viexpirdate"
														id="viexpirdate" value="" style="color:#4169E1;font-weight: bold;font-size:20px;" readonly>
												</div>
											</div>
										</div>
									<div class="row">
										<div class="col-12">
										<div class="form-group">
										<label for="description">Description</label>
										<textarea id="description" name="description" class="form-control" rows="5">Description</textarea>
										</div>
										</div>
									</div>
									</div>
									<div class="card-footer">
										<button class="btn btn-success" onclick="enteritemwartyinfodetluser()">
											<i class="fas fa-edit"></i> Add Warranty Information
										</button>
									</div>
								</div>
								</div>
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
<script>
	var contextPathValue = "${pageContext.request.contextPath}";
</script>

</html>