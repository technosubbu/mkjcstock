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
						<b>Vendor Invoice's Update & Delete</b>
					</h3>
					<div class="card-tools">
						<div class="col">
							<button type="reset" id="invoicuploduser" class="btn btn-dark ml-2">
								<i class="fa fa-backward" aria-hidden="true"></i> &nbsp; BACK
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
													if (dbean != null && dbean.getDepid() != null) {
												%>
												<option value="<%=dbean.getDepid()%>"><%=dbean.getDepcode()%>
													--
													<%=dbean.getDepartmentname()%></option>
												<%
												} else {
												%>
												<option value="">No active department found</option>
												<%
												}
												}
												else {
												%>
												<option value="">Session expired. Please log in	again.</option>
												<%}%>
											</select>
										</div>
									</div>

									<div class="col-3">
										<!-- getquotbasitemname -->
										<div class="form-group">
											<label for="pllqouteno">Quotation No.</label> <select
												class="form-control getquotbasinvdetauser" id="pllqouteno"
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
					<h3 class="card-title">Edit Properties(Specification)</h3>
				</div>
				<div class="card-body table-responsive">
					<div class="col-12">
						<label for="plgenitemva">Generic Item Name</label> <select
							class="form-control getitemindividetail" id="plgenitemva"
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
								<label for="imkjcinvno">MKJC Inv. No. </label> <input
									class="form-control" type="text" name="imkjcinvno"
									style="color: #4169E1; font-weight: bold; font-size: 20px;"
									readonly id="imkjcinvno" value="">
							</div>
						</div>

						<div class="col-7">
							<div class="form-group">
								<label for="ivdrbusname">Business Name (Vendor)</label> <input
									class="form-control" type="text" name="ivdrbusname"
									style="color: #4169E1; font-weight: bold; font-size: 20px;"
									readonly id="ivdrbusname" value="">
							</div>
						</div>

						<div class="col-2">
							<div class="form-group">
								<label for="iinvdate">Vendor Invoice Date</label> <input
									class="form-control" type="text" name="iinvdate"
									style="color: #4169E1; font-weight: bold; font-size: 20px;"
									readonly id="iinvdate" value="">
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-4">
							<div class="form-group">
								<label for="ivdrinvno">Vendor Invoice No. </label> <input
									class="form-control" type="text" name="ivdrinvno"
									style="color: #4169E1; font-weight: bold; font-size: 20px;"
									readonly id="ivdrinvno" value="">
							</div>
						</div>
						<div class="col-4">
							<div class="form-group">
								<label for="ivdrtotamt">Grand Total Amount</label> <input
									class="form-control" type="text" name="ivdrtotamt"
									style="color: #4169E1; font-weight: bold; font-size: 20px;"
									readonly id="ivdrtotamt" value="">
							</div>
						</div>
						<div class="col-4">
							<div class="form-group">
								<label for="ivdrtotqty">Invoice Total Quantity</label> <input
									class="form-control" type="text" name="ivdrtotqty"
									style="color: #4169E1; font-weight: bold; font-size: 20px;"
									readonly id="ivdrtotqty" value="">
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>

	<div class="row" id="invoicealltheitem">
		<div class="col-12">
			<div class="card card-default">
				<div class="card-header">
					<div class="card-title">
						<b>Vendor Invoice's Informations (All the Items)</b>
					</div>
				</div>
				<div class="card-body">

					<div class="row">
						<div class="col-12">
							<div class="form-group">
								<label class="font-weight-bold"><i>Pricing
										Information</i></label>

								<div class="card card-outline card-danger mb-0">
									<div class="card-body p-2">

										<div class="row">

											<div class="table-responsive">
												<table
													class="table table-bordered table-hover table-striped mb-0">
													<thead>
														<tr>
															<th width="5%">#</th>
															<th width="30%">Item Description</th>
															<th width="10%">HSN/SAC</th>
															<th width="8%">Qty</th>
															<th width="10%" class="text-right">Rate</th>
															<th width="8%" class="text-center">IGST (%)</th>
															<th width="8%" class="text-center">GST (%)</th>
															<th width="12%" class="text-right">Total Amount</th>
															<th width="15%" class="text-center">Action</th>
														</tr>
													</thead>
													<tbody id="tbodyid"></tbody>
												</table>
											</div>

										</div>
									</div>
									<div class="card-footer"></div>
								</div>
							</div>
						</div>
					</div>

					<div class="row">
						<div class="form-group">
							<label class="font-weight-bold"><i>Serial Number
									Informations (Generic Items)</i></label>
							<div class="card card-outline card-danger mb-0">
								<div class="card-body p-2">
									<div class="row">
										<div class="table-responsive">
											<table class="table table-bordered table-hover table-striped">
												<thead>
													<tr>
														<th scope="col" width="5%">#</th>
														<th scope="col" width="35%">Item Description</th>
														<th scope="col" width="45%">Serial Nos.</th>
														<!-- <th scope="col" width="15%" class="text-center">Action</th> -->
													</tr>
												</thead>
												<tbody id="tbodyserialid"></tbody>
											</table>
										</div>
									</div>
								</div>
								<div class="card-footer"></div>
							</div>
						</div>
					</div>

					<div class="row">
						<div class="form-group">
							<label class="font-weight-bold"><i>Serial Number
									Informations (Generic Items Specifications)</i></label>
							<div class="card card-outline card-danger mb-0">
								<div class="card-body p-2">
									<div class="row">
										<div class="table-responsive">
											<table class="table table-bordered table-hover table-striped">
												<thead>
													<tr>
														<th scope="col" width="5%">#</th>
														<th scope="col" width="35%">Item Description</th>
														<th scope="col" width="45%">Serial Nos.</th>
														<!-- <th scope="col" width="15%" class="text-center">Action</th> -->
													</tr>
												</thead>
												<tbody id="tbodyspecserialid"></tbody>
											</table>
										</div>
									</div>
								</div>
								<div class="card-footer"></div>
							</div>
						</div>
					</div>

					<div class="row">

						<div class="col-12">
							<div class="form-group">
								<label class="font-weight-bold"><i>Invoice General
										Details</i></label>
								<div class="card card-outline card-danger mb-0">
									<div class="card-body p-2">
										<div class="row">
											<div class="col-3">
												<div class="form-group">
													<label for="viinvnoo">Vendor Invoice No.</label> <input
														class="form-control" type="text" name="viinvnoo" readonly
														id="viinvnoo" value="">
												</div>
											</div>

											<div class="col-3">
												<div class="form-group">
													<label for="viinvdateo">Vendor Invoice Date</label> <input
														class="form-control" type="text" name="viinvdateo"
														readonly id="viinvdateo" value="">
												</div>
											</div>

											<div class="col-3">
												<div class="form-group">
													<label for="vigrdtotqtyo">Grand Total Quantity</label> <input
														class="form-control" type="text" name="vigrdtotqtyo"
														readonly id="vigrdtotqtyo" value="">
												</div>
											</div>

											<div class="col-3">
												<div class="form-group">
													<label for="vigrdtotamto">Grand Total Amount</label> <input
														class="form-control" type="text" name="vigrdtotamto"
														readonly id="vigrdtotamto" value="">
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
						<div class="col-5">
							<div class="form-group">
								<label class="font-weight-bold"><i>Pricing
										Information</i></label>
								<div id="invoicePriceCardWrapper">
									<div class="card card-outline card-info mb-0">
										<div class="card-body p-2">

											<input type="hidden" id="hiddeninvid" name="hiddeninvid"
												value="">
											<div class="row">
												<div class="col-6">
													<div class="form-group">
														<label for="vihsnsac" class="mr-3 mb-2">HSN / SAC</label>
														<input class="form-control" type="text" name="vihsnsac"
															id="vihsnsac" value="">
													</div>
												</div>
												<div class="col-3">
													<div class="form-group">
														<label for="viqty" class="mr-3 mb-2">Quantity</label> <input
															class="form-control" type="text" name="viqty" id="viqty"
															value="">
													</div>
												</div>

												<div class="col-3">
													<div class="form-group">
														<label for="viunit">Unit</label> <input
															class="form-control" type="text" name="viunit"
															id="viunit" value="">
													</div>
												</div>

											</div>

											<div class="row">
												<div class="col-4">
													<div class="form-group">
														<label for="virate">Rate (Unit Price)</label> <input
															class="form-control" type="text" name="virate"
															id="virate" value="">
													</div>
												</div>

												<div class="col-3">
													<div class="form-group">
														<label for="vidisc" class="mr-3 mb-2">Discount</label> <input
															class="form-control" type="text" name="vidisc"
															id="vidisc" value="">
													</div>
												</div>

												<div class="col-5">
													<div class="form-group">
														<label for="vitotamt">Total Amount</label> <input
															class="form-control" type="text" name="vitotamt"
															id="vitotamt" value="">
													</div>
												</div>
											</div>

											<div class="row">
												<div class="col-6">
													<div class="form-group">
														<label for="viigst">IGST</label> <input
															class="form-control" type="text" name="viigst"
															id="viigst" value="">
													</div>
												</div>

												<div class="col-6">
													<div class="form-group">
														<label for="vigst">GST</label> <input class="form-control"
															type="text" name="vigst" id="vigst" value="">
													</div>
												</div>
											</div>
										</div>
										<div class="card-footer">
											<button class="btn btn-info" onclick="updateinvpricinfouser()">
												<i class="fas fa-edit"></i> update
											</button>
										</div>
									</div>
								</div>
							</div>
						</div>

						<div class="col-7">
							<div class="form-group">
								<label class="font-weight-bold"><i>Item
										Specification</i></label>
								<div class="card card-outline card-info mb-0">
									<div class="card-body p-0">
										<div class="table-responsive">
											<table class="table table-sm table-striped table-hover mb-0"
												id="propertyTable">
												<thead class="bg-light">
													<tr>
														<th style="width: 35%">Property</th>
														<th style="width: 55%">Value</th>
														<th style="width: 10%">Action</th>
													</tr>
												</thead>
												<tbody id="dynamicPropertyBody">
													<!-- jQuery will inject rows here dynamically -->
													<tr>
														<td colspan="3" class="text-center text-muted p-3">Select
															an item to view specifications.</td>
													</tr>
												</tbody>
											</table>
										</div>
									</div>
									<!-- <div class="card-footer text-right">
										<button class="btn btn-info btn-sm" id="btnUpdateSpecs"
											onclick="updategenericproperty(this)" disabled>
											<i class="fas fa-edit"></i> Update Specifications
										</button>
									</div> -->
								</div>
							</div>
						</div>
					</div>

					<div class="row">
						<div class="col-6">
							<div class="form-group">
								<label class="font-weight-bold"><i>Invoice General
										Details</i></label>
								<div id="vendorInvoiceMasterWrapper">
									<div class="card card-outline card-info mb-0">
										<div class="card-body p-2">

											<div class="row">
												<div class="col-6">
													<div class="form-group">
														<label for="viinvno">Vendor Invoice No.</label> <input
															class="form-control" type="text" name="viinvno"
															id="viinvno" value="">
													</div>
												</div>

												<div class="col-6">
													<div class="form-group">
														<label for="viinvdate">Vendor Invoice Date</label> <input
															class="form-control" type="date" name="viinvdate"
															id="viinvdate" value="">
													</div>
												</div>
											</div>
											<div class="row">
												<div class="col-6">
													<div class="form-group">
														<label for="vigrdtotqty">Grand Total Quantity</label> <input
															class="form-control" type="text" name="vigrdtotqty"
															id="vigrdtotqty" value="">
													</div>
												</div>

												<div class="col-6">
													<div class="form-group">
														<label for="vigrdtotamt">Grand Total Amount</label> <input
															class="form-control" type="text" name="vigrdtotamt"
															id="vigrdtotamt" value="">
													</div>
												</div>

											</div>
										</div>
										<div class="card-footer">
											<button class="btn btn-info" onclick="updateinvcgeninfo()">
												<i class="fas fa-edit"></i> update
											</button>
										</div>
									</div>
								</div>
							</div>
						</div>

						<div class="col-6">
							<div class="form-group">
								<label class="font-weight-bold"><i>Item Serial Nos.</i></label>

								<div class="card card-outline card-info mb-0">
									<div class="card-body p-0"
										style="max-height: 300px; overflow-y: auto; overflow-x: hidden;">
										<div class="table-responsive">
											<table class="table table-sm table-striped table-hover mb-0"
												id="serialNoTable">
												<thead class="bg-light"
													style="position: sticky; top: 0; z-index: 2;">
													<tr>
														<th style="width: 35%">Si. Nos.</th>
														<th style="width: 55%">Value</th>
														<th style="width: 10%">Action</th>
													</tr>
												</thead>
												<tbody id="dynamicSerialnoBody">
													<tr>
														<td colspan="3" class="text-center text-muted p-3">
															Select an item to view Serial Nos.</td>
													</tr>
												</tbody>
											</table>
										</div>
									</div>
								</div>
							</div>
						</div>

						<div class="row">
							<div class="col-6">
								<div class="form-group">
									<label class="font-weight-bold"><i>Item Specifications Serial Nos.</i></label>
									<div class="card card-outline card-info mb-0">
										<div class="card-header">
											<div class="form-group">
												<label for="upgenitemedit">Generic Item
													Specification</label> <select
													class="form-control updategenitemspecdetail"
													id="upgenitemedit" name="upgenitemedit">
													<option value="">Select Any One</option>
												</select>
											</div>
										</div>

										<div class="card-body p-0"
											style="max-height: 300px; overflow-y: auto; overflow-x: hidden;">
											<div class="table-responsive">
												<table class="table table-sm table-striped table-hover mb-0"
													id="specserialNoTable">
													<thead class="bg-light"
														style="position: sticky; top: 0; z-index: 2;">
														<tr>
															<th style="width: 20%">Si. Nos.</th>
															<th style="width: 35%">Sepc.</th>
															<th style="width: 35%">Value</th>
															<th style="width: 10%">Action</th>
														</tr>
													</thead>
													<tbody id="dynamicspecSerialnoBody">
														<tr>
															<td colspan="4" class="text-center text-muted p-3">
																Select an item to view Serial Nos.</td>
														</tr>
													</tbody>
												</table>
											</div>
										</div>
									</div>
								</div>
							</div>
							
	<div class="col-6">
    <div class="form-group">
        <label class="font-weight-bold">
            <i>Item Specifications Price Details</i>
        </label>
        <div class="card card-outline card-info mb-0">
            <div class="card-body"
                 style="max-height: 300px; overflow-y: auto; overflow-x: hidden;">
                 <div class="row">
                    <div class="col-3">
                        <div class="form-group">
                            <label for="ivdrqty">Quantity</label>
                            <input class="form-control" type="number"
                                   name="ivdrqty" min="0"
                                   id="ivdrqty"
                                   min="0"
                                   value="">
                        </div>
                    </div>

                    <div class="col-3">
                        <div class="form-group">
                            <label for="ivdrunit">Unit</label>
                            <input class="form-control"
                                   type="text"
                                   name="ivdrunit"
                                   id="ivdrunit"
                                   value="">
                        </div>
                    </div>

                    <div class="col-3">
                        <div class="form-group">
                            <label for="ivdrdis">Discount</label>
                            <input class="form-control"
                                   type="number" min="0"
                                   name="ivdrdis"
                                   id="ivdrdis"
                                   value="">
                        </div>
                    </div>

                    <div class="col-3">
                        <div class="form-group">
                            <label for="ivdrrate">Rate</label>
                            <input class="form-control"
                                   type="number" min="0"
                                   name="ivdrrate"
                                   id="ivdrrate"
                                   value="">
                        </div>
                    </div>
                </div>
                
                <div class="row">
                    <div class="col-4">
                        <div class="form-group">
                            <label for="ivdrgst">GST</label>
                            <input class="form-control"
                                   type="number" min="0"
                                   name="ivdrgst"
                                   id="ivdrgst"
                                   value="">
                        </div>
                    </div>

                    <div class="col-4">
                        <div class="form-group">
                            <label for="ivdrigst">IGST</label>
                            <input class="form-control"
                                   type="number" min="0"
                                   name="ivdrigst"
                                   id="ivdrigst"
                                   value="">
                        </div>
                    </div>

                    <div class="col-4">
                        <div class="form-group">
                            <label for="igetvdrtotamt">Total Amount</label>
                            <input class="form-control"
                                   type="number"
                                   name="igetvdrtotamt"
                                   id="igetvdrtotamt" min="0"
                                   value="">
                        </div>
                    </div>
                     <input type="hidden" id="itspecinvid" name="itspecinvid" value=""/>
                </div>
            </div>
            
            <div class="card-footer">
           		 <button class="btn btn-info" onclick="updatgenitemspecdetailsuser()">
						<i class="fas fa-edit"></i> Update Price Details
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